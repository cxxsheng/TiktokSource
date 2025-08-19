package com.ss.android.ugc.gamora.editor.effectsticker.utils;

import X.C0UB8;
import X.C1098190eZi;
import X.C1748690vUu;
import X.C1874980ymb;
import X.C1875340ynB;
import X.C1875510ynS;
import X.C1876070yoM;
import X.C1876100yoP;
import X.C1876170yoW;
import X.C1879550yty;
import X.C20786516Fo;
import X.C2268221DjV;
import X.C2317371Fga;
import X.InterfaceC1876150yoU;
import Y.AFunctionS462S0100000_29;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.creationkit.domainservice.model.Asset;
import com.bytedance.creationkit.domainservice.model.MaterialFeatureBean;
import com.bytedance.creationkit.jni.LogLevel;
import com.bytedance.creationkit.jni.LoggerListener;
import com.bytedance.creationkit.jni.NPApplyTarget;
import com.bytedance.creationkit.jni.NPConfigFetcher;
import com.bytedance.creationkit.jni.NPError;
import com.bytedance.creationkit.jni.NPFollowShootParam;
import com.bytedance.creationkit.jni.NPGenericTemplateApplyCallback;
import com.bytedance.creationkit.jni.NPGenericTemplateInfo;
import com.bytedance.creationkit.jni.NPGenericTemplatePreprocessMaterialCallback;
import com.bytedance.creationkit.jni.NPGenericTemplatePresetProcessCallback;
import com.bytedance.creationkit.jni.NPGenericTemplateService;
import com.bytedance.creationkit.jni.NPInjectParams;
import com.bytedance.creationkit.jni.NPLogger;
import com.bytedance.creationkit.jni.NPPreprocessParams;
import com.bytedance.creationkit.jni.NPPreset;
import com.bytedance.creationkit.jni.ResourcePriorityStrategy;
import com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.album.ilasdk.ILASDKInitializer;
import com.ss.android.ugc.aweme.setting.CoverDiagnoseExperienceKt;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.network.factory.CreativeNetworkFactory;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.sticker.repository.params.DataInfos;
import com.ss.android.ugc.aweme.sticker.repository.params.DataInfosConfig;
import com.ss.android.ugc.aweme.sticker.repository.params.GenericTemplateCategory;
import com.ss.android.ugc.aweme.sticker.repository.params.GenericTemplateCategoryRecommendResp;
import com.ss.android.ugc.aweme.sticker.repository.params.GenericTemplatePanelData;
import com.ss.android.ugc.aweme.sticker.repository.params.TemplateRequestModel;
import com.ss.android.ugc.aweme.sticker.template.GenericTemplate;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.aweme.xray.feature.CreativeNPInjectParams;
import com.ss.android.ugc.gamora.editor.effectsticker.davinci.DavinciAPI;
import com.ss.android.ugc.gamora.editor.effectsticker.mob.EditSlideGenericPerfMonitor;
import io.reactivex.Observable;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS335S0000000_37;
import kotlin.jvm.internal.AFLambdaS359S0000000_7;
import kotlin.jvm.internal.ALambdaS10S1000100_29;
import kotlin.jvm.internal.ALambdaS135S1100000_9;
import kotlin.jvm.internal.ALambdaS154S1100000_29;
import kotlin.jvm.internal.ALambdaS15S0000100_7;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class AppCoverGenericTemplateService implements InterfaceC1876150yoU {
    public static final AppCoverGenericTemplateService LIZ = new AppCoverGenericTemplateService();
    public static final String LIZIZ;
    public static final Lazy LIZJ;
    public static final Lazy LIZLLL;
    public static final ConcurrentHashMap<String, C1876100yoP> LJ;
    public static volatile boolean LJFF;
    public static final Map<String, GenericTemplatePanelData> LJI;
    public static final Map<String, GenericTemplateCategoryRecommendResp> LJII;

    @Override // X.InterfaceC1876150yoU
    public final String LIZIZ(GenericTemplate genericTemplate) {
        Intrinsics.checkNotNullParameter(genericTemplate, "genericTemplate");
        return "";
    }

    @Override // X.InterfaceC1876150yoU
    public final MaterialFeatureBean LIZLLL(Asset asset) {
        Intrinsics.checkNotNullParameter(asset, "asset");
        return null;
    }

    @Override // X.InterfaceC1876150yoU
    public final float LJI(GenericTemplate genericTemplate) {
        Intrinsics.checkNotNullParameter(genericTemplate, "genericTemplate");
        return -1.0f;
    }

    @Override // X.InterfaceC1876150yoU
    public final Long LJII(NPApplyTarget target, CKGenericTemplateModel templateModel, ArrayList arrayList, NPPreprocessParams nPPreprocessParams, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(target, "target");
        Intrinsics.checkNotNullParameter(templateModel, "templateModel");
        return null;
    }

    @Override // X.InterfaceC1876150yoU
    public final MaterialFeatureBean LJIIIZ(CKGenericTemplateModel cKGenericTemplateModel, Asset asset) {
        Intrinsics.checkNotNullParameter(asset, "asset");
        return null;
    }

    @Override // X.InterfaceC1876150yoU
    public final long LJIIL(CKGenericTemplateModel cKGenericTemplateModel) {
        return 0L;
    }

    public final void LJIILL() {
        ((LinkedHashMap) LJII).clear();
    }

    static {
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        LIZIZ = string;
        LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS335S0000000_37.get$arr$(764));
        LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS335S0000000_37.get$arr$(763));
        LJ = new ConcurrentHashMap<>();
        LJI = new LinkedHashMap();
        LJII = new LinkedHashMap();
    }

    public final void LJIILLIIL() {
        if (!LJFF) {
            synchronized (this) {
                if (!LJFF) {
                    ToolsLogUtil.i(C1098190eZi.LIZIZ, "init GenericTemplate Service, init NPClient, and then pre fetch algorithmModel");
                    C2317371Fga.LIZLLL(true);
                    DavinciAPI.LIZ.LIZLLL();
                    if (C1875510ynS.LIZ()) {
                        ILASDKInitializer.LIZ.LIZIZ();
                    }
                    NPInjectParams injectParams = (NPInjectParams) CreativeNPInjectParams.LJIILIIL.getValue();
                    Intrinsics.checkNotNullParameter(injectParams, "injectParams");
                    NPConfigFetcher.setupConfigFetcher(injectParams);
                    C1875340ynB.LIZ(new C0UB8());
                    new NPLogger().setDelegate(new LoggerListener() { // from class: X.0yoX
                        @Override // com.bytedance.creationkit.jni.LoggerListener
                        public final void onLog(LogLevel logLevel, String str) {
                            super.onLog(logLevel, str);
                            if (logLevel != null) {
                                int i = C1876230yoc.LIZ[logLevel.ordinal()];
                                if (i != 1) {
                                    if (i != 2) {
                                        if (i != 3) {
                                            if (i == 4 || i == 5) {
                                                ToolsLogUtil.e(C1098190eZi.LIZIZ, str);
                                                return;
                                            }
                                        } else {
                                            ToolsLogUtil.w(C1098190eZi.LIZIZ, str);
                                            return;
                                        }
                                    } else {
                                        ToolsLogUtil.i(C1098190eZi.LIZIZ, str);
                                        return;
                                    }
                                } else {
                                    ToolsLogUtil.i(C1098190eZi.LIZIZ, str);
                                    return;
                                }
                            }
                            ToolsLogUtil.i(C1098190eZi.LIZIZ, str);
                        }
                    });
                    C1874980ymb.LIZ = true;
                    LJFF = true;
                }
            }
        }
        C1098190eZi c1098190eZi = C1098190eZi.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("init GenericTemplate Service, isInitGenericTemplateService = ");
        sb.append(LJFF);
        ToolsLogUtil.i(c1098190eZi, StringBuilderCache.release(sb));
    }

    @Override // X.InterfaceC1876150yoU
    public final void LJ(GenericTemplate genericTemplate) {
        Intrinsics.checkNotNullParameter(genericTemplate, "genericTemplate");
        LJIILJJIL(genericTemplate);
    }

    public final void LJIILJJIL(GenericTemplate genericTemplate) {
        String template_id;
        CKGenericTemplateModel genericTemplateModel = genericTemplate.getGenericTemplateModel();
        C1876100yoP c1876100yoP = null;
        if (genericTemplateModel != null) {
            template_id = genericTemplateModel.getTemplate_id();
        } else {
            template_id = null;
        }
        if (template_id != null && template_id.length() != 0) {
            ConcurrentHashMap<String, C1876100yoP> concurrentHashMap = LJ;
            if (concurrentHashMap.get(template_id) == null) {
                C1876100yoP c1876100yoP2 = new C1876100yoP();
                c1876100yoP2.LIZIZ = (C1876070yoM) LIZLLL.getValue();
                concurrentHashMap.put(template_id, c1876100yoP2);
                return;
            }
        }
        if (StringExtKt.isNotNullOrEmpty(template_id)) {
            c1876100yoP = LJ.get(template_id);
        }
        C1098190eZi c1098190eZi = C1098190eZi.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("addGenericTemplateService, service: ");
        sb.append(c1876100yoP);
        sb.append(", genericTemplate: ");
        sb.append(C1876170yoW.LIZ(genericTemplate));
        ToolsLogUtil.i(c1098190eZi, StringBuilderCache.release(sb));
        if (template_id == null || template_id.length() == 0) {
            CreativeMonitorExperiment.LJII("generic_template_add_service_exception", new ALambdaS135S1100000_9(template_id, genericTemplate, 85));
        }
    }

    public final Observable<GenericTemplatePanelData> LJIIZILJ(TemplateRequestModel request) {
        DataInfos default_data;
        List<CKGenericTemplateModel> template_list;
        Intrinsics.checkNotNullParameter(request, "request");
        String panelKey = request.getPanelKey();
        if (panelKey == null) {
            panelKey = "null_panel_key";
        }
        LinkedHashMap linkedHashMap = (LinkedHashMap) LJI;
        GenericTemplatePanelData genericTemplatePanelData = (GenericTemplatePanelData) linkedHashMap.get(panelKey);
        if (genericTemplatePanelData != null && (default_data = genericTemplatePanelData.getDefault_data()) != null && (template_list = default_data.getTemplate_list()) != null && !template_list.isEmpty()) {
            Observable<GenericTemplatePanelData> observableJust = Observable.just(linkedHashMap.get(panelKey));
            Intrinsics.checkNotNullExpressionValue(observableJust, "just(...)");
            return observableJust;
        }
        Observable observableFlatMap = ((PixelTemplateApi) CreativeNetworkFactory.LIZ("https://aweme.snssdk.com", PixelTemplateApi.class, 1205, null)).requestPanel(request).flatMap(new AFunctionS462S0100000_29((Function1) new ALambdaS154S1100000_29(panelKey, request, 22), 24));
        Intrinsics.checkNotNullExpressionValue(observableFlatMap, "flatMap(...)");
        return observableFlatMap;
    }

    @Override // X.InterfaceC1876150yoU
    public final boolean isGenericTemplateReady(GenericTemplate genericTemplate) {
        boolean zIsTemplateReady;
        CKGenericTemplateModel genericTemplateModel;
        C1876100yoP c1876100yoP;
        C1876070yoM c1876070yoM;
        Intrinsics.checkNotNullParameter(genericTemplate, "genericTemplate");
        C1098190eZi c1098190eZi = C1098190eZi.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("check isGenericTemplateReady start: ");
        sb.append(C1876170yoW.LIZ(genericTemplate));
        ToolsLogUtil.i(c1098190eZi, StringBuilderCache.release(sb));
        LJIILLIIL();
        LJIILJJIL(genericTemplate);
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            try {
                genericTemplateModel = genericTemplate.getGenericTemplateModel();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.ga.ed.eff.ut.app21", "isgen2temrea2", "java/lang/Exception", ProfileManager.VERSION);
                C1098190eZi c1098190eZi2 = C1098190eZi.LIZIZ;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("check isGenericTemplateReady onFail, exception: ");
                sb2.append(e);
                ToolsLogUtil.i(c1098190eZi2, StringBuilderCache.release(sb2));
            }
        } catch (Throwable unused) {
        }
        if (genericTemplateModel != null && (c1876100yoP = LJ.get(genericTemplateModel.getTemplate_id())) != null && (c1876070yoM = c1876100yoP.LIZIZ) != null) {
            NPGenericTemplateInfo nPGenericTemplateInfoLIZLLL = C1879550yty.LIZLLL(genericTemplateModel);
            NPGenericTemplateService nPGenericTemplateService = c1876070yoM.LIZ;
            if (nPGenericTemplateService == null) {
                Intrinsics.throwUninitializedPropertyAccessException("templateService");
                nPGenericTemplateService = null;
            }
            zIsTemplateReady = nPGenericTemplateService.isTemplateReady(nPGenericTemplateInfoLIZLLL);
        } else {
            zIsTemplateReady = false;
        }
        EditSlideGenericPerfMonitor.LJI(System.currentTimeMillis() - jCurrentTimeMillis, genericTemplate, zIsTemplateReady);
        return zIsTemplateReady;
    }

    @Override // X.InterfaceC1876150yoU
    public final void LJIIJJI(String str, NPPreset nPPreset) {
        if (str == null) {
            return;
        }
        C1876100yoP c1876100yoP = LJ.get(str);
        if (c1876100yoP != null) {
            c1876100yoP.LIZ = nPPreset;
        }
        C1098190eZi c1098190eZi = C1098190eZi.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("addGenericTemplatePreset(string): ");
        sb.append(str);
        sb.append(", ");
        sb.append(nPPreset);
        ToolsLogUtil.i(c1098190eZi, StringBuilderCache.release(sb));
    }

    public final Observable<List<CKGenericTemplateModel>> LJIJI(long j, TemplateRequestModel request) {
        List<GenericTemplateCategory> categories;
        DataInfos data_infos;
        List<CKGenericTemplateModel> template_list;
        Intrinsics.checkNotNullParameter(request, "request");
        if (j == 0) {
            Observable<List<CKGenericTemplateModel>> observableError = Observable.error(new Exception("request category is empty"));
            Intrinsics.checkNotNullExpressionValue(observableError, "error(...)");
            return observableError;
        }
        String panelKey = request.getPanelKey();
        if (panelKey == null) {
            panelKey = "null_panel_key";
        }
        GenericTemplatePanelData genericTemplatePanelData = (GenericTemplatePanelData) ((LinkedHashMap) LJI).get(panelKey);
        if (genericTemplatePanelData != null && (categories = genericTemplatePanelData.getCategories()) != null) {
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(categories, 10));
            for (GenericTemplateCategory genericTemplateCategory : categories) {
                if (genericTemplateCategory.getId() == j && (data_infos = genericTemplateCategory.getData_infos()) != null && (template_list = data_infos.getTemplate_list()) != null && !template_list.isEmpty()) {
                    DataInfos data_infos2 = genericTemplateCategory.getData_infos();
                    Intrinsics.checkNotNull(data_infos2);
                    Observable<List<CKGenericTemplateModel>> observableJust = Observable.just(data_infos2.getTemplate_list());
                    Intrinsics.checkNotNullExpressionValue(observableJust, "just(...)");
                    return observableJust;
                }
                arrayList.add(Unit.INSTANCE);
            }
        }
        Observable observableFlatMap = ((PixelTemplateApi) CreativeNetworkFactory.LIZ("https://aweme.snssdk.com", PixelTemplateApi.class, 1205, null)).requestTemplateList(request).flatMap(new AFunctionS462S0100000_29((Function1) new ALambdaS10S1000100_29(panelKey, j, 1), 24));
        Intrinsics.checkNotNullExpressionValue(observableFlatMap, "flatMap(...)");
        return observableFlatMap;
    }

    @Override // X.InterfaceC1876150yoU
    public final void LJFF(long j, GenericTemplate genericTemplate, boolean z) {
        C1876100yoP c1876100yoP;
        C1876070yoM c1876070yoM;
        Intrinsics.checkNotNullParameter(genericTemplate, "genericTemplate");
        C1098190eZi c1098190eZi = C1098190eZi.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("cancelPreProcessGenericTemplate prepare  ");
        sb.append(C1876170yoW.LIZ(genericTemplate));
        ToolsLogUtil.i(c1098190eZi, StringBuilderCache.release(sb));
        LJIILJJIL(genericTemplate);
        CKGenericTemplateModel genericTemplateModel = genericTemplate.getGenericTemplateModel();
        if (genericTemplateModel != null && (c1876100yoP = LJ.get(genericTemplateModel.getTemplate_id())) != null && (c1876070yoM = c1876100yoP.LIZIZ) != null) {
            NPGenericTemplateService nPGenericTemplateService = c1876070yoM.LIZ;
            if (nPGenericTemplateService == null) {
                Intrinsics.throwUninitializedPropertyAccessException("templateService");
                nPGenericTemplateService = null;
            }
            nPGenericTemplateService.cancelTask(j, z);
        }
    }

    public final Observable LJIJJ(int i, String sdkVersion, String accessKey) {
        Intrinsics.checkNotNullParameter(sdkVersion, "sdkVersion");
        Intrinsics.checkNotNullParameter(accessKey, "accessKey");
        PixelTemplateApi pixelTemplateApi = (PixelTemplateApi) CreativeNetworkFactory.LIZ("https://aweme.snssdk.com", PixelTemplateApi.class, 1205, null);
        String strLIZIZ = ((C20786516Fo) C2268221DjV.LIZ().getApplicationService()).LIZIZ();
        Intrinsics.checkNotNullExpressionValue(strLIZIZ, "getAppVersion(...)");
        Observable<R> observableFlatMap = pixelTemplateApi.requestTemplateHistoryList(sdkVersion, accessKey, 1, i, strLIZIZ).flatMap(new AFunctionS462S0100000_29((Function1) AFLambdaS359S0000000_7.get$arr$(358), 24));
        Intrinsics.checkNotNullExpressionValue(observableFlatMap, "flatMap(...)");
        return observableFlatMap;
    }

    @Override // X.InterfaceC1876150yoU
    public final void LJIIIIZZ(GenericTemplate genericTemplate, ResourcePriorityStrategy strategy, NPGenericTemplatePresetProcessCallback callback) {
        Object objCreateFailure;
        C1876100yoP c1876100yoP;
        C1876070yoM c1876070yoM;
        Intrinsics.checkNotNullParameter(genericTemplate, "genericTemplate");
        Intrinsics.checkNotNullParameter(strategy, "strategy");
        Intrinsics.checkNotNullParameter(callback, "callback");
        C1098190eZi c1098190eZi = C1098190eZi.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("fetchGenericTemplate: genericTemplate: ");
        sb.append(C1876170yoW.LIZ(genericTemplate));
        ToolsLogUtil.i(c1098190eZi, StringBuilderCache.release(sb));
        LJIILLIIL();
        try {
            CKGenericTemplateModel genericTemplateModel = genericTemplate.getGenericTemplateModel();
            if (genericTemplateModel != null && (c1876100yoP = LJ.get(genericTemplateModel.getTemplate_id())) != null && (c1876070yoM = c1876100yoP.LIZIZ) != null) {
                c1876070yoM.LJ(genericTemplateModel, strategy, callback);
                objCreateFailure = Unit.INSTANCE;
            } else {
                objCreateFailure = null;
            }
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.ga.ed.eff.ut.app21", "fetgen2tem", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            C1098190eZi c1098190eZi2 = C1098190eZi.LIZIZ;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("fetchGenericTemplate throw exception: e = ");
            sb2.append(thM1869exceptionOrNullimpl);
            sb2.append(",  genericTemplate: ");
            sb2.append(genericTemplate);
            ToolsLogUtil.e(c1098190eZi2, StringBuilderCache.release(sb2));
            callback.onFailure(new NPError("", -200, "runTime exception when fetchGenericTemplate"));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x005a  */
    @Override // X.InterfaceC1876150yoU
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.ArrayList<com.bytedance.creationkit.jni.TrackChangeInfo> LJIIJ(com.ss.android.ugc.aweme.sticker.template.GenericTemplate r7, com.ss.android.ugc.aweme.sticker.template.GenericTemplate r8, com.bytedance.creationkit.jni.NPApplyTarget r9) {
        /*
            r6 = this;
            java.lang.String r0 = "toTarget"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            X.0eZi r2 = X.C1098190eZi.LIZIZ
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "removeGenericTemplate: "
            r1.append(r0)
            r4 = 0
            if (r7 == 0) goto L7f
            java.lang.String r0 = X.C1876170yoW.LIZ(r7)
        L17:
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil.i(r2, r0)
            if (r7 == 0) goto L7b
            com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateModel r0 = r7.getGenericTemplateModel()
            if (r0 == 0) goto L7b
            java.lang.String r5 = r0.getTemplate_id()
        L2d:
            java.util.concurrent.ConcurrentHashMap<java.lang.String, X.0yoP> r0 = com.ss.android.ugc.gamora.editor.effectsticker.utils.AppCoverGenericTemplateService.LJ
            java.lang.Object r0 = r0.get(r5)
            X.0yoP r0 = (X.C1876100yoP) r0
            if (r0 == 0) goto L58
            X.0yoM r2 = r0.LIZIZ
            if (r2 == 0) goto L58
            com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateModel r0 = r7.getGenericTemplateModel()
            if (r0 == 0) goto L79
            java.lang.String r1 = r0.getTemplate_id()
        L45:
            com.bytedance.creationkit.jni.NPGenericTemplateService r0 = r2.LIZ
            if (r0 != 0) goto L4f
            java.lang.String r0 = "templateService"
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r0)
            r0 = r4
        L4f:
            java.util.ArrayList r4 = r0.removeGenericTemplate(r1, r9)
            java.lang.String r0 = "templateService.removeGe…ate(presetID, fromTarget)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r4, r0)
        L58:
            if (r8 == 0) goto L75
            long r2 = java.lang.System.currentTimeMillis()
            if (r5 != 0) goto L62
            java.lang.String r5 = ""
        L62:
            if (r7 == 0) goto L76
            com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateModel r0 = r7.getGenericTemplateModel()
            if (r0 == 0) goto L76
            long r0 = r0.getType()
        L6e:
            java.lang.Long r0 = java.lang.Long.valueOf(r0)
            com.ss.android.ugc.gamora.editor.effectsticker.mob.EditSlideGenericPerfMonitor.LJIIZILJ(r8, r2, r5, r0)
        L75:
            return r4
        L76:
            r0 = 0
            goto L6e
        L79:
            r1 = r4
            goto L45
        L7b:
            r5 = r4
            if (r7 == 0) goto L58
            goto L2d
        L7f:
            r0 = r4
            goto L17
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.gamora.editor.effectsticker.utils.AppCoverGenericTemplateService.LJIIJ(com.ss.android.ugc.aweme.sticker.template.GenericTemplate, com.ss.android.ugc.aweme.sticker.template.GenericTemplate, com.bytedance.creationkit.jni.NPApplyTarget):java.util.ArrayList");
    }

    public final Observable<List<CKGenericTemplateModel>> LJIJ(long j, TemplateRequestModel request, boolean z) {
        boolean z2;
        List<CKGenericTemplateModel> template_list;
        DataInfosConfig data;
        DataInfos data_infos;
        Intrinsics.checkNotNullParameter(request, "request");
        String cover = request.getCover();
        if (cover != null && cover.length() != 0) {
            z2 = false;
        } else {
            z2 = true;
        }
        if (z2) {
            Observable<List<CKGenericTemplateModel>> observableError = Observable.error(new Exception("request cover is empty"));
            Intrinsics.checkNotNullExpressionValue(observableError, "error(...)");
            return observableError;
        }
        if (j == 0) {
            Observable<List<CKGenericTemplateModel>> observableError2 = Observable.error(new Exception("request category is empty"));
            Intrinsics.checkNotNullExpressionValue(observableError2, "error(...)");
            return observableError2;
        }
        GenericTemplateCategoryRecommendResp genericTemplateCategoryRecommendResp = (GenericTemplateCategoryRecommendResp) ((LinkedHashMap) LJII).get(String.valueOf(j));
        if (genericTemplateCategoryRecommendResp != null && (data = genericTemplateCategoryRecommendResp.getData()) != null && (data_infos = data.getData_infos()) != null) {
            template_list = data_infos.getTemplate_list();
        } else {
            template_list = null;
        }
        if (C1748690vUu.LIZIZ(template_list)) {
            CoverDiagnoseExperienceKt.recommendCoverTemplateLog("AppCoverGenericTemplateService >>> requestPixelRecommendCoverTemplate >>> cacheList");
            Observable<List<CKGenericTemplateModel>> observableJust = Observable.just(template_list);
            Intrinsics.checkNotNullExpressionValue(observableJust, "just(...)");
            return observableJust;
        }
        String panelKey = request.getPanelKey();
        if (panelKey == null) {
            panelKey = "null_panel_key";
        }
        PixelTemplateApi pixelTemplateApi = (PixelTemplateApi) CreativeNetworkFactory.LIZ("https://aweme.snssdk.com", PixelTemplateApi.class, 1205, null);
        int i = !z ? 1 : 0;
        int i2 = (int) j;
        String sdkVersion = request.getSdkVersion();
        String str = "";
        if (sdkVersion == null) {
            sdkVersion = "";
        }
        String accessKey = request.getAccessKey();
        if (accessKey == null) {
            accessKey = "";
        }
        String cover2 = request.getCover();
        if (cover2 != null) {
            str = cover2;
        }
        Observable observableFlatMap = pixelTemplateApi.requestTemplateRecommendList(i, i2, sdkVersion, accessKey, panelKey, str).flatMap(new AFunctionS462S0100000_29((Function1) new ALambdaS15S0000100_7(j, 8), 24));
        Intrinsics.checkNotNullExpressionValue(observableFlatMap, "flatMap(...)");
        return observableFlatMap;
    }

    @Override // X.InterfaceC1876150yoU
    public final void LIZ(GenericTemplate genericTemplate, NPApplyTarget toTarget, NPGenericTemplateApplyCallback callback, ArrayList arrayList) {
        C1876070yoM c1876070yoM;
        Intrinsics.checkNotNullParameter(genericTemplate, "genericTemplate");
        Intrinsics.checkNotNullParameter(toTarget, "toTarget");
        Intrinsics.checkNotNullParameter(callback, "callback");
        C1098190eZi c1098190eZi = C1098190eZi.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("applyGenericTemplate: ");
        sb.append(C1876170yoW.LIZ(genericTemplate));
        sb.append(", ");
        sb.append(toTarget);
        ToolsLogUtil.i(c1098190eZi, StringBuilderCache.release(sb));
        LJIILJJIL(genericTemplate);
        CKGenericTemplateModel genericTemplateModel = genericTemplate.getGenericTemplateModel();
        if (genericTemplateModel != null) {
            EditSlideGenericPerfMonitor.LJIILJJIL(genericTemplate, System.currentTimeMillis());
            C1876100yoP c1876100yoP = LJ.get(genericTemplateModel.getTemplate_id());
            if (c1876100yoP != null && (c1876070yoM = c1876100yoP.LIZIZ) != null) {
                C1876070yoM.LIZ(c1876070yoM, genericTemplateModel, toTarget, null, callback);
            }
        }
    }

    @Override // X.InterfaceC1876150yoU
    public final long LIZJ(GenericTemplate genericTemplate, ArrayList arrayList, ArrayList arrayList2, NPGenericTemplatePreprocessMaterialCallback nPGenericTemplatePreprocessMaterialCallback) {
        C1876100yoP c1876100yoP;
        C1876070yoM c1876070yoM;
        Intrinsics.checkNotNullParameter(genericTemplate, "genericTemplate");
        C1098190eZi c1098190eZi = C1098190eZi.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("preprocessGenericTemplate for prepare  ");
        sb.append(C1876170yoW.LIZ(genericTemplate));
        ToolsLogUtil.i(c1098190eZi, StringBuilderCache.release(sb));
        LJIILJJIL(genericTemplate);
        CKGenericTemplateModel genericTemplateModel = genericTemplate.getGenericTemplateModel();
        if (genericTemplateModel != null && (c1876100yoP = LJ.get(genericTemplateModel.getTemplate_id())) != null && (c1876070yoM = c1876100yoP.LIZIZ) != null) {
            return c1876070yoM.LJIIJ(genericTemplateModel, arrayList, null, nPGenericTemplatePreprocessMaterialCallback);
        }
        return -1L;
    }

    @Override // X.InterfaceC1876150yoU
    public final long LJIILIIL(GenericTemplate genericTemplate, NPApplyTarget toTarget, NPGenericTemplateApplyCallback nPGenericTemplateApplyCallback, NPPreprocessParams preprocessParams, ArrayList<NPFollowShootParam> arrayList) {
        C1876070yoM c1876070yoM;
        Intrinsics.checkNotNullParameter(genericTemplate, "genericTemplate");
        Intrinsics.checkNotNullParameter(toTarget, "toTarget");
        Intrinsics.checkNotNullParameter(preprocessParams, "preprocessParams");
        LJIILJJIL(genericTemplate);
        CKGenericTemplateModel genericTemplateModel = genericTemplate.getGenericTemplateModel();
        if (genericTemplateModel != null) {
            EditSlideGenericPerfMonitor.LJIILJJIL(genericTemplate, System.currentTimeMillis());
            C1876100yoP c1876100yoP = LJ.get(genericTemplateModel.getTemplate_id());
            if (c1876100yoP != null && (c1876070yoM = c1876100yoP.LIZIZ) != null) {
                return c1876070yoM.LIZIZ(genericTemplateModel, toTarget, nPGenericTemplateApplyCallback, preprocessParams, null);
            }
            return -1L;
        }
        return -1L;
    }
}
