package com.ss.android.ugc.aweme.experiment;

import com.GlobalProxyLancet;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.keva.Keva;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.parcel.runtime.AutoParcelManager;
import com.vivo.push.BuildConfig;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;
import kotlin.jvm.internal.Intrinsics;

@ABKey("user_cache_opt")
/* loaded from: classes13.dex */
public final class UserCacheOpt {
    public static boolean LIZIZ;
    public static final UserCacheOpt LIZ = new UserCacheOpt();
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(BuildConfig.VERSION_CODE));
    public static final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(503));

    public static int LIZ() {
        return ((Number) LIZLLL.getValue()).intValue();
    }

    public static void LIZIZ(User user, String repoName) {
        Intrinsics.checkNotNullParameter(repoName, "repoName");
        if (LIZ() != 0 && ((Boolean) LIZJ.getValue()).booleanValue()) {
            if (user == null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo(repoName, 1).clear();
                return;
            }
            Keva kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo(repoName, 1);
            kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo.storeLong("aweme_version_key", AppContextManager.INSTANCE.getUpdateVersionCode());
            kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo.storeBytes("aweme_user_key", AutoParcelManager.getInstance().parcel(user));
        }
    }
}
