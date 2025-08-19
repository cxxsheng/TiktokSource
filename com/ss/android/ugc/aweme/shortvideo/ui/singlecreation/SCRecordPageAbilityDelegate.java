package com.ss.android.ugc.aweme.shortvideo.ui.singlecreation;

import X.AbstractC2274071Dsw;
import X.AbstractC2274651Dts;
import X.C0GR3;
import X.C0GR4;
import X.C0RRW;
import X.C0RZW;
import X.C1898480zOV;
import X.C2268221DjV;
import X.C2269431DlS;
import X.C2273731DsO;
import X.C2274061Dsv;
import X.C2274131Dt2;
import X.C2274201Dt9;
import X.C2274291DtI;
import X.C2274461DtZ;
import X.C2274671Dtu;
import X.C3079011e;
import X.C697650RIa;
import X.C701330RWe;
import X.C703120RbH;
import X.C765560Ttn;
import X.InterfaceC1228600hy3;
import X.InterfaceC2269421DlR;
import X.InterfaceC2273601DsB;
import X.InterfaceC2274141Dt3;
import X.InterfaceC2274241DtD;
import X.InterfaceC2274251DtE;
import X.InterfaceC2274421DtV;
import X.InterfaceC694480R5v;
import X.InterfaceC720580S8f;
import Y.ACallableS435S0100000_49;
import android.app.Activity;
import android.content.Intent;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.PersistableBundle;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import androidx.core.view.ViewCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.LifecycleOwner;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.als.dsl.AlsDSLKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.bytedance.scene.SceneGlobalConfig;
import com.bytedance.scene.ktx.SceneExtensionsKt;
import com.bytedance.scene.logger.Logger;
import com.bytedance.scene.logger.LoggerManager;
import com.bytedance.scene.navigation.NavigationScene;
import com.bytedance.scene.utlity.SceneInstanceUtility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.adaptation.AVScreenAdaptPresenter;
import com.ss.android.ugc.aweme.adaptation.singlecreation.SCForbiddenMethods;
import com.ss.android.ugc.aweme.adaptation.singlecreation.SceneSafeLifecycleDispatcher;
import com.ss.android.ugc.aweme.adaptation.singlecreation.ab.SCreationConfig;
import com.ss.android.ugc.aweme.adaptation.singlecreation.delegate.RecordPageOnCreateCheckStatus;
import com.ss.android.ugc.aweme.adaptation.singlecreation.root.SCSceneStateSaveStrategy;
import com.ss.android.ugc.aweme.adaptation.singlecreation.utils.SCLogger;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import com.ss.android.ugc.aweme.property.EnableLargeTransaction;
import com.ss.android.ugc.aweme.property.EnableLargeTransactionNotReplaceIntent;
import com.ss.android.ugc.aweme.property.StudioCreateCameraSpecificationsRecord;
import com.ss.android.ugc.aweme.property.ToolBtmRigisterThread;
import com.ss.android.ugc.aweme.services.performance.ICrashReportService;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModel;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.ui.ActivityCallbackRegisterLogicComponent;
import com.ss.android.ugc.aweme.shortvideo.ui.VideoRecordNewActivity;
import com.ss.android.ugc.aweme.shortvideo.ui.camera.RecordLogicCallbackComponent;
import com.ss.android.ugc.aweme.shortvideo.ui.singlecreation.SCRecordPageAbilityDelegate;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.singlecreation.SCreationPageTag;
import com.ss.android.ugc.aweme.sticker.slideslip.config.SlideSlipBottomStickerExperiment;
import com.ss.android.ugc.tools.large.transaction.LargeTransaction;
import com.ss.ugc.aweme.creative.ReportModel;
import java.io.Serializable;
import java.lang.ref.WeakReference;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.jvm.internal.AFLambdaS315S0000000_17;
import kotlin.jvm.internal.ALambdaS322S0300000_49;
import kotlin.jvm.internal.ALambdaS574S0200000_49;
import kotlin.jvm.internal.ALambdaS880S0100000_49;
import kotlin.jvm.internal.ALambdaS933S0100000_49;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes46.dex */
public final class SCRecordPageAbilityDelegate implements InterfaceC2274251DtE {
    public final VideoRecordNewActivity a;
    public final boolean b;
    public SceneSafeLifecycleDispatcher c;
    public NavigationScene d;
    public final Lazy e;

    @Override // X.InterfaceC2274251DtE
    public final void LLLLL() {
    }

    @Override // X.InterfaceC2274251DtE
    public final void LLLLZLL() {
    }

    @Override // X.InterfaceC2274251DtE
    public final void Y() {
    }

    @Override // X.InterfaceC2274251DtE
    public final void j2() {
    }

    @Override // X.InterfaceC2274251DtE
    public final NavigationScene LJJIJ() {
        return this.d;
    }

    @Override // X.InterfaceC2274251DtE
    public final boolean LJJJJZI() {
        return this.b;
    }

    @Override // X.InterfaceC2274251DtE
    public final void LLIIJLIL() {
        SceneSafeLifecycleDispatcher sceneSafeLifecycleDispatcher = this.c;
        if (sceneSafeLifecycleDispatcher != null) {
            sceneSafeLifecycleDispatcher.LJI();
        }
    }

