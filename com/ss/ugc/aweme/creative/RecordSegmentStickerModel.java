package com.ss.ugc.aweme.creative;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.ugc.aweme.creative.RecordSegmentStickerModel;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public class RecordSegmentStickerModel implements Parcelable, Serializable {
    public static final Parcelable.Creator<RecordSegmentStickerModel> CREATOR = new Parcelable.Creator<RecordSegmentStickerModel>() { // from class: X.0GM2
        @Override // android.os.Parcelable.Creator
        public final RecordSegmentStickerModel[] newArray(int i) {
            return new RecordSegmentStickerModel[i];
        }

        @Override // android.os.Parcelable.Creator
        public final RecordSegmentStickerModel createFromParcel(Parcel parcel) {
            Float fValueOf;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            String string = parcel.readString();
            String string2 = parcel.readString();
            String string3 = parcel.readString();
            String string4 = parcel.readString();
            if (parcel.readInt() == 0) {
                fValueOf = null;
            } else {
                fValueOf = Float.valueOf(parcel.readFloat());
            }
            return new RecordSegmentStickerModel(string, string2, string3, string4, fValueOf, parcel.readString(), parcel.readString());
        }
    };

    @SerializedName("aigc_extra_info")
    public String aigcExtraInfo;

    @SerializedName("aigc_type")
    public String aigcType;

    @SerializedName("effect_extra")
    public String effectExtra;

    @SerializedName("original_prop_id")
    public String originalPropId;

    @SerializedName("sticker_default_cover_frame_timestamp")
    public Float stickerDefaultCoverFrameTimestamp;

    @SerializedName("sticker_id")
    public String stickerId;

    @SerializedName("sticker_type")
    public String stickerType;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.stickerId);
        dest.writeString(this.stickerType);
        dest.writeString(this.aigcType);
        dest.writeString(this.originalPropId);
        Float f = this.stickerDefaultCoverFrameTimestamp;
        if (f == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeFloat(f.floatValue());
        }
        dest.writeString(this.aigcExtraInfo);
        dest.writeString(this.effectExtra);
    }

    public final String getAigcExtraInfo() {
        return this.aigcExtraInfo;
    }

    public final String getAigcType() {
        return this.aigcType;
    }

    public final String getEffectExtra() {
        return this.effectExtra;
    }

    public final String getOriginalPropId() {
        return this.originalPropId;
    }

    public final Float getStickerDefaultCoverFrameTimestamp() {
        return this.stickerDefaultCoverFrameTimestamp;
    }

    public final String getStickerId() {
        return this.stickerId;
    }

    public final String getStickerType() {
        return this.stickerType;
    }

    public RecordSegmentStickerModel() {
        this(null, null, null, null, null, null, null);
    }

    public final void setAigcExtraInfo(String str) {
        this.aigcExtraInfo = str;
    }

    public final void setAigcType(String str) {
        this.aigcType = str;
    }

    public final void setEffectExtra(String str) {
        this.effectExtra = str;
    }

    public final void setOriginalPropId(String str) {
        this.originalPropId = str;
    }

    public final void setStickerDefaultCoverFrameTimestamp(Float f) {
        this.stickerDefaultCoverFrameTimestamp = f;
    }

    public final void setStickerId(String str) {
        this.stickerId = str;
    }

    public final void setStickerType(String str) {
        this.stickerType = str;
    }

    public RecordSegmentStickerModel(String str, String str2, String str3, String str4, Float f, String str5, String str6) {
        this.stickerId = str;
        this.stickerType = str2;
        this.aigcType = str3;
        this.originalPropId = str4;
        this.stickerDefaultCoverFrameTimestamp = f;
        this.aigcExtraInfo = str5;
        this.effectExtra = str6;
    }
}
