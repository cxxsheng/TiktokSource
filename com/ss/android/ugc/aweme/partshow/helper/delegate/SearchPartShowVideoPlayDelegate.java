package com.ss.android.ugc.aweme.partshow.helper.delegate;

import X.AbstractC1178090gea;
import X.C0IUY;
import X.C0YVY;
import X.C0YVZ;
import X.C1079290e5E;
import X.C1163530gH6;
import X.C1168140gOX;
import X.C1170570gSS;
import X.C1170580gST;
import X.C1178010geS;
import X.C1178120ged;
import X.C1181130gjU;
import X.C1183060gmb;
import X.C1183540gnN;
import X.C1183550gnO;
import X.C1183560gnP;
import X.C1397150mLu;
import X.C1690690tzM;
import X.C880720Ya3;
import X.C881330Yb2;
import X.InterfaceC1659530tB6;
import X.InterfaceC20176913qO;
import X.InterfaceC873680Y9b;
import X.InterfaceC879390YVa;
import X.InterfaceC881370Yb6;
import Y.AObjectS164S0100000_26;
import Y.AObjectS82S0200000_26;
import android.app.Activity;
import android.graphics.SurfaceTexture;
import android.os.Bundle;
import android.view.Surface;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.ies.ugc.aweme.photos.event.event.PhotosPausePhotoEvent;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.awemeservice.api.IAwemeService;
import com.ss.android.ugc.aweme.discover.alading.video.SearchMultiVideoScrollObserver;
import com.ss.android.ugc.aweme.discover.helper.MusicPlayHelper;
import com.ss.android.ugc.aweme.discover.metrics.SearchResultShowEvent;
import com.ss.android.ugc.aweme.feed.controller.FeedPlayerWrapperV3;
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
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayContextObserver;
import com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayerContext;
import com.ss.android.ugc.aweme.feed.ui.BaseFeedPlayerView;
import com.ss.android.ugc.aweme.flowfeed.utils.ScrollStateObserver;
import com.ss.android.ugc.aweme.flowfeed.utils.a0;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.helper.SearchRequestMonitorHelper;
import com.ss.android.ugc.aweme.partshow.helper.delegate.SearchPartShowVideoPlayDelegate;
import com.ss.android.ugc.aweme.partshow.widget.SearchPartShowLayout;
import com.ss.android.ugc.aweme.partshow.widget.ShowState;
import com.ss.android.ugc.aweme.player.base.IFeedPlayerAbility;
import com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener;
import com.ss.android.ugc.aweme.player.sdk.model.IResolution;
import com.ss.android.ugc.aweme.player.sdk.model.ManualResolution;
import com.ss.android.ugc.aweme.search.components.dynamic.SearchMediaCenter;
import com.ss.android.ugc.aweme.search.model.SearchEnterParam;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.video.IPlayerManager;
import com.ss.android.ugc.aweme.xsearch.horizontallist.SearchHorizontalViewHolderLynx;
import com.ss.android.ugc.aweme.xsearch.searchlist.SearchListPlayManager;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.playerkit.simapicommon.model.SimVideoUrlModel;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS324S0000000_26;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes20.dex */
public final class SearchPartShowVideoPlayDelegate extends AbstractC1178090gea implements C0IUY {
    public SearchPartShowLayout b;
    public boolean c;
    public C1163530gH6 d;
    public WeakReference<OnUIPlayListener> e;
    public WeakReference<Surface> f;
    public WeakReference<IPlayerManager.PlayHost> g;
    public long h;
    public boolean i;
    public boolean j;
    public final C1397150mLu k;
    public final C1183540gnN l;

    /* renamed from: m, reason: collision with root package name */
    public final AObjectS82S0200000_26 f11516m;
    public final C1183560gnP n;
    public final C1178120ged o;
    public final C1183550gnO p;
    public final AObjectS164S0100000_26 q;
    public final Lazy r;

    @Override // X.AbstractC1178090gea, X.InterfaceC1176720gcN
    public final void onResume() {
        SearchMediaCenter.LIZ.LJIILJJIL(this.o);
        if (!this.c) {
            this.c = true;
        }
    }