    @Override // X.InterfaceC2274251DtE
    public final void d0() {
        SceneSafeLifecycleDispatcher sceneSafeLifecycleDispatcher = this.c;
        if (sceneSafeLifecycleDispatcher != null) {
            sceneSafeLifecycleDispatcher.LIZJ();
        }
    }

    @Override // X.InterfaceC2274251DtE
    public final void n0() {
        SceneSafeLifecycleDispatcher sceneSafeLifecycleDispatcher = this.c;
        if (sceneSafeLifecycleDispatcher != null) {
            sceneSafeLifecycleDispatcher.LJII();
        }
    }

    @Override // X.InterfaceC2274251DtE
    public final void onPostResume() {
        SceneSafeLifecycleDispatcher sceneSafeLifecycleDispatcher = this.c;
        if (sceneSafeLifecycleDispatcher != null) {
            sceneSafeLifecycleDispatcher.LIZLLL();
        }
    }

    @Override // X.InterfaceC2274251DtE
    public final void onPostStart() {
        SceneSafeLifecycleDispatcher sceneSafeLifecycleDispatcher = this.c;
        if (sceneSafeLifecycleDispatcher != null) {
            sceneSafeLifecycleDispatcher.LJFF();
        }
    }

    @Override // X.InterfaceC2274251DtE
    public final void onEnterAnimationComplete() {
        this.a.onEnterAnimationComplete(null);
        AbstractC2274071Dsw abstractC2274071DswLJJJJI = LJJJJI();
        if (abstractC2274071DswLJJJJI != null) {
            abstractC2274071DswLJJJJI.onEnterAnimationComplete();
        }
    }

    @Override // X.InterfaceC2274251DtE
    public final void setStatusBarColor() {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setFlags(this.a.getWindow(), 0, Integer.MIN_VALUE);
    }

    @Override // X.InterfaceC2274251DtE
    public final AbstractC2274071Dsw LJJJJI() {
        Scene sceneLLJZIJLIL;
        NavigationScene navigationScene = this.d;
        if (navigationScene != null) {
            sceneLLJZIJLIL = navigationScene.LLJZIJLIL();
        } else {
            sceneLLJZIJLIL = null;
        }
        if (!(sceneLLJZIJLIL instanceof AbstractC2274071Dsw)) {
            return null;
        }
        return (AbstractC2274071Dsw) sceneLLJZIJLIL;
    }

    @Override // X.C0RZJ
    public final void Mi() {
        SCRecordRootScene sCRecordRootScene;
        if (LJJJJI() == null) {
            return;
        }
        AbstractC2274071Dsw abstractC2274071DswLJJJJI = LJJJJI();
        if ((abstractC2274071DswLJJJJI instanceof SCRecordRootScene) && (sCRecordRootScene = (SCRecordRootScene) abstractC2274071DswLJJJJI) != null) {
            sCRecordRootScene.LLLIIL().Mi();
        }
    }

    @Override // X.InterfaceC2274251DtE
    public final void finish() {
        AbstractC2274071Dsw abstractC2274071DswLJJJJI = LJJJJI();
        if (abstractC2274071DswLJJJJI != null) {
            this.a.finish(null);
            C765560Ttn.LIZ = new WeakReference<>(null);
            C0RRW.LIZ(this.a, abstractC2274071DswLJJJJI.LLJJIJIL());
        }
    }

    @Override // X.InterfaceC2274251DtE
    public final void onBackPressed() {
        NavigationScene navigationScene = this.d;
        if (navigationScene != null && navigationScene.onBackPressed()) {
            return;
        }
        InterfaceC2274421DtV interfaceC2274421DtV = this.a;
        interfaceC2274421DtV.onBackPressed(interfaceC2274421DtV);
    }

    @Override // X.InterfaceC2274251DtE
    public final void D3() {
        for (Fragment fragment : this.a.getSupportFragmentManager().getFragments()) {
            FragmentTransaction fragmentTransactionBeginTransaction = this.a.getSupportFragmentManager().beginTransaction();
            fragmentTransactionBeginTransaction.remove(fragment);
            fragmentTransactionBeginTransaction.commitNowAllowingStateLoss();
        }
    }

    @Override // X.InterfaceC2274251DtE
    public final InterfaceC2274241DtD getActivityDelegate() {
        SCRecordRootScene sCRecordRootScene;
        if (LJJJJI() == null) {
            return new ActivityCallbackRegisterLogicComponent();
        }
        AbstractC2274071Dsw abstractC2274071DswLJJJJI = LJJJJI();
        if ((abstractC2274071DswLJJJJI instanceof SCRecordRootScene) && (sCRecordRootScene = (SCRecordRootScene) abstractC2274071DswLJJJJI) != null) {
            return sCRecordRootScene.LLLIIIIL();
        }
        return new ActivityCallbackRegisterLogicComponent();
    }

    @Override // X.InterfaceC2274251DtE
    public final int getBgColor() {
        ReportModel reportModel;
        String stringExtra = this.a.getIntent().getStringExtra("shoot_way");
        if (TextUtils.isEmpty(stringExtra)) {
            Serializable serializableExtra = this.a.getIntent().getSerializableExtra("EXTRA_EDIT_REPORT_MODEL");
            if ((serializableExtra instanceof EditReportModel) && (reportModel = (ReportModel) serializableExtra) != null) {
                stringExtra = reportModel.getShootWay();
            }
        }
        if (C701330RWe.LJJIIJ(stringExtra, false)) {
            return 0;
        }
        return ViewCompat.MEASURED_STATE_MASK;
    }

