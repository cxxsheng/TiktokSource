package com.tt.miniapp.trust;

import android.content.Context;
import com.bytedance.bdp.app.miniapp.pkg.app.MiniAppMetaInfo;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.launchcache.meta.BizCustomXconfig;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import kotlin.jvm.internal.ALambdaS26S1110000_11;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class BdpTrustHelperServiceImpl implements BdpTrustHelperService {
    @Override // com.tt.miniapp.trust.BdpTrustHelperService
    public void setBdpDynamicContainerConfig(JSONObject config) {
        Intrinsics.checkNotNullParameter(config, "config");
        BdpDynamicContainerSettingsHelper.INSTANCE.setBdpDynamicContainerConfig(config);
    }

    @Override // com.tt.miniapp.trust.BdpTrustHelperService
    public void setBdpIndustryConfig(JSONObject config) {
        Intrinsics.checkNotNullParameter(config, "config");
        BdpTrustUITextConfigHelper.INSTANCE.setBdpIndustryConfig(config);
    }

    @Override // com.tt.miniapp.trust.BdpTrustHelperService
    public void setBdpIndustryConfigV3(JSONObject config) {
        Intrinsics.checkNotNullParameter(config, "config");
        BdpTrustUITextConfigV3Helper.INSTANCE.setBdpIndustryConfig(config);
    }

    @Override // com.tt.miniapp.trust.BdpTrustHelperService
    public void recordBizCustomXConfigInfo(Context context, MiniAppMetaInfo metaInfo) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(metaInfo, "metaInfo");
        if (!BdpTrustUITextConfigHelper.INSTANCE.enableRecord(context) && !BdpTrustUITextConfigV3Helper.INSTANCE.enableRecord()) {
            BizCustomXconfig.Companion.clearAllRecord(context);
        } else {
            BizCustomXconfig.Companion.recordBizCustomXConfigInfo(context, metaInfo);
        }
    }

    @Override // com.tt.miniapp.trust.BdpTrustHelperService
    public void preloadBullet(String condition, SchemaInfo schemaInfo, boolean z) {
        Intrinsics.checkNotNullParameter(condition, "condition");
        Intrinsics.checkNotNullParameter(schemaInfo, "schemaInfo");
        BdpPool.postIOQuickly(new ALambdaS26S1110000_11(condition, schemaInfo, z, 4));
    }
}
