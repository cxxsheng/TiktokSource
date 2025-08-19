package com.ss.android.ugc.aweme.longvideoplus.panel;

import X.AnonymousClass0857;
import X.C094F;
import X.C094H;
import X.C0XIC;
import X.C0XIM;
import X.C1299680joh;
import X.C1688910twU;
import X.C1688920twV;
import X.C1688940twX;
import X.C1690660tzJ;
import X.C1695610u7I;
import X.C1695660u7N;
import X.C1697140u9l;
import X.C20279914Gs;
import X.C20848816bT;
import X.C21629419e5;
import X.C2264931DeC;
import X.C788130Up6;
import X.InterfaceC1121400fB9;
import X.InterfaceC1659530tB6;
import X.InterfaceC1695680u7P;
import X.InterfaceC1697150u9m;
import X.InterfaceC850420XHp;
import Y.AConsumerS120S0100000_33;
import android.content.Context;
import android.os.Bundle;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.ViewModelStoreOwner;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.model.AccountListenerParam;
import com.ss.android.ugc.aweme.account.service.IAccountUserService;
import com.ss.android.ugc.aweme.awemeservice.AwemeCollectEventDispatcherServiceImp;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.awemeservice.api.IAwemeCollectEventDispatcher;
import com.ss.android.ugc.aweme.base.opensourcemodified.android.support.design.widget.ViewPagerBottomSheetBehavior;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.listener.ReplaceResult;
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
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent;
import com.ss.android.ugc.aweme.feed.plato.core.IFeedDataContext;
import com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayContextObserver;
import com.ss.android.ugc.aweme.longvideoplus.abtest.LongVideoAutoPlayNextExp;
import com.ss.android.ugc.aweme.longvideoplus.abtest.LongVideoCollectLandingExp;
import com.ss.android.ugc.aweme.longvideoplus.panel.LvFeedEpisodeComponent;
import com.ss.android.ugc.aweme.longvideoplus.settings.LongVideoAutoPlayNextSetting;
import com.ss.android.ugc.aweme.ml.video.panel.BottomEpisodePanelV2;
import com.ss.android.ugc.aweme.ml.video.panel.LvEpisodeApi;
import com.ss.android.ugc.aweme.ml.video.panel.model.EpisodePanelEnterParams;
import com.ss.android.ugc.aweme.ml.video.panel.viewmodel.LvHolderCacheViewModel;
import com.ss.android.ugc.aweme.player.sdk.model.IResolution;
import com.ss.android.ugc.aweme.player.sdk.model.ManualResolution;
import com.ss.android.ugc.aweme.playlet.mob.MobTracker;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.projectscreen_api.api.ICastInnerService;
import com.ss.android.ugc.aweme.projectscreen_api.api.ICastService;
import com.ss.android.ugc.aweme.projectscreen_api.experiment.CastLongVideoAutoPlayOptExperiment;
import com.ss.android.ugc.aweme.share.viewmodel.DialogShowingManager;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS506S0200000_33;
import kotlin.jvm.internal.ALambdaS917S0100000_33;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes28.dex */
public final class LvFeedEpisodeComponent extends AbsFeedComponent implements ViewModelStoreOwner, InterfaceC1121400fB9, C0XIM, IAccountUserService.IAccountUserChangeListener {
    public final ViewModelStore j;
    public boolean k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public DialogShowingManager f11132m;
    public boolean n;
    public boolean o;
    public Disposable p;
    public final ICastService q;
    public final C094F r;
    public final C1688910twU s;

    @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
    public final /* synthetic */ AccountListenerParam getListenerParam() {
        return IAccountUserService.IAccountUserChangeListener.CC.$default$getListenerParam(this);
    }