    @Override // X.InterfaceC2274251DtE
    public final InterfaceC694480R5v getLogicDelegate() {
        SCRecordRootScene sCRecordRootScene;
        if (LJJJJI() == null) {
            return new RecordLogicCallbackComponent();
        }
        AbstractC2274071Dsw abstractC2274071DswLJJJJI = LJJJJI();
        if ((abstractC2274071DswLJJJJI instanceof SCRecordRootScene) && (sCRecordRootScene = (SCRecordRootScene) abstractC2274071DswLJJJJI) != null) {
            return sCRecordRootScene.LLLIIL();
        }
        return new RecordLogicCallbackComponent();
    }

    @Override // X.InterfaceC2274251DtE, X.InterfaceC720580S8f
    public final boolean isRecording() {
        List<Scene> sceneList;
        NavigationScene navigationScene = this.d;
        if (navigationScene != null && (sceneList = navigationScene.getSceneList()) != null) {
            for (LifecycleOwner lifecycleOwner : sceneList) {
                if ((lifecycleOwner instanceof InterfaceC720580S8f) && ((InterfaceC720580S8f) lifecycleOwner).isRecording()) {
                    return true;
                }
            }
            return false;
        }
        return false;
    }

    @Override // X.InterfaceC2274251DtE, X.InterfaceC720580S8f
    public final void LJLLLL(boolean z) {
        AbstractC2274071Dsw abstractC2274071DswLJJJJI = LJJJJI();
        if (abstractC2274071DswLJJJJI != null) {
            abstractC2274071DswLJJJJI.a = z;
        }
    }

    @Override // X.InterfaceC2274251DtE
    public final void onTrimMemory(int i) {
        this.a.onTrimMemory(i, null);
        AbstractC2274071Dsw abstractC2274071DswLJJJJI = LJJJJI();
        if (abstractC2274071DswLJJJJI != null) {
            abstractC2274071DswLJJJJI.onTrimMemory(i);
        }
    }

    public SCRecordPageAbilityDelegate(VideoRecordNewActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.a = activity;
        this.b = true;
        this.e = LazyKt__LazyJVMKt.lazy(AFLambdaS315S0000000_17.get$arr$(148));
    }

    @Override // X.C0RZJ
    public final void Di(boolean z) {
        SCRecordRootScene sCRecordRootScene;
        if (LJJJJI() == null) {
            return;
        }
        AbstractC2274071Dsw abstractC2274071DswLJJJJI = LJJJJI();
        if ((abstractC2274071DswLJJJJI instanceof SCRecordRootScene) && (sCRecordRootScene = (SCRecordRootScene) abstractC2274071DswLJJJJI) != null) {
            sCRecordRootScene.LLLIIL().Di(z);
        }
    }

    @Override // X.InterfaceC2274251DtE
    public final void onConfigurationChanged(Configuration newConfig) {
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        AVScreenAdaptPresenter aVScreenAdaptPresenter = AVScreenAdaptPresenter.LIZ;
        AVScreenAdaptPresenter.LJI();
        this.a.onConfigurationChanged(newConfig, null);
        AbstractC2274071Dsw abstractC2274071DswLJJJJI = LJJJJI();
        if (abstractC2274071DswLJJJJI != null) {
            abstractC2274071DswLJJJJI.onConfigurationChanged(newConfig);
        }
    }

    public final Intent LIZ(Intent intent) {
        Bundle extras;
        Intent intent2 = new Intent();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("newIntent = ");
        if (intent != null) {
            extras = intent.getExtras();
        } else {
            extras = null;
        }
        sb.append(extras);
        StringBuilderCache.release(sb);
        LargeTransaction largeTransaction = LargeTransaction.LIZ;
        VideoRecordNewActivity videoRecordNewActivity = this.a;
        largeTransaction.getClass();
        LargeTransaction.LIZLLL(videoRecordNewActivity, intent, intent2, null, true);
        if (EnableLargeTransactionNotReplaceIntent.LIZ() && intent2.getExtras() != null) {
            return intent2;
        }
        return intent;
    }

    @Override // X.C0GX3
    public final void LJJIJIIJIL(C0GR3 listener) {
        SCRecordRootScene sCRecordRootScene;
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (LJJJJI() == null) {
            return;
        }
        AbstractC2274071Dsw abstractC2274071DswLJJJJI = LJJJJI();
        if ((abstractC2274071DswLJJJJI instanceof SCRecordRootScene) && (sCRecordRootScene = (SCRecordRootScene) abstractC2274071DswLJJJJI) != null) {
            sCRecordRootScene.LLLIIL().LJJIJIIJIL(listener);
        }
    }

    @Override // X.C0GX3
    public final void LJJLIL(C0GR3 listener) {
        SCRecordRootScene sCRecordRootScene;
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (LJJJJI() == null) {
            return;
        }
        AbstractC2274071Dsw abstractC2274071DswLJJJJI = LJJJJI();
        if ((abstractC2274071DswLJJJJI instanceof SCRecordRootScene) && (sCRecordRootScene = (SCRecordRootScene) abstractC2274071DswLJJJJI) != null) {
            sCRecordRootScene.LLLIIL().LJJLIL(listener);
        }
    }

