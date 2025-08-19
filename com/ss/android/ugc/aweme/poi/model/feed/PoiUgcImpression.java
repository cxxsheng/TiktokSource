package com.ss.android.ugc.aweme.poi.model.feed;

import X.C1914600zoV;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class PoiUgcImpression implements Serializable {
    public static final C1914600zoV Companion = new Object() { // from class: X.0zoV
    };
    public static final long serialVersionUID = 1;

    @SerializedName("count")
    public int count;

    @SerializedName("icon_dark")
    public final UrlModel iconDark;

    @SerializedName("icon_dark_sel")
    public final UrlModel iconDarkSel;

    @SerializedName("icon_light")
    public final UrlModel iconLight;

    @SerializedName("icon_light_sel")
    public final UrlModel iconLightSel;

    @SerializedName("id")
    public final long id;

    @SerializedName("sentiment")
    public final int sentiment;

    @SerializedName("text")
    public final String text;

    public final PoiUgcImpression copy(long j, String str, int i, int i2, UrlModel urlModel, UrlModel urlModel2, UrlModel urlModel3, UrlModel urlModel4) {
        return new PoiUgcImpression(j, str, i, i2, urlModel, urlModel2, urlModel3, urlModel4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PoiUgcImpression)) {
            return false;
        }
        PoiUgcImpression poiUgcImpression = (PoiUgcImpression) obj;
        return this.id == poiUgcImpression.id && Intrinsics.areEqual(this.text, poiUgcImpression.text) && this.count == poiUgcImpression.count && this.sentiment == poiUgcImpression.sentiment && Intrinsics.areEqual(this.iconLight, poiUgcImpression.iconLight) && Intrinsics.areEqual(this.iconDark, poiUgcImpression.iconDark) && Intrinsics.areEqual(this.iconLightSel, poiUgcImpression.iconLightSel) && Intrinsics.areEqual(this.iconDarkSel, poiUgcImpression.iconDarkSel);
    }

    public int hashCode() {
        long j = this.id;
        int i = ((int) (j ^ (j >>> 32))) * 31;
        String str = this.text;
        int iHashCode = (((((i + (str == null ? 0 : str.hashCode())) * 31) + this.count) * 31) + this.sentiment) * 31;
        UrlModel urlModel = this.iconLight;
        int iHashCode2 = (iHashCode + (urlModel == null ? 0 : urlModel.hashCode())) * 31;
        UrlModel urlModel2 = this.iconDark;
        int iHashCode3 = (iHashCode2 + (urlModel2 == null ? 0 : urlModel2.hashCode())) * 31;
        UrlModel urlModel3 = this.iconLightSel;
        int iHashCode4 = (iHashCode3 + (urlModel3 == null ? 0 : urlModel3.hashCode())) * 31;
        UrlModel urlModel4 = this.iconDarkSel;
        return iHashCode4 + (urlModel4 != null ? urlModel4.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PoiUgcImpression(id=");
        sb.append(this.id);
        sb.append(", text=");
        sb.append(this.text);
        sb.append(", count=");
        sb.append(this.count);
        sb.append(", sentiment=");
        sb.append(this.sentiment);
        sb.append(", iconLight=");
        sb.append(this.iconLight);
        sb.append(", iconDark=");
        sb.append(this.iconDark);
        sb.append(", iconLightSel=");
        sb.append(this.iconLightSel);
        sb.append(", iconDarkSel=");
        sb.append(this.iconDarkSel);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int getCount() {
        return this.count;
    }

    public final UrlModel getIconDark() {
        return this.iconDark;
    }

    public final UrlModel getIconDarkSel() {
        return this.iconDarkSel;
    }

    public final UrlModel getIconLight() {
        return this.iconLight;
    }

    public final UrlModel getIconLightSel() {
        return this.iconLightSel;
    }

    public final long getId() {
        return this.id;
    }

    public final int getSentiment() {
        return this.sentiment;
    }

    public final String getText() {
        return this.text;
    }

    public PoiUgcImpression() {
        this(0L, "", 0, 0, null, null, null, null);
    }

    public final void setCount(int i) {
        this.count = i;
    }

    public PoiUgcImpression(long j, String str, int i, int i2, UrlModel urlModel, UrlModel urlModel2, UrlModel urlModel3, UrlModel urlModel4) {
        this.id = j;
        this.text = str;
        this.count = i;
        this.sentiment = i2;
        this.iconLight = urlModel;
        this.iconDark = urlModel2;
        this.iconLightSel = urlModel3;
        this.iconDarkSel = urlModel4;
    }
}
