package com.bytedance.ies.ugc.aweme.commercialize.splash.init;

import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS327S0000000_29;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class SplashResourceCache {
    public final Lazy LIZ;
    public final Lazy LIZIZ;

    public final String LIZ() {
        return (String) this.LIZ.getValue();
    }

    public SplashResourceCache(String dirPath) {
        Intrinsics.checkNotNullParameter(dirPath, "dirPath");
        this.LIZ = LazyKt__LazyJVMKt.lazy((SplashResourceCache$filesDirPath$2) new Function0<String>() { // from class: com.bytedance.ies.ugc.aweme.commercialize.splash.init.SplashResourceCache$filesDirPath$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ String invoke() {
                return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(ApplicationHolder.getApplication()).getAbsolutePath();
            }
        });
        this.LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS327S0000000_29.get$arr$(139));
    }
}
