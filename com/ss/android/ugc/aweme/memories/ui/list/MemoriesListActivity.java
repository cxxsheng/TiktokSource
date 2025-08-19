package com.ss.android.ugc.aweme.memories.ui.list;

import X.C0S48;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C2273661DsH;
import X.C2274291DtI;
import X.InterfaceC709770Rm0;
import android.R;
import android.os.Bundle;
import android.view.KeyEvent;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.GlobalProxyLancet;
import com.bytedance.als.dsl.AlsDSLKt;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.adaptation.AbsActivityAdaptationActivity;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.memories.data.MemoriesDataCenter;
import com.ss.android.ugc.aweme.memories.data.pastmemory.LaunchMemoriesListConfig;
import com.ss.android.ugc.aweme.memories.importpipeline.ImportProcessor;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.AFLambdaS373S0000000_17;
import kotlin.jvm.internal.ALambdaS901S0100000_17;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class MemoriesListActivity extends AbsActivityAdaptationActivity {
    public static final /* synthetic */ int f = 0;
    public LaunchMemoriesListConfig d;
    public final MemoriesListRootScene e = new MemoriesListRootScene();

    @Override // com.ss.android.ugc.aweme.adaptation.singlecreation.SCreationPreventionActivity, android.app.Activity
    public final void finish() {
        super.finish();
        overridePendingTransition(0, R.anim.fade_out);
    }

    @Override // com.ss.android.ugc.aweme.adaptation.AbsActivityAdaptationActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
    }

    @Override // com.ss.android.ugc.aweme.adaptation.AbsActivityAdaptationActivity, com.ss.android.ugc.aweme.adaptation.singlecreation.SCreationPreventionActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.mem1.ui.lis.MemoriesListActivity", "com_ss_android_ugc_aweme_memories_ui_list_MemoriesListActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.mem1.ui.lis.MemoriesListActivity", "com_ss_android_ugc_aweme_memories_ui_list_MemoriesListActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // com.ss.android.ugc.aweme.adaptation.AbsActivityAdaptationActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        String name = MemoriesListActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        overridePendingTransition(R.anim.fade_in, 0);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, com.ss.android.ugc.aweme.R.layout.__res_0x7f0d0117);
        Serializable serializableExtra = getIntent().getSerializableExtra("INTENT_KEY_CONFIG");
        if (serializableExtra == null) {
            serializableExtra = new LaunchMemoriesListConfig();
        }
        this.d = (LaunchMemoriesListConfig) serializableExtra;
        C2274291DtI.LIZ(this, new ALambdaS901S0100000_17(this, 92));
        AlsDSLKt.LIZ(this, AFLambdaS373S0000000_17.get$arr$(14));
        if (AlsDSLKt.LIZJ(this).LJFF() != null) {
            C2273661DsH c2273661DsH = new C2273661DsH(this, MemoriesListRootScene.class);
            c2273661DsH.LIZJ = com.ss.android.ugc.aweme.R.id.qp1;
            c2273661DsH.LJ = new InterfaceC709770Rm0() { // from class: X.0S0U
                @Override // X.InterfaceC709770Rm0
                public final Scene LIZ(ClassLoader classLoader, String str, Bundle bundle2) {
                    Intrinsics.checkNotNullParameter(classLoader, "<unused var>");
                    Intrinsics.checkNotNullParameter(str, "<unused var>");
                    return this.LIZ.e;
                }
            };
            c2273661DsH.LIZLLL = false;
            c2273661DsH.LIZ();
        }
        C0S48 c0s48 = ImportProcessor.LJIILLIIL;
        String strLIZJ = MemoriesDataCenter.LIZJ();
        Intrinsics.checkNotNull(strLIZJ);
        c0s48.getClass();
        final ImportProcessor importProcessorLIZ = C0S48.LIZ(strLIZJ);
        importProcessorLIZ.getClass();
        if (importProcessorLIZ.LIZIZ) {
            importProcessorLIZ.LIZJ = this;
            Lifecycle lifecycle = getLifecycle();
            if (lifecycle != null) {
                lifecycle.addObserver(new ByteXGenericLifecycleObserver() { // from class: X.0S47
                    @Override // androidx.lifecycle.LifecycleEventObserver
                    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                        if (event == Lifecycle.Event.ON_DESTROY) {
                            onDestroy();
                        }
                    }

                    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
                    public final void onDestroy() {
                        ImportProcessor importProcessor = importProcessorLIZ;
                        if (importProcessor.LIZIZ) {
                            importProcessor.LIZ();
                            importProcessor.LIZJ = null;
                            ImportProcessor.LJIJ = null;
                        }
                    }
                });
            }
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), MemoriesListActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }
}
