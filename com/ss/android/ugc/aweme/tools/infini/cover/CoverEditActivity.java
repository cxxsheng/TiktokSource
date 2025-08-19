package com.ss.android.ugc.aweme.tools.infini.cover;

import X.C1115050f0u;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C717940RzB;
import X.C718040RzL;
import X.C757550Tgs;
import X.C760850TmC;
import X.InterfaceC720580S8f;
import android.content.Intent;
import android.os.Bundle;
import android.view.KeyEvent;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.ss.android.ugc.aweme.adaptation.AbsActivityAdaptationActivity;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.legoImp.task.backgroundstate.BackgroundStateDetectUtil;
import com.ss.android.ugc.aweme.property.EnableLargeTransaction;
import com.ss.android.ugc.aweme.property.EnableLargeTransactionNotReplaceIntent;
import com.ss.android.ugc.aweme.services.composer.editor.InfiniComposer;
import com.ss.android.ugc.aweme.setting.CoverFusionExperiment;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackCoverModel;
import com.ss.android.ugc.aweme.tools.infini.core.eventdispatch.ActivityEventComponent;
import com.ss.android.ugc.tools.large.transaction.LargeTransaction;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class CoverEditActivity extends AbsActivityAdaptationActivity implements InterfaceC720580S8f {
    public static final /* synthetic */ int k = 0;
    public CoverEditGroupScene d;
    public boolean e;
    public InfiniPackCoverModel f;
    public final Intent g = new Intent();
    public CreationData h;
    public InfiniComposer i;
    public ActivityEventComponent j;

    @Override // X.InterfaceC720580S8f
    public final boolean isRecording() {
        return this.e;
    }

    @Override // com.ss.android.ugc.aweme.adaptation.singlecreation.SCreationPreventionActivity, android.app.Activity
    public final void finish() {
        super.finish();
        this.e = false;
    }

    public final Intent j4() {
        if (EnableLargeTransaction.LIZ() && EnableLargeTransactionNotReplaceIntent.LIZ() && this.g.getExtras() != null) {
            return this.g;
        }
        Intent intent = getIntent();
        Intrinsics.checkNotNull(intent);
        return intent;
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public final void onBackPressed() {
        ActivityEventComponent activityEventComponent = this.j;
        if (activityEventComponent == null) {
            Intrinsics.throwUninitializedPropertyAccessException("activityEventDispatchApi");
            activityEventComponent = null;
        }
        activityEventComponent.getClass();
        new C718040RzL(activityEventComponent).onBackPressed();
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

    public final int k4() {
        Integer numValueOf;
        CreationData creationData;
        CreationData creationData2 = this.h;
        Integer numValueOf2 = null;
        if (creationData2 != null) {
            numValueOf = Integer.valueOf(CoverExtKt.LIZJ(creationData2));
        } else {
            numValueOf = null;
        }
        if (numValueOf == null || ((creationData = this.h) != null && CoverExtKt.LIZJ(creationData) == 0)) {
            return 0;
        }
        CreationData creationData3 = this.h;
        if (creationData3 != null) {
            numValueOf2 = Integer.valueOf(CoverExtKt.LIZJ(creationData3));
        }
        Intrinsics.checkNotNull(numValueOf2);
        return numValueOf2.intValue();
    }

    @Override // com.ss.android.ugc.aweme.adaptation.AbsActivityAdaptationActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        this.e = false;
        C760850TmC.LIZIZ.LIZIZ();
        C757550Tgs.LIZ();
        C1115050f0u.LIZIZ();
        if (EnableLargeTransaction.LIZ()) {
            LargeTransaction.LIZ.getClass();
            LargeTransaction.LIZ(this);
        }
        C717940RzB.LIZ = null;
        CoverFusionExperiment.INSTANCE.setIsVideoType(false);
    }

    @Override // com.ss.android.ugc.aweme.adaptation.AbsActivityAdaptationActivity, com.ss.android.ugc.aweme.adaptation.singlecreation.SCreationPreventionActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.t.inf.cov.cov11", "com_ss_android_ugc_aweme_tools_infini_cover_CoverEditActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.t.inf.cov.cov11", "com_ss_android_ugc_aweme_tools_infini_cover_CoverEditActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // X.InterfaceC720580S8f
    public final void LJLLLL(boolean z) {
        this.e = false;
    }

    @Override // com.ss.android.ugc.aweme.adaptation.AbsActivityAdaptationActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public final void onNewIntent(Intent intent) {
        if (EnableLargeTransaction.LIZ()) {
            Intent intent2 = new Intent();
            LargeTransaction.LIZ.getClass();
            LargeTransaction.LIZLLL(this, intent, intent2, null, true);
            if (EnableLargeTransactionNotReplaceIntent.LIZ() && intent2.getExtras() != null) {
                intent = intent2;
            }
        }
        super.onNewIntent(intent);
    }

    @Override // com.ss.android.ugc.aweme.adaptation.AbsActivityAdaptationActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onSaveInstanceState(Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
        super.onSaveInstanceState(outState);
        CoverEditGroupScene coverEditGroupScene = this.d;
        if (coverEditGroupScene == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootScene");
            coverEditGroupScene = null;
        }
        coverEditGroupScene.getClass();
        coverEditGroupScene.vd0().LIZ(false);
        CreationData creationData = coverEditGroupScene.b;
        Intrinsics.checkNotNull(creationData, "null cannot be cast to non-null type android.os.Parcelable");
        outState.putParcelable("creation_data", creationData);
        outState.putString("creation_id_save", coverEditGroupScene.b.getEditContextModel().getCreationId());
        if (EnableLargeTransaction.LIZ()) {
            LargeTransaction largeTransaction = LargeTransaction.LIZ;
            j4();
            largeTransaction.getClass();
            LargeTransaction.LJIIL(this, outState);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:242:0x0665  */
    /* JADX WARN: Removed duplicated region for block: B:245:0x0671  */
    /* JADX WARN: Removed duplicated region for block: B:247:0x0679  */
    @Override // com.ss.android.ugc.aweme.adaptation.AbsActivityAdaptationActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onCreate(android.os.Bundle r70) {
        /*
            Method dump skipped, instructions count: 1668
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.infini.cover.CoverEditActivity.onCreate(android.os.Bundle):void");
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), CoverEditActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public final void onActivityResult(int i, int i2, Intent intent) {
        boolean zPush = SceneContextTracker.push(this, "onActivityResult", "activity");
        if (BackgroundStateDetectUtil.INSTANCE.isInit()) {
            BackgroundStateDetectUtil.callOnActivityResult("CoverEditActivity");
        }
        super.onActivityResult(i, i2, intent);
        ActivityEventComponent activityEventComponent = null;
        if (EnableLargeTransaction.LIZ()) {
            LargeTransaction.LIZ.LJ(this, intent, null);
        }
        ActivityEventComponent activityEventComponent2 = this.j;
        if (activityEventComponent2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("activityEventDispatchApi");
        } else {
            activityEventComponent = activityEventComponent2;
        }
        activityEventComponent.getClass();
        new C718040RzL(activityEventComponent).onActivityResult(i, i2, intent);
        SceneContextTracker.pop(zPush);
    }
}
