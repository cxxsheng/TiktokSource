package com.bytedance.android.shopping.commentfeed.model;

import com.bytedance.android.ec.model.api.CommerceBaseResponse;
import com.bytedance.android.ec.model.response.LynxCellData;
import com.bytedance.android.ec.model.response.PromotionProductCommentDTO;
import com.bytedance.android.ec.model.response.PromotionProductCommentSurveyDTO;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes53.dex */
public final class CommentListResponse extends CommerceBaseResponse {

    @SerializedName("comments")
    public List<PromotionProductCommentDTO> comments = new ArrayList();

    @SerializedName("cursor")
    public int cursor;

    @SerializedName("has_more")
    public boolean hasMore;

    @SerializedName("nps_info")
    public LynxCellData newNpsInfo;

    @SerializedName("survey_v2")
    public PromotionProductCommentSurveyDTO surveyV2;

    public final List<PromotionProductCommentDTO> getComments() {
        return this.comments;
    }

    public final int getCursor() {
        return this.cursor;
    }

    public final boolean getHasMore() {
        return this.hasMore;
    }

    public final LynxCellData getNewNpsInfo() {
        return this.newNpsInfo;
    }

    public final PromotionProductCommentSurveyDTO getSurveyV2() {
        return this.surveyV2;
    }

    public final void setComments(List<PromotionProductCommentDTO> list) {
        this.comments = list;
    }

    public final void setCursor(int i) {
        this.cursor = i;
    }

    public final void setHasMore(boolean z) {
        this.hasMore = z;
    }

    public final void setNewNpsInfo(LynxCellData lynxCellData) {
        this.newNpsInfo = lynxCellData;
    }

    public final void setSurveyV2(PromotionProductCommentSurveyDTO promotionProductCommentSurveyDTO) {
        this.surveyV2 = promotionProductCommentSurveyDTO;
    }
}
