package com.ss.ugc.aweme.sticker;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.ugc.aweme.creation.base.User;
import com.ss.ugc.aweme.sticker.BasicConfig;
import com.ss.ugc.aweme.sticker.MentionStickerConfig;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public class MentionStickerConfig implements Parcelable, Serializable {
    public static final Parcelable.Creator<MentionStickerConfig> CREATOR = new Parcelable.Creator<MentionStickerConfig>() { // from class: X.0LBH
        @Override // android.os.Parcelable.Creator
        public final MentionStickerConfig[] newArray(int i) {
            return new MentionStickerConfig[i];
        }

        @Override // android.os.Parcelable.Creator
        public final MentionStickerConfig createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new MentionStickerConfig((BasicConfig) parcel.readParcelable(MentionStickerConfig.class.getClassLoader()), (User) parcel.readParcelable(MentionStickerConfig.class.getClassLoader()));
        }
    };

    @SerializedName("basic")
    public BasicConfig basic;

    @SerializedName("user")
    public User user;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeParcelable(this.basic, i);
        dest.writeParcelable(this.user, i);
    }

    public final BasicConfig getBasic() {
        return this.basic;
    }

    public final User getUser() {
        return this.user;
    }

    public final void setBasic(BasicConfig basicConfig) {
        Intrinsics.checkNotNullParameter(basicConfig, "<set-?>");
        this.basic = basicConfig;
    }

    public final void setUser(User user) {
        Intrinsics.checkNotNullParameter(user, "<set-?>");
        this.user = user;
    }

    public MentionStickerConfig(BasicConfig basic, User user) {
        Intrinsics.checkNotNullParameter(basic, "basic");
        Intrinsics.checkNotNullParameter(user, "user");
        this.basic = basic;
        this.user = user;
    }
}
