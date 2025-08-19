package com.ss.android.ugc.aweme.pad_impl.feed.autoplay.service;

import X.C0M1D;
import X.C1670810tTI;
import X.C1BN0;
import X.C1BTB;
import X.C1BXO;
import X.InterfaceC1234520i7b;
import Y.AObjectS70S0200000_13;
import android.content.ComponentCallbacks2;
import android.content.Context;
import android.os.Looper;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.Observer;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.tools.ContextExtKt;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.autonext.AutoNextViewModel;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.cleanmode.CleanModeServiceImpl;
import com.ss.android.ugc.aweme.feed.quick.helper.uisize.FeedRightMenu;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.pad_api.business.feed.autoplay.IPadAutoplayIconService;
import com.ss.android.ugc.aweme.pad_api.common.IPadCommonServiceDelegate;
import com.ss.android.ugc.aweme.pad_impl.experiment.PadAutoPlayIconMultiAppsExperiment;
import com.ss.android.ugc.aweme.pad_impl.feed.autoplay.PadMFAutoPlayComponent;
import com.ss.android.ugc.aweme.pad_impl.feed.autoplay.experiment.PadAutoPlayCloseIconExperiment;
import com.ss.android.ugc.aweme.pad_impl.feed.autoplay.experiment.PadAutoplayOptExperiment;
import com.ss.android.ugc.aweme.pad_impl.feed.autoplay.service.PadAutoplayIconServiceImpl;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.PrivacyPolicyAgreementUtils;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.lang.ref.WeakReference;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes42.dex */
public final class PadAutoplayIconServiceImpl implements IPadAutoplayIconService {
    public static volatile PadAutoplayIconServiceImpl LJIIL;
    public AutoNextViewModel LIZ;
    public WeakReference<RelativeLayout> LIZIZ;
    public WeakReference<RelativeLayout> LIZJ;
    public AutoNextViewModel LIZLLL;
    public int LJI;
    public String LJIIIZ;
    public C1BTB LJIIJ;
    public boolean LJ = true;
    public String LJFF = "";
    public boolean LJII = true;
    public String LJIIIIZZ = "";
    public final Lazy LJIIJJI = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(745));

    public static PadAutoplayIconServiceImpl LJIILL() {
        if (LJIIL == null) {
            synchronized (PadAutoplayIconServiceImpl.class) {
                if (LJIIL == null) {
                    LJIIL = new PadAutoplayIconServiceImpl();
                }
            }
        }
        return LJIIL;
    }

    @Override // com.ss.android.ugc.aweme.pad_api.business.feed.autoplay.IPadAutoplayIconService
    public final void LJFF() {
        if (!PadAutoPlayIconMultiAppsExperiment.LIZ()) {
            return;
        }
        this.LJI = 0;
    }

    @Override // com.ss.android.ugc.aweme.pad_api.business.feed.autoplay.IPadAutoplayIconService
    public final boolean LIZLLL() {
        if (!PadAutoPlayIconMultiAppsExperiment.LIZ()) {
            return false;
        }
        return ((Boolean) PadAutoplayOptExperiment.LIZLLL.getValue()).booleanValue();
    }

    @Override // com.ss.android.ugc.aweme.pad_api.business.feed.autoplay.IPadAutoplayIconService
    public final boolean LJ() {
        if (!PadAutoPlayIconMultiAppsExperiment.LIZ()) {
            return false;
        }
        return ((Boolean) PadAutoplayOptExperiment.LIZIZ.getValue()).booleanValue();
    }

    @Override // com.ss.android.ugc.aweme.pad_api.business.feed.autoplay.IPadAutoplayIconService
    public final Object LJIIIIZZ() {
        if (PadAutoPlayIconMultiAppsExperiment.LIZ() && IPadCommonServiceDelegate.INSTANCE.isPad()) {
            return new PadMFAutoPlayComponent();
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.pad_api.business.feed.autoplay.IPadAutoplayIconService
    public final boolean LJIIIZ() {
        if (!PadAutoPlayIconMultiAppsExperiment.LIZ()) {
            return false;
        }
        return ((Boolean) PadAutoplayOptExperiment.LIZJ.getValue()).booleanValue();
    }

    @Override // com.ss.android.ugc.aweme.pad_api.business.feed.autoplay.IPadAutoplayIconService
    public final boolean LJIIJJI() {
        if (!PadAutoPlayIconMultiAppsExperiment.LIZ()) {
            return true;
        }
        if (PadAutoPlayCloseIconExperiment.LIZ()) {
            return false;
        }
        return this.LJII;
    }

    @Override // com.ss.android.ugc.aweme.pad_api.business.feed.autoplay.IPadAutoplayIconService
    public final boolean enable(String str) {
        PadAutoPlayIconMultiAppsExperiment.LIZ();
        return false;
    }

    @Override // com.ss.android.ugc.aweme.pad_api.business.feed.autoplay.IPadAutoplayIconService
    public final void LIZJ(boolean z) {
        if (!PadAutoPlayIconMultiAppsExperiment.LIZ()) {
            return;
        }
        this.LJII = z;
    }

    @Override // com.ss.android.ugc.aweme.pad_api.business.feed.autoplay.IPadAutoplayIconService
    public final void LJI(FragmentActivity context) {
        C1BTB c1btb;
        Intrinsics.checkNotNullParameter(context, "context");
        if (PadAutoPlayIconMultiAppsExperiment.LIZ() && (context instanceof FragmentActivity) && (c1btb = this.LJIIJ) != null) {
            C0M1D.LIZ(context).Wh(c1btb);
        }
    }

    @Override // com.ss.android.ugc.aweme.pad_api.business.feed.autoplay.IPadAutoplayIconService
    public final void LJIILJJIL(Aweme aweme) {
        RelativeLayout relativeLayout;
        RelativeLayout relativeLayout2;
        if (!PadAutoPlayIconMultiAppsExperiment.LIZ() || PadAutoPlayCloseIconExperiment.LIZ()) {
            return;
        }
        if (aweme != null && aweme.isLive()) {
            WeakReference<RelativeLayout> weakReference = this.LIZJ;
            if (weakReference != null && (relativeLayout2 = weakReference.get()) != null) {
                ViewExtensionsKt.makeGone(relativeLayout2);
            }
            LIZJ(false);
            return;
        }
        WeakReference<RelativeLayout> weakReference2 = this.LIZJ;
        if (weakReference2 != null && (relativeLayout = weakReference2.get()) != null) {
            ViewExtensionsKt.LJIIIIZZ(relativeLayout);
        }
        LIZJ(true);
    }

    public final void LJIJ(String str) {
        RelativeLayout relativeLayout;
        if (PadAutoPlayCloseIconExperiment.LIZ()) {
            return;
        }
        WeakReference<RelativeLayout> weakReference = this.LIZIZ;
        if (weakReference != null) {
            relativeLayout = weakReference.get();
        } else {
            relativeLayout = null;
        }
        if (((List) this.LJIIJJI.getValue()).contains(str)) {
            if (relativeLayout != null && relativeLayout.getVisibility() != 4) {
                relativeLayout.setVisibility(8);
            }
            LIZJ(false);
            return;
        }
        if (relativeLayout != null && relativeLayout.getVisibility() != 4) {
            relativeLayout.setVisibility(0);
        }
        LIZJ(true);
    }

    @Override // com.ss.android.ugc.aweme.pad_api.business.feed.autoplay.IPadAutoplayIconService
    public final View LJIILIIL(View view, ViewGroup viewGroup) {
        if (PadAutoPlayIconMultiAppsExperiment.LIZ() && viewGroup != null && view != null) {
            PadAutoPlayIconMultiAppsExperiment.LIZ();
        }
        return null;
    }

    public final void LJIIZILJ(LottieAnimationView view, boolean z) {
        Intrinsics.checkNotNullParameter(view, "view");
        if (this.LJI <= 0) {
            return;
        }
        if (z) {
            view.setAnimation("loop2chain.json");
        } else {
            view.setAnimation("chain2loop.json");
        }
        view.playAnimation();
        this.LJI--;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.pad_api.business.feed.autoplay.IPadAutoplayIconService
    public final void LJII(Fragment fragment, final View view) {
        final C1BXO c1bxo;
        Intrinsics.checkNotNullParameter(view, "view");
        if (PadAutoPlayIconMultiAppsExperiment.LIZ() && IPadCommonServiceDelegate.INSTANCE.isPad() && LJ() && Intrinsics.areEqual("familiar_page", "familiar_page")) {
            final FragmentActivity activity = null;
            if (fragment instanceof C1BXO) {
                c1bxo = (C1BXO) fragment;
            } else {
                c1bxo = null;
            }
            if (fragment != 0) {
                activity = fragment.getActivity();
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.bat);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
            ((ViewStub) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById).setVisibility(0);
            final RelativeLayout relativeLayout = (RelativeLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.bay);
            TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
            QmiHandler.setName2(transmitHandler, "PadAutoplayIconServiceImpl_initAutoPlayView");
            transmitHandler.post(new Runnable() { // from class: X.1BTE
                public CallbackRunnable _d_p;
                public final /* synthetic */ String d = "homepage_familiar";
                public final /* synthetic */ String e = "familiar_page";

                @Override // java.lang.Runnable
                public final void run() {
                    if (relativeLayout != null && activity != null) {
                        this.LIZIZ(activity, this.d, this.e, relativeLayout);
                    }
                }
            });
            if (relativeLayout != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(relativeLayout, new View.OnClickListener() { // from class: X.08P6
                    public final /* synthetic */ String c = "homepage_familiar";
                    public final /* synthetic */ String e = "familiar_page";

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        ViewEventTracker.onViewClick(view2);
                        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                            LIZ(this, view2);
                        } else {
                            OperateMonitor.onClick(view2, C08P6.class.getName());
                            LIZ(this, view2);
                        }
                    }

                    public static void LIZ(C08P6 c08p6, View view2) {
                        Aweme currentAweme;
                        c08p6.getClass();
                        String simpleName = null;
                        if (PrivacyPolicyAgreementUtils.isUserAgreePrivacyPolicy()) {
                            PadAutoplayIconServiceImpl padAutoplayIconServiceImpl = c08p6.a;
                            FragmentActivity fragmentActivity = activity;
                            String str = c08p6.c;
                            C1BXO c1bxo2 = c1bxo;
                            if (c1bxo2 != null) {
                                currentAweme = c1bxo2.getCurrentAweme();
                            } else {
                                currentAweme = null;
                            }
                            padAutoplayIconServiceImpl.LJIIL(fragmentActivity, currentAweme, str, c08p6.e);
                        }
                        try {
                            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                String strLIZ = v2.LIZ();
                                StringBuilder sb = new StringBuilder();
                                sb.append(System.currentTimeMillis());
                                sb.append(",2,");
                                sb.append(c08p6.toString());
                                sb.append(',');
                                if (view2 != null) {
                                    simpleName = view2.getClass().getSimpleName();
                                }
                                sb.append(simpleName);
                                sb.append(',');
                                sb.append(strLIZ);
                                C0XNL.LIZJ.LIZ(sb.toString());
                            }
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pad.f.autoplay.se.PadAutoplayIconServiceImpl$initAutoPlayView$2", "com_ss_android_ugc_aweme_pad_impl_feed_autoplay_service_PadAutoplayIconServiceImpl$initAutoPlayView$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                        }
                    }
                });
            }
            CleanModeServiceImpl.LJJIIJ().observeNonHolderClean(fragment, "homepage_familiar", new AObjectS70S0200000_13(relativeLayout, this, 13));
            TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.0UxA
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C807040VeV c807040VeV = C807040VeV.LIZ;
                    View view2 = view;
                    FeedRightMenu feedRightMenu = FeedRightMenu.AUTO_PLAY;
                    C807250Veq c807250VeqLIZLLL = C2265751DfW.LIZIZ.LIZLLL(activity);
                    c807040VeV.getClass();
                    C807040VeV.LIZ(feedRightMenu, view2, null, c807250VeqLIZLLL);
                }
            });
        }
    }

    @Override // com.ss.android.ugc.aweme.pad_api.business.feed.autoplay.IPadAutoplayIconService
    public final void LIZ(FragmentActivity context, String tabName, View view) {
        C1BTB c1btb;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(tabName, "tabName");
        if (PadAutoPlayIconMultiAppsExperiment.LIZ() && (c1btb = this.LJIIJ) != null) {
            c1btb.LIZ(tabName, null, false, false);
        }
    }

    @Override // com.ss.android.ugc.aweme.pad_api.business.feed.autoplay.IPadAutoplayIconService
    public final void LJIIJ(String str, String str2, String str3, boolean z) {
        PadAutoPlayIconMultiAppsExperiment.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.pad_api.business.feed.autoplay.IPadAutoplayIconService
    public final void LJIIL(Context context, Aweme aweme, String enterFrom, String page) {
        String authorUid;
        String authorUid2;
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(page, "page");
        if (!PadAutoPlayIconMultiAppsExperiment.LIZ()) {
            return;
        }
        this.LJI++;
        String aid = null;
        if (Intrinsics.areEqual("detail_page", page)) {
            AutoNextViewModel autoNextViewModel = this.LIZLLL;
            if (autoNextViewModel != null) {
                if (aweme != null) {
                    aid = aweme.getAid();
                    authorUid2 = aweme.getAuthorUid();
                } else {
                    authorUid2 = null;
                }
                autoNextViewModel.bl1("icon", enterFrom, aid, authorUid2, "");
                return;
            }
            return;
        }
        AutoNextViewModel autoNextViewModel2 = this.LIZ;
        if (autoNextViewModel2 == null) {
            return;
        }
        if (aweme != null) {
            aid = aweme.getAid();
            authorUid = aweme.getAuthorUid();
        } else {
            authorUid = null;
        }
        autoNextViewModel2.bl1("icon", enterFrom, aid, authorUid, "");
    }

    public final void LJIILLIIL(final View view, final AutoNextViewModel autoNextViewModel, Context context, final String str) {
        QLiveData<Boolean> qLiveDataYk1;
        int i;
        String str2;
        if (autoNextViewModel != null) {
            boolean zZk1 = autoNextViewModel.Zk1();
            if (Intrinsics.areEqual("compilation_play", str) && !zZk1 && !Intrinsics.areEqual(this.LJFF, str)) {
                if (Intrinsics.areEqual(Looper.myLooper(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper())) {
                    autoNextViewModel.Yk1().setValue(Boolean.TRUE);
                } else {
                    autoNextViewModel.Yk1().postValue(Boolean.TRUE);
                }
            }
            LottieAnimationView lottieAnimationView = (LottieAnimationView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.bav);
            if (zZk1) {
                i = R.drawable.__res_0x7f082628;
            } else {
                i = R.drawable.__res_0x7f082629;
            }
            lottieAnimationView.setImageResource(i);
            TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.bax);
            if (zZk1) {
                str2 = "连播";
            } else {
                str2 = "循环";
            }
            textView.setText(str2);
        }
        LifecycleOwner lifecycleOwner = ContextExtKt.getLifecycleOwner(context);
        if (lifecycleOwner != null && autoNextViewModel != null && (qLiveDataYk1 = autoNextViewModel.Yk1()) != null) {
            qLiveDataYk1.observe(lifecycleOwner, new Observer() { // from class: X.1BTD
                @Override // androidx.lifecycle.Observer
                public final void onChanged(Object obj) {
                    boolean zBooleanValue = ((Boolean) obj).booleanValue();
                    boolean zAreEqual = Intrinsics.areEqual("compilation_play", this.a.LJFF);
                    int i2 = R.drawable.__res_0x7f082628;
                    String str3 = "连播";
                    if (zAreEqual && !Intrinsics.areEqual(this.a.LJFF, str)) {
                        autoNextViewModel.Yk1().postValue(Boolean.valueOf(this.a.LJ));
                        this.a.LJFF = str;
                        LottieAnimationView lottieAnimationView2 = (LottieAnimationView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.bav);
                        if (!this.a.LJ) {
                            i2 = R.drawable.__res_0x7f082629;
                        }
                        lottieAnimationView2.setImageResource(i2);
                        PadAutoplayIconServiceImpl padAutoplayIconServiceImpl = this.a;
                        boolean z = padAutoplayIconServiceImpl.LJ;
                        Intrinsics.checkNotNull(lottieAnimationView2);
                        padAutoplayIconServiceImpl.LJIIZILJ(lottieAnimationView2, z);
                        TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.bax);
                        if (!this.a.LJ) {
                            str3 = "循环";
                        }
                        textView2.setText(str3);
                        return;
                    }
                    if (!Intrinsics.areEqual("compilation_play", str)) {
                        this.a.LJ = zBooleanValue;
                    }
                    this.a.LJFF = str;
                    LottieAnimationView lottieAnimationView3 = (LottieAnimationView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.bav);
                    this.a.getClass();
                    if (!zBooleanValue) {
                        i2 = R.drawable.__res_0x7f082629;
                    }
                    lottieAnimationView3.setImageResource(i2);
                    PadAutoplayIconServiceImpl padAutoplayIconServiceImpl2 = this.a;
                    Intrinsics.checkNotNull(lottieAnimationView3);
                    padAutoplayIconServiceImpl2.LJIIZILJ(lottieAnimationView3, zBooleanValue);
                    TextView textView3 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.bax);
                    if (!zBooleanValue) {
                        str3 = "循环";
                    }
                    textView3.setText(str3);
                }
            });
        }
    }

    @Override // com.ss.android.ugc.aweme.pad_api.business.feed.autoplay.IPadAutoplayIconService
    public final void LIZIZ(Context context, String enterFrom, String page, View view) {
        View view2;
        FragmentActivity fragmentActivity;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(page, "page");
        if (!PadAutoPlayIconMultiAppsExperiment.LIZ()) {
            return;
        }
        int iHashCode = page.hashCode();
        if (iHashCode != -2056125431) {
            if (iHashCode != -2050191939) {
                if (iHashCode == 2118081007 && page.equals("home_page")) {
                    if (view instanceof RelativeLayout) {
                        view2 = view;
                    } else {
                        view2 = null;
                    }
                    this.LIZIZ = new WeakReference<>(view2);
                    if ((context instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) context) != null) {
                        C1BTB c1btb = this.LJIIJ;
                        if (c1btb != null) {
                            C0M1D.LIZ(fragmentActivity).Wh(c1btb);
                        }
                        C1BTB c1btb2 = new C1BTB(this);
                        C0M1D.LIZ(fragmentActivity).x7(c1btb2);
                        this.LJIIJ = c1btb2;
                    }
                    C1BN0 mPFTabChangeAbility = EzHomePage.getMPFTabChangeAbility(null);
                    if (mPFTabChangeAbility != null) {
                        mPFTabChangeAbility.kf1(new InterfaceC1234520i7b() { // from class: X.1BTC
                            @Override // X.InterfaceC1234520i7b
                            public final void LJLLLLLL(String tabId, C14ED otherTabChangeInfo) {
                                LifecycleOwner lifecycleOwner;
                                Lifecycle lifecycle;
                                Intrinsics.checkNotNullParameter(tabId, "tabId");
                                Intrinsics.checkNotNullParameter(otherTabChangeInfo, "otherTabChangeInfo");
                                if (!Intrinsics.areEqual(otherTabChangeInfo.LIZLLL, "homepage_home") && !Intrinsics.areEqual(otherTabChangeInfo.LIZLLL, "homepage_hot_container")) {
                                    return;
                                }
                                if (Intrinsics.areEqual(otherTabChangeInfo.LIZLLL, "homepage_hot_container")) {
                                    this.a.LJIIIZ = tabId;
                                }
                                PadAutoplayIconServiceImpl padAutoplayIconServiceImpl = this.a;
                                if (Intrinsics.areEqual(tabId, "homepage_hot_container") && (tabId = this.a.LJIIIZ) == null) {
                                    tabId = "homepage_hot";
                                }
                                padAutoplayIconServiceImpl.LJIIIIZZ = tabId;
                                ComponentCallbacks2 mainActivity = ActivityStack.getMainActivity();
                                Lifecycle.State currentState = null;
                                if ((mainActivity instanceof LifecycleOwner) && (lifecycleOwner = (LifecycleOwner) mainActivity) != null && (lifecycle = lifecycleOwner.getLifecycle()) != null) {
                                    currentState = lifecycle.getCurrentState();
                                }
                                if (currentState == Lifecycle.State.RESUMED) {
                                    PadAutoplayIconServiceImpl padAutoplayIconServiceImpl2 = this.a;
                                    padAutoplayIconServiceImpl2.LJIJ(padAutoplayIconServiceImpl2.LJIIIIZZ);
                                }
                            }
                        });
                    }
                    AutoNextViewModel.e.getClass();
                    AutoNextViewModel autoNextViewModelLIZ = C1670810tTI.LIZ(context);
                    this.LIZ = autoNextViewModelLIZ;
                    LJIILLIIL(view, autoNextViewModelLIZ, context, enterFrom);
                    return;
                }
                return;
            }
            if (!page.equals("detail_page")) {
                return;
            }
            this.LIZJ = new WeakReference<>(view);
            C1670810tTI c1670810tTI = AutoNextViewModel.e;
            Context context2 = view.getContext();
            c1670810tTI.getClass();
            AutoNextViewModel autoNextViewModelLIZ2 = C1670810tTI.LIZ(context2);
            this.LIZLLL = autoNextViewModelLIZ2;
            LJIILLIIL(view, autoNextViewModelLIZ2, context, enterFrom);
            return;
        }
        if (!page.equals("familiar_page")) {
            return;
        }
        AutoNextViewModel.e.getClass();
        AutoNextViewModel autoNextViewModelLIZ3 = C1670810tTI.LIZ(context);
        this.LIZ = autoNextViewModelLIZ3;
        LJIILLIIL(view, autoNextViewModelLIZ3, context, enterFrom);
    }
}
