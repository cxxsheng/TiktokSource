package com.bytedance.ies.ugc.aweme.commercialize.splash.init;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import java.io.Serializable;

/* loaded from: classes12.dex */
public final class SplashAwemeParcelModel implements Serializable, Parcelable {
    public static final Parcelable.Creator<SplashAwemeParcelModel> CREATOR = new C445510HSg(SplashAwemeParcelModel.class);

    @SerializedName("aweme")
    public final Aweme aweme;

    @SerializedName("raw_ad_data")
    public final AwemeRawAd rawAdData;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.aweme, i);
        parcel.writeParcelable(this.rawAdData, i);
    }

    public final Aweme getAweme() {
        return this.aweme;
    }

    public final AwemeRawAd getRawAdData() {
        return this.rawAdData;
    }

    public SplashAwemeParcelModel() {
        this(null, null);
    }

    public SplashAwemeParcelModel(Parcel parcel) {
        this(null, null);
        this.aweme = (Aweme) parcel.readParcelable(Aweme.class.getClassLoader());
        this.rawAdData = (AwemeRawAd) parcel.readParcelable(AwemeRawAd.class.getClassLoader());
    }

    public SplashAwemeParcelModel(Aweme aweme, AwemeRawAd awemeRawAd) {
        this.aweme = aweme;
        this.rawAdData = awemeRawAd;
    }
}
