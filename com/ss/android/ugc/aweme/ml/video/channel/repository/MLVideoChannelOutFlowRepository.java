package com.ss.android.ugc.aweme.ml.video.channel.repository;

import X.C08E3;
import X.C09I5;
import X.C1013680cNP;
import X.C1B38;
import X.C1B3N;
import X.C1B3W;
import X.C1B3Z;
import X.C21331418Td;
import X.C2202831B3e;
import X.C2203171B4m;
import X.C803602yF;
import X.C936620aN7;
import X.InterfaceC2202891B3k;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.aha.util.coroutines.FlowUseCase;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.account.model.AccountListenerParam;
import com.ss.android.ugc.aweme.account.service.AccountService;
import com.ss.android.ugc.aweme.account.service.IAccountService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.local_test.LocalTest;
import com.ss.android.ugc.aweme.local_test.services.IMLChannelDebugService;
import com.ss.android.ugc.aweme.ml.video.channel.abtest.MLChannelCacheCategoryOpt;
import com.ss.android.ugc.aweme.ml.video.channel.abtest.MLChannelFeedPerfOpt;
import com.ss.android.ugc.aweme.ml.video.channel.abtest.MLChannelPlacerRevisitVideoExp;
import com.ss.android.ugc.aweme.ml.video.channel.experiment.FastRefreshRequest;
import com.ss.android.ugc.aweme.ml.video.channel.experiment.MLVBannerListExp;
import com.ss.android.ugc.aweme.ml.video.channel.experiment.RefreshOptSetting;
import com.ss.android.ugc.aweme.ml.video.channel.network.api.MLVideoChannelApi;
import com.ss.android.ugc.aweme.ml.video.channel.network.response.MLViewChannelResponse;
import com.ss.android.ugc.aweme.ml.video.channel.network.usecase.PriorityGetChannelDataUseCase$asFlowResult$1;
import com.ss.android.ugc.aweme.ml.video.channel.newarch.component.BannerComponent;
import com.ss.android.ugc.aweme.ml.video.channel.repository.cache.MLVideoChannelCacheManager;
import com.ss.android.ugc.aweme.ml.video.channel.repository.filter.DataFilterManager;
import com.ss.android.ugc.aweme.ml.video.channel.repository.params.OutFlowParams;
import com.ss.android.ugc.aweme.ml.video.channel.repository.params.PullType;
import com.ss.android.ugc.aweme.ml.video.channel.repository.strategy.BigAndStaggeredCardStrategy;
import com.ss.android.ugc.aweme.ml.video.channel.tab.MLFeedPreloadRepository;
import com.ss.android.ugc.aweme.ml.video.channel.utils.MLChannelFirstBannerUtils;
import com.ss.android.ugc.aweme.ml.video.channel.utils.MLChannelKevaHelper;
import com.ss.android.ugc.aweme.ml.video.channel.utils.MLListBannerUtils;
import com.ss.android.ugc.aweme.o.c2feed.core.model.C2Model;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS344S0000000_46;
import kotlin.jvm.internal.ALambdaS877S0100000_46;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.Deferred;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

/* loaded from: classes42.dex */
public class MLVideoChannelOutFlowRepository {
    public final FlowUseCase<C2202831B3e, MLViewChannelResponse> LIZ;
    public final DataFilterManager LIZIZ;
    public final Lazy LIZJ;
    public final Lazy LIZLLL;
    public Deferred<C08E3> LJ;
    public boolean LJFF;
    public boolean LJI;
    public int LJII;
    public volatile boolean LJIIIIZZ;
    public volatile boolean LJIIIZ;
    public final Lazy LJIIJ;
    public final HashMap<String, Integer> LJIIJJI;
    public volatile boolean LJIIL;
    public volatile boolean LJIILIIL;

    public void LIZJ(List<Aweme> source) {
        Intrinsics.checkNotNullParameter(source, "source");
    }

    public FlowUseCase<C2202831B3e, MLViewChannelResponse> LJFF() {
        return this.LIZ;
    }

    public InterfaceC2202891B3k LJI() {
        return (InterfaceC2202891B3k) this.LIZJ.getValue();
    }

    public final OutFlowParams LJII() {
        return (OutFlowParams) this.LIZLLL.getValue();
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [T, kotlin.Unit] */
    public static void LJ() {
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Unit.INSTANCE;
        }
        callScope.getCallResult();
    }

