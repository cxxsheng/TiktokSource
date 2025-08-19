package com.ss.android.ugc.aweme.ml.video.channel.newarch.component;

import X.C03UR;
import X.C14PD;
import X.C1B0L;
import X.C1B63;
import X.C1B6H;
import X.C21331418Td;
import X.C2203041B3z;
import X.C547260LRp;
import com.GlobalProxyLancet;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.ss.android.ugc.aweme.c2page.common.newarchitecture.config.page.LayoutStrategy;
import com.ss.android.ugc.aweme.c2page.common.newarchitecture.dispatcher.IDispatcher;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.ml.video.channel.abtest.MLChannelCacheCategoryOpt;
import com.ss.android.ugc.aweme.ml.video.channel.experiment.RefreshRecallExp;
import com.ss.android.ugc.aweme.ml.video.channel.mob.business.FirstScreenCoverDisplayManager;
import com.ss.android.ugc.aweme.ml.video.channel.newarch.data.DataProcessManager;
import com.ss.android.ugc.aweme.ml.video.channel.newarch.repository.CacheRepository;
import com.ss.android.ugc.aweme.ml.video.channel.repository.ProcessType;
import com.ss.android.ugc.aweme.ml.video.channel.repository.params.OutFlowParams;
import com.ss.android.ugc.aweme.ml.video.channel.repository.params.PullType;
import com.ss.android.ugc.aweme.ml.video.channel.service.monitor.PageMonitor;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;

@DebugMetadata(c = "com.ss.android.ugc.aweme.ml.video.channel.newarch.component.TheFirstRefreshComponent$handleData$4", f = "TheFirstRefreshComponent.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes42.dex */
public final class TheFirstRefreshComponent$handleData$4 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ boolean $noDidPreloadDataUsed;
    public final /* synthetic */ Ref.ObjectRef<ProcessType> $processType;
    public final /* synthetic */ OutFlowParams $requestParams;
    public final /* synthetic */ Ref.ObjectRef<List<Aweme>> $source;
    public int label;
    public final /* synthetic */ TheFirstRefreshComponent this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TheFirstRefreshComponent$handleData$4(TheFirstRefreshComponent theFirstRefreshComponent, Ref.ObjectRef<List<Aweme>> objectRef, OutFlowParams outFlowParams, boolean z, Ref.ObjectRef<ProcessType> objectRef2, Continuation<? super TheFirstRefreshComponent$handleData$4> continuation) {
        super(2, continuation);
        this.this$0 = theFirstRefreshComponent;
        this.$source = objectRef;
        this.$requestParams = outFlowParams;
        this.$noDidPreloadDataUsed = z;
        this.$processType = objectRef2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TheFirstRefreshComponent$handleData$4(this.this$0, this.$source, this.$requestParams, this.$noDidPreloadDataUsed, this.$processType, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Type inference failed for: r0v49, types: [T, kotlin.Unit] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        boolean z;
        C03UR c03urLIZ;
        C1B6H c1b6h;
        String aid;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            Ref.ObjectRef<List<Aweme>> objectRef = this.$source;
            TheFirstRefreshComponent theFirstRefreshComponent = this.this$0;
            Ref.ObjectRef<ProcessType> objectRef2 = this.$processType;
            CallScope callScope = new CallScope();
            AwemePaasTargetUtilsKt.getCurrentAppTarget();
            if (!callScope.getHasMatched()) {
                CallResult callResult = callScope.getCallResult();
                ProcessType processType = objectRef2.element;
                List<Aweme> list = objectRef.element;
                boolean z2 = false;
                if (theFirstRefreshComponent.e) {
                    C21331418Td.LIZIZ("theFirstRefresh, abort normal refresh when invoke manual refresh");
                } else {
                    theFirstRefreshComponent.f = true;
                    DataProcessManager.LIZLLL(processType, list);
                    Lazy lazy = FirstScreenCoverDisplayManager.LIZ;
                    ProcessType processType2 = ProcessType.REPLACE;
                    if (processType == processType2) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (FirstScreenCoverDisplayManager.LIZIZ()) {
                        if (FirstScreenCoverDisplayManager.LJ != null) {
                            c1b6h = new C1B6H(1, true, z);
                        } else {
                            c1b6h = new C1B6H(z2);
                        }
                        FirstScreenCoverDisplayManager.LJFF = c1b6h;
                        if (!FirstScreenCoverDisplayManager.LIZLLL && FirstScreenCoverDisplayManager.LIZIZ()) {
                            FirstScreenCoverDisplayManager.LIZLLL = true;
                            FirstScreenCoverDisplayManager.LIZJ.post(C14PD.a);
                        }
                    }
                    if ((!list.isEmpty()) && (c03urLIZ = RefreshRecallExp.LIZ()) != null && c03urLIZ.LIZ()) {
                        theFirstRefreshComponent.LJIILIIL().M70(new C2203041B3z(PullType.FIRST_REQUEST), IDispatcher.EventType.NONE);
                    }
                    if (processType == processType2) {
                        C21331418Td.LIZIZ("--------------TheFirstRefreshComponent 清理缓存---------------");
                        ((LayoutStrategy) theFirstRefreshComponent.c.getValue()).LIZIZ();
                        theFirstRefreshComponent.LJIILIIL().getDataContext().clear();
                    }
                    if (PageMonitor.LJJLIIIJL == 0) {
                        PageMonitor.LJJLIIIJL = System.currentTimeMillis();
                    }
                    theFirstRefreshComponent.LJIILIIL().getDataContext().addAll(CollectionsKt___CollectionsKt.toMutableList((Collection) ((LayoutStrategy) theFirstRefreshComponent.c.getValue()).LIZ(list)));
                    C1B63 c1b63 = theFirstRefreshComponent.LJIILIIL().getViewContext().LIZ;
                    if (c1b63 != null) {
                        c1b63.LJ();
                    }
                }
                int i = 0;
                for (Object obj2 : objectRef.element) {
                    int i2 = i + 1;
                    if (i < 0) {
                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                    }
                    Set<String> set = C1B0L.LIZ;
                    String aid2 = ((Aweme) obj2).getAid();
                    if (aid2 == null) {
                        aid2 = GeckoXAdapter.INVALID_BUCKET_ID;
                    }
                    C1B0L.LIZLLL.add(aid2);
                    i = i2;
                }
                List<Aweme> list2 = objectRef.element;
                if (MLChannelCacheCategoryOpt.LIZ().LJIL() == 4 && !theFirstRefreshComponent.g) {
                    theFirstRefreshComponent.g = true;
                    ArrayList arrayList = new ArrayList();
                    for (Object obj3 : list2) {
                        if (((Aweme) obj3).getAwemeType() != 161) {
                            arrayList.add(obj3);
                        }
                    }
                    if (!arrayList.isEmpty()) {
                        Lazy lazy2 = CacheRepository.LIZ;
                        Aweme aweme = (Aweme) arrayList.get(0);
                        if (aweme != null) {
                            aid = aweme.getAid();
                        } else {
                            aid = null;
                        }
                        CacheRepository.LIZ().LIZIZ = aid;
                        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()), null, null, new TheFirstRefreshComponent$updateCacheUseFirstDataDouYin$1(arrayList, null), 3, null);
                    }
                }
                callResult.value = Unit.INSTANCE;
            }
            callScope.getCallResult();
            this.this$0.LJIILIIL().M70(new C547260LRp(this.$source.element), IDispatcher.EventType.NONE);
            C21331418Td.LIZ("2.发出第一刷数据了", this.$source.element);
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
