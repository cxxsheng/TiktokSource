package com.ss.android.ugc.aweme.utils.netdowngrade;

import X.C2248361CsZ;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes44.dex */
public final class IMNetSceneTag {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ IMNetSceneTag[] $VALUES;
    public static final IMNetSceneTag CHATROOM;
    public static final C2248361CsZ Companion;
    public static final IMNetSceneTag MESSAGE_TAB;
    public static final IMNetSceneTag OTHER;
    public final String[] clientTag;
    public final String tagValue;

    public static EnumEntries<IMNetSceneTag> getEntries() {
        return $ENTRIES;
    }

    public final String[] getClientTag() {
        return this.clientTag;
    }

    public final String getTagValue() {
        return this.tagValue;
    }

    public static IMNetSceneTag[] values() {
        return (IMNetSceneTag[]) $VALUES.clone();
    }

    static {
        IMNetSceneTag iMNetSceneTag = new IMNetSceneTag("CHATROOM", 0, "chatroom", new String[]{"chat_room", "half_room", "chat_room_half"});
        CHATROOM = iMNetSceneTag;
        IMNetSceneTag iMNetSceneTag2 = new IMNetSceneTag("MESSAGE_TAB", 1, "msg_tab", new String[]{"message_list"});
        MESSAGE_TAB = iMNetSceneTag2;
        IMNetSceneTag iMNetSceneTag3 = new IMNetSceneTag("OTHER", 2, "other", null);
        OTHER = iMNetSceneTag3;
        IMNetSceneTag[] iMNetSceneTagArr = {iMNetSceneTag, iMNetSceneTag2, iMNetSceneTag3};
        $VALUES = iMNetSceneTagArr;
        $ENTRIES = EnumEntriesKt.enumEntries(iMNetSceneTagArr);
        Companion = new C2248361CsZ();
    }

    public static IMNetSceneTag valueOf(String str) {
        return (IMNetSceneTag) Enum.valueOf(IMNetSceneTag.class, str);
    }

    public final boolean isMatch(String str) {
        if (str == null || str.length() == 0) {
            return true;
        }
        return Intrinsics.areEqual(this.tagValue, str);
    }

    public IMNetSceneTag(String str, int i, String str2, String[] strArr) {
        this.tagValue = str2;
        this.clientTag = strArr;
    }
}
