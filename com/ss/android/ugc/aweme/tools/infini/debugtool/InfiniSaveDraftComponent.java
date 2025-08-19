package com.ss.android.ugc.aweme.tools.infini.debugtool;

import X.C0GGY;
import X.C0SAF;
import X.C0SE0;
import X.C0SG4;
import X.C0TQV;
import X.C0TXK;
import X.C0TXP;
import X.C0UD2;
import X.C1G59;
import X.C20786516Fo;
import X.C2268221DjV;
import X.C2274291DtI;
import X.C417520GIp;
import X.C500380Jd3;
import X.C680150QfK;
import X.C680160QfL;
import X.C680170QfM;
import X.C694510R5y;
import X.C749740TMj;
import X.C756630TfO;
import X.C757420Tgf;
import X.InterfaceC1882870yzK;
import X.InterfaceC383470Ety;
import X.InterfaceC680210QfQ;
import X.InterfaceC701680RXn;
import X.InterfaceC741680SwN;
import X.InterfaceC756950Tfu;
import X.InterfaceC765020Tsv;
import android.app.Activity;
import android.content.Intent;
import android.graphics.Rect;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.als.LogicComponent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.ugc.aweme.plugin.v2.ext.ServiceManagerExt;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.aicreation.AICreationTaskInfo;
import com.ss.android.ugc.aweme.aicreation.IAICreationQueueService;
import com.ss.android.ugc.aweme.common.BaseShareContext;
import com.ss.android.ugc.aweme.common.ShareContext;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.draft.model.DraftSaveFrom;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.log.ToolsLogBusiness;
import com.ss.android.ugc.aweme.out.AVExternalServiceImpl;
import com.ss.android.ugc.aweme.payload.PayloadLevel;
import com.ss.android.ugc.aweme.payload.PayloadType;
import com.ss.android.ugc.aweme.payload.Preference;
import com.ss.android.ugc.aweme.port.in.edit.DataDiff$Stage;
import com.ss.android.ugc.aweme.property.AigcRefactorMultiModeEnable;
import com.ss.android.ugc.aweme.property.EditDraftAutoSaveDiscardLast;
import com.ss.android.ugc.aweme.property.EditDraftSceneBasedAutoSaveList;
import com.ss.android.ugc.aweme.property.VegaAnchorConfig;
import com.ss.android.ugc.aweme.publish.EditorPerfOptSwitch;
import com.ss.android.ugc.aweme.services.IAVMobService;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.composer.editor.InfiniComposer;
import com.ss.android.ugc.aweme.services.external.IAVMonitorService;
import com.ss.android.ugc.aweme.services.recording.IRecordPageFragmentService;
import com.ss.android.ugc.aweme.shortvideo.edit.infosticker.interact.MainBusinessContext;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AICreationEditModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AICreationQueueInfo;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditContextModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditPageSlideEffectMobModel;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniClipOriginalData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniEditEffectData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.aweme.tools.draft.service.DraftMobService;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;
import com.ss.android.ugc.aweme.tools.infini.debugtool.InfiniSaveDraftApi;
import com.ss.android.ugc.aweme.tools.infini.mob.InfiniEditPageMobKt;
import com.ss.android.ugc.aweme.utils.FileMetaInfoQueryManager;
import com.ss.android.ugc.aweme.utils.ThreadExtensionKt;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.tools.performance.ALSComponentFirstFrameMonitor$MonitorScene;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
import java.util.concurrent.ExecutorService;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS316S0000000_18;
import kotlin.jvm.internal.ALambdaS26S0200100_9;
import kotlin.jvm.internal.ALambdaS7S1200100_17;
import kotlin.jvm.internal.ALambdaS849S0100000_18;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlin.jvm.internal.ALambdaS89S0400000_9;
import kotlin.jvm.internal.ALambdaS902S0100000_18;
import kotlin.jvm.internal.ALambdaS9S0300100_9;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes11.dex */
public final class InfiniSaveDraftComponent extends LogicComponent<InfiniSaveDraftApi> implements InterfaceC680210QfQ, C0UD2, InfiniSaveDraftApi, InterfaceC1882870yzK {

