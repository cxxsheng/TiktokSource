package com.ss.android.ugc.aweme.shortvideo.editmodel;

import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AigcInfoExtra;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class AigcInfoExtra implements Parcelable, Serializable {
    public static final Parcelable.Creator<AigcInfoExtra> CREATOR = new Parcelable.Creator<AigcInfoExtra>() { // from class: X.0GMq
        @Override // android.os.Parcelable.Creator
        public final AigcInfoExtra[] newArray(int i) {
            return new AigcInfoExtra[i];
        }

        @Override // android.os.Parcelable.Creator
        public final AigcInfoExtra createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new AigcInfoExtra(parcel.readString(), parcel.readString());
        }
    };

    @SerializedName("effect_extra")
    public String effectExtra;

    @SerializedName("effect_support_input_resource")
    public String inputResource;

    public final AigcInfoExtra copy(String str, String str2) {
        return new AigcInfoExtra(str, str2);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AigcInfoExtra)) {
            return false;
        }
        AigcInfoExtra aigcInfoExtra = (AigcInfoExtra) obj;
        return Intrinsics.areEqual(this.inputResource, aigcInfoExtra.inputResource) && Intrinsics.areEqual(this.effectExtra, aigcInfoExtra.effectExtra);
    }

    public int hashCode() {
        String str = this.inputResource;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.effectExtra;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AigcInfoExtra(inputResource=");
        sb.append(this.inputResource);
        sb.append(", effectExtra=");
        sb.append(this.effectExtra);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.inputResource);
        dest.writeString(this.effectExtra);
    }

    public final String getEffectExtra() {
        return this.effectExtra;
    }

    public final String getInputResource() {
        return this.inputResource;
    }

    public AigcInfoExtra() {
        this(null, null);
    }

    public final void setEffectExtra(String str) {
        this.effectExtra = str;
    }

    public final void setInputResource(String str) {
        this.inputResource = str;
    }

    public AigcInfoExtra(String str, String str2) {
        this.inputResource = str;
        this.effectExtra = str2;
    }
}
