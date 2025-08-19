package com.bytedance.bdp.appbase.approute.contextservice.entity;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class NavigateToMiniAppEntity {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final JSONObject LIZLLL;
    public final String LJ;
    public final String LJFF;
    public final String LJI;
    public final String LJII;
    public final String LJIIIIZZ;

    public final NavigateToMiniAppEntity copy(String appId, String str, String str2, JSONObject jSONObject, String str3, String str4, String str5, String str6, String str7) {
        Intrinsics.checkNotNullParameter(appId, "appId");
        return new NavigateToMiniAppEntity(appId, str, str2, jSONObject, str3, str4, str5, str6, str7);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof NavigateToMiniAppEntity)) {
            return false;
        }
        NavigateToMiniAppEntity navigateToMiniAppEntity = (NavigateToMiniAppEntity) obj;
        return Intrinsics.areEqual(this.LIZ, navigateToMiniAppEntity.LIZ) && Intrinsics.areEqual(this.LIZIZ, navigateToMiniAppEntity.LIZIZ) && Intrinsics.areEqual(this.LIZJ, navigateToMiniAppEntity.LIZJ) && Intrinsics.areEqual(this.LIZLLL, navigateToMiniAppEntity.LIZLLL) && Intrinsics.areEqual(this.LJ, navigateToMiniAppEntity.LJ) && Intrinsics.areEqual(this.LJFF, navigateToMiniAppEntity.LJFF) && Intrinsics.areEqual(this.LJI, navigateToMiniAppEntity.LJI) && Intrinsics.areEqual(this.LJII, navigateToMiniAppEntity.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, navigateToMiniAppEntity.LJIIIIZZ);
    }

    public int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        String str = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        JSONObject jSONObject = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (jSONObject == null ? 0 : jSONObject.hashCode())) * 31;
        String str3 = this.LJ;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LJFF;
        int iHashCode6 = (iHashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.LJI;
        int iHashCode7 = (iHashCode6 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.LJII;
        int iHashCode8 = (iHashCode7 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.LJIIIIZZ;
        return iHashCode8 + (str7 != null ? str7.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("NavigateToMiniAppEntity(appId=");
        sb.append(this.LIZ);
        sb.append(", startPage=");
        sb.append(this.LIZIZ);
        sb.append(", query=");
        sb.append(this.LIZJ);
        sb.append(", extraData=");
        sb.append(this.LIZLLL);
        sb.append(", versionType=");
        sb.append(this.LJ);
        sb.append(", callFrom=");
        sb.append(this.LJFF);
        sb.append(", location=");
        sb.append(this.LJI);
        sb.append(", _from=");
        sb.append(this.LJII);
        sb.append(", navigateReason=");
        sb.append(this.LJIIIIZZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getAppId() {
        return this.LIZ;
    }

    public final String getCallFrom() {
        return this.LJFF;
    }

    public final JSONObject getExtraData() {
        return this.LIZLLL;
    }

    public final String getLocation() {
        return this.LJI;
    }

    public final String getNavigateReason() {
        return this.LJIIIIZZ;
    }

    public final String getQuery() {
        return this.LIZJ;
    }

    public final String getStartPage() {
        return this.LIZIZ;
    }

    public final String getVersionType() {
        return this.LJ;
    }

    public final String get_from() {
        return this.LJII;
    }

    public NavigateToMiniAppEntity(String appId, String str, String str2, JSONObject jSONObject, String str3, String str4, String str5, String str6, String str7) {
        Intrinsics.checkNotNullParameter(appId, "appId");
        this.LIZ = appId;
        this.LIZIZ = str;
        this.LIZJ = str2;
        this.LIZLLL = jSONObject;
        this.LJ = str3;
        this.LJFF = str4;
        this.LJI = str5;
        this.LJII = str6;
        this.LJIIIIZZ = str7;
    }
}
