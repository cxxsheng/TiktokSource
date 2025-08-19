package com.ss.android.ugc.aweme.ecommerce.im.record;

import X.AbstractActivityC706820RhF;
import X.C0GR3;
import X.C0GR4;
import X.C0GX3;
import X.C0R1H;
import X.C0R7M;
import X.C0RB7;
import X.C0RBA;
import X.C0RSK;
import X.C0RXU;
import X.C0RZK;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C1339120kqJ;
import X.C1DRD;
import X.C1G59;
import X.C2274291DtI;
import X.C2311791FUg;
import X.C2311801FUh;
import X.C2317371Fga;
import X.C500380Jd3;
import X.C683660Qkz;
import X.C690170QvU;
import X.C690300Qvh;
import X.C695300R8z;
import X.C702360Ra3;
import X.C704300RdB;
import X.C706790RhC;
import X.InterfaceC428000Gjb;
import X.InterfaceC682590QjG;
import X.InterfaceC687550QrG;
import X.InterfaceC692890Qzs;
import Y.ACListenerS247S0200000_12;
import Y.ACListenerS543S0100000_16;
import Y.AObjectS286S0100000_16;
import Y.AObjectS296S0000000_16;
import android.app.Application;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import com.GlobalProxyLancet;
import com.bytedance.als.dsl.AlsDSLKt;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.adaptation.AVScreenAdaptPresenter;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.legoImp.task.backgroundstate.BackgroundStateDetectUtil;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.permission.CreativePermissionManager;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleDialogFactory;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS371S0000000_16;
import kotlin.jvm.internal.AFLambdaS464S0000000_50;
import kotlin.jvm.internal.ALambdaS489S0200000_16;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes9.dex */
public final class ECommerceIMRecordActivity extends AbstractActivityC706820RhF implements C0GX3 {
    public ShortVideoContext j;
    public boolean k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f9659m;
    public C0RZK n;
    public final Lazy o = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 264));
    public final Lazy p = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 267));
    public final List<C0GR4> q = new ArrayList();
    public final List<C0GR3> r = new ArrayList();

    @Override // X.AbstractActivityC706820RhF, com.ss.android.ugc.aweme.adaptation.AbsActivityAdaptationActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        C690170QvU.LIZIZ(null);
    }

    @Override // com.ss.android.ugc.aweme.adaptation.singlecreation.SCreationPreventionActivity, android.app.Activity
    public final void finish() {
        super.finish();
        overridePendingTransition(0, R.anim.bottom_out);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public final void onBackPressed() {
        InterfaceC682590QjG interfaceC682590QjG;
        ObjectContainer objectContainerLJII = AlsDSLKt.LJII(this);
        if (objectContainerLJII != null && (interfaceC682590QjG = (InterfaceC682590QjG) objectContainerLJII.LJII(null, C0RZK.class)) != null && interfaceC682590QjG.onBackPressed()) {
            return;
        }
        super.onBackPressed();
    }

    @Override // X.AbstractActivityC706820RhF, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
    }

    @Override // X.AbstractActivityC706820RhF
    public final void n4() {
        int iLIZ = C706790RhC.LIZ(this);
        AVScreenAdaptPresenter aVScreenAdaptPresenter = AVScreenAdaptPresenter.LIZ;
        int iLJIIIIZZ = aVScreenAdaptPresenter.LJIIIIZZ();
        if (iLJIIIIZZ != 0 && iLIZ != iLJIIIIZZ) {
            AVScreenAdaptPresenter.LIZIZ.storeInt("key_navibar_height", iLIZ);
            aVScreenAdaptPresenter.LJFF(iLIZ);
        }
        ObjectContainer objectContainerLJII = AlsDSLKt.LJII(this);
        if (objectContainerLJII != null) {
            Object objLJII = objectContainerLJII.LJII(null, InterfaceC687550QrG.class);
            Intrinsics.checkNotNullExpressionValue(objLJII, "get(...)");
            aVScreenAdaptPresenter.LIZJ(576, 1024, ((C0R1H) objLJII).G());
        }
    }

    @Override // X.AbstractActivityC706820RhF, com.ss.android.ugc.aweme.adaptation.AbsActivityAdaptationActivity, com.ss.android.ugc.aweme.adaptation.singlecreation.SCreationPreventionActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.eco1.i.rec.ECommerceIMRecordActivity", "com_ss_android_ugc_aweme_ecommerce_im_record_ECommerceIMRecordActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.eco1.i.rec.ECommerceIMRecordActivity", "com_ss_android_ugc_aweme_ecommerce_im_record_ECommerceIMRecordActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // X.AbstractActivityC706820RhF, com.ss.android.ugc.aweme.adaptation.AbsActivityAdaptationActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
        if (!CreativePermissionManager.LJ(4, getApplicationContext())) {
            ALambdaS847S0100000_16 aLambdaS847S0100000_16 = new ALambdaS847S0100000_16(this, 265);
            ALambdaS847S0100000_16 aLambdaS847S0100000_162 = new ALambdaS847S0100000_16(this, 266);
            if (C683660Qkz.LIZ == null) {
                C1DRD c1drd = new C1DRD();
                c1drd.LIZ.LIZ = getApplicationContext().getString(R.string.__res_0x7f1166ad);
                c1drd.LIZ(getApplicationContext().getString(R.string.__res_0x7f110fb6), new ACListenerS543S0100000_16(aLambdaS847S0100000_16, 29));
                c1drd.LIZIZ(getApplicationContext().getString(R.string.__res_0x7f111e84), new ACListenerS247S0200000_12(this, aLambdaS847S0100000_162, 9));
                c1drd.LIZ.LJIJJ = new DialogInterface.OnDismissListener() { // from class: X.0Ql1
                    @Override // android.content.DialogInterface.OnDismissListener
                    public final void onDismiss(DialogInterface dialogInterface) {
                        C683660Qkz.LIZ = null;
                    }
                };
                C683660Qkz.LIZ = CreativeStyleDialogFactory.LIZ(this, 1601, c1drd);
            }
            InterfaceC428000Gjb interfaceC428000Gjb = C683660Qkz.LIZ;
            if (interfaceC428000Gjb != null && !isFinishing() && !interfaceC428000Gjb.isShowing()) {
                try {
                    interfaceC428000Gjb.show();
                    C702360Ra3.LIZ(interfaceC428000Gjb.LIZIZ());
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.eco1.i.uti.eco54", "schcampegudi", "java/lang/Exception", ProfileManager.VERSION);
                    C1G59.LJI(C1339120kqJ.LIZIZ, e.toString());
                }
            }
        }
    }

    @Override // X.C0GX3
    public final void LJJIJIIJIL(C0GR3 listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        ((ArrayList) this.r).remove(listener);
    }

    @Override // X.C0GX3
    public final void LJJLIL(C0GR3 listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        ((ArrayList) this.r).add(listener);
    }

    @Override // X.C0GX3
    public final void LJL(C0GR3 listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        ((ArrayList) this.r).add(0, listener);
    }

    @Override // X.C0GX3
    public final void LLIIZ(C0GR4 listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        ((ArrayList) this.q).add(listener);
    }

    @Override // X.C0GX3
    public final void X(C0GR4 listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        ((ArrayList) this.q).remove(listener);
    }

    @Override // X.AbstractActivityC706820RhF
    public final void q4(boolean z) {
        this.k = z;
        C0RZK c0rzk = this.n;
        if (c0rzk != null) {
            c0rzk.setTopMargin(z);
        }
    }

    /* JADX WARN: Type inference failed for: r2v3, types: [X.0RBA] */
    @Override // X.AbstractActivityC706820RhF, com.ss.android.ugc.aweme.adaptation.AbsActivityAdaptationActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        String name = ECommerceIMRecordActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(getWindow(), 128);
        Application application = getApplication();
        Intrinsics.checkNotNullExpressionValue(application, "getApplication(...)");
        C704300RdB.LIZ(application);
        C2317371Fga.LIZ = (Application) getApplicationContext();
        C2317371Fga.LIZLLL(true);
        C2317371Fga.LJ();
        C0RB7.LIZ = true;
        ShortVideoContext shortVideoContextLIZIZ = C0RXU.LIZIZ(getIntent());
        Intrinsics.checkNotNullExpressionValue(shortVideoContextLIZIZ, "createFromIntent(...)");
        String str = shortVideoContextLIZIZ.F;
        if (str == null || StringsKt__StringsKt.isBlank(str)) {
            shortVideoContextLIZIZ.LJJJJZI(C500380Jd3.LIZ());
        }
        shortVideoContextLIZIZ.LJJLJ(getIntent().getIntExtra("key.max.record.duration.seconds", 15) * 1000);
        shortVideoContextLIZIZ.K6 = Boolean.valueOf(getIntent().getBooleanExtra("key.shoot.picture.only", false));
        this.j = shortVideoContextLIZIZ;
        shortVideoContextLIZIZ.L6 = true;
        C2311801FUh c2311801FUhLIZJ = C2311791FUg.LIZJ(null, new C0R7M(), AFLambdaS464S0000000_50.get$arr$(4));
        C690300Qvh.LIZ(this, AFLambdaS371S0000000_16.get$arr$(90));
        C2274291DtI.LIZ(this, new ALambdaS489S0200000_16(this, c2311801FUhLIZJ, 53));
        AlsDSLKt.LIZ(this, new ALambdaS489S0200000_16(this, (C0RBA) new C0RSK() { // from class: X.0RBA
            public int LIZ;

            @Override // X.C0RSK
            public final Integer getDefaultCameraFacing() {
                return Integer.valueOf(this.LIZ);
            }

            @Override // X.C0RSK
            public final void LIZ(int i) {
                this.LIZ = i;
            }
        }, 58));
        super.onCreate(bundle);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d00f4);
        View viewFindViewById = findViewById(R.id.oio);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        ObjectContainer objectContainerLJII = AlsDSLKt.LJII(this);
        Intrinsics.checkNotNull(objectContainerLJII);
        Object objLJII = objectContainerLJII.LJII(null, InterfaceC687550QrG.class);
        Intrinsics.checkNotNullExpressionValue(objLJII, "get(...)");
        ((ViewGroup) viewFindViewById).addView(((C0R1H) objLJII).Of1().getCkCameraViewLikeFunction().getView());
        C0RZK c0rzk = (C0RZK) objectContainerLJII.LJII(null, C0RZK.class);
        this.n = c0rzk;
        c0rzk.setTopMargin(this.k);
        C0RZK c0rzk2 = this.n;
        if (c0rzk2 != null) {
            c0rzk2.relayoutBottomLayout(this.l, this.f9659m);
        }
        ((InterfaceC692890Qzs) this.p.getValue()).zH0().observe(this, new AObjectS286S0100000_16(this, 36));
        C695300R8z.LIZ.observe(this, new AObjectS296S0000000_16(1));
    }

    @Override // X.AbstractActivityC706820RhF
    public final void l4(boolean z, boolean z2) {
        this.l = z;
        this.f9659m = z2;
        C0RZK c0rzk = this.n;
        if (c0rzk != null) {
            c0rzk.relayoutBottomLayout(z, z2);
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), ECommerceIMRecordActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyUp(int i, KeyEvent keyEvent) {
        List<C0GR3> list = this.r;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator<C0GR3> it = list.iterator();
            while (it.hasNext()) {
                if (it.next().onKeyDown(i, keyEvent)) {
                    return true;
                }
            }
        }
        return super.onKeyUp(i, keyEvent);
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public final void onActivityResult(int i, int i2, Intent intent) {
        boolean zPush = SceneContextTracker.push(this, "onActivityResult", "activity");
        if (BackgroundStateDetectUtil.INSTANCE.isInit()) {
            BackgroundStateDetectUtil.callOnActivityResult("ECommerceIMRecordActivity");
        }
        List<C0GR4> list = this.q;
        if ((list instanceof Collection) && ((ArrayList) list).isEmpty()) {
            super.onActivityResult(i, i2, intent);
            if (i != 1234) {
                setResult(i2, intent);
                finish();
            } else {
                setResult(i2, intent);
                finish();
            }
        } else {
            Iterator it = ((ArrayList) list).iterator();
            while (it.hasNext()) {
                if (((C0GR4) it.next()).onActivityResult(i, i2, intent)) {
                    break;
                }
            }
            super.onActivityResult(i, i2, intent);
            if ((i != 1234 || i == 2345) && i2 != 0) {
                setResult(i2, intent);
                finish();
            }
        }
        SceneContextTracker.pop(zPush);
    }
}
