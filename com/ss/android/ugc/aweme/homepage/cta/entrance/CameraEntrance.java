package com.ss.android.ugc.aweme.homepage.cta.entrance;

import X.C0XW1;
import X.C1147150fqg;
import X.C1147560frL;
import X.C1147570frM;
import X.C20517915Ag;
import X.C2052307uA;
import X.C2052407uB;
import X.C20524115Cq;
import X.C2209831BUc;
import X.C509470Jri;
import X.C788130Up6;
import X.InterfaceC1138260fcL;
import X.InterfaceC1147510frG;
import X.InterfaceC1147540frJ;
import X.InterfaceC1676770tcu;
import X.InterfaceC827380WQz;
import X.InterfaceC853660XUb;
import X.RunnableC1147500frF;
import X.RunnableC1147580frN;
import Y.AConsumerS112S0100000_25;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.os.Handler;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.goldbooster_api.IHomeEntranceMobService;
import com.ss.android.ugc.aweme.goldbooster_api.dummy.ShortVideoTaskDummyServiceImpl;
import com.ss.android.ugc.aweme.homepage.cta.entrance.CameraEntrance;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.aweme.main.experiment.ScreenInBurnStrategyV6Experiment;
import com.ss.android.ugc.aweme.tool.view.IToolGuideDialogFragment;
import com.ss.android.ugc.aweme.tool.view.impl.defaultimpl.ToolGuideDialogFragmentDefaultImpl;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.camera.sdk.BuildConfig;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import java.util.HashMap;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS323S0000000_25;
import kotlin.jvm.internal.AFLambdaS383S0000000_25;
import kotlin.jvm.internal.ALambdaS856S0100000_25;
import kotlin.jvm.internal.ALambdaS909S0100000_25;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import t.TimonTransmit;

/* loaded from: classes19.dex */
public final class CameraEntrance extends C20517915Ag implements InterfaceC1138260fcL {
    public final Lazy c;
    public InterfaceC1147540frJ d;
    public InterfaceC1147510frG e;
    public final Lazy f;
    public final Lazy g;
    public Disposable h;
    public final RunnableC1147500frF i;

    @Override // X.C20517915Ag
    public final String LJ() {
        return "拍摄";
    }

    @Override // X.InterfaceC1138260fcL
    public final void KB0() {
        View viewLJIILJJIL = LJIILJJIL();
        if (viewLJIILJJIL != null) {
            TimonTransmit.android_view_View_post(viewLJIILJJIL, new RunnableC1147580frN(this));
        }
    }

    public final FragmentActivity LJIILIIL() {
        Context context = this.a.LIZ;
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        return (FragmentActivity) context;
    }

    public final C1147150fqg LJIILL() {
        return (C1147150fqg) this.f.getValue();
    }

    @Override // X.InterfaceC1138260fcL
    public final boolean ir() {
        InterfaceC1147510frG interfaceC1147510frG = this.e;
        if (interfaceC1147510frG != null) {
            interfaceC1147510frG.isShowing();
            return false;
        }
        return false;
    }

    @Override // X.InterfaceC1138260fcL
    public final boolean v90() {
        InterfaceC1147540frJ interfaceC1147540frJ = this.d;
        if (interfaceC1147540frJ != null) {
            interfaceC1147540frJ.isShowing();
            return false;
        }
        return false;
    }

    @Override // X.C20517915Ag, X.InterfaceC2254871D7i
    public final C20524115Cq LIZ() {
        return new C20524115Cq(R.drawable.__res_0x7f082438, R.drawable.__res_0x7f082439, false, ScreenInBurnStrategyV6Experiment.LIZ(), 16);
    }

    public final View LJIILJJIL() {
        InterfaceC853660XUb topCornerAbility = EzHomePage.getTopCornerAbility();
        if (topCornerAbility != null) {
            return topCornerAbility.PB0(LJI());
        }
        return null;
    }

    public final View LJIIZILJ() {
        InterfaceC853660XUb topCornerAbility = EzHomePage.getTopCornerAbility();
        if (topCornerAbility != null) {
            return topCornerAbility.z1(LJI());
        }
        return null;
    }

