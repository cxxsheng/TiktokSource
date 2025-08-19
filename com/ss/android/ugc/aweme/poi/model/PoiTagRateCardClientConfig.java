package com.ss.android.ugc.aweme.poi.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class PoiTagRateCardClientConfig implements Serializable, Parcelable {
    public static final Parcelable.Creator<PoiTagRateCardClientConfig> CREATOR = new C445510HSg(PoiTagRateCardClientConfig.class);

    @SerializedName("container_height")
    public final int containerHeight;

    @SerializedName("container_width")
    public final int containerWidth;

    @SerializedName("small_container_height")
    public final int smallContainerHeight;

    @SerializedName("small_container_width")
    public final int smallContainerWidth;

    @SerializedName("template_url")
    public final String templateUrl;

    public final PoiTagRateCardClientConfig copy(String str, int i, int i2, int i3, int i4) {
        return new PoiTagRateCardClientConfig(str, i, i2, i3, i4);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PoiTagRateCardClientConfig)) {
            return false;
        }
        PoiTagRateCardClientConfig poiTagRateCardClientConfig = (PoiTagRateCardClientConfig) obj;
        return Intrinsics.areEqual(this.templateUrl, poiTagRateCardClientConfig.templateUrl) && this.containerWidth == poiTagRateCardClientConfig.containerWidth && this.containerHeight == poiTagRateCardClientConfig.containerHeight && this.smallContainerWidth == poiTagRateCardClientConfig.smallContainerWidth && this.smallContainerHeight == poiTagRateCardClientConfig.smallContainerHeight;
    }

    public int hashCode() {
        String str = this.templateUrl;
        return ((((((((str == null ? 0 : str.hashCode()) * 31) + this.containerWidth) * 31) + this.containerHeight) * 31) + this.smallContainerWidth) * 31) + this.smallContainerHeight;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PoiTagRateCardClientConfig(templateUrl=");
        sb.append(this.templateUrl);
        sb.append(", containerWidth=");
        sb.append(this.containerWidth);
        sb.append(", containerHeight=");
        sb.append(this.containerHeight);
        sb.append(", smallContainerWidth=");
        sb.append(this.smallContainerWidth);
        sb.append(", smallContainerHeight=");
        sb.append(this.smallContainerHeight);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.templateUrl);
        parcel.writeInt(this.containerWidth);
        parcel.writeInt(this.containerHeight);
        parcel.writeInt(this.smallContainerWidth);
        parcel.writeInt(this.smallContainerHeight);
    }

    public final int getContainerHeight() {
        return this.containerHeight;
    }

    public final int getContainerWidth() {
        return this.containerWidth;
    }

    public final int getSmallContainerHeight() {
        return this.smallContainerHeight;
    }

    public final int getSmallContainerWidth() {
        return this.smallContainerWidth;
    }

    public final String getTemplateUrl() {
        return this.templateUrl;
    }

    public PoiTagRateCardClientConfig() {
        this(null, 0, 0, 0, 0);
    }

    public PoiTagRateCardClientConfig(Parcel parcel) {
        this(null, 0, 0, 0, 0);
        this.templateUrl = parcel.readString();
        this.containerWidth = parcel.readInt();
        this.containerHeight = parcel.readInt();
        this.smallContainerWidth = parcel.readInt();
        this.smallContainerHeight = parcel.readInt();
    }

    public PoiTagRateCardClientConfig(String str, int i, int i2, int i3, int i4) {
        this.templateUrl = str;
        this.containerWidth = i;
        this.containerHeight = i2;
        this.smallContainerWidth = i3;
        this.smallContainerHeight = i4;
    }
}
