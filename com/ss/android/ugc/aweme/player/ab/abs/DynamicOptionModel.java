package com.ss.android.ugc.aweme.player.ab.abs;

import X.C1757460vj3;
import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scene.Scene;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class DynamicOptionModel implements Parcelable {
    public static final Parcelable.Creator<DynamicOptionModel> CREATOR = new C445510HSg(DynamicOptionModel.class);

    @SerializedName("libra_key")
    public String a;

    @SerializedName("key")
    public int b;

    @SerializedName("type")
    public int c;

    @SerializedName(Scene.SCENE_SERVICE)
    public int d;

    @SerializedName("reversal")
    public int e;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DynamicOptionModel)) {
            return false;
        }
        DynamicOptionModel dynamicOptionModel = (DynamicOptionModel) obj;
        return Intrinsics.areEqual(this.a, dynamicOptionModel.a) && this.b == dynamicOptionModel.b && this.c == dynamicOptionModel.c && this.d == dynamicOptionModel.d && this.e == dynamicOptionModel.e;
    }

    public final int hashCode() {
        String str = this.a;
        return ((((((((str == null ? 0 : str.hashCode()) * 31) + this.b) * 31) + this.c) * 31) + this.d) * 31) + this.e;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DynamicOptionModel(libraKey=");
        sb.append(this.a);
        sb.append(", key=");
        sb.append(this.b);
        sb.append(", type=");
        sb.append(this.c);
        sb.append(", scene=");
        sb.append(this.d);
        sb.append(", enableReversal=");
        sb.append(this.e);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.a);
        parcel.writeInt(this.b);
        parcel.writeInt(this.c);
        parcel.writeInt(this.d);
        parcel.writeInt(this.e);
    }

    public final int LIZ() {
        return this.e;
    }

    public final int LIZIZ() {
        return this.b;
    }

    public final String LIZJ() {
        return this.a;
    }

    public final int LIZLLL() {
        return this.d;
    }

    public final int LJ() {
        return this.c;
    }

    public DynamicOptionModel() {
        this(null, 0, 0, 0, 0);
    }

    public final C1757460vj3 LJFF() {
        C1757460vj3 c1757460vj3 = new C1757460vj3();
        c1757460vj3.LIZ = this.b;
        c1757460vj3.LIZJ = this.c;
        c1757460vj3.LIZLLL = this.d;
        return c1757460vj3;
    }

    public DynamicOptionModel(Parcel parcel) {
        this(null, 0, 0, 0, 0);
        this.a = parcel.readString();
        this.b = parcel.readInt();
        this.c = parcel.readInt();
        this.d = parcel.readInt();
        this.e = parcel.readInt();
    }

    public DynamicOptionModel(String str, int i, int i2, int i3, int i4) {
        this.a = str;
        this.b = i;
        this.c = i2;
        this.d = i3;
        this.e = i4;
    }
}
