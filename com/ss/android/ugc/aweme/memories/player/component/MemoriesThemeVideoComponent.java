package com.ss.android.ugc.aweme.memories.player.component;

import X.C535270KsE;
import X.InterfaceC1659530tB6;
import android.graphics.Bitmap;
import android.os.Bundle;
import androidx.collection.RenamedLruCache;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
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
import com.ss.android.ugc.aweme.feed.panel.IBaseListFragmentPanel;
import com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent;
import com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayContextObserver;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalHighType0;
import com.ss.android.ugc.aweme.memories.data.pastmemory.aggregate.tasks.ThemeVideoExitTask;
import com.ss.android.ugc.aweme.memories.player.component.holders.MemoriesThemeVideoViewHolder;
import com.ss.android.ugc.aweme.memories.settings.PastMemoryVideoExitTimes;
import com.ss.android.ugc.aweme.memories.utils.MemoUtils;
import com.ss.android.ugc.aweme.player.sdk.model.IResolution;
import com.ss.android.ugc.aweme.player.sdk.model.ManualResolution;
import com.ss.android.ugc.aweme.projectscreen_impl.inner.component.CastInnerPageControlComponent;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.model.LocalThemeVideoMemoryAweme;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.model.MemoriesThemeVideoServerInfo;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.GlobalScope;

