package com.ss.ugc.aweme.sticker;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.ugc.aweme.sticker.BasicConfig;
import com.ss.ugc.aweme.sticker.NewHashtagStickerConfig;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public class NewHashtagStickerConfig implements Parcelable, Serializable {
    public static final Parcelable.Creator<NewHashtagStickerConfig> CREATOR = new Parcelable.Creator<NewHashtagStickerConfig>() { // from class: X.0LEY
        @Override // android.os.Parcelable.Creator
        public final NewHashtagStickerConfig[] newArray(int i) {
            return new NewHashtagStickerConfig[i];
        }

        @Override // android.os.Parcelable.Creator
        public final NewHashtagStickerConfig createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new NewHashtagStickerConfig((BasicConfig) parcel.readParcelable(NewHashtagStickerConfig.class.getClassLoader()), parcel.readString(), parcel.readString());
        }
    };

    @SerializedName("basic")
    public BasicConfig basic;

    @SerializedName("challenge_id")
    public String challengeId;

    @SerializedName("text_info")
    public String textInfo;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeParcelable(this.basic, i);
        dest.writeString(this.textInfo);
        dest.writeString(this.challengeId);
    }

    public final BasicConfig getBasic() {
        return this.basic;
    }

    public final String getChallengeId() {
        return this.challengeId;
    }

    public final String getTextInfo() {
        return this.textInfo;
    }

    public final void setBasic(BasicConfig basicConfig) {
        Intrinsics.checkNotNullParameter(basicConfig, "<set-?>");
        this.basic = basicConfig;
    }

    public final void setChallengeId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.challengeId = str;
    }

    public final void setTextInfo(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.textInfo = str;
    }

    public NewHashtagStickerConfig(BasicConfig basic, String textInfo, String challengeId) {
        Intrinsics.checkNotNullParameter(basic, "basic");
        Intrinsics.checkNotNullParameter(textInfo, "textInfo");
        Intrinsics.checkNotNullParameter(challengeId, "challengeId");
        this.basic = basic;
        this.textInfo = textInfo;
        this.challengeId = challengeId;
    }
}