    public final Aweme getAweme() {
        C788130Up6 c788130Up6 = C788130Up6.LIZ;
        FragmentActivity fragmentActivityLJIILIIL = LJIILIIL();
        c788130Up6.getClass();
        InterfaceC1676770tcu interfaceC1676770tcu = (InterfaceC1676770tcu) C788130Up6.LJFF(InterfaceC1676770tcu.class, fragmentActivityLJIILIIL);
        if (interfaceC1676770tcu != null) {
            return interfaceC1676770tcu.getCurrentAweme();
        }
        return null;
    }

    @Override // X.C20517915Ag
    public final void LJIIIZ() {
        EventBusWrapper.unregister(this);
        C788130Up6.LIZ.getClass();
        C788130Up6.LJIIIIZZ(InterfaceC1138260fcL.class, this);
        InterfaceC1147540frJ interfaceC1147540frJ = this.d;
        if (interfaceC1147540frJ != null) {
            interfaceC1147540frJ.LIZ();
        }
        this.d = null;
        InterfaceC1147510frG interfaceC1147510frG = this.e;
        if (interfaceC1147510frG != null) {
            interfaceC1147510frG.LIZ();
        }
        this.e = null;
        QmiHandler.removeCallbacks2((Handler) this.g.getValue(), this.i);
    }

    @Override // X.C20517915Ag
    public final void LJIIIIZZ() {
        EventBusWrapper.register(this);
        C788130Up6 c788130Up6 = C788130Up6.LIZ;
        FragmentActivity fragmentActivityLJIILIIL = LJIILIIL();
        c788130Up6.getClass();
        C788130Up6.LIZ(InterfaceC1138260fcL.class, this, fragmentActivityLJIILIIL);
        ((IHomeEntranceMobService) this.c.getValue()).mobEntranceTopRightEvent("home_page_camera");
        C2052307uA c2052307uA = (C2052307uA) ViewModelProviders.of(LJIILIIL()).get(C2052307uA.class);
        c2052307uA.a.observe(this.a.LIZ().getViewLifecycleOwner(), new C509470Jri(new ALambdaS909S0100000_25(this, BuildConfig.VERSION_CODE)));
        C2052407uB c2052407uB = (C2052407uB) ViewModelProviders.of(LJIILIIL()).get(C2052407uB.class);
        c2052407uB.a.observe(this.a.LIZ().getViewLifecycleOwner(), new C509470Jri(new ALambdaS909S0100000_25(this, 122)));
    }

    public final void LJIJ(boolean z) {
        InterfaceC853660XUb topCornerAbility = EzHomePage.getTopCornerAbility();
        if (topCornerAbility != null) {
            if (z) {
                topCornerAbility.bf1(LJI(), "CameraEntrance-setGoldBadgeVisibility", null);
            } else {
                topCornerAbility.p91(LJI(), "CameraEntrance-setGoldBadgeVisibility");
            }
        }
    }

