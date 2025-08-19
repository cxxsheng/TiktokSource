package com.ss.android.ugc.aweme.feed.anchor.framework.visibility;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes30.dex */
public final class AnchorInfoValidityCheckResultMsg {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ AnchorInfoValidityCheckResultMsg[] $VALUES;
    public static final AnchorInfoValidityCheckResultMsg CommonAnchorIsNull;
    public static final AnchorInfoValidityCheckResultMsg DetailPageInfoNull;
    public static final AnchorInfoValidityCheckResultMsg OverMaxLength;
    public static final AnchorInfoValidityCheckResultMsg Success;
    public static final AnchorInfoValidityCheckResultMsg WrongContent;
    public final String value;

    public static EnumEntries<AnchorInfoValidityCheckResultMsg> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    public static AnchorInfoValidityCheckResultMsg[] values() {
        return (AnchorInfoValidityCheckResultMsg[]) $VALUES.clone();
    }

    static {
        AnchorInfoValidityCheckResultMsg anchorInfoValidityCheckResultMsg = new AnchorInfoValidityCheckResultMsg("Success", 0, "");
        Success = anchorInfoValidityCheckResultMsg;
        AnchorInfoValidityCheckResultMsg anchorInfoValidityCheckResultMsg2 = new AnchorInfoValidityCheckResultMsg("CommonAnchorIsNull", 1, "common_anchor_is_null");
        CommonAnchorIsNull = anchorInfoValidityCheckResultMsg2;
        AnchorInfoValidityCheckResultMsg anchorInfoValidityCheckResultMsg3 = new AnchorInfoValidityCheckResultMsg("WrongContent", 2, "title_and_desc_is_null");
        WrongContent = anchorInfoValidityCheckResultMsg3;
        AnchorInfoValidityCheckResultMsg anchorInfoValidityCheckResultMsg4 = new AnchorInfoValidityCheckResultMsg("OverMaxLength", 3, "over_max_length");
        OverMaxLength = anchorInfoValidityCheckResultMsg4;
        AnchorInfoValidityCheckResultMsg anchorInfoValidityCheckResultMsg5 = new AnchorInfoValidityCheckResultMsg("DetailPageInfoNull", 4, "detail_page_info_null");
        DetailPageInfoNull = anchorInfoValidityCheckResultMsg5;
        AnchorInfoValidityCheckResultMsg[] anchorInfoValidityCheckResultMsgArr = {anchorInfoValidityCheckResultMsg, anchorInfoValidityCheckResultMsg2, anchorInfoValidityCheckResultMsg3, anchorInfoValidityCheckResultMsg4, anchorInfoValidityCheckResultMsg5};
        $VALUES = anchorInfoValidityCheckResultMsgArr;
        $ENTRIES = EnumEntriesKt.enumEntries(anchorInfoValidityCheckResultMsgArr);
    }

    public static AnchorInfoValidityCheckResultMsg valueOf(String str) {
        return (AnchorInfoValidityCheckResultMsg) Enum.valueOf(AnchorInfoValidityCheckResultMsg.class, str);
    }

    public AnchorInfoValidityCheckResultMsg(String str, int i, String str2) {
        this.value = str2;
    }
}
