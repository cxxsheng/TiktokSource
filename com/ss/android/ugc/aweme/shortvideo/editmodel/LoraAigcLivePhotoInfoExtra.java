package com.ss.android.ugc.aweme.shortvideo.editmodel;

import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.shortvideo.editmodel.LoraAigcLivePhotoInfoExtra;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class LoraAigcLivePhotoInfoExtra implements Parcelable, Serializable {
    public static final Parcelable.Creator<LoraAigcLivePhotoInfoExtra> CREATOR = new Parcelable.Creator<LoraAigcLivePhotoInfoExtra>() { // from class: X.0GI3
        @Override // android.os.Parcelable.Creator
        public final LoraAigcLivePhotoInfoExtra[] newArray(int i) {
            return new LoraAigcLivePhotoInfoExtra[i];
        }

        @Override // android.os.Parcelable.Creator
        public final LoraAigcLivePhotoInfoExtra createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new LoraAigcLivePhotoInfoExtra(parcel.readString(), parcel.readString(), parcel.readString());
        }
    };

    @SerializedName("aip_output_info")
    public final String aipOutputInfo;

    @SerializedName("effect_extra")
    public final String effectExtra;

    @SerializedName("static_first_frame_path")
    public final String staticFirstFramePath;

    public final LoraAigcLivePhotoInfoExtra copy(String str, String str2, String str3) {
        return new LoraAigcLivePhotoInfoExtra(str, str2, str3);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LoraAigcLivePhotoInfoExtra)) {
            return false;
        }
        LoraAigcLivePhotoInfoExtra loraAigcLivePhotoInfoExtra = (LoraAigcLivePhotoInfoExtra) obj;
        return Intrinsics.areEqual(this.staticFirstFramePath, loraAigcLivePhotoInfoExtra.staticFirstFramePath) && Intrinsics.areEqual(this.effectExtra, loraAigcLivePhotoInfoExtra.effectExtra) && Intrinsics.areEqual(this.aipOutputInfo, loraAigcLivePhotoInfoExtra.aipOutputInfo);
    }

    public int hashCode() {
        String str = this.staticFirstFramePath;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.effectExtra;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.aipOutputInfo;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LoraAigcLivePhotoInfoExtra(staticFirstFramePath=");
        sb.append(this.staticFirstFramePath);
        sb.append(", effectExtra=");
        sb.append(this.effectExtra);
        sb.append(", aipOutputInfo=");
        sb.append(this.aipOutputInfo);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.staticFirstFramePath);
        dest.writeString(this.effectExtra);
        dest.writeString(this.aipOutputInfo);
    }

    public final String getAipOutputInfo() {
        return this.aipOutputInfo;
    }

    public final String getEffectExtra() {
        return this.effectExtra;
    }

    public final String getStaticFirstFramePath() {
        return this.staticFirstFramePath;
    }

    public LoraAigcLivePhotoInfoExtra() {
        this(null, null, null);
    }

    public LoraAigcLivePhotoInfoExtra(String str, String str2, String str3) {
        this.staticFirstFramePath = str;
        this.effectExtra = str2;
        this.aipOutputInfo = str3;
    }
}
