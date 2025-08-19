package com.ss.android.ugc.aweme.im.sdk.group.viewmodel;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes54.dex */
public final class ChatVideoMemberType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ChatVideoMemberType[] $VALUES;
    public static final ChatVideoMemberType ACTIVE;
    public static final ChatVideoMemberType IN_CHAT_GROUP;
    public static final ChatVideoMemberType IN_ROOM;
    public static final ChatVideoMemberType RECENT;
    public static final ChatVideoMemberType REST;
    public static final ChatVideoMemberType SEARCH;
    public static final ChatVideoMemberType UNDEFINE;
    public final int value;

    public static EnumEntries<ChatVideoMemberType> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static ChatVideoMemberType[] values() {
        return (ChatVideoMemberType[]) $VALUES.clone();
    }

    static {
        ChatVideoMemberType chatVideoMemberType = new ChatVideoMemberType("UNDEFINE", 0, 0);
        UNDEFINE = chatVideoMemberType;
        ChatVideoMemberType chatVideoMemberType2 = new ChatVideoMemberType("IN_ROOM", 1, 1);
        IN_ROOM = chatVideoMemberType2;
        ChatVideoMemberType chatVideoMemberType3 = new ChatVideoMemberType("IN_CHAT_GROUP", 2, 2);
        IN_CHAT_GROUP = chatVideoMemberType3;
        ChatVideoMemberType chatVideoMemberType4 = new ChatVideoMemberType("ACTIVE", 3, 3);
        ACTIVE = chatVideoMemberType4;
        ChatVideoMemberType chatVideoMemberType5 = new ChatVideoMemberType("REST", 4, 4);
        REST = chatVideoMemberType5;
        ChatVideoMemberType chatVideoMemberType6 = new ChatVideoMemberType("RECENT", 5, 5);
        RECENT = chatVideoMemberType6;
        ChatVideoMemberType chatVideoMemberType7 = new ChatVideoMemberType("SEARCH", 6, 6);
        SEARCH = chatVideoMemberType7;
        ChatVideoMemberType[] chatVideoMemberTypeArr = {chatVideoMemberType, chatVideoMemberType2, chatVideoMemberType3, chatVideoMemberType4, chatVideoMemberType5, chatVideoMemberType6, chatVideoMemberType7};
        $VALUES = chatVideoMemberTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(chatVideoMemberTypeArr);
    }

    public static ChatVideoMemberType valueOf(String str) {
        return (ChatVideoMemberType) Enum.valueOf(ChatVideoMemberType.class, str);
    }

    public ChatVideoMemberType(String str, int i, int i2) {
        this.value = i2;
    }
}
