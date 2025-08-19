package com.tt.miniapp.trust;

import android.content.Context;
import com.bytedance.bdp.app.miniapp.pkg.app.MiniAppMetaInfo;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.bdp.bdpbase.service.IBdpService;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public interface BdpTrustHelperService extends IBdpService {
    void preloadBullet(String str, SchemaInfo schemaInfo, boolean z);

    void recordBizCustomXConfigInfo(Context context, MiniAppMetaInfo miniAppMetaInfo);

    void setBdpDynamicContainerConfig(JSONObject jSONObject);

    void setBdpIndustryConfig(JSONObject jSONObject);

    void setBdpIndustryConfigV3(JSONObject jSONObject);

    public static final class DefaultImpls {
        public static /* synthetic */ void preloadBullet$default(BdpTrustHelperService bdpTrustHelperService, String str, SchemaInfo schemaInfo, boolean z, int i, Object obj) {
            if (obj == null) {
                if ((i & 4) != 0) {
                    z = true;
                }
                bdpTrustHelperService.preloadBullet(str, schemaInfo, z);
                return;
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: preloadBullet");
        }
    }
}
