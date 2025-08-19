package com.ss.android.ugc.aweme.feed.model.poi;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes54.dex */
public final class RecommendInfoStruct implements Serializable, Parcelable {
    public static final Parcelable.Creator<RecommendInfoStruct> CREATOR = new C445510HSg(RecommendInfoStruct.class);

    @SerializedName("dish_name")
    public final String dishName;

    @SerializedName("head_image")
    public final UrlModel headImage;

    @SerializedName("origin_head_image")
    public final UrlModel originHeadImg;

    public final RecommendInfoStruct copy(String str, UrlModel urlModel, UrlModel urlModel2) {
        return new RecommendInfoStruct(str, urlModel, urlModel2);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RecommendInfoStruct)) {
            return false;
        }
        RecommendInfoStruct recommendInfoStruct = (RecommendInfoStruct) obj;
        return Intrinsics.areEqual(this.dishName, recommendInfoStruct.dishName) && Intrinsics.areEqual(this.headImage, recommendInfoStruct.headImage) && Intrinsics.areEqual(this.originHeadImg, recommendInfoStruct.originHeadImg);
    }

    public int hashCode() {
        String str = this.dishName;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        UrlModel urlModel = this.headImage;
        int iHashCode2 = (iHashCode + (urlModel == null ? 0 : urlModel.hashCode())) * 31;
        UrlModel urlModel2 = this.originHeadImg;
        return iHashCode2 + (urlModel2 != null ? urlModel2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RecommendInfoStruct(dishName=");
        sb.append(this.dishName);
        sb.append(", headImage=");
        sb.append(this.headImage);
        sb.append(", originHeadImg=");
        sb.append(this.originHeadImg);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.dishName);
        parcel.writeParcelable(this.headImage, i);
        parcel.writeParcelable(this.originHeadImg, i);
    }

    public final String getDishName() {
        return this.dishName;
    }

    public final UrlModel getHeadImage() {
        return this.headImage;
    }

    public final UrlModel getOriginHeadImg() {
        return this.originHeadImg;
    }

    public RecommendInfoStruct() {
        this(null, null, null);
    }

    public RecommendInfoStruct(Parcel parcel) {
        this(null, null, null);
        this.dishName = parcel.readString();
        this.headImage = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
        this.originHeadImg = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
    }

    public RecommendInfoStruct(String str, UrlModel urlModel, UrlModel urlModel2) {
        this.dishName = str;
        this.headImage = urlModel;
        this.originHeadImg = urlModel2;
    }
}
