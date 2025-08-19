package com.ss.ugc.aweme.sticker;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.ugc.aweme.sticker.BasicConfig;
import com.ss.ugc.aweme.sticker.HashtagStickerConfig;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public class HashtagStickerConfig implements Parcelable, Serializable {
    public static final Parcelable.Creator<HashtagStickerConfig> CREATOR = new Parcelable.Creator<HashtagStickerConfig>() { // from class: X.0LA7
        @Override // android.os.Parcelable.Creator
        public final HashtagStickerConfig[] newArray(int i) {
            return new HashtagStickerConfig[i];
        }

        @Override // android.os.Parcelable.Creator
        public final HashtagStickerConfig createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new HashtagStickerConfig((BasicConfig) parcel.readParcelable(HashtagStickerConfig.class.getClassLoader()), parcel.readString());
        }
    };

    @SerializedName("basic")
    public BasicConfig basic;

    @SerializedName("name")
    public String name;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeParcelable(this.basic, i);
        dest.writeString(this.name);
    }

    public final BasicConfig getBasic() {
        return this.basic;
    }

    public final String getName() {
        return this.name;
    }

    public final void setBasic(BasicConfig basicConfig) {
        Intrinsics.checkNotNullParameter(basicConfig, "<set-?>");
        this.basic = basicConfig;
    }

    public final void setName(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.name = str;
    }

    public HashtagStickerConfig(BasicConfig basic, String name) {
        Intrinsics.checkNotNullParameter(basic, "basic");
        Intrinsics.checkNotNullParameter(name, "name");
        this.basic = basic;
        this.name = name;
    }
}