    @Subscribe
    public final void onShotExcitationGuideShowEvent(C1147570frM event) {
        Intrinsics.checkNotNullParameter(event, "event");
        ALog.i("CameraEntrance", "onShotExcitationGuideShowEvent is called.");
        ((Handler) this.g.getValue()).postDelayed(this.i, PageSessionHandleDelay.DEFAULT);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v10, types: [X.0frF] */
    public CameraEntrance(C0XW1 entranceContext) {
        super(entranceContext);
        Intrinsics.checkNotNullParameter(entranceContext, "entranceContext");
        this.c = LazyKt__LazyJVMKt.lazy(AFLambdaS323S0000000_25.get$arr$(317));
        this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS856S0100000_25(this, 197));
        this.g = LazyKt__LazyJVMKt.lazy((CameraEntrance$handler$2) new Function0<Handler>() { // from class: com.ss.android.ugc.aweme.homepage.cta.entrance.CameraEntrance$handler$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Handler invoke() {
                TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                QmiHandler.setName2(transmitHandler, "CameraEntrance$handler$2_invoke");
                return transmitHandler;
            }
        });
        this.i = new Runnable() { // from class: X.0frF
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                View viewLJIIZILJ;
                View viewLJIILJJIL;
                if (this.a.LJIILL().f && (viewLJIIZILJ = this.a.LJIIZILJ()) != null && viewLJIIZILJ.getVisibility() == 0 && (viewLJIILJJIL = this.a.LJIILJJIL()) != null && viewLJIILJJIL.getVisibility() == 0) {
                    this.a.LJIJ(true);
                    CameraEntrance cameraEntrance = this.a;
                    cameraEntrance.getClass();
                    ALog.i("CameraEntrance", "startRecordTime is called.");
                    cameraEntrance.h = Observable.interval(3600L, TimeUnit.SECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS112S0100000_25((Function1) new ALambdaS909S0100000_25(cameraEntrance, 123), 77), new AConsumerS112S0100000_25((Function1) AFLambdaS383S0000000_25.get$arr$(393), 77));
                }
            }
        };
    }

    @Override // X.InterfaceC1138260fcL
    public final void Pk0(String enterFrom) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        if (!TextUtils.isEmpty(enterFrom) && Intrinsics.areEqual("task_tool_entrance", enterFrom)) {
            IToolGuideDialogFragment iToolGuideDialogFragmentCreateIToolGuideDialogFragmentbyMonsterPlugin = ToolGuideDialogFragmentDefaultImpl.createIToolGuideDialogFragmentbyMonsterPlugin(false);
            iToolGuideDialogFragmentCreateIToolGuideDialogFragmentbyMonsterPlugin.setShotClickListener(new InterfaceC827380WQz() { // from class: X.0frI
            });
            iToolGuideDialogFragmentCreateIToolGuideDialogFragmentbyMonsterPlugin.show(LJIILIIL());
        }
    }

    @Subscribe
    public final void onShotExcitationGuideDismissEvent(C1147560frL event) {
        Intrinsics.checkNotNullParameter(event, "event");
        ALog.i("CameraEntrance", "onShotExcitationGuideDismissEvent is called.");
        LJIJ(false);
        QmiHandler.removeCallbacks2((Handler) this.g.getValue(), this.i);
        Disposable disposable = this.h;
        if (disposable != null) {
            disposable.dispose();
        }
        this.h = null;
    }

    @Override // X.C20517915Ag, X.InterfaceC2254871D7i
    public final void LIZLLL(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        if (NoDoubleClickUtils.LIZ(view, 300L)) {
            return;
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("video_shoot_click", new HashMap(), "com.ss.android.ugc.aweme.homepage.cta.entrance.CameraEntrance", "com.ss.android.ugc.aweme.homepage.cta.entrance.CameraEntrance", "onEntranceClick", "(Landroid/view/View;)V", "0");
        if (ComplianceServiceProvider.teenModeService().isInTeenagerModeNewVersion()) {
            DmtToast.makeNeutralToast(AppContextManager.INSTANCE.getApplicationContext(), R.string.__res_0x7f115663).show();
            return;
        }
        InterfaceC1147540frJ interfaceC1147540frJ = this.d;
        if (interfaceC1147540frJ != null) {
            interfaceC1147540frJ.isShowing();
        }
        ShortVideoTaskDummyServiceImpl.LIZ().recordClickShortVideo();
        C2209831BUc.LJ();
    }

    @Override // X.C20517915Ag, X.InterfaceC2254871D7i
    public final boolean LIZJ(MotionEvent motionEvent, View view) {
        ObjectAnimator objectAnimatorOfFloat;
        Intrinsics.checkNotNullParameter(view, "view");
        Integer numValueOf = null;
        if (motionEvent != null) {
            numValueOf = Integer.valueOf(motionEvent.getAction());
        }
        if (numValueOf != null) {
            if (numValueOf.intValue() == 0) {
                objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "alpha", 1.0f, 0.5f);
            } else {
                if (numValueOf.intValue() != 1 && numValueOf.intValue() != 3) {
                    return false;
                }
                objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "alpha", 0.5f, 1.0f);
            }
            if (objectAnimatorOfFloat != null) {
                objectAnimatorOfFloat.setDuration(100L);
                objectAnimatorOfFloat.start();
                return false;
            }
            return false;
        }
        return false;
    }
}