    @Override // X.AbstractC1178090gea, X.InterfaceC1176720gcN
    public final void finish() {
        C1170580gST c1170580gSTLIZ;
        if (this.i) {
            Activity mainActivity = ActivityStack.getMainActivity();
            if ((mainActivity instanceof FragmentActivity) && mainActivity != null && (c1170580gSTLIZ = C1170570gSS.LIZ(mainActivity)) != null) {
                c1170580gSTLIZ.a = true;
            }
        }
    }

    @Override // X.AbstractC1178090gea, X.InterfaceC1176720gcN
    public final void onPause() {
        LIZLLL();
        C1079290e5E.LIZIZ.LIZJ().setInterruptPauseLoop(false);
        this.j = true;
        SearchMediaCenter.LIZ.LJIJ(this.o);
    }

    @Override // X.AbstractC1178090gea, X.InterfaceC1176720gcN
    public final void onStart() {
        Lazy<SearchRequestMonitorHelper> lazy = SearchRequestMonitorHelper.LIZIZ;
        SearchRequestMonitorHelper searchRequestMonitorHelperLIZ = C1183060gmb.LIZ();
        if (searchRequestMonitorHelperLIZ != null) {
            searchRequestMonitorHelperLIZ.LIZ.add(new WeakReference<>(this));
        }
    }

    @Override // X.AbstractC1178090gea, X.InterfaceC1176720gcN
    public final void onStop() {
        Lazy<SearchRequestMonitorHelper> lazy = SearchRequestMonitorHelper.LIZIZ;
        SearchRequestMonitorHelper searchRequestMonitorHelperLIZ = C1183060gmb.LIZ();
        if (searchRequestMonitorHelperLIZ != null) {
            Iterator<WeakReference<C0IUY>> it = searchRequestMonitorHelperLIZ.LIZ.iterator();
            while (it.hasNext()) {
                WeakReference<C0IUY> next = it.next();
                if (next.get() == null) {
                    it.remove();
                }
                if (next.get() == this) {
                    it.remove();
                    return;
                }
            }
        }
    }

    public final void LIZLLL() {
        OnUIPlayListener onUIPlayListener;
        if (((FeedPlayerWrapperV3) C1690690tzM.LIZJ()).isPlaying()) {
            C1181130gjU.LIZ("PSVideoPlayDelegate", "pauseFeedVideoPlay");
            WeakReference<OnUIPlayListener> weakReference = this.e;
            if (weakReference != null && (onUIPlayListener = weakReference.get()) != null && ((FeedPlayerWrapperV3) C1690690tzM.LIZJ()).getOnUIPlayListener() == onUIPlayListener) {
                ((FeedPlayerWrapperV3) C1690690tzM.LIZJ()).LJIIIZ();
            }
            SearchEnterParam searchEnterParamLJIJJLI = C1168140gOX.LJIJJLI(this.a);
            if (searchEnterParamLJIJJLI != null) {
                EventBusWrapper.post(new PhotosPausePhotoEvent(searchEnterParamLJIJJLI.getEnterSearchFrom(), searchEnterParamLJIJJLI.getAwemeId(), false));
            }
        }
    }

