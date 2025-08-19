package com.ss.android.ugc.aweme.im.business.chat.root.preload.recyclerview;

import kotlin.Pair;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* loaded from: classes29.dex */
public interface ScanStrategy {
    Pair<Integer, Integer> LIZ(int i, int i2, ScanOrientation scanOrientation);

    Pair<Integer, Integer> LIZIZ(int i, int i2, UpdateInfo updateInfo);

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* loaded from: classes13.dex */
    public static final class ScanOrientation {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ ScanOrientation[] $VALUES;
        public static final ScanOrientation DOWN;
        public static final ScanOrientation UP;

        public static EnumEntries<ScanOrientation> getEntries() {
            return $ENTRIES;
        }

        public static ScanOrientation[] values() {
            return (ScanOrientation[]) $VALUES.clone();
        }

        static {
            ScanOrientation scanOrientation = new ScanOrientation("UP", 0);
            UP = scanOrientation;
            ScanOrientation scanOrientation2 = new ScanOrientation("DOWN", 1);
            DOWN = scanOrientation2;
            ScanOrientation[] scanOrientationArr = {scanOrientation, scanOrientation2};
            $VALUES = scanOrientationArr;
            $ENTRIES = EnumEntriesKt.enumEntries(scanOrientationArr);
        }

        public static ScanOrientation valueOf(String str) {
            return (ScanOrientation) Enum.valueOf(ScanOrientation.class, str);
        }

        public ScanOrientation(String str, int i) {
        }
    }
}
