package com.ss.android.ugc.aweme.commerce.sdk.anchor.foodtakeout;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes18.dex */
public final class UpdateFailReason {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ UpdateFailReason[] $VALUES;
    public static final UpdateFailReason ADDRESS_FROM_LBS_INVALID;
    public static final UpdateFailReason ADDRESS_UPDATE_SDK_FAIL;
    public static final UpdateFailReason AID_IS_INVALID;
    public static final UpdateFailReason GET_STORE_LIST_PARAMS_INVALID;
    public static final UpdateFailReason GET_STORE_LIST_REQUEST_FAIL;
    public static final UpdateFailReason GET_STORE_LIST_RESP_DATA_NULL;
    public static final UpdateFailReason GET_STORE_LIST_RESP_LIST_EMPTY;
    public static final UpdateFailReason None;
    public static final UpdateFailReason UPDATE_ANCHOR_REQUEST_FAIL;
    public static final UpdateFailReason UPDATE_ANCHOR_RESP_DATA_NULL;
    public static final UpdateFailReason UPDATE_ANCHOR_RESP_INVALID;
    public final int reason;

    public static EnumEntries<UpdateFailReason> getEntries() {
        return $ENTRIES;
    }

    public final int getReason() {
        return this.reason;
    }

    public static UpdateFailReason[] values() {
        return (UpdateFailReason[]) $VALUES.clone();
    }

    static {
        UpdateFailReason updateFailReason = new UpdateFailReason("None", 0, 0);
        None = updateFailReason;
        UpdateFailReason updateFailReason2 = new UpdateFailReason("GET_STORE_LIST_PARAMS_INVALID", 1, 1);
        GET_STORE_LIST_PARAMS_INVALID = updateFailReason2;
        UpdateFailReason updateFailReason3 = new UpdateFailReason("GET_STORE_LIST_REQUEST_FAIL", 2, 2);
        GET_STORE_LIST_REQUEST_FAIL = updateFailReason3;
        UpdateFailReason updateFailReason4 = new UpdateFailReason("GET_STORE_LIST_RESP_DATA_NULL", 3, 3);
        GET_STORE_LIST_RESP_DATA_NULL = updateFailReason4;
        UpdateFailReason updateFailReason5 = new UpdateFailReason("AID_IS_INVALID", 4, 4);
        AID_IS_INVALID = updateFailReason5;
        UpdateFailReason updateFailReason6 = new UpdateFailReason("UPDATE_ANCHOR_REQUEST_FAIL", 5, 5);
        UPDATE_ANCHOR_REQUEST_FAIL = updateFailReason6;
        UpdateFailReason updateFailReason7 = new UpdateFailReason("UPDATE_ANCHOR_RESP_INVALID", 6, 6);
        UPDATE_ANCHOR_RESP_INVALID = updateFailReason7;
        UpdateFailReason updateFailReason8 = new UpdateFailReason("ADDRESS_FROM_LBS_INVALID", 7, 7);
        ADDRESS_FROM_LBS_INVALID = updateFailReason8;
        UpdateFailReason updateFailReason9 = new UpdateFailReason("ADDRESS_UPDATE_SDK_FAIL", 8, 8);
        ADDRESS_UPDATE_SDK_FAIL = updateFailReason9;
        UpdateFailReason updateFailReason10 = new UpdateFailReason("GET_STORE_LIST_RESP_LIST_EMPTY", 9, 9);
        GET_STORE_LIST_RESP_LIST_EMPTY = updateFailReason10;
        UpdateFailReason updateFailReason11 = new UpdateFailReason("UPDATE_ANCHOR_RESP_DATA_NULL", 10, 10);
        UPDATE_ANCHOR_RESP_DATA_NULL = updateFailReason11;
        UpdateFailReason[] updateFailReasonArr = {updateFailReason, updateFailReason2, updateFailReason3, updateFailReason4, updateFailReason5, updateFailReason6, updateFailReason7, updateFailReason8, updateFailReason9, updateFailReason10, updateFailReason11};
        $VALUES = updateFailReasonArr;
        $ENTRIES = EnumEntriesKt.enumEntries(updateFailReasonArr);
    }

    public static UpdateFailReason valueOf(String str) {
        return (UpdateFailReason) Enum.valueOf(UpdateFailReason.class, str);
    }

    public UpdateFailReason(String str, int i, int i2) {
        this.reason = i2;
    }
}
