package com.ss.android.ugc.aweme.aigc.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.aigc.model.AigcProcessResponseJson;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class AigcProcessResponseJson implements Parcelable, Serializable {
    public static final Parcelable.Creator<AigcProcessResponseJson> CREATOR = new Parcelable.Creator<AigcProcessResponseJson>() { // from class: X.0GFc
        @Override // android.os.Parcelable.Creator
        public final AigcProcessResponseJson[] newArray(int i) {
            return new AigcProcessResponseJson[i];
        }

        @Override // android.os.Parcelable.Creator
        public final AigcProcessResponseJson createFromParcel(Parcel parcel) {
            boolean z;
            Boolean boolValueOf;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            if (parcel.readInt() == 0) {
                boolValueOf = null;
            } else {
                if (parcel.readInt() != 0) {
                    z = true;
                } else {
                    z = false;
                }
                boolValueOf = Boolean.valueOf(z);
            }
            return new AigcProcessResponseJson(boolValueOf, parcel.readString(), parcel.readString(), parcel.readString());
        }
    };

    @SerializedName("effect_extra")
    public final String effectExtra;

    @SerializedName("effect_id")
    public final String effectId;

    @SerializedName("is_pass")
    public final Boolean isPass;

    @SerializedName("Output")
    public final String output;

    public final AigcProcessResponseJson copy(Boolean bool, String str, String str2, String str3) {
        return new AigcProcessResponseJson(bool, str, str2, str3);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AigcProcessResponseJson)) {
            return false;
        }
        AigcProcessResponseJson aigcProcessResponseJson = (AigcProcessResponseJson) obj;
        return Intrinsics.areEqual(this.isPass, aigcProcessResponseJson.isPass) && Intrinsics.areEqual(this.effectId, aigcProcessResponseJson.effectId) && Intrinsics.areEqual(this.effectExtra, aigcProcessResponseJson.effectExtra) && Intrinsics.areEqual(this.output, aigcProcessResponseJson.output);
    }

    public int hashCode() {
        Boolean bool = this.isPass;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        String str = this.effectId;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.effectExtra;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.output;
        return iHashCode3 + (str3 != null ? str3.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AigcProcessResponseJson(isPass=");
        sb.append(this.isPass);
        sb.append(", effectId=");
        sb.append(this.effectId);
        sb.append(", effectExtra=");
        sb.append(this.effectExtra);
        sb.append(", output=");
        sb.append(this.output);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        int iBooleanValue;
        Intrinsics.checkNotNullParameter(dest, "dest");
        Boolean bool = this.isPass;
        if (bool == null) {
            iBooleanValue = 0;
        } else {
            dest.writeInt(1);
            iBooleanValue = bool.booleanValue();
        }
        dest.writeInt(iBooleanValue);
        dest.writeString(this.effectId);
        dest.writeString(this.effectExtra);
        dest.writeString(this.output);
    }

    public final String getEffectExtra() {
        return this.effectExtra;
    }

    public final String getEffectId() {
        return this.effectId;
    }

    public final String getOutput() {
        return this.output;
    }

    public final Boolean isPass() {
        return this.isPass;
    }

    public AigcProcessResponseJson() {
        this(null, null, null, null);
    }

    public AigcProcessResponseJson(Boolean bool, String str, String str2, String str3) {
        this.isPass = bool;
        this.effectId = str;
        this.effectExtra = str2;
        this.output = str3;
    }
}
