package com.ss.android.ugc.aweme.memories.cloudalbum.albumdetail.api;

import X.C524480Kap;
import X.C527760Kg7;
import X.C527770Kg8;
import com.ss.android.ugc.aweme.R;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.JvmStatic;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes5.dex */
public final class EcTaskStatus {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ EcTaskStatus[] $VALUES;
    public static final C524480Kap Companion;
    public static final EcTaskStatus FAILED;
    public static final EcTaskStatus IDLE;
    public static final EcTaskStatus PAUSED;
    public static final EcTaskStatus RUNNING;
    public final C527770Kg8 bottomViewStatus;
    public final C527760Kg7 headerViewStatus;

    @JvmStatic
    public static final EcTaskStatus fromInt(int i) {
        Companion.getClass();
        return C524480Kap.LIZ(i);
    }

    public static EnumEntries<EcTaskStatus> getEntries() {
        return $ENTRIES;
    }

    public final C527770Kg8 getBottomViewStatus() {
        return this.bottomViewStatus;
    }

    public final C527760Kg7 getHeaderViewStatus() {
        return this.headerViewStatus;
    }

    public static EcTaskStatus[] values() {
        return (EcTaskStatus[]) $VALUES.clone();
    }

    static {
        EcTaskStatus ecTaskStatus = new EcTaskStatus("RUNNING", 0, new C527760Kg7(0, R.drawable.__res_0x7f0803e8), new C527770Kg8(R.string.__res_0x7f11151d, R.color.TextPrimary, R.drawable.__res_0x7f080d07, R.string.__res_0x7f111545, R.color.TextPrimary, R.color.__res_0x7f060364));
        RUNNING = ecTaskStatus;
        EcTaskStatus ecTaskStatus2 = new EcTaskStatus("PAUSED", 1, new C527760Kg7(0, R.drawable.__res_0x7f0803e8), new C527770Kg8(R.string.__res_0x7f111540, R.color.ConstTextInverse, R.drawable.__res_0x7f080d09, R.string.__res_0x7f111544, R.color.__res_0x7f060364, R.color.__res_0x7f060187));
        PAUSED = ecTaskStatus2;
        EcTaskStatus ecTaskStatus3 = new EcTaskStatus("FAILED", 2, new C527760Kg7(8, R.drawable.__res_0x7f0803e6), new C527770Kg8(R.string.__res_0x7f111532, R.color.ConstTextInverse, R.drawable.__res_0x7f080d09, R.string.__res_0x7f111543, R.color.__res_0x7f060364, R.color.__res_0x7f060187));
        FAILED = ecTaskStatus3;
        EcTaskStatus ecTaskStatus4 = new EcTaskStatus("IDLE", 3, new C527760Kg7(8, R.drawable.__res_0x7f0803e7), new C527770Kg8(-1, -1, -1, -1, -1, -1));
        IDLE = ecTaskStatus4;
        EcTaskStatus[] ecTaskStatusArr = {ecTaskStatus, ecTaskStatus2, ecTaskStatus3, ecTaskStatus4};
        $VALUES = ecTaskStatusArr;
        $ENTRIES = EnumEntriesKt.enumEntries(ecTaskStatusArr);
        Companion = new C524480Kap();
    }

    public static EcTaskStatus valueOf(String str) {
        return (EcTaskStatus) Enum.valueOf(EcTaskStatus.class, str);
    }

    public EcTaskStatus(String str, int i, C527760Kg7 c527760Kg7, C527770Kg8 c527770Kg8) {
        this.headerViewStatus = c527760Kg7;
        this.bottomViewStatus = c527770Kg8;
    }
}
