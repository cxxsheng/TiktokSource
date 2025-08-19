package com.ss.android.ugc.aweme.discover.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class PriceAreaInfo implements Serializable {

    @SerializedName("background_image")
    public UrlModel backgroundImage;

    @SerializedName("icon")
    public UrlModel icon;

    public final PriceAreaInfo copy(UrlModel urlModel, UrlModel urlModel2) {
        return new PriceAreaInfo(urlModel, urlModel2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PriceAreaInfo)) {
            return false;
        }
        PriceAreaInfo priceAreaInfo = (PriceAreaInfo) obj;
        return Intrinsics.areEqual(this.backgroundImage, priceAreaInfo.backgroundImage) && Intrinsics.areEqual(this.icon, priceAreaInfo.icon);
    }

    public int hashCode() {
        UrlModel urlModel = this.backgroundImage;
        int iHashCode = (urlModel == null ? 0 : urlModel.hashCode()) * 31;
        UrlModel urlModel2 = this.icon;
        return iHashCode + (urlModel2 != null ? urlModel2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PriceAreaInfo(backgroundImage=");
        sb.append(this.backgroundImage);
        sb.append(", icon=");
        sb.append(this.icon);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final UrlModel getBackgroundImage() {
        return this.backgroundImage;
    }

    public final UrlModel getIcon() {
        return this.icon;
    }

    public PriceAreaInfo() {
        this(null, null);
    }

    public final void setBackgroundImage(UrlModel urlModel) {
        this.backgroundImage = urlModel;
    }

    public final void setIcon(UrlModel urlModel) {
        this.icon = urlModel;
    }

    public PriceAreaInfo(UrlModel urlModel, UrlModel urlModel2) {
        this.backgroundImage = urlModel;
        this.icon = urlModel2;
    }
}
