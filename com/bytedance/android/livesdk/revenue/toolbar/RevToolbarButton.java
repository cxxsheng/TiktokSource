package com.bytedance.android.livesdk.revenue.toolbar;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes39.dex */
public final class RevToolbarButton {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ RevToolbarButton[] $VALUES;
    public static final RevToolbarButton BroadCastGift;
    public static final RevToolbarButton CashExchange;
    public static final RevToolbarButton FastGift;
    public static final RevToolbarButton Gift;
    public static final RevToolbarButton GiftAnimation;
    public static final RevToolbarButton GiftEffect;
    public static final RevToolbarButton INTERACTION;
    public static final RevToolbarButton InteractGame;
    public static final RevToolbarButton InteractGift;
    public static final RevToolbarButton Lottery;
    public static final RevToolbarButton More;
    public static final RevToolbarButton PK;
    public static final RevToolbarButton TreasureBox;
    public static final RevToolbarButton Vote;

    public static EnumEntries<RevToolbarButton> getEntries() {
        return $ENTRIES;
    }

    public static RevToolbarButton[] values() {
        return (RevToolbarButton[]) $VALUES.clone();
    }

    static {
        RevToolbarButton revToolbarButton = new RevToolbarButton("PK", 0);
        PK = revToolbarButton;
        RevToolbarButton revToolbarButton2 = new RevToolbarButton("Vote", 1);
        Vote = revToolbarButton2;
        RevToolbarButton revToolbarButton3 = new RevToolbarButton("InteractGame", 2);
        InteractGame = revToolbarButton3;
        RevToolbarButton revToolbarButton4 = new RevToolbarButton("Lottery", 3);
        Lottery = revToolbarButton4;
        RevToolbarButton revToolbarButton5 = new RevToolbarButton("Gift", 4);
        Gift = revToolbarButton5;
        RevToolbarButton revToolbarButton6 = new RevToolbarButton("BroadCastGift", 5);
        BroadCastGift = revToolbarButton6;
        RevToolbarButton revToolbarButton7 = new RevToolbarButton("GiftAnimation", 6);
        GiftAnimation = revToolbarButton7;
        RevToolbarButton revToolbarButton8 = new RevToolbarButton("FastGift", 7);
        FastGift = revToolbarButton8;
        RevToolbarButton revToolbarButton9 = new RevToolbarButton("More", 8);
        More = revToolbarButton9;
        RevToolbarButton revToolbarButton10 = new RevToolbarButton("GiftEffect", 9);
        GiftEffect = revToolbarButton10;
        RevToolbarButton revToolbarButton11 = new RevToolbarButton("INTERACTION", 10);
        INTERACTION = revToolbarButton11;
        RevToolbarButton revToolbarButton12 = new RevToolbarButton("CashExchange", 11);
        CashExchange = revToolbarButton12;
        RevToolbarButton revToolbarButton13 = new RevToolbarButton("InteractGift", 12);
        InteractGift = revToolbarButton13;
        RevToolbarButton revToolbarButton14 = new RevToolbarButton("TreasureBox", 13);
        TreasureBox = revToolbarButton14;
        RevToolbarButton[] revToolbarButtonArr = {revToolbarButton, revToolbarButton2, revToolbarButton3, revToolbarButton4, revToolbarButton5, revToolbarButton6, revToolbarButton7, revToolbarButton8, revToolbarButton9, revToolbarButton10, revToolbarButton11, revToolbarButton12, revToolbarButton13, revToolbarButton14};
        $VALUES = revToolbarButtonArr;
        $ENTRIES = EnumEntriesKt.enumEntries(revToolbarButtonArr);
    }

    public static RevToolbarButton valueOf(String str) {
        return (RevToolbarButton) Enum.valueOf(RevToolbarButton.class, str);
    }

    public RevToolbarButton(String str, int i) {
    }
}
