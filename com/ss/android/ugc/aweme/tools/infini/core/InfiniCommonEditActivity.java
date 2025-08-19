package com.ss.android.ugc.aweme.tools.infini.core;

import X.C1115050f0u;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C1G59;
import X.C2268221DjV;
import X.C2273661DsH;
import X.C2274291DtI;
import X.C2330901G5t;
import X.C717890Rz6;
import X.C717940RzB;
import X.C717950RzC;
import X.C718040RzL;
import X.C757550Tgs;
import X.C760850TmC;
import X.C761880Tnr;
import X.InterfaceC1386550m4o;
import X.InterfaceC429780GmT;
import X.InterfaceC709770Rm0;
import X.InterfaceC720580S8f;
import X.InterfaceC771390U7q;
import android.content.Intent;
import android.os.Bundle;
import android.os.Parcelable;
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
import com.ss.android.ugc.aweme.property.EnableLargeTransaction;
import com.ss.android.ugc.aweme.property.EnableLargeTransactionNotReplaceIntent;
import com.ss.android.ugc.aweme.services.component.InfiniBusinessRootApi;
import com.ss.android.ugc.aweme.services.composer.editor.InfiniComposer;
import com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModel;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniProjectData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniTimeStampData;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.tools.infini.core.InfiniCommonEditGroupScene;
import com.ss.android.ugc.aweme.tools.infini.core.eventdispatch.ActivityEventComponent;
import com.ss.android.ugc.tools.large.transaction.LargeTransaction;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS315S0000000_17;
import kotlin.jvm.internal.AFLambdaS362S0000000_9;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.ALambdaS901S0100000_17;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class InfiniCommonEditActivity extends AbsActivityAdaptationActivity implements InterfaceC720580S8f {

    /* renamed from: m, reason: collision with root package name */
    public static final /* synthetic */ int f13207m = 0;
    public boolean d;
    public final Lazy e = LazyKt__LazyJVMKt.lazy(AFLambdaS315S0000000_17.get$arr$(283));
    public final Lazy f = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 487));
    public InfiniScenario g;
    public CreationData h;
    public InfiniComposer i;
    public BussinessData j;
    public InfiniCommonEditGroupScene k;
    public ActivityEventComponent l;

    @Override // X.InterfaceC720580S8f
    public final boolean isRecording() {
        return this.d;
    }

    public final Intent j4() {
        return (Intent) this.f.getValue();
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public final void onBackPressed() {
        ActivityEventComponent activityEventComponent = this.l;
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
        C760850TmC.LIZIZ.LIZIZ();
        C757550Tgs.LIZ();
        C1115050f0u.LIZIZ();
        if (EnableLargeTransaction.LIZ()) {
            LargeTransaction.LIZ.getClass();
            LargeTransaction.LIZ(this);
        }
        C717940RzB.LIZ = null;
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
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.t.inf.co.InfiniCommonEditActivity", "com_ss_android_ugc_aweme_tools_infini_core_InfiniCommonEditActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.t.inf.co.InfiniCommonEditActivity", "com_ss_android_ugc_aweme_tools_infini_core_InfiniCommonEditActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // X.InterfaceC720580S8f
    public final void LJLLLL(boolean z) {
        this.d = false;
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
        InfiniBusinessRootApi infiniBusinessRootApi;
        Intrinsics.checkNotNullParameter(outState, "outState");
        super.onSaveInstanceState(outState);
        InfiniCommonEditGroupScene infiniCommonEditGroupScene = this.k;
        if (infiniCommonEditGroupScene == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootScene");
            infiniCommonEditGroupScene = null;
        }
        infiniCommonEditGroupScene.getClass();
        InterfaceC1386550m4o interfaceC1386550m4o = infiniCommonEditGroupScene.g;
        if ((interfaceC1386550m4o instanceof InfiniBusinessRootApi) && (infiniBusinessRootApi = (InfiniBusinessRootApi) interfaceC1386550m4o) != null) {
            infiniBusinessRootApi.saveInstanceState(outState);
        }
        CreationData creationData = infiniCommonEditGroupScene.c;
        Intrinsics.checkNotNull(creationData, "null cannot be cast to non-null type android.os.Parcelable");
        outState.putParcelable("creation_data", creationData);
        outState.putString("creation_id_save", infiniCommonEditGroupScene.c.getEditContextModel().getCreationId());
        InfiniComposer infiniComposer = infiniCommonEditGroupScene.d;
        if (infiniComposer != null) {
            outState.putSerializable("infini_composer", infiniComposer);
        }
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
        InfiniScenario next;
        Parcelable parcelableExtra2;
        EditReportModel editReportModel;
        Integer numValueOf;
        BaseShortVideoContext baseShortVideoContext;
        EditReportModel editReportModel2;
        Integer numValueOf2;
        InfiniProjectData editorData;
        List<InfiniPackData> packData;
        Object objCreateFailure;
        String strJoinToString$default;
        Set<String> setKeySet;
        String strJoinToString$default2;
        Set<String> setKeySet2;
        Integer numValueOf3;
        InfiniProjectData editorData2;
        InfiniTimeStampData timeStamp;
        InfiniProjectData editorData3;
        List<InfiniPackData> packData2;
        String name = InfiniCommonEditActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        if (EnableLargeTransaction.LIZ()) {
            LargeTransaction largeTransaction = LargeTransaction.LIZ;
            Intent intent = getIntent();
            Intent intent2 = (Intent) this.e.getValue();
            largeTransaction.getClass();
            LargeTransaction.LIZLLL(this, intent, intent2, bundle, true);
        }
        if (bundle != null) {
            parcelableExtra = bundle.getParcelable("creation_data");
            if (parcelableExtra == null) {
                IllegalAccessException illegalAccessException = new IllegalAccessException("savedInstanceState lost creation");
                CreativeMonitorExperiment creativeMonitorExperiment = CreativeMonitorExperiment.LIZ;
                EnsureManager.ensureNotReachHere(illegalAccessException, "");
            } else {
                CreationReviewerExtKt.g0((CreationData) parcelableExtra);
            }
            C717950RzC c717950RzC = C717950RzC.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("generateCreationData: activity restart, result size ");
            CreationData creationData = (CreationData) parcelableExtra;
            if (creationData != null && (editorData3 = creationData.getEditorData()) != null && (packData2 = editorData3.getPackData()) != null) {
                numValueOf3 = Integer.valueOf(packData2.size());
            } else {
                numValueOf3 = null;
            }
            sb.append(numValueOf3);
            C1G59.LJI(c717950RzC, StringBuilderCache.release(sb));
            if (creationData != null && (editorData2 = creationData.getEditorData()) != null && (timeStamp = editorData2.getTimeStamp()) != null) {
                timeStamp.recordLaunchTime(System.currentTimeMillis(), System.currentTimeMillis(), System.currentTimeMillis());
            }
            this.i = (InfiniComposer) bundle.getSerializable("infini_composer");
        } else {
            parcelableExtra = null;
        }
        if (parcelableExtra == null) {
            String stringExtra = j4().getStringExtra("creation_model_creation_id");
            if (stringExtra != null && stringExtra.length() != 0) {
                CreationModel creationModelLIZ = C761880Tnr.LIZ().LIZ(stringExtra, C717890Rz6.LIZ);
                try {
                    parcelableExtra = CreationModel.LIZJ(creationModelLIZ, CreationData.class);
                    this.i = (InfiniComposer) creationModelLIZ.LIZ(InfiniComposer.class);
                    objCreateFailure = Unit.INSTANCE;
                    Result.m1866constructorimpl(objCreateFailure);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.t.inf.co.InfiniCommonEditActivity", "gecred", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
                }
                if (Result.m1869exceptionOrNullimpl(objCreateFailure) != null) {
                    IllegalStateException illegalStateException = new IllegalStateException("Get CreationData failed");
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("Get CreationData failed");
                    Pair[] pairArr = new Pair[2];
                    Bundle extras = j4().getExtras();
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
                parcelableExtra = j4().getParcelableExtra("creation_data");
                this.i = (InfiniComposer) j4().getSerializableExtra("infini_composer");
                C717950RzC c717950RzC2 = C717950RzC.LIZIZ;
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("generateCreationData: normal, result size ");
                CreationData creationData2 = (CreationData) parcelableExtra;
                if (creationData2 != null && (editorData = creationData2.getEditorData()) != null && (packData = editorData.getPackData()) != null) {
                    numValueOf2 = Integer.valueOf(packData.size());
                } else {
                    numValueOf2 = null;
                }
                sb3.append(numValueOf2);
                C1G59.LJIILIIL(c717950RzC2, StringBuilderCache.release(sb3));
            }
            if (parcelableExtra == null) {
                if (this.i == null) {
                    IllegalAccessException illegalAccessException2 = new IllegalAccessException("lose composer & creation data");
                    CreativeMonitorExperiment creativeMonitorExperiment3 = CreativeMonitorExperiment.LIZ;
                    EnsureManager.ensureNotReachHere(illegalAccessException2, "");
                    C1G59.LJI(C717950RzC.LIZIZ, "generateCreationData: build illegal");
                } else {
                    parcelableExtra = new CreationData();
                }
            }
        }
        String stringExtra2 = j4().getStringExtra("enter_from");
        if (stringExtra2 != null && (baseShortVideoContext = (BaseShortVideoContext) parcelableExtra) != null && (editReportModel2 = baseShortVideoContext.getEditReportModel()) != null) {
            editReportModel2.setEnterFrom(stringExtra2);
        }
        int intExtra = j4().getIntExtra("request_code", -1);
        CreationData creationData3 = (CreationData) parcelableExtra;
        if (creationData3 != null && (editReportModel = creationData3.getEditReportModel()) != null) {
            if (intExtra != -1) {
                numValueOf = Integer.valueOf(intExtra);
            } else {
                numValueOf = null;
            }
            editReportModel.setRequestCode(numValueOf);
        }
        this.h = creationData3;
        if (creationData3 == null && this.i == null) {
            finish();
            return;
        }
        Iterator<InfiniScenario> it = InfiniScenario.getEntries().iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (next.getTag() == j4().getIntExtra("scenario_type", InfiniScenario.NONE.getTag())) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        InfiniScenario infiniScenario = next;
        if (infiniScenario == null) {
            infiniScenario = InfiniScenario.NONE;
        }
        this.g = infiniScenario;
        if (infiniScenario == null) {
            Intrinsics.throwUninitializedPropertyAccessException("scenario");
        }
        InfiniScenario infiniScenario2 = InfiniScenario.NONE;
        if (bundle == null || (parcelableExtra2 = bundle.getParcelable("bussiness_data")) == null) {
            parcelableExtra2 = j4().getParcelableExtra("bussiness_data");
        }
        this.j = (BussinessData) parcelableExtra2;
        C2268221DjV.LIZ().LJJJJLL().initVESDK();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(getWindow(), 128);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d0108);
        C2274291DtI.LIZ(this, new ALambdaS901S0100000_17(this, 418));
        AlsDSLKt.LIZ(this, AFLambdaS362S0000000_9.get$arr$(482));
        C2330901G5t.LIZ();
        C717940RzB.LIZ = new InterfaceC771390U7q() { // from class: X.0Rz8
            @Override // X.InterfaceC771390U7q
            public final String getCreationId() {
                CreationData creationData4 = this.LIZ.h;
                if (creationData4 != null) {
                    String creationId = creationData4.getEditContextModel().getCreationId();
                    if (creationId == null) {
                        String strLIZ = C500380Jd3.LIZ();
                        if (strLIZ != null) {
                            return strLIZ;
                        }
                    } else {
                        return creationId;
                    }
                }
                return "";
            }
        };
        ObjectContainer objectContainerLJFF = AlsDSLKt.LIZJ(this).LJFF();
        if (objectContainerLJFF == null) {
            return;
        }
        InfiniScenario infiniScenario3 = this.g;
        if (infiniScenario3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("scenario");
            infiniScenario3 = null;
        }
        CreationData creationData4 = this.h;
        Intrinsics.checkNotNull(creationData4);
        this.k = new InfiniCommonEditGroupScene(objectContainerLJFF, infiniScenario3, creationData4, this.i, this.j);
        C2273661DsH c2273661DsH = new C2273661DsH(this, InfiniCommonEditGroupScene.class);
        c2273661DsH.LIZJ = R.id.lr2;
        c2273661DsH.LJ = new InterfaceC709770Rm0() { // from class: X.0Rz9
            @Override // X.InterfaceC709770Rm0
            public final Scene LIZ(ClassLoader classLoader, String str2, Bundle bundle2) {
                Intrinsics.checkNotNullParameter(classLoader, "<unused var>");
                Intrinsics.checkNotNullParameter(str2, "<unused var>");
                InfiniCommonEditGroupScene infiniCommonEditGroupScene = this.LIZ.k;
                if (infiniCommonEditGroupScene == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("rootScene");
                    return null;
                }
                return infiniCommonEditGroupScene;
            }
        };
        c2273661DsH.LIZLLL = false;
        c2273661DsH.LIZ();
        Object objLJII = objectContainerLJFF.LJII(null, InterfaceC429780GmT.class);
        Intrinsics.checkNotNull(objLJII, "null cannot be cast to non-null type com.ss.android.ugc.aweme.tools.infini.core.eventdispatch.ActivityEventComponent");
        this.l = (ActivityEventComponent) objLJII;
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), InfiniCommonEditActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public final void onActivityResult(int i, int i2, Intent intent) {
        boolean zPush = SceneContextTracker.push(this, "onActivityResult", "activity");
        if (BackgroundStateDetectUtil.INSTANCE.isInit()) {
            BackgroundStateDetectUtil.callOnActivityResult("InfiniCommonEditActivity");
        }
        super.onActivityResult(i, i2, intent);
        ActivityEventComponent activityEventComponent = null;
        if (EnableLargeTransaction.LIZ()) {
            LargeTransaction.LIZ.LJ(this, intent, null);
        }
        ActivityEventComponent activityEventComponent2 = this.l;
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