    /* renamed from: m, reason: collision with root package name */
    public static final /* synthetic */ KProperty<Object>[] f13263m;
    public final ObjectContainer a;
    public final CreationData b;
    public boolean c;
    public final C680150QfK d;
    public final C680150QfK e;
    public final C680150QfK f;
    public final C680160QfL g;
    public final InfiniSaveDraftComponent h;
    public final C694510R5y<Boolean> i;
    public final ThrottleManager j;
    public final C694510R5y k;
    public final String l;

    @Override // com.ss.android.ugc.aweme.tools.infini.debugtool.InfiniSaveDraftApi
    public final C694510R5y CW() {
        return this.k;
    }

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this.h;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // X.InterfaceC1882870yzK
    public final String getForceComponentName() {
        return this.l;
    }

    @Override // X.InterfaceC1882870yzK
    public final ALSComponentFirstFrameMonitor$MonitorScene getForceMonitorScene() {
        return ALSComponentFirstFrameMonitor$MonitorScene.EDIT_PAGE;
    }

    public final C0SG4 ZO0() {
        return (C0SG4) this.e.getValue(this, f13263m[1]);
    }

    public final InterfaceC756950Tfu t0() {
        return (InterfaceC756950Tfu) this.d.getValue(this, f13263m[0]);
    }

