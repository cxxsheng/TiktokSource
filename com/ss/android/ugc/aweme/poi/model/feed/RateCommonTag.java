package com.ss.android.ugc.aweme.poi.model.feed;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class RateCommonTag implements Serializable {
    public Integer cellModeSplitType;

    @SerializedName("click_event")
    public final TagClickEvent clickEvent;

    @SerializedName("content_type")
    public final int contentType;

    @SerializedName("image_url")
    public final UrlModel imageUrl;
    public Integer picModeSplitType;

    @SerializedName("text")
    public final String text;

    @SerializedName("ui_params")
    public final TagUiParams uiParams;

    public final RateCommonTag copy(int i, UrlModel urlModel, String text, TagUiParams tagUiParams, TagClickEvent tagClickEvent, Integer num, Integer num2) {
        Intrinsics.checkNotNullParameter(text, "text");
        return new RateCommonTag(i, urlModel, text, tagUiParams, tagClickEvent, num, num2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RateCommonTag)) {
            return false;
        }
        RateCommonTag rateCommonTag = (RateCommonTag) obj;
        return this.contentType == rateCommonTag.contentType && Intrinsics.areEqual(this.imageUrl, rateCommonTag.imageUrl) && Intrinsics.areEqual(this.text, rateCommonTag.text) && Intrinsics.areEqual(this.uiParams, rateCommonTag.uiParams) && Intrinsics.areEqual(this.clickEvent, rateCommonTag.clickEvent) && Intrinsics.areEqual(this.cellModeSplitType, rateCommonTag.cellModeSplitType) && Intrinsics.areEqual(this.picModeSplitType, rateCommonTag.picModeSplitType);
    }

    public int hashCode() {
        int i = this.contentType * 31;
        UrlModel urlModel = this.imageUrl;
        int iHashCode = (((i + (urlModel == null ? 0 : urlModel.hashCode())) * 31) + this.text.hashCode()) * 31;
        TagUiParams tagUiParams = this.uiParams;
        int iHashCode2 = (iHashCode + (tagUiParams == null ? 0 : tagUiParams.hashCode())) * 31;
        TagClickEvent tagClickEvent = this.clickEvent;
        int iHashCode3 = (iHashCode2 + (tagClickEvent == null ? 0 : tagClickEvent.hashCode())) * 31;
        Integer num = this.cellModeSplitType;
        int iHashCode4 = (iHashCode3 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.picModeSplitType;
        return iHashCode4 + (num2 != null ? num2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RateCommonTag(contentType=");
        sb.append(this.contentType);
        sb.append(", imageUrl=");
        sb.append(this.imageUrl);
        sb.append(", text=");
        sb.append(this.text);
        sb.append(", uiParams=");
        sb.append(this.uiParams);
        sb.append(", clickEvent=");
        sb.append(this.clickEvent);
        sb.append(", cellModeSplitType=");
        sb.append(this.cellModeSplitType);
        sb.append(", picModeSplitType=");
        sb.append(this.picModeSplitType);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Integer getCellModeSplitType() {
        return this.cellModeSplitType;
    }

    public final TagClickEvent getClickEvent() {
        return this.clickEvent;
    }

    public final int getContentType() {
        return this.contentType;
    }

    public final UrlModel getImageUrl() {
        return this.imageUrl;
    }

    public final Integer getPicModeSplitType() {
        return this.picModeSplitType;
    }

    public final String getText() {
        return this.text;
    }

    public final TagUiParams getUiParams() {
        return this.uiParams;
    }

    public RateCommonTag() {
        this(0, null, "", null, null, null, null);
    }

    public final void setCellModeSplitType(Integer num) {
        this.cellModeSplitType = num;
    }

    public final void setPicModeSplitType(Integer num) {
        this.picModeSplitType = num;
    }

    public RateCommonTag(int i, UrlModel urlModel, String text, TagUiParams tagUiParams, TagClickEvent tagClickEvent, Integer num, Integer num2) {
        Intrinsics.checkNotNullParameter(text, "text");
        this.contentType = i;
        this.imageUrl = urlModel;
        this.text = text;
        this.uiParams = tagUiParams;
        this.clickEvent = tagClickEvent;
        this.cellModeSplitType = num;
        this.picModeSplitType = num2;
    }
}
