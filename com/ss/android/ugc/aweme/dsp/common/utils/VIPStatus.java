package com.ss.android.ugc.aweme.dsp.common.utils;

import X.C2195791Apy;
import com.coremedia.iso.boxes.FreeBox;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes42.dex */
public final class VIPStatus {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ VIPStatus[] $VALUES;
    public static final C2195791Apy Companion;
    public static final VIPStatus FREE;
    public static final VIPStatus FREE_VIP;
    public static final VIPStatus SVIP;
    public static final VIPStatus UNKNOWN_VIP;
    public static final VIPStatus VIP;
    public final String status;

    public static EnumEntries<VIPStatus> getEntries() {
        return $ENTRIES;
    }

    public final String getStatus() {
        return this.status;
    }

    public static VIPStatus[] values() {
        return (VIPStatus[]) $VALUES.clone();
    }

    /* JADX WARN: Type inference failed for: r0v8, types: [X.1Apy] */
    static {
        VIPStatus vIPStatus = new VIPStatus("FREE", 0, FreeBox.TYPE);
        FREE = vIPStatus;
        VIPStatus vIPStatus2 = new VIPStatus("FREE_VIP", 1, "free_vip");
        FREE_VIP = vIPStatus2;
        VIPStatus vIPStatus3 = new VIPStatus("VIP", 2, "vip");
        VIP = vIPStatus3;
        VIPStatus vIPStatus4 = new VIPStatus("SVIP", 3, "svip");
        SVIP = vIPStatus4;
        VIPStatus vIPStatus5 = new VIPStatus("UNKNOWN_VIP", 4, "unknown_vip");
        UNKNOWN_VIP = vIPStatus5;
        VIPStatus[] vIPStatusArr = {vIPStatus, vIPStatus2, vIPStatus3, vIPStatus4, vIPStatus5};
        $VALUES = vIPStatusArr;
        $ENTRIES = EnumEntriesKt.enumEntries(vIPStatusArr);
        Companion = new Object() { // from class: X.1Apy
        };
    }

    public static VIPStatus valueOf(String str) {
        return (VIPStatus) Enum.valueOf(VIPStatus.class, str);
    }

    public VIPStatus(String str, int i, String str2) {
        this.status = str2;
    }
}
