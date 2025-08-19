package com.ss.android.ugc.aweme.shortvideo.cut;

import X.AbstractActivityC706820RhF;
import X.C0QZ9;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C2268221DjV;
import X.C2319361Fjn;
import X.C706770RhA;
import X.InterfaceC433220Gs1;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.adaptation.AVScreenAdaptPresenter;
import com.ss.android.ugc.aweme.initializer.AVServiceProxyImpl;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.shortvideo.cut.scene.CutVideoRootScene;
import com.ss.android.ugc.aweme.shortvideo.cut.scene.CutVideoSingleBottomScene;
import com.ss.android.ugc.aweme.shortvideo.cut.scene.CutVideoViewModel;
import com.ss.android.ugc.aweme.shortvideo.edit.MicroAppModel;
import com.ss.android.ugc.aweme.shortvideo.performance.mgr.AVPerformanceMonitor;
import com.ss.android.ugc.gamora.editor.corner.EditCornerViewModel;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.json.JSONObject;

/* loaded from: classes42.dex */
public final class VECutVideoActivity extends AbstractActivityC706820RhF {

    /* renamed from: m, reason: collision with root package name */
    public static final /* synthetic */ int f12378m = 0;
    public CutVideoRootScene j;
    public CutVideoViewModel k;
    public EditCornerViewModel l;

    @Override // com.ss.android.ugc.aweme.adaptation.AbsActivityAdaptationActivity
    public final boolean isRegisterEventBus() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.adaptation.AbsActivityAdaptationActivity
    public final int getStatusBarColor() {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.uikit_transparent);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public final void onBackPressed() {
        CutVideoViewModel cutVideoViewModel = this.k;
        if (cutVideoViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("cutVideoViewModel");
            cutVideoViewModel = null;
        }
        cutVideoViewModel.gl1();
    }

