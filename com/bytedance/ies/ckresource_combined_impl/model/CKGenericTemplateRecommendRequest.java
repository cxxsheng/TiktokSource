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
public final class CKGenericTemplateRecommendRequest extends BaseRequestModel {
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final String LJFF;
    public final String LJI;
    public final String LJII;
    public final String LJIIIIZZ;
    public final boolean LJIIIZ;
    public final String LJIIJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZJ, this.LIZLLL, this.LJ, this.LJFF, this.LJI, this.LJII, this.LJIIIIZZ, Boolean.valueOf(this.LJIIIZ), this.LJIIJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof CKGenericTemplateRecommendRequest) {
            return CheckNpe.checkEqual(((CKGenericTemplateRecommendRequest) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("CKGenericTemplateRecommendRequest:%s,%s,%s,%s,%s,%s,%s,%s,%s", LIZ());
    }

    @Override // com.ss.ugc.android.ckresource.network.BaseRequestModel
    public final HashMap<String, Object> toParamsMap(CKConfig cKConfig, Map<String, ? extends Object> map, boolean z) {
        HashMap<String, Object> map2 = new HashMap<>();
        if (z && cKConfig != null) {
            CKRequestUtil.LIZ.getClass();
            CKRequestUtil.LIZ(map2, cKConfig);
        }
        map2.put("feature_list", this.LIZJ);
        map2.put("material_infos", this.LIZLLL);
        map2.put("cursor_list", this.LJ);
        map2.put("count_list", this.LJFF);
        map2.put("recommend_list", this.LJI);
        map2.put("image_url", this.LJII);
        map2.put("show_filtered_templates", Boolean.valueOf(this.LJIIIZ));
        map2.put("cut_same_sdk_version", this.LJIIIIZZ);
        String str = this.LJIIJ;
        if (str != null) {
            map2.put("template_version", str);
        }
        if (map != null) {
            map2.putAll(map);
        }
        return map2;
    }

    public CKGenericTemplateRecommendRequest(String str, String str2, String str3, String str4, String str5, String str6, String str7, boolean z, String str8, int i, DefaultConstructorMarker defaultConstructorMarker) {
        z = (i & 128) != 0 ? false : z;
        str8 = (i & 256) != 0 ? null : str8;
        this.LIZJ = str;
        this.LIZLLL = str2;
        this.LJ = str3;
        this.LJFF = str4;
        this.LJI = str5;
        this.LJII = str6;
        this.LJIIIIZZ = str7;
        this.LJIIIZ = z;
        this.LJIIJ = str8;
    }
}
