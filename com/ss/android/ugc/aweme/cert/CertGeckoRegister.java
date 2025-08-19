package com.ss.android.ugc.aweme.cert;

import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.geckox.OptionCheckUpdateParams;
import com.bytedance.geckox.annotation.GeckoRegister;
import com.bytedance.geckox.settings.IGeckoRegister;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Map;

@GeckoRegister(boeAccessKey = "da1c417cd04a3b2af8e8ff0fcbff816a", prodAccessKey = "5c7ee26b59edea148ed605d013fd23bb", testAccessKey = "9e6326a9cd69055ba159da9d07441da2")
/* loaded from: classes19.dex */
public class CertGeckoRegister implements IGeckoRegister {
    @Override // com.bytedance.geckox.settings.IGeckoRegister
    public Map<String, OptionCheckUpdateParams.CustomValue> registerCustomParams() {
        return null;
    }

    @Override // com.bytedance.geckox.settings.IGeckoRegister
    public String registerRootDir(Context context) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(context).getPath());
        sb.append("/byted_cert/");
        return StringBuilderCache.release(sb);
    }
}
