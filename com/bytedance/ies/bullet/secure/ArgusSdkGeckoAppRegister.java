package com.bytedance.ies.bullet.secure;

import X.C1540330q4q;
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
    public static final C1540330q4q Companion = new Object() { // from class: X.0q4q
    };

    @Override // com.bytedance.geckox.settings.IGeckoRegister
    public Map<String, OptionCheckUpdateParams.CustomValue> registerCustomParams() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("business_version", new OptionCheckUpdateParams.CustomValue() { // from class: X.0q4s
            @Override // com.bytedance.geckox.OptionCheckUpdateParams.CustomValue
            public final Object getValue() {
                return "9.2.0";
            }
        });
        return linkedHashMap;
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
