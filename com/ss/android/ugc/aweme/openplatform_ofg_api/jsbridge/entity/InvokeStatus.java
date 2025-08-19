package com.ss.android.ugc.aweme.openplatform_ofg_api.jsbridge.entity;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class InvokeStatus {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ InvokeStatus[] $VALUES;
    public static final InvokeStatus CAN_INVOKE;
    public static final InvokeStatus CAN_NOT_INVOKE;
    public static final InvokeStatus CAN_NOT_INVOKE_BUT_DO_NOT_INTERCEPT;
    public final int status;

    public static EnumEntries<InvokeStatus> getEntries() {
        return $ENTRIES;
    }

    public final int getStatus() {
        return this.status;
    }

    public static InvokeStatus[] values() {
        return (InvokeStatus[]) $VALUES.clone();
    }

    static {
        InvokeStatus invokeStatus = new InvokeStatus("CAN_INVOKE", 0, 1);
        CAN_INVOKE = invokeStatus;
        InvokeStatus invokeStatus2 = new InvokeStatus("CAN_NOT_INVOKE", 1, 2);
        CAN_NOT_INVOKE = invokeStatus2;
        InvokeStatus invokeStatus3 = new InvokeStatus("CAN_NOT_INVOKE_BUT_DO_NOT_INTERCEPT", 2, 3);
        CAN_NOT_INVOKE_BUT_DO_NOT_INTERCEPT = invokeStatus3;
        InvokeStatus[] invokeStatusArr = {invokeStatus, invokeStatus2, invokeStatus3};
        $VALUES = invokeStatusArr;
        $ENTRIES = EnumEntriesKt.enumEntries(invokeStatusArr);
    }

    public static InvokeStatus valueOf(String str) {
        return (InvokeStatus) Enum.valueOf(InvokeStatus.class, str);
    }

    public InvokeStatus(String str, int i, int i2) {
        this.status = i2;
    }
}
