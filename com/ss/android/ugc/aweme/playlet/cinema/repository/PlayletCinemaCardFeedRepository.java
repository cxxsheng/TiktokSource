package com.ss.android.ugc.aweme.playlet.cinema.repository;

import X.C09I5;
import X.C1292890jdk;
import X.C1488205lN;
import X.C1758760vl9;
import X.C1FFC;
import X.C2179891ACy;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.dux.window.DuxWindowAdaptManager;
import com.bytedance.dux.window.bean.BreakPointClass;
import com.bytedance.frameworks.baselib.netx.cache.CachePolicy;
import com.bytedance.ies.ugc.aha.util.coroutines.ResultKt;
import com.bytedance.ies.ugc.aweme.network.IBuilder;
import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.retrofit2.Call;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.api.Api;
import com.ss.android.ugc.aweme.pad_api.common.IPadCommonServiceDelegate;
import com.ss.android.ugc.aweme.playlet.cinema.api.PlayletCinemaApi;
import com.ss.android.ugc.aweme.playlet.cinema.api.PlayletCinemaResponse;
import com.ss.android.ugc.aweme.playlet.cinema.common.PlayletCinemaRequestType;
import com.ss.android.ugc.aweme.playlet.tab.exp.PlayletTabColdStartFetchExp;
import com.ss.android.ugc.quota.BDNetworkTagManager;
import com.ss.android.ugc.quota.IBDNetworkTagContextProvider;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS344S0000000_46;
import kotlin.jvm.internal.ALambdaS32S1400000_46;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

/* loaded from: classes42.dex */
public final class PlayletCinemaCardFeedRepository {
    public final PlayletCinemaApi LIZ;
    public final PlayletCinemaApi LIZIZ;
    public int LIZJ;
    public int LIZLLL;
    public final Lazy LJ;
    public final Lazy LJFF;
    public final Lazy LJI;

    public PlayletCinemaCardFeedRepository() {
        PlayletCinemaApi.LIZ.getClass();
        this.LIZ = C1488205lN.LIZ();
        IBuilder iBuilderCreateBuilder = RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder(Api.LIZIZ);
        C1292890jdk c1292890jdk = new C1292890jdk(null);
        int playletTabCacheDuration = PlayletTabColdStartFetchExp.LIZ().getPlayletTabCacheDuration() * 1000;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("/aweme/v1/series/card/feed/ && uid=");
        sb.append(AccountProxyService.userService().getCurUserId());
        c1292890jdk.LIZ(CachePolicy.class, new CachePolicy(playletTabCacheDuration, 0, 1, StringBuilderCache.release(sb), 2));
        iBuilderCreateBuilder.setCommonExtraInfo(c1292890jdk);
        Object objCreate = iBuilderCreateBuilder.build().create(PlayletCinemaApi.class);
        Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
        this.LIZIZ = (PlayletCinemaApi) objCreate;
        this.LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS344S0000000_46.get$arr$(527));
        this.LJFF = LazyKt__LazyJVMKt.lazy(AFLambdaS344S0000000_46.get$arr$(526));
        this.LJI = LazyKt__LazyJVMKt.lazy(AFLambdaS344S0000000_46.get$arr$(525));
    }

    public final int LIZ(String str, PlayletCinemaRequestType playletCinemaRequestType) {
        int i = C2179891ACy.LIZ[playletCinemaRequestType.ordinal()];
        if (i != 1 && i != 2 && i != 3) {
            if (TextUtils.equals(str, "homepage_playlet_cinema")) {
                return this.LIZJ;
            }
            return this.LIZLLL;
        }
        return 0;
    }

    public final Flow<C09I5<PlayletCinemaResponse>> LIZIZ(String requestFrom, String previousPage, PlayletCinemaRequestType requestType, String str, Map<String, String> requestMonitorLogExtra) {
        int iMax;
        String str2;
        Call<PlayletCinemaResponse> playletCinemaCardFeed;
        int i;
        Intrinsics.checkNotNullParameter(requestFrom, "requestFrom");
        Intrinsics.checkNotNullParameter(previousPage, "previousPage");
        Intrinsics.checkNotNullParameter(requestType, "requestType");
        Intrinsics.checkNotNullParameter(requestMonitorLogExtra, "requestMonitorLogExtra");
        Ref.LongRef longRef = new Ref.LongRef();
        longRef.element = System.currentTimeMillis();
        if (IPadCommonServiceDelegate.INSTANCE.LJII()) {
            DuxWindowAdaptManager.INSTANCE.getClass();
            BreakPointClass breakPointClassLJIIIZ = DuxWindowAdaptManager.LJIIIZ();
            iMax = 1;
            if (breakPointClassLJIIIZ != null) {
                C1758760vl9 c1758760vl9LJFF = C1FFC.LIZIZ.LJFF(breakPointClassLJIIIZ);
                int i2 = breakPointClassLJIIIZ.LIZIZ.LIZ;
                if (c1758760vl9LJFF != null) {
                    i = c1758760vl9LJFF.LIZIZ;
                } else {
                    i = 1;
                }
                iMax = Math.max(i2 / i, 1);
            }
        } else {
            iMax = 12;
        }
        PlayletCinemaRequestType playletCinemaRequestType = PlayletCinemaRequestType.PRELOAD;
        if (requestType == playletCinemaRequestType) {
            str2 = (String) BDNetworkTagManager.getInstance().buildBDNetworkTag((IBDNetworkTagContextProvider) this.LJ.getValue()).second;
        } else {
            str2 = (String) BDNetworkTagManager.getInstance().buildBDNetworkTag((IBDNetworkTagContextProvider) this.LJFF.getValue()).second;
        }
        if (TextUtils.equals(requestFrom, "homepage_playlet_cinema") && (requestType == playletCinemaRequestType || requestType == PlayletCinemaRequestType.INIT)) {
            playletCinemaCardFeed = this.LIZIZ.getPlayletCinemaCardFeed(LIZ(requestFrom, requestType), iMax, previousPage, requestFrom, 0, str, str2);
        } else {
            playletCinemaCardFeed = this.LIZ.getPlayletCinemaCardFeed(LIZ(requestFrom, requestType), iMax, previousPage, requestFrom, 0, str, str2);
        }
        return FlowKt.m3542catch(ResultKt.LJI(FlowKt.onStart(FlowKt.flowOn(ResultKt.LIZ(playletCinemaCardFeed), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()), new PlayletCinemaCardFeedRepository$getSeriesCardFeedList$1(longRef, this, requestFrom, requestType, requestMonitorLogExtra, null)), new ALambdaS32S1400000_46(requestFrom, (String) requestType, (PlayletCinemaRequestType) longRef, (Ref.LongRef) requestMonitorLogExtra, (Map<String, String>) this, (PlayletCinemaCardFeedRepository) 1)), new PlayletCinemaCardFeedRepository$getSeriesCardFeedList$3(requestFrom, requestType, requestMonitorLogExtra, null));
    }
}
