package com.bytedance.android.livesdk.performance.aapleasure;

import com.bytedance.common.profilesdk.ProfileManager;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes49.dex */
public enum StrategyScene {
    preview("preview"),
    experience("experience"),
    power("power"),
    enhance("enhance");

    public final String mask;
    public Level activeLevel = Level.Normal;
    public int permission = 1;

    public final Level getActiveLevel() {
        return this.activeLevel;
    }

    public final String getMask() {
        return this.mask;
    }

    public final int getPermission() {
        return this.permission;
    }

    public final void setPermission(int i) {
        this.permission = i;
    }

    public final void setActiveLevel(Level level) {
        Intrinsics.checkNotNullParameter(level, "level");
        this.activeLevel = level;
    }

    public final boolean checkPermission(String label, String str) {
        Intrinsics.checkNotNullParameter(label, "label");
        if (!Intrinsics.areEqual(this.mask, "experience") || "2".equals(str)) {
            return true;
        }
        int i = this.permission;
        if (i == 0) {
            return false;
        }
        if (i == 1) {
            return true;
        }
        if (i == 2) {
            if (!ProfileManager.VERSION.equals(str)) {
                return true;
            }
            return false;
        }
        if (i == 3) {
            if (!"3".equals(str)) {
                return true;
            }
            return false;
        }
        if (i == 4) {
            if (!ProfileManager.VERSION.equals(str) && !"3".equals(str)) {
                return true;
            }
            return false;
        }
        return true;
    }

    StrategyScene(String str) {
        this.mask = str;
    }
}
