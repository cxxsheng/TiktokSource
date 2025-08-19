package com.bytedance.kmp.shopping.live.api.pop_card.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes54.dex */
public final class CardScene {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ CardScene[] $VALUES;
    public static final CardScene ACTION;
    public static final CardScene ENTER_ROOM;
    public static final CardScene MARKETING_MESSAGE;
    public static final CardScene NAN;
    public static final CardScene POP_MESSAGE;
    public static final CardScene REFRESH_MESSAGE;
    public final int value;

    public static EnumEntries<CardScene> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static CardScene[] values() {
        return (CardScene[]) $VALUES.clone();
    }

    static {
        CardScene cardScene = new CardScene("NAN", 0, 0);
        NAN = cardScene;
        CardScene cardScene2 = new CardScene("ENTER_ROOM", 1, 1);
        ENTER_ROOM = cardScene2;
        CardScene cardScene3 = new CardScene("POP_MESSAGE", 2, 2);
        POP_MESSAGE = cardScene3;
        CardScene cardScene4 = new CardScene("REFRESH_MESSAGE", 3, 3);
        REFRESH_MESSAGE = cardScene4;
        CardScene cardScene5 = new CardScene("MARKETING_MESSAGE", 4, 4);
        MARKETING_MESSAGE = cardScene5;
        CardScene cardScene6 = new CardScene("ACTION", 5, 5);
        ACTION = cardScene6;
        CardScene[] cardSceneArr = {cardScene, cardScene2, cardScene3, cardScene4, cardScene5, cardScene6};
        $VALUES = cardSceneArr;
        $ENTRIES = EnumEntriesKt.enumEntries(cardSceneArr);
    }

    public static CardScene valueOf(String str) {
        return (CardScene) Enum.valueOf(CardScene.class, str);
    }

    public CardScene(String str, int i, int i2) {
        this.value = i2;
    }
}
