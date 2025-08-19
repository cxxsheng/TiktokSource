package com.ss.android.ugc.aweme.im.business.chat.root.components.panel;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class ChatPopStrategy {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ChatPopStrategy[] $VALUES;
    public static final ChatPopStrategy CloneXTips;
    public static final ChatPopStrategy Coupon;
    public static final ChatPopStrategy LiveAdvance;
    public static final ChatPopStrategy NewInteractiveEmojiActive;
    public static final ChatPopStrategy SeeOnce;
    public static final ChatPopStrategy ShareCommodity;
    public static final ChatPopStrategy StrangerCanSendPicture;
    public static final ChatPopStrategy TextSeeOnce;
    public final int priority;

    public static EnumEntries<ChatPopStrategy> getEntries() {
        return $ENTRIES;
    }

    public final int getPriority() {
        return this.priority;
    }

    public static ChatPopStrategy[] values() {
        return (ChatPopStrategy[]) $VALUES.clone();
    }

    static {
        ChatPopStrategy chatPopStrategy = new ChatPopStrategy("StrangerCanSendPicture", 0, 0);
        StrangerCanSendPicture = chatPopStrategy;
        ChatPopStrategy chatPopStrategy2 = new ChatPopStrategy("Coupon", 1, 1);
        Coupon = chatPopStrategy2;
        ChatPopStrategy chatPopStrategy3 = new ChatPopStrategy("LiveAdvance", 2, 2);
        LiveAdvance = chatPopStrategy3;
        ChatPopStrategy chatPopStrategy4 = new ChatPopStrategy("SeeOnce", 3, 3);
        SeeOnce = chatPopStrategy4;
        ChatPopStrategy chatPopStrategy5 = new ChatPopStrategy("ShareCommodity", 4, 4);
        ShareCommodity = chatPopStrategy5;
        ChatPopStrategy chatPopStrategy6 = new ChatPopStrategy("NewInteractiveEmojiActive", 5, 5);
        NewInteractiveEmojiActive = chatPopStrategy6;
        ChatPopStrategy chatPopStrategy7 = new ChatPopStrategy("TextSeeOnce", 6, 6);
        TextSeeOnce = chatPopStrategy7;
        ChatPopStrategy chatPopStrategy8 = new ChatPopStrategy("CloneXTips", 7, 7);
        CloneXTips = chatPopStrategy8;
        ChatPopStrategy[] chatPopStrategyArr = {chatPopStrategy, chatPopStrategy2, chatPopStrategy3, chatPopStrategy4, chatPopStrategy5, chatPopStrategy6, chatPopStrategy7, chatPopStrategy8};
        $VALUES = chatPopStrategyArr;
        $ENTRIES = EnumEntriesKt.enumEntries(chatPopStrategyArr);
    }

    public static ChatPopStrategy valueOf(String str) {
        return (ChatPopStrategy) Enum.valueOf(ChatPopStrategy.class, str);
    }

    public ChatPopStrategy(String str, int i, int i2) {
        this.priority = i2;
    }
}
