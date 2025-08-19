package com.ss.android.ugc.aweme.follow.redpoint;

import X.C1008460cEz;
import X.C1295010jhA;
import X.C157H;
import X.C158Z;
import X.InterfaceC19439010uf;
import Y.ACallableS61S0101000_41;
import Y.AContinuationS100S0101000_40;
import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import bolts.Task;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.dot.FollowFlowerYellowDotDowngrade;
import com.ss.android.ugc.aweme.experiment.SocialCountRequestTimeLimitSettings;
import com.ss.android.ugc.aweme.follow.api.FollowNoticeApi;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2Delegate;
import com.ss.android.ugc.aweme.services.RetrofitService;
import com.ss.android.ugc.quota.IBDNetworkTagContextProvider;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS338S0000000_40;

/* loaded from: classes36.dex */
public final class FollowNoticeApiManager implements WeakHandler.IHandler {
    public static boolean e;
    public static long f;
    public static long g;
    public static volatile long j;
    public static volatile long k;
    public static final FollowNoticeApiManager a = new FollowNoticeApiManager();
    public static final Lazy c = LazyKt__LazyJVMKt.lazy(AFLambdaS338S0000000_40.get$arr$(499));
    public static final Lazy d = LazyKt__LazyJVMKt.lazy(AFLambdaS338S0000000_40.get$arr$(498));
    public static volatile long h = System.currentTimeMillis();
    public static volatile long i = System.currentTimeMillis();
    public static final FollowNoticeApi b = (FollowNoticeApi) RetrofitService.createIRetrofitServicebyMonsterPlugin(false).createNewRetrofit("https://aweme.snssdk.com").create(FollowNoticeApi.class);

    @Override // com.bytedance.common.utility.collection.WeakHandler.IHandler
    public final void handleMsg(Message message) {
        if (message == null) {
            return;
        }
        C158Z.LIZIZ.LJI(message);
    }

    public final void LIZIZ(IBDNetworkTagContextProvider iBDNetworkTagContextProvider, int i2) {
        if (FollowFlowerYellowDotDowngrade.LJ()) {
            return;
        }
        FollowFlowerYellowDotDowngrade.LIZLLL();
        IMLog2Delegate delegate = IMLog2.INSTANCE.getDelegate();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("query unread social count source = ");
        sb.append(i2);
        String strRelease = StringBuilderCache.release(sb);
        delegate.getClass();
        IMLog2Delegate.LIZ(strRelease, null);
        C1008460cEz.LIZIZ().LIZ((Handler) d.getValue(), new ACallableS61S0101000_41(iBDNetworkTagContextProvider, i2, 0), i2);
    }

    public final void LIZ(IBDNetworkTagContextProvider iBDNetworkTagContextProvider, boolean z, int i2) {
        if (C1295010jhA.LIZ() && AccountProxyService.userService().isLogin() && !TextUtils.isEmpty(AccountProxyService.userService().getCurUserId())) {
            IMLog2.INSTANCE.getDelegate().getClass();
            IMLog2Delegate.LIZ("pull unread social count", null);
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("source", i2);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("social_count_request_v2", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.follow.redpoint.FollowNoticeApiManager", "com.ss.android.ugc.aweme.follow.redpoint.FollowNoticeApiManager", "pullUnReadSocialCount", "(Lcom/ss/android/ugc/quota/IBDNetworkTagContextProvider;ZI)V", "0");
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (!z || jCurrentTimeMillis >= i + ((Number) SocialCountRequestTimeLimitSettings.LIZ.getValue()).longValue()) {
                if (!C158Z.LIZIZ.LJIILIIL(i2) && ((InterfaceC19439010uf) C157H.LIZ(InterfaceC19439010uf.class)).LIZJ() <= 0) {
                    LIZIZ(iBDNetworkTagContextProvider, i2);
                } else {
                    Task.delay(((InterfaceC19439010uf) C157H.LIZ(InterfaceC19439010uf.class)).LIZJ()).continueWith(new AContinuationS100S0101000_40(iBDNetworkTagContextProvider, i2, 1));
                }
                i = jCurrentTimeMillis;
                long jCurrentTimeMillis2 = System.currentTimeMillis();
                if (i2 == 4) {
                    if (j != 0) {
                        f = jCurrentTimeMillis2 - j;
                    }
                    j = jCurrentTimeMillis2;
                } else {
                    if (i2 != 3 && i2 != 7) {
                        return;
                    }
                    if (k != 0) {
                        g = jCurrentTimeMillis2 - k;
                    }
                    k = jCurrentTimeMillis2;
                }
            }
        }
    }
}
