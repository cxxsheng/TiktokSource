package com.ss.android.ugc.aweme.feed.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class IndicatorData implements Serializable, Parcelable {
    public static final Parcelable.Creator<IndicatorData> CREATOR = new C445510HSg(IndicatorData.class);

    @SerializedName("box_url")
    public final AwemeUrl boxUrl;

    @SerializedName("conversion_area")
    public final NewButtonInfo conversionArea;

    @SerializedName("indicator_icon")
    public final UrlModel indicatorIcon;

    @SerializedName("indicator_start_box")
    public final BoxData indicatorStartBox;

    public final IndicatorData copy(UrlModel urlModel, BoxData boxData, AwemeUrl awemeUrl, NewButtonInfo newButtonInfo) {
        return new IndicatorData(urlModel, boxData, awemeUrl, newButtonInfo);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof IndicatorData)) {
            return false;
        }
        IndicatorData indicatorData = (IndicatorData) obj;
        return Intrinsics.areEqual(this.indicatorIcon, indicatorData.indicatorIcon) && Intrinsics.areEqual(this.indicatorStartBox, indicatorData.indicatorStartBox) && Intrinsics.areEqual(this.boxUrl, indicatorData.boxUrl) && Intrinsics.areEqual(this.conversionArea, indicatorData.conversionArea);
    }

    public int hashCode() {
        UrlModel urlModel = this.indicatorIcon;
        int iHashCode = (urlModel == null ? 0 : urlModel.hashCode()) * 31;
        BoxData boxData = this.indicatorStartBox;
        int iHashCode2 = (iHashCode + (boxData == null ? 0 : boxData.hashCode())) * 31;
        AwemeUrl awemeUrl = this.boxUrl;
        int iHashCode3 = (iHashCode2 + (awemeUrl == null ? 0 : awemeUrl.hashCode())) * 31;
        NewButtonInfo newButtonInfo = this.conversionArea;
        return iHashCode3 + (newButtonInfo != null ? newButtonInfo.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("IndicatorData(indicatorIcon=");
        sb.append(this.indicatorIcon);
        sb.append(", indicatorStartBox=");
        sb.append(this.indicatorStartBox);
        sb.append(", boxUrl=");
        sb.append(this.boxUrl);
        sb.append(", conversionArea=");
        sb.append(this.conversionArea);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.indicatorIcon, i);
        parcel.writeParcelable(this.indicatorStartBox, i);
        parcel.writeParcelable(this.boxUrl, i);
        parcel.writeParcelable(this.conversionArea, i);
    }

    public final AwemeUrl getBoxUrl() {
        return this.boxUrl;
    }

    public final NewButtonInfo getConversionArea() {
        return this.conversionArea;
    }

    public final UrlModel getIndicatorIcon() {
        return this.indicatorIcon;
    }

    public final BoxData getIndicatorStartBox() {
        return this.indicatorStartBox;
    }

    public IndicatorData() {
        this(null, null, null, null);
    }

    public IndicatorData(Parcel parcel) {
        this(null, null, null, null);
        this.indicatorIcon = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
        this.indicatorStartBox = (BoxData) parcel.readParcelable(BoxData.class.getClassLoader());
        this.boxUrl = (AwemeUrl) parcel.readParcelable(AwemeUrl.class.getClassLoader());
        this.conversionArea = (NewButtonInfo) parcel.readParcelable(NewButtonInfo.class.getClassLoader());
    }

    public IndicatorData(UrlModel urlModel, BoxData boxData, AwemeUrl awemeUrl, NewButtonInfo newButtonInfo) {
        this.indicatorIcon = urlModel;
        this.indicatorStartBox = boxData;
        this.boxUrl = awemeUrl;
        this.conversionArea = newButtonInfo;
    }
}
