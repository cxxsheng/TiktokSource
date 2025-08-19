package com.bytedance.ies.ugc.aweme.commercialize.splash.core.state;

import X.AbstractC21338218Vt;
import X.C1564560qhv;
import X.C1570200qr1;
import X.C1572920qvP;
import X.C1572940qvR;
import X.C1673830tYA;
import X.C1674810tZk;
import X.C1828480xZb;
import X.C1828490xZc;
import X.C1828500xZd;
import X.C1828510xZe;
import X.C18NE;
import X.C18NF;
import X.C18TJ;
import X.C18V4;
import X.C18V8;
import X.C18VE;
import X.C18VJ;
import X.C19893412ll;
import X.C21330818Sx;
import X.C929060aAv;
import X.InterfaceC1681770tky;
import X.RunnableC21333818Ub;
import X.RunnableC21337818Vp;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.activity.result.ActivityResultCaller;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Observer;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.popviewmanager.PopViewManager;
import com.bytedance.ies.ugc.aweme.commercialize.splash.ab.DisableSplashSlideSkipHotLimitSettings;
import com.bytedance.ies.ugc.aweme.commercialize.splash.ab.SplashAdUIOptExperiment;
import com.bytedance.ies.ugc.aweme.commercialize.splash.ab.SplashDisableLogReport;
import com.bytedance.ies.ugc.aweme.commercialize.splash.ab.StopPlayOnSkipOpt;
import com.bytedance.ies.ugc.aweme.commercialize.splash.ab.TopViewTimeOutDelaySettings;
import com.bytedance.ies.ugc.aweme.commercialize.splash.core.SplashStateMachine;
import com.bytedance.ies.ugc.aweme.commercialize.splash.core.common.DependProvider;
import com.bytedance.ies.ugc.aweme.commercialize.splash.core.mask.AwemeSplashGestureMask;
import com.bytedance.ies.ugc.aweme.commercialize.splash.core.mask.AwemeSplashMask;
import com.bytedance.ies.ugc.aweme.commercialize.splash.core.mask.TopViewMaskManager;
import com.bytedance.ies.ugc.aweme.commercialize.splash.core.state.ShowState;
import com.bytedance.ies.ugc.aweme.commercialize.splash.log.point.MobTracePoint;
import com.bytedance.ies.ugc.aweme.commercialize.splash.service.SplashAdServices;
import com.bytedance.ies.ugc.aweme.commercialize.splash.util.SplashAdLogger;
import com.bytedance.ies.ugc.aweme.commercialize.splash.util.SplashAdRealtimeHelper;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ad.base.lifecycle.player.AdFeedPlayerVM;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.commercialize.log.AdLogService;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils;
import com.ss.android.ugc.aweme.compliance.api.trigger.AntiAddictionTimeManagerDialogTrigger;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.android.ugc.aweme.familiar.service.FamiliarTabService;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.AwemeSplashInfo;
import com.ss.android.ugc.aweme.feed.panel.IBaseListFragmentPanel;
import com.ss.android.ugc.aweme.main.manager.AppForegroundTrigger;
import com.ss.android.ugc.aweme.main.manager.EnterHomeTrigger;
import com.ss.android.ugc.aweme.video.IPlayerManager;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.ALambdaS875S0100000_44;
import kotlin.jvm.internal.ALambdaS981S0100000_44;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes40.dex */
public final class ShowState extends C18V4 {
    public final Lazy LJIIJJI;
    public final Lazy LJIIL;
    public final Lazy LJIILIIL;
    public final Lazy LJIILJJIL;
    public final Lazy LJIILL;
    public final Lazy LJIILLIIL;
    public boolean LJIIZILJ;
    public AwemeSplashMask LJIJ;
    public ViewGroup LJIJI;
    public View LJIJJ;
    public View LJIJJLI;
    public IFeedViewHolder LJIL;
    public List<? extends View> LJJ;
    public Fragment LJJI;
    public final RunnableC21333818Ub LJJIFFI;
    public final RunnableC21337818Vp LJJII;

    @Override // com.bytedance.ies.ugc.aweme.commercialize.splash.core.state.AbsSplashState
    public final String LJIILIIL() {
        return "ShowState";
    }

