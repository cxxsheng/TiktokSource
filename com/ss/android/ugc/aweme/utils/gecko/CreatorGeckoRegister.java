package com.ss.android.ugc.aweme.utils.gecko;

import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.geckox.OptionCheckUpdateParams;
import com.bytedance.geckox.annotation.GeckoRegister;
import com.bytedance.geckox.settings.IGeckoRegister;
import java.io.File;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

@GeckoRegister(boeAccessKey = "5bba592c3138c2b65778555c21415426", prodAccessKey = "05d8b4b1c89608061107a9a135fdff9a", testAccessKey = "5bba592c3138c2b65778555c21415426")
/* loaded from: classes19.dex */
public final class CreatorGeckoRegister implements IGeckoRegister {
    @Override // com.bytedance.geckox.settings.IGeckoRegister
    public Map<String, OptionCheckUpdateParams.CustomValue> registerCustomParams() {
        return new LinkedHashMap();
    }

    @Override // com.bytedance.geckox.settings.IGeckoRegister
    public String registerRootDir(Context context) {
        if (context == null) {
            return "";
        }
        String absolutePath = new File(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(context), "offlineX").getAbsolutePath();
        Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
        return absolutePath;
    }
}