    @Override // X.AbstractC1178090gea, X.InterfaceC1176720gcN
    public final void onDestroy() {
        WeakReference<VideoItemParams> weakReference;
        VideoItemParams videoItemParams;
        IFeedPlayerAbility feedPlayerAbility;
        BaseFeedPlayerView feedPlayerView;
        WeakReference<VideoItemParams> weakReference2;
        VideoItemParams videoItemParams2;
        InterfaceC1659530tB6 interfaceC1659530tB6;
        FeedPlayerContext feedPlayerContext;
        C1183560gnP c1183560gnP;
        C1178010geS searchPartShowGestureHandleManager;
        MutableLiveData<ShowState> mutableLiveData;
        C1183550gnO c1183550gnO;
        C0YVY c0yvyLIZ = C0YVZ.LIZ(this.a);
        if (c0yvyLIZ != null && (c1183550gnO = this.p) != null) {
            ((HashSet) c0yvyLIZ.b).remove(c1183550gnO);
        }
        SearchPartShowLayout searchPartShowLayout = this.b;
        if (searchPartShowLayout != null && (searchPartShowGestureHandleManager = searchPartShowLayout.getSearchPartShowGestureHandleManager()) != null && (mutableLiveData = searchPartShowGestureHandleManager.LIZIZ) != null) {
            mutableLiveData.removeObserver(this.f11516m);
        }
        C881330Yb2 c881330Yb2 = SearchMediaCenter.LJI;
        if (c881330Yb2 != null && (c1183560gnP = this.n) != null) {
            Iterator it = ((ArrayList) c881330Yb2.LIZ).iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object obj = ((Reference) it.next()).get();
                if (obj == null) {
                    it.remove();
                } else if (obj == c1183560gnP) {
                    it.remove();
                    break;
                }
            }
        }
        C1163530gH6 c1163530gH6 = this.d;
        if (c1163530gH6 != null && (weakReference2 = c1163530gH6.i) != null && (videoItemParams2 = weakReference2.get()) != null && (interfaceC1659530tB6 = videoItemParams2.mFeedContext) != null && (feedPlayerContext = interfaceC1659530tB6.feedPlayerContext()) != null) {
            feedPlayerContext.removeObserverForever(this.k);
        }
        C1163530gH6 c1163530gH62 = this.d;
        if (c1163530gH62 != null && (weakReference = c1163530gH62.i) != null && (videoItemParams = weakReference.get()) != null && (feedPlayerAbility = videoItemParams.getFeedPlayerAbility()) != null && (feedPlayerView = feedPlayerAbility.getFeedPlayerView()) != null) {
            feedPlayerView.LJJIFFI(this.l);
        }
        ((MusicPlayHelper) ViewModelProviders.of(this.a).get(MusicPlayHelper.class)).rl1(this.q);
    }

    @Override // X.C0IUY
    public final void LIZIZ(SearchResultShowEvent searchResultShowEvent) {
        SearchPartShowLayout searchPartShowLayout;
        if (searchResultShowEvent != null && (searchPartShowLayout = this.b) != null) {
            TimonTransmit.android_view_View_postDelayed(searchPartShowLayout, new Runnable() { // from class: X.0gec
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    MutableLiveData<Boolean> mutableLiveData;
                    C0YVY c0yvyLIZ = C0YVZ.LIZ(this.a.a);
                    if (c0yvyLIZ != null && (mutableLiveData = c0yvyLIZ.a) != null) {
                        mutableLiveData.setValue(Boolean.TRUE);
                    }
                }
            }, ((Number) this.r.getValue()).longValue());
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v1, types: [X.0mLu] */
    /* JADX WARN: Type inference failed for: r0v2, types: [X.0gnN] */
    /* JADX WARN: Type inference failed for: r0v4, types: [X.0gnP] */
    /* JADX WARN: Type inference failed for: r0v5, types: [X.0ged] */
    /* JADX WARN: Type inference failed for: r0v6, types: [X.0gnO] */
    public SearchPartShowVideoPlayDelegate(final FragmentActivity activity) {
        super(activity);
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.k = new FeedPlayContextObserver() { // from class: X.0mLu
            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void onManualResolutionChanged(String str, ManualResolution manualResolution, int i) {
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void onVideoBitrateChanged(String str, IResolution iResolution, int i) {
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayContextObserver
            public final long getFeedPlayerContextFlags() {
                return FeedPlayContextObserver.z0 | FeedPlayContextObserver.FLAG_PausePlay;
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void Ao(FeedFirstFrameFromResumeParam feedFirstFrameFromResumeParam) {
                FeedPlayContextObserver.DefaultImpls.onRenderFirstFrameFromResume(this, feedFirstFrameFromResumeParam);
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
            public final void LI(FeedPausePlayParam param) {
                Intrinsics.checkNotNullParameter(param, "param");
                FeedPlayContextObserver.DefaultImpls.onPausePlay(this, param);
                this.a.h = ((FeedPlayerWrapperV3) C1690690tzM.LIZJ()).getCurrentPosition();
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void LLLJ(FeedPlayReadyParam param) {
                Intrinsics.checkNotNullParameter(param, "param");
                FeedPlayContextObserver.DefaultImpls.onRenderReady(this, param);
                SearchPartShowVideoPlayDelegate searchPartShowVideoPlayDelegate = this.a;
                if (searchPartShowVideoPlayDelegate.j) {
                    searchPartShowVideoPlayDelegate.LIZLLL();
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
        this.l = new InterfaceC20176913qO() { // from class: X.0gnN
            @Override // X.InterfaceC20176913qO
            public final void onSurfaceDestroyed() {
            }

            @Override // X.InterfaceC20176913qO
            public final void onSurfaceDestroyed(InterfaceC20093313cu interfaceC20093313cu, Surface surface) {
            }

            @Override // X.InterfaceC20176913qO
            public final /* synthetic */ void onSurfaceTextureSizeChanged(int i, int i2) {
            }

            @Override // X.InterfaceC20176913qO
            public final void onSurfaceTextureSizeChanged(InterfaceC20093313cu interfaceC20093313cu, Surface surface, int i, int i2) {
            }

            @Override // X.InterfaceC20176913qO
            public final void onSurfaceTextureUpdated(InterfaceC20093313cu interfaceC20093313cu, SurfaceTexture surfaceTexture) {
            }

            @Override // X.InterfaceC20176913qO
            public final /* synthetic */ void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
            }

            @Override // X.InterfaceC20176913qO
            public final void onSurfaceAvailable(int i, int i2) {
                String sourceId;
                String awemeId;
                OnUIPlayListener onUIPlayListener;
                ServiceManager serviceManager;
                IAwemeService iAwemeService;
                String awemeId2;
                Surface surface;
                SearchPartShowVideoPlayDelegate searchPartShowVideoPlayDelegate = this.a;
                if (searchPartShowVideoPlayDelegate.c) {
                    SimVideoUrlModel simVideoUrlModelLJJII = ((FeedPlayerWrapperV3) C1690690tzM.LIZJ()).LJJII();
                    IPlayerManager.PlayHost playHost = null;
                    if (simVideoUrlModelLJJII != null) {
                        sourceId = simVideoUrlModelLJJII.getSourceId();
                    } else {
                        sourceId = null;
                    }
                    SearchEnterParam searchEnterParamLJIJJLI = C1168140gOX.LJIJJLI(searchPartShowVideoPlayDelegate.a);
                    if (searchEnterParamLJIJJLI != null) {
                        awemeId = searchEnterParamLJIJJLI.getAwemeId();
                    } else {
                        awemeId = null;
                    }
                    if (sourceId != null && !Intrinsics.areEqual(sourceId, awemeId)) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("solveFeedBlackProblem different video sourceId:");
                        sb.append(sourceId);
                        sb.append(" awemeIdBeforeEnterSearch:");
                        sb.append(awemeId);
                        C1181130gjU.LIZ("PSVideoPlayDelegate", StringBuilderCache.release(sb));
                        WeakReference<OnUIPlayListener> weakReference = searchPartShowVideoPlayDelegate.e;
                        if (weakReference != null && (onUIPlayListener = weakReference.get()) != null && (serviceManager = ServiceManager.get()) != null && (iAwemeService = (IAwemeService) serviceManager.getService(IAwemeService.class)) != null) {
                            SearchEnterParam searchEnterParamLJIJJLI2 = C1168140gOX.LJIJJLI(searchPartShowVideoPlayDelegate.a);
                            if (searchEnterParamLJIJJLI2 != null) {
                                awemeId2 = searchEnterParamLJIJJLI2.getAwemeId();
                            } else {
                                awemeId2 = null;
                            }
                            Aweme awemeById = iAwemeService.getAwemeById(awemeId2);
                            if (awemeById != null) {
                                ((FeedPlayerWrapperV3) C1690690tzM.LIZJ()).setOnUIPlayListener(onUIPlayListener);
                                IPlayerManager iPlayerManagerLIZJ = C1690690tzM.LIZJ();
                                WeakReference<Surface> weakReference2 = searchPartShowVideoPlayDelegate.f;
                                if (weakReference2 != null) {
                                    surface = weakReference2.get();
                                } else {
                                    surface = null;
                                }
                                ((FeedPlayerWrapperV3) iPlayerManagerLIZJ).setSurface(surface);
                                IPlayerManager iPlayerManagerLIZJ2 = C1690690tzM.LIZJ();
                                WeakReference<IPlayerManager.PlayHost> weakReference3 = searchPartShowVideoPlayDelegate.g;
                                if (weakReference3 != null) {
                                    playHost = weakReference3.get();
                                }
                                ((FeedPlayerWrapperV3) iPlayerManagerLIZJ2).LJLJL(playHost);
                                ((FeedPlayerWrapperV3) C1690690tzM.LIZJ()).LJJIII(awemeById.getVideo(), onUIPlayListener, (int) searchPartShowVideoPlayDelegate.h);
                                searchPartShowVideoPlayDelegate.LIZLLL();
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("solveFeedBlackProblem ");
                    sb2.append(sourceId);
                    sb2.append(' ');
                    sb2.append(awemeId);
                    sb2.append(", do not play pause. ");
                    C1181130gjU.LIZ("PSVideoPlayDelegate", StringBuilderCache.release(sb2));
                }
            }

            @Override // X.InterfaceC20176913qO
            public final void onSurfaceAvailable(InterfaceC20093313cu interfaceC20093313cu, Surface surface, int i, int i2) {
                onSurfaceAvailable(i, i2);
            }
        };
        this.f11516m = new AObjectS82S0200000_26(activity, this, 8);
        this.n = new InterfaceC881370Yb6() { // from class: X.0gnP
            @Override // X.InterfaceC881370Yb6
            public final void LIZ(InterfaceC873680Y9b interfaceC873680Y9b) {
                if (!(interfaceC873680Y9b instanceof SearchListPlayManager) && !(interfaceC873680Y9b instanceof SearchHorizontalViewHolderLynx)) {
                    this.LIZ.LIZLLL();
                }
            }
        };
        this.o = new InterfaceC873680Y9b() { // from class: X.0ged
            @Override // X.InterfaceC873680Y9b
            public final void LJIIIIZZ() {
            }

            @Override // X.InterfaceC873680Y9b
            public final void LJJLI() {
            }

            @Override // X.InterfaceC873680Y9b
            public final void LJJLIIIJLJLI() {
            }

            @Override // X.InterfaceC873680Y9b
            public final View LJJLIIIJLLLLLLLZ() {
                return null;
            }

            @Override // X.InterfaceC873680Y9b
            public final void LLIFFJFJJ() {
            }

            @Override // X.InterfaceC873680Y9b
            public final String M1() {
                return "defaultString";
            }

            @Override // X.InterfaceC873680Y9b
            public final void releaseMedia() {
            }

            @Override // X.InterfaceC873680Y9b
            public final void LJIIIZ() {
                MutableLiveData<Boolean> mutableLiveData;
                C0YVY c0yvyLIZ = C0YVZ.LIZ(activity);
                if (c0yvyLIZ != null && (mutableLiveData = c0yvyLIZ.a) != null && Intrinsics.areEqual(mutableLiveData.getValue(), Boolean.TRUE)) {
                    this.LIZLLL();
                }
            }
        };
        this.p = new InterfaceC879390YVa() { // from class: X.0gnO
            @Override // X.InterfaceC879390YVa
            public final void LIZ(a0 scrollStateManager, ScrollStateObserver scrollStateObserver) {
                Intrinsics.checkNotNullParameter(scrollStateManager, "scrollStateManager");
                if (scrollStateObserver != null && !(scrollStateObserver instanceof SearchMultiVideoScrollObserver)) {
                    this.LIZ.LIZLLL();
                }
            }
        };
        this.q = new AObjectS164S0100000_26(this, 100);
        this.r = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(444));
    }

    @Override // X.InterfaceC1176720gcN
    public final void onCreate(Bundle bundle) {
        Surface surface;
        WeakReference<VideoItemParams> weakReference;
        VideoItemParams videoItemParams;
        IFeedPlayerAbility feedPlayerAbility;
        BaseFeedPlayerView feedPlayerView;
        WeakReference<VideoItemParams> weakReference2;
        VideoItemParams videoItemParams2;
        InterfaceC1659530tB6 interfaceC1659530tB6;
        FeedPlayerContext feedPlayerContext;
        WeakReference<VideoItemParams> weakReference3;
        VideoItemParams videoItemParams3;
        IFeedPlayerAbility feedPlayerAbility2;
        C1183560gnP c1183560gnP;
        C1178010geS searchPartShowGestureHandleManager;
        MutableLiveData<ShowState> mutableLiveData;
        C0YVY c0yvyLIZ = C0YVZ.LIZ(this.a);
        if (c0yvyLIZ != null) {
            c0yvyLIZ.a.setValue(Boolean.FALSE);
            C1183550gnO c1183550gnO = this.p;
            if (c1183550gnO != null) {
                ((HashSet) c0yvyLIZ.b).add(c1183550gnO);
            }
        }
        this.b = (SearchPartShowLayout) this.a.findViewById(R.id.xdp);
        this.d = C880720Ya3.LIZ(this.a);
        SearchPartShowLayout searchPartShowLayout = this.b;
        if (searchPartShowLayout != null && (searchPartShowGestureHandleManager = searchPartShowLayout.getSearchPartShowGestureHandleManager()) != null && (mutableLiveData = searchPartShowGestureHandleManager.LIZIZ) != null) {
            mutableLiveData.observe(this.a, this.f11516m);
        }
        C881330Yb2 c881330Yb2 = SearchMediaCenter.LJI;
        if (c881330Yb2 != null && (c1183560gnP = this.n) != null) {
            ((ArrayList) c881330Yb2.LIZ).add(new WeakReference(c1183560gnP));
        }
        this.e = new WeakReference<>(((FeedPlayerWrapperV3) C1690690tzM.LIZJ()).getOnUIPlayListener());
        C1163530gH6 c1163530gH6 = this.d;
        if (c1163530gH6 != null && (weakReference3 = c1163530gH6.i) != null && (videoItemParams3 = weakReference3.get()) != null && (feedPlayerAbility2 = videoItemParams3.getFeedPlayerAbility()) != null) {
            surface = feedPlayerAbility2.getSurface();
        } else {
            surface = null;
        }
        this.f = new WeakReference<>(surface);
        this.g = new WeakReference<>(((FeedPlayerWrapperV3) C1690690tzM.LIZJ()).LJZ());
        C1163530gH6 c1163530gH62 = this.d;
        if (c1163530gH62 != null && (weakReference2 = c1163530gH62.i) != null && (videoItemParams2 = weakReference2.get()) != null && (interfaceC1659530tB6 = videoItemParams2.mFeedContext) != null && (feedPlayerContext = interfaceC1659530tB6.feedPlayerContext()) != null) {
            feedPlayerContext.observerForever(this.k);
        }
        C1163530gH6 c1163530gH63 = this.d;
        if (c1163530gH63 != null && (weakReference = c1163530gH63.i) != null && (videoItemParams = weakReference.get()) != null && (feedPlayerAbility = videoItemParams.getFeedPlayerAbility()) != null && (feedPlayerView = feedPlayerAbility.getFeedPlayerView()) != null) {
            feedPlayerView.LIZ(this.l);
        }
        ((MusicPlayHelper) ViewModelProviders.of(this.a).get(MusicPlayHelper.class)).Yk1(this.a, this.q);
        this.i = !((FeedPlayerWrapperV3) C1690690tzM.LIZJ()).isPlaying();
    }
}
