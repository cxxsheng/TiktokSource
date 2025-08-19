package com.ss.android.ugc.aweme.familiar.notice.utils;

import X.AbstractC383680EuJ;
import X.C383620EuD;
import X.C383660EuH;
import X.C986103ma;
import com.GlobalProxyLancet;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.vcloud.vctrace.BuildConfig;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.familiar.notice.beat.MoreFamiliarDeteriorationUnreadDotBeat;
import com.ss.android.ugc.aweme.feed.exp.FamiliarFeedDeteriorationUnreadDotMore;
import java.util.concurrent.CancellationException;
import kotlin.jvm.internal.AFLambdaS360S0000000_8;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineExceptionHandler;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;

/* loaded from: classes54.dex */
public final class FakeFamiliarDotHelper {
    public static final CoroutineScope LIZ = CoroutineScopeKt.CoroutineScope(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null).plus(new C383620EuD(CoroutineExceptionHandler.Key)));
    public static volatile Job LIZIZ;

    public static void LIZIZ() {
        if (((C383660EuH) FamiliarFeedDeteriorationUnreadDotMore.LIZIZ.getValue()).LIZJ() != 0) {
            LIZ("showFakeDotDelay: start");
            Job job = LIZIZ;
            if (job != null) {
                Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
            }
            if (MoreFamiliarDeteriorationUnreadDotBeat.LJ.LIZIZ() && !new AbstractC383680EuJ() { // from class: X.0EuF
                @Override // X.AbstractC383680EuJ
                public final long LIZ() {
                    return ((C383660EuH) FamiliarFeedDeteriorationUnreadDotMore.LIZIZ.getValue()).LIZ();
                }

                @Override // X.AbstractC383680EuJ
                public final long LIZJ() {
                    return ((C383660EuH) FamiliarFeedDeteriorationUnreadDotMore.LIZIZ.getValue()).LIZLLL();
                }

                @Override // X.AbstractC383680EuJ
                public final Keva LIZIZ() {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("more_familiar_deterioration_unread_dot_");
                    sb.append(AccountProxyService.userService().getCurUserId());
                    Keva kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo(StringBuilderCache.release(sb), 1);
                    Intrinsics.checkNotNullExpressionValue(kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo, "getRepo(...)");
                    return kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo;
                }
            }.LIZLLL()) {
                LIZ("showFakeDotDelay: create delay job");
                Job jobLaunch$default = BuildersKt__Builders_commonKt.launch$default(LIZ, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new FakeFamiliarDotHelper$showFakeDotDelay$1(null), 2, null);
                jobLaunch$default.invokeOnCompletion(AFLambdaS360S0000000_8.get$arr$(BuildConfig.VERSION_CODE));
                LIZIZ = jobLaunch$default;
                return;
            }
            LIZ("showFakeDotDelay: condition failed");
        }
    }

    public static void LIZ(String str) {
        C986103ma.LIZ("FakeFamiliarDotHelper", str);
    }
}
