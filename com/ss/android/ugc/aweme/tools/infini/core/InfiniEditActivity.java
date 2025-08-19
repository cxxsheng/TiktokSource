package com.ss.android.ugc.aweme.tools.infini.core;

import X.AbstractC761690TnY;
import X.C0GY5;
import X.C0L9S;
import X.C0QNU;
import X.C1115050f0u;
import X.C1278880jH9;
import X.C1G59;
import X.C2273661DsH;
import X.C2274291DtI;
import X.C2317371Fga;
import X.C2330901G5t;
import X.C3079011e;
import X.C500380Jd3;
import X.C697650RIa;
import X.C701690RXo;
import X.C702800Ral;
import X.C717890Rz6;
import X.C717940RzB;
import X.C718040RzL;
import X.C751160TRv;
import X.C754810TcS;
import X.C757550Tgs;
import X.C760850TmC;
import X.C761740Tnd;
import X.C761770Tng;
import X.C761780Tnh;
import X.C761790Tni;
import X.C761800Tnj;
import X.C761880Tnr;
import X.C761940Tnx;
import X.InterfaceC429780GmT;
import X.InterfaceC709770Rm0;
import X.InterfaceC720580S8f;
import X.InterfaceC771390U7q;
import Y.ACallableS429S0100000_42;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.als.dsl.AlsDSLKt;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.bytedance.scene.navigation.NavigationScene;
import com.bytedance.services.apm.api.EnsureManager;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.adaptation.AbsActivityAdaptationActivity;
import com.ss.android.ugc.aweme.data.CreationModel;
import com.ss.android.ugc.aweme.draft.DraftMonitorLog;
import com.ss.android.ugc.aweme.legoImp.task.backgroundstate.BackgroundStateDetectUtil;
import com.ss.android.ugc.aweme.log.ToolsLogBusiness;
import com.ss.android.ugc.aweme.note.NoteMobUtils;
import com.ss.android.ugc.aweme.note.NoteStage;
import com.ss.android.ugc.aweme.pad_impl.common.PadCommonServiceImpl;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.property.CoverAutoCutFrameExp;
import com.ss.android.ugc.aweme.property.EditMemoryTrimConfig;
import com.ss.android.ugc.aweme.property.EnableLargeTransaction;
import com.ss.android.ugc.aweme.property.EnableLargeTransactionNotReplaceIntent;
import com.ss.android.ugc.aweme.publish.EditorAnrCrashFixSwitch;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.services.composer.editor.InfiniComposer;
import com.ss.android.ugc.aweme.services.composer.editor.PackComposer;
import com.ss.android.ugc.aweme.services.composer.feature.FeatureConfig;
import com.ss.android.ugc.aweme.services.composer.feature.edit.PageEditor;
import com.ss.android.ugc.aweme.services.composer.feature.edit.basic.BasicEditor;
import com.ss.android.ugc.aweme.shortvideo.PublishNoLandingStack;
import com.ss.android.ugc.aweme.shortvideo.edit.EditFrameStageModel;
import com.ss.android.ugc.aweme.shortvideo.edit.newcover.pick.manager.AutoCutManager;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditContextModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModel;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationDataTemporarySaver;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackCoverModel;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniProjectData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniTimeStampData;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.performance.AVPerformance;
import com.ss.android.ugc.aweme.shortvideo.performance.PerfStepMonitor;
import com.ss.android.ugc.aweme.tools.infini.core.InfiniEditPageScene;
import com.ss.android.ugc.aweme.tools.infini.core.eventdispatch.ActivityEventComponent;
import com.ss.android.ugc.aweme.tools.infini.resource.LazyNLECKDownloader;
import com.ss.android.ugc.aweme.tools.infini.resource.NLEMusicDownloader;
import com.ss.android.ugc.aweme.utils.AVEditOptUtil;
import com.ss.android.ugc.aweme.utils.AVEditOptUtil$Companion$avEditOptimizer$2$1;
import com.ss.android.ugc.tools.large.transaction.LargeTransaction;
import com.ss.android.ugc.tools.performance.ALSComponentMonitor;
import com.ss.android.ugc.tools.performance.ProgressPerformanceMonitor;
import com.ss.ugc.aweme.creative.PublishModel;
import dmt.av.video.router.CreativeRouterBlockManager;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS316S0000000_18;
import kotlin.jvm.internal.AFLambdaS362S0000000_9;
import kotlin.jvm.internal.ALambdaS21S0000100_16;
import kotlin.jvm.internal.ALambdaS849S0100000_18;
import kotlin.jvm.internal.ALambdaS902S0100000_18;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsJVMKt;

