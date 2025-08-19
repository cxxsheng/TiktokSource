package com.bytedance.android.livesdk.revenue.service.feature;

import X.InterfaceC926170a6G;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* loaded from: classes25.dex */
public interface IRevFeatureService extends InterfaceC926170a6G {
    boolean KJ(String str, Object obj, RevFeatureType revFeatureType);

    String getPortrait(String str);

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class RevFeatureType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ RevFeatureType[] $VALUES;
        public static final RevFeatureType DYNAMIC;
        public static final RevFeatureType DYNAMIC_MONITOR;
        public static final RevFeatureType MONITOR;
        public static final RevFeatureType STATIC;
        public final int value;

        public static EnumEntries<RevFeatureType> getEntries() {
            return $ENTRIES;
        }

        public final int getValue() {
            return this.value;
        }

        public static RevFeatureType[] values() {
            return (RevFeatureType[]) $VALUES.clone();
        }

        static {
            RevFeatureType revFeatureType = new RevFeatureType("STATIC", 0, 0);
            STATIC = revFeatureType;
            RevFeatureType revFeatureType2 = new RevFeatureType("DYNAMIC", 1, 1);
            DYNAMIC = revFeatureType2;
            RevFeatureType revFeatureType3 = new RevFeatureType("MONITOR", 2, -1);
            MONITOR = revFeatureType3;
            RevFeatureType revFeatureType4 = new RevFeatureType("DYNAMIC_MONITOR", 3, 2);
            DYNAMIC_MONITOR = revFeatureType4;
            RevFeatureType[] revFeatureTypeArr = {revFeatureType, revFeatureType2, revFeatureType3, revFeatureType4};
            $VALUES = revFeatureTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(revFeatureTypeArr);
        }

        public static RevFeatureType valueOf(String str) {
            return (RevFeatureType) Enum.valueOf(RevFeatureType.class, str);
        }

        public RevFeatureType(String str, int i, int i2) {
            this.value = i2;
        }
    }
}
