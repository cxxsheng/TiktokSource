package com.ss.android.ugc.aweme.xemoji.record;

import X.C0G5Y;
import X.C0GR3;
import X.C0GR4;
import X.C0GX3;
import X.C0R1H;
import X.C0R7M;
import X.C0RB7;
import X.C0RBD;
import X.C0RKQ;
import X.C0RSK;
import X.C0RXU;
import X.C0RZH;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C1DRD;
import X.C2260271DSc;
import X.C2274291DtI;
import X.C2311791FUg;
import X.C2311801FUh;
import X.C2317371Fga;
import X.C500380Jd3;
import X.C690170QvU;
import X.C692300Qyv;
import X.C704300RdB;
import X.C706790RhC;
import X.InterfaceC682590QjG;
import X.InterfaceC687550QrG;
import X.InterfaceC692890Qzs;
import X.InterfaceC694420R5p;
import Y.ACListenerS543S0100000_16;
import Y.AObjectS286S0100000_16;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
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
import com.ss.android.ugc.aweme.im.service.model.AIEmojiRouteParam;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.legoImp.task.backgroundstate.BackgroundStateDetectUtil;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.permission.CreativePermissionManager;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleDialogFactory;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS464S0000000_50;
import kotlin.jvm.internal.ALambdaS44S0210000_16;
import kotlin.jvm.internal.ALambdaS489S0200000_16;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.ALambdaS94S0400000_16;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes9.dex */
public final class XmojiFaceRecordActivity extends C0RZH implements C0GX3 {
    public ShortVideoContext k;
    public InterfaceC694420R5p l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f13718m;
    public AIEmojiRouteParam p;
    public final Lazy n = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 1104));
    public final Lazy o = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 1103));
    public final List<C0GR4> q = new ArrayList();
    public final List<C0GR3> r = new ArrayList();

    @Override // X.C0RZH, X.AbstractActivityC706820RhF, com.ss.android.ugc.aweme.adaptation.AbsActivityAdaptationActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        C690170QvU.LIZIZ(null);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public final void onBackPressed() {
        InterfaceC682590QjG interfaceC682590QjG;
        ObjectContainer objectContainerLJII = AlsDSLKt.LJII(this);
        if (objectContainerLJII != null && (interfaceC682590QjG = (InterfaceC682590QjG) objectContainerLJII.LJII(null, InterfaceC694420R5p.class)) != null && interfaceC682590QjG.onBackPressed()) {
            return;
        }
        super.onBackPressed();
    }

    @Override // X.AbstractActivityC706820RhF, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
    }

    @Override // X.C0RZH, X.AbstractActivityC706820RhF, com.ss.android.ugc.aweme.adaptation.AbsActivityAdaptationActivity, com.ss.android.ugc.aweme.adaptation.singlecreation.SCreationPreventionActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.xem.rec.XmojiFaceRecordActivity", "com_ss_android_ugc_aweme_xemoji_record_XmojiFaceRecordActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.xem.rec.XmojiFaceRecordActivity", "com_ss_android_ugc_aweme_xemoji_record_XmojiFaceRecordActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // X.AbstractActivityC706820RhF
    public final void n4() {
        FrameLayout.LayoutParams layoutParams;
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
            C0R1H c0r1h = (C0R1H) objLJII;
            aVScreenAdaptPresenter.LIZJ(576, 1024, c0r1h.G());
            ViewGroup.LayoutParams layoutParams2 = c0r1h.G().getLayoutParams();
            if ((layoutParams2 instanceof FrameLayout.LayoutParams) && (layoutParams = (FrameLayout.LayoutParams) layoutParams2) != null) {
                C0RKQ c0rkq = (C0RKQ) objectContainerLJII.LJII(null, C0RKQ.class);
                c0rkq.LIZJ = layoutParams.height;
                c0rkq.LIZIZ = layoutParams.width;
                c0rkq.LIZLLL = layoutParams.topMargin;
                c0rkq.LJ = layoutParams.leftMargin;
            }
        }
    }

    @Override // X.AbstractActivityC706820RhF, com.ss.android.ugc.aweme.adaptation.AbsActivityAdaptationActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
        Context applicationContext = getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        if (!CreativePermissionManager.LJ(7, applicationContext)) {
            CreativePermissionManager.LJJIIJ();
            String string = getString(R.string.__res_0x7f11745f, getString(R.string.__res_0x7f117461));
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            String string2 = getString(R.string.__res_0x7f117466);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            C1DRD c1drd = new C1DRD();
            C2260271DSc c2260271DSc = c1drd.LIZ;
            c2260271DSc.LIZIZ = string;
            c2260271DSc.LIZ = string2;
            c1drd.LIZ(getString(R.string.__res_0x7f11745b), new ACListenerS543S0100000_16(this, 19));
            c1drd.LIZIZ(getString(R.string.__res_0x7f11745e), new ACListenerS543S0100000_16(this, 20));
            c1drd.LIZ.LJIILL = false;
            CreativeStyleDialogFactory.LIZ(this, 1406, c1drd).show();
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
        this.f13718m = z;
        InterfaceC694420R5p interfaceC694420R5p = this.l;
        if (interfaceC694420R5p != null) {
            interfaceC694420R5p.setTopMargin(z);
        }
    }

    /* JADX WARN: Type inference failed for: r6v0, types: [X.0RBD] */
    @Override // X.C0RZH, X.AbstractActivityC706820RhF, com.ss.android.ugc.aweme.adaptation.AbsActivityAdaptationActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        AIEmojiRouteParam aIEmojiRouteParam;
        boolean z;
        String artID;
        String name = XmojiFaceRecordActivity.class.getName();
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
        Intent intent = getIntent();
        C0RKQ c0rkq = new C0RKQ();
        c0rkq.LIZ = true;
        intent.getStringExtra("privacy_hint_url");
        getIntent().getBooleanExtra("xmoji_retake", false);
        Serializable serializableExtra = getIntent().getSerializableExtra("route_param");
        if (serializableExtra instanceof AIEmojiRouteParam) {
            aIEmojiRouteParam = (AIEmojiRouteParam) serializableExtra;
        } else {
            aIEmojiRouteParam = null;
        }
        this.p = aIEmojiRouteParam;
        if (aIEmojiRouteParam != null) {
            z = true;
        } else {
            z = false;
        }
        ShortVideoContext shortVideoContextLIZIZ = C0RXU.LIZIZ(getIntent());
        Intrinsics.checkNotNullExpressionValue(shortVideoContextLIZIZ, "createFromIntent(...)");
        String str = shortVideoContextLIZIZ.F;
        if (str == null || StringsKt__StringsKt.isBlank(str)) {
            shortVideoContextLIZIZ.LJJJJZI(C500380Jd3.LIZ());
        }
        this.k = shortVideoContextLIZIZ;
        if (z) {
            AIEmojiRouteParam aIEmojiRouteParam2 = this.p;
            if (aIEmojiRouteParam2 != null) {
                artID = aIEmojiRouteParam2.getArtID();
            } else {
                artID = null;
            }
            if (TextUtils.isEmpty(artID)) {
                super.onCreate(bundle);
                finish();
                return;
            }
        }
        boolean z2 = c0rkq.LIZ;
        Boolean bool = Boolean.FALSE;
        C692300Qyv c692300Qyv = new C692300Qyv(bool);
        C2274291DtI.LIZ(this, new ALambdaS94S0400000_16(this, (XmojiFaceRecordActivity) c0rkq, (C0RKQ) c692300Qyv, (C692300Qyv<Boolean>) C2311791FUg.LIZJ(null, new C0R7M(), AFLambdaS464S0000000_50.get$arr$(17)), (C2311801FUh) 49));
        AlsDSLKt.LIZ(this, new ALambdaS44S0210000_16(this, (C0RBD) new C0RSK() { // from class: X.0RBD
            public int LIZ = 1;

            @Override // X.C0RSK
            public final Integer getDefaultCameraFacing() {
                return Integer.valueOf(this.LIZ);
            }

            @Override // X.C0RSK
            public final void LIZ(int i) {
                this.LIZ = i;
            }
        }, z2, 22));
        super.onCreate(bundle);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d01a7);
        View viewFindViewById = findViewById(R.id.oio);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        ObjectContainer objectContainerLJII = AlsDSLKt.LJII(this);
        Intrinsics.checkNotNull(objectContainerLJII);
        Object objLJII = objectContainerLJII.LJII(null, InterfaceC687550QrG.class);
        Intrinsics.checkNotNullExpressionValue(objLJII, "get(...)");
        ((ViewGroup) viewFindViewById).addView(((C0R1H) objLJII).Of1().getCkCameraViewLikeFunction().getView());
        InterfaceC694420R5p interfaceC694420R5p = (InterfaceC694420R5p) objectContainerLJII.LJII(null, InterfaceC694420R5p.class);
        this.l = interfaceC694420R5p;
        interfaceC694420R5p.setTopMargin(this.f13718m);
        InterfaceC694420R5p interfaceC694420R5p2 = this.l;
        if (interfaceC694420R5p2 != null) {
            interfaceC694420R5p2.Ee1();
        }
        ((InterfaceC692890Qzs) this.n.getValue()).zH0().observe(this, new AObjectS286S0100000_16(this, 579));
        C0G5Y.LIZ = z;
        if (!C0G5Y.LIZ().getBoolean("xmoji_privacy_confirmed", false)) {
            c692300Qyv.LJFF(bool);
            ALambdaS489S0200000_16 aLambdaS489S0200000_16 = new ALambdaS489S0200000_16(c692300Qyv, (C692300Qyv<Boolean>) this, (XmojiFaceRecordActivity) 391);
            XmojiPrivacyHintDialogFragment xmojiPrivacyHintDialogFragment = new XmojiPrivacyHintDialogFragment();
            xmojiPrivacyHintDialogFragment.setAiEmoji(z);
            xmojiPrivacyHintDialogFragment.setCallback(aLambdaS489S0200000_16);
            xmojiPrivacyHintDialogFragment.show(getSupportFragmentManager(), "XmojiPrivacyHintDialog");
            return;
        }
        c692300Qyv.LJFF(Boolean.TRUE);
    }

    @Override // X.AbstractActivityC706820RhF
    public final void l4(boolean z, boolean z2) {
        InterfaceC694420R5p interfaceC694420R5p = this.l;
        if (interfaceC694420R5p != null) {
            interfaceC694420R5p.Ee1();
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), XmojiFaceRecordActivity.class.getName(), null);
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
            BackgroundStateDetectUtil.callOnActivityResult("XmojiFaceRecordActivity");
        }
        List<C0GR4> list = this.q;
        if ((list instanceof Collection) && ((ArrayList) list).isEmpty()) {
            super.onActivityResult(i, i2, intent);
        } else {
            Iterator it = ((ArrayList) list).iterator();
            while (it.hasNext()) {
                if (((C0GR4) it.next()).onActivityResult(i, i2, intent)) {
                    break;
                }
            }
            super.onActivityResult(i, i2, intent);
        }
        SceneContextTracker.pop(zPush);
    }
}
