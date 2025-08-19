package com.ss.android.ugc.aweme.ecommerce;

import O.O;
import X.AbstractActivityC706820RhF;
import X.C0GR3;
import X.C0GR4;
import X.C0GX3;
import X.C0R1H;
import X.C0R7M;
import X.C0R90;
import X.C0RB7;
import X.C0RB9;
import X.C0RSK;
import X.C0RXU;
import X.C0RZL;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C1496380ovx;
import X.C1G59;
import X.C2274291DtI;
import X.C2311791FUg;
import X.C2317371Fga;
import X.C418110GKw;
import X.C500380Jd3;
import X.C681490QhU;
import X.C690170QvU;
import X.C704300RdB;
import X.C706790RhC;
import X.InterfaceC682590QjG;
import X.InterfaceC687550QrG;
import X.InterfaceC692890Qzs;
import Y.AObjectS286S0100000_16;
import Y.AObjectS296S0000000_16;
import android.app.Application;
import android.content.Context;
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
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.adaptation.AVScreenAdaptPresenter;
import com.ss.android.ugc.aweme.ecommerce.util.ECommerceTrackData;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.legoImp.task.backgroundstate.BackgroundStateDetectUtil;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.permission.CreativePermissionManager;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS464S0000000_50;
import kotlin.jvm.internal.ALambdaS239S0300000_16;
import kotlin.jvm.internal.ALambdaS44S0210000_16;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* loaded from: classes9.dex */
public final class ECommerceRecordActivity extends AbstractActivityC706820RhF implements C0GX3 {
    public ShortVideoContext j;
    public boolean k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f9651m;
    public boolean n;
    public C0RZL o;
    public ECommerceTrackData r;
    public final Lazy p = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 254));
    public final Lazy q = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 257));
    public final List<C0GR4> s = new ArrayList();

    /* renamed from: t, reason: collision with root package name */
    public final List<C0GR3> f9652t = new ArrayList();

    @Override // X.AbstractActivityC706820RhF, com.ss.android.ugc.aweme.adaptation.AbsActivityAdaptationActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        C690170QvU.LIZIZ(null);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public final void onBackPressed() {
        InterfaceC682590QjG interfaceC682590QjG;
        ObjectContainer objectContainerLJII = AlsDSLKt.LJII(this);
        if (objectContainerLJII != null && (interfaceC682590QjG = (InterfaceC682590QjG) objectContainerLJII.LJII(null, C0RZL.class)) != null && interfaceC682590QjG.onBackPressed()) {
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
        aVScreenAdaptPresenter.LIZJ(576, 1024, ((C0R1H) this.p.getValue()).G());
    }

    @Override // X.AbstractActivityC706820RhF, com.ss.android.ugc.aweme.adaptation.AbsActivityAdaptationActivity, com.ss.android.ugc.aweme.adaptation.singlecreation.SCreationPreventionActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        v4();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.eco1.ECommerceRecordActivity", "com_ss_android_ugc_aweme_ecommerce_ECommerceRecordActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.eco1.ECommerceRecordActivity", "com_ss_android_ugc_aweme_ecommerce_ECommerceRecordActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public final void v4() {
        Context applicationContext = getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        boolean zLJ = CreativePermissionManager.LJ(6, applicationContext);
        Context applicationContext2 = getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext2, "getApplicationContext(...)");
        boolean zLIZLLL = CreativePermissionManager.LIZLLL(6, applicationContext2);
        if (zLJ) {
            this.f9651m = true;
        }
        if (zLIZLLL) {
            this.n = true;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x005d  */
    @Override // X.AbstractActivityC706820RhF, com.ss.android.ugc.aweme.adaptation.AbsActivityAdaptationActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onResume() {
        /*
            r6 = this;
            com.bytedance.android.btm.api.BtmSDK r0 = com.bytedance.android.btm.api.BtmSDK.INSTANCE
            com.bytedance.android.btm.api.inner.IBtmService r0 = r0.getService()
            com.bytedance.android.btm.api.inner.IActivityLifeCycleAopListener r0 = r0.getActivityLifeCycleAopListener()
            r0.onActivityPreResumeAop(r6)
            super.onResume()
            android.content.Intent r1 = r6.getIntent()
            r5 = 0
            if (r1 == 0) goto L5d
            java.lang.String r0 = "params.video.evaluation.scene"
            int r0 = r1.getIntExtra(r0, r5)
            r4 = 1
            if (r0 != r4) goto L5d
        L20:
            android.content.Context r0 = r6.getApplicationContext()
            java.lang.String r3 = "getApplicationContext(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r3)
            r1 = 6
            boolean r2 = com.ss.android.ugc.aweme.shortvideo.permission.CreativePermissionManager.LJ(r1, r0)
            android.content.Context r0 = r6.getApplicationContext()
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r3)
            boolean r1 = com.ss.android.ugc.aweme.shortvideo.permission.CreativePermissionManager.LIZLLL(r1, r0)
            boolean r0 = r6.f9651m
            if (r0 == 0) goto L3f
            if (r2 == 0) goto L47
        L3f:
            if (r4 == 0) goto L5c
            boolean r0 = r6.n
            if (r0 == 0) goto L5c
            if (r1 != 0) goto L5c
        L47:
            r6.f9651m = r5
            r6.n = r5
            kotlin.jvm.internal.ALambdaS847S0100000_16 r2 = new kotlin.jvm.internal.ALambdaS847S0100000_16
            r0 = 255(0xff, float:3.57E-43)
            r2.<init>(r6, r0)
            kotlin.jvm.internal.ALambdaS847S0100000_16 r1 = new kotlin.jvm.internal.ALambdaS847S0100000_16
            r0 = 256(0x100, float:3.59E-43)
            r1.<init>(r6, r0)
            X.C1DSH.LIZ(r6, r2, r1)
        L5c:
            return
        L5d:
            r4 = 0
            goto L20
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.ecommerce.ECommerceRecordActivity.onResume():void");
    }

    @Override // X.C0GX3
    public final void LJJIJIIJIL(C0GR3 listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        ((ArrayList) this.f9652t).remove(listener);
    }

    @Override // X.C0GX3
    public final void LJJLIL(C0GR3 listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        ((ArrayList) this.f9652t).add(listener);
    }

    @Override // X.C0GX3
    public final void LJL(C0GR3 listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        ((ArrayList) this.f9652t).add(0, listener);
    }

    @Override // X.C0GX3
    public final void LLIIZ(C0GR4 listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        ((ArrayList) this.s).add(listener);
    }

    @Override // X.C0GX3
    public final void X(C0GR4 listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        ((ArrayList) this.s).remove(listener);
    }

    @Override // X.AbstractActivityC706820RhF
    public final void q4(boolean z) {
        this.k = z;
        C0RZL c0rzl = this.o;
        if (c0rzl != null) {
            c0rzl.setTopMargin(z);
        }
    }

    @Override // com.ss.android.ugc.aweme.adaptation.AbsActivityAdaptationActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onSaveInstanceState(Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
        super.onSaveInstanceState(outState);
        v4();
        outState.putBoolean("hasCameraPermission", this.f9651m);
        outState.putBoolean("hasRecordPermission", this.n);
    }

    /* JADX WARN: Type inference failed for: r3v4, types: [X.0RB9] */
    @Override // X.AbstractActivityC706820RhF, com.ss.android.ugc.aweme.adaptation.AbsActivityAdaptationActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        Boolean boolValueOf;
        boolean zBooleanValue;
        String stringExtra;
        boolean zBooleanValue2;
        String str;
        String name = ECommerceRecordActivity.class.getName();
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
        if (bundle != null) {
            z = bundle.getBoolean("hasCameraPermission");
        } else {
            z = false;
        }
        this.f9651m = z;
        if (bundle != null) {
            z2 = bundle.getBoolean("hasRecordPermission");
        } else {
            z2 = false;
        }
        this.n = z2;
        Intent intent = getIntent();
        if (intent != null && (intent.getIntExtra("params.shooting.feature.flag", 3) & 255 & 3) == 0) {
            z3 = false;
        } else {
            z3 = true;
        }
        Intent intent2 = getIntent();
        if (intent2 != null && intent2.getIntExtra("params.shooting.pick.video.count", 0) >= 1) {
            z4 = true;
        } else {
            z4 = false;
        }
        Intent intent3 = getIntent();
        if (intent3 != null && intent3.getIntExtra("params.video.evaluation.scene", 0) == 1) {
            z5 = true;
        } else {
            z5 = false;
        }
        Intent intent4 = getIntent();
        if (intent4 != null) {
            intent4.getBooleanExtra("is_from_comment_scene", false);
        }
        Intent intent5 = getIntent();
        if (intent5 != null) {
            boolValueOf = Boolean.valueOf(intent5.getBooleanExtra("prefer_camera_type", false));
        } else {
            boolValueOf = null;
        }
        if (boolValueOf != null) {
            zBooleanValue = boolValueOf.booleanValue();
        } else {
            zBooleanValue = false;
        }
        C681490QhU c681490QhU = new C681490QhU(z5, z4, zBooleanValue);
        Intent intent6 = getIntent();
        try {
            if (intent6 != null) {
                stringExtra = intent6.getStringExtra("track_params");
            } else {
                stringExtra = null;
            }
            JSONObject jSONObject = new JSONObject(stringExtra);
            if (boolValueOf != null) {
                zBooleanValue2 = boolValueOf.booleanValue();
            } else {
                zBooleanValue2 = false;
            }
            if (!zBooleanValue2) {
                str = UGCMonitor.TYPE_PHOTO;
            } else {
                str = UGCMonitor.TYPE_VIDEO;
            }
            String strOptString = jSONObject.optString("EVENT_ORIGIN_FEATURE");
            Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
            String strOptString2 = jSONObject.optString("previous_page");
            Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(...)");
            String strOptString3 = jSONObject.optString("enter_from");
            Intrinsics.checkNotNullExpressionValue(strOptString3, "optString(...)");
            String strOptString4 = jSONObject.optString("page_name");
            Intrinsics.checkNotNullExpressionValue(strOptString4, "optString(...)");
            String strOptString5 = jSONObject.optString("order_id");
            Intrinsics.checkNotNullExpressionValue(strOptString5, "optString(...)");
            this.r = new ECommerceTrackData(str, strOptString, strOptString2, strOptString3, strOptString4, strOptString5);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.eco1.eco34", "ttrap", "java/lang/Exception", ProfileManager.VERSION);
            C1G59.LJIILIIL(C418110GKw.LIZIZ, O.C(" ECommerceIntentConstants toTrackParams ", e.getMessage()));
        }
        ShortVideoContext shortVideoContextLIZIZ = C0RXU.LIZIZ(getIntent());
        Intrinsics.checkNotNullExpressionValue(shortVideoContextLIZIZ, "createFromIntent(...)");
        shortVideoContextLIZIZ.W4 = !z4;
        shortVideoContextLIZIZ.x2 = 19;
        String str2 = shortVideoContextLIZIZ.F;
        if (str2 == null || StringsKt__StringsKt.isBlank(str2)) {
            shortVideoContextLIZIZ.LJJJJZI(C500380Jd3.LIZ());
        }
        this.j = shortVideoContextLIZIZ;
        C2274291DtI.LIZ(this, new ALambdaS239S0300000_16(this, c681490QhU, C2311791FUg.LIZJ(null, new C0R7M(), AFLambdaS464S0000000_50.get$arr$(3)), 19));
        AlsDSLKt.LIZ(this, new ALambdaS44S0210000_16(this, (C0RB9) new C0RSK() { // from class: X.0RB9
            public int LIZ;

            @Override // X.C0RSK
            public final Integer getDefaultCameraFacing() {
                return Integer.valueOf(this.LIZ);
            }

            @Override // X.C0RSK
            public final void LIZ(int i) {
                this.LIZ = i;
            }
        }, z3, 2));
        super.onCreate(bundle);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d33ef);
        View viewFindViewById = findViewById(R.id.oio);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        ViewGroup viewGroup = (ViewGroup) viewFindViewById;
        ObjectContainer objectContainerLJII = AlsDSLKt.LJII(this);
        Intrinsics.checkNotNull(objectContainerLJII);
        Object objLJII = objectContainerLJII.LJII(null, InterfaceC687550QrG.class);
        Intrinsics.checkNotNullExpressionValue(objLJII, "get(...)");
        C0R1H c0r1h = (C0R1H) objLJII;
        if (c0r1h.zs()) {
            c0r1h.Ot0(C1496380ovx.LIZ("bpea-camera_tools_commerce_record_wide_mode"), false);
        }
        viewGroup.addView(c0r1h.Of1().getCkCameraViewLikeFunction().getView());
        C0RZL c0rzl = (C0RZL) objectContainerLJII.LJII(null, C0RZL.class);
        this.o = c0rzl;
        c0rzl.setTopMargin(this.k);
        C0RZL c0rzl2 = this.o;
        if (c0rzl2 != null) {
            c0rzl2.relayoutBottomLayout(this.l, false);
        }
        ((InterfaceC692890Qzs) this.q.getValue()).zH0().observe(this, new AObjectS286S0100000_16(this, 31));
        C0R90.LIZ.observe(this, new AObjectS296S0000000_16(0));
    }

    @Override // X.AbstractActivityC706820RhF
    public final void l4(boolean z, boolean z2) {
        this.l = z;
        C0RZL c0rzl = this.o;
        if (c0rzl != null) {
            c0rzl.relayoutBottomLayout(z, z2);
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), ECommerceRecordActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyUp(int i, KeyEvent keyEvent) {
        List<C0GR3> list = this.f9652t;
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
            BackgroundStateDetectUtil.callOnActivityResult("ECommerceRecordActivity");
        }
        List<C0GR4> list = this.s;
        if ((list instanceof Collection) && ((ArrayList) list).isEmpty()) {
            super.onActivityResult(i, i2, intent);
            if (i2 == -1) {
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
            if (i2 == -1 && (i == 1234 || i == 2345)) {
                setResult(i2, intent);
                finish();
            }
        }
        SceneContextTracker.pop(zPush);
    }
}
