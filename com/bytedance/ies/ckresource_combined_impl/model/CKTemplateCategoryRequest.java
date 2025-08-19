package com.bytedance.ies.ckresource_combined_impl.model;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import com.ss.ugc.android.ckresource.CKConfig;
import com.ss.ugc.android.ckresource.network.BaseRequestModel;
import com.ss.ugc.android.ckresource.network.CKRequestUtil;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

/* loaded from: classes2.dex */
public final class CKTemplateCategoryRequest extends BaseRequestModel {
    public final String LIZJ;
    public final long LIZLLL;
    public final String LJ;
    public final int LJFF;
    public final boolean LJI;
    public final long LJII;
    public final int LJIIIIZZ;
    public final int LJIIIZ;
    public final int LJIIJ;
    public final String LJIIJJI;
    public final String LJIIL;

    public final Object[] LIZ() {
        return new Object[]{this.LIZJ, Long.valueOf(this.LIZLLL), this.LJ, Integer.valueOf(this.LJFF), Boolean.valueOf(this.LJI), Long.valueOf(this.LJII), Integer.valueOf(this.LJIIIIZZ), Integer.valueOf(this.LJIIIZ), Integer.valueOf(this.LJIIJ), this.LJIIJJI, this.LJIIL};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof CKTemplateCategoryRequest) {
            return CheckNpe.checkEqual(((CKTemplateCategoryRequest) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("CKTemplateCategoryRequest:%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s", LIZ());
    }

    @Override // com.ss.ugc.android.ckresource.network.BaseRequestModel
    public final HashMap<String, Object> toParamsMap(CKConfig cKConfig, Map<String, ? extends Object> map, boolean z) {
        HashMap<String, Object> map2 = new HashMap<>();
        if (z && cKConfig != null) {
            CKRequestUtil.LIZ.getClass();
            CKRequestUtil.LIZ(map2, cKConfig);
        }
        map2.put("panel", this.LIZJ);
        map2.put("category", Long.valueOf(this.LIZLLL));
        map2.put("category_info_type", Integer.valueOf(this.LJFF));
        map2.put("show_filtered_templates", Boolean.valueOf(this.LJI));
        map2.put("children_category", Long.valueOf(this.LJII));
        map2.put("cursor", Integer.valueOf(this.LJIIIIZZ));
        map2.put("count", Integer.valueOf(this.LJIIIZ));
        map2.put("sorting_position", Integer.valueOf(this.LJIIJ));
        map2.put("feature_list", this.LJ);
        String str = this.LJIIJJI;
        if (str != null) {
            map2.put("cut_same_sdk_version", str);
        }
        String str2 = this.LJIIL;
        if (str2 != null) {
            map2.put("material_infos", str2);
        }
        if (map != null) {
            map2.putAll(map);
        }
        return map2;
    }

    public CKTemplateCategoryRequest(String str, long j, String str2, int i, boolean z, long j2, int i2, int i3, int i4, String str3, String str4) {
        this.LIZJ = str;
        this.LIZLLL = j;
        this.LJ = str2;
        this.LJFF = i;
        this.LJI = z;
        this.LJII = j2;
        this.LJIIIIZZ = i2;
        this.LJIIIZ = i3;
        this.LJIIJ = i4;
        this.LJIIJJI = str3;
        this.LJIIL = str4;
    }
}
