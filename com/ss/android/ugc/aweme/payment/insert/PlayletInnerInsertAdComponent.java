package com.ss.android.ugc.aweme.payment.insert;

import X.C1398100mNR;
import X.C1691750u14;
import X.C1695730u7U;
import X.C1697090u9g;
import X.C1697440uAF;
import X.C1697740uAj;
import X.C791302wG;
import X.InterfaceC1659530tB6;
import Y.AObserverS263S0100000_33;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.android.ug.Log;
import com.bytedance.ies.ugc.aha.util.Json;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.commercialize.model.AdPlayletExtraInfo;
import com.ss.android.ugc.aweme.exp.AdInsertRollback;
import com.ss.android.ugc.aweme.exp.PlayletInsertAdStrategyExp;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdDataSyncExtKt;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.FeedFirstFrameFromResumeParam;
import com.ss.android.ugc.aweme.feed.model.FeedFirstFrameParam;
import com.ss.android.ugc.aweme.feed.model.FeedPausePlayParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayBaseParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayBufferingParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayCompletedParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayFailedParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayPrepareParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayProgressParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayReadyParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayStopParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayingParam;
import com.ss.android.ugc.aweme.feed.model.FeedResumeParam;
import com.ss.android.ugc.aweme.feed.model.FeedResumePlayParam;
import com.ss.android.ugc.aweme.feed.model.FeedSeekEndParam;
import com.ss.android.ugc.aweme.feed.model.FeedSeekStartParam;
import com.ss.android.ugc.aweme.feed.model.FeedSpeedChangedParam;
import com.ss.android.ugc.aweme.feed.model.FeedSubtitleInfoParam;
import com.ss.android.ugc.aweme.feed.model.FeedTryPreRenderParam;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent;
import com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayContextObserver;
import com.ss.android.ugc.aweme.local_test.services.entertainment.DebugInsertAdEvent;
import com.ss.android.ugc.aweme.local_test.services.entertainment.IEntertainmentDebugUIService;
import com.ss.android.ugc.aweme.payment.insert.PlayletInnerInsertAdComponent;
import com.ss.android.ugc.aweme.payment.insert.PlayletInnerInsertAdComponent$startInsertProgress$1;
import com.ss.android.ugc.aweme.player.sdk.model.IResolution;
import com.ss.android.ugc.aweme.player.sdk.model.ManualResolution;
import com.ss.android.ugc.aweme.playlet.service.IPlayletDataService;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.concurrent.CancellationException;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__MutableCollectionsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;
import kotlin.jvm.internal.AFLambdaS331S0000000_33;
import kotlin.jvm.internal.AFLambdaS338S0000000_40;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes28.dex */
public final class PlayletInnerInsertAdComponent extends AbsFeedComponent {
    public final Lazy j;
    public final Lazy k;
    public final Lazy l;

    /* renamed from: m, reason: collision with root package name */
    public final List<Integer> f11529m;
    public boolean n;
    public final AObserverS263S0100000_33 o;
    public final C1697740uAj p;
    public boolean q;
    public float r;
    public final C1398100mNR s;

    /* renamed from: t, reason: collision with root package name */
    public Job f11530t;
    public final Lazy u;
    public final Lazy v;
    public final Lazy w;
    public final Lazy x;
    public final Lazy y;

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, X.C0O4J
    public final String key() {
        return "PlayletInnerInsertAdComponent";
    }

