package com.ss.android.ugc.aweme.feed.model.playable;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import java.io.Serializable;
import kotlin.jvm.JvmStatic;

/* loaded from: classes26.dex */
public final class PlayableLandPageConfig implements Serializable, Parcelable {
    public static final Parcelable.Creator<PlayableLandPageConfig> CREATOR = new C445510HSg(PlayableLandPageConfig.class);
    public static final Companion Companion = new Companion();

    @SerializedName("playable_style")
    public String playableStyle;

    @SerializedName("playable_with_rifle")
    public Integer playableWithRifle;

    @JvmStatic
    public static final boolean useRifle(AwemeRawAd awemeRawAd) {
        Companion.getClass();
        return Companion.LIZ(awemeRawAd);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        if (this.playableWithRifle == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.playableWithRifle.intValue());
        }
        parcel.writeString(this.playableStyle);
    }

    public PlayableLandPageConfig() {
    }

    public final String getPlayableStyle() {
        return this.playableStyle;
    }

    public final Integer getPlayableWithRifle() {
        return this.playableWithRifle;
    }

    public final void setPlayableStyle(String str) {
        this.playableStyle = str;
    }

    public final void setPlayableWithRifle(Integer num) {
        this.playableWithRifle = num;
    }

    public static final class Companion {
        @JvmStatic
        public static boolean LIZ(AwemeRawAd awemeRawAd) {
            PlayableLandPageConfig playableLandPageConfig;
            Integer playableWithRifle;
            if (awemeRawAd != null && (playableLandPageConfig = awemeRawAd.getPlayableLandPageConfig()) != null && (playableWithRifle = playableLandPageConfig.getPlayableWithRifle()) != null && playableWithRifle.intValue() == 1) {
                return true;
            }
            return false;
        }
    }

    public PlayableLandPageConfig(Parcel parcel) {
        Integer numValueOf;
        if (parcel.readByte() == 0) {
            numValueOf = null;
        } else {
            numValueOf = Integer.valueOf(parcel.readInt());
        }
        this.playableWithRifle = numValueOf;
        this.playableStyle = parcel.readString();
    }
}
