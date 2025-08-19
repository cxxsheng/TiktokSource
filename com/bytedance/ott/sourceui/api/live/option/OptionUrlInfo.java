package com.bytedance.ott.sourceui.api.live.option;

/* loaded from: classes48.dex */
public final class OptionUrlInfo {
    public final String feedBackUrl;
    public final String guideUrl;
    public final String helpUrl;
    public final Boolean isShowFeedback;

    public final String getFeedBackUrl() {
        return this.feedBackUrl;
    }

    public final String getGuideUrl() {
        return this.guideUrl;
    }

    public final String getHelpUrl() {
        return this.helpUrl;
    }

    public final Boolean isShowFeedback() {
        return this.isShowFeedback;
    }

    public OptionUrlInfo() {
        this(null, null, null, null);
    }

    public OptionUrlInfo(String str, String str2, String str3, Boolean bool) {
        this.guideUrl = str;
        this.helpUrl = str2;
        this.feedBackUrl = str3;
        this.isShowFeedback = bool;
    }
}