    public final boolean LJLIL() {
        return ((Boolean) this.j.getValue()).booleanValue();
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onDestroy() {
        boolean z = false;
        if (this.q) {
            Log.i("PlayletInnerInsertAdComponent", "onDestroy() --> remove videoPlayObserver");
            this.a.feedPlayerContext().removeObserverForever(this.s);
            this.q = false;
        }
        Job job = this.f11530t;
        if (job != null) {
            if (job.isActive()) {
                z = true;
            }
            if (z) {
                Log.i("PlayletInnerInsertAdComponent", "onDestroy() --> cancel current active insertAdJob");
                Job job2 = this.f11530t;
                if (job2 != null) {
                    Job.DefaultImpls.cancel$default(job2, (CancellationException) null, 1, (Object) null);
                }
            }
            this.f11530t = null;
        }
        EventBusWrapper.unregister(this);
    }

    public final Map<String, Object> LJL() {
        Integer intOrNull;
        String strLJJJIL;
        String aid;
        String seriesId;
        int iIntValue;
        if (((Boolean) AdInsertRollback.LIZ.getValue()).booleanValue()) {
            Map<String, String> mapLJII = C1697090u9g.LJII(getEventType(), "insertAdGetMob", null, getCurrentAweme(), null, Boolean.FALSE);
            if (mapLJII == null) {
                mapLJII = MapsKt__MapsKt.emptyMap();
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.putAll(mapLJII);
            FragmentActivity nullableActivity = getNullableActivity();
            if (nullableActivity != null) {
                C1691750u14 c1691750u14 = (C1691750u14) ViewModelProviders.of(nullableActivity).get(C1691750u14.class);
                StringBuilder sb = StringBuilderCache.get();
                sb.append(getEventType());
                sb.append('_');
                Aweme currentAweme = getCurrentAweme();
                if (currentAweme != null) {
                    seriesId = currentAweme.getSeriesId();
                } else {
                    seriesId = null;
                }
                sb.append(seriesId);
                Integer num = (Integer) ((LinkedHashMap) c1691750u14.k).get(StringBuilderCache.release(sb));
                if (num != null) {
                    iIntValue = num.intValue();
                } else {
                    iIntValue = 0;
                }
                linkedHashMap.put("ad_rank_idx", String.valueOf(iIntValue));
            }
            if (LJLIL()) {
                Aweme currentAweme2 = getCurrentAweme();
                String strLJJJI = "";
                if (currentAweme2 == null) {
                    strLJJJIL = "";
                } else {
                    strLJJJIL = C1695730u7U.LJJJIL(currentAweme2);
                }
                linkedHashMap.put("playlet_id", strLJJJIL);
                Aweme currentAweme3 = getCurrentAweme();
                if (currentAweme3 == null || (aid = currentAweme3.getAid()) == null) {
                    aid = "";
                }
                linkedHashMap.put("playlet_item_id", aid);
                Aweme currentAweme4 = getCurrentAweme();
                if (currentAweme4 != null) {
                    strLJJJI = C1695730u7U.LJJJI(currentAweme4);
                }
                linkedHashMap.put("playlet_author_id", strLJJJI);
                linkedHashMap.put("playlet_scene", "playlet_aweme");
            }
            String str = mapLJII.get("series_detail_source_episode");
            if (str != null && (intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(str)) != null) {
                linkedHashMap.put("series_detail_source_episode", Integer.valueOf(intOrNull.intValue()));
            }
            return linkedHashMap;
        }
        FragmentActivity nullableActivity2 = getNullableActivity();
        if (nullableActivity2 != null) {
            C1691750u14 c1691750u142 = (C1691750u14) ViewModelProviders.of(nullableActivity2).get(C1691750u14.class);
            C1697740uAj c1697740uAj = this.p;
            String eventType = getEventType();
            Aweme currentAweme5 = getCurrentAweme();
            c1697740uAj.getClass();
            Intrinsics.checkNotNullParameter(eventType, "eventType");
            Map<String, Object> mapLIZ = new C1697440uAF(eventType, currentAweme5).LIZ(c1691750u142);
            if (mapLIZ == null) {
                return MapsKt__MapsKt.emptyMap();
            }
            return mapLIZ;
        }
        return MapsKt__MapsKt.emptyMap();
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onCreate(Bundle bundle) {
        String previousPage;
        super.onCreate(bundle);
        FragmentActivity nullableActivity = getNullableActivity();
        if (nullableActivity != null) {
            Log.i("PlayletInnerInsertAdComponent", "onCreate() --> observe innerPageListType");
            IPlayletDataService iPlayletDataService = (IPlayletDataService) this.u.getValue();
            if (iPlayletDataService != null) {
                FeedParam paramP = this.a.getParamP();
                if (paramP != null) {
                    previousPage = paramP.getPreviousPage();
                } else {
                    previousPage = null;
                }
                NextLiveData nextLiveDataLIZJ = iPlayletDataService.LIZJ(nullableActivity, previousPage);
                if (nextLiveDataLIZJ != null) {
                    nextLiveDataLIZJ.observe(nullableActivity, this.o);
                }
            }
        }
        EventBusWrapper.register(this);
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onEvent(DebugInsertAdEvent event) {
        LifecycleCoroutineScope lifecycleScope;
        Intrinsics.checkNotNullParameter(event, "event");
        Fragment fragment = getFragment();
        if (fragment != null && fragment.isResumed()) {
            Job job = this.f11530t;
            if (job != null && job.isActive()) {
                return;
            }
            FragmentActivity nullableActivity = getNullableActivity();
            Job jobLaunch$default = null;
            if (nullableActivity != null && (lifecycleScope = LifecycleOwnerKt.getLifecycleScope(nullableActivity)) != null) {
                jobLaunch$default = BuildersKt__Builders_commonKt.launch$default(lifecycleScope, null, null, new AnonymousClass1(event, null), 3, null);
            }
            this.f11530t = jobLaunch$default;
        }
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.payment.insert.PlayletInnerInsertAdComponent$onEvent$1", f = "PlayletInnerInsertAdComponent.kt", i = {}, l = {481, 492}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.payment.insert.PlayletInnerInsertAdComponent$onEvent$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ DebugInsertAdEvent $event;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(DebugInsertAdEvent debugInsertAdEvent, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$event = debugInsertAdEvent;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PlayletInnerInsertAdComponent.this.new AnonymousClass1(this.$event, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            int iIntValue;
            Integer numLIZ;
            Object objLJLL = obj;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i != 1) {
                    if (i == 2) {
                        ResultKt.throwOnFailure(objLJLL);
                        return Unit.INSTANCE;
                    }
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(objLJLL);
            } else {
                ResultKt.throwOnFailure(objLJLL);
                String json = Json.INSTANCE.toJson(PlayletInnerInsertAdComponent.this.LJL());
                if (json == null) {
                    json = "";
                }
                PlayletInnerInsertAdComponent playletInnerInsertAdComponent = PlayletInnerInsertAdComponent.this;
                Aweme currentAweme = playletInnerInsertAdComponent.getCurrentAweme();
                int type = this.$event.getType();
                this.label = 1;
                objLJLL = playletInnerInsertAdComponent.LJLL(currentAweme, type, json, this);
                if (objLJLL == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            Aweme aweme = (Aweme) objLJLL;
            if (aweme != null) {
                DebugInsertAdEvent debugInsertAdEvent = this.$event;
                AdPlayletExtraInfo adPlayletExtraInfo = aweme.getAdPlayletExtraInfo();
                if (adPlayletExtraInfo == null) {
                    adPlayletExtraInfo = new AdPlayletExtraInfo(-1, -1, -1L, -1L, -1L, -1L, 0L, false, "", 0L, 0L);
                }
                adPlayletExtraInfo.setAdBlockType(debugInsertAdEvent.getType());
                AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
                if (awemeRawAdLIZIZ != null && (numLIZ = AwemeRawAdDataSyncExtKt.LIZ(awemeRawAdLIZIZ)) != null) {
                    iIntValue = numLIZ.intValue();
                } else {
                    iIntValue = 5;
                }
                adPlayletExtraInfo.setForcePlayTime(iIntValue);
                adPlayletExtraInfo.setCeAdSource("debug");
                aweme.setAdPlayletExtraInfo(adPlayletExtraInfo);
                PlayletInnerInsertAdComponent playletInnerInsertAdComponent2 = PlayletInnerInsertAdComponent.this;
                int iLJJLIL = playletInnerInsertAdComponent2.LJJLIL();
                Aweme currentAweme2 = PlayletInnerInsertAdComponent.this.getCurrentAweme();
                this.label = 2;
                if (playletInnerInsertAdComponent2.LJLJI(iLJJLIL, currentAweme2, aweme) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return Unit.INSTANCE;
            }
            IEntertainmentDebugUIService iEntertainmentDebugUIService = (IEntertainmentDebugUIService) PlayletInnerInsertAdComponent.this.y.getValue();
            if (iEntertainmentDebugUIService != null) {
                iEntertainmentDebugUIService.updateMockInsertResult("广告数据为空");
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v17, types: [X.0mNR] */
    public PlayletInnerInsertAdComponent(InterfaceC1659530tB6 feedContext) {
        super(feedContext);
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
        this.j = LazyKt__LazyJVMKt.lazy(AFLambdaS338S0000000_40.get$arr$(730));
        this.k = LazyKt__LazyJVMKt.lazy(AFLambdaS338S0000000_40.get$arr$(731));
        this.l = LazyKt__LazyJVMKt.lazy((PlayletInnerInsertAdComponent$rit$2) new Function0<Integer>() { // from class: com.ss.android.ugc.aweme.payment.insert.PlayletInnerInsertAdComponent$rit$2
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r0v5, types: [T, java.lang.Integer] */
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Integer invoke() {
                CallScope callScope = new CallScope();
                AwemePaasTargetUtilsKt.getCurrentAppTarget();
                if (!callScope.getHasMatched()) {
                    callScope.getCallResult().value = 40131;
                }
                return (Integer) callScope.getCallResult().value;
            }
        });
        this.f11529m = new ArrayList();
        this.n = true;
        this.o = new AObserverS263S0100000_33(this, 146);
        this.p = new C1697740uAj();
        this.r = 1.0f;
        this.s = new FeedPlayContextObserver() { // from class: X.0mNR
            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void onManualResolutionChanged(String str, ManualResolution manualResolution, int i) {
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void onVideoBitrateChanged(String str, IResolution iResolution, int i) {
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayContextObserver
            public final long getFeedPlayerContextFlags() {
                return FeedPlayContextObserver.C0 | FeedPlayContextObserver.N0;
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void Ao(FeedFirstFrameFromResumeParam feedFirstFrameFromResumeParam) {
                FeedPlayContextObserver.DefaultImpls.onRenderFirstFrameFromResume(this, feedFirstFrameFromResumeParam);
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void LI(FeedPausePlayParam feedPausePlayParam) {
                FeedPlayContextObserver.DefaultImpls.onPausePlay(this, feedPausePlayParam);
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void LLLJ(FeedPlayReadyParam feedPlayReadyParam) {
                FeedPlayContextObserver.DefaultImpls.onRenderReady(this, feedPlayReadyParam);
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void Na(FeedResumePlayParam feedResumePlayParam) {
                FeedPlayContextObserver.DefaultImpls.onResumePlay(this, feedResumePlayParam);
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void cI(FeedPlayFailedParam feedPlayFailedParam) {
                FeedPlayContextObserver.DefaultImpls.onPlayFailed(this, feedPlayFailedParam);
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void eN(FeedPlayingParam feedPlayingParam) {
                FeedPlayContextObserver.DefaultImpls.onPlaying(this, feedPlayingParam);
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void ip(FeedPlayCompletedParam feedPlayCompletedParam) {
                FeedPlayContextObserver.DefaultImpls.onPlayCompleted(this, feedPlayCompletedParam);
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void j9(FeedFirstFrameParam feedFirstFrameParam) {
                FeedPlayContextObserver.DefaultImpls.onRenderFirstFrame(this, feedFirstFrameParam);
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void k4(FeedPlayBaseParam feedPlayBaseParam) {
                FeedPlayContextObserver.DefaultImpls.onPlayRelease(this, feedPlayBaseParam);
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void nj(FeedPlayBufferingParam feedPlayBufferingParam) {
                FeedPlayContextObserver.DefaultImpls.onBuffering(this, feedPlayBufferingParam);
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void nm(FeedPlayCompletedParam feedPlayCompletedParam) {
                FeedPlayContextObserver.DefaultImpls.beforeNotifyCompletedPlay(this, feedPlayCompletedParam);
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void pz(FeedPlayCompletedParam feedPlayCompletedParam) {
                FeedPlayContextObserver.DefaultImpls.onPlayCompletedFirst(this, feedPlayCompletedParam);
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void qe(FeedPlayPrepareParam feedPlayPrepareParam) {
                FeedPlayContextObserver.DefaultImpls.onPlayPrepare(this, feedPlayPrepareParam);
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void wm(FeedResumeParam feedResumeParam) {
                FeedPlayContextObserver.DefaultImpls.onResumeByUser(this, feedResumeParam);
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void yF(boolean z) {
                FeedPlayContextObserver.DefaultImpls.onHandlePlay(this, z);
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void I1(FeedTryPreRenderParam param) {
                Intrinsics.checkNotNullParameter(param, "param");
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void In(FeedPlayReadyParam param) {
                Intrinsics.checkNotNullParameter(param, "param");
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void Ks(FeedSeekStartParam param) {
                Intrinsics.checkNotNullParameter(param, "param");
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void OG(FeedPlayReadyParam param) {
                Intrinsics.checkNotNullParameter(param, "param");
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void PJ(FeedSeekEndParam param) {
                Intrinsics.checkNotNullParameter(param, "param");
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void SL(FeedSubtitleInfoParam param) {
                Intrinsics.checkNotNullParameter(param, "param");
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void a4(FeedPlayStopParam param) {
                Intrinsics.checkNotNullParameter(param, "param");
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void yD(FeedResumePlayParam param) {
                Intrinsics.checkNotNullParameter(param, "param");
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void onSpeedChanged(FeedSpeedChangedParam feedSpeedChangedParam) {
                float fLIZJ;
                FeedPlayContextObserver.DefaultImpls.onSpeedChanged(this, feedSpeedChangedParam);
                PlayletInnerInsertAdComponent playletInnerInsertAdComponent = this.a;
                if (feedSpeedChangedParam != null) {
                    fLIZJ = feedSpeedChangedParam.LIZJ();
                } else {
                    fLIZJ = 1.0f;
                }
                playletInnerInsertAdComponent.r = fLIZJ;
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void Pz(FeedPlayProgressParam param) {
                Job jobLaunch$default;
                LifecycleCoroutineScope lifecycleScope;
                Intrinsics.checkNotNullParameter(param, "param");
                FeedPlayContextObserver.DefaultImpls.onPlayProgressChanged(this, param);
                if (!((ArrayList) this.a.f11529m).isEmpty()) {
                    Job job = this.a.f11530t;
                    if (job != null && job.isActive()) {
                        return;
                    }
                    ArrayList arrayList = (ArrayList) this.a.f11529m;
                    ListIterator listIterator = arrayList.listIterator(arrayList.size());
                    while (listIterator.hasPrevious()) {
                        if (((Number) listIterator.previous()).intValue() < ((int) param.LJFF())) {
                            int iNextIndex = listIterator.nextIndex();
                            if (iNextIndex < 0 || iNextIndex >= ((ArrayList) this.a.f11529m).size()) {
                                return;
                            }
                            int iIntValue = ((Number) ((ArrayList) this.a.f11529m).get(iNextIndex)).intValue();
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("onPlayProgressChanged() --> on target progress: ");
                            sb.append(iIntValue);
                            Log.i("PlayletInnerInsertAdComponent", StringBuilderCache.release(sb));
                            ((ArrayList) this.a.f11529m).remove(iNextIndex);
                            PlayletInnerInsertAdComponent playletInnerInsertAdComponent = this.a;
                            int iLJJLIL = playletInnerInsertAdComponent.LJJLIL();
                            Aweme currentAweme = this.a.getCurrentAweme();
                            Job job2 = playletInnerInsertAdComponent.f11530t;
                            if (job2 != null && job2.isActive()) {
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("startInsertProgress() --> current video has a job, targetPorgress: ");
                                sb2.append(iIntValue);
                                sb2.append(", return");
                                Log.i("PlayletInnerInsertAdComponent", StringBuilderCache.release(sb2));
                                return;
                            }
                            FragmentActivity nullableActivity = playletInnerInsertAdComponent.getNullableActivity();
                            if (nullableActivity == null || (lifecycleScope = LifecycleOwnerKt.getLifecycleScope(nullableActivity)) == null) {
                                jobLaunch$default = null;
                            } else {
                                jobLaunch$default = BuildersKt__Builders_commonKt.launch$default(lifecycleScope, null, null, new PlayletInnerInsertAdComponent$startInsertProgress$1(playletInnerInsertAdComponent, iLJJLIL, currentAweme, iIntValue, null), 3, null);
                            }
                            playletInnerInsertAdComponent.f11530t = jobLaunch$default;
                            return;
                        }
                    }
                }
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void VC(FeedPlayProgressParam feedPlayProgressParam, String str) {
                FeedPlayContextObserver.DefaultImpls.onPlayProgressChanged(this, feedPlayProgressParam, str);
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void Xu(FeedPlayProgressParam param, String str, boolean z) {
                Intrinsics.checkNotNullParameter(param, "param");
            }
        };
        this.u = LazyKt__LazyJVMKt.lazy(AFLambdaS331S0000000_33.get$arr$(664));
        this.v = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(755));
        this.w = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(754));
        this.x = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(753));
        this.y = LazyKt__LazyJVMKt.lazy(AFLambdaS331S0000000_33.get$arr$(663));
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onPageSelected(int i) {
        List<Integer> listEmptyList;
        boolean z;
        super.onPageSelected(i);
        ((ArrayList) this.f11529m).clear();
        if (this.q) {
            Log.i("PlayletInnerInsertAdComponent", "onPageSelected() --> remove videoPlayObserver");
            this.a.feedPlayerContext().removeObserverForever(this.s);
            this.q = false;
        }
        Job job = this.f11530t;
        if (job != null) {
            if (job.isActive()) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                Log.i("PlayletInnerInsertAdComponent", "onPageSelected() --> cancel current active insertAdJob");
                Job job2 = this.f11530t;
                if (job2 != null) {
                    Job.DefaultImpls.cancel$default(job2, (CancellationException) null, 1, (Object) null);
                }
            }
            this.f11530t = null;
        }
        this.r = 1.0f;
        Aweme currentAweme = getCurrentAweme();
        if (currentAweme != null && currentAweme.isSeriesAweme()) {
            List<Integer> list = this.f11529m;
            C791302wG c791302wG = (C791302wG) PlayletInsertAdStrategyExp.LIZIZ.getValue();
            if (c791302wG == null || (listEmptyList = c791302wG.LIZJ()) == null) {
                listEmptyList = CollectionsKt__CollectionsKt.emptyList();
            }
            ((ArrayList) list).addAll(listEmptyList);
            CollectionsKt__MutableCollectionsJVMKt.sort(this.f11529m);
            Log.i("PlayletInnerInsertAdComponent", "onPageSelected() --> add videoPlayObserver");
            this.a.feedPlayerContext().observerForever(this.s);
            this.q = true;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x013f  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0174  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LJLJJLL(int r28, java.lang.String r29, kotlin.coroutines.Continuation<? super X.C1697780uAn> r30) {
        /*
            Method dump skipped, instructions count: 387
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.payment.insert.PlayletInnerInsertAdComponent.LJLJJLL(int, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x0124  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0157  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0167  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x017e  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0180  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final kotlin.Unit LJLJI(int r37, com.ss.android.ugc.aweme.feed.model.Aweme r38, com.ss.android.ugc.aweme.feed.model.Aweme r39) {
        /*
            Method dump skipped, instructions count: 531
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.payment.insert.PlayletInnerInsertAdComponent.LJLJI(int, com.ss.android.ugc.aweme.feed.model.Aweme, com.ss.android.ugc.aweme.feed.model.Aweme):kotlin.Unit");
    }

    public final void LJLJL(Aweme aweme, String str, boolean z, String str2) {
        IEntertainmentDebugUIService iEntertainmentDebugUIService;
        if (!z) {
            return;
        }
        PlayletInsertAdUnionHelper playletInsertAdUnionHelper = PlayletInsertAdUnionHelper.LIZ;
        boolean zLJLIL = LJLIL();
        String eventType = getEventType();
        playletInsertAdUnionHelper.getClass();
        PlayletInsertAdUnionHelper.LIZIZ(aweme, eventType, zLJLIL, str2);
        if (Intrinsics.areEqual(str, "debug") && (iEntertainmentDebugUIService = (IEntertainmentDebugUIService) this.y.getValue()) != null) {
            iEntertainmentDebugUIService.updateMockInsertResult(str2);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00a8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LJLL(com.ss.android.ugc.aweme.feed.model.Aweme r9, int r10, java.lang.String r11, kotlin.coroutines.Continuation<? super com.ss.android.ugc.aweme.feed.model.Aweme> r12) {
        /*
            r8 = this;
            boolean r0 = r12 instanceof com.ss.android.ugc.aweme.payment.insert.PlayletInnerInsertAdComponent$requestAd$1
            if (r0 == 0) goto La8
            r7 = r12
            com.ss.android.ugc.aweme.payment.insert.PlayletInnerInsertAdComponent$requestAd$1 r7 = (com.ss.android.ugc.aweme.payment.insert.PlayletInnerInsertAdComponent$requestAd$1) r7
            int r2 = r7.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto La8
            int r2 = r2 - r1
            r7.label = r2
        L12:
            java.lang.Object r4 = r7.result
            java.lang.Object r5 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r7.label
            r6 = 0
            r3 = 1
            if (r0 == 0) goto L80
            if (r0 != r3) goto Laf
            java.lang.Object r5 = r7.L$0
            kotlin.ResultKt.throwOnFailure(r4)
        L25:
            X.0UV6 r4 = (X.C0UV6) r4
            if (r4 != 0) goto L2f
        L29:
            X.0UV6 r4 = new X.0UV6
            r0 = -1
            r4.<init>(r0, r6)
        L2f:
            com.ss.android.ugc.aweme.feed.model.Aweme r2 = r4.LIZIZ
            java.lang.String r7 = "has_ad_model"
            r1 = 0
            r0 = 2
            if (r2 == 0) goto L64
            kotlin.Pair[] r2 = new kotlin.Pair[r0]
            java.lang.String r0 = "1"
            kotlin.Pair r0 = kotlin.TuplesKt.to(r7, r0)
            r2[r1] = r0
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r4.LIZIZ
            if (r0 == 0) goto L4f
            com.ss.android.ugc.aweme.feed.model.AwemeRawAd r0 = com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions.LIZIZ(r0)
            if (r0 == 0) goto L4f
            java.lang.Integer r6 = com.ss.android.ugc.aweme.feed.model.AwemeRawAdDataSyncExtKt.LIZ(r0)
        L4f:
            java.lang.String r1 = java.lang.String.valueOf(r6)
            java.lang.String r0 = "block_time"
            kotlin.Pair r0 = kotlin.TuplesKt.to(r0, r1)
            r2[r3] = r0
            kotlin.collections.MapsKt.mapOf(r2)
        L5e:
            r5.getClass()
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r4.LIZIZ
            return r0
        L64:
            kotlin.Pair[] r2 = new kotlin.Pair[r0]
            java.lang.String r0 = "0"
            kotlin.Pair r0 = kotlin.TuplesKt.to(r7, r0)
            r2[r1] = r0
            int r0 = r4.LIZ
            java.lang.String r1 = java.lang.String.valueOf(r0)
            java.lang.String r0 = "error_code"
            kotlin.Pair r0 = kotlin.TuplesKt.to(r0, r1)
            r2[r3] = r0
            kotlin.collections.MapsKt.mapOf(r2)
            goto L5e
        L80:
            kotlin.ResultKt.throwOnFailure(r4)
            if (r9 != 0) goto L86
            return r6
        L86:
            kotlin.Lazy r0 = r8.x
            java.lang.Object r2 = r0.getValue()
            com.ss.android.ugc.aweme.payment.api.IPlayletInsertAdApiService r2 = (com.ss.android.ugc.aweme.payment.api.IPlayletInsertAdApiService) r2
            if (r2 == 0) goto La6
            X.0UVV r1 = new X.0UVV
            java.lang.Integer r0 = kotlin.coroutines.jvm.internal.Boxing.boxInt(r10)
            r1.<init>(r9, r0, r11)
            r7.L$0 = r8
            r7.label = r3
            java.lang.Object r4 = r2.LIZ(r1, r7)
            if (r4 != r5) goto La4
            return r5
        La4:
            r5 = r8
            goto L25
        La6:
            r5 = r8
            goto L29
        La8:
            com.ss.android.ugc.aweme.payment.insert.PlayletInnerInsertAdComponent$requestAd$1 r7 = new com.ss.android.ugc.aweme.payment.insert.PlayletInnerInsertAdComponent$requestAd$1
            r7.<init>(r8, r12)
            goto L12
        Laf:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.payment.insert.PlayletInnerInsertAdComponent.LJLL(com.ss.android.ugc.aweme.feed.model.Aweme, int, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:48:0x00cf A[PHI: r8
      0x00cf: PHI (r8v5 java.util.List<java.lang.Integer>) = (r8v3 java.util.List<java.lang.Integer>), (r8v6 java.util.List<java.lang.Integer>) binds: [B:38:0x009c, B:36:0x0096] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LJJZ(int r10, com.ss.android.ugc.aweme.feed.model.Aweme r11, java.lang.String r12, boolean r13) {
        /*
            Method dump skipped, instructions count: 377
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.payment.insert.PlayletInnerInsertAdComponent.LJJZ(int, com.ss.android.ugc.aweme.feed.model.Aweme, java.lang.String, boolean):boolean");
    }
}
