package com.ss.android.ugc.aweme.aigc.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.aigc.model.ReqEraseResult;
import com.ss.android.ugc.aweme.setting.CameraPositionConfigMaxFrameSize;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class ReqEraseResult implements Parcelable {
    public static final Parcelable.Creator<ReqEraseResult> CREATOR = new Parcelable.Creator<ReqEraseResult>() { // from class: X.0GSr
        @Override // android.os.Parcelable.Creator
        public final ReqEraseResult[] newArray(int i) {
            return new ReqEraseResult[i];
        }

        @Override // android.os.Parcelable.Creator
        public final ReqEraseResult createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new ReqEraseResult(parcel.readFloat(), parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readString(), parcel.readString());
        }
    };

    @SerializedName("dilate_size")
    public final int dilate_size;

    @SerializedName("encode_type")
    public final String encode_type;

    @SerializedName("max_height")
    public final int max_height;

    @SerializedName("max_width")
    public final int max_width;

    @SerializedName("quality")
    public final String quality;

    @SerializedName("strength")
    public final float strength;

    public final ReqEraseResult copy(float f, int i, int i2, int i3, String encode_type, String str) {
        Intrinsics.checkNotNullParameter(encode_type, "encode_type");
        return new ReqEraseResult(f, i, i2, i3, encode_type, str);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ReqEraseResult)) {
            return false;
        }
        ReqEraseResult reqEraseResult = (ReqEraseResult) obj;
        return Float.compare(this.strength, reqEraseResult.strength) == 0 && this.max_width == reqEraseResult.max_width && this.max_height == reqEraseResult.max_height && this.dilate_size == reqEraseResult.dilate_size && Intrinsics.areEqual(this.encode_type, reqEraseResult.encode_type) && Intrinsics.areEqual(this.quality, reqEraseResult.quality);
    }

    public int hashCode() {
        int iFloatToIntBits = ((((((((Float.floatToIntBits(this.strength) * 31) + this.max_width) * 31) + this.max_height) * 31) + this.dilate_size) * 31) + this.encode_type.hashCode()) * 31;
        String str = this.quality;
        return iFloatToIntBits + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ReqEraseResult(strength=");
        sb.append(this.strength);
        sb.append(", max_width=");
        sb.append(this.max_width);
        sb.append(", max_height=");
        sb.append(this.max_height);
        sb.append(", dilate_size=");
        sb.append(this.dilate_size);
        sb.append(", encode_type=");
        sb.append(this.encode_type);
        sb.append(", quality=");
        sb.append(this.quality);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeFloat(this.strength);
        dest.writeInt(this.max_width);
        dest.writeInt(this.max_height);
        dest.writeInt(this.dilate_size);
        dest.writeString(this.encode_type);
        dest.writeString(this.quality);
    }

    public final int getDilate_size() {
        return this.dilate_size;
    }

    public final String getEncode_type() {
        return this.encode_type;
    }

    public final int getMax_height() {
        return this.max_height;
    }

    public final int getMax_width() {
        return this.max_width;
    }

    public final String getQuality() {
        return this.quality;
    }

    public final float getStrength() {
        return this.strength;
    }

    public ReqEraseResult() {
        this(0.6f, CameraPositionConfigMaxFrameSize.DEFAULT, CameraPositionConfigMaxFrameSize.DEFAULT, 3, "p_alpha", null);
    }

    public ReqEraseResult(float f, int i, int i2, int i3, String encode_type, String str) {
        Intrinsics.checkNotNullParameter(encode_type, "encode_type");
        this.strength = f;
        this.max_width = i;
        this.max_height = i2;
        this.dilate_size = i3;
        this.encode_type = encode_type;
        this.quality = str;
    }
}
