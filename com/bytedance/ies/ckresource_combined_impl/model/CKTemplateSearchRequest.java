package com.bytedance.ies.ckresource_combined_impl.model;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import com.ss.ugc.android.ckresource.CKConfig;
import com.ss.ugc.android.ckresource.network.BaseRequestModel;
import com.ss.ugc.android.ckresource.network.CKRequestUtil;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* loaded from: classes2.dex */
public final class CKTemplateSearchRequest extends BaseRequestModel {
    public final String LIZJ;
    public final String LIZLLL;
    public final long LJ;
    public final String LJFF;
    public final String LJI;
    public final String LJII;
    public final Integer LJIIIIZZ;
    public final Integer LJIIIZ;
    public final Integer LJIIJ;
    public final String LJIIJJI;
    public final String LJIIL;
    public final Boolean LJIILIIL;

    public final Object[] LIZ() {
        return new Object[]{this.LIZJ, this.LIZLLL, Long.valueOf(this.LJ), this.LJFF, this.LJI, this.LJII, this.LJIIIIZZ, this.LJIIIZ, this.LJIIJ, this.LJIIJJI, this.LJIIL, this.LJIILIIL};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof CKTemplateSearchRequest) {
            return CheckNpe.checkEqual(((CKTemplateSearchRequest) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("CKTemplateSearchRequest:%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s", LIZ());
    }

    @Override // com.ss.ugc.android.ckresource.network.BaseRequestModel
    public final HashMap<String, Object> toParamsMap(CKConfig cKConfig, Map<String, ? extends Object> map, boolean z) {
        HashMap<String, Object> map2 = new HashMap<>();
        if (z && cKConfig != null) {
            CKRequestUtil.LIZ.getClass();
            CKRequestUtil.LIZ(map2, cKConfig);
        }
        map2.put("keyword", this.LIZJ);
        map2.put("panel", this.LIZLLL);
        map2.put("category", Long.valueOf(this.LJ));
        String str = this.LJI;
        if (str != null) {
            map2.put("search_id", str);
        }
        String str2 = this.LJII;
        if (str2 != null) {
            map2.put("from_id", str2);
        }
        Boolean bool = this.LJIILIIL;
        if (bool != null) {
            map2.put("show_filtered_templates", Boolean.valueOf(bool.booleanValue()));
        }
        Integer num = this.LJIIIIZZ;
        if (num != null) {
            map2.put("cursor", Integer.valueOf(num.intValue()));
        }
        Integer num2 = this.LJIIIZ;
        if (num2 != null) {
            map2.put("count", Integer.valueOf(num2.intValue()));
        }
        Integer num3 = this.LJIIJ;
        if (num3 != null) {
            map2.put("sorting_position", Integer.valueOf(num3.intValue()));
        }
        map2.put("feature_list", this.LJFF);
        String str3 = this.LJIIJJI;
        if (str3 != null) {
            map2.put("cut_same_sdk_version", str3);
        }
        String str4 = this.LJIIL;
        if (str4 != null) {
            map2.put("material_infos", str4);
        }
        if (map != null) {
            map2.putAll(map);
        }
        return map2;
    }

    public CKTemplateSearchRequest(String str, String str2, long j, String str3, String str4, String str5, Integer num, Integer num2, Integer num3, String str6, String str7, Boolean bool, int i, DefaultConstructorMarker defaultConstructorMarker) {
        String str8 = str5;
        Integer num4 = num;
        Integer num5 = num2;
        Integer num6 = num3;
        String str9 = str6;
        String str10 = str7;
        String str11 = (i & 16) != 0 ? null : str4;
        str8 = (i & 32) != 0 ? null : str8;
        num4 = (i & 64) != 0 ? 0 : num4;
        num5 = (i & 128) != 0 ? 0 : num5;
        num6 = (i & 256) != 0 ? null : num6;
        str9 = (i & 512) != 0 ? null : str9;
        str10 = (i & 1024) != 0 ? null : str10;
        Boolean bool2 = (i & 2048) == 0 ? bool : null;
        this.LIZJ = str;
        this.LIZLLL = str2;
        this.LJ = j;
        this.LJFF = str3;
        this.LJI = str11;
        this.LJII = str8;
        this.LJIIIIZZ = num4;
        this.LJIIIZ = num5;
        this.LJIIJ = num6;
        this.LJIIJJI = str9;
        this.LJIIL = str10;
        this.LJIILIIL = bool2;
    }
}
