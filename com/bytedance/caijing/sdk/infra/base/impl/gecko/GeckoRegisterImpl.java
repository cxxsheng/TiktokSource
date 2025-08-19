package com.bytedance.caijing.sdk.infra.base.impl.gecko;

import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.caijing.sdk.infra.base.api.env.CJHostService;
import com.bytedance.caijing.sdk.infra.base.api.plugin.PluginService;
import com.bytedance.caijing.sdk.infra.base.core.di.CJServiceManager;
import com.bytedance.caijing.sdk.infra.base.version.CJVersionKt;
import com.bytedance.geckox.OptionCheckUpdateParams;
import com.bytedance.geckox.annotation.GeckoRegister;
import com.bytedance.geckox.settings.IGeckoRegister;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.HashMap;
import java.util.Map;

@GeckoRegister(boeAccessKey = "d8694356c0aca73481d38c00960da5a8", prodAccessKey = "c0493580c3e3829043cb33227b6e2d80", testAccessKey = "d8694356c0aca73481d38c00960da5a8")
/* loaded from: classes26.dex */
public class GeckoRegisterImpl implements IGeckoRegister {
    public PluginService getPlugInService() {
        return (PluginService) CJServiceManager.INSTANCE.getService(PluginService.class);
    }

    @Override // com.bytedance.geckox.settings.IGeckoRegister
    public Map<String, OptionCheckUpdateParams.CustomValue> registerCustomParams() {
        HashMap map = new HashMap();
        map.put("business_version", new OptionCheckUpdateParams.CustomValue() { // from class: com.bytedance.caijing.sdk.infra.base.impl.gecko.GeckoRegisterImpl.1
            @Override // com.bytedance.geckox.OptionCheckUpdateParams.CustomValue
            public final Object getValue() {
                CJServiceManager.INSTANCE.getServiceNonNull(CJHostService.class);
                PluginService plugInService = GeckoRegisterImpl.this.getPlugInService();
                if (plugInService != null) {
                    return plugInService.getRealVersion();
                }
                return CJVersionKt.getCJ_VERSION_NAME();
            }
        });
        return map;
    }

    @Override // com.bytedance.geckox.settings.IGeckoRegister
    public String registerRootDir(Context context) {
        if (context == null) {
            return "";
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(context.getApplicationContext()).getAbsolutePath());
        sb.append("/offlineX");
        return StringBuilderCache.release(sb);
    }
}
