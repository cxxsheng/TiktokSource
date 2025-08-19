package com.ss.android.ugc.aweme.poi.share;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class LocalLifeShareReflow implements Parcelable {
    public static final Parcelable.Creator<LocalLifeShareReflow> CREATOR = new C445510HSg(LocalLifeShareReflow.class);

    @SerializedName("open")
    public final Integer a;

    @SerializedName("data")
    public final List<LocalLifeShareReflowScene> b;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LocalLifeShareReflow)) {
            return false;
        }
        LocalLifeShareReflow localLifeShareReflow = (LocalLifeShareReflow) obj;
        return Intrinsics.areEqual(this.a, localLifeShareReflow.a) && Intrinsics.areEqual(this.b, localLifeShareReflow.b);
    }

    public final int hashCode() {
        Integer num = this.a;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        List<LocalLifeShareReflowScene> list = this.b;
        return iHashCode + (list != null ? list.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LocalLifeShareReflow(open=");
        sb.append(this.a);
        sb.append(", data=");
        sb.append(this.b);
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
        parcel.writeTypedList(this.b);
    }

    public final List<LocalLifeShareReflowScene> LIZ() {
        return this.b;
    }

    public final Integer LIZIZ() {
        return this.a;
    }

    public LocalLifeShareReflow() {
        this(0, null);
    }

    public LocalLifeShareReflow(Parcel parcel) {
        this(0, null);
        if (parcel.readByte() == 0) {
            this.a = null;
        } else {
            this.a = Integer.valueOf(parcel.readInt());
        }
        this.b = parcel.createTypedArrayList(LocalLifeShareReflowScene.CREATOR);
    }

    public LocalLifeShareReflow(Integer num, List<LocalLifeShareReflowScene> list) {
        this.a = num;
        this.b = list;
    }
}
