package com.bytedance.android.shopping.anchorv4.voavhs.comment;

import com.bytedance.android.shopping.anchorv4.dto.components.LongContentLabelComponent;
import com.bytedance.android.shopping.anchorv4.dto.components.MediaScrollBoxComponent;
import com.bytedance.android.shopping.anchorv4.dto.components.TagsScrollBoxComponent;
import com.bytedance.android.shopping.anchorv4.dto.elements.KolReviewElement;
import com.bytedance.android.shopping.anchorv4.dto.elements.MediaBoxElement;
import com.bytedance.android.shopping.anchorv4.dto.elements.TextElement;
import com.bytedance.android.shopping.anchorv4.dto.elements.TextWithOneIconElement;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class AnchorV4CommentDisplay implements Serializable {

    @SerializedName("ask_around_items")
    public final List<LongContentLabelComponent> askAroundItems;

    @SerializedName("ask_around_title")
    public final LongContentLabelComponent askAroundTitle;

    @SerializedName("buyers_show_medias")
    public final MediaScrollBoxComponent buyersShowMedias;

    @SerializedName("buyers_show_title")
    public final LongContentLabelComponent buyersShowTitle;

    @SerializedName("comment_desc")
    public final TextElement commentDesc;

    @SerializedName("comment_medias")
    public final MediaScrollBoxComponent commentMedias;

    @SerializedName("comment_tags")
    public final TagsScrollBoxComponent commentTags;

    @SerializedName("comment_title")
    public final LongContentLabelComponent commentTitle;

    @SerializedName("comment_user")
    public final TagsScrollBoxComponent commentUser;

    @SerializedName("kol_review_content")
    public final TextElement kolReviewContent;

    @SerializedName("kol_review_list")
    public final List<KolReviewElement> kolReviewList;

    @SerializedName("kol_review_statistics")
    public final List<TextWithOneIconElement> kolReviewStatistics;

    @SerializedName("kol_review_title")
    public final LongContentLabelComponent kolReviewTitle;

    @SerializedName("kol_review_user")
    public final TextWithOneIconElement kolReviewUser;

    @SerializedName("kol_review_video")
    public final MediaBoxElement kolReviewVideo;

    @SerializedName("multi_comments")
    public final List<MultiCommentComponent> multiComments;

    @SerializedName("other_goods_review_tags")
    public final TagsScrollBoxComponent otherGoodsReviewTags;

    @SerializedName("other_goods_review_title")
    public final LongContentLabelComponent otherGoodsReviewTitle;

    public final AnchorV4CommentDisplay copy(LongContentLabelComponent longContentLabelComponent, TagsScrollBoxComponent tagsScrollBoxComponent, TagsScrollBoxComponent tagsScrollBoxComponent2, TextElement textElement, MediaScrollBoxComponent mediaScrollBoxComponent, LongContentLabelComponent longContentLabelComponent2, MediaScrollBoxComponent mediaScrollBoxComponent2, LongContentLabelComponent longContentLabelComponent3, List<? extends LongContentLabelComponent> list, LongContentLabelComponent longContentLabelComponent4, TagsScrollBoxComponent tagsScrollBoxComponent3, LongContentLabelComponent longContentLabelComponent5, TextWithOneIconElement textWithOneIconElement, TextElement textElement2, List<TextWithOneIconElement> list2, MediaBoxElement mediaBoxElement, List<KolReviewElement> list3, List<MultiCommentComponent> list4) {
        return new AnchorV4CommentDisplay(longContentLabelComponent, tagsScrollBoxComponent, tagsScrollBoxComponent2, textElement, mediaScrollBoxComponent, longContentLabelComponent2, mediaScrollBoxComponent2, longContentLabelComponent3, list, longContentLabelComponent4, tagsScrollBoxComponent3, longContentLabelComponent5, textWithOneIconElement, textElement2, list2, mediaBoxElement, list3, list4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AnchorV4CommentDisplay)) {
            return false;
        }
        AnchorV4CommentDisplay anchorV4CommentDisplay = (AnchorV4CommentDisplay) obj;
        return Intrinsics.areEqual(this.commentTitle, anchorV4CommentDisplay.commentTitle) && Intrinsics.areEqual(this.commentTags, anchorV4CommentDisplay.commentTags) && Intrinsics.areEqual(this.commentUser, anchorV4CommentDisplay.commentUser) && Intrinsics.areEqual(this.commentDesc, anchorV4CommentDisplay.commentDesc) && Intrinsics.areEqual(this.commentMedias, anchorV4CommentDisplay.commentMedias) && Intrinsics.areEqual(this.buyersShowTitle, anchorV4CommentDisplay.buyersShowTitle) && Intrinsics.areEqual(this.buyersShowMedias, anchorV4CommentDisplay.buyersShowMedias) && Intrinsics.areEqual(this.askAroundTitle, anchorV4CommentDisplay.askAroundTitle) && Intrinsics.areEqual(this.askAroundItems, anchorV4CommentDisplay.askAroundItems) && Intrinsics.areEqual(this.otherGoodsReviewTitle, anchorV4CommentDisplay.otherGoodsReviewTitle) && Intrinsics.areEqual(this.otherGoodsReviewTags, anchorV4CommentDisplay.otherGoodsReviewTags) && Intrinsics.areEqual(this.kolReviewTitle, anchorV4CommentDisplay.kolReviewTitle) && Intrinsics.areEqual(this.kolReviewUser, anchorV4CommentDisplay.kolReviewUser) && Intrinsics.areEqual(this.kolReviewContent, anchorV4CommentDisplay.kolReviewContent) && Intrinsics.areEqual(this.kolReviewStatistics, anchorV4CommentDisplay.kolReviewStatistics) && Intrinsics.areEqual(this.kolReviewVideo, anchorV4CommentDisplay.kolReviewVideo) && Intrinsics.areEqual(this.kolReviewList, anchorV4CommentDisplay.kolReviewList) && Intrinsics.areEqual(this.multiComments, anchorV4CommentDisplay.multiComments);
    }

    public int hashCode() {
        LongContentLabelComponent longContentLabelComponent = this.commentTitle;
        int iHashCode = (longContentLabelComponent == null ? 0 : longContentLabelComponent.hashCode()) * 31;
        TagsScrollBoxComponent tagsScrollBoxComponent = this.commentTags;
        int iHashCode2 = (iHashCode + (tagsScrollBoxComponent == null ? 0 : tagsScrollBoxComponent.hashCode())) * 31;
        TagsScrollBoxComponent tagsScrollBoxComponent2 = this.commentUser;
        int iHashCode3 = (iHashCode2 + (tagsScrollBoxComponent2 == null ? 0 : tagsScrollBoxComponent2.hashCode())) * 31;
        TextElement textElement = this.commentDesc;
        int iHashCode4 = (iHashCode3 + (textElement == null ? 0 : textElement.hashCode())) * 31;
        MediaScrollBoxComponent mediaScrollBoxComponent = this.commentMedias;
        int iHashCode5 = (iHashCode4 + (mediaScrollBoxComponent == null ? 0 : mediaScrollBoxComponent.hashCode())) * 31;
        LongContentLabelComponent longContentLabelComponent2 = this.buyersShowTitle;
        int iHashCode6 = (iHashCode5 + (longContentLabelComponent2 == null ? 0 : longContentLabelComponent2.hashCode())) * 31;
        MediaScrollBoxComponent mediaScrollBoxComponent2 = this.buyersShowMedias;
        int iHashCode7 = (iHashCode6 + (mediaScrollBoxComponent2 == null ? 0 : mediaScrollBoxComponent2.hashCode())) * 31;
        LongContentLabelComponent longContentLabelComponent3 = this.askAroundTitle;
        int iHashCode8 = (iHashCode7 + (longContentLabelComponent3 == null ? 0 : longContentLabelComponent3.hashCode())) * 31;
        List<LongContentLabelComponent> list = this.askAroundItems;
        int iHashCode9 = (iHashCode8 + (list == null ? 0 : list.hashCode())) * 31;
        LongContentLabelComponent longContentLabelComponent4 = this.otherGoodsReviewTitle;
        int iHashCode10 = (iHashCode9 + (longContentLabelComponent4 == null ? 0 : longContentLabelComponent4.hashCode())) * 31;
        TagsScrollBoxComponent tagsScrollBoxComponent3 = this.otherGoodsReviewTags;
        int iHashCode11 = (iHashCode10 + (tagsScrollBoxComponent3 == null ? 0 : tagsScrollBoxComponent3.hashCode())) * 31;
        LongContentLabelComponent longContentLabelComponent5 = this.kolReviewTitle;
        int iHashCode12 = (iHashCode11 + (longContentLabelComponent5 == null ? 0 : longContentLabelComponent5.hashCode())) * 31;
        TextWithOneIconElement textWithOneIconElement = this.kolReviewUser;
        int iHashCode13 = (iHashCode12 + (textWithOneIconElement == null ? 0 : textWithOneIconElement.hashCode())) * 31;
        TextElement textElement2 = this.kolReviewContent;
        int iHashCode14 = (iHashCode13 + (textElement2 == null ? 0 : textElement2.hashCode())) * 31;
        List<TextWithOneIconElement> list2 = this.kolReviewStatistics;
        int iHashCode15 = (iHashCode14 + (list2 == null ? 0 : list2.hashCode())) * 31;
        MediaBoxElement mediaBoxElement = this.kolReviewVideo;
        int iHashCode16 = (iHashCode15 + (mediaBoxElement == null ? 0 : mediaBoxElement.hashCode())) * 31;
        List<KolReviewElement> list3 = this.kolReviewList;
        int iHashCode17 = (iHashCode16 + (list3 == null ? 0 : list3.hashCode())) * 31;
        List<MultiCommentComponent> list4 = this.multiComments;
        return iHashCode17 + (list4 != null ? list4.hashCode() : 0);
    }

    public String toString() {
        return "AnchorV4CommentDisplay(commentTitle=" + this.commentTitle + ", commentTags=" + this.commentTags + ", commentUser=" + this.commentUser + ", commentDesc=" + this.commentDesc + ", commentMedias=" + this.commentMedias + ", buyersShowTitle=" + this.buyersShowTitle + ", buyersShowMedias=" + this.buyersShowMedias + ", askAroundTitle=" + this.askAroundTitle + ", askAroundItems=" + this.askAroundItems + ", otherGoodsReviewTitle=" + this.otherGoodsReviewTitle + ", otherGoodsReviewTags=" + this.otherGoodsReviewTags + ", kolReviewTitle=" + this.kolReviewTitle + ", kolReviewUser=" + this.kolReviewUser + ", kolReviewContent=" + this.kolReviewContent + ", kolReviewStatistics=" + this.kolReviewStatistics + ", kolReviewVideo=" + this.kolReviewVideo + ", kolReviewList=" + this.kolReviewList + ", multiComments=" + this.multiComments + ')';
    }

    public final List<LongContentLabelComponent> getAskAroundItems() {
        return this.askAroundItems;
    }

    public final LongContentLabelComponent getAskAroundTitle() {
        return this.askAroundTitle;
    }

    public final MediaScrollBoxComponent getBuyersShowMedias() {
        return this.buyersShowMedias;
    }

    public final LongContentLabelComponent getBuyersShowTitle() {
        return this.buyersShowTitle;
    }

    public final TextElement getCommentDesc() {
        return this.commentDesc;
    }

    public final MediaScrollBoxComponent getCommentMedias() {
        return this.commentMedias;
    }

    public final TagsScrollBoxComponent getCommentTags() {
        return this.commentTags;
    }

    public final LongContentLabelComponent getCommentTitle() {
        return this.commentTitle;
    }

    public final TagsScrollBoxComponent getCommentUser() {
        return this.commentUser;
    }

    public final TextElement getKolReviewContent() {
        return this.kolReviewContent;
    }

    public final List<KolReviewElement> getKolReviewList() {
        return this.kolReviewList;
    }

    public final List<TextWithOneIconElement> getKolReviewStatistics() {
        return this.kolReviewStatistics;
    }

    public final LongContentLabelComponent getKolReviewTitle() {
        return this.kolReviewTitle;
    }

    public final TextWithOneIconElement getKolReviewUser() {
        return this.kolReviewUser;
    }

    public final MediaBoxElement getKolReviewVideo() {
        return this.kolReviewVideo;
    }

    public final List<MultiCommentComponent> getMultiComments() {
        return this.multiComments;
    }

    public final TagsScrollBoxComponent getOtherGoodsReviewTags() {
        return this.otherGoodsReviewTags;
    }

    public final LongContentLabelComponent getOtherGoodsReviewTitle() {
        return this.otherGoodsReviewTitle;
    }

    public AnchorV4CommentDisplay() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public AnchorV4CommentDisplay(LongContentLabelComponent longContentLabelComponent, TagsScrollBoxComponent tagsScrollBoxComponent, TagsScrollBoxComponent tagsScrollBoxComponent2, TextElement textElement, MediaScrollBoxComponent mediaScrollBoxComponent, LongContentLabelComponent longContentLabelComponent2, MediaScrollBoxComponent mediaScrollBoxComponent2, LongContentLabelComponent longContentLabelComponent3, List<? extends LongContentLabelComponent> list, LongContentLabelComponent longContentLabelComponent4, TagsScrollBoxComponent tagsScrollBoxComponent3, LongContentLabelComponent longContentLabelComponent5, TextWithOneIconElement textWithOneIconElement, TextElement textElement2, List<TextWithOneIconElement> list2, MediaBoxElement mediaBoxElement, List<KolReviewElement> list3, List<MultiCommentComponent> list4) {
        this.commentTitle = longContentLabelComponent;
        this.commentTags = tagsScrollBoxComponent;
        this.commentUser = tagsScrollBoxComponent2;
        this.commentDesc = textElement;
        this.commentMedias = mediaScrollBoxComponent;
        this.buyersShowTitle = longContentLabelComponent2;
        this.buyersShowMedias = mediaScrollBoxComponent2;
        this.askAroundTitle = longContentLabelComponent3;
        this.askAroundItems = list;
        this.otherGoodsReviewTitle = longContentLabelComponent4;
        this.otherGoodsReviewTags = tagsScrollBoxComponent3;
        this.kolReviewTitle = longContentLabelComponent5;
        this.kolReviewUser = textWithOneIconElement;
        this.kolReviewContent = textElement2;
        this.kolReviewStatistics = list2;
        this.kolReviewVideo = mediaBoxElement;
        this.kolReviewList = list3;
        this.multiComments = list4;
    }
}