/* loaded from: classes24.dex */
public final class MemoriesThemeVideoComponent extends AbsFeedComponent {
    public final ConcurrentHashMap<MemoriesThemeVideoServerInfo, Unit> j;

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, X.C0O4J
    public final String key() {
        return "MemoriesThemeVideoComponent";
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onActivityCreated(Bundle bundle) {
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onDestroyView() {
        super.onDestroyView();
        RenamedLruCache<MemoriesThemeVideoServerInfo, Bitmap> value = MemoriesThemeVideoViewHolder.t4.getValue();
        Map<MemoriesThemeVideoServerInfo, Bitmap> mapSnapshot = value.snapshot();
        value.evictAll();
        Iterator<Map.Entry<MemoriesThemeVideoServerInfo, Bitmap>> it = mapSnapshot.entrySet().iterator();
        while (it.hasNext()) {
            Bitmap value2 = it.next().getValue();
            if (!value2.isRecycled()) {
                value2.recycle();
            }
        }
        mapSnapshot.clear();
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, MemoUtils.LIZ(), null, new AnonymousClass2(null), 2, null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MemoriesThemeVideoComponent(InterfaceC1659530tB6 feedContext) {
        super(feedContext);
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
        this.j = new ConcurrentHashMap<>();
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.a.feedPlayerContext().observer(LJJLIIJ(), new FeedPlayContextObserver() { // from class: X.0mLn
            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void onManualResolutionChanged(String str, ManualResolution manualResolution, int i) {
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void onVideoBitrateChanged(String str, IResolution iResolution, int i) {
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayContextObserver
            public final long getFeedPlayerContextFlags() {
                return FeedPlayContextObserver.FLAG_RenderFirstFrame;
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
            public final void Pz(FeedPlayProgressParam feedPlayProgressParam) {
                FeedPlayContextObserver.DefaultImpls.onPlayProgressChanged(this, feedPlayProgressParam);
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
            public final void onSpeedChanged(FeedSpeedChangedParam feedSpeedChangedParam) {
                FeedPlayContextObserver.DefaultImpls.onSpeedChanged(this, feedSpeedChangedParam);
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
            public final void j9(FeedFirstFrameParam param) {
                Aweme aweme;
                LocalThemeVideoMemoryAweme localThemeVideoMemoryAweme;
                InterfaceC1659530tB6 feedContext;
                IFeedViewHolder currentViewHolderP;
                InterfaceC1659530tB6 feedContext2;
                IFeedViewHolder currentViewHolderP2;
                Intrinsics.checkNotNullParameter(param, "param");
                FeedPlayContextObserver.DefaultImpls.onRenderFirstFrame(this, param);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("[MemoriesThemeVideoComponent:onRenderFirstFrame] curAweme:");
                IBaseListFragmentPanel listFragmentPanel = param.getListFragmentPanel();
                Aweme aweme2 = null;
                if (listFragmentPanel != null && (feedContext2 = listFragmentPanel.getFeedContext()) != null && (currentViewHolderP2 = feedContext2.getCurrentViewHolderP()) != null) {
                    aweme = currentViewHolderP2.getAweme();
                } else {
                    aweme = null;
                }
                sb.append(aweme);
                C1387700m6f.LIZJ(StringBuilderCache.release(sb));
                IBaseListFragmentPanel listFragmentPanel2 = param.getListFragmentPanel();
                if (listFragmentPanel2 != null && (feedContext = listFragmentPanel2.getFeedContext()) != null && (currentViewHolderP = feedContext.getCurrentViewHolderP()) != null) {
                    aweme2 = currentViewHolderP.getAweme();
                }
                if ((aweme2 instanceof LocalThemeVideoMemoryAweme) && (localThemeVideoMemoryAweme = (LocalThemeVideoMemoryAweme) aweme2) != null && !this.a.j.containsKey(localThemeVideoMemoryAweme.getServerInfo())) {
                    this.a.j.put(localThemeVideoMemoryAweme.getServerInfo(), Unit.INSTANCE);
                    MemoriesThemeVideoServerInfo serverInfo = localThemeVideoMemoryAweme.getServerInfo();
                    Intrinsics.checkNotNullParameter(serverInfo, "serverInfo");
                    String id = serverInfo.getId();
                    if (id != null) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("key_theme_video_id_");
                        sb2.append(id);
                        String strRelease = StringBuilderCache.release(sb2);
                        Keva keva = C535270KsE.LIZIZ;
                        keva.storeInt(strRelease, keva.getInt(strRelease, 0) + 1);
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
        });
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.memories.player.component.MemoriesThemeVideoComponent$onDestroyView$2", f = "MemoriesThemeVideoComponent.kt", i = {0}, l = {BalanceExecutionNormalHighType0.ID}, m = "invokeSuspend", n = {"it"}, s = {"L$0"})
    /* renamed from: com.ss.android.ugc.aweme.memories.player.component.MemoriesThemeVideoComponent$onDestroyView$2, reason: invalid class name */
    /* loaded from: classes5.dex */
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public Object L$0;
        public int label;

        public AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MemoriesThemeVideoComponent.this.new AnonymousClass2(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objLIZ;
            Collection<String> collection;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i == 1) {
                    Collection collection2 = (List) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    objLIZ = ((Result) obj).m1875unboximpl();
                    collection = collection2;
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } else {
                ResultKt.throwOnFailure(obj);
                ConcurrentHashMap<MemoriesThemeVideoServerInfo, Unit> concurrentHashMap = MemoriesThemeVideoComponent.this.j;
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                for (Map.Entry<MemoriesThemeVideoServerInfo, Unit> entry : concurrentHashMap.entrySet()) {
                    MemoriesThemeVideoServerInfo serverInfo = entry.getKey();
                    Intrinsics.checkNotNullParameter(serverInfo, "serverInfo");
                    String id = serverInfo.getId();
                    int i2 = -1;
                    if (id != null) {
                        Keva keva = C535270KsE.LIZIZ;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("key_theme_video_id_");
                        sb.append(id);
                        i2 = keva.getInt(StringBuilderCache.release(sb), -1);
                    }
                    Lazy lazy = PastMemoryVideoExitTimes.LIZ;
                    if (i2 >= ((Number) PastMemoryVideoExitTimes.LIZ.getValue()).intValue()) {
                        linkedHashMap.put(entry.getKey(), entry.getValue());
                    }
                }
                Set setKeySet = linkedHashMap.keySet();
                ArrayList arrayList = new ArrayList();
                Iterator it = setKeySet.iterator();
                while (it.hasNext()) {
                    String id2 = ((MemoriesThemeVideoServerInfo) it.next()).getId();
                    if (id2 != null) {
                        arrayList.add(id2);
                    }
                }
                ThemeVideoExitTask themeVideoExitTask = new ThemeVideoExitTask(arrayList);
                this.L$0 = arrayList;
                this.label = 1;
                objLIZ = themeVideoExitTask.LIZ(this);
                collection = arrayList;
                if (objLIZ == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            if (Result.m1873isSuccessimpl(objLIZ) && ((BaseResponse) objLIZ).status_code == 0) {
                for (String id3 : collection) {
                    Intrinsics.checkNotNullParameter(id3, "id");
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("key_theme_video_id_");
                    sb2.append(id3);
                    C535270KsE.LIZIZ.storeInt(StringBuilderCache.release(sb2), 0);
                }
            }
            IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).memoriesService().themeVideoService().cleanOutdatedData();
            return Unit.INSTANCE;
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedComponent
    public final boolean checkCanPlay(Aweme aweme, int i) {
        LocalThemeVideoMemoryAweme localThemeVideoMemoryAweme;
        if ((aweme instanceof LocalThemeVideoMemoryAweme) && (localThemeVideoMemoryAweme = (LocalThemeVideoMemoryAweme) aweme) != null && !localThemeVideoMemoryAweme.isValid()) {
            return false;
        }
        return !(this instanceof CastInnerPageControlComponent);
    }
}
