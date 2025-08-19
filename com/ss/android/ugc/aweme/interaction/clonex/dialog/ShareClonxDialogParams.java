package com.ss.android.ugc.aweme.interaction.clonex.dialog;

import android.graphics.Bitmap;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.interaction.clonex.dialog.ShareClonxDialogParams;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class ShareClonxDialogParams implements Parcelable {
    public static final Parcelable.Creator<ShareClonxDialogParams> CREATOR = new Parcelable.Creator<ShareClonxDialogParams>() { // from class: X.0L4H
        @Override // android.os.Parcelable.Creator
        public final ShareClonxDialogParams[] newArray(int i) {
            return new ShareClonxDialogParams[i];
        }

        @Override // android.os.Parcelable.Creator
        public final ShareClonxDialogParams createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            int i = parcel.readInt();
            return new ShareClonxDialogParams(parcel.readString(), parcel.readString(), parcel.readString(), (Bitmap) parcel.readParcelable(ShareClonxDialogParams.class.getClassLoader()), i, parcel.readString());
        }
    };
    public final int a;
    public final String b;
    public final Bitmap c;
    public final String d;
    public final String e;
    public final String f;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ShareClonxDialogParams)) {
            return false;
        }
        ShareClonxDialogParams shareClonxDialogParams = (ShareClonxDialogParams) obj;
        return this.a == shareClonxDialogParams.a && Intrinsics.areEqual(this.b, shareClonxDialogParams.b) && Intrinsics.areEqual(this.c, shareClonxDialogParams.c) && Intrinsics.areEqual(this.d, shareClonxDialogParams.d) && Intrinsics.areEqual(this.e, shareClonxDialogParams.e) && Intrinsics.areEqual(this.f, shareClonxDialogParams.f);
    }

    public final int hashCode() {
        int i = this.a * 31;
        String str = this.b;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        Bitmap bitmap = this.c;
        int iHashCode2 = (((((iHashCode + (bitmap == null ? 0 : bitmap.hashCode())) * 31) + this.d.hashCode()) * 31) + this.e.hashCode()) * 31;
        String str2 = this.f;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ShareClonxDialogParams(shareType=");
        sb.append(this.a);
        sb.append(", shareChannel=");
        sb.append(this.b);
        sb.append(", avatarBitmap=");
        sb.append(this.c);
        sb.append(", enterFrom=");
        sb.append(this.d);
        sb.append(", enterMethod=");
        sb.append(this.e);
        sb.append(", previousPage=");
        sb.append(this.f);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(this.a);
        dest.writeString(this.b);
        dest.writeParcelable(this.c, i);
        dest.writeString(this.d);
        dest.writeString(this.e);
        dest.writeString(this.f);
    }

    public ShareClonxDialogParams(String str, String enterFrom, String enterMethod, Bitmap bitmap, int i, String str2) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        this.a = i;
        this.b = str;
        this.c = bitmap;
        this.d = enterFrom;
        this.e = enterMethod;
        this.f = str2;
    }
}