    @Override // X.AbstractActivityC706820RhF, com.ss.android.ugc.aweme.adaptation.AbsActivityAdaptationActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        AVPerformanceMonitor aVPerformanceMonitor = AVPerformanceMonitor.a;
        AVPerformanceMonitor.LJIIJJI("clip");
    }

    @Override // X.AbstractActivityC706820RhF
    public final void n4() {
        CutVideoViewModel cutVideoViewModel = this.k;
        CutVideoRootScene cutVideoRootScene = null;
        if (cutVideoViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("cutVideoViewModel");
            cutVideoViewModel = null;
        }
        if (!cutVideoViewModel.fl1()) {
            CutVideoRootScene cutVideoRootScene2 = this.j;
            if (cutVideoRootScene2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("cutVideoRootScene");
            } else {
                cutVideoRootScene = cutVideoRootScene2;
            }
            cutVideoRootScene.LLLFF();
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

    @Override // X.AbstractActivityC706820RhF, com.ss.android.ugc.aweme.adaptation.AbsActivityAdaptationActivity, com.ss.android.ugc.aweme.adaptation.singlecreation.SCreationPreventionActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sho.cut2.vec4", "com_ss_android_ugc_aweme_shortvideo_cut_VECutVideoActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.sho.cut2.vec4", "com_ss_android_ugc_aweme_shortvideo_cut_VECutVideoActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // com.ss.android.ugc.aweme.adaptation.singlecreation.SCreationPreventionActivity, android.app.Activity
    public final void finish() {
        String appId;
        String extra;
        String extra2;
        String appId2;
        super.finish();
        C2268221DjV.LIZ().LIZJ().LIZ();
        CutVideoViewModel cutVideoViewModel = this.k;
        String schema = null;
        if (cutVideoViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("cutVideoViewModel");
            cutVideoViewModel = null;
        }
        if (cutVideoViewModel.a != null && cutVideoViewModel.dl1().LJFF != null) {
            MicroAppModel microAppModel = cutVideoViewModel.dl1().LJFF;
            Intrinsics.checkNotNull(microAppModel);
            appId = microAppModel.getAppId();
        } else {
            appId = null;
        }
        if (!TextUtils.isEmpty(appId)) {
            CutVideoViewModel cutVideoViewModel2 = this.k;
            if (cutVideoViewModel2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("cutVideoViewModel");
                cutVideoViewModel2 = null;
            }
            MicroAppModel microAppModel2 = cutVideoViewModel2.dl1().LJFF;
            if (microAppModel2 == null) {
                extra = null;
            } else {
                try {
                    extra = microAppModel2.getExtra();
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.cut2.vec4", "gomicapp", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    return;
                }
            }
            if (!TextUtils.isEmpty(extra)) {
                if (microAppModel2 != null) {
                    extra2 = microAppModel2.getExtra();
                } else {
                    extra2 = null;
                }
                if (1 == new JSONObject(extra2).optInt("timor_video_source") && microAppModel2 != null && microAppModel2.isCanMoveMiniAppToFront()) {
                    InterfaceC433220Gs1 miniAppService = AVServiceProxyImpl.createIAVServiceProxybyMonsterPlugin(false).getMiniAppService();
                    CutVideoViewModel cutVideoViewModel3 = this.k;
                    if (cutVideoViewModel3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("cutVideoViewModel");
                        cutVideoViewModel3 = null;
                    }
                    if (cutVideoViewModel3.a != null && cutVideoViewModel3.dl1().LJFF != null) {
                        MicroAppModel microAppModel3 = cutVideoViewModel3.dl1().LJFF;
                        Intrinsics.checkNotNull(microAppModel3);
                        appId2 = microAppModel3.getAppId();
                    } else {
                        appId2 = null;
                    }
                    CutVideoViewModel cutVideoViewModel4 = this.k;
                    if (cutVideoViewModel4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("cutVideoViewModel");
                        cutVideoViewModel4 = null;
                    }
                    if (cutVideoViewModel4.a != null && cutVideoViewModel4.dl1().LJFF != null) {
                        MicroAppModel microAppModel4 = cutVideoViewModel4.dl1().LJFF;
                        Intrinsics.checkNotNull(microAppModel4);
                        schema = microAppModel4.getSchema();
                    }
                    ((C2319361Fjn) miniAppService).LIZ(appId2, schema);
                }
            }
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onEvent(C0QZ9 event) {
        Intrinsics.checkNotNullParameter(event, "event");
        finish();
    }

    @Override // com.ss.android.ugc.aweme.adaptation.AbsActivityAdaptationActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onSaveInstanceState(Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
        super.onSaveInstanceState(outState);
        CutVideoViewModel cutVideoViewModel = this.k;
        CutVideoViewModel cutVideoViewModel2 = null;
        if (cutVideoViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("cutVideoViewModel");
            cutVideoViewModel = null;
        }
        if (cutVideoViewModel.a != null && cutVideoViewModel.dl1().LJII != null) {
            CutVideoViewModel cutVideoViewModel3 = this.k;
            if (cutVideoViewModel3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("cutVideoViewModel");
            } else {
                cutVideoViewModel2 = cutVideoViewModel3;
            }
            outState.putParcelable("workspace", cutVideoViewModel2.dl1().LJII);
        }
    }

    @Override // X.AbstractActivityC706820RhF
    public final void q4(boolean z) {
        int iLJIILIIL;
        CutVideoViewModel cutVideoViewModel = this.k;
        EditCornerViewModel editCornerViewModel = null;
        if (cutVideoViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("cutVideoViewModel");
            cutVideoViewModel = null;
        }
        if (!cutVideoViewModel.fl1()) {
            EditCornerViewModel editCornerViewModel2 = this.l;
            if (editCornerViewModel2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("cornerViewModel");
            } else {
                editCornerViewModel = editCornerViewModel2;
            }
            if (z) {
                iLJIILIIL = C706770RhA.LJIILIIL(this);
            } else {
                iLJIILIIL = 0;
            }
            editCornerViewModel.Zk1(iLJIILIIL);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x036e  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x03bc  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x03c5  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x03c8  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x03ca  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x03cc  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x03ce  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x03ef  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0109  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x014c  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x01e7  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0213  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0285  */
    @Override // X.AbstractActivityC706820RhF, com.ss.android.ugc.aweme.adaptation.AbsActivityAdaptationActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onCreate(android.os.Bundle r23) {
        /*
            Method dump skipped, instructions count: 1025
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.shortvideo.cut.VECutVideoActivity.onCreate(android.os.Bundle):void");
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), VECutVideoActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }

    @Override // X.AbstractActivityC706820RhF
    public final void l4(boolean z, boolean z2) {
        int iDip2Px;
        int iDip2Px2;
        CutVideoViewModel cutVideoViewModel = this.k;
        if (cutVideoViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("cutVideoViewModel");
            cutVideoViewModel = null;
        }
        if (!cutVideoViewModel.fl1()) {
            CutVideoRootScene cutVideoRootScene = this.j;
            if (cutVideoRootScene == null) {
                Intrinsics.throwUninitializedPropertyAccessException("cutVideoRootScene");
                cutVideoRootScene = null;
            }
            CutVideoViewModel cutVideoViewModel2 = cutVideoRootScene.g;
            if (cutVideoViewModel2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("cutVideoViewModel");
                cutVideoViewModel2 = null;
            }
            int iLJIILJJIL = 0;
            if (!cutVideoViewModel2.fl1()) {
                CutVideoSingleBottomScene cutVideoSingleBottomScene = (CutVideoSingleBottomScene) cutVideoRootScene.c.getValue();
                cutVideoSingleBottomScene.getClass();
                int iLJIILJJIL2 = AVScreenAdaptPresenter.LIZ.LJIILJJIL(null);
                ViewGroup.LayoutParams layoutParams = ((Scene) cutVideoSingleBottomScene.e.getValue()).getView().getLayoutParams();
                Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                if (z) {
                    iDip2Px = iLJIILJJIL2;
                } else {
                    iDip2Px = (int) UIUtils.dip2Px(cutVideoSingleBottomScene.getActivity(), 132.0f);
                }
                marginLayoutParams.height = iDip2Px;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(((Scene) cutVideoSingleBottomScene.e.getValue()).getView(), marginLayoutParams);
                ViewGroup.LayoutParams layoutParams2 = cutVideoSingleBottomScene.LLJJIJIIJIL().getView().getLayoutParams();
                Intrinsics.checkNotNull(layoutParams2, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams2;
                if (z) {
                    iDip2Px2 = (int) (UIUtils.dip2Px(cutVideoSingleBottomScene.getActivity(), 5.5f) + iLJIILJJIL2);
                } else {
                    iDip2Px2 = 0;
                }
                marginLayoutParams2.bottomMargin = iDip2Px2;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(cutVideoSingleBottomScene.LLJJIJIIJIL().getView(), marginLayoutParams2);
            }
            EditCornerViewModel editCornerViewModel = this.l;
            if (editCornerViewModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("cornerViewModel");
                editCornerViewModel = null;
            }
            if (z) {
                iLJIILJJIL = AVScreenAdaptPresenter.LIZ.LJIILJJIL(null);
            }
            editCornerViewModel.Yk1(iLJIILJJIL);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:61:0x012a  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x012e  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0169  */
    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onActivityResult(int r13, int r14, android.content.Intent r15) {
        /*
            Method dump skipped, instructions count: 412
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.shortvideo.cut.VECutVideoActivity.onActivityResult(int, int, android.content.Intent):void");
    }
}
