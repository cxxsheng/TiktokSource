package com.ss.android.ugc.aweme.pizza_impl.keva;

import X.C1790080wZf;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.local_test.LocalTestApi;
import com.ss.android.ugc.aweme.local_test.services.homepage.IHomepageDebugService;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS333S0000000_35;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class PzConfigKevaHelper {
    public static final ConcurrentHashMap<String, Integer> LIZ = new ConcurrentHashMap<>();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) AFLambdaS333S0000000_35.get$arr$(194));

    public static boolean LIZ(String domain) {
        Intrinsics.checkNotNullParameter(domain, "domain");
        return PzKevaManager.LIZ().getBoolean(C1790080wZf.LIZIZ(domain, "has_config_table_migrated_to_keva_new"), false);
    }

    public static void LIZIZ(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        IHomepageDebugService homepageDebugService = ((LocalTestApi) ServiceManager.get().getService(LocalTestApi.class)).getHomepageDebugService();
        if (homepageDebugService != null) {
            homepageDebugService.isPizzaMigrateDataToastSwitch();
        }
    }
}
