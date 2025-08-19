package com.ss.android.ugc.aweme.specact.pendant.manager;

import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.global.config.settings.pojo.UgAwemeActivitySetting;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS323S0000000_25;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class FeedPendantSettingsHolder {
    public static boolean LIZ;
    public static UgAwemeActivitySetting LIZIZ;
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS323S0000000_25.get$arr$(474));
    public static final Keva LIZLLL;
    public static final Lazy LJ;

    static {
        Keva repo = Keva.getRepo("aweme_activity_settings_repo");
        Intrinsics.checkNotNullExpressionValue(repo, "getRepo(...)");
        LIZLLL = repo;
        LJ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) AFLambdaS323S0000000_25.get$arr$(473));
    }

    public static UgAwemeActivitySetting LIZ() {
        if (!LIZ) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getSettings() 兜底 called");
            Lazy lazy = LIZJ;
            sb.append(lazy.getValue());
            ALog.d("why", StringBuilderCache.release(sb));
            return (UgAwemeActivitySetting) lazy.getValue();
        }
        return LIZIZ;
    }
}
