package com.ss.android.ugc.aweme.utils.gecko;

import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.geckox.OptionCheckUpdateParams;
import com.bytedance.geckox.annotation.GeckoRegister;
import com.bytedance.geckox.settings.IGeckoRegister;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import java.io.File;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

@GeckoRegister(boeAccessKey = "db02b172ce12f3804b2803033a73ab8e", prodAccessKey = "ddbf1ed8ac706066a27f42ca4aa198d3", testAccessKey = "8faff8f3dd93ed1d49fa82ab998c8822")
/* loaded from: classes26.dex */
public class CampaignGeckoRegister implements IGeckoRegister {
    @Override // com.bytedance.geckox.settings.IGeckoRegister
    public Map<String, OptionCheckUpdateParams.CustomValue> registerCustomParams() {
        HashMap map = new HashMap();
        final AppContextManager appContextManager = AppContextManager.INSTANCE;
        Objects.requireNonNull(appContextManager);
        map.put("business_version", new OptionCheckUpdateParams.CustomValue() { // from class: X.0q8d
            @Override // com.bytedance.geckox.OptionCheckUpdateParams.CustomValue
            public final Object getValue() {
                return appContextManager.getVersionName();
            }
        });
        return map;
    }

    @Override // com.bytedance.geckox.settings.IGeckoRegister
    public String registerRootDir(Context context) {
        return new File(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(context), "offlineX").getAbsolutePath();
    }
}
