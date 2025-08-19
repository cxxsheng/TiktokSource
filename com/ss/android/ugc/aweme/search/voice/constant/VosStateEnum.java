package com.ss.android.ugc.aweme.search.voice.constant;

import X.AbstractC1173070gWU;
import X.InterfaceC1173250gWm;
import androidx.core.view.MotionEventCompat;
import com.ss.android.ugc.aweme.search.voice.constant.VosSignalEnum;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes20.dex */
public final class VosStateEnum {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ VosStateEnum[] $VALUES;
    public static final VosStateEnum CLEAR;
    public static final VosStateEnum FAIL;
    public static final VosStateEnum IDLE;
    public static final VosStateEnum PAUSE;
    public static final VosStateEnum WAIT;
    public static final VosStateEnum WORK;
    public final InterfaceC1173250gWm state;

    public static EnumEntries<VosStateEnum> getEntries() {
        return $ENTRIES;
    }

    public final InterfaceC1173250gWm getState() {
        return this.state;
    }

    public static VosStateEnum[] values() {
        return (VosStateEnum[]) $VALUES.clone();
    }

    static {
        VosStateEnum vosStateEnum = new VosStateEnum("IDLE", 0, new AbstractC1173070gWU() { // from class: X.0gWQ
            @Override // X.AbstractC1173070gWU, X.InterfaceC1173250gWm
            public final boolean LIZ(VosSignalEnum signal) {
                Intrinsics.checkNotNullParameter(signal, "signal");
                switch (C1173020gWP.LIZ[signal.ordinal()]) {
                    case 1:
                    case 2:
                    case 3:
                    case 4:
                    case 5:
                    case 6:
                    case 7:
                        return true;
                    default:
                        return false;
                }
            }
        });
        IDLE = vosStateEnum;
        VosStateEnum vosStateEnum2 = new VosStateEnum("WORK", 1, new AbstractC1173070gWU() { // from class: X.0gWk
            @Override // X.AbstractC1173070gWU, X.InterfaceC1173250gWm
            public final boolean LIZ(VosSignalEnum signal) {
                Intrinsics.checkNotNullParameter(signal, "signal");
                switch (C1173120gWZ.LIZ[signal.ordinal()]) {
                    case 1:
                    case 2:
                    case 3:
                    case 4:
                    case 5:
                    case 6:
                    case 7:
                    case 8:
                    case 9:
                    case 10:
                    case 11:
                    case 12:
                    case 13:
                    case 14:
                    case 15:
                    case 16:
                    case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                        return true;
                    default:
                        return super.LIZ(signal);
                }
            }
        });
        WORK = vosStateEnum2;
        VosStateEnum vosStateEnum3 = new VosStateEnum("PAUSE", 2, new AbstractC1173070gWU() { // from class: X.0gWh
            @Override // X.AbstractC1173070gWU, X.InterfaceC1173250gWm
            public final boolean LIZ(VosSignalEnum signal) {
                Intrinsics.checkNotNullParameter(signal, "signal");
                switch (C1173180gWf.LIZ[signal.ordinal()]) {
                    case 1:
                    case 2:
                    case 3:
                        return true;
                    case 4:
                    case 5:
                    case 6:
                    case 7:
                    case 8:
                    case 9:
                        return false;
                    default:
                        return super.LIZ(signal);
                }
            }
        });
        PAUSE = vosStateEnum3;
        VosStateEnum vosStateEnum4 = new VosStateEnum("FAIL", 3, new AbstractC1173070gWU() { // from class: X.0gWg
            @Override // X.AbstractC1173070gWU, X.InterfaceC1173250gWm
            public final boolean LIZ(VosSignalEnum signal) {
                Intrinsics.checkNotNullParameter(signal, "signal");
                switch (C1173170gWe.LIZ[signal.ordinal()]) {
                    case 1:
                    case 2:
                    case 3:
                    case 4:
                    case 5:
                    case 6:
                        return true;
                    case 7:
                    case 8:
                    case 9:
                        return false;
                    default:
                        return super.LIZ(signal);
                }
            }
        });
        FAIL = vosStateEnum4;
        VosStateEnum vosStateEnum5 = new VosStateEnum("WAIT", 4, new AbstractC1173070gWU() { // from class: X.0gWi
            @Override // X.AbstractC1173070gWU, X.InterfaceC1173250gWm
            public final boolean LIZ(VosSignalEnum signal) {
                Intrinsics.checkNotNullParameter(signal, "signal");
                switch (C1173160gWd.LIZ[signal.ordinal()]) {
                    case 1:
                    case 2:
                    case 3:
                    case 4:
                    case 5:
                        return true;
                    case 6:
                    case 7:
                    case 8:
                    case 9:
                    case 10:
                        return false;
                    default:
                        return super.LIZ(signal);
                }
            }
        });
        WAIT = vosStateEnum5;
        VosStateEnum vosStateEnum6 = new VosStateEnum("CLEAR", 5, new AbstractC1173070gWU() { // from class: X.0gWl
            @Override // X.AbstractC1173070gWU, X.InterfaceC1173250gWm
            public final boolean LIZ(VosSignalEnum signal) {
                Intrinsics.checkNotNullParameter(signal, "signal");
                return false;
            }
        });
        CLEAR = vosStateEnum6;
        VosStateEnum[] vosStateEnumArr = {vosStateEnum, vosStateEnum2, vosStateEnum3, vosStateEnum4, vosStateEnum5, vosStateEnum6};
        $VALUES = vosStateEnumArr;
        $ENTRIES = EnumEntriesKt.enumEntries(vosStateEnumArr);
    }

    public static VosStateEnum valueOf(String str) {
        return (VosStateEnum) Enum.valueOf(VosStateEnum.class, str);
    }

    public VosStateEnum(String str, int i, AbstractC1173070gWU abstractC1173070gWU) {
        this.state = abstractC1173070gWU;
    }
}
