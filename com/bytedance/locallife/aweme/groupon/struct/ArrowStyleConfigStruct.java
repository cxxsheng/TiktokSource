package com.bytedance.locallife.aweme.groupon.struct;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.share.command.UrlStruct;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class ArrowStyleConfigStruct {

    @SerializedName("arrow_head_img_url")
    public UrlStruct arrowHeadImgUrl;

    @SerializedName("arrow_nock_img_url")
    public UrlStruct arrowNockImgUrl;

    @SerializedName("arrow_style")
    public Integer arrowStyle;

    @SerializedName("layout_adapt_type")
    public Integer layoutAdaptType;

    @SerializedName("rich_arrow_settings")
    public RichArrowSettingsStruct richArrowSettingsStruct;

    @SerializedName("target_img_url")
    public UrlModel targetImgUrl;

    public final ArrowStyleConfigStruct copy(UrlModel urlModel, Integer num, Integer num2, UrlStruct urlStruct, UrlStruct urlStruct2, RichArrowSettingsStruct richArrowSettingsStruct) {
        return new ArrowStyleConfigStruct(urlModel, num, num2, urlStruct, urlStruct2, richArrowSettingsStruct);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ArrowStyleConfigStruct)) {
            return false;
        }
        ArrowStyleConfigStruct arrowStyleConfigStruct = (ArrowStyleConfigStruct) obj;
        return Intrinsics.areEqual(this.targetImgUrl, arrowStyleConfigStruct.targetImgUrl) && Intrinsics.areEqual(this.arrowStyle, arrowStyleConfigStruct.arrowStyle) && Intrinsics.areEqual(this.layoutAdaptType, arrowStyleConfigStruct.layoutAdaptType) && Intrinsics.areEqual(this.arrowHeadImgUrl, arrowStyleConfigStruct.arrowHeadImgUrl) && Intrinsics.areEqual(this.arrowNockImgUrl, arrowStyleConfigStruct.arrowNockImgUrl) && Intrinsics.areEqual(this.richArrowSettingsStruct, arrowStyleConfigStruct.richArrowSettingsStruct);
    }

    public int hashCode() {
        UrlModel urlModel = this.targetImgUrl;
        int iHashCode = (urlModel == null ? 0 : urlModel.hashCode()) * 31;
        Integer num = this.arrowStyle;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.layoutAdaptType;
        int iHashCode3 = (iHashCode2 + (num2 == null ? 0 : num2.hashCode())) * 31;
        UrlStruct urlStruct = this.arrowHeadImgUrl;
        int iHashCode4 = (iHashCode3 + (urlStruct == null ? 0 : urlStruct.hashCode())) * 31;
        UrlStruct urlStruct2 = this.arrowNockImgUrl;
        int iHashCode5 = (iHashCode4 + (urlStruct2 == null ? 0 : urlStruct2.hashCode())) * 31;
        RichArrowSettingsStruct richArrowSettingsStruct = this.richArrowSettingsStruct;
        return iHashCode5 + (richArrowSettingsStruct != null ? richArrowSettingsStruct.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ArrowStyleConfigStruct(targetImgUrl=");
        sb.append(this.targetImgUrl);
        sb.append(", arrowStyle=");
        sb.append(this.arrowStyle);
        sb.append(", layoutAdaptType=");
        sb.append(this.layoutAdaptType);
        sb.append(", arrowHeadImgUrl=");
        sb.append(this.arrowHeadImgUrl);
        sb.append(", arrowNockImgUrl=");
        sb.append(this.arrowNockImgUrl);
        sb.append(", richArrowSettingsStruct=");
        sb.append(this.richArrowSettingsStruct);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final UrlStruct getArrowHeadImgUrl() {
        return this.arrowHeadImgUrl;
    }

    public final UrlStruct getArrowNockImgUrl() {
        return this.arrowNockImgUrl;
    }

    public final Integer getArrowStyle() {
        return this.arrowStyle;
    }

    public final Integer getLayoutAdaptType() {
        return this.layoutAdaptType;
    }

    public final RichArrowSettingsStruct getRichArrowSettingsStruct() {
        return this.richArrowSettingsStruct;
    }

    public final UrlModel getTargetImgUrl() {
        return this.targetImgUrl;
    }

    public ArrowStyleConfigStruct() {
        this(null, null, 0, null, null, null);
    }

    public final void setArrowHeadImgUrl(UrlStruct urlStruct) {
        this.arrowHeadImgUrl = urlStruct;
    }

    public final void setArrowNockImgUrl(UrlStruct urlStruct) {
        this.arrowNockImgUrl = urlStruct;
    }

    public final void setArrowStyle(Integer num) {
        this.arrowStyle = num;
    }

    public final void setLayoutAdaptType(Integer num) {
        this.layoutAdaptType = num;
    }

    public final void setRichArrowSettingsStruct(RichArrowSettingsStruct richArrowSettingsStruct) {
        this.richArrowSettingsStruct = richArrowSettingsStruct;
    }

    public final void setTargetImgUrl(UrlModel urlModel) {
        this.targetImgUrl = urlModel;
    }

    public ArrowStyleConfigStruct(UrlModel urlModel, Integer num, Integer num2, UrlStruct urlStruct, UrlStruct urlStruct2, RichArrowSettingsStruct richArrowSettingsStruct) {
        this.targetImgUrl = urlModel;
        this.arrowStyle = num;
        this.layoutAdaptType = num2;
        this.arrowHeadImgUrl = urlStruct;
        this.arrowNockImgUrl = urlStruct2;
        this.richArrowSettingsStruct = richArrowSettingsStruct;
    }
}
