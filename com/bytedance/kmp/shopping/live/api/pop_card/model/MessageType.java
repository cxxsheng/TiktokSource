package com.bytedance.kmp.shopping.live.api.pop_card.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes51.dex */
public final class MessageType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ MessageType[] $VALUES;
    public static final MessageType LIVE_MARKETING_MESSAGE;
    public static final MessageType LIVE_POP_MESSAGE;
    public static final MessageType PRODUCT_REFRESH_MESSAGE;
    public final String value;

    public static EnumEntries<MessageType> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    public static MessageType[] values() {
        return (MessageType[]) $VALUES.clone();
    }

    static {
        MessageType messageType = new MessageType("LIVE_POP_MESSAGE", 0, "live.LivePopMessage");
        LIVE_POP_MESSAGE = messageType;
        MessageType messageType2 = new MessageType("PRODUCT_REFRESH_MESSAGE", 1, "live.ProductRefreshMessage");
        PRODUCT_REFRESH_MESSAGE = messageType2;
        MessageType messageType3 = new MessageType("LIVE_MARKETING_MESSAGE", 2, "live.LiveMarketingMessage");
        LIVE_MARKETING_MESSAGE = messageType3;
        MessageType[] messageTypeArr = {messageType, messageType2, messageType3};
        $VALUES = messageTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(messageTypeArr);
    }

    public static MessageType valueOf(String str) {
        return (MessageType) Enum.valueOf(MessageType.class, str);
    }

    public MessageType(String str, int i, String str2) {
        this.value = str2;
    }
}
