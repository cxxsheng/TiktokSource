package com.ss.android.ugc.aweme.dislike.presenter;

import X.C0XNL;
import X.C1025120cfr;
import X.C1035290cwG;
import X.C1397350mME;
import X.C14HE;
import X.C2317508vq;
import X.C2322608wf;
import X.C2322708wg;
import X.C818150VwQ;
import X.C920003bv;
import X.C948703gY;
import X.InterfaceC1659530tB6;
import X.InterpolatorC836940Wld;
import Y.AConsumerS92S0100000_4;
import Y.AObserverS211S0300000_1;
import Y.AObserverS235S0100000_1;
import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.dislike.api.FeedDislikeApi;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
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
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayContextObserver;
import com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayerContext;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import com.ss.android.ugc.aweme.player.sdk.model.IResolution;
import com.ss.android.ugc.aweme.player.sdk.model.ManualResolution;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS342S0000000_44;
import kotlin.jvm.internal.AFLambdaS356S0000000_4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import t.TimonTransmit;

/* loaded from: classes12.dex */
public final class FeedDislikeRevocablePresenter extends C818150VwQ {
    public boolean a;
    public Aweme b;
    public final C1397350mME c = new FeedPlayContextObserver() { // from class: X.0mME
        @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
        public final void onManualResolutionChanged(String str, ManualResolution manualResolution, int i) {
        }

        @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
        public final void onVideoBitrateChanged(String str, IResolution iResolution, int i) {
        }

        @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayContextObserver
        public final long getFeedPlayerContextFlags() {
            return FeedPlayContextObserver.F0;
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
        public final void ip(FeedPlayCompletedParam param) {
            Intrinsics.checkNotNullParameter(param, "param");
            FeedPlayContextObserver.DefaultImpls.onPlayCompleted(this, param);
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
    public final Lazy d = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) AFLambdaS342S0000000_44.get$arr$(356));

    @Override // X.C818150VwQ
    public final void unBindSafe() {
        super.unBindSafe();
        U(false);
    }

    public final C2322608wf V() {
        Fragment fragment;
        VideoItemParams videoItemParams = this.videoItemParams;
        if (videoItemParams == null || (fragment = videoItemParams.fragment) == null || !fragment.isAdded()) {
            return null;
        }
        return (C2322608wf) ViewModelProviders.of(fragment).get(C2322608wf.class);
    }

    public final void W() {
        String aid;
        EventMapBuilder eventMapBuilder = new EventMapBuilder();
        eventMapBuilder.appendParam("enter_from", this.videoItemParams.getEventType());
        Aweme aweme = this.videoItemParams.getAweme();
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        eventMapBuilder.appendParam("group_id", aid);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("dislike_cancel_show", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.dislike.presenter.FeedDislikeRevocablePresenter", "com.ss.android.ugc.aweme.dislike.presenter.FeedDislikeRevocablePresenter", "mobDislikeRevocableShow", "()V", "0");
    }

    @Override // X.C818150VwQ
    public final void onBindSafe(QModel qModel) {
        HashMap<Aweme, Aweme> map;
        Aweme awemeLJJJJI;
        super.onBindSafe(qModel);
        this.a = false;
        C2322608wf c2322608wfV = V();
        if (c2322608wfV != null && (map = c2322608wfV.b) != null) {
            VideoItemParams videoItemParams = this.videoItemParams;
            if (videoItemParams != null) {
                awemeLJJJJI = videoItemParams.LJJJJI();
            } else {
                awemeLJJJJI = null;
            }
            if (map.containsKey(awemeLJJJJI)) {
                T(false);
                return;
            }
        }
        U(false);
    }

    @Override // X.C818150VwQ
    public final void observeVM(Fragment fragment) {
        FeedPlayerContext feedPlayerContext;
        super.observeVM(fragment);
        InterfaceC1659530tB6 interfaceC1659530tB6 = this.videoItemParams.mFeedContext;
        if (interfaceC1659530tB6 != null && (feedPlayerContext = interfaceC1659530tB6.feedPlayerContext()) != null) {
            C1025120cfr feedItemFragment = this.videoItemParams.feedItemFragment;
            Intrinsics.checkNotNullExpressionValue(feedItemFragment, "feedItemFragment");
            feedPlayerContext.observer(feedItemFragment, this.c);
        }
        if (fragment != null) {
            FeedItemFragmentVM feedItemFragmentVM = (FeedItemFragmentVM) getQContext().vmOfFragment(FeedItemFragmentVM.class, fragment);
            feedItemFragmentVM.Z5.observe(fragment, new AObserverS211S0300000_1(this, feedItemFragmentVM, fragment, 1));
            feedItemFragmentVM.a6.observe(fragment, new AObserverS235S0100000_1(this, 7));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [T, android.view.View] */
    /* JADX WARN: Type inference failed for: r1v14, types: [T, android.view.View, java.lang.Object] */
    public final void T(boolean z) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        ?? Com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.emq);
        if (Com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == 0) {
            return;
        }
        objectRef.element = Com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        if (Com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById instanceof ViewStub) {
            ?? Inflate = ((ViewStub) Com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById).inflate();
            Intrinsics.checkNotNullExpressionValue(Inflate, "inflate(...)");
            objectRef.element = Inflate;
        }
        if (z && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.emq)) != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setAlpha(0.0f);
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(0);
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "alpha", 0.0f, 1.0f);
            objectAnimatorOfFloat.setInterpolator(new InterpolatorC836940Wld(0.46f, 0.0f, 0.18f, 1.0f));
            objectAnimatorOfFloat.setDuration(260L);
            objectAnimatorOfFloat.start();
        }
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById((View) objectRef.element, R.id.igv);
        if (textView != null) {
            textView.setText("已表示不感兴趣，将减少此类视频推荐");
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById((View) objectRef.element, R.id.igu);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
            int i = C14HE.LJIIL;
            if (!C920003bv.LIZ.LJIIIIZZ) {
                ViewGroup.LayoutParams layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.getLayoutParams();
                if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                    marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                    if (marginLayoutParams != null) {
                        marginLayoutParams.bottomMargin = (int) UIUtils.dip2Px(getQContext().context(), 106.0f);
                    }
                } else {
                    marginLayoutParams = null;
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, marginLayoutParams);
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, new View.OnClickListener() { // from class: com.ss.android.ugc.aweme.dislike.presenter.FeedDislikeRevocablePresenter$enterDislikeMode$2
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ViewEventTracker.onViewClick(view);
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        LIZ(this, view);
                    } else {
                        OperateMonitor.onClick(view, FeedDislikeRevocablePresenter$enterDislikeMode$2.class.getName());
                        LIZ(this, view);
                    }
                }

