package com.ss.android.ugc.aweme.im.sdk.chat.platform;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes6.dex */
public final class MessageMenu {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ MessageMenu[] $VALUES;
    public static final MessageMenu Delete;
    public static final MessageMenu Like;
    public static final MessageMenu MultiChoose;
    public static final MessageMenu Recall;
    public static final MessageMenu Reply;
    public static final MessageMenu Report;
    public static final MessageMenu Share;
    public static final MessageMenu Top;
    public final int type;

    public static EnumEntries<MessageMenu> getEntries() {
        return $ENTRIES;
    }

    public final int getType() {
        return this.type;
    }

    public static MessageMenu[] values() {
        return (MessageMenu[]) $VALUES.clone();
    }

    static {
        MessageMenu messageMenu = new MessageMenu("Delete", 0, 0);
        Delete = messageMenu;
        MessageMenu messageMenu2 = new MessageMenu("Like", 1, 1);
        Like = messageMenu2;
        MessageMenu messageMenu3 = new MessageMenu("Report", 2, 2);
        Report = messageMenu3;
        MessageMenu messageMenu4 = new MessageMenu("Recall", 3, 3);
        Recall = messageMenu4;
        MessageMenu messageMenu5 = new MessageMenu("Reply", 4, 4);
        Reply = messageMenu5;
        MessageMenu messageMenu6 = new MessageMenu("Share", 5, 5);
        Share = messageMenu6;
        MessageMenu messageMenu7 = new MessageMenu("MultiChoose", 6, 6);
        MultiChoose = messageMenu7;
        MessageMenu messageMenu8 = new MessageMenu("Top", 7, 7);
        Top = messageMenu8;
        MessageMenu[] messageMenuArr = {messageMenu, messageMenu2, messageMenu3, messageMenu4, messageMenu5, messageMenu6, messageMenu7, messageMenu8};
        $VALUES = messageMenuArr;
        $ENTRIES = EnumEntriesKt.enumEntries(messageMenuArr);
    }

    public static MessageMenu valueOf(String str) {
        return (MessageMenu) Enum.valueOf(MessageMenu.class, str);
    }

    public MessageMenu(String str, int i, int i2) {
        this.type = i2;
    }
}
