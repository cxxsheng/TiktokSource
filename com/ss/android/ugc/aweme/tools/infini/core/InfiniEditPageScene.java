package com.ss.android.ugc.aweme.tools.infini.core;

import X.AbstractC2274071Dsw;
import X.AbstractC2274651Dts;
import X.AbstractC761690TnY;
import X.C0R65;
import X.C0R7M;
import X.C0RSY;
import X.C0T4I;
import X.C0T4K;
import X.C0XD9;
import X.C1774640wAl;
import X.C1882900yzN;
import X.C1G59;
import X.C2274291DtI;
import X.C2276561Dwx;
import X.C2311791FUg;
import X.C2311811FUi;
import X.C3160014h;
import X.C701690RXo;
import X.C717750Rys;
import X.C721230SAs;
import X.C729620Scv;
import X.C761740Tnd;
import X.C764020TrJ;
import X.C764080TrP;
import X.C764090TrQ;
import X.C764100TrR;
import X.InterfaceC1386550m4o;
import X.InterfaceC2273981Dsn;
import X.InterfaceC680210QfQ;
import X.InterfaceC693700R2v;
import X.InterfaceC717760Ryt;
import X.InterfaceC741680SwN;
import X.InterfaceC756950Tfu;
import X.InterfaceC764050TrM;
import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.als.dsl.AlsDSLKt;
import com.bytedance.als.ui.group.UIGroupLogicComponent;
import com.bytedance.ies.dmt.ui.widget.DmtEditText;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.AvOutsideServiceImpl;
import com.ss.android.ugc.aweme.adaptation.singlecreation.ab.SCreationConfig;
import com.ss.android.ugc.aweme.adaptation.singlecreation.util.CallResult;
import com.ss.android.ugc.aweme.adaptation.singlecreation.util.SingleCreativeCallScope;
import com.ss.android.ugc.aweme.log.ToolsLogBusiness;
import com.ss.android.ugc.aweme.out.AVExternalServiceImpl;
import com.ss.android.ugc.aweme.property.CreationModelRefactor;
import com.ss.android.ugc.aweme.property.ToolDisableSupportRestore;
import com.ss.android.ugc.aweme.publish.EditorAnrCrashFixSwitch;
import com.ss.android.ugc.aweme.services.component.InfiniBusinessRootApi;
import com.ss.android.ugc.aweme.services.composer.editor.InfiniComposer;
import com.ss.android.ugc.aweme.services.composer.editor.PackComposer;
import com.ss.android.ugc.aweme.services.composer.feature.FeatureConfig;
import com.ss.android.ugc.aweme.services.composer.feature.edit.PageEditor;
import com.ss.android.ugc.aweme.services.composer.feature.edit.features.FeatureEditor;
import com.ss.android.ugc.aweme.services.composer.feature.settings.CameraSettingsPage;
import com.ss.android.ugc.aweme.services.composer.feature.settings.DefaultSettingsStorage;
import com.ss.android.ugc.aweme.shortvideo.edit.EditFrameStageModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModel;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.performance.AVPerformance;
import com.ss.android.ugc.aweme.shortvideo.performance.PerfStepMonitor;
import com.ss.android.ugc.aweme.tools.infini.mob.InfiniEditPageMobKt;
import com.ss.android.ugc.aweme.tools.infini.utils.EditLayoutViewIds;
import com.ss.android.ugc.aweme.utils.StoryPublishPermissionChecker;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.tools.performance.ALSComponentFirstFrameMonitor$MonitorScene;
import com.ss.android.ugc.tools.performance.ProgressPerformanceMonitor;
import com.ss.ugc.aweme.creation.settings.FeatureCameraCustomStorage;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS371S0000000_16;
import kotlin.jvm.internal.AFLambdaS464S0000000_50;
import kotlin.jvm.internal.ALambdaS240S0300000_17;
import kotlin.jvm.internal.ALambdaS490S0200000_17;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.ALambdaS849S0100000_18;
import kotlin.jvm.internal.ALambdaS901S0100000_17;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class InfiniEditPageScene extends AbstractC2274651Dts implements InterfaceC680210QfQ, InterfaceC693700R2v {
    public final ObjectContainer a;
    public final CreationData b;
    public final InfiniComposer c;
    public final ProgressPerformanceMonitor d;
    public final Lazy e;
    public UIGroupLogicComponent<InfiniBusinessRootApi> f;

    static {
        C1882900yzN.LIZJ();
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // com.bytedance.scene.Scene
    public final void onPause() {
        super.onPause();
        InfiniComposer.Companion.clearFirstFrameUltraBitmap("edit_page_pause");
    }

    public final InterfaceC756950Tfu vd0() {
        return (InterfaceC756950Tfu) this.e.getValue();
    }

    @Override // X.AbstractC2274651Dts
    public final void onPostResume() {
        super.onPostResume();
        PerfStepMonitor.LIZ.path("creative_tools_pref_path_edit_first_frame", AFLambdaS371S0000000_16.get$arr$(420));
    }

    @Override // com.bytedance.scene.Scene
    public final void onDestroyView() {
        super.onDestroyView();
        C1882900yzN.LIZIZ(ALSComponentFirstFrameMonitor$MonitorScene.EDIT_PAGE);
        C764090TrQ.a = null;
        DmtEditText.d = null;
        Lazy lazy = SCreationConfig.LIZ;
        if (((Boolean) SCreationConfig.LJJ.getValue()).booleanValue()) {
            TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
            QmiHandler.setName2(transmitHandler, "InfiniEditPageScene_onDestroyView");
            transmitHandler.post(new Runnable() { // from class: X.0SQo
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C0XD9.e = null;
                }
            });
            return;
        }
        C0XD9.e = null;
    }

    public final void saveInstanceState(Bundle outState) {
        InfiniBusinessRootApi infiniBusinessRootApi;
        Intrinsics.checkNotNullParameter(outState, "outState");
        InterfaceC1386550m4o interfaceC1386550m4o = this.f;
        if ((interfaceC1386550m4o instanceof InfiniBusinessRootApi) && (infiniBusinessRootApi = (InfiniBusinessRootApi) interfaceC1386550m4o) != null) {
            infiniBusinessRootApi.saveInstanceState(outState);
        }
        CreationData creationData = this.b;
        Intrinsics.checkNotNull(creationData, "null cannot be cast to non-null type android.os.Parcelable");
        outState.putParcelable("creation_data", creationData);
        outState.putString("creation_id_save", this.b.getEditContextModel().getCreationId());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.scene.Scene
    public final void onActivityCreated(Bundle bundle) {
        boolean z;
        String repoName;
        DefaultSettingsStorage c0r7m;
        EditFrameStageModel editFrameStageModel;
        FeatureConfig featureConfig;
        PageEditor pageEditor;
        FeatureEditor feature;
        final FeatureCameraCustomStorage customStorage;
        String repoName2;
        FeatureConfig featureConfig2;
        PageEditor pageEditor2;
        FeatureEditor feature2;
        FeatureCameraCustomStorage customStorage2;
        Intent intent;
        Intent intent2;
        InterfaceC2273981Dsn interfaceC2273981Dsn;
        AbstractC2274071Dsw abstractC2274071DswLLZLL;
        List<PackComposer> packs;
        super.onActivityCreated(bundle);
        CreationData creationData = this.b;
        long jCurrentTimeMillis = System.currentTimeMillis();
        AVPerformance aVPerformance = AVPerformance.a;
        aVPerformance.step("av_video_infini_edit_first_frame", "Component_restore_data");
        ProgressPerformanceMonitor progressPerformanceMonitor = this.d;
        if (progressPerformanceMonitor != null) {
            C761740Tnd.LIZJ(progressPerformanceMonitor, new AbstractC761690TnY() { // from class: X.0Tnm
            });
        }
        boolean z2 = false;
        InterfaceC741680SwN interfaceC741680SwN = null;
        numValueOf = null;
        Integer numValueOf = null;
        C717750Rys c717750Rys = null;
        Object obj = null;
        if (this.c != null) {
            if (C701690RXo.LJ().LJIIL != null) {
                vd0().restore();
                InterfaceC756950Tfu interfaceC756950TfuVd0 = vd0();
                InfiniComposer infiniComposer = this.c;
                Intrinsics.checkNotNull(infiniComposer);
                InterfaceC741680SwN interfaceC741680SwNLJIILIIL = interfaceC756950TfuVd0.LJIILIIL((PackComposer) CollectionsKt___CollectionsKt.first((List) infiniComposer.getPacks()), C2276561Dwx.LIZIZ(this.b));
                ArrayList arrayList = (ArrayList) C721230SAs.LJIIJ;
                arrayList.clear();
                arrayList.addAll(interfaceC741680SwNLJIILIIL.getData().getOriginDataList());
                C701690RXo.LJ().LJIILIIL = interfaceC741680SwNLJIILIIL.LJJIZ();
                C701690RXo.LJ().LJIIL = null;
            } else {
                vd0().LJIILLIIL(this.c, C2276561Dwx.LIZIZ(creationData));
            }
        } else {
            vd0().restore();
        }
        if (vd0().LJJIJLIJ().isEmpty()) {
            ToolsLogBusiness.InfiniFramework infiniFramework = ToolsLogBusiness.InfiniFramework.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("InfiniEditPageScene packs empty! ");
            InfiniComposer infiniComposer2 = this.c;
            if (infiniComposer2 != null && (packs = infiniComposer2.getPacks()) != null) {
                numValueOf = Integer.valueOf(packs.size());
            }
            sb.append(numValueOf);
            C1G59.LJI(infiniFramework, StringBuilderCache.release(sb));
            Activity activityRequireActivity = requireActivity();
            Intrinsics.checkNotNullExpressionValue(activityRequireActivity, "requireActivity(...)");
            Lazy lazy = SCreationConfig.LIZ;
            if (SCreationConfig.LIZJ() && (activityRequireActivity instanceof C0R65) && ((C0R65) activityRequireActivity).LJJJJZI()) {
                z2 = true;
            }
            SingleCreativeCallScope singleCreativeCallScope = new SingleCreativeCallScope(z2);
            if (singleCreativeCallScope.getEnable()) {
                CallResult callResult = singleCreativeCallScope.getCallResult();
                Activity activityRequireActivity2 = requireActivity();
                if ((activityRequireActivity2 instanceof InterfaceC2273981Dsn) && (interfaceC2273981Dsn = (InterfaceC2273981Dsn) activityRequireActivity2) != null && (abstractC2274071DswLLZLL = interfaceC2273981Dsn.LLZLL()) != null) {
                    abstractC2274071DswLLZLL.finish();
                }
                callResult.setValue(Unit.INSTANCE);
            }
            if (!singleCreativeCallScope.getEnable()) {
                CallResult callResult2 = singleCreativeCallScope.getCallResult();
                requireActivity().finish();
                callResult2.setValue(Unit.INSTANCE);
            }
            if (singleCreativeCallScope.getCallResult().getValue() != null) {
                return;
            }
            "single_creation , singleCreationEditPublishMerge call value is null !!!".toString();
            throw new IllegalStateException("single_creation , singleCreationEditPublishMerge call value is null !!!");
        }
        Lazy lazy2 = StoryPublishPermissionChecker.LIZ;
        String creationId = creationData.getEditContextModel().getCreationId();
        if (creationId == null) {
            creationId = "";
        }
        StoryPublishPermissionChecker.LIZLLL(creationId);
        ProgressPerformanceMonitor progressPerformanceMonitor2 = this.d;
        if (progressPerformanceMonitor2 != null) {
            C761740Tnd.LIZ(progressPerformanceMonitor2, new AbstractC761690TnY() { // from class: X.0Tnm
            });
        }
        CreationReviewerExtKt.LJJIL(creationData);
        Activity activityRequireActivity3 = requireActivity();
        Intrinsics.checkNotNullExpressionValue(activityRequireActivity3, "requireActivity(...)");
        Lazy lazy3 = SCreationConfig.LIZ;
        if (SCreationConfig.LIZJ() && (activityRequireActivity3 instanceof C0R65) && ((C0R65) activityRequireActivity3).LJJJJZI()) {
            z = true;
        } else {
            z = false;
        }
        SingleCreativeCallScope singleCreativeCallScope2 = new SingleCreativeCallScope(z);
        if (singleCreativeCallScope2.getEnable()) {
            CallResult callResult3 = singleCreativeCallScope2.getCallResult();
            Bundle arguments = getArguments();
            if (arguments == null || (intent2 = new Intent().putExtras(arguments)) == null) {
                Activity activity = getActivity();
                if (activity != null) {
                    intent2 = activity.getIntent();
                } else {
                    intent2 = null;
                }
            }
            callResult3.setValue(intent2);
        }
        if (!singleCreativeCallScope2.getEnable()) {
            CallResult callResult4 = singleCreativeCallScope2.getCallResult();
            Activity activity2 = getActivity();
            if (activity2 != null) {
                intent = activity2.getIntent();
            } else {
                intent = null;
            }
            callResult4.setValue(intent);
        }
        Object value = singleCreativeCallScope2.getCallResult().getValue();
        if (value != null) {
            C0T4K.LIZIZ.LIZ(new C0T4I(creationData));
            InfiniEditPageMobKt.LJIIJ(this, creationData, (Intent) value);
            aVPerformance.step("av_video_infini_edit_first_frame", "Component_register");
            if (AvOutsideServiceImpl.LIZ().abTestService().abAICreationEnable()) {
                AVExternalServiceImpl.LIZ().legacyService().legacyEffectSDKService().generalParam().setNetWorkInfoCallback();
            }
            C729620Scv.LIZIZ = true;
            ProgressPerformanceMonitor progressPerformanceMonitor3 = this.d;
            if (progressPerformanceMonitor3 != null) {
                C761740Tnd.LIZJ(progressPerformanceMonitor3, new AbstractC761690TnY() { // from class: X.0Tnl
                });
            }
            CreationData creationData2 = this.b;
            if (creationData2 != null && (featureConfig2 = creationData2.getFeatureConfig()) != null && (pageEditor2 = featureConfig2.getPageEditor()) != null && (feature2 = pageEditor2.getFeature()) != null && (customStorage2 = feature2.getCustomStorage()) != null) {
                repoName = customStorage2.getRepoName();
            } else {
                repoName = null;
            }
            if (creationData2 != null && (featureConfig = creationData2.getFeatureConfig()) != null && (pageEditor = featureConfig.getPageEditor()) != null && (feature = pageEditor.getFeature()) != null && (customStorage = feature.getCustomStorage()) != null && (repoName2 = customStorage.getRepoName()) != null && repoName2.length() > 0) {
                c0r7m = new DefaultSettingsStorage() { // from class: X.0REt
                    @Override // com.ss.android.ugc.aweme.services.composer.feature.settings.DefaultSettingsStorage
                    public final String getDEFAULT_SETTINGS_REPO() {
                        String repoName3 = customStorage.getRepoName();
                        Intrinsics.checkNotNull(repoName3);
                        return repoName3;
                    }
                };
            } else {
                c0r7m = new C0R7M();
            }
            AFLambdaS464S0000000_50 addItem = AFLambdaS464S0000000_50.get$arr$(16);
            Intrinsics.checkNotNullParameter(addItem, "addItem");
            C2311811FUi c2311811FUi = new C2311811FUi(C2311791FUg.LIZ(repoName, CameraSettingsPage.EDIT, c0r7m, addItem));
            C2311791FUg.LIZIZ = c2311811FUi;
            if (CreationModelRefactor.LIZ() || C3160014h.LIZ()) {
                final MutableLiveData mutableLiveData = new MutableLiveData();
                String targetPackUUID = this.b.getEditorData().getTargetPackUUID();
                if (targetPackUUID != null) {
                    Iterator<T> it = vd0().LJJIJLIJ().iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        Object next = it.next();
                        if (TextUtils.equals(targetPackUUID, ((InterfaceC741680SwN) next).getData().getUuid())) {
                            obj = next;
                            break;
                        }
                    }
                    interfaceC741680SwN = (InterfaceC741680SwN) obj;
                }
                C764100TrR c764100TrR = new C764100TrR();
                new C764020TrJ(mutableLiveData, new ALambdaS849S0100000_18(interfaceC741680SwN, 441), new ALambdaS901S0100000_17(interfaceC741680SwN, 421)).LIZ(c764100TrR);
                c717750Rys = new C717750Rys(c764100TrR, new InterfaceC717760Ryt() { // from class: com.ss.android.ugc.aweme.tools.infini.core.InfiniEditPageScene$buildCreationModelManager$packFlowBuilder$1
                    @Override // X.InterfaceC717760Ryt
                    public final C764100TrR build(String key) {
                        Intrinsics.checkNotNullParameter(key, "key");
                        C764100TrR c764100TrR2 = new C764100TrR();
                        for (InterfaceC741680SwN interfaceC741680SwN2 : this.LIZ.vd0().LJJIJLIJ()) {
                            if (Intrinsics.areEqual(interfaceC741680SwN2.getData().getUuid(), key)) {
                                new C764020TrJ(mutableLiveData, new ALambdaS848S0100000_17(interfaceC741680SwN2, 506), new ALambdaS901S0100000_17(interfaceC741680SwN2, 422)).LIZ(c764100TrR2);
                                return c764100TrR2;
                            }
                        }
                        throw new NoSuchElementException("Collection contains no element matching the predicate.");
                    }
                });
            }
            C2274291DtI.LIZIZ(this, false, new ALambdaS240S0300000_17(c717750Rys, this, c2311811FUi, 85), 3);
            AlsDSLKt.LIZIZ(this, new ALambdaS490S0200000_17(c717750Rys, this, 217));
            ProgressPerformanceMonitor progressPerformanceMonitor4 = this.d;
            if (progressPerformanceMonitor4 != null) {
                C761740Tnd.LIZ(progressPerformanceMonitor4, new AbstractC761690TnY() { // from class: X.0Tnl
                });
            }
            EditReportModel editReportModel = creationData.getEditReportModel();
            long jCurrentTimeMillis2 = System.currentTimeMillis();
            if (editReportModel != null && (editFrameStageModel = editReportModel.getEditFrameStageModel()) != null) {
                editFrameStageModel.setRootSceneActivityCreatedDuration(jCurrentTimeMillis2 - jCurrentTimeMillis);
            }
            Activity activity3 = getActivity();
            Intrinsics.checkNotNull(activity3, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
            FragmentManager supportFragmentManager = ((FragmentActivity) activity3).getSupportFragmentManager();
            Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
            Fragment fragmentFindFragmentByTag = supportFragmentManager.findFragmentByTag("CutSameRootFragment");
            if (fragmentFindFragmentByTag != null) {
                FragmentManager childFragmentManager = fragmentFindFragmentByTag.getChildFragmentManager();
                Intrinsics.checkNotNullExpressionValue(childFragmentManager, "getChildFragmentManager(...)");
                FragmentTransaction fragmentTransactionBeginTransaction = childFragmentManager.beginTransaction();
                Intrinsics.checkNotNullExpressionValue(fragmentTransactionBeginTransaction, "beginTransaction(...)");
                Fragment fragmentFindFragmentByTag2 = childFragmentManager.findFragmentByTag("CutSameTemplateFragment");
                Fragment fragmentFindFragmentByTag3 = childFragmentManager.findFragmentByTag("CutSameMaterialFragment");
                Fragment fragmentFindFragmentByTag4 = childFragmentManager.findFragmentByTag("CutSameTextFragment");
                if (fragmentFindFragmentByTag2 != null) {
                    fragmentTransactionBeginTransaction.remove(fragmentFindFragmentByTag2);
                }
                if (fragmentFindFragmentByTag3 != null) {
                    fragmentTransactionBeginTransaction.remove(fragmentFindFragmentByTag3);
                }
                if (fragmentFindFragmentByTag4 != null) {
                    fragmentTransactionBeginTransaction.remove(fragmentFindFragmentByTag4);
                }
                fragmentTransactionBeginTransaction.commitNowAllowingStateLoss();
                FragmentTransaction fragmentTransactionBeginTransaction2 = supportFragmentManager.beginTransaction();
                Intrinsics.checkNotNullExpressionValue(fragmentTransactionBeginTransaction2, "beginTransaction(...)");
                fragmentTransactionBeginTransaction2.remove(fragmentFindFragmentByTag);
                fragmentTransactionBeginTransaction2.commitNowAllowingStateLoss();
            }
            C0XD9.e = this;
            return;
        }
        "single_creation , singleCreationEditPublishMerge call value is null !!!".toString();
        throw new IllegalStateException("single_creation , singleCreationEditPublishMerge call value is null !!!");
    }

    @Override // com.bytedance.scene.Scene
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        C1774640wAl.LIZ(view, new ALambdaS847S0100000_16(this, 1002));
    }

    @Override // X.AbstractC2274651Dts, com.bytedance.scene.Scene
    public final /* bridge */ /* synthetic */ View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return onCreateView(layoutInflater, viewGroup, bundle);
    }

    @Override // X.AbstractC2274651Dts, com.bytedance.scene.Scene
    public final ViewGroup onCreateView(LayoutInflater inflater, ViewGroup container, Bundle bundle) throws Throwable {
        ViewGroup viewGroup;
        EditFrameStageModel editFrameStageModel;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(container, "container");
        C1882900yzN.LIZ(ALSComponentFirstFrameMonitor$MonitorScene.EDIT_PAGE);
        C764090TrQ.a = new InterfaceC764050TrM() { // from class: X.0TrL
            @Override // X.InterfaceC764050TrM
            public final void LIZ(Exception exception) throws Exception {
                Intrinsics.checkNotNullParameter(exception, "exception");
                if (EditorAnrCrashFixSwitch.LIZ().getTextEditorDragCrashOpt()) {
                } else {
                    throw exception;
                }
            }
        };
        DmtEditText.d = C764080TrP.LIZ;
        long jCurrentTimeMillis = System.currentTimeMillis();
        int iLIZ = EditLayoutViewIds.LIZ("scene_infini_edit_root");
        if (C0RSY.LIZ(iLIZ, "INFEditPageScene")) {
            Activity activityRequireActivity = requireActivity();
            Intrinsics.checkNotNullExpressionValue(activityRequireActivity, "requireActivity(...)");
            View viewLIZIZ = C0RSY.LIZIZ(activityRequireActivity, iLIZ, "INFEditPageScene");
            Intrinsics.checkNotNull(viewLIZIZ, "null cannot be cast to non-null type android.view.ViewGroup");
            viewGroup = (ViewGroup) viewLIZIZ;
        } else {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, iLIZ, container, false);
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type android.view.ViewGroup");
            viewGroup = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        }
        EditReportModel editReportModel = this.b.getEditReportModel();
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        if (editReportModel != null && (editFrameStageModel = editReportModel.getEditFrameStageModel()) != null) {
            editFrameStageModel.setRootSceneCreateViewDuration(jCurrentTimeMillis2 - jCurrentTimeMillis);
        }
        return viewGroup;
    }

    public InfiniEditPageScene(ObjectContainer activityIOCContainer, CreationData creationData, InfiniComposer infiniComposer, ProgressPerformanceMonitor progressPerformanceMonitor) {
        Intrinsics.checkNotNullParameter(activityIOCContainer, "activityIOCContainer");
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        this.a = activityIOCContainer;
        this.b = creationData;
        this.c = infiniComposer;
        this.d = progressPerformanceMonitor;
        if (ToolDisableSupportRestore.LIZ()) {
            disableSupportRestore();
            disableSceneRestore();
        }
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 507));
    }
}
