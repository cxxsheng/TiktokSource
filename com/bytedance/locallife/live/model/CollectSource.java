package com.bytedance.locallife.live.model;

/* loaded from: classes48.dex */
public enum CollectSource {
    ShortTouchBigCard(1),
    ShortTouchSmallCard(2),
    ShortTouchWindowBtn(3),
    AggCard(4),
    ComponentCardBtn(5),
    ComponentCardContent(6),
    ShowingCardBtn(7),
    ShowingCardContent(8);

    public final int value;

    public final int getValue() {
        return this.value;
    }

    CollectSource(int i) {
        this.value = i;
    }
}
