package com.bytedance.im.core.utils;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes29.dex */
public final class ImsdkModuleTag implements IIMModuleTag {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ImsdkModuleTag[] $VALUES;
    public static final ImsdkModuleTag CLEAR_CHAT_STORAGE;
    public static final ImsdkModuleTag Group_Member;
    public static final ImsdkModuleTag IMSDK_GENERAL;
    public static final ImsdkModuleTag IM_EXCEPTION_MONITOR;
    public static final ImsdkModuleTag INIT;
    public static final ImsdkModuleTag MESSAGE_LIST;
    public static final ImsdkModuleTag PullUserMsg;
    public static final ImsdkModuleTag Recover_Msg;
    public static final ImsdkModuleTag SESSION_LIST;
    public static final ImsdkModuleTag ThreadMessageModel;
    public static final ImsdkModuleTag ThreadModel;
    public static final ImsdkModuleTag UNREAD;
    public final String tag;

    public static EnumEntries<ImsdkModuleTag> getEntries() {
        return $ENTRIES;
    }

    @Override // com.bytedance.im.core.utils.IIMModuleTag
    public String getTag() {
        return this.tag;
    }

    public static ImsdkModuleTag[] values() {
        return (ImsdkModuleTag[]) $VALUES.clone();
    }

    static {
        ImsdkModuleTag imsdkModuleTag = new ImsdkModuleTag("INIT", 0, "SdkInit");
        INIT = imsdkModuleTag;
        ImsdkModuleTag imsdkModuleTag2 = new ImsdkModuleTag("PullUserMsg", 1, "PullUserMsg");
        PullUserMsg = imsdkModuleTag2;
        ImsdkModuleTag imsdkModuleTag3 = new ImsdkModuleTag("SESSION_LIST", 2, "Session_List");
        SESSION_LIST = imsdkModuleTag3;
        ImsdkModuleTag imsdkModuleTag4 = new ImsdkModuleTag("IMSDK_GENERAL", 3, "IM_SDK");
        IMSDK_GENERAL = imsdkModuleTag4;
        ImsdkModuleTag imsdkModuleTag5 = new ImsdkModuleTag("MESSAGE_LIST", 4, "Message_List");
        MESSAGE_LIST = imsdkModuleTag5;
        ImsdkModuleTag imsdkModuleTag6 = new ImsdkModuleTag("UNREAD", 5, "UnRead_SDK");
        UNREAD = imsdkModuleTag6;
        ImsdkModuleTag imsdkModuleTag7 = new ImsdkModuleTag("Group_Member", 6, "Group_Member");
        Group_Member = imsdkModuleTag7;
        ImsdkModuleTag imsdkModuleTag8 = new ImsdkModuleTag("ThreadModel", 7, "ThreadModel");
        ThreadModel = imsdkModuleTag8;
        ImsdkModuleTag imsdkModuleTag9 = new ImsdkModuleTag("ThreadMessageModel", 8, "ThreadMessageModel");
        ThreadMessageModel = imsdkModuleTag9;
        ImsdkModuleTag imsdkModuleTag10 = new ImsdkModuleTag("IM_EXCEPTION_MONITOR", 9, "im_exception_monitor");
        IM_EXCEPTION_MONITOR = imsdkModuleTag10;
        ImsdkModuleTag imsdkModuleTag11 = new ImsdkModuleTag("CLEAR_CHAT_STORAGE", 10, "clear_chat_storage");
        CLEAR_CHAT_STORAGE = imsdkModuleTag11;
        ImsdkModuleTag imsdkModuleTag12 = new ImsdkModuleTag("Recover_Msg", 11, "Recover_Msg");
        Recover_Msg = imsdkModuleTag12;
        ImsdkModuleTag[] imsdkModuleTagArr = {imsdkModuleTag, imsdkModuleTag2, imsdkModuleTag3, imsdkModuleTag4, imsdkModuleTag5, imsdkModuleTag6, imsdkModuleTag7, imsdkModuleTag8, imsdkModuleTag9, imsdkModuleTag10, imsdkModuleTag11, imsdkModuleTag12};
        $VALUES = imsdkModuleTagArr;
        $ENTRIES = EnumEntriesKt.enumEntries(imsdkModuleTagArr);
    }

    public static ImsdkModuleTag valueOf(String str) {
        return (ImsdkModuleTag) Enum.valueOf(ImsdkModuleTag.class, str);
    }

    public ImsdkModuleTag(String str, int i, String str2) {
        this.tag = str2;
    }
}
