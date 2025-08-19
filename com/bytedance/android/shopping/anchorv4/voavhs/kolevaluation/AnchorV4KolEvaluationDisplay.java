package com.bytedance.android.shopping.anchorv4.voavhs.kolevaluation;

import com.bytedance.android.shopping.anchorv4.dto.components.LongContentLabelComponent;
import com.bytedance.android.shopping.anchorv4.dto.elements.KolReviewElement;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class AnchorV4KolEvaluationDisplay implements Serializable {

    @SerializedName("kol_review_list")
    public final List<KolReviewElement> kolReviewList;

    @SerializedName("kol_review_title")
    public final LongContentLabelComponent kolReviewTitle;

    public final AnchorV4KolEvaluationDisplay copy(List<KolReviewElement> list, LongContentLabelComponent longContentLabelComponent) {
        return new AnchorV4KolEvaluationDisplay(list, longContentLabelComponent);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AnchorV4KolEvaluationDisplay)) {
            return false;
        }
        AnchorV4KolEvaluationDisplay anchorV4KolEvaluationDisplay = (AnchorV4KolEvaluationDisplay) obj;
        return Intrinsics.areEqual(this.kolReviewList, anchorV4KolEvaluationDisplay.kolReviewList) && Intrinsics.areEqual(this.kolReviewTitle, anchorV4KolEvaluationDisplay.kolReviewTitle);
    }

    public int hashCode() {
        List<KolReviewElement> list = this.kolReviewList;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        LongContentLabelComponent longContentLabelComponent = this.kolReviewTitle;
        return iHashCode + (longContentLabelComponent != null ? longContentLabelComponent.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AnchorV4KolEvaluationDisplay(kolReviewList=");
        sb.append(this.kolReviewList);
        sb.append(", kolReviewTitle=");
        sb.append(this.kolReviewTitle);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<KolReviewElement> getKolReviewList() {
        return this.kolReviewList;
    }

    public final LongContentLabelComponent getKolReviewTitle() {
        return this.kolReviewTitle;
    }

    public AnchorV4KolEvaluationDisplay() {
        this(null, null);
    }

    public AnchorV4KolEvaluationDisplay(List<KolReviewElement> list, LongContentLabelComponent longContentLabelComponent) {
        this.kolReviewList = list;
        this.kolReviewTitle = longContentLabelComponent;
    }
}
