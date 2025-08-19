package com.bytedance.android.shopping.store.utils.screenAdapt.externel;

import X.C409820FvN;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.android.shopping.store.utils.screenAdapt.externel.ExternalAdaptInfo;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class ExternalAdaptInfo implements Parcelable {
    public static final C409820FvN CREATOR = new Parcelable.Creator<ExternalAdaptInfo>() { // from class: X.0FvN
        @Override // android.os.Parcelable.Creator
        public final ExternalAdaptInfo[] newArray(int i) {
            return new ExternalAdaptInfo[i];
        }

        @Override // android.os.Parcelable.Creator
        public final ExternalAdaptInfo createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new ExternalAdaptInfo(parcel);
        }
    };
    public final boolean a;
    public final float b;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ExternalAdaptInfo{isBaseOnWidth=");
        sb.append(this.a);
        sb.append(",sizeInDp=");
        sb.append(this.b);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public ExternalAdaptInfo(Parcel parcel) {
        boolean z;
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        if (parcel.readByte() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.a = z;
        this.b = parcel.readFloat();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeByte(this.a ? (byte) 1 : (byte) 0);
        dest.writeFloat(this.b);
    }
}
