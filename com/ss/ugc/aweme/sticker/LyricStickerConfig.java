package com.ss.ugc.aweme.sticker;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.ugc.aweme.sticker.BasicConfig;
import com.ss.ugc.aweme.sticker.LyricStickerConfig;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public class LyricStickerConfig implements Parcelable, Serializable {
    public static final Parcelable.Creator<LyricStickerConfig> CREATOR = new Parcelable.Creator<LyricStickerConfig>() { // from class: X.0LED
        @Override // android.os.Parcelable.Creator
        public final LyricStickerConfig[] newArray(int i) {
            return new LyricStickerConfig[i];
        }

        @Override // android.os.Parcelable.Creator
        public final LyricStickerConfig createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new LyricStickerConfig((BasicConfig) parcel.readParcelable(LyricStickerConfig.class.getClassLoader()), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString());
        }
    };

    @SerializedName("basic")
    public BasicConfig basic;

    @SerializedName("effect_identifer")
    public String effectIdentifer;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public String extra;

    @SerializedName("extra2")
    public String extra2;

    @SerializedName("extra3")
    public String extra3;

    @SerializedName("music_id")
    public String musicId;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeParcelable(this.basic, i);
        dest.writeString(this.effectIdentifer);
        dest.writeString(this.musicId);
        dest.writeString(this.extra);
        dest.writeString(this.extra2);
        dest.writeString(this.extra3);
    }

    public final BasicConfig getBasic() {
        return this.basic;
    }

    public final String getEffectIdentifer() {
        return this.effectIdentifer;
    }

    public final String getExtra() {
        return this.extra;
    }

    public final String getExtra2() {
        return this.extra2;
    }

    public final String getExtra3() {
        return this.extra3;
    }

    public final String getMusicId() {
        return this.musicId;
    }

    public final void setExtra(String str) {
        this.extra = str;
    }

    public final void setExtra2(String str) {
        this.extra2 = str;
    }

    public final void setExtra3(String str) {
        this.extra3 = str;
    }

    public final void setMusicId(String str) {
        this.musicId = str;
    }

    public final void setBasic(BasicConfig basicConfig) {
        Intrinsics.checkNotNullParameter(basicConfig, "<set-?>");
        this.basic = basicConfig;
    }

    public final void setEffectIdentifer(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.effectIdentifer = str;
    }

    public LyricStickerConfig(BasicConfig basic, String effectIdentifer, String str, String str2, String str3, String str4) {
        Intrinsics.checkNotNullParameter(basic, "basic");
        Intrinsics.checkNotNullParameter(effectIdentifer, "effectIdentifer");
        this.basic = basic;
        this.effectIdentifer = effectIdentifer;
        this.musicId = str;
        this.extra = str2;
        this.extra2 = str3;
        this.extra3 = str4;
    }
}