    @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
    public final String getListenerTag() {
        return "LvFeedEpisodeComponent";
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, X.C0O4J
    public final String key() {
        return "LvFeedEpisodeComponent";
    }

    @Override // androidx.lifecycle.ViewModelStoreOwner
    public final ViewModelStore getViewModelStore() {
        return this.j;
    }

    @Override // X.C0XIM
    public final void pauseVideo() {
        this.a.feedPlayerContext().LJJIJIL(getCurrentAweme(), false);
    }

    @Override // X.C0XIM
    public final InterfaceC850420XHp getShareModel() {
        return (InterfaceC850420XHp) new ViewModelProvider(this, new ViewModelProvider.NewInstanceFactory()).get(LvHolderCacheViewModel.class);
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onDestroy() {
        C788130Up6.LIZ.getClass();
        C788130Up6.LJIIIIZZ(C0XIM.class, this);
        EventBusWrapper.unregister(this);
        this.j.clear();
        AccountProxyService.userService().removeUserChangeListener(this);
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedComponent, X.InterfaceC2238708j8
    public /* bridge */ /* synthetic */ void onInternalEvent(Object obj) {
        onInternalEvent((C21629419e5) obj);
    }

    @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
    public final void onUserLogin(User user) {
        en(null);
    }

    @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
    public final void onUserLogout(User user) {
        Intrinsics.checkNotNullParameter(user, "user");
        en(null);
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void handleResumeP(C1690660tzJ params) {
        Intrinsics.checkNotNullParameter(params, "params");
        super.handleResumeP(params);
        if (!this.l) {
            C788130Up6 c788130Up6 = C788130Up6.LIZ;
            FragmentActivity fragmentActivityLJJLIIJ = LJJLIIJ();
            c788130Up6.getClass();
            C788130Up6.LIZ(C0XIM.class, this, fragmentActivityLJJLIIJ);
        }
        this.l = false;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v6, types: [X.0twU] */
    public LvFeedEpisodeComponent(final InterfaceC1659530tB6 feedContext) {
        super(feedContext);
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
        this.j = new ViewModelStore();
        this.l = true;
        ICastService.Companion companion = ICastService.LIZ;
        this.q = companion.getInstance();
        this.r = companion.getInstance().getViewModel();
        this.s = new FeedPlayContextObserver() { // from class: X.0twU
            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void onManualResolutionChanged(String str, ManualResolution manualResolution, int i) {
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void onVideoBitrateChanged(String str, IResolution iResolution, int i) {
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayContextObserver
            public final long getFeedPlayerContextFlags() {
                return FeedPlayContextObserver.C0 | FeedPlayContextObserver.F0;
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

            /* JADX WARN: Removed duplicated region for block: B:56:0x00f1  */
            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void ip(com.ss.android.ugc.aweme.feed.model.FeedPlayCompletedParam r7) {
                /*
                    Method dump skipped, instructions count: 253
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1688910twU.ip(com.ss.android.ugc.aweme.feed.model.FeedPlayCompletedParam):void");
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void Pz(FeedPlayProgressParam param) {
                Aweme currentAweme;
                float duration;
                float f;
                float fLJFF;
                Video video;
                Intrinsics.checkNotNullParameter(param, "param");
                FeedPlayContextObserver.DefaultImpls.onPlayProgressChanged(this, param);
                if (!LongVideoAutoPlayNextExp.LIZ() || (currentAweme = this.a.getCurrentAweme()) == null || !currentAweme.isCopyRightLongVideo() || ICastService.LIZ.getInstance().LJIIL(currentAweme.getAid()) || C1695730u7U.LJJIJIL(currentAweme)) {
                    return;
                }
                if (!AnonymousClass1454.LIZIZ.LJIIJJI(currentAweme, feedContext.getFeedParamP().getEventType()) && (video = currentAweme.getVideo()) != null) {
                    duration = video.getDuration();
                    f = 1;
                    fLJFF = param.LJFF();
                } else {
                    duration = feedContext.feedPlayerContext().LJIIJJI().getVideoInfoProvider().getDuration();
                    f = 1;
                    fLJFF = param.LJFF();
                }
                if (duration * (f - (fLJFF / 100)) <= ((C1688920twV) LongVideoAutoPlayNextSetting.LIZIZ.getValue()).LJ() * 1000) {
                    LvFeedEpisodeComponent lvFeedEpisodeComponent = this.a;
                    if (!lvFeedEpisodeComponent.n && !lvFeedEpisodeComponent.getShareModel().tx0(currentAweme)) {
                        LvFeedEpisodeComponent lvFeedEpisodeComponent2 = this.a;
                        lvFeedEpisodeComponent2.n = true;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("preloadNextAwemeList, albumTitle: ");
                        sb.append(C1695730u7U.LJIJ(currentAweme));
                        sb.append(", episodeRank: ");
                        sb.append(C1695730u7U.LJIL(currentAweme));
                        ALog.i("LvFeedEpisodeComponent", StringBuilderCache.release(sb));
                        Disposable disposable = lvFeedEpisodeComponent2.p;
                        if (disposable != null) {
                            disposable.dispose();
                        }
                        lvFeedEpisodeComponent2.p = null;
                        lvFeedEpisodeComponent2.n = true;
                        lvFeedEpisodeComponent2.p = LvEpisodeApi.LIZ().queryAwemeList(C1695730u7U.LJIIZILJ(currentAweme), RangesKt___RangesKt.coerceAtLeast(C1695730u7U.LJIL(currentAweme) - 1, 0), 2, "auto_play_next").subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS120S0100000_33((Function1) new ALambdaS506S0200000_33(lvFeedEpisodeComponent2, currentAweme, 36), 52), new AConsumerS120S0100000_33((Function1) new ALambdaS917S0100000_33(lvFeedEpisodeComponent2, 366), 52));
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
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        LifecycleOwner lifecycleOwnerLIZ = AnonymousClass0857.LIZ(LJJLIIJ(), this.a.getFragmentP());
        C788130Up6 c788130Up6 = C788130Up6.LIZ;
        FragmentActivity fragmentActivityLJJLIIJ = LJJLIIJ();
        c788130Up6.getClass();
        C788130Up6.LIZ(C0XIM.class, this, fragmentActivityLJJLIIJ);
        EventBusWrapper.register(this);
        AwemeCollectEventDispatcherServiceImp.LIZJ().LIZ(this, lifecycleOwnerLIZ);
        AccountProxyService.userService().addUserChangeListener(this);
    }

    @Subscribe
    public final void onVideoEvent(C21629419e5 event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.LIZ == 13) {
            Object obj = event.LIZIZ;
            if (obj instanceof String) {
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.String");
                Aweme awemeById = AwemeService.LJIJI().getAwemeById((String) obj);
                if (awemeById != null) {
                    getShareModel().LLIIIZ(awemeById);
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x004b  */
    @Override // X.C0XIM
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void en(kotlin.jvm.functions.Function0<kotlin.Unit> r5) {
        /*
            r4 = this;
            boolean r0 = r4.k
            if (r0 != 0) goto La
            if (r5 == 0) goto L9
            r5.invoke()
        L9:
            return
        La:
            androidx.lifecycle.ViewModelStore r0 = r4.j
            r0.clear()
            androidx.fragment.app.FragmentActivity r0 = r4.LJJLIIJ()
            androidx.fragment.app.FragmentManager r3 = r0.getSupportFragmentManager()
            java.lang.String r0 = "getSupportFragmentManager(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r3, r0)
            java.lang.String r0 = "LvFeedEpisodeComponent"
            androidx.fragment.app.Fragment r2 = r3.findFragmentByTag(r0)
            boolean r0 = r2 instanceof com.ss.android.ugc.aweme.ml.video.panel.BottomEpisodePanelV2
            if (r0 == 0) goto L4b
            com.ss.android.ugc.aweme.ml.video.panel.BottomEpisodePanelV2 r2 = (com.ss.android.ugc.aweme.ml.video.panel.BottomEpisodePanelV2) r2
            boolean r0 = r2.isAdded()
            if (r0 == 0) goto L4b
            boolean r0 = r2.isVisible()
            if (r0 == 0) goto L42
            kotlin.jvm.internal.ALambdaS864S0100000_33 r1 = new kotlin.jvm.internal.ALambdaS864S0100000_33
            r0 = 519(0x207, float:7.27E-43)
            r1.<init>(r5, r0)
            r2.zV(r1, r3)
        L3e:
            r0 = 0
            r4.k = r0
            return
        L42:
            X.C850490XHw.LJIIJJI(r3, r2)
            if (r5 == 0) goto L3e
            r5.invoke()
            goto L3e
        L4b:
            if (r5 == 0) goto L3e
            r5.invoke()
            goto L3e
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.longvideoplus.panel.LvFeedEpisodeComponent.en(kotlin.jvm.functions.Function0):void");
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onPageSelected(int i) {
        DialogShowingManager companion;
        super.onPageSelected(i);
        en(null);
        if (LongVideoAutoPlayNextExp.LIZ()) {
            if (this.o) {
                this.a.feedPlayerContext().removeObserverForever(this.s);
                this.o = false;
            }
            if (this.f11132m == null) {
                Context context = getContext();
                if (context != null) {
                    companion = DialogShowingManager.Companion.getInstance(context);
                } else {
                    companion = null;
                }
                this.f11132m = companion;
            }
            if (LongVideoAutoPlayNextExp.LIZ()) {
                Disposable disposable = this.p;
                if (disposable != null) {
                    disposable.dispose();
                }
                this.p = null;
                this.n = false;
            }
            Aweme currentAweme = getCurrentAweme();
            if (currentAweme != null && currentAweme.isCopyRightLongVideo()) {
                this.a.feedPlayerContext().observerForever(this.s);
                this.o = true;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x00c1  */
    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onInternalEvent(X.C21629419e5 r8) {
        /*
            r7 = this;
            super.onInternalEvent(r8)
            boolean r0 = r8 instanceof X.C1299680joh
            if (r0 == 0) goto L61
            r5 = 1
            r7.k = r5
            X.0joh r8 = (X.C1299680joh) r8
            androidx.fragment.app.FragmentActivity r0 = r7.LJJLIIJ()
            androidx.fragment.app.FragmentManager r1 = r0.getSupportFragmentManager()
            java.lang.String r2 = "getSupportFragmentManager(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r2)
            java.lang.String r0 = "LvFeedEpisodeComponent"
            androidx.fragment.app.Fragment r4 = r1.findFragmentByTag(r0)
            boolean r0 = r4 instanceof com.ss.android.ugc.aweme.ml.video.panel.BottomEpisodePanelV2
            r3 = 0
            if (r0 == 0) goto Lc1
            com.ss.android.ugc.aweme.ml.video.panel.BottomEpisodePanelV2 r4 = (com.ss.android.ugc.aweme.ml.video.panel.BottomEpisodePanelV2) r4
            boolean r0 = r4.isAdded()
            if (r0 == 0) goto Lc1
            com.ss.android.ugc.aweme.ml.video.panel.model.EpisodePanelEnterParams r0 = r8.LJJIJIL
            if (r0 == 0) goto Lbe
            java.lang.String r0 = r0.b
        L32:
            boolean r0 = r4.vV(r0)
            if (r0 != 0) goto L40
            com.ss.android.ugc.aweme.ml.video.panel.model.EpisodePanelEnterParams r0 = r8.LJJIJIL
            if (r0 == 0) goto L64
            boolean r0 = r0.g
            if (r0 != r5) goto L64
        L40:
            X.C850490XHw.LJIIJJI(r1, r4)
            LJJZ(r7, r8)
        L46:
            com.ss.android.ugc.aweme.ml.video.panel.model.EpisodePanelEnterParams r0 = r8.LJJIJIL
            if (r0 == 0) goto L61
            java.util.Map<java.lang.String, java.lang.String> r2 = r0.f
            if (r2 == 0) goto L61
            com.ss.android.ugc.aweme.feed.model.VideoItemParams r0 = r8.LJJIJL
            if (r0 == 0) goto L62
            java.lang.String r1 = r0.getEventType()
        L56:
            com.ss.android.ugc.aweme.feed.model.VideoItemParams r0 = r8.LJJIJL
            if (r0 == 0) goto L5e
            com.ss.android.ugc.aweme.feed.model.Aweme r3 = r0.getAweme()
        L5e:
            X.C1689120twp.LJI(r3, r1, r2)
        L61:
            return
        L62:
            r1 = r3
            goto L56
        L64:
            androidx.fragment.app.FragmentActivity r0 = r7.LJJLIIJ()
            androidx.fragment.app.FragmentManager r1 = r0.getSupportFragmentManager()
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r2)
            com.ss.android.ugc.aweme.ml.video.panel.model.EpisodePanelEnterParams r0 = r8.LJJIJIL
            com.ss.android.ugc.aweme.feed.model.VideoItemParams r6 = r8.LJJIJL
            r4.k = r6
            if (r0 == 0) goto L7a
            r4.wV(r0)
        L7a:
            boolean r0 = X.C850490XHw.LJ(r4)
            if (r0 == 0) goto L98
            androidx.fragment.app.FragmentTransaction r2 = r1.beginTransaction()
            java.lang.String r0 = "beginTransaction(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r0)
            r1 = 2130772469(0x7f0101f5, float:1.7148057E38)
            r0 = 2130772468(0x7f0101f4, float:1.7148055E38)
            r2.setCustomAnimations(r1, r0)
            r2.show(r4)
            r2.commitAllowingStateLoss()
        L98:
            X.0twX r0 = r4.h
            if (r0 == 0) goto La3
            android.animation.ValueAnimator r0 = r0.g
            if (r0 == 0) goto La3
            r0.cancel()
        La3:
            X.0twX r0 = new X.0twX
            r0.<init>(r6, r4)
            r4.h = r0
            r0.LIZJ(r3, r5)
            com.ss.android.ugc.aweme.base.opensourcemodified.android.support.design.widget.ViewPagerBottomSheetBehavior<androidx.constraintlayout.widget.ConstraintLayout> r1 = r4.j
            if (r1 == 0) goto Lb5
            r0 = 4
            r1.setState(r0)
        Lb5:
            long r0 = java.lang.System.currentTimeMillis()
            r4.c = r0
            r4.d = r5
            goto L46
        Lbe:
            r0 = r3
            goto L32
        Lc1:
            LJJZ(r7, r8)
            goto L46
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.longvideoplus.panel.LvFeedEpisodeComponent.onInternalEvent(X.19e5):void");
    }

    @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
    public final void onUserInfoUpdate(User user, User newUser) {
        Intrinsics.checkNotNullParameter(newUser, "newUser");
        en(null);
    }

    @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
    public final void onUserSwitched(User oldUser, User newUser) {
        Intrinsics.checkNotNullParameter(oldUser, "oldUser");
        Intrinsics.checkNotNullParameter(newUser, "newUser");
        en(null);
    }

    public static final void LJJZ(LvFeedEpisodeComponent lvFeedEpisodeComponent, C1299680joh c1299680joh) {
        BottomEpisodePanelV2 bottomEpisodePanelV2 = new BottomEpisodePanelV2();
        EpisodePanelEnterParams episodePanelEnterParams = c1299680joh.LJJIJIL;
        VideoItemParams videoItemParams = c1299680joh.LJJIJL;
        if (videoItemParams != null && episodePanelEnterParams != null) {
            Bundle bundle = new Bundle();
            bundle.putParcelable("enter_params", episodePanelEnterParams);
            bottomEpisodePanelV2.setArguments(bundle);
            bottomEpisodePanelV2.h = new C1688940twX(videoItemParams, bottomEpisodePanelV2);
        }
        FragmentManager supportFragmentManager = lvFeedEpisodeComponent.LJJLIIJ().getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
        if (!bottomEpisodePanelV2.isAdded()) {
            FragmentTransaction fragmentTransactionBeginTransaction = supportFragmentManager.beginTransaction();
            Intrinsics.checkNotNullExpressionValue(fragmentTransactionBeginTransaction, "beginTransaction(...)");
            fragmentTransactionBeginTransaction.setCustomAnimations(R.anim.__res_0x7f0101f5, R.anim.__res_0x7f0101f4);
            fragmentTransactionBeginTransaction.add(android.R.id.content, bottomEpisodePanelV2, "LvFeedEpisodeComponent");
            fragmentTransactionBeginTransaction.commitAllowingStateLoss();
        }
        C1688940twX c1688940twX = bottomEpisodePanelV2.h;
        if (c1688940twX != null) {
            c1688940twX.LIZJ(null, true);
        }
        ViewPagerBottomSheetBehavior<ConstraintLayout> viewPagerBottomSheetBehavior = bottomEpisodePanelV2.j;
        if (viewPagerBottomSheetBehavior != null) {
            viewPagerBottomSheetBehavior.setState(4);
        }
        bottomEpisodePanelV2.c = System.currentTimeMillis();
        bottomEpisodePanelV2.d = true;
    }

    @Override // X.C0XIM
    public final void rt0(Aweme aweme, String playVideoMethod) {
        C094H c094hLJIIIIZZ;
        C20848816bT c20848816bTLIZ;
        C094F c094f;
        C2264931DeC c2264931DeCLJIJJ;
        C2264931DeC c2264931DeCLIZJ;
        String aid;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(playVideoMethod, "playVideoMethod");
        String aid2 = null;
        if (LongVideoAutoPlayNextExp.LIZ()) {
            Disposable disposable = this.p;
            if (disposable != null) {
                disposable.dispose();
            }
            this.p = null;
            this.n = false;
        }
        IFeedDataContext iFeedDataContextFeedDataContext = this.a.feedDataContext();
        Aweme item = iFeedDataContextFeedDataContext.getItem(LJJLIL());
        InterfaceC1697150u9m interfaceC1697150u9mLJIIIIZZ = C1697140u9l.LJIIIIZZ(getEventType());
        if (interfaceC1697150u9mLJIIIIZZ != null && interfaceC1697150u9mLJIIIIZZ.LJIILLIIL()) {
            if (item == null || ((aid = item.getLongVideoFromGroupId()) == null && (aid = item.getAid()) == null)) {
                aid = aweme.getAid();
            }
            aweme.setLongVideoFromGroupId(aid);
            List<InterfaceC1695680u7P> list = C1695660u7N.LIZ;
            C1695660u7N.LIZIZ(getEventType(), new C1695610u7I(item, null), new C1695610u7I(aweme, null));
        }
        if (CastLongVideoAutoPlayOptExperiment.LIZ()) {
            C094F c094f2 = this.r;
            if (c094f2 != null && (c2264931DeCLIZJ = c094f2.LIZJ()) != null) {
                c2264931DeCLIZJ.setValue(Boolean.TRUE);
            }
            ICastService iCastService = this.q;
            Aweme currentAweme = getCurrentAweme();
            if (currentAweme != null) {
                aid2 = currentAweme.getAid();
            }
            if (iCastService.LJIIL(aid2) && (c094f = this.r) != null && (c2264931DeCLJIJJ = c094f.LJIJJ()) != null) {
                c2264931DeCLJIJJ.setValue(Boolean.TRUE);
            }
        }
        ICastInnerService.Companion companion = ICastInnerService.LIZ;
        if (companion.getInstance().LJII() && (c094hLJIIIIZZ = companion.getInstance().LJIIIIZZ()) != null && (c20848816bTLIZ = c094hLJIIIIZZ.LIZ()) != null) {
            c20848816bTLIZ.setValue(Boolean.TRUE);
        }
        ReplaceResult replaceResultLJIILJJIL = iFeedDataContextFeedDataContext.LJIILJJIL("long_video", aweme, LJJLIL());
        if (replaceResultLJIILJJIL != null && replaceResultLJIILJJIL.LIZ == 0) {
            C20279914Gs.LJII(LJJLIIJ());
        } else if (!iFeedDataContextFeedDataContext.LJFF("lv_feed_episode", aweme, LJJLIL())) {
            return;
        }
        aweme.setPlaySlideMethod(playVideoMethod);
        MobTracker mobTracker = MobTracker.INSTANCE;
        String eventType = getEventType();
        mobTracker.getClass();
        MobTracker.LIZJ(eventType, "play_video_method", playVideoMethod);
        IFeedViewHolder currentViewHolderP = this.a.getCurrentViewHolderP();
        if (currentViewHolderP != null) {
            currentViewHolderP.onViewHolderDataChanged();
        }
        IFeedViewHolder currentViewHolderP2 = this.a.getCurrentViewHolderP();
        if (currentViewHolderP2 != null) {
            currentViewHolderP2.onViewHolderSelected(LJJLIL());
        }
        if (!((C1688920twV) LongVideoAutoPlayNextSetting.LIZIZ.getValue()).LIZLLL()) {
            EventBusWrapper.postUseMainThread(new C0XIC(item, aweme));
        }
    }

    @Override // X.InterfaceC1121400fB9
    public final void po(IAwemeCollectEventDispatcher.CollectEventReason collectEventReason, Aweme aweme, boolean z) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        getShareModel().LLIIIZ(aweme);
        if (((Boolean) LongVideoCollectLandingExp.LIZ.getValue()).booleanValue()) {
            en(null);
        }
    }
}
