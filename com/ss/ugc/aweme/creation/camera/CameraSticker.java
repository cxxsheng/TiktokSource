package com.ss.ugc.aweme.creation.camera;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.ugc.aweme.creation.camera.CameraSticker;
import com.ss.ugc.aweme.sticker.NewHashtagStickerConfig;
import com.ss.ugc.aweme.sticker.QuickFlashStickerConfig;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public class CameraSticker implements Parcelable, Serializable {
    public static final Parcelable.Creator<CameraSticker> CREATOR = new Parcelable.Creator<CameraSticker>() { // from class: X.0LEL
        @Override // android.os.Parcelable.Creator
        public final CameraSticker[] newArray(int i) {
            return new CameraSticker[i];
        }

        @Override // android.os.Parcelable.Creator
        public final CameraSticker createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new CameraSticker((QuickFlashStickerConfig) parcel.readParcelable(CameraSticker.class.getClassLoader()), (NewHashtagStickerConfig) parcel.readParcelable(CameraSticker.class.getClassLoader()));
        }
    };

    @SerializedName("new_hashtag_sticker")
    public NewHashtagStickerConfig newHashtagSticker;

    @SerializedName("quick_flash_sticker")
    public com.ss.ugc.aweme.sticker.QuickFlashStickerConfig quickFlashSticker;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeParcelable(this.quickFlashSticker, i);
        dest.writeParcelable(this.newHashtagSticker, i);
    }

    public final NewHashtagStickerConfig getNewHashtagSticker() {
        return this.newHashtagSticker;
    }

    public final com.ss.ugc.aweme.sticker.QuickFlashStickerConfig getQuickFlashSticker() {
        return this.quickFlashSticker;
    }

    public CameraSticker() {
        this(null, null);
    }

    public final void setNewHashtagSticker(NewHashtagStickerConfig newHashtagStickerConfig) {
        this.newHashtagSticker = newHashtagStickerConfig;
    }

    public final void setQuickFlashSticker(com.ss.ugc.aweme.sticker.QuickFlashStickerConfig quickFlashStickerConfig) {
        this.quickFlashSticker = quickFlashStickerConfig;
    }

    public CameraSticker(com.ss.ugc.aweme.sticker.QuickFlashStickerConfig quickFlashStickerConfig, NewHashtagStickerConfig newHashtagStickerConfig) {
        this.quickFlashSticker = quickFlashStickerConfig;
        this.newHashtagSticker = newHashtagStickerConfig;
    }
}
