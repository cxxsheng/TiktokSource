package com.ss.android.ugc.aweme.poi.share;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class LocalLifeShareReflowScene implements Parcelable {
    public static final Parcelable.Creator<LocalLifeShareReflowScene> CREATOR = new C445510HSg(LocalLifeShareReflowScene.class);

    @SerializedName("open")
    public final Integer a;

    @SerializedName("type")
    public final String b;

    @SerializedName("trans_schema")
    public final String c;

    @SerializedName("org_schema_ext_query")
    public final String d;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LocalLifeShareReflowScene)) {
            return false;
        }
        LocalLifeShareReflowScene localLifeShareReflowScene = (LocalLifeShareReflowScene) obj;
        return Intrinsics.areEqual(this.a, localLifeShareReflowScene.a) && Intrinsics.areEqual(this.b, localLifeShareReflowScene.b) && Intrinsics.areEqual(this.c, localLifeShareReflowScene.c) && Intrinsics.areEqual(this.d, localLifeShareReflowScene.d);
    }

    public final int hashCode() {
        Integer num = this.a;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.c;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.d;
        return iHashCode3 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LocalLifeShareReflowScene(open=");
        sb.append(this.a);
        sb.append(", type=");
        sb.append(this.b);
        sb.append(", transSchema=");
        sb.append(this.c);
        sb.append(", orgSchemaExtQuery=");
        sb.append(this.d);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        if (this.a == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.a.intValue());
        }
        parcel.writeString(this.b);
        parcel.writeString(this.c);
        parcel.writeString(this.d);
    }

    public final Integer LIZ() {
        return this.a;
    }

    public final String LIZIZ() {
        return this.d;
    }

    public final String LIZJ() {
        return this.c;
    }

    public final String getType() {
        return this.b;
    }

    public LocalLifeShareReflowScene() {
        this(0, "", "", "");
    }

    public LocalLifeShareReflowScene(Parcel parcel) {
        Integer numValueOf;
        this(0, "", "", "");
        if (parcel.readByte() == 0) {
            numValueOf = null;
        } else {
            numValueOf = Integer.valueOf(parcel.readInt());
        }
        this.a = numValueOf;
        this.b = parcel.readString();
        this.c = parcel.readString();
        this.d = parcel.readString();
    }

    public LocalLifeShareReflowScene(Integer num, String str, String str2, String str3) {
        this.a = num;
        this.b = str;
        this.c = str2;
        this.d = str3;
    }
}
