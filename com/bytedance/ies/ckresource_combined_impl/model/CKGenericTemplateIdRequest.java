package com.bytedance.ies.ckresource_combined_impl.model;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import com.ss.ugc.android.ckresource.CKConfig;
import com.ss.ugc.android.ckresource.network.BaseRequestModel;
import com.ss.ugc.android.ckresource.network.CKRequestUtil;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

/* loaded from: classes2.dex */
public final class CKGenericTemplateIdRequest extends BaseRequestModel {
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final boolean LJFF;
    public final String LJI;
    public final String LJII;

    public final Object[] LIZ() {
        return new Object[]{this.LIZJ, this.LIZLLL, this.LJ, Boolean.valueOf(this.LJFF), this.LJI, this.LJII};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof CKGenericTemplateIdRequest) {
            return CheckNpe.checkEqual(((CKGenericTemplateIdRequest) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("CKGenericTemplateIdRequest:%s,%s,%s,%s,%s,%s", LIZ());
    }

    public final String getTemplate_ids() {
        return this.LIZJ;
    }

    @Override // com.ss.ugc.android.ckresource.network.BaseRequestModel
    public final HashMap<String, Object> toParamsMap(CKConfig cKConfig, Map<String, ? extends Object> map, boolean z) {
        HashMap<String, Object> map2 = new HashMap<>();
        if (z && cKConfig != null) {
            CKRequestUtil.LIZ.getClass();
            CKRequestUtil.LIZ(map2, cKConfig);
        }
        map2.put("template_ids", this.LIZJ);
        map2.put("cut_same_sdk_version", this.LIZLLL);
        map2.put("feature_list", this.LJ);
        map2.put("show_filtered_templates", Boolean.valueOf(this.LJFF));
        String str = this.LJI;
        if (str != null) {
            map2.put("template_version", str);
        }
        String str2 = this.LJII;
        if (str2 != null) {
            map2.put("music_id_list", str2);
        }
        if (map != null) {
            map2.putAll(map);
        }
        return map2;
    }

    public CKGenericTemplateIdRequest(String str, String str2, String str3, String str4, int i) {
        str4 = (i & 32) != 0 ? null : str4;
        this.LIZJ = str;
        this.LIZLLL = str2;
        this.LJ = str3;
        this.LJFF = false;
        this.LJI = null;
        this.LJII = str4;
    }
}
