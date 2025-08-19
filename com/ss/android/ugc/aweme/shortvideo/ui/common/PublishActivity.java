package com.ss.android.ugc.aweme.shortvideo.ui.common;

import X.AbstractC2274651Dts;
import X.C0QNU;
import X.C0R66;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C2268221DjV;
import X.C2273661DsH;
import X.C2274291DtI;
import X.C3079011e;
import X.C682030QiM;
import X.C718120RzT;
import X.C758940Tj7;
import X.C759350Tjm;
import X.C759820TkX;
import X.C761480TnD;
import X.C761500TnF;
import X.InterfaceC709770Rm0;
import X.InterfaceC720580S8f;
import X.InterfaceC761520TnH;
import Y.ACallableS392S0100000_4;
import Y.ACallableS429S0100000_42;
import android.content.Intent;
import android.os.Bundle;
import android.view.KeyEvent;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.als.dsl.AlsDSLKt;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.bytedance.scene.navigation.NavigationScene;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.gyf.barlibrary.ImmersionBar;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.adaptation.singlecreation.SCHandleActivityMethods;
import com.ss.android.ugc.aweme.adaptation.singlecreation.SCreationPreventionActivity;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import com.ss.android.ugc.aweme.legoImp.task.backgroundstate.BackgroundStateDetectUtil;
import com.ss.android.ugc.aweme.property.EnableLargeTransaction;
import com.ss.android.ugc.aweme.property.StudioCreateCameraSpecificationsRecord;
import com.ss.android.ugc.aweme.property.ToolSingleCreationDebugForceCheck;
import com.ss.android.ugc.aweme.publish.PublishPageAnimation;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationDataTemporarySaver;
import com.ss.android.ugc.aweme.shortvideo.performance.PerfStepMonitor;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.PublishPageParams;
import com.ss.android.ugc.aweme.shortvideo.ui.common.floatmanager.FloatManager;
import com.ss.android.ugc.aweme.shortvideo.ui.common.rootscenes.BasePublishRootScene;
import com.ss.android.ugc.aweme.shortvideo.ui.common.utils.LoginManager;
import com.ss.android.ugc.aweme.shortvideo.ui.common.utils.PublishRootSceneFactory;
import com.ss.android.ugc.aweme.singlecreation.SingleCreationIgnoreTag;
import com.ss.android.ugc.aweme.wavepublish.infini.experiments.TmpPublishBugfixCameraClientApiNullCheckSwitch;
import com.ss.android.ugc.tools.large.transaction.LargeTransaction;
import dmt.av.video.router.CreativeRouterBlockManager;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS371S0000000_16;
import kotlin.jvm.internal.AFLambdaS375S0000000_18;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.ALambdaS849S0100000_18;
import kotlin.jvm.internal.ALambdaS901S0100000_17;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class PublishActivity extends SCreationPreventionActivity implements InterfaceC720580S8f {
    public static final /* synthetic */ int k = 0;
    public PublishPageParams c;
    public boolean j;
    public final C718120RzT b = new C718120RzT(new ALambdaS848S0100000_17(this, 218));
    public final Lazy d = LazyKt__LazyJVMKt.lazy(new ALambdaS849S0100000_18(this, 161));
    public final Lazy e = LazyKt__LazyJVMKt.lazy(new ALambdaS849S0100000_18(this, 157));
    public final Lazy f = LazyKt__LazyJVMKt.lazy(new ALambdaS849S0100000_18(this, BalanceExecutionNormalLow.ID));
    public final Lazy g = LazyKt__LazyJVMKt.lazy(new ALambdaS849S0100000_18(this, 158));
    public final Lazy h = LazyKt__LazyJVMKt.lazy(new ALambdaS849S0100000_18(this, 159));
    public final Lazy i = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 217));

    @Override // com.ss.android.ugc.aweme.adaptation.singlecreation.SCreationPreventionActivity
    public final boolean X3() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.adaptation.singlecreation.SCreationPreventionActivity
    public final boolean Y3() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.adaptation.singlecreation.SCreationPreventionActivity
    public final boolean Z3() {
        return false;
    }

    @Override // X.InterfaceC720580S8f
    public final boolean isRecording() {
        return this.j;
    }

    @Override // com.ss.android.ugc.aweme.adaptation.singlecreation.SCreationPreventionActivity, android.app.Activity
    public final void finish() {
        super.finish();
        this.j = false;
        ((PublishPageAnimation) this.i.getValue()).LIZJ(this);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public final void onBackPressed() {
        if (((C759820TkX) this.f.getValue()).LIZJ()) {
            return;
        }
        super.onBackPressed();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        PerfStepMonitor.LIZ.path("creative_tools_pref_path_publish_first_frame", AFLambdaS371S0000000_16.get$arr$(305));
        super.onResume();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        this.j = false;
        ImmersionBar.with(this).destroy();
        this.b.getClass();
        C718120RzT.LIZ(this);
        C759350Tjm c759350Tjm = (C759350Tjm) ((C758940Tj7) this.g.getValue()).LIZIZ.getValue();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(c759350Tjm.LIZ.getViewTreeObserver(), c759350Tjm.LJFF);
        c759350Tjm.LJ.clear();
    }

    @Override // com.ss.android.ugc.aweme.adaptation.singlecreation.SCreationPreventionActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sho.ui.com.pub21", "com_ss_android_ugc_aweme_shortvideo_ui_common_PublishActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.sho.ui.com.pub21", "com_ss_android_ugc_aweme_shortvideo_ui_common_PublishActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // X.InterfaceC720580S8f
    public final void LJLLLL(boolean z) {
        this.j = false;
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public final void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
    }

    @Override // androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onSaveInstanceState(Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
        super.onSaveInstanceState(outState);
        this.b.LJ(this, outState);
    }

    @Override // android.app.Activity
    public final void onRestoreInstanceState(Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(savedInstanceState, "savedInstanceState");
        super.onRestoreInstanceState(savedInstanceState);
        Task.callInBackground(new ACallableS392S0100000_4(savedInstanceState, 28));
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        NavigationScene navigationSceneLIZ;
        String name = PublishActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        PerfStepMonitor.LIZ.path("creative_tools_pref_path_publish_first_frame", AFLambdaS371S0000000_16.get$arr$(304));
        this.b.LIZLLL(this, bundle);
        super.onCreate(bundle);
        C0QNU.LIZ("publish_page");
        if (((Boolean) TmpPublishBugfixCameraClientApiNullCheckSwitch.LIZ.getValue()).booleanValue() && C2268221DjV.LIZ() == null) {
            finish();
            return;
        }
        C2268221DjV.LIZ().LJJIL().LIZJ();
        this.j = true;
        C718120RzT c718120RzT = this.b;
        AFLambdaS375S0000000_18 func = AFLambdaS375S0000000_18.get$arr$(98);
        c718120RzT.getClass();
        Intrinsics.checkNotNullParameter(func, "func");
        PublishPageParams publishPageParams = (PublishPageParams) func.invoke(c718120RzT.LIZJ());
        if (publishPageParams == null) {
            finish();
            return;
        }
        this.c = publishPageParams;
        PublishPageParams publishPageParams2 = this.c;
        PublishPageParams publishPageParams3 = null;
        if (publishPageParams2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pageParams");
            publishPageParams2 = null;
        }
        if (!CreativeRouterBlockManager.LIZ("PublishActivity", publishPageParams2.a.getMobData().getEditReportModel().getShootWay())) {
            finish();
            return;
        }
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d0109);
        ImmersionBar immersionBarWith = ImmersionBar.with(this);
        immersionBarWith.statusBarColor(R.color.__res_0x7f061bd2);
        immersionBarWith.autoStatusBarDarkModeEnable(true);
        immersionBarWith.fitsSystemWindows(true);
        if (StudioCreateCameraSpecificationsRecord.LIZ()) {
            immersionBarWith.navigationBarColor(R.color.__res_0x7f061bd2);
            immersionBarWith.autoNavigationBarDarkModeEnable(true, 1.0f);
        }
        immersionBarWith.init();
        PublishPageParams publishPageParams4 = this.c;
        if (publishPageParams4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pageParams");
            publishPageParams4 = null;
        }
        C2274291DtI.LIZ(this, new ALambdaS901S0100000_17(PublishActivityKt.LIZ(publishPageParams4), 197));
        AlsDSLKt.LIZ(this, new ALambdaS901S0100000_17(this, 198));
        ObjectContainer objectContainerLJFF = AlsDSLKt.LIZJ(this).LJFF();
        if (objectContainerLJFF != null) {
            PublishPageParams publishPageParams5 = this.c;
            if (publishPageParams5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("pageParams");
                publishPageParams5 = null;
            }
            C761500TnF c761500TnF = (C761500TnF) this.d.getValue();
            Object value = this.e.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            C761480TnD c761480TnDLIZ = PublishRootSceneFactory.LIZ(objectContainerLJFF, publishPageParams5, c761500TnF, (FloatManager) value, (C759820TkX) this.f.getValue(), (C758940Tj7) this.g.getValue(), (LoginManager) this.h.getValue());
            LoginManager loginManager = (LoginManager) this.h.getValue();
            BasePublishRootScene rootScene = c761480TnDLIZ.LIZIZ;
            loginManager.getClass();
            Intrinsics.checkNotNullParameter(rootScene, "rootScene");
            C0R66.LJIIIZ(rootScene, loginManager.a).getLifecycle().addObserver(loginManager);
            Class<? extends BasePublishRootScene> cls = c761480TnDLIZ.LIZ;
            final BasePublishRootScene basePublishRootScene = c761480TnDLIZ.LIZIZ;
            C2273661DsH c2273661DsH = new C2273661DsH(this, cls);
            c2273661DsH.LIZJ = R.id.i58;
            c2273661DsH.LJ = new InterfaceC709770Rm0() { // from class: X.0TnE
                @Override // X.InterfaceC709770Rm0
                public final Scene LIZ(ClassLoader classLoader, String str, Bundle bundle2) {
                    Intrinsics.checkNotNullParameter(classLoader, "<unused var>");
                    Intrinsics.checkNotNullParameter(str, "<unused var>");
                    return basePublishRootScene;
                }
            };
            c2273661DsH.LIZLLL = false;
            AbstractC2274651Dts abstractC2274651DtsLIZ = c2273661DsH.LIZ().LIZ();
            if (abstractC2274651DtsLIZ != null && (navigationSceneLIZ = C682030QiM.LIZ(abstractC2274651DtsLIZ)) != null) {
                d4(navigationSceneLIZ);
                SCHandleActivityMethods sCHandleActivityMethodsC4 = c4();
                if (sCHandleActivityMethodsC4 != null) {
                    sCHandleActivityMethodsC4.LJFF = SingleCreationIgnoreTag.class;
                }
                boolean zBooleanValue = ((Boolean) ToolSingleCreationDebugForceCheck.LIZ.getValue()).booleanValue();
                SCHandleActivityMethods sCHandleActivityMethodsC42 = c4();
                if (sCHandleActivityMethodsC42 != null) {
                    sCHandleActivityMethodsC42.LJI = zBooleanValue;
                }
            }
        }
        if (C3079011e.LIZ()) {
            BtmSDK.INSTANCE.registerBtmPageOnCreate(this, "a1128.b154039", (String) null);
            Task.callInBackground(new ACallableS429S0100000_42(this, 21));
        }
        try {
            Lazy lazy = CreationDataTemporarySaver.LIZ;
            PublishPageParams publishPageParams6 = this.c;
            if (publishPageParams6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("pageParams");
            } else {
                publishPageParams3 = publishPageParams6;
            }
            String creationId = publishPageParams3.a.getCreationId();
            Intrinsics.checkNotNullParameter(creationId, "<set-?>");
            CreationDataTemporarySaver.LIZIZ = creationId;
            CreationDataTemporarySaver.LIZ();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.ui.com.pub21", "com_ss_android_ugc_aweme_shortvideo_ui_common_PublishActivity__onCreate$___twin___", "java/lang/Exception", ProfileManager.VERSION);
        }
        C758940Tj7 c758940Tj7 = (C758940Tj7) this.g.getValue();
        C759350Tjm c759350Tjm = (C759350Tjm) c758940Tj7.LIZIZ.getValue();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(c759350Tjm.LIZ.getViewTreeObserver(), c759350Tjm.LJFF);
        C759350Tjm c759350Tjm2 = (C759350Tjm) c758940Tj7.LIZIZ.getValue();
        c759350Tjm2.getClass();
        c759350Tjm2.LJ.add(c758940Tj7);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), PublishActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public final void onActivityResult(int i, int i2, Intent intent) {
        Integer numValueOf;
        boolean zPush = SceneContextTracker.push(this, "onActivityResult", "activity");
        if (BackgroundStateDetectUtil.INSTANCE.isInit()) {
            BackgroundStateDetectUtil.callOnActivityResult("PublishActivity");
        }
        super.onActivityResult(i, i2, intent);
        C759820TkX c759820TkX = (C759820TkX) this.f.getValue();
        c759820TkX.getClass();
        PublishPageParams publishPageParams = null;
        if (EnableLargeTransaction.LIZ()) {
            LargeTransaction.LIZ.LJ(c759820TkX.LIZ, intent, null);
        }
        InterfaceC761520TnH interfaceC761520TnH = c759820TkX.LIZJ.get(i);
        if (interfaceC761520TnH != null) {
            interfaceC761520TnH.LIZ(i2, intent);
        }
        if (i2 == -1) {
            if (intent != null) {
                numValueOf = Integer.valueOf(intent.getIntExtra("chapter_recommend_source", 0));
                if (numValueOf == null || numValueOf.intValue() != 0) {
                }
            } else {
                numValueOf = null;
            }
            PublishPageParams publishPageParams2 = this.c;
            if (publishPageParams2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("pageParams");
            } else {
                publishPageParams = publishPageParams2;
            }
            publishPageParams.a.getPublishModel().setChapterRecommendSource(numValueOf);
        }
        SceneContextTracker.pop(zPush);
    }
}
