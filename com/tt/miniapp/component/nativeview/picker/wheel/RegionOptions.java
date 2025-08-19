package com.tt.miniapp.component.nativeview.picker.wheel;

import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class RegionOptions {
    public static final Companion Companion = new Companion();
    public final String customItem;
    public final String level;

    @JvmStatic
    public static final RegionOptions getDefault() {
        return Companion.getDefault();
    }

    @JvmStatic
    public static final RegionLevel getRegionLevel(String str) {
        return Companion.getRegionLevel(str);
    }

    public enum RegionLevel {
        PROVINCE("province", 1),
        CITY("city", 2),
        REGION("region", 3);

        public final int level;
        public final String value;

        public final int getLevel() {
            return this.level;
        }

        public final String getValue() {
            return this.value;
        }

        RegionLevel(String str, int i) {
            this.value = str;
            this.level = i;
        }
    }

    public final String getCustomItem() {
        return this.customItem;
    }

    public final String getLevel() {
        return this.level;
    }

    public static final class Companion {
        @JvmStatic
        public final RegionOptions getDefault() {
            return new RegionOptions("region", "");
        }

        @JvmStatic
        public final RegionLevel getRegionLevel(String level) {
            Intrinsics.checkNotNullParameter(level, "level");
            for (RegionLevel regionLevel : RegionLevel.values()) {
                if (Intrinsics.areEqual(regionLevel.getValue(), level)) {
                    return regionLevel;
                }
            }
            return RegionLevel.REGION;
        }
    }

    public RegionOptions(String level, String str) {
        Intrinsics.checkNotNullParameter(level, "level");
        this.level = level;
        this.customItem = str;
    }
}
