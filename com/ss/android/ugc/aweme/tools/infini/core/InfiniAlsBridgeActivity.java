package com.ss.android.ugc.aweme.tools.infini.core;

import X.C2273661DsH;
import X.C2274291DtI;
import X.C718040RzL;
import X.C718120RzT;
import X.InterfaceC429780GmT;
import X.InterfaceC709770Rm0;
import android.content.Intent;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import com.GlobalProxyLancet;
import com.bytedance.als.dsl.AlsDSLKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.adaptation.AbsActivityAdaptationActivity;
import com.ss.android.ugc.aweme.legoImp.task.backgroundstate.BackgroundStateDetectUtil;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.tools.infini.core.InfiniALsBridgeParams;
import com.ss.android.ugc.aweme.tools.infini.core.InfiniAlsBridgeActivity;
import com.ss.android.ugc.aweme.tools.infini.core.eventdispatch.ActivityEventComponent;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS362S0000000_9;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.ALambdaS901S0100000_17;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public abstract class InfiniAlsBridgeActivity<T extends InfiniALsBridgeParams> extends AbsActivityAdaptationActivity {
    public Scene e;
    public ActivityEventComponent f;
    public final C718120RzT d = new C718120RzT(new ALambdaS848S0100000_17((InfiniAlsBridgeActivity) this, 486));
    public final Lazy g = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17((InfiniAlsBridgeActivity) this, 485));

    public abstract Scene j4(ObjectContainer objectContainer, T t2);

    @Override // com.ss.android.ugc.aweme.adaptation.AbsActivityAdaptationActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        this.d.getClass();
        C718120RzT.LIZ(this);
    }

    @Override // com.ss.android.ugc.aweme.adaptation.AbsActivityAdaptationActivity, com.ss.android.ugc.aweme.adaptation.singlecreation.SCreationPreventionActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onStop() {
        super.onStop();
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.t.inf.co.InfiniAlsBridgeActivity", "com_ss_android_ugc_aweme_tools_infini_core_InfiniAlsBridgeActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public void k4(Bundle bundle) {
        FrameLayout frameLayout = new FrameLayout(this);
        frameLayout.setId(R.id.container);
        SceneContextHookUtil.setViewInvokePoint(frameLayout, "com.ss.android.ugc.aweme.tools.infini.core.InfiniAlsBridgeActivity.onCreateActivity()");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout, new ViewGroup.LayoutParams(-1, -1));
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, frameLayout);
    }

    @Override // com.ss.android.ugc.aweme.adaptation.AbsActivityAdaptationActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public final void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        ActivityEventComponent activityEventComponent = this.f;
        if (activityEventComponent == null) {
            Intrinsics.throwUninitializedPropertyAccessException("activityEventDispatchApi");
            activityEventComponent = null;
        }
        activityEventComponent.getClass();
        new C718040RzL(activityEventComponent).onNewIntent(intent);
    }

    @Override // com.ss.android.ugc.aweme.adaptation.AbsActivityAdaptationActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onSaveInstanceState(Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
        super.onSaveInstanceState(outState);
        this.d.LJ(this, outState);
        Scene scene = this.e;
        if (scene != null) {
            scene.onSaveInstanceState(outState);
        }
    }

    @Override // android.app.Activity
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        ActivityEventComponent activityEventComponent = this.f;
        if (activityEventComponent == null) {
            Intrinsics.throwUninitializedPropertyAccessException("activityEventDispatchApi");
            activityEventComponent = null;
        }
        activityEventComponent.getClass();
        return new C718040RzL(activityEventComponent).onTouchEvent(motionEvent);
    }

    @Override // com.ss.android.ugc.aweme.adaptation.AbsActivityAdaptationActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        Parcelable parcelableLIZ;
        String name = getClass().getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        this.d.LIZLLL(this, bundle);
        super.onCreate(bundle);
        k4(bundle);
        C2274291DtI.LIZ(this, new ALambdaS901S0100000_17(this, (InfiniAlsBridgeActivity<InfiniALsBridgeParams>) 417));
        AlsDSLKt.LIZ(this, AFLambdaS362S0000000_9.get$arr$(481));
        final ObjectContainer objectContainerLJFF = AlsDSLKt.LIZJ(this).LJFF();
        if (objectContainerLJFF != null) {
            InfiniALsBridgeParams infiniALsBridgeParams = (InfiniALsBridgeParams) this.g.getValue();
            if ((bundle == null || (parcelableLIZ = bundle.getParcelable("creation_data")) == null) && (parcelableLIZ = ((InfiniALsBridgeParams) this.g.getValue()).LIZ()) == null) {
                parcelableLIZ = new CreationData();
            }
            infiniALsBridgeParams.LIZIZ((CreationData) parcelableLIZ);
            C2273661DsH c2273661DsH = new C2273661DsH(this, InfiniPreviewPageScene.class);
            c2273661DsH.LJ = new InterfaceC709770Rm0(this) { // from class: X.0RzQ
                public final /* synthetic */ InfiniAlsBridgeActivity<InfiniALsBridgeParams> LIZ;

                {
                    this.LIZ = this;
                }

                @Override // X.InterfaceC709770Rm0
                public final Scene LIZ(ClassLoader classLoader, String str, Bundle bundle2) {
                    Intrinsics.checkNotNullParameter(classLoader, "<unused var>");
                    Intrinsics.checkNotNullParameter(str, "<unused var>");
                    InfiniAlsBridgeActivity<InfiniALsBridgeParams> infiniAlsBridgeActivity = this.LIZ;
                    Scene sceneJ4 = infiniAlsBridgeActivity.j4(objectContainerLJFF, (InfiniALsBridgeParams) infiniAlsBridgeActivity.g.getValue());
                    this.LIZ.e = sceneJ4;
                    return sceneJ4;
                }
            };
            c2273661DsH.LIZJ = R.id.container;
            c2273661DsH.LIZLLL = false;
            c2273661DsH.LIZ();
            Object objLJII = objectContainerLJFF.LJII(null, InterfaceC429780GmT.class);
            Intrinsics.checkNotNull(objLJII, "null cannot be cast to non-null type com.ss.android.ugc.aweme.tools.infini.core.eventdispatch.ActivityEventComponent");
            this.f = (ActivityEventComponent) objLJII;
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        ActivityEventComponent activityEventComponent = this.f;
        if (activityEventComponent == null) {
            Intrinsics.throwUninitializedPropertyAccessException("activityEventDispatchApi");
            activityEventComponent = null;
        }
        activityEventComponent.getClass();
        return new C718040RzL(activityEventComponent).onKeyDown(i, keyEvent);
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyLongPress(int i, KeyEvent keyEvent) {
        ActivityEventComponent activityEventComponent = this.f;
        if (activityEventComponent == null) {
            Intrinsics.throwUninitializedPropertyAccessException("activityEventDispatchApi");
            activityEventComponent = null;
        }
        activityEventComponent.getClass();
        return new C718040RzL(activityEventComponent).onKeyLongPress(i, keyEvent);
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyUp(int i, KeyEvent keyEvent) {
        ActivityEventComponent activityEventComponent = this.f;
        if (activityEventComponent == null) {
            Intrinsics.throwUninitializedPropertyAccessException("activityEventDispatchApi");
            activityEventComponent = null;
        }
        activityEventComponent.getClass();
        return new C718040RzL(activityEventComponent).onKeyUp(i, keyEvent);
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public final void onActivityResult(int i, int i2, Intent intent) {
        boolean zPush = SceneContextTracker.push(this, "onActivityResult", "activity");
        if (BackgroundStateDetectUtil.INSTANCE.isInit()) {
            BackgroundStateDetectUtil.callOnActivityResult(getClass().getSimpleName());
        }
        super.onActivityResult(i, i2, intent);
        ActivityEventComponent activityEventComponent = this.f;
        if (activityEventComponent == null) {
            Intrinsics.throwUninitializedPropertyAccessException("activityEventDispatchApi");
            activityEventComponent = null;
        }
        activityEventComponent.getClass();
        new C718040RzL(activityEventComponent).onActivityResult(i, i2, intent);
        SceneContextTracker.pop(zPush);
    }
}
