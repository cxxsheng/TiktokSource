package com.ss.android.ugc.aweme.service;

import android.view.View;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* loaded from: classes28.dex */
public interface ScreenInBurnManageService {
    void LIZ(View view, ShiftLayoutType shiftLayoutType);

    void LIZIZ(View view, ShiftLayoutType shiftLayoutType);

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* loaded from: classes47.dex */
    public static final class ShiftLayoutType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ ShiftLayoutType[] $VALUES;
        public static final ShiftLayoutType ACTION;
        public static final ShiftLayoutType BOTTOM;
        public static final ShiftLayoutType TOP;
        public final int value;

        public static EnumEntries<ShiftLayoutType> getEntries() {
            return $ENTRIES;
        }

        public final int getValue() {
            return this.value;
        }

        public static ShiftLayoutType[] values() {
            return (ShiftLayoutType[]) $VALUES.clone();
        }

        static {
            ShiftLayoutType shiftLayoutType = new ShiftLayoutType("TOP", 0, 1);
            TOP = shiftLayoutType;
            ShiftLayoutType shiftLayoutType2 = new ShiftLayoutType("ACTION", 1, 2);
            ACTION = shiftLayoutType2;
            ShiftLayoutType shiftLayoutType3 = new ShiftLayoutType("BOTTOM", 2, 3);
            BOTTOM = shiftLayoutType3;
            ShiftLayoutType[] shiftLayoutTypeArr = {shiftLayoutType, shiftLayoutType2, shiftLayoutType3};
            $VALUES = shiftLayoutTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(shiftLayoutTypeArr);
        }

        public static ShiftLayoutType valueOf(String str) {
            return (ShiftLayoutType) Enum.valueOf(ShiftLayoutType.class, str);
        }

        public ShiftLayoutType(String str, int i, int i2) {
            this.value = i2;
        }
    }
}