    @Override // X.C0GX3
    public final void LJL(C0GR3 listener) {
        SCRecordRootScene sCRecordRootScene;
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (LJJJJI() == null) {
            return;
        }
        AbstractC2274071Dsw abstractC2274071DswLJJJJI = LJJJJI();
        if ((abstractC2274071DswLJJJJI instanceof SCRecordRootScene) && (sCRecordRootScene = (SCRecordRootScene) abstractC2274071DswLJJJJI) != null) {
            sCRecordRootScene.LLLIIL().LJL(listener);
        }
    }

    @Override // X.C0GX3
    public final void LLIIZ(C0GR4 listener) {
        SCRecordRootScene sCRecordRootScene;
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (LJJJJI() == null) {
            return;
        }
        AbstractC2274071Dsw abstractC2274071DswLJJJJI = LJJJJI();
        if ((abstractC2274071DswLJJJJI instanceof SCRecordRootScene) && (sCRecordRootScene = (SCRecordRootScene) abstractC2274071DswLJJJJI) != null) {
            sCRecordRootScene.LLLIIL().LLIIZ(listener);
        }
    }

    @Override // X.C0GX3
    public final void X(C0GR4 listener) {
        SCRecordRootScene sCRecordRootScene;
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (LJJJJI() == null) {
            return;
        }
        AbstractC2274071Dsw abstractC2274071DswLJJJJI = LJJJJI();
        if ((abstractC2274071DswLJJJJI instanceof SCRecordRootScene) && (sCRecordRootScene = (SCRecordRootScene) abstractC2274071DswLJJJJI) != null) {
            sCRecordRootScene.LLLIIL().X(listener);
        }
    }

    @Override // X.InterfaceC2274251DtE
    public final boolean dispatchTouchEvent(MotionEvent ev) {
        Intrinsics.checkNotNullParameter(ev, "ev");
        if (LJJJJI() == null) {
            return this.a.dispatchTouchEvent(ev, null);
        }
        AbstractC2274071Dsw abstractC2274071DswLJJJJI = LJJJJI();
        if (abstractC2274071DswLJJJJI != null && abstractC2274071DswLJJJJI.dispatchTouchEvent(ev)) {
            return true;
        }
        return this.a.dispatchTouchEvent(ev, null);
    }

    @Override // X.InterfaceC2274251DtE
    public final void onSaveInstanceState(Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
        outState.remove("android:fragments");
        Bundle bundle = outState.getBundle("androidx.lifecycle.BundlableSavedStateRegistry.key");
        if (bundle != null) {
            bundle.remove("android:support:fragments");
        }
        LargeTransaction largeTransaction = LargeTransaction.LIZ;
        VideoRecordNewActivity videoRecordNewActivity = this.a;
        videoRecordNewActivity.getIntent();
        largeTransaction.getClass();
        LargeTransaction.LJIIL(videoRecordNewActivity, outState);
        SceneSafeLifecycleDispatcher sceneSafeLifecycleDispatcher = this.c;
        if (sceneSafeLifecycleDispatcher != null) {
            sceneSafeLifecycleDispatcher.LJ(outState);
        }
    }