    public final C929060aAv LJIL() {
        return (C929060aAv) this.LJIIL.getValue();
    }

    public final AdFeedPlayerVM LJJ() {
        return (AdFeedPlayerVM) this.LJIIJJI.getValue();
    }

    @Override // X.C18VK
    public final void onAppEnterBackground() {
        Aweme aweme = this.LIZJ.LIZIZ.LJI;
        if (aweme != null) {
            AdLogService.LJI().LJ("draw_ad", AwemeRawAdExtensions.LIZIZ(aweme), "topbackend", null).LJIIIZ();
        }
    }

    public final void LJJIFFI() {
        InterfaceC1681770tky interfaceC1681770tky;
        IBaseListFragmentPanel iBaseListFragmentPanelLl;
        IPlayerManager playerManager;
        Lazy lazy = StopPlayOnSkipOpt.LIZ;
        if (((Boolean) StopPlayOnSkipOpt.LIZIZ.getValue()).booleanValue()) {
            ActivityResultCaller activityResultCallerLIZIZ = this.LIZLLL.LIZIZ();
            if ((activityResultCallerLIZIZ instanceof InterfaceC1681770tky) && (interfaceC1681770tky = (InterfaceC1681770tky) activityResultCallerLIZIZ) != null && (iBaseListFragmentPanelLl = interfaceC1681770tky.Ll()) != null && (playerManager = iBaseListFragmentPanelLl.getPlayerManager()) != null) {
                playerManager.stopPlay();
            }
        }
    }

    public final void LJJII() {
        C1673830tYA<C1674810tZk> c1673830tYA;
        C1673830tYA<String> c1673830tYA2;
        C1673830tYA<String> c1673830tYA3;
        C1673830tYA<Boolean> c1673830tYA4;
        C1673830tYA<Boolean> c1673830tYA5;
        C1673830tYA<Boolean> c1673830tYA6;
        if (CommonAdDataBaseUtils.LJJLIIIJLJLI(this.LIZJ.LIZIZ.LJI)) {
            if (SplashAdUIOptExperiment.LIZ()) {
                C929060aAv c929060aAvLJIL = LJIL();
                if (c929060aAvLJIL != null && (c1673830tYA6 = c929060aAvLJIL.c) != null) {
                    c1673830tYA6.removeObserver((Observer) this.LJIILL.getValue());
                }
                C929060aAv c929060aAvLJIL2 = LJIL();
                if (c929060aAvLJIL2 != null && (c1673830tYA5 = c929060aAvLJIL2.e) != null) {
                    c1673830tYA5.removeObserver((Observer) this.LJIILJJIL.getValue());
                    return;
                }
                return;
            }
            C929060aAv c929060aAvLJIL3 = LJIL();
            if (c929060aAvLJIL3 == null || (c1673830tYA4 = c929060aAvLJIL3.c) == null) {
                return;
            }
            c1673830tYA4.removeObserver((Observer) this.LJIILJJIL.getValue());
            return;
        }
        if (CommonAdDataBaseUtils.LJL(this.LIZJ.LIZIZ.LJI)) {
            AdFeedPlayerVM adFeedPlayerVMLJJ = LJJ();
            if (adFeedPlayerVMLJJ == null || (c1673830tYA3 = adFeedPlayerVMLJJ.s) == null) {
                return;
            }
            c1673830tYA3.removeObserver((Observer) this.LJIILIIL.getValue());
            return;
        }
        AdFeedPlayerVM adFeedPlayerVMLJJ2 = LJJ();
        if (adFeedPlayerVMLJJ2 != null && (c1673830tYA2 = adFeedPlayerVMLJJ2.d) != null) {
            c1673830tYA2.removeObserver((Observer) this.LJIILIIL.getValue());
        }
        AdFeedPlayerVM adFeedPlayerVMLJJ3 = LJJ();
        if (adFeedPlayerVMLJJ3 == null || (c1673830tYA = adFeedPlayerVMLJJ3.h) == null) {
            return;
        }
        c1673830tYA.removeObserver((Observer) this.LJIILLIIL.getValue());
    }

