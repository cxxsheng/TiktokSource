package com.ss.android.ugc.aweme.aweme_luckydog_api.settings;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class UgTaskPageData implements Parcelable {
    public static final Parcelable.Creator<UgTaskPageData> CREATOR = new C445510HSg(UgTaskPageData.class);

    @SerializedName("depend_flower_plugin")
    public boolean a;

    @SerializedName("target_gecko_version")
    public long b;

    @SerializedName("enable_gecko_app_version_compatible")
    public boolean c;

    @SerializedName("prefix_to_ak_map")
    public Map<String, String> d;

    @SerializedName("ak_to_file_dir_map")
    public Map<String, String> e;

    @SerializedName("smart_router_url_prefix")
    public final String[] f;

    @SerializedName("deep_link_prefix")
    public final String[] g;

    @SerializedName("deep_link_new_task_prefix")
    public final String[] h;

    @SerializedName("enable_support_xiaomi_step")
    public boolean i;

    @SerializedName("forbid_preload_xbridge")
    public boolean j;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof UgTaskPageData)) {
            return false;
        }
        UgTaskPageData ugTaskPageData = (UgTaskPageData) obj;
        return this.a == ugTaskPageData.a && this.b == ugTaskPageData.b && this.c == ugTaskPageData.c && Intrinsics.areEqual(this.d, ugTaskPageData.d) && Intrinsics.areEqual(this.e, ugTaskPageData.e) && Intrinsics.areEqual(this.f, ugTaskPageData.f) && Intrinsics.areEqual(this.g, ugTaskPageData.g) && Intrinsics.areEqual(this.h, ugTaskPageData.h) && this.i == ugTaskPageData.i && this.j == ugTaskPageData.j;
    }

    public final int hashCode() {
        int i = this.a ? 1231 : 1237;
        long j = this.b;
        int i2 = ((((i * 31) + ((int) (j ^ (j >>> 32)))) * 31) + (this.c ? 1231 : 1237)) * 31;
        Map<String, String> map = this.d;
        int iHashCode = (i2 + (map == null ? 0 : map.hashCode())) * 31;
        Map<String, String> map2 = this.e;
        int iHashCode2 = (iHashCode + (map2 == null ? 0 : map2.hashCode())) * 31;
        String[] strArr = this.f;
        int iHashCode3 = (iHashCode2 + (strArr == null ? 0 : Arrays.hashCode(strArr))) * 31;
        String[] strArr2 = this.g;
        int iHashCode4 = (iHashCode3 + (strArr2 == null ? 0 : Arrays.hashCode(strArr2))) * 31;
        String[] strArr3 = this.h;
        return ((((iHashCode4 + (strArr3 != null ? Arrays.hashCode(strArr3) : 0)) * 31) + (this.i ? 1231 : 1237)) * 31) + (this.j ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("UgTaskPageData(isDependFlowerPlugin=");
        sb.append(this.a);
        sb.append(", targetGeckoVersion=");
        sb.append(this.b);
        sb.append(", isEnableGeckoAppVersionCompatible=");
        sb.append(this.c);
        sb.append(", prefix2AKMap=");
        sb.append(this.d);
        sb.append(", aK2FileDirMap=");
        sb.append(this.e);
        sb.append(", smartRouterUrlPrefixList=");
        sb.append(Arrays.toString(this.f));
        sb.append(", deepLinkPrefixList=");
        sb.append(Arrays.toString(this.g));
        sb.append(", deepLinkNewTaskPrefixList=");
        sb.append(Arrays.toString(this.h));
        sb.append(", enableSupportXiaoMiStep=");
        sb.append(this.i);
        sb.append(", forbidPreloadXBridge=");
        sb.append(this.j);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeByte(this.a ? (byte) 1 : (byte) 0);
        parcel.writeLong(this.b);
        parcel.writeByte(this.c ? (byte) 1 : (byte) 0);
        parcel.writeMap(this.d);
        parcel.writeMap(this.e);
        parcel.writeStringArray(this.f);
        parcel.writeStringArray(this.g);
        parcel.writeStringArray(this.h);
        parcel.writeByte(this.i ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.j ? (byte) 1 : (byte) 0);
    }

    public final Map<String, String> LIZ() {
        return this.e;
    }

    public final String[] LIZIZ() {
        return this.h;
    }

    public final String[] LIZJ() {
        return this.g;
    }

    public final boolean LIZLLL() {
        return this.i;
    }

    public final boolean LJ() {
        return this.j;
    }

    public final Map<String, String> LJFF() {
        return this.d;
    }

    public final String[] LJI() {
        return this.f;
    }

    public final long LJII() {
        return this.b;
    }

    public final boolean LJIIIIZZ() {
        return this.a;
    }

    public final boolean LJIIIZ() {
        return this.c;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [T, java.lang.Boolean] */
    /* JADX WARN: Type inference failed for: r0v5, types: [T, java.lang.Boolean] */
    public UgTaskPageData() {
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        String[] strArr = new String[0];
        String[] strArr2 = new String[0];
        String[] strArr3 = new String[0];
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        callScope.getCallResult().value = Boolean.TRUE;
        callScope.setHasMatched(true);
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Boolean.FALSE;
        }
        this(false, 0L, true, map, map2, strArr, strArr2, strArr3, true, ((Boolean) callScope.getCallResult().value).booleanValue());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [T, java.lang.Boolean] */
    /* JADX WARN: Type inference failed for: r0v27, types: [T, java.lang.Boolean] */
    public UgTaskPageData(Parcel parcel) {
        boolean z;
        boolean z2;
        boolean z3;
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        String[] strArr = new String[0];
        String[] strArr2 = new String[0];
        String[] strArr3 = new String[0];
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        callScope.getCallResult().value = Boolean.TRUE;
        callScope.setHasMatched(true);
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Boolean.FALSE;
        }
        this(false, 0L, true, map, map2, strArr, strArr2, strArr3, true, ((Boolean) callScope.getCallResult().value).booleanValue());
        if (parcel.readByte() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.a = z;
        this.b = parcel.readLong();
        if (parcel.readByte() != 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.c = z2;
        this.d = parcel.readHashMap(UgTaskPageData.class.getClassLoader());
        this.e = parcel.readHashMap(UgTaskPageData.class.getClassLoader());
        this.f = parcel.createStringArray();
        this.g = parcel.createStringArray();
        this.h = parcel.createStringArray();
        if (parcel.readByte() != 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        this.i = z3;
        this.j = parcel.readByte() != 0;
    }

    public UgTaskPageData(boolean z, long j, boolean z2, Map<String, String> map, Map<String, String> map2, String[] strArr, String[] strArr2, String[] strArr3, boolean z3, boolean z4) {
        this.a = z;
        this.b = j;
        this.c = z2;
        this.d = map;
        this.e = map2;
        this.f = strArr;
        this.g = strArr2;
        this.h = strArr3;
        this.i = z3;
        this.j = z4;
    }
}
