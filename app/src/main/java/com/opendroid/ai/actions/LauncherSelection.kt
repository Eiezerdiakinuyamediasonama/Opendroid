package com.opendroid.ai.actions

internal data class LauncherCandidate(val label: String, val packageName: String)

/** Never choose an arbitrary app when a launcher query is ambiguous. */
internal fun selectLauncherPackage(request: String, candidates: List<LauncherCandidate>): String? {
    val name = request.trim()
    if (name.isEmpty()) return null
    val samsungNotes = "com.samsung.android.app.notes"
    if (name.equals("Samsung Notes", ignoreCase = true) ||
        name.equals(samsungNotes, ignoreCase = true)) {
        return candidates.firstOrNull { it.packageName == samsungNotes }?.packageName
    }
    val exactPackages = candidates.filter { it.packageName.equals(name, ignoreCase = true) }
        .map { it.packageName }.distinct()
    if (exactPackages.isNotEmpty()) return exactPackages.singleOrNull()
    val exactLabels = candidates.filter { it.label.equals(name, ignoreCase = true) }
        .map { it.packageName }.distinct()
    if (exactLabels.isNotEmpty()) return exactLabels.singleOrNull()
    return candidates.filter { it.label.contains(name, ignoreCase = true) }
        .map { it.packageName }.distinct().singleOrNull()
}
