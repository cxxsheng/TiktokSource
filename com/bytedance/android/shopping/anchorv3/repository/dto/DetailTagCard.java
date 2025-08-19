package com.bytedance.android.shopping.anchorv3.repository.dto;

import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class DetailTagCard implements Serializable {

    @SerializedName("link")
    public final String link;

    @SerializedName("tag_img")
    public final ECUrlModel tagImage;

    public final DetailTagCard copy(ECUrlModel eCUrlModel, String str) {
        return new DetailTagCard(eCUrlModel, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DetailTagCard)) {
            return false;
        }
        DetailTagCard detailTagCard = (DetailTagCard) obj;
        return Intrinsics.areEqual(this.tagImage, detailTagCard.tagImage) && Intrinsics.areEqual(this.link, detailTagCard.link);
    }

    public int hashCode() {
        ECUrlModel eCUrlModel = this.tagImage;
        int iHashCode = (eCUrlModel == null ? 0 : eCUrlModel.hashCode()) * 31;
        String str = this.link;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DetailTagCard(tagImage=");
        sb.append(this.tagImage);
        sb.append(", link=");
        sb.append(this.link);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getLink() {
        return this.link;
    }

    public final ECUrlModel getTagImage() {
        return this.tagImage;
    }

    public DetailTagCard() {
        this(null, null);
    }

    public DetailTagCard(ECUrlModel eCUrlModel, String str) {
        this.tagImage = eCUrlModel;
        this.link = str;
    }
}
