package com.ss.android.ugc.aweme.tools.infini.effect.ai;

import X.C0GK4;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class SynRequestStatus {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ SynRequestStatus[] $VALUES;
    public static final SynRequestStatus FAILURE;
    public static final SynRequestStatus START;
    public static final SynRequestStatus SUCCESS;
    public Integer errorCode;
    public String errorMsg;
    public C0GK4 loraData;

    public SynRequestStatus() {
        throw null;
    }

    public static EnumEntries<SynRequestStatus> getEntries() {
        return $ENTRIES;
    }

    public final Integer getErrorCode() {
        return this.errorCode;
    }

    public final String getErrorMsg() {
        return this.errorMsg;
    }

    public final C0GK4 getLoraData() {
        return this.loraData;
    }

    public static SynRequestStatus[] values() {
        return (SynRequestStatus[]) $VALUES.clone();
    }

    static {
        SynRequestStatus synRequestStatus = new SynRequestStatus("START", 0, null, null, null, 7, null);
        START = synRequestStatus;
        SynRequestStatus synRequestStatus2 = new SynRequestStatus("SUCCESS", 1, null, null, null, 7, null);
        SUCCESS = synRequestStatus2;
        SynRequestStatus synRequestStatus3 = new SynRequestStatus("FAILURE", 2, null, null, null, 7, null);
        FAILURE = synRequestStatus3;
        SynRequestStatus[] synRequestStatusArr = {synRequestStatus, synRequestStatus2, synRequestStatus3};
        $VALUES = synRequestStatusArr;
        $ENTRIES = EnumEntriesKt.enumEntries(synRequestStatusArr);
    }

    public final void setErrorCode(Integer num) {
        this.errorCode = num;
    }

    public final void setErrorMsg(String str) {
        this.errorMsg = str;
    }

    public final void setLoraData(C0GK4 c0gk4) {
        this.loraData = c0gk4;
    }

    public static SynRequestStatus valueOf(String str) {
        return (SynRequestStatus) Enum.valueOf(SynRequestStatus.class, str);
    }

    public SynRequestStatus(String str, int i, String str2, Integer num, C0GK4 c0gk4, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        str2 = (i2 & 1) != 0 ? null : str2;
        num = (i2 & 2) != 0 ? -1 : num;
        c0gk4 = (i2 & 4) != 0 ? null : c0gk4;
        this.errorMsg = str2;
        this.errorCode = num;
        this.loraData = c0gk4;
    }
}
