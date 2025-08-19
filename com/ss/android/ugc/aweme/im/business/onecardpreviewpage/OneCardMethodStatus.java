package com.ss.android.ugc.aweme.im.business.onecardpreviewpage;

import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes37.dex */
public final class OneCardMethodStatus {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ OneCardMethodStatus[] $VALUES;
    public static final OneCardMethodStatus CONTENT_OBJ_IS_NULL;
    public static final OneCardMethodStatus EXTRA_PARAMS_ERROR;
    public static final OneCardMethodStatus MSG_HAS_NO_CONVERSATION;
    public static final OneCardMethodStatus NORMAL;
    public static final OneCardMethodStatus NO_CONVERSATION;
    public static final OneCardMethodStatus SEND_MSG_FAIL;
    public final int statusCode;
    public final String statusMessage;

    public static EnumEntries<OneCardMethodStatus> getEntries() {
        return $ENTRIES;
    }

    public final int getStatusCode() {
        return this.statusCode;
    }

    public final String getStatusMessage() {
        return this.statusMessage;
    }

    public static OneCardMethodStatus[] values() {
        return (OneCardMethodStatus[]) $VALUES.clone();
    }

    static {
        OneCardMethodStatus oneCardMethodStatus = new OneCardMethodStatus("NORMAL", 0, 0, "");
        NORMAL = oneCardMethodStatus;
        OneCardMethodStatus oneCardMethodStatus2 = new OneCardMethodStatus("EXTRA_PARAMS_ERROR", 1, 300, "extra params has wrong,check it");
        EXTRA_PARAMS_ERROR = oneCardMethodStatus2;
        OneCardMethodStatus oneCardMethodStatus3 = new OneCardMethodStatus("NO_CONVERSATION", 2, 400, "no conversation");
        NO_CONVERSATION = oneCardMethodStatus3;
        OneCardMethodStatus oneCardMethodStatus4 = new OneCardMethodStatus("SEND_MSG_FAIL", 3, LivePhotoEditExperiments.DEFAULT, "send_message_fail");
        SEND_MSG_FAIL = oneCardMethodStatus4;
        OneCardMethodStatus oneCardMethodStatus5 = new OneCardMethodStatus("MSG_HAS_NO_CONVERSATION", 4, 501, "this message has no conversationid");
        MSG_HAS_NO_CONVERSATION = oneCardMethodStatus5;
        OneCardMethodStatus oneCardMethodStatus6 = new OneCardMethodStatus("CONTENT_OBJ_IS_NULL", 5, 502, "content obj is null when sendImMessage");
        CONTENT_OBJ_IS_NULL = oneCardMethodStatus6;
        OneCardMethodStatus[] oneCardMethodStatusArr = {oneCardMethodStatus, oneCardMethodStatus2, oneCardMethodStatus3, oneCardMethodStatus4, oneCardMethodStatus5, oneCardMethodStatus6};
        $VALUES = oneCardMethodStatusArr;
        $ENTRIES = EnumEntriesKt.enumEntries(oneCardMethodStatusArr);
    }

    public static OneCardMethodStatus valueOf(String str) {
        return (OneCardMethodStatus) Enum.valueOf(OneCardMethodStatus.class, str);
    }

    public OneCardMethodStatus(String str, int i, int i2, String str2) {
        this.statusCode = i2;
        this.statusMessage = str2;
    }
}
