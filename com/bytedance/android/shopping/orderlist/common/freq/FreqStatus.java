package com.bytedance.android.shopping.orderlist.common.freq;

import X.C0E22;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes53.dex */
public final class FreqStatus implements Serializable {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ FreqStatus[] $VALUES;
    public static final C0E22 Companion;

    @SerializedName("active")
    public static final FreqStatus STATUS_ACTIVE;

    @SerializedName("dead")
    public static final FreqStatus STATUS_DEAD;

    @SerializedName("freeze")
    public static final FreqStatus STATUS_FREEZE;
    public final String status;

    public static EnumEntries<FreqStatus> getEntries() {
        return $ENTRIES;
    }

    public final String getStatus() {
        return this.status;
    }

    public static FreqStatus[] values() {
        return (FreqStatus[]) $VALUES.clone();
    }

    /* JADX WARN: Type inference failed for: r0v6, types: [X.0E22] */
    static {
        FreqStatus freqStatus = new FreqStatus("STATUS_ACTIVE", 0, "active");
        STATUS_ACTIVE = freqStatus;
        FreqStatus freqStatus2 = new FreqStatus("STATUS_FREEZE", 1, "freeze");
        STATUS_FREEZE = freqStatus2;
        FreqStatus freqStatus3 = new FreqStatus("STATUS_DEAD", 2, "dead");
        STATUS_DEAD = freqStatus3;
        FreqStatus[] freqStatusArr = {freqStatus, freqStatus2, freqStatus3};
        $VALUES = freqStatusArr;
        $ENTRIES = EnumEntriesKt.enumEntries(freqStatusArr);
        Companion = new Object() { // from class: X.0E22
        };
    }

    public static FreqStatus valueOf(String str) {
        return (FreqStatus) Enum.valueOf(FreqStatus.class, str);
    }

    public FreqStatus(String str, int i, String str2) {
        this.status = str2;
    }
}
