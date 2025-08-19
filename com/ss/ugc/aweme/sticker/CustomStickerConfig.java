package com.ss.ugc.aweme.sticker;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.ugc.aweme.sticker.BasicConfig;
import com.ss.ugc.aweme.sticker.CustomStickerConfig;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public class CustomStickerConfig implements Parcelable, Serializable {
    public static final Parcelable.Creator<CustomStickerConfig> CREATOR = new Parcelable.Creator<CustomStickerConfig>() { // from class: X.0LE8
        @Override // android.os.Parcelable.Creator
        public final CustomStickerConfig[] newArray(int i) {
            return new CustomStickerConfig[i];
        }

        @Override // android.os.Parcelable.Creator
        public final CustomStickerConfig createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new CustomStickerConfig((BasicConfig) parcel.readParcelable(CustomStickerConfig.class.getClassLoader()), parcel.createStringArrayList(), parcel.readString(), parcel.readString(), parcel.readString());
        }
    };

    @SerializedName("basic")
    public BasicConfig basic;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public String extra;

    @SerializedName("extra2")
    public String extra2;

    @SerializedName("extra3")
    public String extra3;

    @SerializedName("image_path_list")
    public List<String> imagePathList;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeParcelable(this.basic, i);
        dest.writeStringList(this.imagePathList);
        dest.writeString(this.extra);
        dest.writeString(this.extra2);
        dest.writeString(this.extra3);
    }

    public final BasicConfig getBasic() {
        return this.basic;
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

    public final List<String> getImagePathList() {
        return this.imagePathList;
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

    public final void setImagePathList(List<String> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.imagePathList = list;
    }

    public CustomStickerConfig(BasicConfig basic, List<String> imagePathList, String str, String str2, String str3) {
        Intrinsics.checkNotNullParameter(basic, "basic");
        Intrinsics.checkNotNullParameter(imagePathList, "imagePathList");
        this.basic = basic;
        this.imagePathList = imagePathList;
        this.extra = str;
        this.extra2 = str2;
        this.extra3 = str3;
    }
}