                @DebugMetadata(c = "com.ss.android.ugc.aweme.dislike.presenter.FeedDislikeRevocablePresenter$enterDislikeMode$2$3", f = "FeedDislikeRevocablePresenter.kt", i = {}, l = {135}, m = "invokeSuspend", n = {}, s = {})
                /* renamed from: com.ss.android.ugc.aweme.dislike.presenter.FeedDislikeRevocablePresenter$enterDislikeMode$2$3, reason: invalid class name */
                public static final class AnonymousClass3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                    public int label;
                    public final /* synthetic */ FeedDislikeRevocablePresenter this$0;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public AnonymousClass3(FeedDislikeRevocablePresenter feedDislikeRevocablePresenter, Continuation<? super AnonymousClass3> continuation) {
                        super(2, continuation);
                        this.this$0 = feedDislikeRevocablePresenter;
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                        return new AnonymousClass3(this.this$0, continuation);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        int i = this.label;
                        if (i != 0) {
                            if (i == 1) {
                                ResultKt.throwOnFailure(obj);
                            } else {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                        } else {
                            ResultKt.throwOnFailure(obj);
                            FeedDislikeRevocablePresenter feedDislikeRevocablePresenter = this.this$0;
                            feedDislikeRevocablePresenter.getClass();
                            Flow flowM3542catch = FlowKt.m3542catch(FlowKt.flow(new FeedDislikeRevocablePresenter$executeApiCall$1(feedDislikeRevocablePresenter, null)), new FeedDislikeRevocablePresenter$executeApiCall$2(null));
                            FlowCollector flowCollector = C2317508vq.a;
                            this.label = 1;
                            if (flowM3542catch.collect(flowCollector, this) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                        }
                        return Unit.INSTANCE;
                    }
                }

                public static void LIZ(FeedDislikeRevocablePresenter$enterDislikeMode$2 feedDislikeRevocablePresenter$enterDislikeMode$2, View view) {
                    String aid;
                    String authorUid;
                    String strLIZ;
                    String logExtra;
                    Long creativeId;
                    User author;
                    HashMap<Aweme, Aweme> map;
                    String simpleName = null;
                    if (!NoDoubleClickUtils.isDoubleClick(objectRef.element)) {
                        Aweme awemeLJJJJI = this.videoItemParams.LJJJJI();
                        C2322608wf c2322608wfV = this.V();
                        if (c2322608wfV != null && (map = c2322608wfV.b) != null) {
                            map.remove(awemeLJJJJI);
                        }
                        this.U(true);
                        EventMapBuilder eventMapBuilder = new EventMapBuilder();
                        eventMapBuilder.appendParam("enter_from", this.videoItemParams.getEventType());
                        if (awemeLJJJJI != null) {
                            aid = awemeLJJJJI.getAid();
                        } else {
                            aid = null;
                        }
                        eventMapBuilder.appendParam("group_id", aid);
                        if (awemeLJJJJI != null) {
                            authorUid = awemeLJJJJI.getAuthorUid();
                        } else {
                            authorUid = null;
                        }
                        eventMapBuilder.appendParam("author_id", authorUid);
                        if (awemeLJJJJI != null && (author = awemeLJJJJI.getAuthor()) != null) {
                            strLIZ = C1035290cwG.LIZ(author);
                        } else {
                            strLIZ = null;
                        }
                        eventMapBuilder.appendParam("relation_tag", strLIZ);
                        TrackerAttributionWrapper.mobClickHelperOnEventV3("dislike_cancel_click", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.dislike.presenter.FeedDislikeRevocablePresenter", "com.ss.android.ugc.aweme.dislike.presenter.FeedDislikeRevocablePresenter$enterDislikeMode$2", "com_ss_android_ugc_aweme_dislike_presenter_FeedDislikeRevocablePresenter$enterDislikeMode$2__onClick$___twin___", "(Landroid/view/View;)V", "0");
                        if (awemeLJJJJI.isAd() && AwemeRawAdExtensions.LIZIZ(awemeLJJJJI) != null && C2322708wg.LIZ != 0) {
                            HashMap<String, String> map2 = new HashMap<>();
                            AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(awemeLJJJJI);
                            if (awemeRawAdLIZIZ == null || (logExtra = awemeRawAdLIZIZ.getLogExtra()) == null) {
                                logExtra = "";
                            }
                            map2.put("log_extra", logExtra);
                            AwemeRawAd awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(awemeLJJJJI);
                            if (awemeRawAdLIZIZ2 != null) {
                                creativeId = awemeRawAdLIZIZ2.getCreativeId();
                            } else {
                                creativeId = null;
                            }
                            map2.put("creative_id", String.valueOf(creativeId));
                            FeedDislikeApi.LIZ.getClass();
                            FeedDislikeApi.Companion.LIZJ.getValue().adDislikeAwemeCancel(map2).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS92S0100000_4((Function1) AFLambdaS356S0000000_4.get$arr$(239), 13), new AConsumerS92S0100000_4((Function1) AFLambdaS356S0000000_4.get$arr$(ReportExperiment.MASK_REPORT), 13));
                        } else {
                            BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()), null, null, new AnonymousClass3(this, null), 3, null);
                        }
                    }
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ2 = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",2,");
                            sb.append(feedDislikeRevocablePresenter$enterDislikeMode$2.toString());
                            sb.append(',');
                            if (view != null) {
                                simpleName = view.getClass().getSimpleName();
                            }
                            sb.append(simpleName);
                            sb.append(',');
                            sb.append(strLIZ2);
                            C0XNL.LIZJ.LIZ(sb.toString());
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.dis1.pre.FeedDislikeRevocablePresenter$enterDislikeMode$2", "com_ss_android_ugc_aweme_dislike_presenter_FeedDislikeRevocablePresenter$enterDislikeMode$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
        }
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener((View) objectRef.element, new View.OnTouchListener() { // from class: X.03gZ
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return true;
            }
        });
        VideoItemParams videoItemParams = this.videoItemParams;
        videoItemParams.isRevoicableDislike = true;
        IFeedViewHolder currentViewHolderP = videoItemParams.mFeedContext.getCurrentViewHolderP();
        if (currentViewHolderP != null) {
            currentViewHolderP.openCleanMode(true);
        }
        Aweme aweme = this.videoItemParams.getAweme();
        Intrinsics.checkNotNullExpressionValue(aweme, "getAweme(...)");
        EventBusWrapper.post(new C948703gY(aweme, true));
        ((View) objectRef.element).setVisibility(0);
    }

    public final void U(boolean z) {
        if (z) {
            final View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.emq);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setAlpha(1.0f);
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(0);
                ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "alpha", 1.0f, 0.0f);
                objectAnimatorOfFloat.setInterpolator(new InterpolatorC836940Wld(0.3f, 0.0f, 0.9f, 0.6f));
                objectAnimatorOfFloat.setDuration(160L);
                objectAnimatorOfFloat.start();
                Intrinsics.checkNotNull(objectAnimatorOfFloat);
                TimonTransmit.android_animation_Animator_addListener(objectAnimatorOfFloat, new Animator.AnimatorListener() { // from class: X.03co
                    public DelegateAnimatorListener _d_p;

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationCancel(Animator animator) {
                        Intrinsics.checkNotNullParameter(animator, "animator");
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationRepeat(Animator animator) {
                        Intrinsics.checkNotNullParameter(animator, "animator");
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationStart(Animator animator) {
                        Intrinsics.checkNotNullParameter(animator, "animator");
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator animator) {
                        Intrinsics.checkNotNullParameter(animator, "animator");
                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(8);
                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setAlpha(1.0f);
                    }
                });
            }
        } else {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.emq);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setVisibility(8);
            }
        }
        VideoItemParams videoItemParams = this.videoItemParams;
        if (videoItemParams.isRevoicableDislike) {
            videoItemParams.isRevoicableDislike = false;
            Aweme aweme = videoItemParams.getAweme();
            Intrinsics.checkNotNullExpressionValue(aweme, "getAweme(...)");
            EventBusWrapper.post(new C948703gY(aweme, false));
            IFeedViewHolder currentViewHolderP = this.videoItemParams.mFeedContext.getCurrentViewHolderP();
            if (currentViewHolderP != null) {
                currentViewHolderP.openCleanMode(false);
            }
        }
    }
}
