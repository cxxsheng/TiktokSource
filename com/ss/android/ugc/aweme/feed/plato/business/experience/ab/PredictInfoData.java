package com.ss.android.ugc.aweme.feed.plato.business.experience.ab;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class PredictInfoData implements Parcelable {
    public static final Parcelable.Creator<PredictInfoData> CREATOR = new C445510HSg(PredictInfoData.class);

    @SerializedName("name")
    public final String a;

    @SerializedName("key")
    public final String b;

    @SerializedName("type")
    public final int c;

    @SerializedName("source")
    public final String d;

    public final Object[] LIZ() {
        return new Object[]{this.a, this.b, Integer.valueOf(this.c), this.d};
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof PredictInfoData) {
            return CheckNpe.checkEqual(((PredictInfoData) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PredictInfoData:%s,%s,%s,%s", LIZ());
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.a);
        parcel.writeString(this.b);
        parcel.writeInt(this.c);
        parcel.writeString(this.d);
    }

    public final String LIZIZ() {
        return this.d;
    }

    public final int LIZJ() {
        return this.c;
    }

    public final String getKey() {
        return this.b;
    }

    public final String getName() {
        return this.a;
    }

    public PredictInfoData() {
        this("", "", 1, "cloud");
    }

    public PredictInfoData(Parcel parcel) {
        this("", "", 1, "cloud");
        this.a = parcel.readString();
        this.b = parcel.readString();
        this.c = parcel.readInt();
        this.d = parcel.readString();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PredictInfoData(String key, int i, String source) {
        this(key, key, i, source);
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(source, "source");
    }

    public PredictInfoData(String name, String key, int i, String source) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(source, "source");
        this.a = name;
        this.b = key;
        this.c = i;
        this.d = source;
    }
}
