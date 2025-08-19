package com.ss.android.ugc.aweme.shortvideo.beauty;

import X.C0RYM;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.shortvideo.beauty.BeautyMetadata;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class BeautyMetadata implements Serializable, Parcelable {
    public static final C0RYM CREATOR = new Parcelable.Creator<BeautyMetadata>() { // from class: X.0RYM
        @Override // android.os.Parcelable.Creator
        public final BeautyMetadata[] newArray(int i) {
            return new BeautyMetadata[i];
        }

        @Override // android.os.Parcelable.Creator
        public final BeautyMetadata createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new BeautyMetadata(parcel);
        }
    };

    @SerializedName("te_record_beauty_id")
    public String beautyId;

    @SerializedName("te_record_beauty_name")
    public String beautyName;

    @SerializedName("te_record_beauty_res")
    public String beautyRes;

    @SerializedName("te_record_beauty_strength")
    public String beautyStrength;

    @SerializedName("te_record_beauty_res_valid")
    public String beautyValid;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public final String getBeautyId() {
        return this.beautyId;
    }

    public final String getBeautyName() {
        return this.beautyName;
    }

    public final String getBeautyRes() {
        return this.beautyRes;
    }

    public final String getBeautyStrength() {
        return this.beautyStrength;
    }

    public final String getBeautyValid() {
        return this.beautyValid;
    }

    public BeautyMetadata() {
        this.beautyName = "";
        this.beautyStrength = "";
        this.beautyId = "";
        this.beautyRes = "";
        this.beautyValid = "";
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BeautyMetadata:id=");
        sb.append(this.beautyId);
        sb.append(",name=");
        sb.append(this.beautyName);
        sb.append(",strength=");
        sb.append(this.beautyStrength);
        sb.append(",res=");
        sb.append(this.beautyRes);
        sb.append(",valid=");
        sb.append(this.beautyValid);
        return StringBuilderCache.release(sb);
    }

    public final void setBeautyId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.beautyId = str;
    }

    public final void setBeautyName(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.beautyName = str;
    }

    public final void setBeautyRes(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.beautyRes = str;
    }

    public final void setBeautyStrength(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.beautyStrength = str;
    }

    public final void setBeautyValid(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.beautyValid = str;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public BeautyMetadata(Parcel parcel) {
        this();
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        String string = parcel.readString();
        this.beautyName = string == null ? "" : string;
        String string2 = parcel.readString();
        this.beautyStrength = string2 == null ? "" : string2;
        String string3 = parcel.readString();
        this.beautyId = string3 == null ? "" : string3;
        String string4 = parcel.readString();
        this.beautyRes = string4 == null ? "" : string4;
        String string5 = parcel.readString();
        this.beautyValid = string5 != null ? string5 : "";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.beautyName);
        dest.writeString(this.beautyStrength);
        dest.writeString(this.beautyId);
        dest.writeString(this.beautyRes);
        dest.writeString(this.beautyValid);
    }
}
