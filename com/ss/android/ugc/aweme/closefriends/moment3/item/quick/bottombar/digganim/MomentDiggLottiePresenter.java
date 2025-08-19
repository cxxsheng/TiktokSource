package com.ss.android.ugc.aweme.closefriends.moment3.item.quick.bottombar.digganim;

import X.C1025120cfr;
import X.C114G;
import X.C1354510lF8;
import X.C1401650mTA;
import X.C1401780mTN;
import X.C1401840mTT;
import X.C1401870mTW;
import X.C508080JpT;
import X.C983003m5;
import X.InterfaceC1402090mTs;
import android.animation.Animator;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelProviders;
import androidx.lifecycle.viewmodel.CreationExtras;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.airbnb.lottie.LottieComposition;
import com.airbnb.lottie.LottieCompositionFactory;
import com.airbnb.lottie.LottieListener;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.closefriends.moment3.base.MomentSyncPresenter;
import com.ss.android.ugc.aweme.closefriends.moment3.item.quick.bottombar.digganim.MomentDiggLottiePresenter;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData;
import com.ss.android.ugc.aweme.utils.GeckoUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import java.io.File;
import java.io.FileInputStream;
import kotlin.jvm.internal.ALambdaS913S0100000_29;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes24.dex */
public final class MomentDiggLottiePresenter extends MomentSyncPresenter {
    public final String n;
    public InterfaceC1402090mTs o;
    public C1401840mTT p;
    public LottieAnimationView q;

    @Override // com.ss.android.ugc.aweme.closefriends.moment3.base.MomentSyncPresenter
    public final boolean V() {
        return true;
    }

    public MomentDiggLottiePresenter() {
        super(0);
        this.n = "MomentDiggLottiePresenter";
    }

    public final void Z() {
        LottieAnimationView lottieAnimationView = this.q;
        if (lottieAnimationView != null) {
            lottieAnimationView.cancelAnimation();
        }
        LottieAnimationView lottieAnimationView2 = this.q;
        if (lottieAnimationView2 != null) {
            lottieAnimationView2.setVisibility(8);
        }
    }

    @Override // com.ss.android.ugc.aweme.closefriends.moment3.base.MomentSyncPresenter
    public final void unBind() {
        QArchLiveData<Boolean> qArchLiveData;
        C1401840mTT c1401840mTT;
        Z();
        C1401650mTA c1401650mTA = this.a.LIZIZ;
        if (c1401650mTA != null && (qArchLiveData = c1401650mTA.a) != null && Intrinsics.areEqual(qArchLiveData.getValue(), Boolean.TRUE) && (c1401840mTT = this.p) != null) {
            c1401840mTT.Yk1(this.l);
        }
    }

