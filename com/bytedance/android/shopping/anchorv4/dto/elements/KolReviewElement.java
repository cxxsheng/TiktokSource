package com.bytedance.android.shopping.anchorv4.dto.elements;

import X.C317660CQn;
import com.bytedance.android.shopping.anchorv4.dto.base.Action;
import com.bytedance.android.shopping.anchorv4.dto.base.ImageModel;
import com.bytedance.android.shopping.anchorv4.dto.components.LongContentLabelComponent;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class KolReviewElement implements Serializable {
    public static final C317660CQn Companion = new Object() { // from class: X.0CQn
    };

    @SerializedName("action")
    public final Action action;

    @SerializedName("edge_percent")
    public final float edgePercent;

    @SerializedName("element_type")
    public final String elementType;

    @SerializedName("follow_text")
    public final TextWithOneIconElement followText;

    @SerializedName("has_mask")
    public final boolean hasMask;

    @SerializedName("image")
    public final MediaBoxElement image;

    @SerializedName("kol_info")
    public final TextWithOneIconElement kolInfo;

    @SerializedName("kol_info_full")
    public final LongContentLabelComponent kolInfoFull;

    @SerializedName("layout_style")
    public final long layoutStyle;

    @SerializedName("like_count")
    public final TextWithOneIconElement likeCount;

    @SerializedName("review_content")
    public final TextElement reviewContent;

    @SerializedName("scale_frame")
    public final ScaleFrame scaleFrame;

    @SerializedName("states")
    public final List<KolReviewElement> states;

    @SerializedName("status_id")
    public final String statusId;

    @SerializedName("type_icon")
    public final ImageModel typeIcon;

    @SerializedName("type_icon_style")
    public final int typeIconStyle;

    public final KolReviewElement copy(MediaBoxElement mediaBoxElement, ImageModel imageModel, String str, TextWithOneIconElement textWithOneIconElement, TextWithOneIconElement textWithOneIconElement2, TextElement textElement, TextWithOneIconElement textWithOneIconElement3, LongContentLabelComponent longContentLabelComponent, float f, long j, Action action, String str2, List<KolReviewElement> list, ScaleFrame scaleFrame, int i, boolean z) {
        return new KolReviewElement(mediaBoxElement, imageModel, str, textWithOneIconElement, textWithOneIconElement2, textElement, textWithOneIconElement3, longContentLabelComponent, f, j, action, str2, list, scaleFrame, i, z);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof KolReviewElement)) {
            return false;
        }
        KolReviewElement kolReviewElement = (KolReviewElement) obj;
        return Intrinsics.areEqual(this.image, kolReviewElement.image) && Intrinsics.areEqual(this.typeIcon, kolReviewElement.typeIcon) && Intrinsics.areEqual(this.elementType, kolReviewElement.elementType) && Intrinsics.areEqual(this.followText, kolReviewElement.followText) && Intrinsics.areEqual(this.likeCount, kolReviewElement.likeCount) && Intrinsics.areEqual(this.reviewContent, kolReviewElement.reviewContent) && Intrinsics.areEqual(this.kolInfo, kolReviewElement.kolInfo) && Intrinsics.areEqual(this.kolInfoFull, kolReviewElement.kolInfoFull) && Float.compare(this.edgePercent, kolReviewElement.edgePercent) == 0 && this.layoutStyle == kolReviewElement.layoutStyle && Intrinsics.areEqual(this.action, kolReviewElement.action) && Intrinsics.areEqual(this.statusId, kolReviewElement.statusId) && Intrinsics.areEqual(this.states, kolReviewElement.states) && Intrinsics.areEqual(this.scaleFrame, kolReviewElement.scaleFrame) && this.typeIconStyle == kolReviewElement.typeIconStyle && this.hasMask == kolReviewElement.hasMask;
    }

    public int hashCode() {
        MediaBoxElement mediaBoxElement = this.image;
        int iHashCode = (mediaBoxElement == null ? 0 : mediaBoxElement.hashCode()) * 31;
        ImageModel imageModel = this.typeIcon;
        int iHashCode2 = (iHashCode + (imageModel == null ? 0 : imageModel.hashCode())) * 31;
        String str = this.elementType;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        TextWithOneIconElement textWithOneIconElement = this.followText;
        int iHashCode4 = (iHashCode3 + (textWithOneIconElement == null ? 0 : textWithOneIconElement.hashCode())) * 31;
        TextWithOneIconElement textWithOneIconElement2 = this.likeCount;
        int iHashCode5 = (iHashCode4 + (textWithOneIconElement2 == null ? 0 : textWithOneIconElement2.hashCode())) * 31;
        TextElement textElement = this.reviewContent;
        int iHashCode6 = (iHashCode5 + (textElement == null ? 0 : textElement.hashCode())) * 31;
        TextWithOneIconElement textWithOneIconElement3 = this.kolInfo;
        int iHashCode7 = (iHashCode6 + (textWithOneIconElement3 == null ? 0 : textWithOneIconElement3.hashCode())) * 31;
        LongContentLabelComponent longContentLabelComponent = this.kolInfoFull;
        int iHashCode8 = (((iHashCode7 + (longContentLabelComponent == null ? 0 : longContentLabelComponent.hashCode())) * 31) + Float.floatToIntBits(this.edgePercent)) * 31;
        long j = this.layoutStyle;
        int i = (iHashCode8 + ((int) (j ^ (j >>> 32)))) * 31;
        Action action = this.action;
        int iHashCode9 = (i + (action == null ? 0 : action.hashCode())) * 31;
        String str2 = this.statusId;
        int iHashCode10 = (iHashCode9 + (str2 == null ? 0 : str2.hashCode())) * 31;
        List<KolReviewElement> list = this.states;
        int iHashCode11 = (iHashCode10 + (list == null ? 0 : list.hashCode())) * 31;
        ScaleFrame scaleFrame = this.scaleFrame;
        return ((((iHashCode11 + (scaleFrame != null ? scaleFrame.hashCode() : 0)) * 31) + this.typeIconStyle) * 31) + (this.hasMask ? 1231 : 1237);
    }

    public String toString() {
        return "KolReviewElement(image=" + this.image + ", typeIcon=" + this.typeIcon + ", elementType=" + this.elementType + ", followText=" + this.followText + ", likeCount=" + this.likeCount + ", reviewContent=" + this.reviewContent + ", kolInfo=" + this.kolInfo + ", kolInfoFull=" + this.kolInfoFull + ", edgePercent=" + this.edgePercent + ", layoutStyle=" + this.layoutStyle + ", action=" + this.action + ", statusId=" + this.statusId + ", states=" + this.states + ", scaleFrame=" + this.scaleFrame + ", typeIconStyle=" + this.typeIconStyle + ", hasMask=" + this.hasMask + ')';
    }

    public final Action getAction() {
        return this.action;
    }

    public final float getEdgePercent() {
        return this.edgePercent;
    }

    public final String getElementType() {
        return this.elementType;
    }

    public final TextWithOneIconElement getFollowText() {
        return this.followText;
    }

    public final boolean getHasMask() {
        return this.hasMask;
    }

    public final MediaBoxElement getImage() {
        return this.image;
    }

    public final TextWithOneIconElement getKolInfo() {
        return this.kolInfo;
    }

    public final LongContentLabelComponent getKolInfoFull() {
        return this.kolInfoFull;
    }

    public final long getLayoutStyle() {
        return this.layoutStyle;
    }

    public final TextWithOneIconElement getLikeCount() {
        return this.likeCount;
    }

    public final TextElement getReviewContent() {
        return this.reviewContent;
    }

    public final ScaleFrame getScaleFrame() {
        return this.scaleFrame;
    }

    public final List<KolReviewElement> getStates() {
        return this.states;
    }

    public final String getStatusId() {
        return this.statusId;
    }

    public final ImageModel getTypeIcon() {
        return this.typeIcon;
    }

    public final int getTypeIconStyle() {
        return this.typeIconStyle;
    }

    public KolReviewElement() {
        this(null, null, "", null, null, null, null, null, 0.33333334f, 1L, null, null, null, null, 0, true);
    }

    public KolReviewElement(MediaBoxElement mediaBoxElement, ImageModel imageModel, String str, TextWithOneIconElement textWithOneIconElement, TextWithOneIconElement textWithOneIconElement2, TextElement textElement, TextWithOneIconElement textWithOneIconElement3, LongContentLabelComponent longContentLabelComponent, float f, long j, Action action, String str2, List<KolReviewElement> list, ScaleFrame scaleFrame, int i, boolean z) {
        this.image = mediaBoxElement;
        this.typeIcon = imageModel;
        this.elementType = str;
        this.followText = textWithOneIconElement;
        this.likeCount = textWithOneIconElement2;
        this.reviewContent = textElement;
        this.kolInfo = textWithOneIconElement3;
        this.kolInfoFull = longContentLabelComponent;
        this.edgePercent = f;
        this.layoutStyle = j;
        this.action = action;
        this.statusId = str2;
        this.states = list;
        this.scaleFrame = scaleFrame;
        this.typeIconStyle = i;
        this.hasMask = z;
    }
}
