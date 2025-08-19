package com.ss.android.ugc.aweme.tools.infini.cover.change;

import X.C0S6T;
import X.C1115050f0u;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C1G59;
import X.C2268221DjV;
import X.C2273661DsH;
import X.C2274291DtI;
import X.C717890Rz6;
import X.C718040RzL;
import X.C757550Tgs;
import X.C760850TmC;
import X.C761880Tnr;
import X.InterfaceC429780GmT;
import X.InterfaceC709770Rm0;
import X.InterfaceC720580S8f;
import android.content.Intent;
import android.os.Bundle;
import android.view.KeyEvent;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import com.GlobalProxyLancet;
import com.bytedance.als.dsl.AlsDSLKt;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.bytedance.services.apm.api.EnsureManager;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.adaptation.AbsActivityAdaptationActivity;
import com.ss.android.ugc.aweme.data.CreationModel;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.legoImp.task.backgroundstate.BackgroundStateDetectUtil;
import com.ss.android.ugc.aweme.log.ToolsLogBusiness;
import com.ss.android.ugc.aweme.property.EnableLargeTransaction;
import com.ss.android.ugc.aweme.property.EnableLargeTransactionNotReplaceIntent;
import com.ss.android.ugc.aweme.services.composer.editor.InfiniComposer;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniProjectData;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.tools.infini.core.eventdispatch.ActivityEventComponent;
import com.ss.android.ugc.aweme.tools.infini.cover.change.CoverChangeGroupScene;
import com.ss.android.ugc.tools.large.transaction.LargeTransaction;
import java.util.List;
import java.util.Set;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS362S0000000_9;
import kotlin.jvm.internal.ALambdaS901S0100000_17;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class CoverChangeActivity extends AbsActivityAdaptationActivity implements InterfaceC720580S8f {
    public static final /* synthetic */ int j = 0;
    public CoverChangeGroupScene d;
    public ActivityEventComponent e;
    public boolean f;
    public final Intent g = new Intent();
    public CreationData h;
    public InfiniComposer i;

    @Override // X.InterfaceC720580S8f
    public final boolean isRecording() {
        return this.f;
    }

    @Override // com.ss.android.ugc.aweme.adaptation.singlecreation.SCreationPreventionActivity, android.app.Activity
    public final void finish() {
        super.finish();
        this.f = false;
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
        super.onBackPressed();
        ActivityEventComponent activityEventComponent = this.e;
        if (activityEventComponent == null) {
            Intrinsics.throwUninitializedPropertyAccessException("activityEventDispatchApi");
            activityEventComponent = null;
        }
        activityEventComponent.getClass();
        new C718040RzL(activityEventComponent).onBackPressed();
    }

    @Override // com.ss.android.ugc.aweme.adaptation.AbsActivityAdaptationActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        this.f = false;
        C760850TmC.LIZIZ.LIZIZ();
        C757550Tgs.LIZ();
        C1115050f0u.LIZIZ();
        if (EnableLargeTransaction.LIZ()) {
            LargeTransaction.LIZ.getClass();
            LargeTransaction.LIZ(this);
        }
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
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.t.inf.cov.cha76.cov17", "com_ss_android_ugc_aweme_tools_infini_cover_change_CoverChangeActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.t.inf.cov.cha76.cov17", "com_ss_android_ugc_aweme_tools_infini_cover_change_CoverChangeActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // X.InterfaceC720580S8f
    public final void LJLLLL(boolean z) {
        this.f = false;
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
        CoverChangeGroupScene coverChangeGroupScene = this.d;
        if (coverChangeGroupScene == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootScene");
            coverChangeGroupScene = null;
        }
        coverChangeGroupScene.getClass();
        coverChangeGroupScene.vd0().LIZ(false);
        CreationData creationData = coverChangeGroupScene.b;
        Intrinsics.checkNotNull(creationData, "null cannot be cast to non-null type android.os.Parcelable");
        outState.putParcelable("creation_data", creationData);
        outState.putString("creation_id_save", coverChangeGroupScene.b.getEditContextModel().getCreationId());
        if (EnableLargeTransaction.LIZ()) {
            LargeTransaction largeTransaction = LargeTransaction.LIZ;
            j4();
            largeTransaction.getClass();
            LargeTransaction.LJIIL(this, outState);
        }
    }

    @Override // com.ss.android.ugc.aweme.adaptation.AbsActivityAdaptationActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        Object parcelableExtra;
        Integer numValueOf;
        InfiniProjectData editorData;
        List<InfiniPackData> packData;
        Object objCreateFailure;
        String strJoinToString$default;
        Set<String> setKeySet;
        String strJoinToString$default2;
        Set<String> setKeySet2;
        Integer numValueOf2;
        InfiniProjectData editorData2;
        List<InfiniPackData> packData2;
        String name = CoverChangeActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        this.f = true;
        if (EnableLargeTransaction.LIZ()) {
            LargeTransaction largeTransaction = LargeTransaction.LIZ;
            Intent intent = getIntent();
            Intent intent2 = this.g;
            largeTransaction.getClass();
            LargeTransaction.LIZLLL(this, intent, intent2, bundle, true);
        }
        Intent intentJ4 = j4();
        if (bundle != null) {
            parcelableExtra = bundle.getParcelable("creation_data");
            if (parcelableExtra == null) {
                IllegalAccessException illegalAccessException = new IllegalAccessException("savedInstanceState lost creation");
                CreativeMonitorExperiment creativeMonitorExperiment = CreativeMonitorExperiment.LIZ;
                EnsureManager.ensureNotReachHere(illegalAccessException, "");
            } else {
                CreationReviewerExtKt.g0((CreationData) parcelableExtra);
            }
            C0S6T c0s6t = C0S6T.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("generateCreationData: activity restart, result size ");
            CreationData creationData = (CreationData) parcelableExtra;
            if (creationData != null && (editorData2 = creationData.getEditorData()) != null && (packData2 = editorData2.getPackData()) != null) {
                numValueOf2 = Integer.valueOf(packData2.size());
            } else {
                numValueOf2 = null;
            }
            sb.append(numValueOf2);
            C1G59.LJI(c0s6t, StringBuilderCache.release(sb));
        } else {
            parcelableExtra = null;
        }
        if (parcelableExtra == null) {
            String stringExtra = intentJ4.getStringExtra("creation_model_creation_id");
            if (stringExtra != null && stringExtra.length() != 0) {
                CreationModel creationModelLIZ = C761880Tnr.LIZ().LIZ(stringExtra, C717890Rz6.LIZ);
                try {
                    parcelableExtra = CreationModel.LIZJ(creationModelLIZ, CreationData.class);
                    this.i = (InfiniComposer) creationModelLIZ.LIZ(InfiniComposer.class);
                    objCreateFailure = Unit.INSTANCE;
                    Result.m1866constructorimpl(objCreateFailure);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.t.inf.cov.cha76.cov17", "gecred", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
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
            } else {
                parcelableExtra = intentJ4.getParcelableExtra("creation_data");
                this.i = (InfiniComposer) intentJ4.getSerializableExtra("infini_composer");
                C0S6T c0s6t2 = C0S6T.LIZIZ;
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("generateCreationData: normal, result size ");
                CreationData creationData2 = (CreationData) parcelableExtra;
                if (creationData2 != null && (editorData = creationData2.getEditorData()) != null && (packData = editorData.getPackData()) != null) {
                    numValueOf = Integer.valueOf(packData.size());
                } else {
                    numValueOf = null;
                }
                sb3.append(numValueOf);
                C1G59.LJIILIIL(c0s6t2, StringBuilderCache.release(sb3));
            }
            if (parcelableExtra == null) {
                if (this.i == null) {
                    IllegalAccessException illegalAccessException2 = new IllegalAccessException("lose composer & creation data");
                    CreativeMonitorExperiment creativeMonitorExperiment3 = CreativeMonitorExperiment.LIZ;
                    EnsureManager.ensureNotReachHere(illegalAccessException2, "");
                    C1G59.LJI(ToolsLogBusiness.InfiniFramework.LIZIZ, "generateCreationData: build illegal");
                }
                parcelableExtra = new CreationData();
            }
        }
        this.h = (CreationData) parcelableExtra;
        C2268221DjV.LIZ().LJJJJLL().initVESDK();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(getWindow(), 128);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d0108);
        C2274291DtI.LIZ(this, new ALambdaS901S0100000_17(this, 448));
        AlsDSLKt.LIZ(this, AFLambdaS362S0000000_9.get$arr$(487));
        ObjectContainer objectContainerLJFF = AlsDSLKt.LIZJ(this).LJFF();
        if (objectContainerLJFF != null) {
            CreationData creationData3 = this.h;
            Intrinsics.checkNotNull(creationData3);
            this.d = new CoverChangeGroupScene(objectContainerLJFF, creationData3, this.i);
            C2273661DsH c2273661DsH = new C2273661DsH(this, CoverChangeGroupScene.class);
            c2273661DsH.LIZJ = R.id.lr2;
            c2273661DsH.LJ = new InterfaceC709770Rm0() { // from class: X.0Rz4
                @Override // X.InterfaceC709770Rm0
                public final Scene LIZ(ClassLoader classLoader, String str2, Bundle bundle2) {
                    Intrinsics.checkNotNullParameter(classLoader, "<unused var>");
                    Intrinsics.checkNotNullParameter(str2, "<unused var>");
                    CoverChangeGroupScene coverChangeGroupScene = this.LIZ.d;
                    if (coverChangeGroupScene == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("rootScene");
                        return null;
                    }
                    return coverChangeGroupScene;
                }
            };
            c2273661DsH.LIZLLL = false;
            c2273661DsH.LIZ();
            Object objLJII = objectContainerLJFF.LJII(null, InterfaceC429780GmT.class);
            Intrinsics.checkNotNull(objLJII, "null cannot be cast to non-null type com.ss.android.ugc.aweme.tools.infini.core.eventdispatch.ActivityEventComponent");
            this.e = (ActivityEventComponent) objLJII;
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), CoverChangeActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public final void onActivityResult(int i, int i2, Intent intent) {
        boolean zPush = SceneContextTracker.push(this, "onActivityResult", "activity");
        if (BackgroundStateDetectUtil.INSTANCE.isInit()) {
            BackgroundStateDetectUtil.callOnActivityResult("CoverChangeActivity");
        }
        super.onActivityResult(i, i2, intent);
        ActivityEventComponent activityEventComponent = null;
        if (EnableLargeTransaction.LIZ()) {
            LargeTransaction.LIZ.LJ(this, intent, null);
        }
        ActivityEventComponent activityEventComponent2 = this.e;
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
