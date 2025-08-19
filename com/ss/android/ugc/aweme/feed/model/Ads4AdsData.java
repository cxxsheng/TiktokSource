package com.ss.android.ugc.aweme.feed.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class Ads4AdsData implements Serializable, Parcelable {
    public static final Parcelable.Creator<Ads4AdsData> CREATOR = new C445510HSg(Ads4AdsData.class);
    public static final Companion Companion = new Companion();

    @SerializedName("button_text")
    public final String buttonText;

    @SerializedName("hint_text")
    public final String hintText;

    @SerializedName("type")
    public final int type;

    @SerializedName("web_url")
    public final String webUrl;

    @JvmStatic
    public static final boolean isAdsForAds(Aweme aweme) {
        Companion.getClass();
        return Companion.LIZ(aweme);
    }

    @JvmStatic
    public static final boolean isAdsForAds(AwemeRawAd awemeRawAd) {
        Companion.getClass();
        return Companion.LIZIZ(awemeRawAd);
    }

    public final Ads4AdsData copy(int i, String str, String str2, String str3) {
        return new Ads4AdsData(i, str, str2, str3);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Ads4AdsData)) {
            return false;
        }
        Ads4AdsData ads4AdsData = (Ads4AdsData) obj;
        return this.type == ads4AdsData.type && Intrinsics.areEqual(this.hintText, ads4AdsData.hintText) && Intrinsics.areEqual(this.buttonText, ads4AdsData.buttonText) && Intrinsics.areEqual(this.webUrl, ads4AdsData.webUrl);
    }

    public int hashCode() {
        int i = this.type * 31;
        String str = this.hintText;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.buttonText;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.webUrl;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Ads4AdsData(type=");
        sb.append(this.type);
        sb.append(", hintText=");
        sb.append(this.hintText);
        sb.append(", buttonText=");
        sb.append(this.buttonText);
        sb.append(", webUrl=");
        sb.append(this.webUrl);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.type);
        parcel.writeString(this.hintText);
        parcel.writeString(this.buttonText);
        parcel.writeString(this.webUrl);
    }

    public final String getButtonText() {
        return this.buttonText;
    }

    public final String getHintText() {
        return this.hintText;
    }

    public final int getType() {
        return this.type;
    }

    public final String getWebUrl() {
        return this.webUrl;
    }

    public Ads4AdsData() {
        this(-1, null, null, null);
    }

    public static final class Companion {
        @JvmStatic
        public static boolean LIZ(Aweme aweme) {
            AwemeRawAd awemeRawAdLIZIZ;
            Ads4AdsData ads4adsData;
            if (aweme != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) != null && (ads4adsData = awemeRawAdLIZIZ.getAds4adsData()) != null && ads4adsData.getType() == 1) {
                return true;
            }
            return false;
        }

        @JvmStatic
        public static boolean LIZIZ(AwemeRawAd awemeRawAd) {
            Ads4AdsData ads4adsData;
            if (awemeRawAd != null && (ads4adsData = awemeRawAd.getAds4adsData()) != null && ads4adsData.getType() == 1) {
                return true;
            }
            return false;
        }
    }

    public Ads4AdsData(Parcel parcel) {
        this(-1, null, null, null);
        this.type = parcel.readInt();
        this.hintText = parcel.readString();
        this.buttonText = parcel.readString();
        this.webUrl = parcel.readString();
    }

    public Ads4AdsData(int i, String str, String str2, String str3) {
        this.type = i;
        this.hintText = str;
        this.buttonText = str2;
        this.webUrl = str3;
    }
}
