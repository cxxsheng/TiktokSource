package com.ss.android.ugc.aweme.im.service.model;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes29.dex */
public final class ChatRoomEnterType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ChatRoomEnterType[] $VALUES;
    public static final ChatRoomEnterType TypeConsult;
    public static final ChatRoomEnterType TypeEnterprise;
    public static final ChatRoomEnterType TypeFormatSingle;
    public static final ChatRoomEnterType TypeFriend;
    public static final ChatRoomEnterType TypeGroup;
    public static final ChatRoomEnterType TypeStranger;
    public static final ChatRoomEnterType TypeThread;
    public final int intValue;
    public final String value;

    public static EnumEntries<ChatRoomEnterType> getEntries() {
        return $ENTRIES;
    }

    public final int getIntValue() {
        return this.intValue;
    }

    public final String getValue() {
        return this.value;
    }

    public static ChatRoomEnterType[] values() {
        return (ChatRoomEnterType[]) $VALUES.clone();
    }

    static {
        ChatRoomEnterType chatRoomEnterType = new ChatRoomEnterType("TypeFriend", 0, "0", 0);
        TypeFriend = chatRoomEnterType;
        ChatRoomEnterType chatRoomEnterType2 = new ChatRoomEnterType("TypeGroup", 1, ProfileManager.VERSION, 1);
        TypeGroup = chatRoomEnterType2;
        ChatRoomEnterType chatRoomEnterType3 = new ChatRoomEnterType("TypeStranger", 2, "2", 2);
        TypeStranger = chatRoomEnterType3;
        ChatRoomEnterType chatRoomEnterType4 = new ChatRoomEnterType("TypeEnterprise", 3, "3", 3);
        TypeEnterprise = chatRoomEnterType4;
        ChatRoomEnterType chatRoomEnterType5 = new ChatRoomEnterType("TypeConsult", 4, "5", 5);
        TypeConsult = chatRoomEnterType5;
        ChatRoomEnterType chatRoomEnterType6 = new ChatRoomEnterType("TypeThread", 5, "6", 6);
        TypeThread = chatRoomEnterType6;
        ChatRoomEnterType chatRoomEnterType7 = new ChatRoomEnterType("TypeFormatSingle", 6, GeckoXAdapter.DEFAULT_BUCKET_ID, 9);
        TypeFormatSingle = chatRoomEnterType7;
        ChatRoomEnterType[] chatRoomEnterTypeArr = {chatRoomEnterType, chatRoomEnterType2, chatRoomEnterType3, chatRoomEnterType4, chatRoomEnterType5, chatRoomEnterType6, chatRoomEnterType7};
        $VALUES = chatRoomEnterTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(chatRoomEnterTypeArr);
    }

    public static ChatRoomEnterType valueOf(String str) {
        return (ChatRoomEnterType) Enum.valueOf(ChatRoomEnterType.class, str);
    }

    public ChatRoomEnterType(String str, int i, String str2, int i2) {
        this.value = str2;
        this.intValue = i2;
    }
}
