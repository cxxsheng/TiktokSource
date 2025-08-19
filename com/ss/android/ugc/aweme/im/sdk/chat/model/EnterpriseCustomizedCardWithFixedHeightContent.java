package com.ss.android.ugc.aweme.im.sdk.chat.model;

import X.AbstractC575740MbJ;
import X.C579550MhS;
import android.os.Bundle;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class EnterpriseCustomizedCardWithFixedHeightContent extends EnterpriseIMBaseContent {
    public static final Companion Companion = new Companion();

    @SerializedName("ad_extra_data")
    public final String adExtraData;

    @SerializedName("android_height")
    public final int androidHeight;

    @SerializedName("component_id")
    public final String componentId;

    @SerializedName("component_type")
    public final String componentType;

    @SerializedName("data")
    public final String data;

    @SerializedName("height")
    public final int height;

    @SerializedName("position")
    public final Integer position;

    @SerializedName("push_detail")
    public final String pushDetail;

    @SerializedName("template")
    public final String template;

    public final EnterpriseCustomizedCardWithFixedHeightContent copy(int i, int i2, String str, String str2, String str3, String str4, String str5, Integer num, String str6) {
        return new EnterpriseCustomizedCardWithFixedHeightContent(i, i2, str, str2, str3, str4, str5, num, str6);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof EnterpriseCustomizedCardWithFixedHeightContent)) {
            return false;
        }
        EnterpriseCustomizedCardWithFixedHeightContent enterpriseCustomizedCardWithFixedHeightContent = (EnterpriseCustomizedCardWithFixedHeightContent) obj;
        return this.height == enterpriseCustomizedCardWithFixedHeightContent.height && this.androidHeight == enterpriseCustomizedCardWithFixedHeightContent.androidHeight && Intrinsics.areEqual(this.pushDetail, enterpriseCustomizedCardWithFixedHeightContent.pushDetail) && Intrinsics.areEqual(this.template, enterpriseCustomizedCardWithFixedHeightContent.template) && Intrinsics.areEqual(this.data, enterpriseCustomizedCardWithFixedHeightContent.data) && Intrinsics.areEqual(this.componentType, enterpriseCustomizedCardWithFixedHeightContent.componentType) && Intrinsics.areEqual(this.componentId, enterpriseCustomizedCardWithFixedHeightContent.componentId) && Intrinsics.areEqual(this.position, enterpriseCustomizedCardWithFixedHeightContent.position) && Intrinsics.areEqual(this.adExtraData, enterpriseCustomizedCardWithFixedHeightContent.adExtraData);
    }

    public int hashCode() {
        int i = ((this.height * 31) + this.androidHeight) * 31;
        String str = this.pushDetail;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.template;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.data;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.componentType;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.componentId;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        Integer num = this.position;
        int iHashCode6 = (iHashCode5 + (num == null ? 0 : num.hashCode())) * 31;
        String str6 = this.adExtraData;
        return iHashCode6 + (str6 != null ? str6.hashCode() : 0);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent
    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("EnterpriseCustomizedCardWithFixedHeightContent(height=");
        sb.append(this.height);
        sb.append(", androidHeight=");
        sb.append(this.androidHeight);
        sb.append(", pushDetail=");
        sb.append(this.pushDetail);
        sb.append(", template=");
        sb.append(this.template);
        sb.append(", data=");
        sb.append(this.data);
        sb.append(", componentType=");
        sb.append(this.componentType);
        sb.append(", componentId=");
        sb.append(this.componentId);
        sb.append(", position=");
        sb.append(this.position);
        sb.append(", adExtraData=");
        sb.append(this.adExtraData);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getAdExtraData() {
        return this.adExtraData;
    }

    public final int getAndroidHeight() {
        return this.androidHeight;
    }

    public final String getComponentId() {
        return this.componentId;
    }

    public final String getComponentType() {
        return this.componentType;
    }

    public final String getData() {
        return this.data;
    }

    public final int getHeight() {
        return this.height;
    }

    public final Integer getPosition() {
        return this.position;
    }

    public final String getPushDetail() {
        return this.pushDetail;
    }

    public final String getTemplate() {
        return this.template;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.model.EnterpriseIMBaseContent
    public AbstractC575740MbJ fromIMContent() {
        return new C579550MhS(this.androidHeight);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent
    public String getMsgHint() {
        String str = this.pushDetail;
        if (str == null) {
            return "";
        }
        return str;
    }

    public EnterpriseCustomizedCardWithFixedHeightContent() {
        this(0, 0, null, null, null, null, null, null, null);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent
    public SharePackage generateSharePackage() {
        SharePackage.Builder builder = new SharePackage.Builder();
        builder.itemType("enterprise_fixed_height");
        builder.getClass();
        SharePackage sharePackage = new SharePackage(builder);
        Bundle extras = sharePackage.getExtras();
        extras.putSerializable("height", Integer.valueOf(this.height));
        extras.putSerializable("android_height", Integer.valueOf(this.androidHeight));
        extras.putSerializable("push_detail", this.pushDetail);
        extras.putSerializable("template", this.template);
        extras.putSerializable("data", this.data);
        extras.putSerializable("component_type", this.componentType);
        extras.putSerializable("component_id", this.componentId);
        extras.putSerializable("position", this.position);
        extras.putSerializable("ad_extra_data", this.adExtraData);
        return sharePackage;
    }

    public static final class Companion {
        public final EnterpriseCustomizedCardWithFixedHeightContent fromSharePackage(SharePackage sharePackage) {
            Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
            return new EnterpriseCustomizedCardWithFixedHeightContent(sharePackage.getExtras().getInt("height"), sharePackage.getExtras().getInt("android_height"), sharePackage.getExtras().getString("push_detail"), sharePackage.getExtras().getString("template"), sharePackage.getExtras().getString("data"), sharePackage.getExtras().getString("component_type"), sharePackage.getExtras().getString("component_id"), Integer.valueOf(sharePackage.getExtras().getInt("position")), sharePackage.getExtras().getString("ad_extra_data"));
        }
    }

    public EnterpriseCustomizedCardWithFixedHeightContent(int i, int i2, String str, String str2, String str3, String str4, String str5, Integer num, String str6) {
        this.height = i;
        this.androidHeight = i2;
        this.pushDetail = str;
        this.template = str2;
        this.data = str3;
        this.componentType = str4;
        this.componentId = str5;
        this.position = num;
        this.adExtraData = str6;
    }
}
