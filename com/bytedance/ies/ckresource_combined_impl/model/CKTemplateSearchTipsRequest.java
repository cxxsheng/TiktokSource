package com.bytedance.ies.ckresource_combined_impl.model;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import com.ss.ugc.android.ckresource.CKConfig;
import com.ss.ugc.android.ckresource.network.BaseRequestModel;
import com.ss.ugc.android.ckresource.network.CKRequestUtil;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

/* loaded from: classes2.dex */
public final class CKTemplateSearchTipsRequest extends BaseRequestModel {
    public final String LIZJ;
    public final long LIZLLL;
    public final String LJ;
    public final String LJFF;
    public final String LJI;
    public final String LJII;

    public final Object[] LIZ() {
        return new Object[]{this.LIZJ, Long.valueOf(this.LIZLLL), this.LJ, this.LJFF, this.LJI, this.LJII};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof CKTemplateSearchTipsRequest) {
            return CheckNpe.checkEqual(((CKTemplateSearchTipsRequest) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("CKTemplateSearchTipsRequest:%s,%s,%s,%s,%s,%s", LIZ());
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
        String str = this.LJFF;
        if (str != null) {
            map2.put("from_id", str);
        }
        map2.put("feature_list", this.LJ);
        String str2 = this.LJI;
        if (str2 != null) {
            map2.put("cut_same_sdk_version", str2);
        }
        String str3 = this.LJII;
        if (str3 != null) {
            map2.put("material_infos", str3);
        }
        if (map != null) {
            map2.putAll(map);
        }
        return map2;
    }

    public CKTemplateSearchTipsRequest(String str, long j, String str2, String str3, String str4, String str5) {
        this.LIZJ = str;
        this.LIZLLL = j;
        this.LJ = str2;
        this.LJFF = str3;
        this.LJI = str4;
        this.LJII = str5;
    }
}
