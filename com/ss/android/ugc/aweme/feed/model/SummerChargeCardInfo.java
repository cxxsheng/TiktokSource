package com.ss.android.ugc.aweme.feed.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class SummerChargeCardInfo implements Serializable, Parcelable {
    public static final Parcelable.Creator<SummerChargeCardInfo> CREATOR = new C445510HSg(SummerChargeCardInfo.class);

    @SerializedName("countdown")
    public final Long countdown;

    @SerializedName("desc_text")
    public final String descText;

    @SerializedName("charge_element_url")
    public final UrlModel elementUrl;

    @SerializedName("charge_image_url")
    public final UrlModel imageUrl;

    @SerializedName("title_text")
    public final String titleText;

    public final SummerChargeCardInfo copy(String str, String str2, Long l, UrlModel urlModel, UrlModel urlModel2) {
        return new SummerChargeCardInfo(str, str2, l, urlModel, urlModel2);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SummerChargeCardInfo)) {
            return false;
        }
        SummerChargeCardInfo summerChargeCardInfo = (SummerChargeCardInfo) obj;
        return Intrinsics.areEqual(this.titleText, summerChargeCardInfo.titleText) && Intrinsics.areEqual(this.descText, summerChargeCardInfo.descText) && Intrinsics.areEqual(this.countdown, summerChargeCardInfo.countdown) && Intrinsics.areEqual(this.imageUrl, summerChargeCardInfo.imageUrl) && Intrinsics.areEqual(this.elementUrl, summerChargeCardInfo.elementUrl);
    }

    public int hashCode() {
        String str = this.titleText;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.descText;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Long l = this.countdown;
        int iHashCode3 = (iHashCode2 + (l == null ? 0 : l.hashCode())) * 31;
        UrlModel urlModel = this.imageUrl;
        int iHashCode4 = (iHashCode3 + (urlModel == null ? 0 : urlModel.hashCode())) * 31;
        UrlModel urlModel2 = this.elementUrl;
        return iHashCode4 + (urlModel2 != null ? urlModel2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SummerChargeCardInfo(titleText=");
        sb.append(this.titleText);
        sb.append(", descText=");
        sb.append(this.descText);
        sb.append(", countdown=");
        sb.append(this.countdown);
        sb.append(", imageUrl=");
        sb.append(this.imageUrl);
        sb.append(", elementUrl=");
        sb.append(this.elementUrl);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.titleText);
        parcel.writeString(this.descText);
        if (this.countdown == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeLong(this.countdown.longValue());
        }
        parcel.writeParcelable(this.imageUrl, i);
        parcel.writeParcelable(this.elementUrl, i);
    }

    public final Long getCountdown() {
        return this.countdown;
    }

    public final String getDescText() {
        return this.descText;
    }

    public final UrlModel getElementUrl() {
        return this.elementUrl;
    }

    public final UrlModel getImageUrl() {
        return this.imageUrl;
    }

    public final String getTitleText() {
        return this.titleText;
    }

    public SummerChargeCardInfo() {
        this(null, null, null, null, null);
    }

    public SummerChargeCardInfo(Parcel parcel) {
        Long lValueOf;
        this(null, null, null, null, null);
        this.titleText = parcel.readString();
        this.descText = parcel.readString();
        if (parcel.readByte() == 0) {
            lValueOf = null;
        } else {
            lValueOf = Long.valueOf(parcel.readLong());
        }
        this.countdown = lValueOf;
        this.imageUrl = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
        this.elementUrl = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
    }

    public SummerChargeCardInfo(String str, String str2, Long l, UrlModel urlModel, UrlModel urlModel2) {
        this.titleText = str;
        this.descText = str2;
        this.countdown = l;
        this.imageUrl = urlModel;
        this.elementUrl = urlModel2;
    }
}
