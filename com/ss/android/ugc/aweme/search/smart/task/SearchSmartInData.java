package com.ss.android.ugc.aweme.search.smart.task;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes20.dex */
public final class SearchSmartInData {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final JSONObject LIZLLL;
    public final float LJ;
    public final boolean LJFF;
    public final String LJI;
    public final Map<String, String> LJII;
    public final String LJIIIIZZ;

    public SearchSmartInData() {
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SearchSmartInData)) {
            return false;
        }
        SearchSmartInData searchSmartInData = (SearchSmartInData) obj;
        return Intrinsics.areEqual(this.LIZ, searchSmartInData.LIZ) && Intrinsics.areEqual(this.LIZIZ, searchSmartInData.LIZIZ) && Intrinsics.areEqual(this.LIZJ, searchSmartInData.LIZJ) && Intrinsics.areEqual(this.LIZLLL, searchSmartInData.LIZLLL) && Float.compare(this.LJ, searchSmartInData.LJ) == 0 && this.LJFF == searchSmartInData.LJFF && Intrinsics.areEqual(this.LJI, searchSmartInData.LJI) && Intrinsics.areEqual(this.LJII, searchSmartInData.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, searchSmartInData.LJIIIIZZ);
    }

    public final int hashCode() {
        int iHashCode = ((((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ.hashCode()) * 31;
        JSONObject jSONObject = this.LIZLLL;
        int iHashCode2 = (((((iHashCode + (jSONObject == null ? 0 : jSONObject.hashCode())) * 31) + Float.floatToIntBits(this.LJ)) * 31) + (this.LJFF ? 1231 : 1237)) * 31;
        String str = this.LJI;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        Map<String, String> map = this.LJII;
        int iHashCode4 = (iHashCode3 + (map == null ? 0 : map.hashCode())) * 31;
        String str2 = this.LJIIIIZZ;
        return iHashCode4 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SearchSmartInData(channel=");
        sb.append(this.LIZ);
        sb.append(", scene=");
        sb.append(this.LIZIZ);
        sb.append(", businessName=");
        sb.append(this.LIZJ);
        sb.append(", params=");
        sb.append(this.LIZLLL);
        sb.append(", pendingTimeout=");
        sb.append(this.LJ);
        sb.append(", sync=");
        sb.append(this.LJFF);
        sb.append(", entrance=");
        sb.append(this.LJI);
        sb.append(", extra=");
        sb.append(this.LJII);
        sb.append(", extraInfo=");
        sb.append(this.LJIIIIZZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getBusinessName() {
        return this.LIZJ;
    }

    public final String getChannel() {
        return this.LIZ;
    }

    public final String getEntrance() {
        return this.LJI;
    }

    public final Map<String, String> getExtra() {
        return this.LJII;
    }

    public final String getExtraInfo() {
        return this.LJIIIIZZ;
    }

    public final JSONObject getParams() {
        return this.LIZLLL;
    }

    public final float getPendingTimeout() {
        return this.LJ;
    }

    public final String getScene() {
        return this.LIZIZ;
    }

    public final boolean getSync() {
        return this.LJFF;
    }

    public SearchSmartInData(String channel, String scene, String businessName, JSONObject jSONObject, float f, boolean z, String str, Map map, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        f = (i & 16) != 0 ? -1.0f : f;
        z = (i & 32) != 0 ? false : z;
        str = (i & 64) != 0 ? null : str;
        map = (i & 128) != 0 ? null : map;
        str2 = (i & 256) != 0 ? null : str2;
        Intrinsics.checkNotNullParameter(channel, "channel");
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(businessName, "businessName");
        this.LIZ = channel;
        this.LIZIZ = scene;
        this.LIZJ = businessName;
        this.LIZLLL = jSONObject;
        this.LJ = f;
        this.LJFF = z;
        this.LJI = str;
        this.LJII = map;
        this.LJIIIIZZ = str2;
    }
}
