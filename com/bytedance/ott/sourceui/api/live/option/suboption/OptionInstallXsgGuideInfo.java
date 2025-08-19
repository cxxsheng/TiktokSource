package com.bytedance.ott.sourceui.api.live.option.suboption;

import java.util.List;

/* loaded from: classes42.dex */
public final class OptionInstallXsgGuideInfo {
    public final String desc;
    public final String descColor;
    public final String iconUrl;
    public final String installGuideUrl;
    public final List<OptionLabelInfo> labelInfoList;
    public final String landscapeBackgroundImageUrl;
    public final String portraitBackgroundImageUrl;

    public final String getDesc() {
        return this.desc;
    }

    public final String getDescColor() {
        return this.descColor;
    }

    public final String getIconUrl() {
        return this.iconUrl;
    }

    public final String getInstallGuideUrl() {
        return this.installGuideUrl;
    }

    public final List<OptionLabelInfo> getLabelInfoList() {
        return this.labelInfoList;
    }

    public final String getLandscapeBackgroundImageUrl() {
        return this.landscapeBackgroundImageUrl;
    }

    public final String getPortraitBackgroundImageUrl() {
        return this.portraitBackgroundImageUrl;
    }

    public OptionInstallXsgGuideInfo() {
        this(null, null, null, null, null, null, null);
    }

    public OptionInstallXsgGuideInfo(String str, String str2, String str3, String str4, String str5, List<OptionLabelInfo> list, String str6) {
        this.portraitBackgroundImageUrl = str;
        this.landscapeBackgroundImageUrl = str2;
        this.desc = str3;
        this.descColor = str4;
        this.iconUrl = str5;
        this.labelInfoList = list;
        this.installGuideUrl = str6;
    }
}
