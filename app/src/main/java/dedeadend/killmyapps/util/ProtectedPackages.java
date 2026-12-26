package dedeadend.killmyapps.util;

import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/**
 * Packages that must never be displayed in KillMyApps, saved to selection,
 * restored from backups, or terminated by any kill engine.
 *
 * Kept free of Android/App references so it can be safely used inside
 * ShizukuUserService's separate process.
 */
public final class ProtectedPackages {

    public static final Set<String> PACKAGES = Collections.unmodifiableSet(
            new HashSet<>(Collections.singletonList("com.teqtic.lockmeout"))
    );

    private ProtectedPackages() {
    }

    public static boolean isProtected(String pkgName) {
        return pkgName != null && PACKAGES.contains(pkgName.trim());
    }
}
