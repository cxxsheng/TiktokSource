package com.ss.android.ugc.aweme.global.config.settings.pojo;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public final class SideBarCaption {

    @SerializedName("side_card_id")
    public final String businessId;

    @SerializedName("component_id")
    public final String componentId;

    @SerializedName("icon_dark_url")
    public String darkIcon;

    @SerializedName("icon_light_url")
    public String lightIcon;

    @SerializedName("schema")
    public final String schema;

    @SerializedName("text")
    public String text;

    public final SideBarCaption copy(String str, String str2, String str3, String str4, String str5, String str6) {
        return new SideBarCaption(str, str2, str3, str4, str5, str6);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SideBarCaption)) {
            return false;
        }
        SideBarCaption sideBarCaption = (SideBarCaption) obj;
        return Intrinsics.areEqual(this.lightIcon, sideBarCaption.lightIcon) && Intrinsics.areEqual(this.darkIcon, sideBarCaption.darkIcon) && Intrinsics.areEqual(this.text, sideBarCaption.text) && Intrinsics.areEqual(this.businessId, sideBarCaption.businessId) && Intrinsics.areEqual(this.componentId, sideBarCaption.componentId) && Intrinsics.areEqual(this.schema, sideBarCaption.schema);
    }

    public int hashCode() {
        String str = this.lightIcon;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.darkIcon;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.text;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.businessId;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.componentId;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.schema;
        return iHashCode5 + (str6 != null ? str6.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SideBarCaption(lightIcon=");
        sb.append(this.lightIcon);
        sb.append(", darkIcon=");
        sb.append(this.darkIcon);
        sb.append(", text=");
        sb.append(this.text);
        sb.append(", businessId=");
        sb.append(this.businessId);
        sb.append(", componentId=");
        sb.append(this.componentId);
        sb.append(", schema=");
        sb.append(this.schema);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getBusinessId() {
        return this.businessId;
    }

    public final String getComponentId() {
        return this.componentId;
    }

    public final String getDarkIcon() {
        return this.darkIcon;
    }

    public final String getLightIcon() {
        return this.lightIcon;
    }

    public final String getSchema() {
        return this.schema;
    }

    public final String getText() {
        return this.text;
    }

    public SideBarCaption() {
        this(null, null, null, null, null, null);
    }

    public final boolean isValid() {
        if (StringExtKt.isNotNullOrEmpty(this.text) && StringExtKt.isNotNullOrEmpty(this.businessId) && StringExtKt.isNotNullOrEmpty(this.componentId) && StringExtKt.isNotNullOrEmpty(this.schema)) {
            return true;
        }
        return false;
    }

    public final void setDarkIcon(String str) {
        this.darkIcon = str;
    }

    public final void setLightIcon(String str) {
        this.lightIcon = str;
    }

    public final void setText(String str) {
        this.text = str;
    }

    public SideBarCaption(String str, String str2, String str3, String str4, String str5, String str6) {
        this.lightIcon = str;
        this.darkIcon = str2;
        this.text = str3;
        this.businessId = str4;
        this.componentId = str5;
        this.schema = str6;
    }
}
