package com.ss.android.ugc.aweme.discover.model;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.feed.model.search.SearchCommodityTagInfo;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes15.dex */
public final class CommonInfo implements Serializable {

    @SerializedName("common_prop")
    public final CommonInfoCommonProp commonProp;

    @SerializedName("icon_tag_infos")
    public SearchCommodityTagInfo iconTag;

    @SerializedName("point_type")
    public Integer pointType;

    @SerializedName("schema")
    public String schema;

    @SerializedName("selling_pt_info")
    public String sellingPtInfo;

    @SerializedName("sub_text")
    public String subText;

    @SerializedName("sub_text_color")
    public String subTextColor;

    @SerializedName("text")
    public String text;

    @SerializedName("text_bold_index")
    public final List<Integer> textBoldIndex;

    @SerializedName("text_color")
    public String textColor;

    @SerializedName("text_extra")
    public String textExtra;

    @SerializedName("time_stamp")
    public final String timeStamp;

    @SerializedName("text_ellipsis_index")
    public int textEllipsisIndex = -1;

    @SerializedName("show_arrow")
    public final Boolean showArrow = Boolean.FALSE;

    public final CommonInfoCommonProp getCommonProp() {
        return this.commonProp;
    }

    public final SearchCommodityTagInfo getIconTag() {
        return this.iconTag;
    }

    public final Integer getPointType() {
        return this.pointType;
    }

    public final String getSchema() {
        return this.schema;
    }

    public final String getSellingPtInfo() {
        return this.sellingPtInfo;
    }

    public final Boolean getShowArrow() {
        return this.showArrow;
    }

    public final String getSubText() {
        return this.subText;
    }

    public final String getSubTextColor() {
        return this.subTextColor;
    }

    public final String getText() {
        return this.text;
    }

    public final List<Integer> getTextBoldIndex() {
        return this.textBoldIndex;
    }

    public final String getTextColor() {
        return this.textColor;
    }

    public final int getTextEllipsisIndex() {
        return this.textEllipsisIndex;
    }

    public final String getTextExtra() {
        return this.textExtra;
    }

    public final String getTimeStamp() {
        return this.timeStamp;
    }

    public final void setIconTag(SearchCommodityTagInfo searchCommodityTagInfo) {
        this.iconTag = searchCommodityTagInfo;
    }

    public final void setPointType(Integer num) {
        this.pointType = num;
    }

    public final void setSchema(String str) {
        this.schema = str;
    }

    public final void setSellingPtInfo(String str) {
        this.sellingPtInfo = str;
    }

    public final void setSubText(String str) {
        this.subText = str;
    }

    public final void setSubTextColor(String str) {
        this.subTextColor = str;
    }

    public final void setText(String str) {
        this.text = str;
    }

    public final void setTextColor(String str) {
        this.textColor = str;
    }

    public final void setTextEllipsisIndex(int i) {
        this.textEllipsisIndex = i;
    }

    public final void setTextExtra(String str) {
        this.textExtra = str;
    }
}