    public MLVideoChannelOutFlowRepository() {
        FlowUseCase<C2202831B3e, MLViewChannelResponse> c1b3z;
        if (MLChannelFeedPerfOpt.LIZ().LIZIZ()) {
            c1b3z = new FlowUseCase<C2202831B3e, MLViewChannelResponse>() { // from class: X.1B3c
                {
                    Dispatchers.getMain();
                }

                @Override // com.bytedance.ies.ugc.aha.util.coroutines.FlowUseCase
                public final Flow<C09I5<MLViewChannelResponse>> LIZ(C2202831B3e c2202831B3e) {
                    C2202831B3e parameters = c2202831B3e;
                    Intrinsics.checkNotNullParameter(parameters, "parameters");
                    MLVideoChannelApi.LIZ.getClass();
                    return FlowKt.flow(new PriorityGetChannelDataUseCase$asFlowResult$1(MLVideoChannelApi.Companion.LIZJ.getMediumFeed(parameters.LIZ, parameters.LIZIZ), null));
                }
            };
        } else {
            c1b3z = new C1B3Z();
        }
        this.LIZ = c1b3z;
        this.LIZIZ = new DataFilterManager("0", true);
        this.LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS344S0000000_46.get$arr$(485));
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 918));
        this.LJFF = true;
        this.LJI = true;
        this.LJIIJ = LazyKt__LazyJVMKt.lazy(AFLambdaS344S0000000_46.get$arr$(484));
        AccountService.LIZLLL().addLoginOrLogoutListener(new IAccountService.ILoginOrLogoutListener() { // from class: X.1B3j
            @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
            public final /* synthetic */ AccountListenerParam getListenerParam() {
                return IAccountService.ILoginOrLogoutListener.CC.$default$getListenerParam(this);
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
            public final String getListenerTag() {
                return "MLVideoChannelOutFlowRepository";
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
            public final void onAccountResult(int i, boolean z, int i2, User user) {
                if (i == 2 && z) {
                    OutFlowParams outFlowParamsLJII = this.a.LJII();
                    outFlowParamsLJII.LIZIZ = 0;
                    outFlowParamsLJII.LIZJ = 0L;
                    outFlowParamsLJII.LIZLLL = 0L;
                    this.a.LJI().LJIJI();
                }
            }
        });
        this.LJIIJJI = new HashMap<>();
    }

    public C2202831B3e LJIILIIL(C2202831B3e params) {
        Intrinsics.checkNotNullParameter(params, "params");
        MLVideoChannelCacheManager.LIZ.getClass();
        return params;
    }

    public final Flow<C09I5<C1B3W>> LJIIJ(C1B3N loadInsertData) {
        Intrinsics.checkNotNullParameter(loadInsertData, "loadInsertData");
        OutFlowParams outFlowParams = new OutFlowParams(0);
        outFlowParams.LJ(PullType.LOAD_INSERT);
        C2202831B3e c2202831B3eLIZIZ = outFlowParams.LIZIZ();
        Map mutableMap = MapsKt__MapsKt.toMutableMap(c2202831B3eLIZIZ.LIZ);
        mutableMap.put("preload_type", "7");
        mutableMap.put("outflow_rt", "100");
        C2202831B3e c2202831B3e = new C2202831B3e(mutableMap, c2202831B3eLIZIZ.LIZIZ);
        C21331418Td.LIZIZ("load loadInsertData start");
        return FlowKt.flowOn(FlowKt.flow(new MLVideoChannelOutFlowRepository$loadInsertData$$inlined$transform$1(FlowKt.onStart(LJFF().LIZIZ(c2202831B3e), new MLVideoChannelOutFlowRepository$loadInsertData$1(outFlowParams, null)), null, this)), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO());
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0028  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0074 A[Catch: all -> 0x00d0, TryCatch #0 {all -> 0x00d0, blocks: (B:27:0x005d, B:28:0x0060, B:31:0x0068, B:33:0x0074, B:34:0x0078, B:36:0x007e, B:38:0x008a, B:40:0x0094, B:42:0x00a2, B:44:0x00b0, B:45:0x00b4, B:47:0x00c1, B:50:0x00c8, B:30:0x0064), top: B:57:0x005d }] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00c7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZIZ(kotlin.coroutines.Continuation<? super java.lang.Boolean> r10) {
        /*
            Method dump skipped, instructions count: 236
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.ml.video.channel.repository.MLVideoChannelOutFlowRepository.LIZIZ(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00f0  */
    /* JADX WARN: Type inference failed for: r0v27, types: [T, kotlin.Unit] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LJIIIIZZ(kotlin.coroutines.Continuation<? super com.ss.android.ugc.aweme.ml.video.channel.repository.ProcessType> r16) {
        /*
            Method dump skipped, instructions count: 255
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.ml.video.channel.repository.MLVideoChannelOutFlowRepository.LJIIIIZZ(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Type inference failed for: r0v25, types: [T, kotlin.Unit] */
    public Flow<C09I5<C1B3W>> LJIIJJI(PullType pullType) {
        boolean z;
        String str;
        Intrinsics.checkNotNullParameter(pullType, "pullType");
        long jLJ = C21331418Td.LJ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("刷新/loadmre, type:");
        sb.append(pullType);
        sb.append(", 接口timing: ");
        sb.append(jLJ);
        C21331418Td.LIZIZ(StringBuilderCache.release(sb));
        int i = 0;
        if (MLChannelKevaHelper.LIZJ() > 0 && MLChannelPlacerRevisitVideoExp.LIZIZ().LIZJ() > 0 && C936620aN7.LIZ(MLChannelKevaHelper.LIZJ(), System.currentTimeMillis()) >= MLChannelPlacerRevisitVideoExp.LIZIZ().LIZJ() && MLChannelPlacerRevisitVideoExp.LIZ()) {
            MLChannelKevaHelper.LJ(0);
            MLChannelKevaHelper.LJFF(System.currentTimeMillis());
        }
        OutFlowParams outFlowParamsLJII = LJII();
        if (pullType == PullType.REFRESH) {
            z = true;
        } else {
            z = false;
        }
        outFlowParamsLJII.LJ = z;
        OutFlowParams outFlowParamsLJII2 = LJII();
        outFlowParamsLJII2.getClass();
        outFlowParamsLJII2.LJFF = pullType;
        LJII().LJI = -1;
        C2202831B3e c2202831B3eLJIILIIL = LJIILIIL(LJII().LIZIZ());
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Unit.INSTANCE;
        }
        callScope.getCallResult();
        LJII().LJII = c2202831B3eLJIILIIL.LIZIZ.containsKey("diversion_insert");
        if (pullType == PullType.LOAD_MORE_OUTER) {
            i = this.LJII + 1;
        }
        this.LJII = i;
        Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        Map<String, String> map = c2202831B3eLJIILIIL.LIZ;
        if (map == null || (str = map.get("pull_type")) == null) {
            str = "";
        }
        if (Intrinsics.areEqual(str, "27")) {
            C21331418Td.LIZIZ("is first did type 27");
            booleanRef.element = true;
        }
        return FlowKt.flowOn(FlowKt.flow(new MLVideoChannelOutFlowRepository$loadNetwork$$inlined$transform$1(FlowKt.onStart(LJFF().LIZIZ(c2202831B3eLJIILIIL), new MLVideoChannelOutFlowRepository$loadNetwork$1(this, null)), null, this, pullType, booleanRef)), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO());
    }

    public final Flow<C09I5<C1B3W>> LJIIL(List<? extends C2Model> list, boolean z) {
        if (!Intrinsics.areEqual(RefreshOptSetting.LIZ().LIZ(), Boolean.FALSE) && !(LJI() instanceof BigAndStaggeredCardStrategy)) {
            IMLChannelDebugService mLChannelDebugService = LocalTest.get().getMLChannelDebugService();
            if (mLChannelDebugService != null && mLChannelDebugService.isMissCache()) {
                return FlowKt.emptyFlow();
            }
            if (C1013680cNP.LJFF) {
                return FlowKt.emptyFlow();
            }
            if (C2203171B4m.LIZ()) {
                return FlowKt.emptyFlow();
            }
            return FlowKt.flowOn(FlowKt.flow(new MLVideoChannelOutFlowRepository$loadUnconsumedData$1(this, list, z, null)), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO());
        }
        return FlowKt.emptyFlow();
    }

    public Flow<C09I5<C1B3W>> LIZLLL(List<? extends C2Model> list, boolean z, C1B38 c1b38) {
        String str;
        PullType pullType;
        Intrinsics.checkNotNullParameter(list, "list");
        if (c1b38 != null) {
            str = c1b38.LIZIZ;
        } else {
            str = null;
        }
        if (Intrinsics.areEqual(str, "isNewUser") && this.LJI) {
            this.LJI = false;
            C21331418Td.LIZIZ("doRefresh, use noDid Data");
            return FlowKt.flowOn(FlowKt.m3542catch(FlowKt.flow(new MLVideoChannelOutFlowRepository$loadNoDidPreloadData$1(this, null)), new MLVideoChannelOutFlowRepository$loadNoDidPreloadData$2(null)), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO());
        }
        if (this.LJFF) {
            C21331418Td.LIZIZ("doRefresh isFirstRequest=true");
            this.LJFF = false;
            if (MLVBannerListExp.LIZJ()) {
                C21331418Td.LIZIZ("doRefresh isFirstRequest, clear Banner Data");
                MLListBannerUtils mLListBannerUtils = MLListBannerUtils.LIZ;
                if (MLVBannerListExp.LIZIZ().LIZ() == 1) {
                    MLListBannerUtils.LIZJ = null;
                    BannerComponent.d = null;
                }
            }
            C1013680cNP.LJ = false;
            MLChannelFirstBannerUtils.LJIILLIIL();
            C803602yF.LIZ();
            if (MLChannelCacheCategoryOpt.LIZ().LJIL() == 3 && !this.LJIIIIZZ) {
                C21331418Td.LIZIZ("进来请求task了 2");
                MLVideoChannelCacheManager.LIZ.getClass();
                MLVideoChannelCacheManager.LJFF();
                this.LJIIIIZZ = true;
            }
            MLVideoChannelCacheManager.LIZ.getClass();
            MLVideoChannelCacheManager mLVideoChannelCacheManager = MLVideoChannelCacheManager.LIZ;
            PullType pullType2 = MLVideoChannelCacheManager.LJFF;
            if (pullType2 == null) {
                pullType2 = PullType.FIRST_REQUEST;
            }
            MLVideoChannelCacheManager.LJFF = null;
            if (MLFeedPreloadRepository.LIZIZ()) {
                C21331418Td.LIZIZ("loadChanneledData, 屏蔽缓存数据");
                return FlowKt.merge(CollectionsKt__CollectionsKt.listOf((Object[]) new Flow[]{FlowKt.flowOn(FlowKt.m3542catch(FlowKt.flow(new MLVideoChannelOutFlowRepository$loadChanneledData$1(this, null)), new MLVideoChannelOutFlowRepository$loadChanneledData$2(null)), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()), LJIIJJI(pullType2)}));
            }
            if (C1013680cNP.LIZ()) {
                C21331418Td.LIZIZ("ug feature端特征 屏蔽缓存数据");
                return LJIIJJI(pullType2);
            }
            C21331418Td.LIZIZ("loadCache, 使用缓存数据");
            return FlowKt.merge(CollectionsKt__CollectionsKt.listOf((Object[]) new Flow[]{FlowKt.flowOn(FlowKt.m3542catch(FlowKt.flow(new MLVideoChannelOutFlowRepository$loadCache$1(this, null)), new MLVideoChannelOutFlowRepository$loadCache$2(null)), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()), LJIIJJI(pullType2)}));
        }
        C21331418Td.LIZIZ("doRefresh isFirstRequest=false");
        if (!z && ((Boolean) FastRefreshRequest.LIZ.getValue()).booleanValue()) {
            Flow[] flowArr = new Flow[2];
            flowArr[0] = LJIIL(list, true);
            if (c1b38 == null || (pullType = c1b38.LIZLLL) == null) {
                pullType = PullType.REFRESH;
            }
            flowArr[1] = LJIIJJI(pullType);
            return FlowKt.merge(CollectionsKt__CollectionsKt.listOf((Object[]) flowArr));
        }
        return LJIIL(list, false);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x02e7  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x02f9  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x0361  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x03a5  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x03e7  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x0423  */
    /* JADX WARN: Removed duplicated region for block: B:216:0x0497  */
    /* JADX WARN: Removed duplicated region for block: B:221:0x04b7  */
    /* JADX WARN: Removed duplicated region for block: B:223:0x04c0  */
    /* JADX WARN: Removed duplicated region for block: B:237:0x0525  */
    /* JADX WARN: Removed duplicated region for block: B:245:0x0545  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0101  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0159  */
    /* JADX WARN: Type inference failed for: r0v34, types: [T, kotlin.Unit] */
    /* JADX WARN: Type inference failed for: r1v85, types: [T, kotlin.Unit] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LJIIIZ(com.ss.android.ugc.aweme.ml.video.channel.network.response.MLViewChannelResponse r18, com.ss.android.ugc.aweme.ml.video.channel.repository.params.PullType r19, boolean r20, kotlin.coroutines.Continuation<? super X.C09I5<X.C1B3W>> r21) {
        /*
            Method dump skipped, instructions count: 1365
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.ml.video.channel.repository.MLVideoChannelOutFlowRepository.LJIIIZ(com.ss.android.ugc.aweme.ml.video.channel.network.response.MLViewChannelResponse, com.ss.android.ugc.aweme.ml.video.channel.repository.params.PullType, boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
