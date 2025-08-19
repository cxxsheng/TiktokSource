package com.minigame.merge.miniapp.feedwidget;

/* loaded from: classes4.dex */
public enum FeedShowAirRule {
    DEFAULT(0),
    TARGET_USER_AND_AD_AND_EXIT_GAME(1),
    TARGET_USER_AND_AD_AND_PLAY_AND_EXIT_GAME(2),
    EXIT_GAME(3),
    PLAY_AND_EXIT_GAME(4);

    public final int rule;

    public final int getRule() {
        return this.rule;
    }

    FeedShowAirRule(int i) {
        this.rule = i;
    }
}
