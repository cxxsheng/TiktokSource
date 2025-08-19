package com.ss.android.ugc.aweme.servicimpl.aicreation.camera;

import X.AbstractActivityC706820RhF;
import X.C0GR3;
import X.C0GR4;
import X.C0GX3;
import X.C0R1H;
import X.C0R7M;
import X.C0RB7;
import X.C0RBC;
import X.C0RSK;
import X.C0RXU;
import X.C0RZJ;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C1496380ovx;
import X.C2274291DtI;
import X.C2311791FUg;
import X.C2317371Fga;
import X.C500380Jd3;
import X.C683750Ql8;
import X.C683760Ql9;
import X.C690170QvU;
import X.C704300RdB;
import X.InterfaceC419010GOi;
import X.InterfaceC682600QjH;
import X.InterfaceC688550Qss;
import android.app.Application;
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
import com.ss.android.ugc.aweme.aicreation.lora.model.AICreationLoraBusinessParams;
import com.ss.android.ugc.aweme.aicreation.lora.model.AICreationLoraMobParams;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.legoImp.task.backgroundstate.BackgroundStateDetectUtil;
import com.ss.android.ugc.aweme.property.EnableLargeTransaction;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.aigc.AIGCCameraData;
import com.ss.android.ugc.aweme.shortvideo.aigc.AIGCData;
import com.ss.android.ugc.aweme.shortvideo.model.RecordPresetResource;
import com.ss.android.ugc.tools.large.transaction.LargeTransaction;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS464S0000000_50;
import kotlin.jvm.internal.ALambdaS482S0200000_9;
import kotlin.jvm.internal.ALambdaS489S0200000_16;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class AIGCCameraActivity extends AbstractActivityC706820RhF implements C0GX3 {
    public ShortVideoContext j;
    public AIGCData k;
    public AICreationLoraBusinessParams l;

    /* renamed from: m, reason: collision with root package name */
    public AICreationLoraMobParams f12230m;
    public InterfaceC682600QjH o;
    public View p;
    public final Lazy n = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 412));
    public final List<C0GR4> q = new ArrayList();
    public final List<C0GR3> r = new ArrayList();

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onPause() {
        super.onPause();
        ((C0R1H) this.n.getValue()).Kt0(false);
    }

    @Override // X.AbstractActivityC706820RhF, com.ss.android.ugc.aweme.adaptation.AbsActivityAdaptationActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        C690170QvU.LIZIZ(null);
        if (EnableLargeTransaction.LIZ()) {
            LargeTransaction.LIZ.getClass();
            LargeTransaction.LIZ(this);
        }
    }

    @Override // X.AbstractActivityC706820RhF, com.ss.android.ugc.aweme.adaptation.AbsActivityAdaptationActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
    }

    @Override // X.AbstractActivityC706820RhF, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
    }

    @Override // X.AbstractActivityC706820RhF
    public final void n4() {
        ObjectContainer objectContainerLJII = AlsDSLKt.LJII(this);
        if (objectContainerLJII != null) {
            Object objLJII = objectContainerLJII.LJII(null, InterfaceC419010GOi.class);
            Intrinsics.checkNotNullExpressionValue(objLJII, "this.get(ALSInternalLazy…ApiComponent::class.java)");
            C0RZJ c0rzj = (C0RZJ) ((InterfaceC419010GOi) objLJII).B41(InterfaceC688550Qss.class);
            if (c0rzj != null) {
                c0rzj.Mi();
            }
        }
    }

    @Override // X.AbstractActivityC706820RhF, com.ss.android.ugc.aweme.adaptation.AbsActivityAdaptationActivity, com.ss.android.ugc.aweme.adaptation.singlecreation.SCreationPreventionActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ser1.aic.cam1.AIGCCameraActivity", "com_ss_android_ugc_aweme_servicimpl_aicreation_camera_AIGCCameraActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.ser1.aic.cam1.AIGCCameraActivity", "com_ss_android_ugc_aweme_servicimpl_aicreation_camera_AIGCCameraActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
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

    @Override // com.ss.android.ugc.aweme.adaptation.AbsActivityAdaptationActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onSaveInstanceState(Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
        super.onSaveInstanceState(outState);
        outState.remove("android:fragments");
        ShortVideoContext shortVideoContext = this.j;
        if (shortVideoContext == null) {
            Intrinsics.throwUninitializedPropertyAccessException("shortVideoContext");
            shortVideoContext = null;
        }
        outState.putParcelable("save_state_short_video_context", shortVideoContext);
        outState.putSerializable("save_state_aigc_camera_creation", this.k);
        if (EnableLargeTransaction.LIZ()) {
            LargeTransaction largeTransaction = LargeTransaction.LIZ;
            getIntent();
            largeTransaction.getClass();
            LargeTransaction.LJIIL(this, outState);
        }
    }

    @Override // X.AbstractActivityC706820RhF
    public final void q4(boolean z) {
        ObjectContainer objectContainerLJII = AlsDSLKt.LJII(this);
        if (objectContainerLJII != null) {
            Object objLJII = objectContainerLJII.LJII(null, InterfaceC419010GOi.class);
            Intrinsics.checkNotNullExpressionValue(objLJII, "this.get(ALSInternalLazy…ApiComponent::class.java)");
            C0RZJ c0rzj = (C0RZJ) ((InterfaceC419010GOi) objLJII).B41(InterfaceC688550Qss.class);
            if (c0rzj != null) {
                c0rzj.Di(z);
            }
        }
    }

    /* JADX WARN: Type inference failed for: r4v2, types: [X.0RBC] */
    @Override // X.AbstractActivityC706820RhF, com.ss.android.ugc.aweme.adaptation.AbsActivityAdaptationActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        AIGCCameraData loraCamera;
        AIGCData aIGCData;
        AIGCData aIGCData2;
        String name = AIGCCameraActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        Application application = getApplication();
        Intrinsics.checkNotNullExpressionValue(application, "getApplication(...)");
        C704300RdB.LIZ(application);
        C2317371Fga.LIZ = (Application) getApplicationContext();
        C2317371Fga.LIZLLL(true);
        C2317371Fga.LJ();
        if (EnableLargeTransaction.LIZ()) {
            LargeTransaction.LIZ.LJ(this, getIntent(), bundle);
        }
        InterfaceC682600QjH interfaceC682600QjH = null;
        if (bundle != null) {
            Serializable serializable = bundle.getSerializable("save_state_aigc_camera_creation");
            if (serializable instanceof AIGCData) {
                aIGCData2 = (AIGCData) serializable;
            } else {
                aIGCData2 = null;
            }
            this.k = aIGCData2;
            ShortVideoContext shortVideoContext = (ShortVideoContext) bundle.getParcelable("save_state_short_video_context");
            if (shortVideoContext != null) {
                this.j = shortVideoContext;
            }
        }
        if (this.k == null) {
            Serializable serializableExtra = getIntent().getSerializableExtra("extra_aigc_creation");
            if (serializableExtra instanceof AIGCData) {
                aIGCData = (AIGCData) serializableExtra;
            } else {
                aIGCData = null;
            }
            this.k = aIGCData;
        }
        if (this.l == null) {
            this.l = (AICreationLoraBusinessParams) getIntent().getParcelableExtra("ai_creation_lora_business_params");
        }
        if (this.f12230m == null) {
            this.f12230m = (AICreationLoraMobParams) getIntent().getParcelableExtra("ai_creation_lora_mob_params");
        }
        if (this.j == null) {
            ShortVideoContext shortVideoContextLIZIZ = C0RXU.LIZIZ(getIntent());
            if (!((Boolean) AICreationLoraCameraDisableEffect.LIZ.getValue()).booleanValue()) {
                shortVideoContextLIZIZ.U = true;
                shortVideoContextLIZIZ.L1 = new RecordPresetResource((String) AIGCLoraCameraEffect.LIZ.getValue(), null, null, null, null, null, null, null, null, null, null, null);
            }
            String str = shortVideoContextLIZIZ.F;
            if (str == null || str.length() == 0) {
                shortVideoContextLIZIZ.LJJJJZI(C500380Jd3.LIZ());
            }
            AIGCData aIGCData3 = shortVideoContextLIZIZ.V6;
            if (aIGCData3 == null) {
                aIGCData3 = new AIGCData(new AIGCCameraData(Boolean.TRUE), null);
            }
            shortVideoContextLIZIZ.V6 = aIGCData3;
            AIGCCameraData loraCamera2 = aIGCData3.getLoraCamera();
            if (loraCamera2 == null) {
                loraCamera2 = new AIGCCameraData(Boolean.TRUE);
            }
            aIGCData3.setLoraCamera(loraCamera2);
            AIGCData aIGCData4 = shortVideoContextLIZIZ.V6;
            if (aIGCData4 != null && (loraCamera = aIGCData4.getLoraCamera()) != null) {
                loraCamera.setFromAIGCCamera(Boolean.TRUE);
            }
            this.j = shortVideoContextLIZIZ;
            this.k = shortVideoContextLIZIZ.V6;
        }
        C683760Ql9.LIZ(C683750Ql8.LIZJ(this), this);
        C0RB7.LIZ = true;
        C2274291DtI.LIZ(this, new ALambdaS482S0200000_9(this, C2311791FUg.LIZJ(null, new C0R7M(), AFLambdaS464S0000000_50.get$arr$(6)), 65));
        AlsDSLKt.LIZ(this, new ALambdaS489S0200000_16(this, (C0RBC) new C0RSK() { // from class: X.0RBC
            public int LIZ = 1;

            @Override // X.C0RSK
            public final Integer getDefaultCameraFacing() {
                return Integer.valueOf(this.LIZ);
            }

            @Override // X.C0RSK
            public final void LIZ(int i) {
                this.LIZ = i;
            }
        }, 171));
        ObjectContainer objectContainerLJII = AlsDSLKt.LJII(this);
        if (objectContainerLJII != null) {
            interfaceC682600QjH = (InterfaceC682600QjH) objectContainerLJII.LJIILIIL(null, InterfaceC682600QjH.class);
        }
        this.o = interfaceC682600QjH;
        this.p = ((C0R1H) this.n.getValue()).G();
        super.onCreate(bundle);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(getWindow(), 128);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d00c9);
        if (((C0R1H) this.n.getValue()).zs()) {
            ((C0R1H) this.n.getValue()).Ot0(C1496380ovx.LIZ("bpea-camera_tools_poi_record_wide_mode"), false);
        }
        View viewFindViewById = findViewById(R.id.oio);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        ((ViewGroup) viewFindViewById).addView(((C0R1H) this.n.getValue()).Of1().getCkCameraViewLikeFunction().getView());
    }

    @Override // X.AbstractActivityC706820RhF
    public final void l4(boolean z, boolean z2) {
        ObjectContainer objectContainerLJII = AlsDSLKt.LJII(this);
        if (objectContainerLJII != null) {
            Object objLJII = objectContainerLJII.LJII(null, InterfaceC419010GOi.class);
            Intrinsics.checkNotNullExpressionValue(objLJII, "this.get(ALSInternalLazy…ApiComponent::class.java)");
            C0RZJ c0rzj = (C0RZJ) ((InterfaceC419010GOi) objLJII).B41(InterfaceC688550Qss.class);
            if (c0rzj != null) {
                c0rzj.Ci(z, false);
            }
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), AIGCCameraActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyUp(int i, KeyEvent keyEvent) {
        Iterator it = CollectionsKt___CollectionsKt.reversed(this.r).iterator();
        while (it.hasNext()) {
            if (((C0GR3) it.next()).onKeyDown(i, keyEvent)) {
                return true;
            }
        }
        return super.onKeyUp(i, keyEvent);
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public final void onActivityResult(int i, int i2, Intent intent) {
        boolean zPush = SceneContextTracker.push(this, "onActivityResult", "activity");
        if (BackgroundStateDetectUtil.INSTANCE.isInit()) {
            BackgroundStateDetectUtil.callOnActivityResult("AIGCCameraActivity");
        }
        Iterator it = CollectionsKt___CollectionsKt.reversed(this.q).iterator();
        while (true) {
            if (it.hasNext()) {
                if (((C0GR4) it.next()).onActivityResult(i, i2, intent)) {
                    break;
                }
            } else {
                super.onActivityResult(i, i2, intent);
                break;
            }
        }
        SceneContextTracker.pop(zPush);
    }
}