    public final void a0() {
        QArchLiveData<Boolean> qArchLiveData;
        C983003m5<Boolean> c983003m5;
        View view = this.f;
        if (view != null && view.getVisibility() == 0) {
            C1401650mTA c1401650mTA = this.a.LIZIZ;
            if (c1401650mTA != null && (qArchLiveData = c1401650mTA.a) != null && Intrinsics.areEqual(qArchLiveData.getValue(), Boolean.TRUE)) {
                C1401840mTT c1401840mTT = this.p;
                if (c1401840mTT != null && (c983003m5 = c1401840mTT.c) != null && Intrinsics.areEqual(c983003m5.getValue(), Boolean.TRUE)) {
                    LottieAnimationView lottieAnimationView = this.q;
                    if (lottieAnimationView != null && lottieAnimationView.isAnimating()) {
                        return;
                    }
                    if (!GeckoUtils.checkIsExists("moment_visitor_digg")) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("isResourcePrepared false, channel not exists: channel: ");
                        sb.append("moment_visitor_digg");
                        ALog.e("social_gecko", StringBuilderCache.release(sb));
                    } else {
                        String strLIZ = C1401870mTW.LIZ();
                        boolean zExists = new File(strLIZ).exists();
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("isResourcePrepared ");
                        sb2.append(zExists);
                        sb2.append(", filePath: ");
                        sb2.append(strLIZ);
                        ALog.e("social_gecko", StringBuilderCache.release(sb2));
                        if (zExists) {
                            try {
                                LottieCompositionFactory.fromJsonInputStream(new FileInputStream(new File(C1401870mTW.LIZ())), this.n).addListener(new LottieListener() { // from class: X.0mTV
                                    @Override // com.airbnb.lottie.LottieListener
                                    public final void onResult(Object obj) {
                                        LottieComposition result = (LottieComposition) obj;
                                        Intrinsics.checkNotNullParameter(result, "result");
                                        final MomentDiggLottiePresenter momentDiggLottiePresenter = this.LIZ;
                                        LottieAnimationView lottieAnimationView2 = momentDiggLottiePresenter.q;
                                        if (lottieAnimationView2 != null) {
                                            lottieAnimationView2.setComposition(result);
                                            lottieAnimationView2.cancelAnimation();
                                            LottieAnimationView lottieAnimationView3 = momentDiggLottiePresenter.q;
                                            if (lottieAnimationView3 != null) {
                                                lottieAnimationView3.setVisibility(0);
                                            }
                                            lottieAnimationView2.addAnimatorListener(new Animator.AnimatorListener() { // from class: X.0mTX
                                                public DelegateAnimatorListener _d_p;

                                                @Override // android.animation.Animator.AnimatorListener
                                                public final void onAnimationRepeat(Animator animation) {
                                                    Intrinsics.checkNotNullParameter(animation, "animation");
                                                }

                                                @Override // android.animation.Animator.AnimatorListener
                                                public final void onAnimationStart(Animator animation) {
                                                    Intrinsics.checkNotNullParameter(animation, "animation");
                                                }

                                                @Override // android.animation.Animator.AnimatorListener
                                                public final void onAnimationCancel(Animator animation) {
                                                    Intrinsics.checkNotNullParameter(animation, "animation");
                                                    LottieAnimationView lottieAnimationView4 = momentDiggLottiePresenter.q;
                                                    if (lottieAnimationView4 != null) {
                                                        lottieAnimationView4.setVisibility(8);
                                                    }
                                                }

                                                @Override // android.animation.Animator.AnimatorListener
                                                public final void onAnimationEnd(Animator animation) {
                                                    Intrinsics.checkNotNullParameter(animation, "animation");
                                                    LottieAnimationView lottieAnimationView4 = momentDiggLottiePresenter.q;
                                                    if (lottieAnimationView4 != null) {
                                                        lottieAnimationView4.setVisibility(8);
                                                    }
                                                }
                                            });
                                            lottieAnimationView2.playAnimation();
                                        }
                                    }
                                });
                                return;
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.clo.mom1.it.q.bo.dig21.mom32", "dolotani", "java/lang/Exception", ProfileManager.VERSION);
                                return;
                            }
                        }
                    }
                    Z();
                    return;
                }
                Z();
                return;
            }
            Z();
        }
    }

    @Override // com.ss.android.ugc.aweme.closefriends.moment3.base.MomentSyncPresenter
    public final void initView(View rootView) {
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        this.q = (LottieAnimationView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id._4mr_res_0x7f0ac6aa);
    }

    @Subscribe
    public final void onMomentBrowseDialogEvent(C1401780mTN event) {
        C1401840mTT c1401840mTT;
        Intrinsics.checkNotNullParameter(event, "event");
        if (!event.LIZ && event.LIZIZ != null && (c1401840mTT = this.p) != null) {
            c1401840mTT.Yk1(this.l);
        }
    }

    @Override // com.ss.android.ugc.aweme.closefriends.moment3.base.MomentSyncPresenter
    public final void T(VideoItemParams videoItemParams) {
        InterfaceC1402090mTs interfaceC1402090mTsLJ;
        C1401840mTT c1401840mTT;
        FragmentActivity activity;
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        super.T(videoItemParams);
        Fragment fragment = videoItemParams.fragment;
        if (fragment != null && (activity = fragment.getActivity()) != null) {
            interfaceC1402090mTsLJ = C114G.LIZIZ.LJ(activity);
        } else {
            interfaceC1402090mTsLJ = null;
        }
        this.o = interfaceC1402090mTsLJ;
        final C1025120cfr c1025120cfr = videoItemParams.feedItemFragment;
        if (c1025120cfr != null) {
            if (c1025120cfr.isAdded() && !c1025120cfr.isDetached()) {
                c1401840mTT = (C1401840mTT) ViewModelProviders.of(c1025120cfr, new ViewModelProvider.Factory() { // from class: X.0mTU
                    @Override // androidx.lifecycle.ViewModelProvider.Factory
                    public final /* synthetic */ ViewModel create(Class cls, CreationExtras creationExtras) {
                        return ViewModelProvider.Factory.CC.$default$create(this, cls, creationExtras);
                    }

                    @Override // androidx.lifecycle.ViewModelProvider.Factory
                    public final /* synthetic */ ViewModel create(KClass kClass, CreationExtras creationExtras) {
                        return ViewModelProvider.Factory.CC.$default$create(this, kClass, creationExtras);
                    }

                    @Override // androidx.lifecycle.ViewModelProvider.Factory
                    public final <T extends ViewModel> T create(Class<T> modelClass) {
                        Intrinsics.checkNotNullParameter(modelClass, "modelClass");
                        FragmentActivity activity2 = c1025120cfr.getActivity();
                        if (activity2 != null && (!activity2.isDestroyed())) {
                            return new C1401840mTT(C114G.LIZIZ.LJ(activity2), C1401830mTS.LIZ(activity2));
                        }
                        C1401840mTT c1401840mTT2 = new C1401840mTT(null, null);
                        Intrinsics.checkNotNull(c1401840mTT2, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.closefriends.moment3.item.quick.bottombar.digganim.MomentDiggLottieItemViewModel.Companion.get.<no name provided>.create");
                        return c1401840mTT2;
                    }
                }).get(C1401840mTT.class);
            } else {
                c1401840mTT = new C1401840mTT(null, null);
            }
        } else {
            c1401840mTT = null;
        }
        this.p = c1401840mTT;
        C1025120cfr c1025120cfr2 = videoItemParams.feedItemFragment;
        if (c1025120cfr2 != null && c1025120cfr2.isAdded() && c1025120cfr2.getActivity() != null && c1025120cfr2.isAdded() && c1025120cfr2.getActivity() != null) {
            ViewModelProviders.of(c1025120cfr2).get(C1354510lF8.class);
        }
    }

    @Override // com.ss.android.ugc.aweme.closefriends.moment3.base.MomentSyncPresenter
    public final void observeVM(Fragment fragment) {
        QArchLiveData<Boolean> qArchLiveData;
        QArchLiveData<Boolean> qArchLiveData2;
        C983003m5<Boolean> c983003m5;
        MutableLiveData mutableLiveDataOo0;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        super.observeVM(fragment);
        InterfaceC1402090mTs interfaceC1402090mTs = this.o;
        if (interfaceC1402090mTs != null && (mutableLiveDataOo0 = interfaceC1402090mTs.oo0()) != null) {
            mutableLiveDataOo0.observe(fragment, new C508080JpT(new ALambdaS913S0100000_29(this, 181)));
        }
        C1401840mTT c1401840mTT = this.p;
        if (c1401840mTT != null && (c983003m5 = c1401840mTT.c) != null) {
            c983003m5.observe(fragment, new C508080JpT(new ALambdaS913S0100000_29(this, 182)));
        }
        C1401650mTA c1401650mTA = this.a.LIZIZ;
        if (c1401650mTA != null && (qArchLiveData2 = c1401650mTA.a) != null) {
            qArchLiveData2.observe(fragment, new C508080JpT(new ALambdaS913S0100000_29(this, 183)));
        }
        C1401650mTA c1401650mTA2 = this.a.LIZIZ;
        if (c1401650mTA2 != null && (qArchLiveData = c1401650mTA2.d) != null) {
            qArchLiveData.observe(fragment, new C508080JpT(new ALambdaS913S0100000_29(this, 184)));
        }
    }
}
