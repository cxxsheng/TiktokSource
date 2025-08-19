package com.ss.android.ugc.aweme.feed.utils;

import X.C1341480ku7;
import X.C21629519e6;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.feed.experiment.ProfileCollectGuideExperiment;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS326S0000000_28;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes22.dex */
public final class ProfileCollectGuideHelper {
    public static final ProfileCollectGuideHelper LIZ;
    public static final Lazy LIZIZ;

    public static Keva LIZIZ() {
        return (Keva) LIZIZ.getValue();
    }

    static {
        ProfileCollectGuideHelper profileCollectGuideHelper = new ProfileCollectGuideHelper();
        LIZ = profileCollectGuideHelper;
        LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS326S0000000_28.get$arr$(328));
        Lazy lazy = ProfileCollectGuideExperiment.LIZ;
        EventBusWrapper.register(profileCollectGuideHelper);
    }

    public static void LIZJ() {
        if (((Number) ProfileCollectGuideExperiment.LIZ.getValue()).intValue() != 0 && !LIZIZ().getBoolean(LIZ("has_revisit"), false)) {
            if (System.currentTimeMillis() - LIZIZ().getLong(LIZ("last_collect_timestamp"), 0L) <= 5000) {
                LIZIZ().storeBoolean(LIZ("has_revisit"), true);
            }
        }
    }

    public static String LIZ(String str) {
        String curUserId = AccountProxyService.userService().getCurUserId();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append('_');
        sb.append(curUserId);
        return StringBuilderCache.release(sb);
    }

    @Subscribe
    public final void storeLastCollectTime(C1341480ku7 s) {
        Integer num;
        Intrinsics.checkNotNullParameter(s, "s");
        if (((Number) ProfileCollectGuideExperiment.LIZ.getValue()).intValue() != 0 && (num = s.LIZ) != null && num.intValue() == 1) {
            if (C21629519e6.LJJJIL(s.LIZIZ) || C21629519e6.LJJLIIJ(s.LIZIZ)) {
                LIZIZ().storeLong(LIZ("last_collect_timestamp"), System.currentTimeMillis());
            }
        }
    }
}
