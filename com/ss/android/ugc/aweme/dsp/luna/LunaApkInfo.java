package com.ss.android.ugc.aweme.dsp.luna;

import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.apibean.LunaComplianceInfo;
import com.ss.android.ugc.aweme.dsp.luna.LunaApkInfo;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes35.dex */
public final class LunaApkInfo implements Parcelable {
    public static final Parcelable.Creator<LunaApkInfo> CREATOR = new Parcelable.Creator<LunaApkInfo>() { // from class: X.12Ot
        @Override // android.os.Parcelable.Creator
        public final LunaApkInfo[] newArray(int i) {
            return new LunaApkInfo[i];
        }

        @Override // android.os.Parcelable.Creator
        public final LunaApkInfo createFromParcel(Parcel parcel) {
            LunaComplianceInfo lunaComplianceInfoCreateFromParcel;
            boolean z;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            if (parcel.readInt() == 0) {
                lunaComplianceInfoCreateFromParcel = null;
            } else {
                lunaComplianceInfoCreateFromParcel = LunaComplianceInfo.CREATOR.createFromParcel(parcel);
            }
            LunaComplianceInfo lunaComplianceInfo = lunaComplianceInfoCreateFromParcel;
            String string = parcel.readString();
            ArrayList<String> arrayListCreateStringArrayList = parcel.createStringArrayList();
            String string2 = parcel.readString();
            String string3 = parcel.readString();
            boolean z2 = false;
            if (parcel.readInt() != 0) {
                z = true;
            } else {
                z = false;
            }
            if (parcel.readInt() != 0) {
                z2 = true;
            }
            return new LunaApkInfo(lunaComplianceInfo, string, arrayListCreateStringArrayList, string2, string3, z, z2);
        }
    };
    public final LunaComplianceInfo a;
    public final String b;
    public final List<String> c;
    public final String d;
    public final String e;
    public final boolean f;
    public final boolean g;

    /* JADX WARN: Multi-variable type inference failed */
    public LunaApkInfo() {
        this(null, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, NitaOptAB.OPEN_ALL);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LunaApkInfo)) {
            return false;
        }
        LunaApkInfo lunaApkInfo = (LunaApkInfo) obj;
        return Intrinsics.areEqual(this.a, lunaApkInfo.a) && Intrinsics.areEqual(this.b, lunaApkInfo.b) && Intrinsics.areEqual(this.c, lunaApkInfo.c) && Intrinsics.areEqual(this.d, lunaApkInfo.d) && Intrinsics.areEqual(this.e, lunaApkInfo.e) && this.f == lunaApkInfo.f && this.g == lunaApkInfo.g;
    }

    public final int hashCode() {
        LunaComplianceInfo lunaComplianceInfo = this.a;
        int iHashCode = (lunaComplianceInfo == null ? 0 : lunaComplianceInfo.hashCode()) * 31;
        String str = this.b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        List<String> list = this.c;
        int iHashCode3 = (iHashCode2 + (list == null ? 0 : list.hashCode())) * 31;
        String str2 = this.d;
        return ((((((iHashCode3 + (str2 != null ? str2.hashCode() : 0)) * 31) + this.e.hashCode()) * 31) + (this.f ? 1231 : 1237)) * 31) + (this.g ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LunaApkInfo(complianceInfo=");
        sb.append(this.a);
        sb.append(", downloadLink=");
        sb.append(this.b);
        sb.append(", backUpDownloadLink=");
        sb.append(this.c);
        sb.append(", zlinkId=");
        sb.append(this.d);
        sb.append(", monitorScene=");
        sb.append(this.e);
        sb.append(", lunaPkgFileExists=");
        sb.append(this.f);
        sb.append(", cacheFileExists=");
        sb.append(this.g);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        LunaComplianceInfo lunaComplianceInfo = this.a;
        if (lunaComplianceInfo == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            lunaComplianceInfo.writeToParcel(dest, i);
        }
        dest.writeString(this.b);
        dest.writeStringList(this.c);
        dest.writeString(this.d);
        dest.writeString(this.e);
        dest.writeInt(this.f ? 1 : 0);
        dest.writeInt(this.g ? 1 : 0);
    }

    public /* synthetic */ LunaApkInfo(LunaComplianceInfo lunaComplianceInfo, String str, List list, String str2, String str3, int i) {
        this((i & 1) != 0 ? null : lunaComplianceInfo, (i & 2) != 0 ? null : str, (i & 4) != 0 ? null : list, (i & 8) == 0 ? str2 : null, (i & 16) != 0 ? "luna_download" : str3, false, false);
    }

    public LunaApkInfo(LunaComplianceInfo lunaComplianceInfo, String str, List<String> list, String str2, String monitorScene, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(monitorScene, "monitorScene");
        this.a = lunaComplianceInfo;
        this.b = str;
        this.c = list;
        this.d = str2;
        this.e = monitorScene;
        this.f = z;
        this.g = z2;
    }
}
