package com.ss.android.ugc.aweme.shortvideo.editmodel;

import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.shortvideo.editmodel.UGCFusionPostProcessResource;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class UGCFusionPostProcessResource implements Parcelable, Serializable {
    public static final Parcelable.Creator<UGCFusionPostProcessResource> CREATOR = new Parcelable.Creator<UGCFusionPostProcessResource>() { // from class: X.0GEy
        @Override // android.os.Parcelable.Creator
        public final UGCFusionPostProcessResource[] newArray(int i) {
            return new UGCFusionPostProcessResource[i];
        }

        @Override // android.os.Parcelable.Creator
        public final UGCFusionPostProcessResource createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new UGCFusionPostProcessResource(parcel.readString(), parcel.readString());
        }
    };

    @SerializedName("id")
    public final String id;

    @SerializedName("type")
    public final String type;

    public final UGCFusionPostProcessResource copy(String str, String str2) {
        return new UGCFusionPostProcessResource(str, str2);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof UGCFusionPostProcessResource)) {
            return false;
        }
        UGCFusionPostProcessResource uGCFusionPostProcessResource = (UGCFusionPostProcessResource) obj;
        return Intrinsics.areEqual(this.id, uGCFusionPostProcessResource.id) && Intrinsics.areEqual(this.type, uGCFusionPostProcessResource.type);
    }

    public int hashCode() {
        String str = this.id;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.type;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("UGCFusionPostProcessResource(id=");
        sb.append(this.id);
        sb.append(", type=");
        sb.append(this.type);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.id);
        dest.writeString(this.type);
    }

    public final String getId() {
        return this.id;
    }

    public final String getType() {
        return this.type;
    }

    public UGCFusionPostProcessResource() {
        this(null, null);
    }

    public final boolean isEffect() {
        return Intrinsics.areEqual(this.type, "effect");
    }

    public final boolean isTemplate() {
        return Intrinsics.areEqual(this.type, "tmpl");
    }

    public UGCFusionPostProcessResource(String str, String str2) {
        this.id = str;
        this.type = str2;
    }
}
