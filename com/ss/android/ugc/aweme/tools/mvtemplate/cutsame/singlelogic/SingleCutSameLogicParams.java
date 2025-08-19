package com.ss.android.ugc.aweme.tools.mvtemplate.cutsame.singlelogic;

import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.ies.cutsame.prepare.VEConfig;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.tools.mvtemplate.cutsame.singlelogic.SingleCutSameLogicParams;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class SingleCutSameLogicParams implements Parcelable {
    public static final Parcelable.Creator<SingleCutSameLogicParams> CREATOR = new Parcelable.Creator<SingleCutSameLogicParams>() { // from class: X.0Th5
        @Override // android.os.Parcelable.Creator
        public final SingleCutSameLogicParams[] newArray(int i) {
            return new SingleCutSameLogicParams[i];
        }

        @Override // android.os.Parcelable.Creator
        public final SingleCutSameLogicParams createFromParcel(Parcel parcel) {
            boolean z;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            String string = parcel.readString();
            String string2 = parcel.readString();
            String string3 = parcel.readString();
            ArrayList<String> arrayListCreateStringArrayList = parcel.createStringArrayList();
            VEConfig vEConfig = (VEConfig) parcel.readParcelable(SingleCutSameLogicParams.class.getClassLoader());
            if (parcel.readInt() != 0) {
                z = true;
            } else {
                z = false;
            }
            return new SingleCutSameLogicParams(string, string2, string3, arrayListCreateStringArrayList, vEConfig, z);
        }
    };
    public final String a;
    public final String b;
    public final String c;
    public final ArrayList<String> d;
    public final VEConfig e;
    public final boolean f;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SingleCutSameLogicParams)) {
            return false;
        }
        SingleCutSameLogicParams singleCutSameLogicParams = (SingleCutSameLogicParams) obj;
        return Intrinsics.areEqual(this.a, singleCutSameLogicParams.a) && Intrinsics.areEqual(this.b, singleCutSameLogicParams.b) && Intrinsics.areEqual(this.c, singleCutSameLogicParams.c) && Intrinsics.areEqual(this.d, singleCutSameLogicParams.d) && Intrinsics.areEqual(this.e, singleCutSameLogicParams.e) && this.f == singleCutSameLogicParams.f;
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.b;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.c;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        ArrayList<String> arrayList = this.d;
        int iHashCode4 = (iHashCode3 + (arrayList == null ? 0 : arrayList.hashCode())) * 31;
        VEConfig vEConfig = this.e;
        return ((iHashCode4 + (vEConfig != null ? vEConfig.hashCode() : 0)) * 31) + (this.f ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SingleCutSameLogicParams(templateId=");
        sb.append(this.a);
        sb.append(", templateUrl=");
        sb.append(this.b);
        sb.append(", md5=");
        sb.append(this.c);
        sb.append(", inputPathList=");
        sb.append(this.d);
        sb.append(", veConfig=");
        sb.append(this.e);
        sb.append(", isNLE=");
        sb.append(this.f);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.a);
        dest.writeString(this.b);
        dest.writeString(this.c);
        dest.writeStringList(this.d);
        dest.writeParcelable(this.e, i);
        dest.writeInt(this.f ? 1 : 0);
    }

    public SingleCutSameLogicParams(String str, String str2, String str3, ArrayList<String> arrayList, VEConfig vEConfig, boolean z) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = arrayList;
        this.e = vEConfig;
        this.f = z;
    }
}
