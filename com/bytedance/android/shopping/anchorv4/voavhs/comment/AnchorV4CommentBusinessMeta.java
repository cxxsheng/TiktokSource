package com.bytedance.android.shopping.anchorv4.voavhs.comment;

import X.C426201eT;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class AnchorV4CommentBusinessMeta implements Serializable {

    @SerializedName("ask_around_link")
    public final C426201eT askAroundLink;

    @SerializedName("buyer_show_media_jump")
    public final List<String> buyerShowMediaJump;

    @SerializedName("comment_media_jump")
    public final AnchorV4CommentMediaMeta commentMediaJump;

    @SerializedName("comment_media_jump_list")
    public final List<AnchorV4CommentMediaMeta> commentMediaJumpList;

    @SerializedName("has_product_comment")
    public final boolean hasProductComment;

    @SerializedName("kol_author_id_list")
    public final List<String> kolAuthorIdList;

    @SerializedName("kol_aweme_id_list")
    public final List<String> kolAwemeIdList;

    @SerializedName("kol_review_author_id")
    public final long kolReviewAuthorId;

    @SerializedName("kol_review_video_id")
    public final String kolReviewVideoId;

    @SerializedName("kol_review_video_link")
    public final String kolReviewVideoLink;

    @SerializedName("kol_video_list_schema")
    public final String kolVideoListSchema;

    @SerializedName("kol_video_play_schema")
    public final String kolVideoPlaySchema;

    @SerializedName("kol_video_type_list")
    public final List<String> kolVideoTypeList;

    @SerializedName("store_tag_jump")
    public final List<AnchorV4CommentTagStruct> storeTagJump;

    @SerializedName("tag_jump")
    public final List<AnchorV4CommentTagStruct> tagJump;

    public final AnchorV4CommentBusinessMeta copy(List<AnchorV4CommentTagStruct> list, List<AnchorV4CommentTagStruct> list2, AnchorV4CommentMediaMeta anchorV4CommentMediaMeta, List<AnchorV4CommentMediaMeta> list3, List<String> list4, String str, long j, String str2, boolean z, C426201eT c426201eT, String str3, String str4, List<String> list5, List<String> list6, List<String> list7) {
        return new AnchorV4CommentBusinessMeta(list, list2, anchorV4CommentMediaMeta, list3, list4, str, j, str2, z, c426201eT, str3, str4, list5, list6, list7);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AnchorV4CommentBusinessMeta)) {
            return false;
        }
        AnchorV4CommentBusinessMeta anchorV4CommentBusinessMeta = (AnchorV4CommentBusinessMeta) obj;
        return Intrinsics.areEqual(this.tagJump, anchorV4CommentBusinessMeta.tagJump) && Intrinsics.areEqual(this.storeTagJump, anchorV4CommentBusinessMeta.storeTagJump) && Intrinsics.areEqual(this.commentMediaJump, anchorV4CommentBusinessMeta.commentMediaJump) && Intrinsics.areEqual(this.commentMediaJumpList, anchorV4CommentBusinessMeta.commentMediaJumpList) && Intrinsics.areEqual(this.buyerShowMediaJump, anchorV4CommentBusinessMeta.buyerShowMediaJump) && Intrinsics.areEqual(this.kolReviewVideoLink, anchorV4CommentBusinessMeta.kolReviewVideoLink) && this.kolReviewAuthorId == anchorV4CommentBusinessMeta.kolReviewAuthorId && Intrinsics.areEqual(this.kolReviewVideoId, anchorV4CommentBusinessMeta.kolReviewVideoId) && this.hasProductComment == anchorV4CommentBusinessMeta.hasProductComment && Intrinsics.areEqual(this.askAroundLink, anchorV4CommentBusinessMeta.askAroundLink) && Intrinsics.areEqual(this.kolVideoPlaySchema, anchorV4CommentBusinessMeta.kolVideoPlaySchema) && Intrinsics.areEqual(this.kolVideoListSchema, anchorV4CommentBusinessMeta.kolVideoListSchema) && Intrinsics.areEqual(this.kolAwemeIdList, anchorV4CommentBusinessMeta.kolAwemeIdList) && Intrinsics.areEqual(this.kolAuthorIdList, anchorV4CommentBusinessMeta.kolAuthorIdList) && Intrinsics.areEqual(this.kolVideoTypeList, anchorV4CommentBusinessMeta.kolVideoTypeList);
    }

    public int hashCode() {
        List<AnchorV4CommentTagStruct> list = this.tagJump;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        List<AnchorV4CommentTagStruct> list2 = this.storeTagJump;
        int iHashCode2 = (iHashCode + (list2 == null ? 0 : list2.hashCode())) * 31;
        AnchorV4CommentMediaMeta anchorV4CommentMediaMeta = this.commentMediaJump;
        int iHashCode3 = (iHashCode2 + (anchorV4CommentMediaMeta == null ? 0 : anchorV4CommentMediaMeta.hashCode())) * 31;
        List<AnchorV4CommentMediaMeta> list3 = this.commentMediaJumpList;
        int iHashCode4 = (iHashCode3 + (list3 == null ? 0 : list3.hashCode())) * 31;
        List<String> list4 = this.buyerShowMediaJump;
        int iHashCode5 = (iHashCode4 + (list4 == null ? 0 : list4.hashCode())) * 31;
        String str = this.kolReviewVideoLink;
        int iHashCode6 = str == null ? 0 : str.hashCode();
        long j = this.kolReviewAuthorId;
        int i = (((iHashCode5 + iHashCode6) * 31) + ((int) (j ^ (j >>> 32)))) * 31;
        String str2 = this.kolReviewVideoId;
        int iHashCode7 = (((i + (str2 == null ? 0 : str2.hashCode())) * 31) + (this.hasProductComment ? 1231 : 1237)) * 31;
        C426201eT c426201eT = this.askAroundLink;
        int iHashCode8 = (iHashCode7 + (c426201eT == null ? 0 : c426201eT.hashCode())) * 31;
        String str3 = this.kolVideoPlaySchema;
        int iHashCode9 = (iHashCode8 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.kolVideoListSchema;
        int iHashCode10 = (iHashCode9 + (str4 == null ? 0 : str4.hashCode())) * 31;
        List<String> list5 = this.kolAwemeIdList;
        int iHashCode11 = (iHashCode10 + (list5 == null ? 0 : list5.hashCode())) * 31;
        List<String> list6 = this.kolAuthorIdList;
        int iHashCode12 = (iHashCode11 + (list6 == null ? 0 : list6.hashCode())) * 31;
        List<String> list7 = this.kolVideoTypeList;
        return iHashCode12 + (list7 != null ? list7.hashCode() : 0);
    }

    public String toString() {
        return "AnchorV4CommentBusinessMeta(tagJump=" + this.tagJump + ", storeTagJump=" + this.storeTagJump + ", commentMediaJump=" + this.commentMediaJump + ", commentMediaJumpList=" + this.commentMediaJumpList + ", buyerShowMediaJump=" + this.buyerShowMediaJump + ", kolReviewVideoLink=" + this.kolReviewVideoLink + ", kolReviewAuthorId=" + this.kolReviewAuthorId + ", kolReviewVideoId=" + this.kolReviewVideoId + ", hasProductComment=" + this.hasProductComment + ", askAroundLink=" + this.askAroundLink + ", kolVideoPlaySchema=" + this.kolVideoPlaySchema + ", kolVideoListSchema=" + this.kolVideoListSchema + ", kolAwemeIdList=" + this.kolAwemeIdList + ", kolAuthorIdList=" + this.kolAuthorIdList + ", kolVideoTypeList=" + this.kolVideoTypeList + ')';
    }

    public final C426201eT getAskAroundLink() {
        return this.askAroundLink;
    }

    public final List<String> getBuyerShowMediaJump() {
        return this.buyerShowMediaJump;
    }

    public final AnchorV4CommentMediaMeta getCommentMediaJump() {
        return this.commentMediaJump;
    }

    public final List<AnchorV4CommentMediaMeta> getCommentMediaJumpList() {
        return this.commentMediaJumpList;
    }

    public final boolean getHasProductComment() {
        return this.hasProductComment;
    }

    public final List<String> getKolAuthorIdList() {
        return this.kolAuthorIdList;
    }

    public final List<String> getKolAwemeIdList() {
        return this.kolAwemeIdList;
    }

    public final long getKolReviewAuthorId() {
        return this.kolReviewAuthorId;
    }

    public final String getKolReviewVideoId() {
        return this.kolReviewVideoId;
    }

    public final String getKolReviewVideoLink() {
        return this.kolReviewVideoLink;
    }

    public final String getKolVideoListSchema() {
        return this.kolVideoListSchema;
    }

    public final String getKolVideoPlaySchema() {
        return this.kolVideoPlaySchema;
    }

    public final List<String> getKolVideoTypeList() {
        return this.kolVideoTypeList;
    }

    public final List<AnchorV4CommentTagStruct> getStoreTagJump() {
        return this.storeTagJump;
    }

    public final List<AnchorV4CommentTagStruct> getTagJump() {
        return this.tagJump;
    }

    public AnchorV4CommentBusinessMeta() {
        this(null, null, null, null, null, null, 0L, null, false, null, null, null, null, null, null);
    }

    public AnchorV4CommentBusinessMeta(List<AnchorV4CommentTagStruct> list, List<AnchorV4CommentTagStruct> list2, AnchorV4CommentMediaMeta anchorV4CommentMediaMeta, List<AnchorV4CommentMediaMeta> list3, List<String> list4, String str, long j, String str2, boolean z, C426201eT c426201eT, String str3, String str4, List<String> list5, List<String> list6, List<String> list7) {
        this.tagJump = list;
        this.storeTagJump = list2;
        this.commentMediaJump = anchorV4CommentMediaMeta;
        this.commentMediaJumpList = list3;
        this.buyerShowMediaJump = list4;
        this.kolReviewVideoLink = str;
        this.kolReviewAuthorId = j;
        this.kolReviewVideoId = str2;
        this.hasProductComment = z;
        this.askAroundLink = c426201eT;
        this.kolVideoPlaySchema = str3;
        this.kolVideoListSchema = str4;
        this.kolAwemeIdList = list5;
        this.kolAuthorIdList = list6;
        this.kolVideoTypeList = list7;
    }
}
