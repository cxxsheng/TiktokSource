package com.ss.android.ugc.aweme.experiment;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.keva.Keva;
import com.ss.android.common.util.ToolUtils;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("token_resolver_init_opt_exp")
/* loaded from: classes.dex */
public final class TokenResolverInitOptExp {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((TokenResolverInitOptExp$value$2) new Function0<Integer>() { // from class: com.ss.android.ugc.aweme.experiment.TokenResolverInitOptExp$value$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Integer invoke() {
            int i = 0;
            if (ToolUtils.isMainProcess(ApplicationHolder.getApplication())) {
                i = Keva.getRepo("ab_repo_cold_boot").getInt("token_resolver_init_opt_exp", 0);
            }
            return Integer.valueOf(i);
        }
    });
}
