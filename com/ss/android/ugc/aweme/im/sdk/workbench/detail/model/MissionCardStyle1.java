package com.ss.android.ugc.aweme.im.sdk.workbench.detail.model;

import com.google.gson.annotations.SerializedName;
import java.util.List;

/* loaded from: classes38.dex */
public final class MissionCardStyle1 extends AbsMissionCardStyle {

    @SerializedName("attribute_infos")
    public List<AttributeBody> attributeList;

    @SerializedName("button_text")
    public String buttonText;

    @SerializedName("attention_attribute_info")
    public AttributeBody firstAttribute;

    @SerializedName("mission_icon")
    public String missionIcon;

    @SerializedName("sub_title")
    public String subTitle;

    public final List<AttributeBody> getAttributeList() {
        return this.attributeList;
    }

    public final String getButtonText() {
        return this.buttonText;
    }

    public final AttributeBody getFirstAttribute() {
        return this.firstAttribute;
    }

    public final String getMissionIcon() {
        return this.missionIcon;
    }

    public final String getSubTitle() {
        return this.subTitle;
    }

    public final void setAttributeList(List<AttributeBody> list) {
        this.attributeList = list;
    }

    public final void setButtonText(String str) {
        this.buttonText = str;
    }

    public final void setFirstAttribute(AttributeBody attributeBody) {
        this.firstAttribute = attributeBody;
    }

    public final void setMissionIcon(String str) {
        this.missionIcon = str;
    }

    public final void setSubTitle(String str) {
        this.subTitle = str;
    }
}
