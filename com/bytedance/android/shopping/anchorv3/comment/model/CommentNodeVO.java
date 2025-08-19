package com.bytedance.android.shopping.anchorv3.comment.model;

import X.C0DQ4;
import X.C0DU7;
import X.C20565815Sr;
import X.C20567215Tf;
import X.C359090Dvk;
import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.android.ec.model.response.CommentHighlight;
import com.bytedance.android.ec.model.response.ECCommentVideo;
import com.bytedance.android.ec.model.response.MoreActions;
import com.bytedance.android.ec.model.response.PromotionProductCommentAppendDTO;
import com.bytedance.android.ec.model.response.PromotionProductCommentPhotoDTO;
import com.bytedance.android.ec.model.response.ReplyData;
import com.bytedance.android.ec.model.response.ShowOrderInfo;
import com.bytedance.android.ec.model.response.anchorv3.PromotionVideoInfo;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class CommentNodeVO implements Serializable, C0DU7 {
    public static final C20567215Tf Companion = new C20567215Tf();
    public final List<PromotionProductCommentAppendDTO> appendComment;
    public final String browseCount;
    public int commentIndex;
    public int commentRank;
    public final String commentTime;
    public Boolean consed;
    public final String content;
    public final String goldCardSchema;
    public boolean hasPostedEvent;
    public final List<CommentHighlight> highlights;
    public final long id;
    public final List<PromotionProductCommentPhotoDTO> imagesInfos;
    public final boolean isAnonymous;
    public boolean isAuthor;
    public boolean isSameComment;

    @SerializedName("is_selected")
    public final Boolean isSelected;
    public boolean liked;
    public long likes;
    public final Map<String, String> logMap;
    public final int lowQualityType;
    public C20565815Sr meaninglessVO;
    public MoreActions moreActions;
    public final long orderId;
    public final C0DQ4 productCardInfo;
    public final long productId;
    public final long rank;
    public final Integer rankType;
    public final ECUrlModel rankTypeIcon;
    public ReplyData replyData;
    public final String shopDescription;
    public final String shopReply;
    public ShowOrderInfo showOrderInfo;
    public final String sku;
    public final List<C359090Dvk> tagsInfo;
    public final ECUrlModel userAvatar;
    public final String userName;
    public final String userPageSchema;
    public final List<PromotionVideoInfo> videoInfo;
    public final List<ECCommentVideo> videoInfoV2;

    public final List<PromotionProductCommentAppendDTO> getAppendComment() {
        return this.appendComment;
    }

    public final String getBrowseCount() {
        return this.browseCount;
    }

    public final int getCommentIndex() {
        return this.commentIndex;
    }

    public final int getCommentRank() {
        return this.commentRank;
    }

    public final String getCommentTime() {
        return this.commentTime;
    }

    public final Boolean getConsed() {
        return this.consed;
    }

    public final String getContent() {
        return this.content;
    }

    public final String getGoldCardSchema() {
        return this.goldCardSchema;
    }

    public final boolean getHasPostedEvent() {
        return this.hasPostedEvent;
    }

    public final List<CommentHighlight> getHighlights() {
        return this.highlights;
    }

    public final long getId() {
        return this.id;
    }

    public final List<PromotionProductCommentPhotoDTO> getImagesInfos() {
        return this.imagesInfos;
    }

    public final boolean getLiked() {
        return this.liked;
    }

    public final long getLikes() {
        return this.likes;
    }

    public final Map<String, String> getLogMap() {
        return this.logMap;
    }

    public final int getLowQualityType() {
        return this.lowQualityType;
    }

    public final C20565815Sr getMeaninglessVO() {
        return this.meaninglessVO;
    }

    public final MoreActions getMoreActions() {
        return this.moreActions;
    }

    public final long getOrderId() {
        return this.orderId;
    }

    public final C0DQ4 getProductCardInfo() {
        return this.productCardInfo;
    }

    public final long getProductId() {
        return this.productId;
    }

    public final long getRank() {
        return this.rank;
    }

    public final Integer getRankType() {
        return this.rankType;
    }

    public final ECUrlModel getRankTypeIcon() {
        return this.rankTypeIcon;
    }

    public final ReplyData getReplyData() {
        return this.replyData;
    }

    public final String getShopDescription() {
        return this.shopDescription;
    }

    public final String getShopReply() {
        return this.shopReply;
    }

    public final ShowOrderInfo getShowOrderInfo() {
        return this.showOrderInfo;
    }

    public final String getSku() {
        return this.sku;
    }

    public final List<C359090Dvk> getTagsInfo() {
        return this.tagsInfo;
    }

    public final ECUrlModel getUserAvatar() {
        return this.userAvatar;
    }

    public final String getUserName() {
        return this.userName;
    }

    public final String getUserPageSchema() {
        return this.userPageSchema;
    }

    public final List<PromotionVideoInfo> getVideoInfo() {
        return this.videoInfo;
    }

    public final List<ECCommentVideo> getVideoInfoV2() {
        return this.videoInfoV2;
    }

    public final boolean isAnonymous() {
        return this.isAnonymous;
    }

    public final boolean isAuthor() {
        return this.isAuthor;
    }

    public final boolean isSameComment() {
        return this.isSameComment;
    }

    public final Boolean isSelected() {
        return this.isSelected;
    }

    public final void setAuthor(boolean z) {
        this.isAuthor = z;
    }

    public final void setCommentIndex(int i) {
        this.commentIndex = i;
    }

    public final void setCommentRank(int i) {
        this.commentRank = i;
    }

    public final void setConsed(Boolean bool) {
        this.consed = bool;
    }

    public final void setHasPostedEvent(boolean z) {
        this.hasPostedEvent = z;
    }

    public final void setLiked(boolean z) {
        this.liked = z;
    }

    public final void setLikes(long j) {
        this.likes = j;
    }

    public final void setMeaninglessVO(C20565815Sr c20565815Sr) {
        this.meaninglessVO = c20565815Sr;
    }

    public final void setMoreActions(MoreActions moreActions) {
        this.moreActions = moreActions;
    }

    public final void setReplyData(ReplyData replyData) {
        this.replyData = replyData;
    }

    public final void setSameComment(boolean z) {
        this.isSameComment = z;
    }

    public final void setShowOrderInfo(ShowOrderInfo showOrderInfo) {
        this.showOrderInfo = showOrderInfo;
    }

    public CommentNodeVO(long j, long j2, long j3, String content, String shopReply, String commentTime, long j4, String sku, String str, String userName, ECUrlModel userAvatar, long j5, boolean z, Boolean bool, boolean z2, List<PromotionVideoInfo> list, List<ECCommentVideo> list2, List<PromotionProductCommentPhotoDTO> list3, List<PromotionProductCommentAppendDTO> list4, C0DQ4 c0dq4, List<C359090Dvk> list5, ECUrlModel eCUrlModel, String browseCount, boolean z3, String userPageSchema, ShowOrderInfo showOrderInfo, boolean z4, int i, int i2, int i3, String str2, Integer num, List<CommentHighlight> list6, Map<String, String> map, C20565815Sr c20565815Sr, MoreActions moreActions, boolean z5, ReplyData replyData, Boolean bool2) {
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(shopReply, "shopReply");
        Intrinsics.checkNotNullParameter(commentTime, "commentTime");
        Intrinsics.checkNotNullParameter(sku, "sku");
        Intrinsics.checkNotNullParameter(userName, "userName");
        Intrinsics.checkNotNullParameter(userAvatar, "userAvatar");
        Intrinsics.checkNotNullParameter(browseCount, "browseCount");
        Intrinsics.checkNotNullParameter(userPageSchema, "userPageSchema");
        this.id = j;
        this.productId = j2;
        this.orderId = j3;
        this.content = content;
        this.shopReply = shopReply;
        this.commentTime = commentTime;
        this.rank = j4;
        this.sku = sku;
        this.shopDescription = str;
        this.userName = userName;
        this.userAvatar = userAvatar;
        this.likes = j5;
        this.liked = z;
        this.consed = bool;
        this.hasPostedEvent = z2;
        this.videoInfo = list;
        this.videoInfoV2 = list2;
        this.imagesInfos = list3;
        this.appendComment = list4;
        this.productCardInfo = c0dq4;
        this.tagsInfo = list5;
        this.rankTypeIcon = eCUrlModel;
        this.browseCount = browseCount;
        this.isAnonymous = z3;
        this.userPageSchema = userPageSchema;
        this.showOrderInfo = showOrderInfo;
        this.isSameComment = z4;
        this.commentRank = i;
        this.commentIndex = i2;
        this.lowQualityType = i3;
        this.goldCardSchema = str2;
        this.rankType = num;
        this.highlights = list6;
        this.logMap = map;
        this.meaninglessVO = c20565815Sr;
        this.moreActions = moreActions;
        this.isAuthor = z5;
        this.replyData = replyData;
        this.isSelected = bool2;
    }
}
