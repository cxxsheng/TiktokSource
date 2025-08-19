package com.bytedance.ott.sourceui.api.live.option.suboption;

/* loaded from: classes48.dex */
public final class OptionControlViewBackgroundInfo {
    public final OptionViewBackgroundInfo backgroundInfo;
    public final String castFailedDesc;
    public final String tvImageUrl;

    public final OptionViewBackgroundInfo getBackgroundInfo() {
        return this.backgroundInfo;
    }

    public final String getCastFailedDesc() {
        return this.castFailedDesc;
    }

    public final String getTvImageUrl() {
        return this.tvImageUrl;
    }

    public OptionControlViewBackgroundInfo() {
        this(null, null, null);
    }

    public OptionControlViewBackgroundInfo(OptionViewBackgroundInfo optionViewBackgroundInfo, String str, String str2) {
        this.backgroundInfo = optionViewBackgroundInfo;
        this.tvImageUrl = str;
        this.castFailedDesc = str2;
    }
}
