package com.bytedance.android.livesdkapi.depend.model.live;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class LiveLifeModel implements Parcelable {
    public static final Parcelable.Creator<LiveLifeModel> CREATOR = new C445510HSg(LiveLifeModel.class);
    public final String a;
    public final String b;
    public final int c;
    public final String d;

    public LiveLifeModel(Parcel parcel) {
        this.a = parcel.readString();
        this.b = parcel.readString();
        this.c = parcel.readInt();
        this.d = parcel.readString();
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LiveLifeModel)) {
            return false;
        }
        LiveLifeModel liveLifeModel = (LiveLifeModel) obj;
        return Intrinsics.areEqual(this.a, liveLifeModel.a) && Intrinsics.areEqual(this.b, liveLifeModel.b) && this.c == liveLifeModel.c && Intrinsics.areEqual(this.d, liveLifeModel.d);
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.b;
        return ((((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31) + this.c) * 31) + this.d.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LiveLifeModel(liveExplainType=");
        sb.append(this.a);
        sb.append(", liveExpandType=");
        sb.append(this.b);
        sb.append(", needCircleExtendIcon=");
        sb.append(this.c);
        sb.append(", productId=");
        sb.append(this.d);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.a);
        parcel.writeString(this.b);
        parcel.writeInt(this.c);
        parcel.writeString(this.d);
    }

    public LiveLifeModel(String str, String str2, int i, String productId) {
        Intrinsics.checkNotNullParameter(productId, "productId");
        this.a = str;
        this.b = str2;
        this.c = i;
        this.d = productId;
    }
}
