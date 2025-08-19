package com.bytedance.ies.argus.repository;

import X.C1540320q4p;
import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.geckox.GeckoGlobalManager;
import com.bytedance.geckox.OptionCheckUpdateParams;
import com.bytedance.geckox.annotation.GeckoRegister;
import com.bytedance.geckox.settings.IGeckoRegister;
import com.bytedance.memoryx.StringBuilderCache;
import java.io.File;
import java.util.LinkedHashMap;
import java.util.Map;

@GeckoRegister(boeAccessKey = "afe58e0f6709cd80a6524f309678f67d", prodAccessKey = "d8feacce0eae150c8140e5c435ccbbda", testAccessKey = "e1927d8fdbbf6786914e8ca27307104b")
/* loaded from: classes26.dex */
public final class ArgusSdkGeckoAppRegister implements IGeckoRegister {
    public static final C1540320q4p Companion = new Object() { // from class: X.0q4p
    };

    @Override // com.bytedance.geckox.settings.IGeckoRegister
    public Map<String, OptionCheckUpdateParams.CustomValue> registerCustomParams() {
        return new LinkedHashMap();
    }

    @Override // com.bytedance.geckox.settings.IGeckoRegister
    public String registerRootDir(Context context) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(GeckoGlobalManager.inst().getContext()).getAbsolutePath());
        sb.append(File.separator);
        sb.append("offlineX");
        return StringBuilderCache.release(sb);
    }
}
