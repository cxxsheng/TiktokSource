package com.bytedance.android.shopping.anchorv3.commentv2.api;

import com.bytedance.android.ec.model.response.ExtendTag;
import com.bytedance.android.ec.model.response.LynxCellData;
import com.bytedance.android.ec.model.response.NoticePopUp;
import com.bytedance.android.ec.model.response.PromotionProductCommentDTO;
import com.bytedance.android.ec.model.response.PromotionProductCommentSurveyDTO;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductSkuStruct;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;
import java.util.Map;

/* loaded from: classes38.dex */
public final class CommentResponse implements Serializable {

    @SerializedName("ai_info")
    public LynxCellData commentAiSummaryData;

    @SerializedName("nps_info")
    public LynxCellData commentNpsData;

    @SerializedName("comments")
    public List<PromotionProductCommentDTO> comments;

    @SerializedName("extend_tags")
    public List<ExtendTag> extendTags;

    @SerializedName("extraInfo")
    public Map<String, String> extraInfo;

    @SerializedName("has_more")
    public boolean hasMore;

    @SerializedName("notice_desc")
    public String noticeDesc;

    @SerializedName("notice_pop_up")
    public NoticePopUp noticePopUp;

    @SerializedName("notice_position")
    public Integer noticePosition;

    @SerializedName("product_name")
    public String productName;

    @SerializedName("slogan")
    public String shopSlogan;

    @SerializedName("sku_info")
    public List<PromotionProductSkuStruct> skuInfo;

    @SerializedName("status_code")
    public int statusCode;

    @SerializedName("status_msg")
    public String statusMsg;

    @SerializedName("survey_v2")
    public PromotionProductCommentSurveyDTO surveyV2;

    @SerializedName("tab_info")
    public SliceCellData tabInfo;

    @SerializedName("toast_data")
    public ToastData toastData;

    @SerializedName("total_count")
    public long totalCount;

    public final LynxCellData getCommentAiSummaryData() {
        return this.commentAiSummaryData;
    }

    public final LynxCellData getCommentNpsData() {
        return this.commentNpsData;
    }

    public final List<PromotionProductCommentDTO> getComments() {
        return this.comments;
    }

    public final List<ExtendTag> getExtendTags() {
        return this.extendTags;
    }

    public final Map<String, String> getExtraInfo() {
        return this.extraInfo;
    }

    public final boolean getHasMore() {
        return this.hasMore;
    }

    public final String getNoticeDesc() {
        return this.noticeDesc;
    }

    public final NoticePopUp getNoticePopUp() {
        return this.noticePopUp;
    }

    public final Integer getNoticePosition() {
        return this.noticePosition;
    }

    public final String getProductName() {
        return this.productName;
    }

    public final String getShopSlogan() {
        return this.shopSlogan;
    }

    public final List<PromotionProductSkuStruct> getSkuInfo() {
        return this.skuInfo;
    }

    public final int getStatusCode() {
        return this.statusCode;
    }

    public final String getStatusMsg() {
        return this.statusMsg;
    }

    public final PromotionProductCommentSurveyDTO getSurveyV2() {
        return this.surveyV2;
    }

    public final SliceCellData getTabInfo() {
        return this.tabInfo;
    }

    public final ToastData getToastData() {
        return this.toastData;
    }

    public final long getTotalCount() {
        return this.totalCount;
    }

    public final void setCommentAiSummaryData(LynxCellData lynxCellData) {
        this.commentAiSummaryData = lynxCellData;
    }

    public final void setCommentNpsData(LynxCellData lynxCellData) {
        this.commentNpsData = lynxCellData;
    }

    public final void setComments(List<PromotionProductCommentDTO> list) {
        this.comments = list;
    }

    public final void setExtendTags(List<ExtendTag> list) {
        this.extendTags = list;
    }

    public final void setExtraInfo(Map<String, String> map) {
        this.extraInfo = map;
    }

    public final void setHasMore(boolean z) {
        this.hasMore = z;
    }

    public final void setNoticeDesc(String str) {
        this.noticeDesc = str;
    }

    public final void setNoticePopUp(NoticePopUp noticePopUp) {
        this.noticePopUp = noticePopUp;
    }

    public final void setNoticePosition(Integer num) {
        this.noticePosition = num;
    }

    public final void setProductName(String str) {
        this.productName = str;
    }

    public final void setShopSlogan(String str) {
        this.shopSlogan = str;
    }

    public final void setSkuInfo(List<PromotionProductSkuStruct> list) {
        this.skuInfo = list;
    }

    public final void setStatusCode(int i) {
        this.statusCode = i;
    }

    public final void setStatusMsg(String str) {
        this.statusMsg = str;
    }

    public final void setSurveyV2(PromotionProductCommentSurveyDTO promotionProductCommentSurveyDTO) {
        this.surveyV2 = promotionProductCommentSurveyDTO;
    }

    public final void setTabInfo(SliceCellData sliceCellData) {
        this.tabInfo = sliceCellData;
    }

    public final void setToastData(ToastData toastData) {
        this.toastData = toastData;
    }

    public final void setTotalCount(long j) {
        this.totalCount = j;
    }
}
