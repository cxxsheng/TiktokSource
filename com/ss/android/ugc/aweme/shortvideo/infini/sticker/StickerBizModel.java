package com.ss.android.ugc.aweme.shortvideo.infini.sticker;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.editSticker.model.StickerMobParams;
import com.ss.android.ugc.aweme.shortvideo.infini.sticker.StickerBizModel;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class StickerBizModel implements Serializable, Parcelable {
    public static final Parcelable.Creator<StickerBizModel> CREATOR = new Parcelable.Creator<StickerBizModel>() { // from class: X.0S1k
        @Override // android.os.Parcelable.Creator
        public final StickerBizModel[] newArray(int i) {
            return new StickerBizModel[i];
        }

        @Override // android.os.Parcelable.Creator
        public final StickerBizModel createFromParcel(Parcel parcel) {
            boolean z;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            StickerMobParams stickerMobParams = (StickerMobParams) parcel.readParcelable(StickerBizModel.class.getClassLoader());
            if (parcel.readInt() != 0) {
                z = true;
            } else {
                z = false;
            }
            return new StickerBizModel(stickerMobParams, z);
        }
    };

    @SerializedName("draw_bottom_hint")
    public boolean shouldDrawBottomHint;

    @SerializedName("mob_params")
    public StickerMobParams stickerMobParams;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeParcelable(this.stickerMobParams, i);
        dest.writeInt(this.shouldDrawBottomHint ? 1 : 0);
    }

    public final boolean getShouldDrawBottomHint() {
        return this.shouldDrawBottomHint;
    }

    public final StickerMobParams getStickerMobParams() {
        return this.stickerMobParams;
    }

    public StickerBizModel() {
        this(null, true);
    }

    public final void setShouldDrawBottomHint(boolean z) {
        this.shouldDrawBottomHint = z;
    }

    public final void setStickerMobParams(StickerMobParams stickerMobParams) {
        this.stickerMobParams = stickerMobParams;
    }

    public StickerBizModel(StickerMobParams stickerMobParams, boolean z) {
        this.stickerMobParams = stickerMobParams;
        this.shouldDrawBottomHint = z;
    }
}
