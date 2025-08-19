package com.ss.ugc.aweme.sticker;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.ugc.aweme.sticker.BasicConfig;
import com.ss.ugc.aweme.sticker.InfoStickerConfig;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public class InfoStickerConfig implements Parcelable, Serializable {
    public static final Parcelable.Creator<InfoStickerConfig> CREATOR = new Parcelable.Creator<InfoStickerConfig>() { // from class: X.0LEB
        @Override // android.os.Parcelable.Creator
        public final InfoStickerConfig[] newArray(int i) {
            return new InfoStickerConfig[i];
        }

        @Override // android.os.Parcelable.Creator
        public final InfoStickerConfig createFromParcel(Parcel parcel) {
            Integer numValueOf;
            boolean z;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            BasicConfig basicConfig = (BasicConfig) parcel.readParcelable(InfoStickerConfig.class.getClassLoader());
            String string = parcel.readString();
            String string2 = parcel.readString();
            Boolean boolValueOf = null;
            if (parcel.readInt() == 0) {
                numValueOf = null;
            } else {
                numValueOf = Integer.valueOf(parcel.readInt());
            }
            if (parcel.readInt() != 0) {
                if (parcel.readInt() != 0) {
                    z = true;
                } else {
                    z = false;
                }
                boolValueOf = Boolean.valueOf(z);
            }
            return new InfoStickerConfig(basicConfig, string, string2, numValueOf, boolValueOf, parcel.readString(), parcel.readString(), parcel.readString());
        }
    };

    @SerializedName("anim_duration")
    public Integer animDuration;

    @SerializedName("anim_identifer")
    public String animIdentifer;

    @SerializedName("anim_loop")
    public Boolean animLoop;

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

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeParcelable(this.basic, i);
        dest.writeString(this.effectIdentifer);
        dest.writeString(this.animIdentifer);
        Integer num = this.animDuration;
        if (num == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num.intValue());
        }
        Boolean bool = this.animLoop;
        if (bool == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool.booleanValue() ? 1 : 0);
        }
        dest.writeString(this.extra);
        dest.writeString(this.extra2);
        dest.writeString(this.extra3);
    }

    public final Integer getAnimDuration() {
        return this.animDuration;
    }

    public final String getAnimIdentifer() {
        return this.animIdentifer;
    }

    public final Boolean getAnimLoop() {
        return this.animLoop;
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

    public final void setAnimDuration(Integer num) {
        this.animDuration = num;
    }

    public final void setAnimIdentifer(String str) {
        this.animIdentifer = str;
    }

    public final void setAnimLoop(Boolean bool) {
        this.animLoop = bool;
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

    public final void setBasic(BasicConfig basicConfig) {
        Intrinsics.checkNotNullParameter(basicConfig, "<set-?>");
        this.basic = basicConfig;
    }

    public final void setEffectIdentifer(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.effectIdentifer = str;
    }

    public InfoStickerConfig(BasicConfig basic, String effectIdentifer, String str, Integer num, Boolean bool, String str2, String str3, String str4) {
        Intrinsics.checkNotNullParameter(basic, "basic");
        Intrinsics.checkNotNullParameter(effectIdentifer, "effectIdentifer");
        this.basic = basic;
        this.effectIdentifer = effectIdentifer;
        this.animIdentifer = str;
        this.animDuration = num;
        this.animLoop = bool;
        this.extra = str2;
        this.extra2 = str3;
        this.extra3 = str4;
    }
}
