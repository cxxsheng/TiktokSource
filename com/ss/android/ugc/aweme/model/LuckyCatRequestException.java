package com.ss.android.ugc.aweme.model;

/* loaded from: classes42.dex */
public final class LuckyCatRequestException extends Exception {
    public final int errorNumber;
    public final String errorTips;
    public final String giftPanelDesc;
    public final int scoreBalance;
    public final boolean showInteractionGiftTab;

    public final int getErrorNumber() {
        return this.errorNumber;
    }

    public final String getErrorTips() {
        return this.errorTips;
    }

    public final String getGiftPanelDesc() {
        return this.giftPanelDesc;
    }

    public final int getScoreBalance() {
        return this.scoreBalance;
    }

    public final boolean getShowInteractionGiftTab() {
        return this.showInteractionGiftTab;
    }

    public LuckyCatRequestException() {
        this(-1, null, 0, "", false);
    }

    public LuckyCatRequestException(int i, String str, int i2, String str2, boolean z) {
        this.errorNumber = i;
        this.errorTips = str;
        this.scoreBalance = i2;
        this.giftPanelDesc = str2;
        this.showInteractionGiftTab = z;
    }
}