    @Override // X.InterfaceC2274251DtE
    public final boolean onTouchEvent(MotionEvent ev) {
        Intrinsics.checkNotNullParameter(ev, "ev");
        if (LJJJJI() == null) {
            return this.a.onTouchEvent(ev, null);
        }
        AbstractC2274071Dsw abstractC2274071DswLJJJJI = LJJJJI();
        if (abstractC2274071DswLJJJJI != null && abstractC2274071DswLJJJJI.onTouchEvent(ev)) {
            return true;
        }
        return this.a.onTouchEvent(ev, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0057 A[EDGE_INSN: B:37:0x0057->B:27:0x0057 BREAK  A[LOOP:0: B:18:0x003a->B:21:0x0044], PHI: r2
      0x0057: PHI (r2v4 'sceneTag' com.ss.android.ugc.aweme.singlecreation.SCreationPageTag) = 
      (r2v1 'sceneTag' com.ss.android.ugc.aweme.singlecreation.SCreationPageTag)
      (r2v5 'sceneTag' com.ss.android.ugc.aweme.singlecreation.SCreationPageTag)
     binds: [B:26:0x0055, B:37:0x0057] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x005d A[PHI: r2
      0x005d: PHI (r2v3 'sceneTag' com.ss.android.ugc.aweme.singlecreation.SCreationPageTag) = 
      (r2v1 'sceneTag' com.ss.android.ugc.aweme.singlecreation.SCreationPageTag)
      (r2v4 'sceneTag' com.ss.android.ugc.aweme.singlecreation.SCreationPageTag)
     binds: [B:26:0x0055, B:28:0x005b] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // X.InterfaceC2274251DtE
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onNewIntent(android.content.Intent r10) {
        /*
            r9 = this;
            java.lang.String r1 = "target_intent"
            r2 = 0
            if (r10 == 0) goto L51
            boolean r0 = r10.hasExtra(r1)
            if (r0 == 0) goto L51
            r0 = 1
        Lc:
            r8 = 0
            if (r0 == 0) goto L4c
            if (r10 == 0) goto L47
            android.os.Parcelable r1 = r10.getParcelableExtra(r1)
            if (r1 == 0) goto L47
            boolean r0 = r1 instanceof android.content.Intent
            if (r0 == 0) goto L47
            android.content.Intent r1 = (android.content.Intent) r1
            com.ss.android.ugc.aweme.shortvideo.ui.VideoRecordNewActivity r0 = r9.a
            java.lang.ClassLoader r0 = r0.getClassLoader()
            r1.setExtrasClassLoader(r0)
            android.content.Intent r7 = r9.LIZ(r1)
        L2a:
            com.ss.android.ugc.aweme.shortvideo.ui.VideoRecordNewActivity r6 = r9.a
            if (r7 == 0) goto L53
            java.lang.String r0 = "single_creation_page"
            int r5 = r7.getIntExtra(r0, r2)
            com.ss.android.ugc.aweme.singlecreation.SCreationPageTag[] r4 = com.ss.android.ugc.aweme.singlecreation.SCreationPageTag.values()
            int r3 = r4.length
            r1 = 0
        L3a:
            if (r1 >= r3) goto L53
            r2 = r4[r1]
            int r0 = r2.getTag()
            if (r0 == r5) goto L57
            int r1 = r1 + 1
            goto L3a
        L47:
            android.content.Intent r7 = r9.LIZ(r10)
            goto L2a
        L4c:
            android.content.Intent r7 = r9.LIZ(r10)
            goto L2a
        L51:
            r0 = 0
            goto Lc
        L53:
            com.ss.android.ugc.aweme.singlecreation.SCreationPageTag r2 = com.ss.android.ugc.aweme.singlecreation.SCreationPageTag.RECORD
            if (r7 == 0) goto L5d
        L57:
            android.os.Bundle r1 = r7.getExtras()
            if (r1 != 0) goto L62
        L5d:
            android.os.Bundle r1 = new android.os.Bundle
            r1.<init>()
        L62:
            java.lang.String r0 = "activity"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            java.lang.String r0 = "sceneTag"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
            com.ss.android.ugc.aweme.adaptation.singlecreation.utils.SCLauncherUtilKt.LIZIZ(r6, r2, r1, r8)
            X.1Dsw r0 = r9.LJJJJI()
            if (r0 == 0) goto L7e
            if (r7 == 0) goto L7b
            android.os.Bundle r8 = r7.getExtras()
        L7b:
            r0.LLJZIJLIL(r8)
        L7e:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.shortvideo.ui.singlecreation.SCRecordPageAbilityDelegate.onNewIntent(android.content.Intent):void");
    }

    /* JADX WARN: Type inference failed for: r0v27, types: [T, java.lang.String] */
    @Override // X.InterfaceC2274251DtE
    public final RecordPageOnCreateCheckStatus M1(Bundle bundle) {
        C0RZW.LIZJ();
        C2274201Dt9.LIZ = true;
        SceneGlobalConfig.LIZ = true;
        SceneGlobalConfig.LIZIZ = true;
        Lazy lazy = SCreationConfig.LIZ;
        if (!((Boolean) SCreationConfig.LJJI.getValue()).booleanValue()) {
            C1898480zOV c1898480zOV = new InterfaceC2269421DlR() { // from class: X.0zOV
                @Override // X.InterfaceC2269421DlR
                public final void d(String msg) {
                    Intrinsics.checkNotNullParameter(msg, "msg");
                    C1898460zOT c1898460zOT = C1898460zOT.LIZIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append('[');
                    sb.append("ALS Framework");
                    sb.append("]#: ");
                    sb.append(msg);
                    ToolsLogUtil.d(c1898460zOT, StringBuilderCache.release(sb));
                }

                @Override // X.InterfaceC2269421DlR
                public final void e(String msg) {
                    Intrinsics.checkNotNullParameter(msg, "msg");
                    C1898460zOT c1898460zOT = C1898460zOT.LIZIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append('[');
                    sb.append("ALS Framework");
                    sb.append("]#: ");
                    sb.append(msg);
                    ToolsLogUtil.e(c1898460zOT, StringBuilderCache.release(sb));
                }
            };
            Intrinsics.checkNotNullParameter(c1898480zOV, "<set-?>");
            C2269431DlS.LIZ = c1898480zOV;
            LoggerManager.getInstance().setLogger(new Logger() { // from class: X.0zOU
                @Override // com.bytedance.scene.logger.Logger
                public final void d(String tag, String msg) {
                    Intrinsics.checkNotNullParameter(tag, "tag");
                    Intrinsics.checkNotNullParameter(msg, "msg");
                    C1898460zOT c1898460zOT = C1898460zOT.LIZIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append('[');
                    sb.append(tag);
                    sb.append("]#: ");
                    sb.append(msg);
                    ToolsLogUtil.d(c1898460zOT, StringBuilderCache.release(sb));
                }

                @Override // com.bytedance.scene.logger.Logger
                public final void e(String tag, String msg) {
                    Intrinsics.checkNotNullParameter(tag, "tag");
                    Intrinsics.checkNotNullParameter(msg, "msg");
                    C1898460zOT c1898460zOT = C1898460zOT.LIZIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append('[');
                    sb.append(tag);
                    sb.append("]#: ");
                    sb.append(msg);
                    ToolsLogUtil.e(c1898460zOT, StringBuilderCache.release(sb));
                }

                @Override // com.bytedance.scene.logger.Logger
                public final void i(String tag, String msg) {
                    Intrinsics.checkNotNullParameter(tag, "tag");
                    Intrinsics.checkNotNullParameter(msg, "msg");
                    C1898460zOT c1898460zOT = C1898460zOT.LIZIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append('[');
                    sb.append(tag);
                    sb.append("]#: ");
                    sb.append(msg);
                    ToolsLogUtil.i(c1898460zOT, StringBuilderCache.release(sb));
                }

                @Override // com.bytedance.scene.logger.Logger
                public final void v(String tag, String msg) {
                    Intrinsics.checkNotNullParameter(tag, "tag");
                    Intrinsics.checkNotNullParameter(msg, "msg");
                    C1898460zOT c1898460zOT = C1898460zOT.LIZIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append('[');
                    sb.append(tag);
                    sb.append("]#: ");
                    sb.append(msg);
                    ToolsLogUtil.i(c1898460zOT, StringBuilderCache.release(sb));
                }
            });
        }
        InterfaceC2274141Dt3 interfaceC2274141Dt3 = SCLogger.LIZ;
        if (((Boolean) SCreationConfig.LJJII.getValue()).booleanValue()) {
            SCLogger.LIZ = (C2274061Dsv) SCLogger.LIZJ.getValue();
        } else {
            SCLogger.LIZ = (C2274131Dt2) SCLogger.LIZIZ.getValue();
        }
        C697650RIa.LIZ(this.a).LIZJ = true;
        if (C3079011e.LIZ()) {
            if (!((Boolean) ToolBtmRigisterThread.LIZ.getValue()).booleanValue()) {
                Ref.ObjectRef objectRef = new Ref.ObjectRef();
                Intent intent = this.a.getIntent();
                if (intent != null) {
                    objectRef.element = intent.getStringExtra("source_btm_token");
                }
                C2274461DtZ.LIZIZ(this.a, new ALambdaS574S0200000_49(this, (SCRecordPageAbilityDelegate) objectRef, (Ref.ObjectRef<String>) 24));
            }
            Task.callInBackground(new ACallableS435S0100000_49(this, 6));
        }
        C765560Ttn.LIZ = new WeakReference<>(this.a);
        SCLogger.LIZ("SCRecordPageAbilityDelegate#onPreCreate");
        return RecordPageOnCreateCheckStatus.SUCCESS;
    }

    @Override // X.InterfaceC2274251DtE
    public final void onPostCreate(Bundle bundle) {
        SCreationPageTag sCreationPageTag;
        Bundle extras = this.a.getIntent().getExtras();
        Lazy lazy = SCreationConfig.LIZ;
        if (!SCreationConfig.LJIIIIZZ()) {
            C2274291DtI.LIZ(this.a, new ALambdaS933S0100000_49(this, ReportExperiment.MASK_REPORT));
            AlsDSLKt.LIZ(this.a, new ALambdaS933S0100000_49(this, 241));
        }
        int intExtra = this.a.getIntent().getIntExtra("single_creation_page", 0);
        SCreationPageTag[] sCreationPageTagArrValues = SCreationPageTag.values();
        int length = sCreationPageTagArrValues.length;
        int i = 0;
        while (true) {
            if (i < length) {
                sCreationPageTag = sCreationPageTagArrValues[i];
                if (sCreationPageTag.getTag() == intExtra) {
                    break;
                } else {
                    i++;
                }
            } else {
                sCreationPageTag = SCreationPageTag.RECORD;
                break;
            }
        }
        Class<? extends AbstractC2274651Dts> containerScene = C2268221DjV.LIZ().LJJLJLI().LJI(sCreationPageTag);
        final VideoRecordNewActivity activity = this.a;
        if (extras == null) {
            extras = new Bundle();
        }
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(containerScene, "containerScene");
        C2274671Dtu c2274671Dtu = new C2274671Dtu(containerScene, extras);
        c2274671Dtu.LIZJ = false;
        c2274671Dtu.LIZLLL = false;
        c2274671Dtu.LJ = 0;
        c2274671Dtu.LJFF = true;
        c2274671Dtu.LJI = true;
        c2274671Dtu.LJII = 10.0f;
        Scene sceneLIZ = SceneInstanceUtility.LIZ(NavigationScene.class, c2274671Dtu.LIZ());
        Intrinsics.checkNotNull(sceneLIZ, "null cannot be cast to non-null type com.bytedance.scene.navigation.NavigationScene");
        Pair pair = new Pair(sceneLIZ, new C2273731DsO(R.id.wx, new InterfaceC1228600hy3(activity) { // from class: X.0hy1
            public final Activity LIZ;

            {
                Intrinsics.checkNotNullParameter(activity, "mActivity");
                this.LIZ = activity;
            }

            @Override // X.InterfaceC1228600hy3
            public final <T extends View> T LIZ(int i2) throws Resources.NotFoundException {
                T t2 = (T) this.LIZ.findViewById(i2);
                if (t2 != null) {
                    return t2;
                }
                try {
                    throw new IllegalArgumentException(" " + this.LIZ.getResources().getResourceName(i2) + " view not found");
                } catch (Resources.NotFoundException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ada1.singlecreation.ut.ActivityViewFinder", "requireViewById", "android/content/res/Resources$NotFoundException", ProfileManager.VERSION);
                    throw new IllegalArgumentException(" " + i2 + " view not found");
                }
            }
        }, sceneLIZ, new InterfaceC2273601DsB() { // from class: X.1Ds7
            @Override // X.InterfaceC2273601DsB
            public final C2273611DsC OU() {
                return C2273611DsC.LJI.OU();
            }
        }, new SCSceneStateSaveStrategy(), true));
        NavigationScene navigationScene = (NavigationScene) pair.getFirst();
        C2273731DsO c2273731DsO = (C2273731DsO) pair.getSecond();
        InterfaceC2274141Dt3 interfaceC2274141Dt3 = SCLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SCRecordPageAbilityDelegate#onPostCreate =");
        sb.append(sCreationPageTag);
        SCLogger.LIZ(StringBuilderCache.release(sb));
        ((ICrashReportService) this.e.getValue()).setCustomTag("sc_page", sCreationPageTag.getTagName());
        this.d = navigationScene;
        this.a.d4(navigationScene);
        NavigationScene navigationScene2 = this.d;
        if (navigationScene2 != null) {
            navigationScene2.registerChildSceneLifecycleCallbacks(new C703120RbH() { // from class: X.1Dt1
                @Override // X.C703120RbH, X.InterfaceC2274701Dtx
                public final void LJJIFFI(Scene scene) {
                    AbstractC2274071Dsw abstractC2274071Dsw;
                    Intrinsics.checkNotNullParameter(scene, "scene");
                    if ((scene instanceof AbstractC2274071Dsw) && (abstractC2274071Dsw = (AbstractC2274071Dsw) scene) != null) {
                        InterfaceC2274141Dt3 interfaceC2274141Dt32 = SCLogger.LIZ;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("SCRecordPageAbilityDelegate#onSceneDestroyed = ");
                        sb2.append(abstractC2274071Dsw.LLJJJ().getTagName());
                        SCLogger.LIZ(StringBuilderCache.release(sb2));
                    }
                }

                @Override // X.C703120RbH, X.InterfaceC2274701Dtx
                public final void LJIIZILJ(Scene scene) {
                    AbstractC2274071Dsw abstractC2274071Dsw;
                    Intrinsics.checkNotNullParameter(scene, "scene");
                    if (scene instanceof AbstractC2274071Dsw) {
                        abstractC2274071Dsw = (AbstractC2274071Dsw) scene;
                    } else {
                        abstractC2274071Dsw = null;
                    }
                    if (abstractC2274071Dsw != null) {
                        SCRecordPageAbilityDelegate sCRecordPageAbilityDelegate = this.LIZ;
                        InterfaceC2274141Dt3 interfaceC2274141Dt32 = SCLogger.LIZ;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("SCRecordPageAbilityDelegate#onPreSceneStarted = ");
                        sb2.append(abstractC2274071Dsw.LLJJJ().getTagName());
                        SCLogger.LIZ(StringBuilderCache.release(sb2));
                        ((ICrashReportService) sCRecordPageAbilityDelegate.e.getValue()).setCustomTag("sc_page", abstractC2274071Dsw.LLJJJ().getTagName());
                        return;
                    }
                    ICrashReportService iCrashReportService = (ICrashReportService) this.LIZ.e.getValue();
                    String name = scene.getClass().getName();
                    Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                    iCrashReportService.setCustomTag("sc_page", name);
                }

                @Override // X.C703120RbH, X.InterfaceC2274701Dtx
                public final void LJJI(Scene scene) {
                    AbstractC2274071Dsw abstractC2274071Dsw;
                    Intrinsics.checkNotNullParameter(scene, "scene");
                    if (scene instanceof AbstractC2274071Dsw) {
                        abstractC2274071Dsw = (AbstractC2274071Dsw) scene;
                    } else {
                        abstractC2274071Dsw = null;
                    }
                    if (abstractC2274071Dsw != null) {
                        SCRecordPageAbilityDelegate sCRecordPageAbilityDelegate = this.LIZ;
                        InterfaceC2274141Dt3 interfaceC2274141Dt32 = SCLogger.LIZ;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("SCRecordPageAbilityDelegate#onPreSceneCreated = ");
                        sb2.append(abstractC2274071Dsw.LLJJJ().getTagName());
                        SCLogger.LIZ(StringBuilderCache.release(sb2));
                        ((ICrashReportService) sCRecordPageAbilityDelegate.e.getValue()).setCustomTag("sc_page", abstractC2274071Dsw.LLJJJ().getTagName());
                        if (C2274461DtZ.LIZIZ(sCRecordPageAbilityDelegate.a, new ALambdaS574S0200000_49(sCRecordPageAbilityDelegate, abstractC2274071Dsw, 23)) != null) {
                            return;
                        }
                    }
                    ICrashReportService iCrashReportService = (ICrashReportService) this.LIZ.e.getValue();
                    String name = scene.getClass().getName();
                    Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                    iCrashReportService.setCustomTag("sc_page", name);
                }
            }, false);
        }
        SceneSafeLifecycleDispatcher sceneSafeLifecycleDispatcher = new SceneSafeLifecycleDispatcher(c2273731DsO);
        this.c = sceneSafeLifecycleDispatcher;
        try {
            sceneSafeLifecycleDispatcher.LIZIZ(this.a, bundle);
            AbstractC2274071Dsw abstractC2274071DswLJJJJI = LJJJJI();
            if (abstractC2274071DswLJJJJI != null) {
                C0RRW.LIZIZ(abstractC2274071DswLJJJJI.LLJLIL(), this.a);
            }
        } catch (OutOfMemoryError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.ui.singlecreation.SCRecordPageAbilityDelegate", "onPostCreate", "java/lang/OutOfMemoryError", ProfileManager.VERSION);
            C2274461DtZ.LIZIZ(this.a, new ALambdaS880S0100000_49(this, 220));
            CreativeMonitorExperiment.LIZLLL(null, 1, "OOM in SCActivity onCreate");
        }
    }

    @Override // X.InterfaceC2274251DtE
    public final void onSaveInstanceState(Bundle outState, PersistableBundle outPersistentState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
        Intrinsics.checkNotNullParameter(outPersistentState, "outPersistentState");
        C2274461DtZ.LIZJ(this.a, SCForbiddenMethods.GET_LIFECYCLE, new ALambdaS322S0300000_49(this, outState, outPersistentState, 5));
    }

    @Override // X.C0RZJ
    public final void Ci(boolean z, boolean z2) {
        SCRecordRootScene sCRecordRootScene;
        if (LJJJJI() == null) {
            return;
        }
        AbstractC2274071Dsw abstractC2274071DswLJJJJI = LJJJJI();
        if ((abstractC2274071DswLJJJJI instanceof SCRecordRootScene) && (sCRecordRootScene = (SCRecordRootScene) abstractC2274071DswLJJJJI) != null) {
            if (StudioCreateCameraSpecificationsRecord.LIZ()) {
                sCRecordRootScene.LLLIIL().Ci(z, z2);
            } else if (SlideSlipBottomStickerExperiment.LIZ()) {
                sCRecordRootScene.LLLIIL().Ci(true, false);
            } else {
                sCRecordRootScene.LLLIIL().Ci(z, false);
            }
        }
    }

    @Override // X.InterfaceC2274251DtE
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        boolean z;
        AbstractC2274071Dsw abstractC2274071DswLJJJJI = LJJJJI();
        if (abstractC2274071DswLJJJJI != null && SceneExtensionsKt.LIZIZ(abstractC2274071DswLJJJJI)) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            return this.a.onKeyDown(i, keyEvent, null);
        }
        AbstractC2274071Dsw abstractC2274071DswLJJJJI2 = LJJJJI();
        if (abstractC2274071DswLJJJJI2 != null && abstractC2274071DswLJJJJI2.onKeyDown(i, keyEvent)) {
            return true;
        }
        return this.a.onKeyDown(i, keyEvent, null);
    }

    @Override // X.InterfaceC2274251DtE
    public final boolean onKeyLongPress(int i, KeyEvent keyEvent) {
        boolean z;
        AbstractC2274071Dsw abstractC2274071DswLJJJJI = LJJJJI();
        if (abstractC2274071DswLJJJJI != null && SceneExtensionsKt.LIZIZ(abstractC2274071DswLJJJJI)) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            return this.a.onKeyLongPress(i, keyEvent, null);
        }
        AbstractC2274071Dsw abstractC2274071DswLJJJJI2 = LJJJJI();
        if (abstractC2274071DswLJJJJI2 != null && abstractC2274071DswLJJJJI2.onKeyLongPress(i, keyEvent)) {
            return true;
        }
        return this.a.onKeyLongPress(i, keyEvent, null);
    }

    @Override // X.InterfaceC2274251DtE
    public final boolean onKeyUp(int i, KeyEvent keyEvent) {
        boolean z;
        AbstractC2274071Dsw abstractC2274071DswLJJJJI = LJJJJI();
        if (abstractC2274071DswLJJJJI != null && SceneExtensionsKt.LIZIZ(abstractC2274071DswLJJJJI)) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            return this.a.onKeyUp(i, keyEvent, null);
        }
        AbstractC2274071Dsw abstractC2274071DswLJJJJI2 = LJJJJI();
        if (abstractC2274071DswLJJJJI2 != null && abstractC2274071DswLJJJJI2.onKeyUp(i, keyEvent)) {
            return true;
        }
        return this.a.onKeyUp(i, keyEvent, null);
    }

    @Override // X.InterfaceC2274251DtE
    public final void onRequestPermissionsResult(int i, String[] permissions, int[] grantResults) {
        Intrinsics.checkNotNullParameter(permissions, "permissions");
        Intrinsics.checkNotNullParameter(grantResults, "grantResults");
        this.a.onRequestPermissionsResult(i, permissions, grantResults, null);
        AbstractC2274071Dsw abstractC2274071DswLJJJJI = LJJJJI();
        if (abstractC2274071DswLJJJJI != null) {
            abstractC2274071DswLJJJJI.onRequestPermissionsResult(i, permissions, grantResults);
        }
    }

    @Override // X.InterfaceC2274251DtE
    public final void onActivityResult(int i, int i2, Intent intent) {
        if (EnableLargeTransaction.LIZ()) {
            LargeTransaction.LIZ.LJ(this.a, intent, null);
        }
        AbstractC2274071Dsw abstractC2274071DswLJJJJI = LJJJJI();
        if (abstractC2274071DswLJJJJI != null) {
            abstractC2274071DswLJJJJI.onActivityResult(i, i2, intent);
        }
        this.a.onActivityResult(i, i2, intent, null, null);
    }
}
