package com.ss.android.ugc.aweme.tools.infini.music.change;

import X.C1261510ip8;
import X.C1261570ipE;
import X.C2268221DjV;
import X.C2317371Fga;
import X.InterfaceC720580S8f;
import android.os.Bundle;
import android.view.KeyEvent;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.tools.infini.core.InfiniALsBridgeParams;
import com.ss.android.ugc.aweme.tools.infini.core.InfiniAlsBridgeActivity;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class InfiniChangeMusicActivity extends InfiniAlsBridgeActivity<InfiniChangeMusicParams> implements InterfaceC720580S8f {
    public static final /* synthetic */ int i = 0;
    public boolean h;

    @Override // X.InterfaceC720580S8f
    public final boolean isRecording() {
        return this.h;
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.core.InfiniAlsBridgeActivity, com.ss.android.ugc.aweme.adaptation.AbsActivityAdaptationActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        C2317371Fga.LJII.LJJJJJL().LJ();
        this.h = false;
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

    @Override // com.ss.android.ugc.aweme.tools.infini.core.InfiniAlsBridgeActivity, com.ss.android.ugc.aweme.adaptation.AbsActivityAdaptationActivity, com.ss.android.ugc.aweme.adaptation.singlecreation.SCreationPreventionActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.t.inf.mu.cha76.InfiniChangeMusicActivity", "com_ss_android_ugc_aweme_tools_infini_music_change_InfiniChangeMusicActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.t.inf.mu.cha76.InfiniChangeMusicActivity", "com_ss_android_ugc_aweme_tools_infini_music_change_InfiniChangeMusicActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // X.InterfaceC720580S8f
    public final void LJLLLL(boolean z) {
        this.h = false;
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.core.InfiniAlsBridgeActivity
    public final void k4(Bundle bundle) {
        super.k4(bundle);
        C2268221DjV.LIZ().LJJJJLL().initVESDK();
        this.h = true;
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.core.InfiniAlsBridgeActivity
    public final Scene j4(ObjectContainer oc, InfiniALsBridgeParams infiniALsBridgeParams) {
        InfiniChangeMusicParams params = (InfiniChangeMusicParams) infiniALsBridgeParams;
        Intrinsics.checkNotNullParameter(oc, "oc");
        Intrinsics.checkNotNullParameter(params, "params");
        CreationData creationData = params.b;
        if (creationData == null) {
            creationData = new CreationData();
        }
        return new InfiniChangeMusicPageScene(oc, creationData, params.c);
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.core.InfiniAlsBridgeActivity, androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i2, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i2);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), InfiniChangeMusicActivity.class.getName(), null);
        }
        return super.onKeyDown(i2, keyEvent);
    }
}
