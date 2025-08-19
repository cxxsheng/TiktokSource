package com.ss.android.ugc.aweme.test;

import X.AbstractActivityC706820RhF;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C2268221DjV;
import X.C2273661DsH;
import X.C2274291DtI;
import X.C697650RIa;
import X.InterfaceC709770Rm0;
import android.content.Intent;
import android.os.Bundle;
import android.view.KeyEvent;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import com.GlobalProxyLancet;
import com.bytedance.als.dsl.AlsDSLKt;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.spi.ICreativeComponentRegisterService;
import com.ss.android.ugc.aweme.test.TestRootScene;
import java.io.Serializable;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;
import kotlin.jvm.internal.ALambdaS900S0100000_16;
import kotlin.jvm.internal.ALambdaS901S0100000_17;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class ComponentTestActivity extends AbstractActivityC706820RhF {
    public TestRootScene j;
    public ObjectContainer k;
    public VideoPublishEditModel l = new VideoPublishEditModel();

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f13023m = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(878));

    @Override // X.AbstractActivityC706820RhF
    public final void l4(boolean z, boolean z2) {
    }

    @Override // X.AbstractActivityC706820RhF
    public final void n4() {
    }

    @Override // X.AbstractActivityC706820RhF
    public final void q4(boolean z) {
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

    @Override // X.AbstractActivityC706820RhF, com.ss.android.ugc.aweme.adaptation.AbsActivityAdaptationActivity, com.ss.android.ugc.aweme.adaptation.singlecreation.SCreationPreventionActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.tes.ComponentTestActivity", "com_ss_android_ugc_aweme_test_ComponentTestActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.tes.ComponentTestActivity", "com_ss_android_ugc_aweme_test_ComponentTestActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // X.AbstractActivityC706820RhF, com.ss.android.ugc.aweme.adaptation.AbsActivityAdaptationActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        Serializable serializableExtra;
        String name = ComponentTestActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d016d);
        Intent intent = getIntent();
        if (intent != null) {
            serializableExtra = intent.getSerializableExtra("args");
        } else {
            serializableExtra = null;
        }
        Intrinsics.checkNotNull(serializableExtra, "null cannot be cast to non-null type com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel");
        this.l = (VideoPublishEditModel) serializableExtra;
        C697650RIa.LIZ(this).LIZJ = true;
        C2274291DtI.LIZ(this, new ALambdaS901S0100000_17(this, 267));
        AlsDSLKt.LIZ(this, new ALambdaS900S0100000_16(this, 930));
        ObjectContainer objectContainerLJFF = AlsDSLKt.LIZJ(this).LJFF();
        if (objectContainerLJFF != null) {
            this.k = objectContainerLJFF;
            ObjectContainer objectContainer = this.k;
            Intrinsics.checkNotNull(objectContainer);
            ICreativeComponentRegisterService iCreativeComponentRegisterService = (ICreativeComponentRegisterService) this.f13023m.getValue();
            Intrinsics.checkNotNullExpressionValue(iCreativeComponentRegisterService, "<get-componentRegisterService>(...)");
            this.j = new TestRootScene(objectContainer, iCreativeComponentRegisterService);
            C2268221DjV.LIZ().LJJJLIIL().init();
            C2273661DsH c2273661DsH = new C2273661DsH(this, TestRootScene.class);
            c2273661DsH.LIZJ = R.id.z_u_res_0x7f0aab5b;
            c2273661DsH.LJ = new InterfaceC709770Rm0() { // from class: X.0RlC
                @Override // X.InterfaceC709770Rm0
                public final Scene LIZ(ClassLoader classLoader, String str, Bundle bundle2) {
                    Intrinsics.checkNotNullParameter(classLoader, "<unused var>");
                    Intrinsics.checkNotNullParameter(str, "<unused var>");
                    TestRootScene testRootScene = this.LIZ.j;
                    if (testRootScene == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("rootScene");
                        return null;
                    }
                    return testRootScene;
                }
            };
            c2273661DsH.LIZLLL = false;
            c2273661DsH.LIZ();
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), ComponentTestActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }
}