/* loaded from: classes11.dex */
public class InfiniEditActivity extends AbsActivityAdaptationActivity implements InterfaceC720580S8f {

    /* renamed from: m, reason: collision with root package name */
    public static boolean f13208m = true;
    public InfiniEditPageScene d;
    public ViewGroup e;
    public boolean f = true;
    public final ProgressPerformanceMonitor g = new ProgressPerformanceMonitor("INFINI_EDIT_ACTIVITY_INIT", String.valueOf(-604212185));
    public ActivityEventComponent h;
    public boolean i;
    public final Intent j;
    public CreationData k;
    public InfiniComposer l;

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

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public final void onBackPressed() {
    }

    @Override // X.InterfaceC720580S8f
    public final boolean isRecording() {
        return this.i;
    }

    public final Intent j4() {
        if (EnableLargeTransaction.LIZ() && EnableLargeTransactionNotReplaceIntent.LIZ() && this.j.getExtras() != null) {
            return this.j;
        }
        Intent intent = super.getIntent();
        Intrinsics.checkNotNull(intent);
        return intent;
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onPause() {
        try {
            super.onPause();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.t.inf.co.inf22", "opau", "java/lang/Throwable", ProfileManager.VERSION);
            C1G59.LJIIIZ(C761940Tnx.LIZIZ, th);
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        EditReportModel editReportModel;
        super.onStart();
        CreationData creationData = this.k;
        if (creationData != null) {
            editReportModel = creationData.getEditReportModel();
        } else {
            editReportModel = null;
        }
        C702800Ral.LIZIZ(editReportModel);
    }

    public InfiniEditActivity() {
        new ArrayList();
        new ArrayList();
        this.j = new Intent();
    }

    @Override // com.ss.android.ugc.aweme.adaptation.singlecreation.SCreationPreventionActivity, android.app.Activity
    public final void finish() {
        Creation creation;
        FeatureConfig featureConfig;
        PageEditor pageEditor;
        BasicEditor basic;
        super.finish();
        CreationData creationData = this.k;
        if (creationData != null && (creation = creationData.getCreation()) != null && (featureConfig = creation.getFeatureConfig()) != null && (pageEditor = featureConfig.getPageEditor()) != null && (basic = pageEditor.getBasic()) != null && basic.getEnableAnim()) {
            overridePendingTransition(basic.getEnterAnim(), basic.getExitAnim());
        }
        this.i = false;
    }

    @Override // com.ss.android.ugc.aweme.adaptation.AbsActivityAdaptationActivity, com.ss.android.ugc.aweme.adaptation.singlecreation.SCreationPreventionActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onStop() {
        super.onStop();
        ALSComponentMonitor.LIZIZ("infini");
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.t.inf.co.inf22", "com_ss_android_ugc_aweme_tools_infini_core_InfiniEditActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // com.ss.android.ugc.aweme.adaptation.AbsActivityAdaptationActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        this.i = false;
        C760850TmC.LIZIZ.LIZIZ();
        C757550Tgs.LIZ();
        C1115050f0u.LIZIZ();
        if (CoverAutoCutFrameExp.LIZ()) {
            AutoCutManager autoCutManager = AutoCutManager.LIZ;
            AutoCutManager.LJFF.setEmpty();
            AutoCutManager.LJII.setEmpty();
            ((HashMap) AutoCutManager.LJIIL.getValue()).clear();
            AutoCutManager.LIZLLL = false;
            AutoCutManager.LJIIIIZZ = null;
            AutoCutManager.LIZJ = false;
        }
        if (EnableLargeTransaction.LIZ()) {
            LargeTransaction.LIZ.getClass();
            LargeTransaction.LIZ(this);
        }
        C717940RzB.LIZ = null;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0049  */
    @Override // com.ss.android.ugc.aweme.adaptation.AbsActivityAdaptationActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onResume() {
        /*
            r3 = this;
            super.onResume()
            com.ss.android.ugc.aweme.shortvideo.infini.CreationData r0 = r3.k
            if (r0 == 0) goto L16
            com.ss.android.ugc.aweme.shortvideo.infini.InfiniProjectData r0 = r0.getEditorData()
            if (r0 == 0) goto L16
            com.ss.android.ugc.aweme.shortvideo.infini.InfiniTimeStampData r0 = r0.getTimeStamp()
            if (r0 == 0) goto L16
            r0.recordActivityResume()
        L16:
            com.ss.android.ugc.aweme.shortvideo.infini.CreationData r1 = r3.k
            r0 = 0
            if (r1 == 0) goto L1f
            com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModel r0 = r1.getEditReportModel()
        L1f:
            X.C702800Ral.LIZ(r0)
            com.ss.android.ugc.aweme.shortvideo.infini.CreationData r0 = r3.k
            if (r0 == 0) goto L5b
            com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModel r0 = r0.getEditReportModel()
            if (r0 == 0) goto L5b
            com.ss.android.ugc.aweme.shortvideo.infini.CreationData r0 = r3.k
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModel r0 = r0.getEditReportModel()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            int r0 = r0.getDraftId()
            if (r0 > 0) goto L49
            com.ss.android.ugc.aweme.shortvideo.infini.CreationData r0 = r3.k
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            boolean r0 = r0.realFromDraft()
            if (r0 == 0) goto L5b
        L49:
            com.ss.android.ugc.aweme.shortvideo.infini.CreationData r0 = r3.k
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            com.ss.android.ugc.aweme.shortvideo.editmodel.EditContextModel r0 = r0.getEditContextModel()
            java.lang.String r1 = r0.getCreationId()
            java.lang.String r0 = "INE"
            com.ss.android.ugc.aweme.draft.DraftMonitorLog.LJIILL(r1, r0)
        L5b:
            boolean r0 = r3.f
            if (r0 == 0) goto L6d
            r0 = 0
            r3.f = r0
            android.content.Intent r2 = r3.getIntent()
            com.ss.android.ugc.aweme.shortvideo.infini.CreationData r1 = r3.k
            java.lang.String r0 = "ACTIVITY_RESUME"
            com.ss.android.ugc.aweme.draft.DraftMonitorLog.LIZLLL(r2, r1, r0)
        L6d:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.infini.core.InfiniEditActivity.onResume():void");
    }

    @Override // X.InterfaceC720580S8f
    public final void LJLLLL(boolean z) {
        this.i = false;
    }

    @Override // android.app.Activity
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        ActivityEventComponent activityEventComponent = this.h;
        if (activityEventComponent == null) {
            Intrinsics.throwUninitializedPropertyAccessException("activityEventDispatchApi");
            activityEventComponent = null;
        }
        activityEventComponent.getClass();
        return new C718040RzL(activityEventComponent).onTouchEvent(motionEvent);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity, android.content.ComponentCallbacks2
    public final void onTrimMemory(int i) {
        super.onTrimMemory(i);
        if (EditMemoryTrimConfig.LIZ()) {
            C2317371Fga.LIZJ.getClass();
            C1278880jH9.LIZ();
        }
    }

    public final Intent k4(Intent intent) {
        if (EnableLargeTransaction.LIZ()) {
            Intent intent2 = new Intent();
            LargeTransaction.LIZ.getClass();
            LargeTransaction.LIZLLL(this, intent, intent2, null, true);
            if (EnableLargeTransactionNotReplaceIntent.LIZ() && intent2.getExtras() != null) {
                return intent2;
            }
        }
        return intent;
    }

    @Override // com.ss.android.ugc.aweme.adaptation.AbsActivityAdaptationActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onSaveInstanceState(Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
        super.onSaveInstanceState(outState);
        InfiniEditPageScene infiniEditPageScene = this.d;
        if (infiniEditPageScene == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootScene");
            infiniEditPageScene = null;
        }
        infiniEditPageScene.saveInstanceState(outState);
        if (EnableLargeTransaction.LIZ()) {
            LargeTransaction largeTransaction = LargeTransaction.LIZ;
            j4();
            largeTransaction.getClass();
            LargeTransaction.LJIIL(this, outState);
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration newConfig) {
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        super.onConfigurationChanged(newConfig);
        if (!PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            try {
                PadCommonServiceImpl.LIZJ().setOrientationForBehind(this, newConfig);
            } catch (ClassCastException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.inf.co.inf22", "INVOKESPECIAL_com_ss_android_ugc_aweme_tools_infini_core_InfiniEditActivity_com_ss_android_ugc_aweme_lancet_pad_PadLancet_onConfigurationChanged", "java/lang/ClassCastException", ProfileManager.VERSION);
                ALog.e("PadLancet", "setOrientationForBehind error:can't cast to Activity");
            }
        }
        ActivityEventComponent activityEventComponent = this.h;
        if (activityEventComponent == null) {
            Intrinsics.throwUninitializedPropertyAccessException("activityEventDispatchApi");
            activityEventComponent = null;
        }
        activityEventComponent.getClass();
        new C718040RzL(activityEventComponent).onConfigurationChanged(newConfig);
    }

    @Override // com.ss.android.ugc.aweme.adaptation.AbsActivityAdaptationActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public final void onNewIntent(Intent intent) {
        boolean z;
        Parcelable parcelableExtra;
        if (intent != null && intent.hasExtra("target_intent")) {
            z = true;
        } else {
            z = false;
        }
        ActivityEventComponent activityEventComponent = null;
        if (z) {
            if (intent != null && (parcelableExtra = intent.getParcelableExtra("target_intent")) != null && (parcelableExtra instanceof Intent)) {
                Intent intent2 = (Intent) parcelableExtra;
                intent2.setExtrasClassLoader(getClassLoader());
                Intent intentK4 = k4(intent2);
                super.onNewIntent(intentK4);
                ActivityEventComponent activityEventComponent2 = this.h;
                if (activityEventComponent2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("activityEventDispatchApi");
                } else {
                    activityEventComponent = activityEventComponent2;
                }
                activityEventComponent.getClass();
                new C718040RzL(activityEventComponent).onNewIntent(intentK4);
                return;
            }
            return;
        }
        Intent intentK42 = k4(intent);
        super.onNewIntent(intentK42);
        ActivityEventComponent activityEventComponent3 = this.h;
        if (activityEventComponent3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("activityEventDispatchApi");
        } else {
            activityEventComponent = activityEventComponent3;
        }
        activityEventComponent.getClass();
        new C718040RzL(activityEventComponent).onNewIntent(intentK42);
    }

    @Override // com.ss.android.ugc.aweme.adaptation.AbsActivityAdaptationActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        Object creationData;
        String shootWay;
        NLEMusicDownloader nLEMusicDownloader;
        InfiniProjectData editorData;
        List<InfiniPackData> packData;
        InfiniPackData infiniPackData;
        InfiniPackCoverModel coverModel;
        String coverTimestamp;
        CreationData creationData2;
        PublishModel publishModel;
        float fFloatValue;
        InfiniProjectData editorData2;
        InfiniTimeStampData timeStamp;
        EditReportModel editReportModel;
        EditFrameStageModel editFrameStageModel;
        InfiniProjectData editorData3;
        InfiniTimeStampData timeStamp2;
        Creation creation;
        FeatureConfig featureConfig;
        PageEditor pageEditor;
        BasicEditor basic;
        CreationData creationData3;
        EditReportModel editReportModel2;
        CreationData creationData4;
        EditReportModel editReportModel3;
        PublishNoLandingStack publishNoLandingStack;
        InfiniComposer infiniComposer;
        EditReportModel editReportModel4;
        EditContextModel editContextModel;
        String creationId;
        CreationData creationData5;
        Integer numValueOf;
        Integer numValueOf2;
        List<PackComposer> packs;
        InfiniProjectData editorData4;
        List<InfiniPackData> packData2;
        Object objCreateFailure;
        Object obj;
        String strJoinToString$default;
        Set<String> setKeySet;
        String strJoinToString$default2;
        Set<String> setKeySet2;
        Integer numValueOf3;
        InfiniProjectData editorData5;
        List<InfiniPackData> packData3;
        String name = getClass().getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        C761740Tnd.LIZLLL(this.g, C761800Tnj.LIZLLL, C754810TcS.LIZLLL, C761780Tnh.LIZLLL);
        C761740Tnd.LIZLLL(this.g, new AbstractC761690TnY[0]);
        super.onCreate(bundle);
        C0QNU.LIZ("edit_page");
        if (EnableLargeTransaction.LIZ()) {
            LargeTransaction largeTransaction = LargeTransaction.LIZ;
            Intent intent = super.getIntent();
            Intent intent2 = this.j;
            largeTransaction.getClass();
            LargeTransaction.LIZLLL(this, intent, intent2, bundle, true);
        }
        C761740Tnd.LIZJ(this.g, C761790Tni.LIZLLL);
        Intent intentJ4 = j4();
        if (bundle != null) {
            Parcelable parcelable = bundle.getParcelable("creation_data");
            if (parcelable == null) {
                IllegalAccessException illegalAccessException = new IllegalAccessException("savedInstanceState lost creation");
                CreativeMonitorExperiment creativeMonitorExperiment = CreativeMonitorExperiment.LIZ;
                EnsureManager.ensureNotReachHere(illegalAccessException, "");
            } else {
                CreationReviewerExtKt.g0((CreationData) parcelable);
            }
            ToolsLogBusiness.InfiniFramework infiniFramework = ToolsLogBusiness.InfiniFramework.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("generateCreationData: activity restart, result size ");
            CreationData creationData6 = (CreationData) parcelable;
            if (creationData6 != null && (editorData5 = creationData6.getEditorData()) != null && (packData3 = editorData5.getPackData()) != null) {
                numValueOf3 = Integer.valueOf(packData3.size());
            } else {
                numValueOf3 = null;
            }
            sb.append(numValueOf3);
            C1G59.LJI(infiniFramework, StringBuilderCache.release(sb));
            creationData = parcelable;
            if (creationData6 != null) {
                InfiniProjectData editorData6 = creationData6.getEditorData();
                creationData = parcelable;
                if (editorData6 != null) {
                    InfiniTimeStampData timeStamp3 = editorData6.getTimeStamp();
                    creationData = parcelable;
                    if (timeStamp3 != null) {
                        timeStamp3.recordLaunchTime(System.currentTimeMillis(), System.currentTimeMillis(), System.currentTimeMillis());
                        creationData = parcelable;
                    }
                }
            }
        } else {
            creationData = null;
        }
        if (creationData == null) {
            String stringExtra = intentJ4.getStringExtra("creation_model_creation_id");
            if (stringExtra != null && stringExtra.length() != 0) {
                CreationModel creationModelLIZ = C761880Tnr.LIZ().LIZ(stringExtra, C717890Rz6.LIZ);
                try {
                    creationData = CreationModel.LIZJ(creationModelLIZ, CreationData.class);
                    this.l = (InfiniComposer) creationModelLIZ.LIZ(InfiniComposer.class);
                    objCreateFailure = Unit.INSTANCE;
                    Result.m1866constructorimpl(objCreateFailure);
                    obj = creationData;
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.t.inf.co.inf22", "gecred", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
                    obj = creationData;
                }
                if (Result.m1869exceptionOrNullimpl(objCreateFailure) != null) {
                    IllegalStateException illegalStateException = new IllegalStateException("Get CreationData failed");
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("Get CreationData failed");
                    Pair[] pairArr = new Pair[2];
                    Bundle extras = intentJ4.getExtras();
                    String str = "empty";
                    if (extras == null || (setKeySet2 = extras.keySet()) == null || (strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(setKeySet2, null, null, null, 0, null, null, 63, null)) == null) {
                        strJoinToString$default = "empty";
                    }
                    pairArr[0] = TuplesKt.to("intent", strJoinToString$default);
                    if (bundle != null && (setKeySet = bundle.keySet()) != null && (strJoinToString$default2 = CollectionsKt___CollectionsKt.joinToString$default(setKeySet, null, null, null, 0, null, null, 63, null)) != null) {
                        str = strJoinToString$default2;
                    }
                    pairArr[1] = TuplesKt.to("saveInstanceState", str);
                    sb2.append(MapsKt__MapsKt.mapOf(pairArr));
                    String strRelease = StringBuilderCache.release(sb2);
                    CreativeMonitorExperiment creativeMonitorExperiment2 = CreativeMonitorExperiment.LIZ;
                    EnsureManager.ensureNotReachHere(illegalStateException, strRelease);
                }
                Result.m1865boximpl(objCreateFailure);
                creationData = obj;
            } else {
                CreationData creationData7 = (CreationData) intentJ4.getParcelableExtra("creation_data");
                CreationData creationData8 = C701690RXo.LJ().LJIIL;
                if (creationData8 != null && creationData7 != null) {
                    C701690RXo.LJ().LJIILJJIL = creationData7;
                    creationData8.getShootModel().setMultiEditVideoRecordData(creationData7.getShootModel().getMultiEditVideoRecordData());
                    creationData5 = creationData8;
                } else {
                    creationData5 = creationData7;
                }
                this.l = (InfiniComposer) intentJ4.getSerializableExtra("infini_composer");
                ToolsLogBusiness.InfiniFramework infiniFramework2 = ToolsLogBusiness.InfiniFramework.LIZIZ;
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("generateCreationData: normal, result size ");
                if (creationData5 != null && (editorData4 = creationData5.getEditorData()) != null && (packData2 = editorData4.getPackData()) != null) {
                    numValueOf = Integer.valueOf(packData2.size());
                } else {
                    numValueOf = null;
                }
                sb3.append(numValueOf);
                sb3.append(", composer size ");
                InfiniComposer infiniComposer2 = this.l;
                if (infiniComposer2 != null && (packs = infiniComposer2.getPacks()) != null) {
                    numValueOf2 = Integer.valueOf(packs.size());
                } else {
                    numValueOf2 = null;
                }
                sb3.append(numValueOf2);
                C1G59.LJIILIIL(infiniFramework2, StringBuilderCache.release(sb3));
                creationData = creationData5;
            }
            if (creationData == null) {
                if (this.l == null) {
                    IllegalAccessException illegalAccessException2 = new IllegalAccessException("lose composer & creation data");
                    CreativeMonitorExperiment creativeMonitorExperiment3 = CreativeMonitorExperiment.LIZ;
                    EnsureManager.ensureNotReachHere(illegalAccessException2, "");
                    C1G59.LJI(ToolsLogBusiness.InfiniFramework.LIZIZ, "generateCreationData: build illegal");
                }
                creationData = new CreationData();
            }
        }
        CreationData creationData9 = (CreationData) creationData;
        this.g.LIZIZ(new C751160TRv(creationData9));
        C761740Tnd.LIZIZ(this.g, C761790Tni.LIZLLL);
        String creationId2 = creationData9.getEditContextModel().getCreationId();
        if (creationId2 == null) {
            creationId2 = C500380Jd3.LIZ();
        }
        ProgressPerformanceMonitor progressPerformanceMonitor = this.g;
        Intrinsics.checkNotNullParameter(creationId2, "creationId");
        ConcurrentHashMap<String, ProgressPerformanceMonitor> concurrentHashMap = C761770Tng.LIZ;
        if (concurrentHashMap.get(creationId2) == null) {
            concurrentHashMap.put(creationId2, progressPerformanceMonitor);
        }
        this.k = creationData9;
        C2330901G5t.LIZ();
        C717940RzB.LIZ = new InterfaceC771390U7q() { // from class: X.0TnX
            @Override // X.InterfaceC771390U7q
            public final String getCreationId() {
                CreationData creationData10 = this.LIZ.k;
                if (creationData10 != null) {
                    String creationId3 = creationData10.getEditContextModel().getCreationId();
                    if (creationId3 == null) {
                        String strLIZ = C500380Jd3.LIZ();
                        if (strLIZ != null) {
                            return strLIZ;
                        }
                    } else {
                        return creationId3;
                    }
                }
                return "";
            }
        };
        try {
            CreationData creationData10 = this.k;
            if (creationData10 != null && (editContextModel = creationData10.getEditContextModel()) != null && (creationId = editContextModel.getCreationId()) != null) {
                Lazy lazy = CreationDataTemporarySaver.LIZ;
                CreationDataTemporarySaver.LIZIZ = creationId;
                CreationDataTemporarySaver.LIZ();
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.inf.co.inf22", "com_ss_android_ugc_aweme_tools_infini_core_InfiniEditActivity__onCreate$___twin___", "java/lang/Exception", ProfileManager.VERSION);
        }
        if (C3079011e.LIZ()) {
            BtmSDK.INSTANCE.registerBtmPageOnCreate(this, "a1128.b323242", (String) null);
            Task.callInBackground(new ACallableS429S0100000_42(this, 22));
        }
        CreationData creationData11 = this.k;
        if (creationData11 != null && (editReportModel4 = creationData11.getEditReportModel()) != null) {
            shootWay = editReportModel4.getShootWay();
        } else {
            shootWay = null;
        }
        if (!CreativeRouterBlockManager.LIZ("InfiniEditActivity", shootWay)) {
            finish();
            return;
        }
        if (EditorAnrCrashFixSwitch.LIZ().getEnterEditorComposerCheckOpt() && (infiniComposer = this.l) != null) {
            if (!infiniComposer.getPacks().isEmpty()) {
                List<PackComposer> packs2 = infiniComposer.getPacks();
                if (!(packs2 instanceof Collection) || !packs2.isEmpty()) {
                    Iterator<T> it = packs2.iterator();
                    while (it.hasNext()) {
                        if (!(!((PackComposer) it.next()).getClips().isEmpty())) {
                        }
                    }
                }
            }
            finish();
            return;
        }
        if (bundle != null && (creationData3 = this.k) != null && (editReportModel2 = creationData3.getEditReportModel()) != null && editReportModel2.getPublishNoLanding() && (creationData4 = this.k) != null && (editReportModel3 = creationData4.getEditReportModel()) != null && (publishNoLandingStack = editReportModel3.getPublishNoLandingStack()) != null && publishNoLandingStack.processSavedActivity(this)) {
            return;
        }
        ALambdaS849S0100000_18 aLambdaS849S0100000_18 = new ALambdaS849S0100000_18(this, 440);
        ALambdaS902S0100000_18 aLambdaS902S0100000_18 = new ALambdaS902S0100000_18(this, 466);
        try {
            aLambdaS849S0100000_18.invoke();
            CreationData creationData12 = this.k;
            if (creationData12 != null && (creation = creationData12.getCreation()) != null && (featureConfig = creation.getFeatureConfig()) != null && (pageEditor = featureConfig.getPageEditor()) != null && (basic = pageEditor.getBasic()) != null && basic.getEnableAnim()) {
                overridePendingTransition(basic.getEnterAnim(), basic.getExitAnim());
            }
            CreationData creationData13 = this.k;
            if (creationData13 != null) {
                nLEMusicDownloader = new NLEMusicDownloader(creationData13);
            } else {
                nLEMusicDownloader = null;
            }
            C1115050f0u.LIZ(nLEMusicDownloader, new LazyNLECKDownloader());
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(getWindow(), 128);
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d0108);
            View viewFindViewById = findViewById(R.id.lr2);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            ViewGroup viewGroup = (ViewGroup) viewFindViewById;
            Intrinsics.checkNotNullParameter(viewGroup, "<set-?>");
            this.e = viewGroup;
            ALSComponentMonitor.LIZ("infini");
            AVPerformance aVPerformance = AVPerformance.a;
            aVPerformance.enter(this, "infini");
            aVPerformance.step("av_video_infini_edit_first_frame", "Activity_onCreate_start");
            PerfStepMonitor.LIZ.path("creative_tools_pref_path_edit_first_frame", new ALambdaS21S0000100_16(jCurrentTimeMillis, 22));
            Lazy<AVEditOptUtil$Companion$avEditOptimizer$2$1> lazy2 = AVEditOptUtil.LIZ;
            C0L9S.LIZ().LJ(AFLambdaS316S0000000_18.get$arr$(552));
            C697650RIa.LIZ(this).LIZJ = true;
            C2274291DtI.LIZ(this, new ALambdaS902S0100000_18(this, 465));
            AlsDSLKt.LIZ(this, AFLambdaS362S0000000_9.get$arr$(483));
            ObjectContainer objectContainerLJFF = AlsDSLKt.LIZJ(this).LJFF();
            if (objectContainerLJFF == null) {
                return;
            }
            DraftMonitorLog.LIZLLL(getIntent(), this.k, "ACTIVITY_CREATE");
            CreationData creationData14 = this.k;
            Intrinsics.checkNotNull(creationData14);
            this.d = new InfiniEditPageScene(objectContainerLJFF, creationData14, this.l, this.g);
            C2273661DsH c2273661DsH = new C2273661DsH(this, InfiniEditPageScene.class);
            c2273661DsH.LIZJ = R.id.lr2;
            c2273661DsH.LJ = new InterfaceC709770Rm0() { // from class: X.0Tnc
                @Override // X.InterfaceC709770Rm0
                public final Scene LIZ(ClassLoader classLoader, String str2, Bundle bundle2) {
                    Intrinsics.checkNotNullParameter(classLoader, "<unused var>");
                    Intrinsics.checkNotNullParameter(str2, "<unused var>");
                    InfiniEditPageScene infiniEditPageScene = this.LIZ.d;
                    if (infiniEditPageScene == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("rootScene");
                        return null;
                    }
                    return infiniEditPageScene;
                }
            };
            c2273661DsH.LIZLLL = false;
            c2273661DsH.LIZ();
            InfiniEditPageScene infiniEditPageScene = this.d;
            if (infiniEditPageScene == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rootScene");
                infiniEditPageScene = null;
            }
            NavigationScene navigationSceneLIZ = C0GY5.LIZ(infiniEditPageScene);
            if (navigationSceneLIZ != null) {
                d4(navigationSceneLIZ);
            }
            Long lValueOf = null;
            Object objLJII = objectContainerLJFF.LJII(null, InterfaceC429780GmT.class);
            Intrinsics.checkNotNull(objLJII, "null cannot be cast to non-null type com.ss.android.ugc.aweme.tools.infini.core.eventdispatch.ActivityEventComponent");
            this.h = (ActivityEventComponent) objLJII;
            CreationData creationData15 = this.k;
            if (creationData15 != null && (editorData3 = creationData15.getEditorData()) != null && (timeStamp2 = editorData3.getTimeStamp()) != null) {
                timeStamp2.recordActivityCreate(jCurrentTimeMillis, System.currentTimeMillis());
            }
            CreationData creationData16 = this.k;
            if (creationData16 != null && (editReportModel = creationData16.getEditReportModel()) != null && (editFrameStageModel = editReportModel.getEditFrameStageModel()) != null) {
                editFrameStageModel.setActivityCreateTime(jCurrentTimeMillis);
            }
            this.i = true;
            ToolsLogBusiness.InfiniFramework infiniFramework3 = ToolsLogBusiness.InfiniFramework.LIZIZ;
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("InfiniEditActivity onCreate: cost ");
            CreationData creationData17 = this.k;
            if (creationData17 != null && (editorData2 = creationData17.getEditorData()) != null && (timeStamp = editorData2.getTimeStamp()) != null) {
                lValueOf = Long.valueOf(timeStamp.getActivityCreateTimeCost());
            }
            sb4.append(lValueOf);
            sb4.append("ms");
            C1G59.LJIILIIL(infiniFramework3, StringBuilderCache.release(sb4));
            C761740Tnd.LIZIZ(this.g, C761800Tnj.LIZLLL);
            if (CreationReviewerExtKt.LLLZ(this.k)) {
                NoteMobUtils.LJJJJL(NoteStage.ENTER_EDIT, false, 0);
            }
            CreationData creationData18 = this.k;
            if (creationData18 == null || (editorData = creationData18.getEditorData()) == null || (packData = editorData.getPackData()) == null || (infiniPackData = (InfiniPackData) CollectionsKt___CollectionsKt.firstOrNull((List) packData)) == null || (coverModel = infiniPackData.getCoverModel()) == null || (coverTimestamp = coverModel.getCoverTimestamp()) == null || (creationData2 = this.k) == null || (publishModel = creationData2.getPublishModel()) == null) {
                return;
            }
            Float floatOrNull = StringsKt__StringNumberConversionsJVMKt.toFloatOrNull(coverTimestamp);
            if (floatOrNull != null) {
                fFloatValue = floatOrNull.floatValue();
            } else {
                fFloatValue = 0.0f;
            }
            publishModel.setCoverTsp(fFloatValue / 1000.0f);
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.t.inf.co.inf22", "cat1cra", "java/lang/Exception", ProfileManager.VERSION);
            C1G59.LJI(ToolsLogBusiness.InfiniFramework.LIZIZ, "InfiniEditActivity Crash => " + e2);
            aLambdaS902S0100000_18.invoke(e2);
        }
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyLongPress(int i, KeyEvent keyEvent) {
        ActivityEventComponent activityEventComponent = this.h;
        if (activityEventComponent == null) {
            Intrinsics.throwUninitializedPropertyAccessException("activityEventDispatchApi");
            activityEventComponent = null;
        }
        activityEventComponent.getClass();
        return new C718040RzL(activityEventComponent).onKeyLongPress(i, keyEvent);
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyUp(int i, KeyEvent keyEvent) {
        ActivityEventComponent activityEventComponent = this.h;
        if (activityEventComponent == null) {
            Intrinsics.throwUninitializedPropertyAccessException("activityEventDispatchApi");
            activityEventComponent = null;
        }
        activityEventComponent.getClass();
        return new C718040RzL(activityEventComponent).onKeyDown(i, keyEvent);
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public final void onActivityResult(int i, int i2, Intent intent) {
        boolean zPush = SceneContextTracker.push(this, "onActivityResult", "activity");
        if (BackgroundStateDetectUtil.INSTANCE.isInit()) {
            BackgroundStateDetectUtil.callOnActivityResult(getClass().getSimpleName());
        }
        super.onActivityResult(i, i2, intent);
        ActivityEventComponent activityEventComponent = null;
        if (EnableLargeTransaction.LIZ()) {
            LargeTransaction.LIZ.LJ(this, intent, null);
        }
        ActivityEventComponent activityEventComponent2 = this.h;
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
