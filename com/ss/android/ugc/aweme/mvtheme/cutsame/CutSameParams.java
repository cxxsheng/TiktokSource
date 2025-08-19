package com.ss.android.ugc.aweme.mvtheme.cutsame;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.mvtheme.cutsame.CutSameParams;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class CutSameParams implements Parcelable {
    public static final Parcelable.Creator<CutSameParams> CREATOR = new Parcelable.Creator<CutSameParams>() { // from class: X.0GtW
        @Override // android.os.Parcelable.Creator
        public final CutSameParams[] newArray(int i) {
            return new CutSameParams[i];
        }

        @Override // android.os.Parcelable.Creator
        public final CutSameParams createFromParcel(Parcel parcel) {
            boolean z;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            String string = parcel.readString();
            String string2 = parcel.readString();
            int i = parcel.readInt();
            ArrayList<String> arrayListCreateStringArrayList = parcel.createStringArrayList();
            if (parcel.readInt() != 0) {
                z = true;
            } else {
                z = false;
            }
            return new CutSameParams(string, string2, i, arrayListCreateStringArrayList, z, parcel.readBundle(CutSameParams.class.getClassLoader()));
        }
    };
    public final String a;
    public final String b;
    public final int c;
    public final ArrayList<String> d;
    public final boolean e;
    public final Bundle f;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CutSameParams)) {
            return false;
        }
        CutSameParams cutSameParams = (CutSameParams) obj;
        return Intrinsics.areEqual(this.a, cutSameParams.a) && Intrinsics.areEqual(this.b, cutSameParams.b) && this.c == cutSameParams.c && Intrinsics.areEqual(this.d, cutSameParams.d) && this.e == cutSameParams.e && Intrinsics.areEqual(this.f, cutSameParams.f);
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.b;
        int iHashCode2 = (((iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31) + this.c) * 31;
        ArrayList<String> arrayList = this.d;
        return ((((iHashCode2 + (arrayList != null ? arrayList.hashCode() : 0)) * 31) + (this.e ? 1231 : 1237)) * 31) + this.f.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CutSameParams(templateId=");
        sb.append(this.a);
        sb.append(", enterFrom=");
        sb.append(this.b);
        sb.append(", enterStyle=");
        sb.append(this.c);
        sb.append(", inputPathList=");
        sb.append(this.d);
        sb.append(", isEnterEditActivity=");
        sb.append(this.e);
        sb.append(", extraBundle=");
        sb.append(this.f);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.a);
        dest.writeString(this.b);
        dest.writeInt(this.c);
        dest.writeStringList(this.d);
        dest.writeInt(this.e ? 1 : 0);
        dest.writeBundle(this.f);
    }

    public CutSameParams(String str, String str2, int i, ArrayList<String> arrayList, boolean z, Bundle extraBundle) {
        Intrinsics.checkNotNullParameter(extraBundle, "extraBundle");
        this.a = str;
        this.b = str2;
        this.c = i;
        this.d = arrayList;
        this.e = z;
        this.f = extraBundle;
    }
}