    public final InfiniWindowsPreviewApi u0() {
        return (InfiniWindowsPreviewApi) this.f.getValue(this, f13263m[2]);
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onCreate() {
        super.onCreate();
        if (this.a.LIZLLL(InfiniWindowsPreviewApi.class)) {
            whenReadyOrThrowInternal(this.a, InfiniWindowsPreviewApi.class, new ALambdaS893S0100000_9(this, 789));
        }
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onDestroy() {
        super.onDestroy();
        ThrottleManager throttleManager = this.j;
        synchronized (throttleManager) {
            TransmitHandler transmitHandler = throttleManager.LIZLLL;
            if (transmitHandler != null) {
                QmiHandler.removeCallbacks2(transmitHandler, throttleManager.LJ);
            }
            throttleManager.LIZLLL = null;
            throttleManager.LIZ();
        }
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.debugtool.InfiniSaveDraftApi
    public final boolean OX0() {
        ShareContext shareContext;
        MainBusinessContext mainBusinessContext = this.b.getMainBusinessContext();
        if (mainBusinessContext == null || (shareContext = mainBusinessContext.getShareContext()) == null || !((C756630TfO) C2268221DjV.LIZ().getBridgeService()).LIZ(shareContext) || shareContext.getEnterIntoType() != BaseShareContext.EnterIntoType.ENTER_INTO_EDIT) {
            return false;
        }
        return true;
    }

    @Override // X.C0UD2
    public final void j0() {
        if (EditorPerfOptSwitch.LIZ().getEditPageCheckPointOpt()) {
            if (this.a.LIZLLL(InfiniWindowsPreviewApi.class)) {
                whenReadyOrThrowInternal(this.a, InfiniWindowsPreviewApi.class, new ALambdaS902S0100000_18(this, 544));
                return;
            }
            return;
        }
        B0();
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onResume() {
        String creationId;
        super.onResume();
        InterfaceC765020Tsv interfaceC765020TsvLIZ = C2268221DjV.LIZ();
        if (interfaceC765020TsvLIZ != null) {
            interfaceC765020TsvLIZ.LJJJZ();
            DraftMobService draftMobService = DraftMobService.LIZ;
            EditContextModel editContextModel = this.b.getEditContextModel();
            if (editContextModel != null) {
                creationId = editContextModel.getCreationId();
            } else {
                creationId = null;
            }
            draftMobService.LJ(2, Integer.valueOf(hashCode()), creationId);
        }
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(InfiniSaveDraftComponent.class, "infiniProject", "getInfiniProject()Lcom/ss/android/ugc/aweme/tools/infini/core/InfiniProject;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(InfiniSaveDraftComponent.class, "dataDiffService", "getDataDiffService()Lcom/ss/android/ugc/aweme/port/in/edit/InfiniDataDiffService;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(InfiniSaveDraftComponent.class, "previewApi", "getPreviewApi()Lcom/ss/android/ugc/aweme/tools/infini/core/window/InfiniWindowsPreviewApi;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(InfiniSaveDraftComponent.class, "payloadApi", "getPayloadApi()Lcom/ss/android/ugc/aweme/payload/PayloadApi;", 0);
        Reflection.property1(propertyReference1Impl4);
        f13263m = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4};
    }

    public final void B0() {
        List<InterfaceC741680SwN> listLJJIJLIJ;
        InterfaceC756950Tfu interfaceC756950TfuT0 = t0();
        if (interfaceC756950TfuT0 != null) {
            interfaceC756950TfuT0.LIZ(false);
        }
        InterfaceC756950Tfu interfaceC756950TfuT02 = t0();
        if (interfaceC756950TfuT02 != null && (listLJJIJLIJ = interfaceC756950TfuT02.LJJIJLIJ()) != null) {
            Iterator<T> it = listLJJIJLIJ.iterator();
            while (it.hasNext()) {
                ZO0().LIZ(((InterfaceC741680SwN) it.next()).getData(), DataDiff$Stage.LATEST_STEP_INTO_PUBLISH_PAGE);
            }
        }
        this.c = true;
        if (CreationReviewerExtKt.LLZLLIL(this.b) && CreationReviewerExtKt.LLLIIII(this.b)) {
            InterfaceC701680RXn interfaceC701680RXnLJJJJJ = C2268221DjV.LIZ().LJJJJJ();
            CreationData creationData = this.b;
            interfaceC701680RXnLJJJJJ.saveInfiniCheckPoint(creationData, creationData.getEditContextModel().getCreationId(), 4, null);
        }
    }

    public final void x0() {
        IAVMonitorService iAVMonitorServiceMonitorService;
        IAVMobService iAVMobServiceProvideMobService;
        for (InfiniPackData infiniPackData : CollectionsKt___CollectionsKt.asSequence(this.b.getEditorData().getPackData())) {
            String str = null;
            try {
                String photoPath = ((InfiniClipOriginalData) CollectionsKt___CollectionsKt.first((List) infiniPackData.getOriginDataList())).getOriginResourcePath();
                if (!(!TextUtils.isEmpty(photoPath)) || photoPath == null) {
                    photoPath = ((InfiniClipOriginalData) CollectionsKt___CollectionsKt.first((List) infiniPackData.getOriginDataList())).getDraftDirFilePath();
                }
                Intrinsics.checkNotNullParameter(photoPath, "photoPath");
                if (!TextUtils.isEmpty(photoPath)) {
                    String strLIZ = FileMetaInfoQueryManager.LIZ(photoPath, "UserComment");
                    if (C0TQV.LIZLLL(strLIZ)) {
                        str = strLIZ;
                    }
                }
            } catch (NoSuchElementException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.inf.deb1.inf97", "recthipar9upsoi", "java/util/NoSuchElementException", ProfileManager.VERSION);
                ServiceManager serviceManager = ServiceManager.get();
                Intrinsics.checkNotNullExpressionValue(serviceManager, "get(...)");
                IExternalService iExternalService = (IExternalService) ServiceManagerExt.getOrNull(serviceManager, Reflection.getOrCreateKotlinClass(IExternalService.class));
                if (iExternalService != null && (iAVMonitorServiceMonitorService = iExternalService.monitorService()) != null && (iAVMobServiceProvideMobService = iAVMonitorServiceMonitorService.provideMobService()) != null) {
                    iAVMobServiceProvideMobService.creativeEnsureNotReach(e, "InfiniSaveDraftComponent.recordThirdPartUploadSourceInfo");
                }
            }
            if (!TextUtils.isEmpty(str)) {
                this.b.getShareModel().setSourceInfo(str);
                return;
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.debugtool.InfiniSaveDraftApi
    public final void zP() {
        InterfaceC765020Tsv interfaceC765020TsvLIZ;
        IRecordPageFragmentService iRecordPageFragmentServiceLJJIFFI;
        ShareContext shareContext;
        C2268221DjV.LIZ().LJJJJJ().clearCheckPoint();
        MainBusinessContext mainBusinessContext = this.b.getMainBusinessContext();
        if (mainBusinessContext != null && (shareContext = mainBusinessContext.getShareContext()) != null && ((C756630TfO) C2268221DjV.LIZ().getBridgeService()).LIZ(shareContext) && shareContext.getEnterIntoType() == BaseShareContext.EnterIntoType.ENTER_INTO_EDIT) {
            ((C756630TfO) C2268221DjV.LIZ().getBridgeService()).LIZLLL(C2274291DtI.LJ(this), shareContext);
        }
        if (Intrinsics.areEqual(this.b.getRecordModel().isFromFragmentRecordPage(), Boolean.TRUE) && (interfaceC765020TsvLIZ = C2268221DjV.LIZ()) != null && (iRecordPageFragmentServiceLJJIFFI = interfaceC765020TsvLIZ.LJJIFFI()) != null) {
            iRecordPageFragmentServiceLJJIFFI.exitRecordFragment(false, false);
        }
        Intent intent = new Intent();
        intent.putExtra("com.ss.android.ugc.aweme.intent.extra.EXTRA_AWEME_DRAFT", true);
        intent.addFlags(335544320);
        intent.setClass(C2274291DtI.LJ(this), ((C20786516Fo) C2268221DjV.LIZ().getApplicationService()).LJ());
        GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(C2274291DtI.LJ(this), intent);
    }

    public final void A0() {
        MainBusinessContext mainBusinessContext;
        ShareContext shareContext;
        String str;
        ShareContext shareContext2;
        ShareContext shareContext3;
        ArrayList<String> arrayList;
        List<InterfaceC741680SwN> listLJJIJLIJ;
        InterfaceC741680SwN interfaceC741680SwN;
        InfiniPackData data;
        if (this.b.getRestoreType() != 0) {
            return;
        }
        InterfaceC756950Tfu interfaceC756950TfuT0 = t0();
        if (interfaceC756950TfuT0 != null) {
            interfaceC756950TfuT0.LIZ(false);
        }
        this.c = true;
        InterfaceC701680RXn interfaceC701680RXnLJJJJJ = C2268221DjV.LIZ().LJJJJJ();
        CreationData creationData = this.b;
        String nleString = null;
        interfaceC701680RXnLJJJJJ.saveInfiniCheckPoint(creationData, creationData.getEditContextModel().getCreationId(), 4, null);
        StringBuilder sb = StringBuilderCache.get();
        InterfaceC756950Tfu interfaceC756950TfuT02 = t0();
        if (interfaceC756950TfuT02 != null && (listLJJIJLIJ = interfaceC756950TfuT02.LJJIJLIJ()) != null && (interfaceC741680SwN = (InterfaceC741680SwN) CollectionsKt___CollectionsKt.first((List) listLJJIJLIJ)) != null && (data = interfaceC741680SwN.getData()) != null) {
            nleString = data.getNleString();
        }
        sb.append(nleString);
        sb.append("");
        StringBuilderCache.release(sb);
        if (EditorPerfOptSwitch.LIZ().getEditMetaReadOpt()) {
            ThreadExtensionKt.LIZIZ(new ALambdaS849S0100000_18(this, 497));
        } else {
            x0();
        }
        HashMap<String, List<String>> map = C0TXK.LIZ;
        CreationData creationData2 = this.b;
        Intrinsics.checkNotNullParameter(creationData2, "creationData");
        if (VegaAnchorConfig.LIZ().LJ() && (mainBusinessContext = creationData2.getMainBusinessContext()) != null && (shareContext = mainBusinessContext.getShareContext()) != null && (str = shareContext.mClientKey) != null && !StringsKt__StringsKt.isBlank(str)) {
            MainBusinessContext mainBusinessContext2 = creationData2.getMainBusinessContext();
            if (mainBusinessContext2 == null || (shareContext3 = mainBusinessContext2.getShareContext()) == null || (arrayList = shareContext3.shareFilePaths) == null || arrayList.isEmpty()) {
                List<InfiniPackData> packData = creationData2.getEditorData().getPackData();
                ArrayList arrayList2 = new ArrayList();
                Iterator<T> it = packData.iterator();
                while (it.hasNext()) {
                    List<InfiniClipOriginalData> originDataList = ((InfiniPackData) it.next()).getOriginDataList();
                    ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(originDataList, 10));
                    for (InfiniClipOriginalData infiniClipOriginalData : originDataList) {
                        String originResourcePath = infiniClipOriginalData.getOriginResourcePath();
                        if (!(!TextUtils.isEmpty(originResourcePath)) || originResourcePath == null) {
                            originResourcePath = infiniClipOriginalData.getDraftDirFilePath();
                        }
                        arrayList3.add(originResourcePath);
                    }
                    CollectionsKt__MutableCollectionsKt.addAll(arrayList2, arrayList3);
                }
                Set set = CollectionsKt___CollectionsKt.toSet(arrayList2);
                MainBusinessContext mainBusinessContext3 = creationData2.getMainBusinessContext();
                if (mainBusinessContext3 != null && (shareContext2 = mainBusinessContext3.getShareContext()) != null) {
                    shareContext2.shareFilePaths = new ArrayList<>(set);
                }
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.debugtool.InfiniSaveDraftApi
    public final void Ub(boolean z) {
        this.i.LJI(Boolean.valueOf(z));
    }

    @Override // X.C0UD2
    public final void LLLIZZ(InfiniComposer composer) {
        Intrinsics.checkNotNullParameter(composer, "composer");
        if (EditorPerfOptSwitch.LIZ().getEditPageCheckPointOpt()) {
            if (this.a.LIZLLL(InfiniWindowsPreviewApi.class)) {
                whenReadyOrThrowInternal(this.a, InfiniWindowsPreviewApi.class, new ALambdaS902S0100000_18(this, 545));
                return;
            }
            return;
        }
        A0();
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.debugtool.InfiniSaveDraftApi
    public final void yA0(Function0<Unit> function0) {
        if (this.c) {
            ThrottleManager throttleManager = this.j;
            synchronized (throttleManager) {
                throttleManager.LIZIZ = null;
            }
            InterfaceC701680RXn interfaceC701680RXnLJJJJJ = C2268221DjV.LIZ().LJJJJJ();
            CreationData creationData = this.b;
            interfaceC701680RXnLJJJJJ.saveInfiniCheckPoint(creationData, creationData.getEditContextModel().getCreationId(), 4, function0);
            return;
        }
        C1G59.LJI(ToolsLogBusiness.InfiniFramework.LIZIZ, "saveCheckPoint: fail because too early ");
    }

    public InfiniSaveDraftComponent(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = (CreationData) diContainer.LJII(null, CreationData.class);
        this.d = C680170QfM.LIZ(diContainer, InterfaceC756950Tfu.class);
        this.e = C680170QfM.LIZ(diContainer, C0SG4.class);
        this.f = C680170QfM.LIZ(diContainer, InfiniWindowsPreviewApi.class);
        this.g = C680170QfM.LIZIZ(diContainer, C0TXP.class);
        this.h = this;
        C694510R5y<Boolean> c694510R5y = new C694510R5y<>();
        this.i = c694510R5y;
        this.j = new ThrottleManager();
        this.k = c694510R5y;
        this.l = "InfiniSaveDraftComponent";
    }

    public final void s0(DraftSaveFrom draftSaveFrom) {
        if ((draftSaveFrom != DraftSaveFrom.CLICK_SAVE_IN_BEGGING_FOR_STAY_EDIT && draftSaveFrom != DraftSaveFrom.INFINI_CLICK_SAVE_IN_SHARE_PANEL) || CreationReviewerExtKt.y(this.b)) {
            return;
        }
        C417520GIp.LIZ(AFLambdaS316S0000000_18.get$arr$(571));
        if (this.b.fromDraft() || this.b.isFromCrash()) {
            return;
        }
        C749740TMj.LIZ(this.b.getEditorData(), this.b.getShootModel().getShootInfiniPath(), this.b.getShootModel().getShootMode());
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.debugtool.InfiniSaveDraftApi
    public final void tL(boolean z) {
        IExternalService orNull;
        IAICreationQueueService iAICreationQueueServiceAiCreationQueueService;
        InfiniEditEffectData editPageEffectData;
        EditPageSlideEffectMobModel editPageSlideEffectMobModel;
        AICreationEditModel aiCreationEditModel;
        AICreationQueueInfo aiCreationQueueInfo;
        if ((!Intrinsics.areEqual(this.b.getEditorData().getEnterFrom(), "ai_dance_queue") && !Intrinsics.areEqual(this.b.getEditorData().getEnterFrom(), "aigc_sync_image")) || (orNull = IExternalService.Companion.getOrNull()) == null || (iAICreationQueueServiceAiCreationQueueService = orNull.aiCreationQueueService()) == null || this.b.getDraftPrimaryKey() == null) {
            return;
        }
        String draftPrimaryKey = this.b.getDraftPrimaryKey();
        Intrinsics.checkNotNullExpressionValue(draftPrimaryKey, "getDraftPrimaryKey(...)");
        AICreationTaskInfo aICreationTaskInfoByDraftId = iAICreationQueueServiceAiCreationQueueService.getAICreationTaskInfoByDraftId(draftPrimaryKey);
        if (aICreationTaskInfoByDraftId == null) {
            return;
        }
        if (aICreationTaskInfoByDraftId.getTaskStatus() == 5 && !z) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        C0GGY c0ggy = C0GGY.LIZIZ;
        String str = this.l;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("nle string before: ");
        sb.append(u0().r5().getData().getNleString());
        C1G59.LJII(c0ggy, str, StringBuilderCache.release(sb));
        Iterator<T> it = u0().Ae().LJJIJLIJ().iterator();
        while (it.hasNext()) {
            ((InterfaceC741680SwN) it.next()).LIZ(false);
        }
        C0GGY c0ggy2 = C0GGY.LIZIZ;
        String str2 = this.l;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("nle string after: ");
        sb2.append(u0().r5().getData().getNleString());
        C1G59.LJII(c0ggy2, str2, StringBuilderCache.release(sb2));
        if (AigcRefactorMultiModeEnable.LIZ()) {
            CreationData creationData = this.b;
            Intrinsics.checkNotNullParameter(creationData, "<this>");
            InfiniPackData infiniPackData = (InfiniPackData) CollectionsKt___CollectionsKt.firstOrNull((List) creationData.getEditorData().getPackData());
            if (infiniPackData != null && (editPageEffectData = infiniPackData.getEditPageEffectData()) != null && (editPageSlideEffectMobModel = editPageEffectData.getEditPageSlideEffectMobModel()) != null && (aiCreationEditModel = editPageSlideEffectMobModel.getAiCreationEditModel()) != null && (aiCreationQueueInfo = aiCreationEditModel.getAiCreationQueueInfo()) != null) {
                aiCreationQueueInfo.setStatus(5);
            }
        }
        iAICreationQueueServiceAiCreationQueueService.saveDraft(this.b, new ALambdaS9S0300100_9(iAICreationQueueServiceAiCreationQueueService, aICreationTaskInfoByDraftId, jCurrentTimeMillis, this, 2), new ALambdaS26S0200100_9(aICreationTaskInfoByDraftId, jCurrentTimeMillis, this, 10));
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.debugtool.InfiniSaveDraftApi
    public final void ML0(String reason, Function0<Unit> function0, Function0<Unit> function02, Map<String, String> extraMobParams) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        Intrinsics.checkNotNullParameter(extraMobParams, "extraMobParams");
        z0(InfiniSaveDraftApi.SaveDraftThrottleModule.TRIM, reason, function0, function02, extraMobParams);
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.debugtool.InfiniSaveDraftApi
    public final void H70(DraftSaveFrom draftSaveFrom, Function1<? super AwemeDraft, Unit> onSuccess, Function2<? super AwemeDraft, ? super String, Unit> onFail, String str) {
        Intrinsics.checkNotNullParameter(draftSaveFrom, "draftSaveFrom");
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        Intrinsics.checkNotNullParameter(onFail, "onFail");
        Rect rectK20 = u0().k20();
        new C0SE0(this.a, TuplesKt.to(Integer.valueOf(rectK20.width()), Integer.valueOf(rectK20.height())), false, 12).LIZJ(t0());
        t0().LIZ(false);
        C1G59.LIZJ(C0SAF.LIZIZ, "InfiniExportCoverTask finish");
        InfiniEditPageMobKt.LJIIL(this.b, draftSaveFrom, str);
        Activity activityLJ = C2274291DtI.LJ(this);
        InterfaceC756950Tfu interfaceC756950TfuT0 = t0();
        CreationData creationData = this.b;
        ExecutorService serialExecutor = ThreadPoolHelper.getSerialExecutor();
        Intrinsics.checkNotNullExpressionValue(serialExecutor, "getSerialExecutor(...)");
        new C757420Tgf(activityLJ, interfaceC756950TfuT0, creationData, serialExecutor, ZO0(), new ALambdaS89S0400000_9(this, (InfiniSaveDraftComponent) draftSaveFrom, (DraftSaveFrom) onSuccess, (Function1<? super AwemeDraft, Unit>) onFail, (Function2<? super AwemeDraft, ? super String, Unit>) 36)).LIZ();
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.debugtool.InfiniSaveDraftApi
    public final void OH(DraftSaveFrom draftSaveFrom, Function1<? super AwemeDraft, Unit> onSuccess, Function2<? super AwemeDraft, ? super String, Unit> onFail, String str) {
        Intrinsics.checkNotNullParameter(draftSaveFrom, "draftSaveFrom");
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        Intrinsics.checkNotNullParameter(onFail, "onFail");
        Rect rectK20 = u0().k20();
        new C0SE0(this.a, TuplesKt.to(Integer.valueOf(rectK20.width()), Integer.valueOf(rectK20.height())), false, 12).LIZJ(t0());
        t0().LIZ(false);
        C0SAF c0saf = C0SAF.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("InfiniExportCoverTask finish draftSaveFrom: ");
        sb.append(draftSaveFrom);
        sb.append(", creation id = ");
        String creationId = this.b.getEditContextModel().getCreationId();
        if (creationId == null) {
            creationId = C500380Jd3.LIZ();
        }
        sb.append(creationId);
        C1G59.LIZJ(c0saf, StringBuilderCache.release(sb));
        InfiniEditPageMobKt.LJIIL(this.b, draftSaveFrom, str);
        Activity activityLJ = C2274291DtI.LJ(this);
        InterfaceC756950Tfu interfaceC756950TfuT0 = t0();
        CreationData creationData = this.b;
        ExecutorService serialExecutor = ThreadPoolHelper.getSerialExecutor();
        Intrinsics.checkNotNullExpressionValue(serialExecutor, "getSerialExecutor(...)");
        new C757420Tgf(activityLJ, interfaceC756950TfuT0, creationData, serialExecutor, ZO0(), new ALambdaS89S0400000_9(this, (InfiniSaveDraftComponent) draftSaveFrom, (DraftSaveFrom) onSuccess, (Function1<? super AwemeDraft, Unit>) onFail, (Function2<? super AwemeDraft, ? super String, Unit>) 35)).LIZ();
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.debugtool.InfiniSaveDraftApi
    public final void xi0(InfiniSaveDraftApi.SaveDraftThrottleModule module, String reason, Function0<Unit> function0, Function0<Unit> function02, Map<String, String> extraMobParams) {
        PayloadLevel payloadLevelOp;
        Intrinsics.checkNotNullParameter(module, "module");
        Intrinsics.checkNotNullParameter(reason, "reason");
        Intrinsics.checkNotNullParameter(extraMobParams, "extraMobParams");
        if (!ABManager.getInstance().getBooleanValue(true, "normal_editor_use_check_point_throttle", 31744, false)) {
            return;
        }
        C0TXP c0txp = (C0TXP) this.g.getValue(this, f13263m[3]);
        if (c0txp != null) {
            payloadLevelOp = c0txp.op(PayloadType.TYPE_INSTANT, Preference.PREF_MAIN);
        } else {
            payloadLevelOp = null;
        }
        if (payloadLevelOp == PayloadLevel.LEVEL_LOW) {
            C1G59.LJI(ToolsLogBusiness.InfiniFramework.LIZIZ, "payload level is low do not save checkPoint draft");
        } else {
            z0(module, reason, function0, function02, extraMobParams);
        }
    }

    public final void z0(final InfiniSaveDraftApi.SaveDraftThrottleModule saveDraftThrottleModule, final String str, final Function0<Unit> function0, final Function0<Unit> function02, final Map<String, String> map) {
        if (!ArraysKt___ArraysKt.contains((String[]) EditDraftSceneBasedAutoSaveList.LIZIZ.getValue(), saveDraftThrottleModule.getModule())) {
            return;
        }
        Runnable runnable = new Runnable() { // from class: com.ss.android.ugc.aweme.tools.infini.debugtool.InfiniSaveDraftComponent$saveCheckPointThrottle$run$1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                final long jCurrentTimeMillis = System.currentTimeMillis();
                Function0<Unit> function03 = function0;
                if (function03 != null) {
                    function03.invoke();
                }
                ExecutorService executorServiceExecutor = AVExternalServiceImpl.LIZ().draftService().executor();
                final Function0<Unit> function04 = function02;
                final InfiniSaveDraftComponent infiniSaveDraftComponent = this;
                final String str2 = str;
                final InfiniSaveDraftApi.SaveDraftThrottleModule saveDraftThrottleModule2 = saveDraftThrottleModule;
                final Map<String, String> map2 = map;
                executorServiceExecutor.execute(new Runnable() { // from class: com.ss.android.ugc.aweme.tools.infini.debugtool.InfiniSaveDraftComponent$saveCheckPointThrottle$run$1$run$1
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        Function0<Unit> function05 = function04;
                        if (function05 != null) {
                            function05.invoke();
                        }
                        InfiniSaveDraftComponent infiniSaveDraftComponent2 = infiniSaveDraftComponent;
                        final long j = jCurrentTimeMillis;
                        final String str3 = str2;
                        final InfiniSaveDraftComponent$saveCheckPointThrottle$run$1 infiniSaveDraftComponent$saveCheckPointThrottle$run$1 = this;
                        final InfiniSaveDraftApi.SaveDraftThrottleModule saveDraftThrottleModule3 = saveDraftThrottleModule2;
                        final Map<String, String> map3 = map2;
                        infiniSaveDraftComponent2.yA0(new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.tools.infini.debugtool.InfiniSaveDraftComponent$saveCheckPointThrottle$run$1$run$1.1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(0);
                            }

                            @Override // kotlin.jvm.functions.Function0
                            public /* bridge */ /* synthetic */ Unit invoke() {
                                CreativeMonitorExperiment.LJII("adv_editor_save_check_point", new ALambdaS7S1200100_17(saveDraftThrottleModule3, (InfiniSaveDraftApi.SaveDraftThrottleModule) str3, (String) (System.currentTimeMillis() - j), (long) map3, (Map<String, String>) 0));
                                return Unit.INSTANCE;
                            }
                        });
                    }
                });
            }
        };
        ThrottleManager throttleManager = this.j;
        synchronized (throttleManager) {
            throttleManager.LIZIZ = runnable;
            Iterator it = ((ArrayList) throttleManager.LIZJ).iterator();
            while (it.hasNext()) {
                if (!((Boolean) ((Function0) it.next()).invoke()).booleanValue()) {
                    if (!((Boolean) EditDraftAutoSaveDiscardLast.LIZ.getValue()).booleanValue()) {
                        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                        QmiHandler.setName2(transmitHandler, "ThrottleManager_operate_handler");
                        TransmitHandler transmitHandler2 = transmitHandler;
                        throttleManager.LIZLLL = transmitHandler2;
                        if (transmitHandler2 != null) {
                            transmitHandler2.postDelayed(throttleManager.LJ, throttleManager.LIZ);
                        }
                    }
                    return;
                }
            }
            throttleManager.LIZ();
        }
    }
}