    public final void LJJI() {
        Number numberValueOf;
        AwemeRawAd awemeRawAdLIZIZ;
        AwemeSplashInfo splashInfo;
        AwemeSplashMask awemeSplashMask;
        AbstractC21338218Vt abstractC21338218Vt;
        C18VJ c18vjLIZ;
        if (this.LJIIZILJ) {
            return;
        }
        AwemeSplashMask awemeSplashMask2 = this.LJIJ;
        if (awemeSplashMask2 != null) {
            TimonTransmit.android_view_View_removeCallbacks(awemeSplashMask2, this.LJJIFFI);
        }
        DependProvider dependProviderLJIIJJI = LJIIJJI();
        if (dependProviderLJIIJJI != null && (c18vjLIZ = dependProviderLJIIJJI.LIZ()) != null) {
            c18vjLIZ.LIZLLL();
        }
        this.LJIIZILJ = true;
        LJJII();
        SplashAdLogger splashAdLogger = SplashAdLogger.SHOW;
        splashAdLogger.i("ShowState", "开始展示开屏");
        Aweme aweme = this.LIZJ.LIZIZ.LJI;
        if (!SplashDisableLogReport.LIZ() && C18TJ.LIZ.length() != 0) {
            C1570200qr1 c1570200qr1LIZ = C1572940qvR.LIZ(new C1572920qvP("draw_ad", "topview_show_success", null, null, null, null, "top_view", 60));
            c1570200qr1LIZ.LJIILIIL.LIZJ(C18TJ.LIZ, "splash_id");
            c1570200qr1LIZ.LJIILIIL.LIZJ(Integer.valueOf(C18TJ.LIZIZ), "splash_ad_type");
            c1570200qr1LIZ.LJIILIIL.LIZJ(Integer.valueOf(C18TJ.LIZJ), "splash_show_type");
            c1570200qr1LIZ.LJIILIIL.LIZJ(Integer.valueOf(C18TJ.LIZLLL ? 1 : 0), "is_cold_start");
            c1570200qr1LIZ.LJIILIIL.LIZJ(Integer.valueOf(C18TJ.LJ ? 1 : 0), "is_app_cold_start");
            c1570200qr1LIZ.LJIILIIL.LIZJ(Integer.valueOf(C18TJ.LJI ? 1 : 0), "is_for_real_time");
            c1570200qr1LIZ.LIZIZ();
        }
        if (!SplashDisableLogReport.LIZ() && C21330818Sx.LIZJ.length() != 0 && C21330818Sx.LIZIZ == 1) {
            C1570200qr1 c1570200qr1LIZ2 = C1572940qvR.LIZ(new C1572920qvP("draw_ad", "topview_show_success", null, null, null, null, "top_view", 60));
            c1570200qr1LIZ2.LJIILIIL.LIZJ(C21330818Sx.LIZJ, "splash_id");
            c1570200qr1LIZ2.LJIILIIL.LIZJ(Integer.valueOf(C21330818Sx.LIZIZ), "splash_ad_type");
            c1570200qr1LIZ2.LJIILIIL.LIZJ(Integer.valueOf(C21330818Sx.LIZLLL), "splash_show_type");
            c1570200qr1LIZ2.LJIILIIL.LIZJ(Boolean.valueOf(C21330818Sx.LIZ), "is_cold_start");
            c1570200qr1LIZ2.LJIILIIL.LIZJ(0, "is_for_real_time");
            c1570200qr1LIZ2.LJIILIIL.LIZJ(0, "show_from_observer");
            c1570200qr1LIZ2.LIZIZ();
        }
        MobTracePoint.Mob mob = MobTracePoint.Mob.SHOW_SUCCESS;
        C18NE.LIZ(new MobTracePoint(mob));
        String strLJIIIZ = C1564560qhv.LJIIIZ(aweme);
        if (strLJIIIZ == null) {
            strLJIIIZ = "";
        }
        C18NF.LIZ(strLJIIIZ, new MobTracePoint(mob));
        C18NF.LIZ(strLJIIIZ, new C19893412ll("first_frame"));
        SplashAdRealtimeHelper.LIZLLL();
        AwemeSplashMask awemeSplashMask3 = this.LJIJ;
        if (awemeSplashMask3 != null) {
            awemeSplashMask3.a = false;
            TopViewMaskManager topViewMaskManager = awemeSplashMask3.b;
            if (topViewMaskManager != null && (abstractC21338218Vt = (AbstractC21338218Vt) topViewMaskManager.LJFF.getValue()) != null) {
                abstractC21338218Vt.LJIIIIZZ(topViewMaskManager.LIZ());
            }
        }
        if (CommonAdDataBaseUtils.LJJJIL(aweme) && (awemeSplashMask = this.LJIJ) != null) {
            TimonTransmit.android_view_View_post(awemeSplashMask, new Runnable() { // from class: X.0i53
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    SplashAdServices.LIZ().LJII();
                }
            });
        }
        if (!SplashAdUIOptExperiment.LIZ()) {
            LJIJI(this.LJIJI, aweme);
        }
        Aweme aweme2 = this.LIZJ.LIZIZ.LJI;
        if (aweme2 != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme2)) != null && (splashInfo = awemeRawAdLIZIZ.getSplashInfo()) != null) {
            numberValueOf = Float.valueOf(splashInfo.getSplashShowTime());
        } else {
            numberValueOf = 0;
        }
        long jLongValue = numberValueOf.longValue();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("发送延迟消息FadeOut，delay ");
        sb.append(jLongValue);
        splashAdLogger.i("ShowState", StringBuilderCache.release(sb));
        ThreadUtils.getMainThreadHandler().postDelayed(this.LJJII, jLongValue);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v13, types: [X.18Ub] */
    /* JADX WARN: Type inference failed for: r0v14, types: [X.18Vp] */
    public ShowState(C18VE provider) {
        super(provider);
        Intrinsics.checkNotNullParameter(provider, "provider");
        this.LJIIJJI = LazyKt__LazyJVMKt.lazy(new ALambdaS875S0100000_44(this, 25));
        this.LJIIL = LazyKt__LazyJVMKt.lazy(new ALambdaS875S0100000_44(this, 23));
        this.LJIILIIL = LazyKt__LazyJVMKt.lazy(new ALambdaS875S0100000_44(this, 22));
        this.LJIILJJIL = LazyKt__LazyJVMKt.lazy(new ALambdaS875S0100000_44(this, 21));
        this.LJIILL = LazyKt__LazyJVMKt.lazy(new ALambdaS875S0100000_44(this, 24));
        this.LJIILLIIL = LazyKt__LazyJVMKt.lazy(new ALambdaS875S0100000_44(this, 26));
        this.LJJIFFI = new Runnable() { // from class: X.18Ub
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                try {
                    AwemeSplashMask awemeSplashMask = this.a.LJIJ;
                    if (awemeSplashMask != null) {
                        awemeSplashMask.setEnabled(false);
                    }
                    C18MI c18mi = new C18MI("TIMEOUT", 21006);
                    String strLJIIIZ = C1564560qhv.LJIIIZ(this.a.LIZJ.LIZIZ.LJI);
                    if (strLJIIIZ == null) {
                        strLJIIIZ = "";
                    }
                    C18NE.LIZ(c18mi);
                    C18NF.LIZ(strLJIIIZ, c18mi);
                    C18NF.LIZ(strLJIIIZ, new C19893412ll("first_frame"));
                    C18NF.LIZ(strLJIIIZ, new C21288218Cn("is_bg", Boolean.valueOf(this.a.LIZLLL.LIZJ)));
                    AwemeRawAd awemeRawAdLIZIZ = null;
                    ShowState.LJIJJ(this.a, "fast_transit", null, "time_out", 2);
                    SplashAdLogger.SHOW.i("ShowState", "TopView首帧超时");
                    ShowState showState = this.a;
                    showState.LIZJ.LIZIZ(9, showState.LJJI);
                    int iIntValue = ((Number) TopViewTimeOutDelaySettings.LIZ.getValue()).intValue();
                    Aweme aweme = this.a.LIZJ.LIZIZ.LJI;
                    if (aweme != null) {
                        awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
                    }
                    C1570200qr1 c1570200qr1LIZIZ = C1572940qvR.LIZIZ("draw_ad", "splash_ui_time_out", awemeRawAdLIZIZ, "topview");
                    c1570200qr1LIZIZ.LJIILIIL.LIZJ(String.valueOf(iIntValue), "time_out_time");
                    c1570200qr1LIZIZ.LIZIZ();
                    EnsureManager.ensureNotReachHere("splash_apm_no_first_frame");
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.com1.spl.co.sta3.ShowState$firstFrameTimeoutRunnable$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
                    SplashAdLogger splashAdLogger = SplashAdLogger.SHOW;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("超时模拟跳过error ");
                    sb.append(e.getMessage());
                    splashAdLogger.e("ShowState", StringBuilderCache.release(sb));
                }
            }
        };
        this.LJJII = new Runnable() { // from class: X.18Vp
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                ShowState.LJIJJ(this.a, LiveAudienceAvatarConfig.DEFAULT, null, null, 6);
            }
        };
    }

    public final void LJIJJLI(ViewGroup viewGroup) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        ViewGroup viewGroup2;
        ViewGroup viewGroup3;
        ArrayList arrayList = null;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = null;
        arrayList = null;
        ArrayList arrayList2 = null;
        arrayList = null;
        if (CommonAdDataBaseUtils.LJJLIIIJLJLI(this.LIZJ.LIZIZ.LJI)) {
            View view = this.LJIJJLI;
            if (view != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.i1b);
            }
            this.LJIJJ = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setVisibility(4);
            }
            View view2 = this.LJIJJ;
            if (view2 != null) {
                this.LJJ = CollectionsKt__CollectionsJVMKt.listOf(view2);
            }
        } else {
            View view3 = this.LJIJJLI;
            if (view3 != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id.vac);
            } else {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
            }
            this.LJIJJ = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
            if (!CommonAdDataBaseUtils.LJL(this.LIZJ.LIZIZ.LJI) && !CommonAdDataBaseUtils.LJJJZ(this.LIZJ.LIZIZ.LJI)) {
                View view4 = this.LJIJJ;
                if ((view4 instanceof ViewGroup) && (viewGroup3 = (ViewGroup) view4) != null) {
                    C1828510xZe c1828510xZe = new C1828510xZe(viewGroup3);
                    arrayList2 = new ArrayList();
                    Iterator<View> it = c1828510xZe.iterator();
                    while (true) {
                        C1828500xZd c1828500xZd = (C1828500xZd) it;
                        if (!c1828500xZd.hasNext()) {
                            break;
                        }
                        Object next = c1828500xZd.next();
                        View view5 = (View) next;
                        if (view5.getId() == R.id.ig_ || view5.getId() == R.id.ig__res_0x7f0a3aaa) {
                            arrayList2.add(next);
                        }
                    }
                }
                this.LJJ = arrayList2;
                if (arrayList2 != null) {
                    Iterator it2 = arrayList2.iterator();
                    while (it2.hasNext()) {
                        ((View) it2.next()).setVisibility(4);
                    }
                }
            } else {
                View view6 = this.LJIJJ;
                if ((view6 instanceof ViewGroup) && (viewGroup2 = (ViewGroup) view6) != null) {
                    C1828490xZc c1828490xZc = new C1828490xZc(viewGroup2);
                    arrayList = new ArrayList();
                    Iterator<View> it3 = c1828490xZc.iterator();
                    while (true) {
                        C1828480xZb c1828480xZb = (C1828480xZb) it3;
                        if (!c1828480xZb.hasNext()) {
                            break;
                        }
                        Object next2 = c1828480xZb.next();
                        if (((View) next2).getId() == R.id.ig_) {
                            arrayList.add(next2);
                        }
                    }
                }
                this.LJJ = arrayList;
                if (arrayList != null) {
                    Iterator it4 = arrayList.iterator();
                    while (it4.hasNext()) {
                        ((View) it4.next()).setVisibility(4);
                    }
                }
            }
        }
        FamiliarTabService.INSTANCE.cornerExtensionsService().LIZIZ(viewGroup);
        PopViewManager.LIZ(AntiAddictionTimeManagerDialogTrigger.LIZ);
        PopViewManager.LIZ(EnterHomeTrigger.LIZ);
        PopViewManager.LIZ(AppForegroundTrigger.LIZ);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:125:0x02a8  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x01ae  */
    /* JADX WARN: Type inference failed for: r0v107, types: [T, java.lang.Integer] */
    /* JADX WARN: Type inference failed for: r0v85, types: [T, java.lang.Integer] */
    @Override // com.bytedance.ies.ugc.aweme.commercialize.splash.core.state.AbsSplashState
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIILL(X.C18UI r16) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 873
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.ugc.aweme.commercialize.splash.core.state.ShowState.LJIILL(X.18UI):void");
    }

    @Override // com.bytedance.ies.ugc.aweme.commercialize.splash.core.state.AbsSplashState
    public final void LJIILLIIL(SplashStateMachine.SplashState toStateName, long j) {
        AwemeSplashMask awemeSplashMask;
        ViewGroup viewGroup;
        Intrinsics.checkNotNullParameter(toStateName, "toStateName");
        AwemeSplashMask awemeSplashMask2 = this.LJIJ;
        if (awemeSplashMask2 != null) {
            TimonTransmit.android_view_View_removeCallbacks(awemeSplashMask2, this.LJJIFFI);
        }
        QmiHandler.removeCallbacks2(ThreadUtils.getMainThreadHandler(), this.LJJII);
        LJJII();
        if (toStateName == SplashStateMachine.SplashState.END && (awemeSplashMask = this.LJIJ) != null) {
            WeakReference<ViewGroup> weakReferenceLIZ = this.LIZLLL.LIZ();
            if (weakReferenceLIZ != null && (viewGroup = weakReferenceLIZ.get()) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, awemeSplashMask);
            }
            SplashAdLogger.END.e("ShowState", "onLeave to end, remove mask");
            this.LJIIIZ.name();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x00aa  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJIJI(android.view.ViewGroup r12, com.ss.android.ugc.aweme.feed.model.Aweme r13) {
        /*
            boolean r0 = com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils.LJJLIIIJLJLI(r13)
            if (r0 == 0) goto La1
            r8 = r12
            if (r8 == 0) goto La1
            boolean r0 = com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils.LJFF(r13)
            if (r0 == 0) goto La1
            com.ss.android.ugc.aweme.feed.model.AwemeRawAd r0 = com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils.getAwemeRawAd(r13)
            r1 = 15000(0x3a98, double:7.411E-320)
            if (r0 == 0) goto L21
            float r3 = r0.getTopadsInspireDuration()
            r0 = 0
            int r0 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            if (r0 <= 0) goto L21
            long r1 = (long) r3
        L21:
            if (r13 == 0) goto Laa
            com.ss.android.ugc.aweme.feed.model.Video r0 = r13.getVideo()
            if (r0 == 0) goto Laa
            int r0 = r0.getDuration()
            long r5 = (long) r0
            r3 = 1
            int r0 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r0 > 0) goto Laa
            int r0 = (r5 > r1 ? 1 : (r5 == r1 ? 0 : -1))
            if (r0 >= 0) goto Laa
        L38:
            int r7 = com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils.LJJIIZI(r13)
            com.ss.android.ugc.pendant.IPendantFactory r1 = com.ss.android.ugc.pendant_base.impl.PendantFactoryImpl.LJII()
            java.lang.String r0 = "watchTopView"
            com.ss.android.ugc.pendant.IPendant r3 = r1.LIZ(r0)
            if (r3 != 0) goto L54
            com.ss.android.ugc.pendant.IPendantConfig r1 = com.ss.android.ugc.pendant_base.impl.PendantConfigImpl.LIZ()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r7)
            com.ss.android.ugc.pendant.IPendant r3 = r1.createTopViewPendant(r0)
        L54:
            com.bytedance.ies.ugc.aweme.commercialize.splash.util.SplashAdLogger r2 = com.bytedance.ies.ugc.aweme.commercialize.splash.util.SplashAdLogger.SHOW
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "Inspire Ad : type = "
            r1.append(r0)
            r1.append(r7)
            java.lang.String r0 = " duration = "
            r1.append(r0)
            r1.append(r5)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r0 = "ShowState"
            r2.d(r0, r1)
            r12 = 0
            if (r13 == 0) goto La8
            com.ss.android.ugc.aweme.feed.model.AwemeRawAd r1 = com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions.LIZIZ(r13)
        L7a:
            boolean r0 = r3 instanceof X.InterfaceC929120aB1
            if (r0 == 0) goto La1
            X.0aB1 r3 = (X.InterfaceC929120aB1) r3
            if (r3 == 0) goto La1
            if (r13 == 0) goto La6
            java.lang.String r4 = r13.getAid()
        L88:
            if (r1 == 0) goto La2
            int r0 = r1.getTopadsInspireNum()
            java.lang.Integer r9 = java.lang.Integer.valueOf(r0)
            java.lang.String r10 = r1.getMaskGuideText()
            java.lang.String r11 = r1.getPendantMainText()
            java.lang.String r12 = r1.getPendantSubText()
        L9e:
            r3.LLIFFJFJJ(r4, r5, r7, r8, r9, r10, r11, r12)
        La1:
            return
        La2:
            r9 = r12
            r10 = r12
            r11 = r12
            goto L9e
        La6:
            r4 = r12
            goto L88
        La8:
            r1 = r12
            goto L7a
        Laa:
            r5 = r1
            goto L38
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.ugc.aweme.commercialize.splash.core.state.ShowState.LJIJI(android.view.ViewGroup, com.ss.android.ugc.aweme.feed.model.Aweme):void");
    }

    public final void LJIJ(AwemeSplashMask awemeSplashMask, Aweme aweme) {
        AwemeRawAd awemeRawAdLIZIZ;
        AwemeSplashInfo splashInfo;
        AwemeSplashInfo.SkipInfo skipInfo;
        AwemeSplashInfo.SlideSkipInfo slideSkipInfo;
        int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor;
        if ((((Boolean) DisableSplashSlideSkipHotLimitSettings.LIZ.getValue()).booleanValue() || !this.LIZLLL.LIZIZ) && aweme != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) != null && (splashInfo = awemeRawAdLIZIZ.getSplashInfo()) != null && (skipInfo = splashInfo.getSkipInfo()) != null && (slideSkipInfo = skipInfo.getSlideSkipInfo()) != null) {
            AwemeSplashGestureMask awemeSplashGestureMask = (AwemeSplashGestureMask) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(awemeSplashMask, R.id.bi9);
            awemeSplashGestureMask.setVisibility(0);
            awemeSplashGestureMask.d = UnitUtils.dp2px(slideSkipInfo.getSlideDistance());
            if (slideSkipInfo.isEnableFullscreen()) {
                ViewGroup.LayoutParams layoutParams = awemeSplashGestureMask.getLayoutParams();
                layoutParams.height = -1;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(awemeSplashGestureMask, layoutParams);
            } else {
                TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(awemeSplashGestureMask, R.id.yjw);
                textView.setVisibility(0);
                textView.setText(slideSkipInfo.getSlideText());
                ((ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(awemeSplashGestureMask, R.id.yjv)).setVisibility(0);
                try {
                    iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(slideSkipInfo.getBackgroundColor());
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.com1.spl.co.mas.awe118", "incon", "java/lang/Exception", ProfileManager.VERSION);
                    iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = 637534208;
                }
                awemeSplashGestureMask.setBackgroundColor(iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor);
                ViewGroup.LayoutParams layoutParams2 = awemeSplashGestureMask.getLayoutParams();
                layoutParams2.height = UnitUtils.dp2px(slideSkipInfo.getHeight());
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(awemeSplashGestureMask, layoutParams2);
            }
            awemeSplashGestureMask.setSlideUpListener(new ALambdaS981S0100000_44(this, 1));
        }
    }

    public static void LJIJJ(ShowState showState, String str, Integer num, String str2, int i) {
        AwemeSplashMask awemeSplashMask;
        Integer num2 = num;
        String str3 = null;
        if ((i & 2) != 0) {
            num2 = null;
        }
        if ((i & 4) == 0) {
            str3 = str2;
        }
        showState.getClass();
        if (!Intrinsics.areEqual(str, "fast_transit") && (awemeSplashMask = showState.LJIJ) != null) {
            awemeSplashMask.setEnabled(false);
        }
        showState.LJ.LJIIIIZZ(new C18V8(str, showState.LJIJ, showState.LJIJJ, showState.LJJ, num2, str3));
    }
}
