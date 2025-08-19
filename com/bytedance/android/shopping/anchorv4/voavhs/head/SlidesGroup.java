package com.bytedance.android.shopping.anchorv4.voavhs.head;

import X.C0CXB;
import X.C319070CVy;
import X.C321380Cc1;
import com.bytedance.android.shopping.anchorv4.dto.base.ImageModel;
import com.bytedance.android.shopping.anchorv4.dto.base.VideoModel;
import com.bytedance.android.shopping.anchorv4.dto.elements.KolReviewElement;
import com.bytedance.android.shopping.anchorv4.dto.elements.TextElement;
import com.bytedance.android.shopping.anchorv4.voavhs.head.base.GaussianBlurConfig;
import com.bytedance.android.shopping.anchorv4.voavhs.head.vo.CommentVideoInfo;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class SlidesGroup implements Serializable {

    @SerializedName("gaussian_config")
    public final GaussianBlurConfig backgroundControl;

    @SerializedName("combination_element")
    public final CombinationElement combinationElement;

    @SerializedName("entry_icon")
    public final ImageModel entryIcon;

    @SerializedName("find_same_goods_schema")
    public final String findSameGoodsSchema;

    @SerializedName("find_same_goods_tab")
    public final CommonFindSameElement findSameGoodsTab;

    @SerializedName("good_goods_comment")
    public final C0CXB goodGoodsComment;

    @SerializedName("comment_info")
    public final C319070CVy headCommentInfo;

    @SerializedName("image_list")
    public final List<ImageModel> images;

    @SerializedName("kol_author_info")
    public final CommentVideoInfo kolAuthorInfo;

    @SerializedName("kol_review_list")
    public final List<KolReviewElement> pioneerElement;

    @SerializedName("slice")
    public final C321380Cc1 slice;

    @SerializedName("support_kol_video_detail")
    public final boolean supportKolVideoDetail;

    @SerializedName("support_preview")
    public final Boolean supportPreview;

    @SerializedName("tab_type_name")
    public final String tabTypeName;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final TextElement title;

    @SerializedName("type")
    public final int type;

    @SerializedName("video_player_box")
    public final VideoModel video;

    public final SlidesGroup copy(TextElement textElement, String str, int i, VideoModel videoModel, List<ImageModel> list, CombinationElement combinationElement, ImageModel imageModel, C319070CVy c319070CVy, C0CXB c0cxb, Boolean bool, String str2, CommonFindSameElement commonFindSameElement, List<KolReviewElement> list2, GaussianBlurConfig gaussianBlurConfig, CommentVideoInfo commentVideoInfo, boolean z, C321380Cc1 c321380Cc1) {
        return new SlidesGroup(textElement, str, i, videoModel, list, combinationElement, imageModel, c319070CVy, c0cxb, bool, str2, commonFindSameElement, list2, gaussianBlurConfig, commentVideoInfo, z, c321380Cc1);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SlidesGroup)) {
            return false;
        }
        SlidesGroup slidesGroup = (SlidesGroup) obj;
        return Intrinsics.areEqual(this.title, slidesGroup.title) && Intrinsics.areEqual(this.tabTypeName, slidesGroup.tabTypeName) && this.type == slidesGroup.type && Intrinsics.areEqual(this.video, slidesGroup.video) && Intrinsics.areEqual(this.images, slidesGroup.images) && Intrinsics.areEqual(this.combinationElement, slidesGroup.combinationElement) && Intrinsics.areEqual(this.entryIcon, slidesGroup.entryIcon) && Intrinsics.areEqual(this.headCommentInfo, slidesGroup.headCommentInfo) && Intrinsics.areEqual(this.goodGoodsComment, slidesGroup.goodGoodsComment) && Intrinsics.areEqual(this.supportPreview, slidesGroup.supportPreview) && Intrinsics.areEqual(this.findSameGoodsSchema, slidesGroup.findSameGoodsSchema) && Intrinsics.areEqual(this.findSameGoodsTab, slidesGroup.findSameGoodsTab) && Intrinsics.areEqual(this.pioneerElement, slidesGroup.pioneerElement) && Intrinsics.areEqual(this.backgroundControl, slidesGroup.backgroundControl) && Intrinsics.areEqual(this.kolAuthorInfo, slidesGroup.kolAuthorInfo) && this.supportKolVideoDetail == slidesGroup.supportKolVideoDetail && Intrinsics.areEqual(this.slice, slidesGroup.slice);
    }

    public int hashCode() {
        TextElement textElement = this.title;
        int iHashCode = (textElement == null ? 0 : textElement.hashCode()) * 31;
        String str = this.tabTypeName;
        int iHashCode2 = (((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.type) * 31;
        VideoModel videoModel = this.video;
        int iHashCode3 = (iHashCode2 + (videoModel == null ? 0 : videoModel.hashCode())) * 31;
        List<ImageModel> list = this.images;
        int iHashCode4 = (iHashCode3 + (list == null ? 0 : list.hashCode())) * 31;
        CombinationElement combinationElement = this.combinationElement;
        int iHashCode5 = (iHashCode4 + (combinationElement == null ? 0 : combinationElement.hashCode())) * 31;
        ImageModel imageModel = this.entryIcon;
        int iHashCode6 = (iHashCode5 + (imageModel == null ? 0 : imageModel.hashCode())) * 31;
        C319070CVy c319070CVy = this.headCommentInfo;
        int iHashCode7 = (iHashCode6 + (c319070CVy == null ? 0 : c319070CVy.hashCode())) * 31;
        C0CXB c0cxb = this.goodGoodsComment;
        int iHashCode8 = (iHashCode7 + (c0cxb == null ? 0 : c0cxb.hashCode())) * 31;
        Boolean bool = this.supportPreview;
        int iHashCode9 = (iHashCode8 + (bool == null ? 0 : bool.hashCode())) * 31;
        String str2 = this.findSameGoodsSchema;
        int iHashCode10 = (iHashCode9 + (str2 == null ? 0 : str2.hashCode())) * 31;
        CommonFindSameElement commonFindSameElement = this.findSameGoodsTab;
        int iHashCode11 = (iHashCode10 + (commonFindSameElement == null ? 0 : commonFindSameElement.hashCode())) * 31;
        List<KolReviewElement> list2 = this.pioneerElement;
        int iHashCode12 = (iHashCode11 + (list2 == null ? 0 : list2.hashCode())) * 31;
        GaussianBlurConfig gaussianBlurConfig = this.backgroundControl;
        int iHashCode13 = (iHashCode12 + (gaussianBlurConfig == null ? 0 : gaussianBlurConfig.hashCode())) * 31;
        CommentVideoInfo commentVideoInfo = this.kolAuthorInfo;
        int iHashCode14 = (((iHashCode13 + (commentVideoInfo == null ? 0 : commentVideoInfo.hashCode())) * 31) + (this.supportKolVideoDetail ? 1231 : 1237)) * 31;
        C321380Cc1 c321380Cc1 = this.slice;
        return iHashCode14 + (c321380Cc1 != null ? c321380Cc1.hashCode() : 0);
    }

    public String toString() {
        return "SlidesGroup(title=" + this.title + ", tabTypeName=" + this.tabTypeName + ", type=" + this.type + ", video=" + this.video + ", images=" + this.images + ", combinationElement=" + this.combinationElement + ", entryIcon=" + this.entryIcon + ", headCommentInfo=" + this.headCommentInfo + ", goodGoodsComment=" + this.goodGoodsComment + ", supportPreview=" + this.supportPreview + ", findSameGoodsSchema=" + this.findSameGoodsSchema + ", findSameGoodsTab=" + this.findSameGoodsTab + ", pioneerElement=" + this.pioneerElement + ", backgroundControl=" + this.backgroundControl + ", kolAuthorInfo=" + this.kolAuthorInfo + ", supportKolVideoDetail=" + this.supportKolVideoDetail + ", slice=" + this.slice + ')';
    }

    public final GaussianBlurConfig getBackgroundControl() {
        return this.backgroundControl;
    }

    public final CombinationElement getCombinationElement() {
        return this.combinationElement;
    }

    public final ImageModel getEntryIcon() {
        return this.entryIcon;
    }

    public final String getFindSameGoodsSchema() {
        return this.findSameGoodsSchema;
    }

    public final CommonFindSameElement getFindSameGoodsTab() {
        return this.findSameGoodsTab;
    }

    public final C0CXB getGoodGoodsComment() {
        return this.goodGoodsComment;
    }

    public final C319070CVy getHeadCommentInfo() {
        return this.headCommentInfo;
    }

    public final List<ImageModel> getImages() {
        return this.images;
    }

    public final CommentVideoInfo getKolAuthorInfo() {
        return this.kolAuthorInfo;
    }

    public final List<KolReviewElement> getPioneerElement() {
        return this.pioneerElement;
    }

    public final C321380Cc1 getSlice() {
        return this.slice;
    }

    public final boolean getSupportKolVideoDetail() {
        return this.supportKolVideoDetail;
    }

    public final Boolean getSupportPreview() {
        return this.supportPreview;
    }

    public final String getTabTypeName() {
        return this.tabTypeName;
    }

    public final TextElement getTitle() {
        return this.title;
    }

    public final int getType() {
        return this.type;
    }

    public final VideoModel getVideo() {
        return this.video;
    }

    public SlidesGroup() {
        this(null, null, 0, null, null, null, null, null, null, null, null, null, null, null, null, false, null);
    }

    public SlidesGroup(TextElement textElement, String str, int i, VideoModel videoModel, List<ImageModel> list, CombinationElement combinationElement, ImageModel imageModel, C319070CVy c319070CVy, C0CXB c0cxb, Boolean bool, String str2, CommonFindSameElement commonFindSameElement, List<KolReviewElement> list2, GaussianBlurConfig gaussianBlurConfig, CommentVideoInfo commentVideoInfo, boolean z, C321380Cc1 c321380Cc1) {
        this.title = textElement;
        this.tabTypeName = str;
        this.type = i;
        this.video = videoModel;
        this.images = list;
        this.combinationElement = combinationElement;
        this.entryIcon = imageModel;
        this.headCommentInfo = c319070CVy;
        this.goodGoodsComment = c0cxb;
        this.supportPreview = bool;
        this.findSameGoodsSchema = str2;
        this.findSameGoodsTab = commonFindSameElement;
        this.pioneerElement = list2;
        this.backgroundControl = gaussianBlurConfig;
        this.kolAuthorInfo = commentVideoInfo;
        this.supportKolVideoDetail = z;
        this.slice = c321380Cc1;
    }
}
