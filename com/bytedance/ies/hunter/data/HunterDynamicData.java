package com.bytedance.ies.hunter.data;

import android.os.Bundle;
import com.bytedance.ies.hunter_api.IHunterPreserveData;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes47.dex */
public final class HunterDynamicData {
    public String LIZ;
    public JSONObject LIZIZ;
    public IHunterPreserveData LIZJ;
    public Map<String, ? extends Object> LIZLLL;
    public Map<String, Object> LJ;
    public Bundle LJFF;
    public final Map<String, ? extends Object> LJI;
    public Integer LJII;
    public Object LJIIIIZZ;
    public final String LJIIIZ;
    public Long LJIIJ;
    public Long LJIIJJI;

    public HunterDynamicData() {
        this(null, null, null, null, null, null, null, null, 1023);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof HunterDynamicData)) {
            return false;
        }
        HunterDynamicData hunterDynamicData = (HunterDynamicData) obj;
        return Intrinsics.areEqual(this.LIZ, hunterDynamicData.LIZ) && Intrinsics.areEqual(this.LIZIZ, hunterDynamicData.LIZIZ) && Intrinsics.areEqual(this.LIZJ, hunterDynamicData.LIZJ) && Intrinsics.areEqual(this.LIZLLL, hunterDynamicData.LIZLLL) && Intrinsics.areEqual(this.LJ, hunterDynamicData.LJ) && Intrinsics.areEqual(this.LJFF, hunterDynamicData.LJFF) && Intrinsics.areEqual(this.LJI, hunterDynamicData.LJI) && Intrinsics.areEqual(this.LJII, hunterDynamicData.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, hunterDynamicData.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, hunterDynamicData.LJIIIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        JSONObject jSONObject = this.LIZIZ;
        int iHashCode2 = (iHashCode + (jSONObject == null ? 0 : jSONObject.hashCode())) * 31;
        IHunterPreserveData iHunterPreserveData = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (iHunterPreserveData == null ? 0 : iHunterPreserveData.hashCode())) * 31;
        Map<String, ? extends Object> map = this.LIZLLL;
        int iHashCode4 = (((iHashCode3 + (map == null ? 0 : map.hashCode())) * 31) + this.LJ.hashCode()) * 31;
        Bundle bundle = this.LJFF;
        int iHashCode5 = (iHashCode4 + (bundle == null ? 0 : bundle.hashCode())) * 31;
        Map<String, ? extends Object> map2 = this.LJI;
        int iHashCode6 = (iHashCode5 + (map2 == null ? 0 : map2.hashCode())) * 31;
        Integer num = this.LJII;
        int iHashCode7 = (iHashCode6 + (num == null ? 0 : num.hashCode())) * 31;
        Object obj = this.LJIIIIZZ;
        int iHashCode8 = (iHashCode7 + (obj == null ? 0 : obj.hashCode())) * 31;
        String str2 = this.LJIIIZ;
        return iHashCode8 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("HunterDynamicData(serverData=");
        sb.append(this.LIZ);
        sb.append(", clientData=");
        sb.append(this.LIZIZ);
        sb.append(", preserveData=");
        sb.append(this.LIZJ);
        sb.append(", extraFeData=");
        sb.append(this.LIZLLL);
        sb.append(", extraClientData=");
        sb.append(this.LJ);
        sb.append(", bundleData=");
        sb.append(this.LJFF);
        sb.append(", globalProps=");
        sb.append(this.LJI);
        sb.append(", sessionId=");
        sb.append(this.LJII);
        sb.append(", contextProviderFactory=");
        sb.append(this.LJIIIIZZ);
        sb.append(", bid=");
        sb.append(this.LJIIIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public HunterDynamicData(String str, JSONObject jSONObject, IHunterPreserveData iHunterPreserveData, Map map, Map extraClientData, Bundle bundle, Map map2, Object obj, int i) {
        str = (i & 1) != 0 ? null : str;
        jSONObject = (i & 2) != 0 ? null : jSONObject;
        iHunterPreserveData = (i & 4) != 0 ? null : iHunterPreserveData;
        map = (i & 8) != 0 ? null : map;
        extraClientData = (i & 16) != 0 ? new LinkedHashMap() : extraClientData;
        bundle = (i & 32) != 0 ? null : bundle;
        map2 = (i & 64) != 0 ? null : map2;
        obj = (i & 256) != 0 ? null : obj;
        Intrinsics.checkNotNullParameter(extraClientData, "extraClientData");
        this.LIZ = str;
        this.LIZIZ = jSONObject;
        this.LIZJ = iHunterPreserveData;
        this.LIZLLL = map;
        this.LJ = extraClientData;
        this.LJFF = bundle;
        this.LJI = map2;
        this.LJII = null;
        this.LJIIIIZZ = obj;
        this.LJIIIZ = null;
    }
}
