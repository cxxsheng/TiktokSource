package com.ss.android.ugc.aweme.infoSticker.customsticker.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.infoSticker.customsticker.model.CustomStickerInfo;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class CustomStickerInfo implements Parcelable {
    public static final Parcelable.Creator<CustomStickerInfo> CREATOR = new Parcelable.Creator<CustomStickerInfo>() { // from class: X.0Rsd
        @Override // android.os.Parcelable.Creator
        public final CustomStickerInfo[] newArray(int i) {
            return new CustomStickerInfo[i];
        }

        @Override // android.os.Parcelable.Creator
        public final CustomStickerInfo createFromParcel(Parcel parcel) {
            boolean z;
            Integer numValueOf;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            String string = parcel.readString();
            String string2 = parcel.readString();
            int i = parcel.readInt();
            int i2 = parcel.readInt();
            boolean z2 = false;
            if (parcel.readInt() != 0) {
                z = true;
            } else {
                z = false;
            }
            if (parcel.readInt() != 0) {
                z2 = true;
            }
            String string3 = parcel.readString();
            if (parcel.readInt() == 0) {
                numValueOf = null;
            } else {
                numValueOf = Integer.valueOf(parcel.readInt());
            }
            return new CustomStickerInfo(string, string2, i, i2, z, z2, string3, numValueOf);
        }
    };
    public final String a;
    public final String b;
    public final int c;
    public final int d;
    public final boolean e;
    public final boolean f;
    public final String g;
    public final Integer h;
    public final Lazy i;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CustomStickerInfo)) {
            return false;
        }
        CustomStickerInfo customStickerInfo = (CustomStickerInfo) obj;
        return Intrinsics.areEqual(this.a, customStickerInfo.a) && Intrinsics.areEqual(this.b, customStickerInfo.b) && this.c == customStickerInfo.c && this.d == customStickerInfo.d && this.e == customStickerInfo.e && this.f == customStickerInfo.f && Intrinsics.areEqual(this.g, customStickerInfo.g) && Intrinsics.areEqual(this.h, customStickerInfo.h);
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = (((((((((((str == null ? 0 : str.hashCode()) * 31) + this.b.hashCode()) * 31) + this.c) * 31) + this.d) * 31) + (this.e ? 1231 : 1237)) * 31) + (this.f ? 1231 : 1237)) * 31;
        String str2 = this.g;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num = this.h;
        return iHashCode2 + (num != null ? num.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CustomStickerInfo(stickerId=");
        sb.append(this.a);
        sb.append(", path=");
        sb.append(this.b);
        sb.append(", width=");
        sb.append(this.c);
        sb.append(", height=");
        sb.append(this.d);
        sb.append(", cutout=");
        sb.append(this.e);
        sb.append(", useCrop=");
        sb.append(this.f);
        sb.append(", entrance=");
        sb.append(this.g);
        sb.append(", customCutoutModelType=");
        sb.append(this.h);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        int iIntValue;
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.a);
        dest.writeString(this.b);
        dest.writeInt(this.c);
        dest.writeInt(this.d);
        dest.writeInt(this.e ? 1 : 0);
        dest.writeInt(this.f ? 1 : 0);
        dest.writeString(this.g);
        Integer num = this.h;
        if (num == null) {
            iIntValue = 0;
        } else {
            dest.writeInt(1);
            iIntValue = num.intValue();
        }
        dest.writeInt(iIntValue);
    }

    public final HashMap<String, String> LIZ() {
        return (HashMap) this.i.getValue();
    }

    public CustomStickerInfo(String str, String path, int i, int i2, boolean z, boolean z2, String str2, Integer num) {
        Intrinsics.checkNotNullParameter(path, "path");
        this.a = str;
        this.b = path;
        this.c = i;
        this.d = i2;
        this.e = z;
        this.f = z2;
        this.g = str2;
        this.h = num;
        this.i = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 113));
    }
}
