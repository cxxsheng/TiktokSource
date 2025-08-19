package com.ss.android.ugc.gamora.editor.effectsticker.utils;

import X.C0U81;
import X.C0UB8;
import X.C1098190eZi;
import X.C1874980ymb;
import X.C1875180ymv;
import X.C1875200ymx;
import X.C1875260yn3;
import X.C1875270yn4;
import X.C1875340ynB;
import X.C1875350ynC;
import X.C1875510ynS;
import X.C1875770yns;
import X.C1876070yoM;
import X.C1876110yoQ;
import X.C1876170yoW;
import X.C1879550yty;
import X.C2268221DjV;
import X.C2317371Fga;
import X.InterfaceC1875160ymt;
import X.InterfaceC1875170ymu;
import X.InterfaceC1875210ymy;
import X.InterfaceC1875220ymz;
import X.InterfaceC1876150yoU;
import Y.AFunctionS462S0100000_29;
import android.content.Context;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.creationkit.domainservice.RecommendImpl;
import com.bytedance.creationkit.domainservice.model.Asset;
import com.bytedance.creationkit.domainservice.model.MaterialFeatureBean;
import com.bytedance.creationkit.domainservice.recommend.NetRecommend;
import com.bytedance.creationkit.jni.LogLevel;
import com.bytedance.creationkit.jni.LoggerListener;
import com.bytedance.creationkit.jni.NPApplyTarget;
import com.bytedance.creationkit.jni.NPConfigFetcher;
import com.bytedance.creationkit.jni.NPDynamicSlotInfo;
import com.bytedance.creationkit.jni.NPError;
import com.bytedance.creationkit.jni.NPFeatureInfoUtil;
import com.bytedance.creationkit.jni.NPFollowShootParam;
import com.bytedance.creationkit.jni.NPGenericClearType;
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
import com.bytedance.creationkit.jni.TrackChangeInfo;
import com.bytedance.ies.ckresource_combined_impl.CKResource;
import com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateIdRequest;
import com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateList;
import com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateModel;
import com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateRecommendData;
import com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateRecommendRequest;
import com.bytedance.ies.ckresource_combined_impl.model.CKTemplateCategoryRequest;
import com.bytedance.ies.nle.editor_jni.NLEAlgorithmPath;
import com.bytedance.ies.nle.editor_jni.NLETemplateJNI;
import com.bytedance.ies.nle.editor_jni.NLETrackDurationType;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.album.ilasdk.ILASDKInitializer;
import com.ss.android.ugc.aweme.setting.CoverFusionExperiment;
import com.ss.android.ugc.aweme.setting.PresetEffectModelFix;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.network.factory.CreativeNetworkFactory;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.sticker.repository.params.DataInfos;
import com.ss.android.ugc.aweme.sticker.repository.params.GenericTemplateCategory;
import com.ss.android.ugc.aweme.sticker.repository.params.GenericTemplateCategoryRecommendResp;
import com.ss.android.ugc.aweme.sticker.repository.params.GenericTemplatePanelData;
import com.ss.android.ugc.aweme.sticker.repository.params.GenericTemplatePanelResp;
import com.ss.android.ugc.aweme.sticker.repository.params.TemplateRequestModel;
import com.ss.android.ugc.aweme.sticker.template.GenericTemplate;
import com.ss.android.ugc.aweme.template.ExtensionKt;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.aweme.xray.feature.CreativeNPInjectParams;
import com.ss.android.ugc.gamora.editor.effectsticker.ab.CreateImageMixTemplateRequest;
import com.ss.android.ugc.gamora.editor.effectsticker.ab.EnableReportTemplateSize;
import com.ss.android.ugc.gamora.editor.effectsticker.ab.ToolsPresetApplyForceUseTemplateAlignCanvasList;
import com.ss.android.ugc.gamora.editor.effectsticker.ab.ToolsPresetApplyTemplateAlignMode;
import com.ss.android.ugc.gamora.editor.effectsticker.ab.ToolsPresetApplyTemplateNleTrackOptimize;
import com.ss.android.ugc.gamora.editor.effectsticker.davinci.DavinciAPI;
import com.ss.android.ugc.gamora.editor.effectsticker.mob.EditSlideGenericPerfMonitor;
import com.ss.android.vesdk.clipparam.VEAlgorithmPath;
import com.ss.ugc.aweme.pixelplastic.PixelRequireMaterial;
import com.ss.ugc.effectplatform.listener.IEffectPlatformBaseListener;
import com.ss.ugc.effectplatform.model.ExceptionResult;
import io.reactivex.Observable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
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
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS335S0000000_37;
import kotlin.jvm.internal.ALambdaS135S1100000_9;
import kotlin.jvm.internal.ALambdaS55S0100100_29;
import kotlin.jvm.internal.ALambdaS913S0100000_29;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class AppGenericTemplateService implements InterfaceC1876150yoU {
    public static final AppGenericTemplateService LIZ = new AppGenericTemplateService();
    public static final String LIZIZ;
    public static final Lazy LIZJ;
    public static final Lazy LIZLLL;
    public static final ConcurrentHashMap<String, C1876110yoQ> LJ;
    public static volatile boolean LJFF;
    public static volatile boolean LJI;
    public static GenericTemplatePanelData LJII;
    public static final Map<String, GenericTemplateCategoryRecommendResp> LJIIIIZZ;
    public static NLETrackDurationType LJIIIZ;

    public final void LJJIJIL() {
        DavinciAPI.LIZ.LIZLLL();
    }

    public final void LJJIL() {
        C1876070yoM c1876070yoM;
        C1876110yoQ c1876110yoQ = LJ.get(LIZIZ);
        if (c1876110yoQ != null && (c1876070yoM = c1876110yoQ.LIZIZ) != null) {
            NPGenericTemplateService nPGenericTemplateService = c1876070yoM.LIZ;
            if (nPGenericTemplateService == null) {
                Intrinsics.throwUninitializedPropertyAccessException("templateService");
                nPGenericTemplateService = null;
            }
            nPGenericTemplateService.release();
        }
    }

    public final void LJIILLIIL() {
        C1876110yoQ c1876110yoQ;
        C1876070yoM c1876070yoM;
        if (LJFF && (c1876110yoQ = LJ.get(LIZIZ)) != null && (c1876070yoM = c1876110yoQ.LIZIZ) != null) {
            RecommendImpl recommendImplLJII = c1876070yoM.LJII();
            if (RecommendImpl.LJ) {
                ((InterfaceC1875170ymu) recommendImplLJII.LIZJ.getValue()).cancelAll();
                return;
            }
            throw new RuntimeException("RecommendImpl have not bean initialized");
        }
    }

    static {
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        LIZIZ = string;
        LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS335S0000000_37.get$arr$(766));
        LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS335S0000000_37.get$arr$(765));
        LJ = new ConcurrentHashMap<>();
        LJIIIIZZ = new LinkedHashMap();
        LJIIIZ = NLETrackDurationType.NLEDurationType_Fixed;
    }

    public final void LJJIJL() {
        if (!LJI) {
            synchronized (this) {
                if (!LJI) {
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
                    new NPLogger().setDelegate(new LoggerListener() { // from class: X.0yoY
                        @Override // com.bytedance.creationkit.jni.LoggerListener
                        public final void onLog(LogLevel logLevel, String str) {
                            super.onLog(logLevel, str);
                            if (logLevel != null) {
                                int i = C1876240yod.LIZ[logLevel.ordinal()];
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
                    C1874980ymb.LIZIZ = PresetEffectModelFix.isEnabled();
                    LJI = true;
                }
            }
        }
        C1098190eZi c1098190eZi = C1098190eZi.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("init GenericTemplate Service, isInitGenericTemplateService = ");
        sb.append(LJI);
        ToolsLogUtil.i(c1098190eZi, StringBuilderCache.release(sb));
    }

    public final GenericTemplatePanelData LJJIJ(String str) {
        return LJII;
    }

    @Override // X.InterfaceC1876150yoU
    public final void LJ(GenericTemplate genericTemplate) {
        Intrinsics.checkNotNullParameter(genericTemplate, "genericTemplate");
        LJIILL(genericTemplate);
    }

    public final NPPreset LJJIIZI(GenericTemplate genericTemplate) {
        String template_id;
        if (genericTemplate == null) {
            return null;
        }
        ConcurrentHashMap<String, C1876110yoQ> concurrentHashMap = LJ;
        CKGenericTemplateModel genericTemplateModel = genericTemplate.getGenericTemplateModel();
        if (genericTemplateModel != null) {
            template_id = genericTemplateModel.getTemplate_id();
        } else {
            template_id = null;
        }
        C1876110yoQ c1876110yoQ = concurrentHashMap.get(template_id);
        if (c1876110yoQ == null) {
            return null;
        }
        return c1876110yoQ.LIZ;
    }

    public static String LJJIJIIJI(String str) {
        if (CoverFusionExperiment.INSTANCE.coverEditEnable()) {
            return "align_canvas";
        }
        ArrayList arrayList = (ArrayList) ToolsPresetApplyForceUseTemplateAlignCanvasList.LIZIZ.getValue();
        if (arrayList != null && CollectionsKt___CollectionsKt.contains(arrayList, str)) {
            return "align_canvas";
        }
        return (String) ToolsPresetApplyTemplateAlignMode.LIZ.getValue();
    }

    @Override // X.InterfaceC1876150yoU
    public final MaterialFeatureBean LIZLLL(Asset asset) {
        Intrinsics.checkNotNullParameter(asset, "asset");
        LJJIJL();
        Context applicationContext = C2268221DjV.LIZIZ().getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        LJJIJIIJIL(applicationContext);
        return ((C1876070yoM) LIZLLL.getValue()).LJIIIIZZ(asset);
    }

    public final void LJIJI(NPGenericClearType type) {
        Intrinsics.checkNotNullParameter(type, "type");
        Collection<C1876110yoQ> collectionValues = LJ.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        for (C1876110yoQ c1876110yoQ : collectionValues) {
            if (c1876110yoQ != null && c1876110yoQ.LIZIZ != null) {
                NPGenericTemplateService.clearCache(type);
            }
        }
    }

    @Override // X.InterfaceC1876150yoU
    public final float LJI(GenericTemplate genericTemplate) {
        C1876110yoQ c1876110yoQ;
        C1876070yoM c1876070yoM;
        Intrinsics.checkNotNullParameter(genericTemplate, "genericTemplate");
        C1098190eZi c1098190eZi = C1098190eZi.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getMutableSlotInfos: getTemplateCanvasRatio: ");
        sb.append(C1876170yoW.LIZ(genericTemplate));
        ToolsLogUtil.i(c1098190eZi, StringBuilderCache.release(sb));
        LJJIJL();
        LJIILL(genericTemplate);
        CKGenericTemplateModel genericTemplateModel = genericTemplate.getGenericTemplateModel();
        if (genericTemplateModel != null && (c1876110yoQ = LJ.get(genericTemplateModel.getTemplate_id())) != null && (c1876070yoM = c1876110yoQ.LIZIZ) != null) {
            NPGenericTemplateInfo nPGenericTemplateInfoLIZLLL = C1879550yty.LIZLLL(genericTemplateModel);
            NPGenericTemplateService nPGenericTemplateService = c1876070yoM.LIZ;
            if (nPGenericTemplateService == null) {
                Intrinsics.throwUninitializedPropertyAccessException("templateService");
                nPGenericTemplateService = null;
            }
            return nPGenericTemplateService.getTemplateCanvasRatio(nPGenericTemplateInfoLIZLLL);
        }
        return -1.0f;
    }

    @Override // X.InterfaceC1876150yoU
    public final long LJIIL(CKGenericTemplateModel cKGenericTemplateModel) {
        C1876070yoM c1876070yoM;
        if (!((Boolean) EnableReportTemplateSize.LIZ.getValue()).booleanValue() || cKGenericTemplateModel == null) {
            return -1L;
        }
        LJJIJL();
        Context applicationContext = C2268221DjV.LIZIZ().getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        LJJIJIIJIL(applicationContext);
        LJIILL(new GenericTemplate(cKGenericTemplateModel));
        C1876110yoQ c1876110yoQ = LJ.get(cKGenericTemplateModel.getTemplate_id());
        if (c1876110yoQ == null || (c1876070yoM = c1876110yoQ.LIZIZ) == null) {
            return -1L;
        }
        NPGenericTemplateInfo nPGenericTemplateInfoLIZLLL = C1879550yty.LIZLLL(cKGenericTemplateModel);
        NPGenericTemplateService nPGenericTemplateService = c1876070yoM.LIZ;
        if (nPGenericTemplateService == null) {
            Intrinsics.throwUninitializedPropertyAccessException("templateService");
            nPGenericTemplateService = null;
        }
        return nPGenericTemplateService.templateResourceSize(nPGenericTemplateInfoLIZLLL);
    }

    public final void LJIILL(GenericTemplate genericTemplate) {
        String template_id;
        CKGenericTemplateModel genericTemplateModel = genericTemplate.getGenericTemplateModel();
        C1876110yoQ c1876110yoQ = null;
        if (genericTemplateModel != null) {
            template_id = genericTemplateModel.getTemplate_id();
        } else {
            template_id = null;
        }
        if (template_id != null && template_id.length() != 0) {
            ConcurrentHashMap<String, C1876110yoQ> concurrentHashMap = LJ;
            if (concurrentHashMap.get(template_id) == null) {
                C1876110yoQ c1876110yoQ2 = new C1876110yoQ();
                c1876110yoQ2.LIZIZ = (C1876070yoM) LIZLLL.getValue();
                concurrentHashMap.put(template_id, c1876110yoQ2);
                return;
            }
        }
        if (StringExtKt.isNotNullOrEmpty(template_id)) {
            c1876110yoQ = LJ.get(template_id);
        }
        C1098190eZi c1098190eZi = C1098190eZi.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("addGenericTemplateService, service: ");
        sb.append(c1876110yoQ);
        sb.append(", genericTemplate: ");
        sb.append(C1876170yoW.LIZ(genericTemplate));
        ToolsLogUtil.i(c1098190eZi, StringBuilderCache.release(sb));
        if (template_id == null || template_id.length() == 0) {
            CreativeMonitorExperiment.LJII("generic_template_add_service_exception", new ALambdaS135S1100000_9(template_id, genericTemplate, 86));
        }
    }

    public final void LJIJ(GenericTemplate genericTemplate) {
        String template_id;
        C1876110yoQ c1876110yoQ;
        C1876070yoM c1876070yoM;
        Intrinsics.checkNotNullParameter(genericTemplate, "genericTemplate");
        C1098190eZi c1098190eZi = C1098190eZi.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("empty cancelTask: ");
        CKGenericTemplateModel genericTemplateModel = genericTemplate.getGenericTemplateModel();
        NPGenericTemplateService nPGenericTemplateService = null;
        if (genericTemplateModel != null) {
            template_id = genericTemplateModel.getTemplate_id();
        } else {
            template_id = null;
        }
        sb.append(template_id);
        ToolsLogUtil.i(c1098190eZi, StringBuilderCache.release(sb));
        CKGenericTemplateModel genericTemplateModel2 = genericTemplate.getGenericTemplateModel();
        if (genericTemplateModel2 != null && (c1876110yoQ = LJ.get(genericTemplateModel2.getTemplate_id())) != null && (c1876070yoM = c1876110yoQ.LIZIZ) != null) {
            NPGenericTemplateInfo nPGenericTemplateInfoLIZLLL = C1879550yty.LIZLLL(genericTemplateModel2);
            NPGenericTemplateService nPGenericTemplateService2 = c1876070yoM.LIZ;
            if (nPGenericTemplateService2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("templateService");
            } else {
                nPGenericTemplateService = nPGenericTemplateService2;
            }
            nPGenericTemplateService.cancelTaskByTemplateModel(nPGenericTemplateInfoLIZLLL);
        }
    }

    public final void LJJIJIIJIL(Context context) {
        C1876070yoM c1876070yoM;
        if (!LJFF) {
            synchronized (this) {
                if (!LJFF) {
                    LIZ.LJIILL((GenericTemplate) LIZJ.getValue());
                    RecommendTemplateConfig recommendTemplateConfig = new RecommendTemplateConfig();
                    C1875350ynC c1875350ynC = new C1875350ynC();
                    c1875350ynC.LIZLLL = recommendTemplateConfig;
                    c1875350ynC.LJ = recommendTemplateConfig;
                    c1875350ynC.LIZ = new C0UB8();
                    c1875350ynC.LJI = recommendTemplateConfig;
                    c1875350ynC.LJFF = recommendTemplateConfig;
                    C1875180ymv config = c1875350ynC.LIZ();
                    C1876110yoQ c1876110yoQ = LJ.get(LIZIZ);
                    if (c1876110yoQ != null && (c1876070yoM = c1876110yoQ.LIZIZ) != null) {
                        Intrinsics.checkNotNullParameter(context, "context");
                        Intrinsics.checkNotNullParameter(config, "config");
                        c1876070yoM.LIZIZ = new RecommendImpl(config);
                        c1876070yoM.LJII().LIZJ(context, true);
                    }
                    LJFF = true;
                }
            }
        }
    }

    public final Observable<GenericTemplatePanelData> LJJJ(TemplateRequestModel request) {
        Observable<GenericTemplatePanelResp> observableRequestPanel;
        DataInfos default_data;
        List<CKGenericTemplateModel> template_list;
        Intrinsics.checkNotNullParameter(request, "request");
        GenericTemplatePanelData genericTemplatePanelData = LJII;
        if (genericTemplatePanelData != null && (default_data = genericTemplatePanelData.getDefault_data()) != null && (template_list = default_data.getTemplate_list()) != null && !template_list.isEmpty()) {
            Observable<GenericTemplatePanelData> observableJust = Observable.just(LJII);
            Intrinsics.checkNotNullExpressionValue(observableJust, "just(...)");
            return observableJust;
        }
        if (CreateImageMixTemplateRequest.LIZ()) {
            observableRequestPanel = ((PixelTemplateApi) CreativeNetworkFactory.LIZ("https://aweme.snssdk.com", PixelTemplateApi.class, 1205, null)).requestPanelV2(request);
        } else {
            observableRequestPanel = ((PixelTemplateApi) CreativeNetworkFactory.LIZ("https://aweme.snssdk.com", PixelTemplateApi.class, 1205, null)).requestPanel(request);
        }
        Observable observableFlatMap = observableRequestPanel.flatMap(new AFunctionS462S0100000_29((Function1) new ALambdaS913S0100000_29(request, 1146), 25));
        Intrinsics.checkNotNullExpressionValue(observableFlatMap, "flatMap(...)");
        return observableFlatMap;
    }

    @Override // X.InterfaceC1876150yoU
    public final boolean isGenericTemplateReady(GenericTemplate genericTemplate) {
        boolean zIsTemplateReady;
        CKGenericTemplateModel genericTemplateModel;
        C1876110yoQ c1876110yoQ;
        C1876070yoM c1876070yoM;
        Intrinsics.checkNotNullParameter(genericTemplate, "genericTemplate");
        C1098190eZi c1098190eZi = C1098190eZi.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("check isGenericTemplateReady start: ");
        sb.append(C1876170yoW.LIZ(genericTemplate));
        ToolsLogUtil.i(c1098190eZi, StringBuilderCache.release(sb));
        LJJIJL();
        LJIILL(genericTemplate);
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            try {
                genericTemplateModel = genericTemplate.getGenericTemplateModel();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.ga.ed.eff.ut.app15", "isgen2temrea2", "java/lang/Exception", ProfileManager.VERSION);
                C1098190eZi c1098190eZi2 = C1098190eZi.LIZIZ;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("check isGenericTemplateReady onFail, exception: ");
                sb2.append(e);
                ToolsLogUtil.i(c1098190eZi2, StringBuilderCache.release(sb2));
            }
        } catch (Throwable unused) {
        }
        if (genericTemplateModel != null && (c1876110yoQ = LJ.get(genericTemplateModel.getTemplate_id())) != null && (c1876070yoM = c1876110yoQ.LIZIZ) != null) {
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
    public final String LIZIZ(GenericTemplate genericTemplate) {
        C1876070yoM c1876070yoM;
        Intrinsics.checkNotNullParameter(genericTemplate, "genericTemplate");
        ToolsLogUtil.i(C1098190eZi.LIZIZ, "resourceDraftFolderForTemplate " + C1876170yoW.LIZ(genericTemplate));
        LJJIJL();
        try {
            CKGenericTemplateModel genericTemplateModel = genericTemplate.getGenericTemplateModel();
            if (genericTemplateModel != null) {
                C1876110yoQ c1876110yoQ = LJ.get(genericTemplateModel.getTemplate_id());
                String strResourceDraftFolderForTemplate = null;
                NPGenericTemplateService nPGenericTemplateService = null;
                strResourceDraftFolderForTemplate = null;
                if (c1876110yoQ != null && (c1876070yoM = c1876110yoQ.LIZIZ) != null) {
                    NPGenericTemplateInfo nPGenericTemplateInfoLIZLLL = C1879550yty.LIZLLL(genericTemplateModel);
                    NPGenericTemplateService nPGenericTemplateService2 = c1876070yoM.LIZ;
                    if (nPGenericTemplateService2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("templateService");
                    } else {
                        nPGenericTemplateService = nPGenericTemplateService2;
                    }
                    strResourceDraftFolderForTemplate = nPGenericTemplateService.resourceDraftFolderForTemplate(nPGenericTemplateInfoLIZLLL);
                    Intrinsics.checkNotNullExpressionValue(strResourceDraftFolderForTemplate, "templateService.resource…ForTemplate(templateInfo)");
                }
                if (strResourceDraftFolderForTemplate != null) {
                    return strResourceDraftFolderForTemplate;
                }
            }
            return "";
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.ga.ed.eff.ut.app15", "res2drfol2fotem", "java/lang/Throwable", ProfileManager.VERSION);
            Object objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
            Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
            if (thM1869exceptionOrNullimpl != null) {
                ToolsLogUtil.e(C1098190eZi.LIZIZ, "resourceDraftFolderForTemplate throw exception: e = " + thM1869exceptionOrNullimpl + ",  genericTemplate: " + genericTemplate);
            }
            return "";
        }
    }

    public static void LJJIIJ(TemplateRequestModel templateRequestModel, List list) {
        if (templateRequestModel.getNeedFilterMultiTemplate() && list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if (C0U81.LIZJ((CKGenericTemplateModel) it.next())) {
                    it.remove();
                }
            }
        }
    }

    @Override // X.InterfaceC1876150yoU
    public final void LJIIJJI(String str, NPPreset nPPreset) {
        if (str == null) {
            return;
        }
        C1876110yoQ c1876110yoQ = LJ.get(str);
        if (c1876110yoQ != null) {
            c1876110yoQ.LIZ = nPPreset;
        }
        C1098190eZi c1098190eZi = C1098190eZi.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("addGenericTemplatePreset(string): ");
        sb.append(str);
        sb.append(", ");
        sb.append(nPPreset);
        ToolsLogUtil.i(c1098190eZi, StringBuilderCache.release(sb));
    }

    public final void LJIIZILJ(long j, CKGenericTemplateModel cKGenericTemplateModel) {
        C1876070yoM c1876070yoM;
        C1098190eZi c1098190eZi = C1098190eZi.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("empty cancelTask: ");
        sb.append(j);
        ToolsLogUtil.i(c1098190eZi, StringBuilderCache.release(sb));
        C1876110yoQ c1876110yoQ = LJ.get(cKGenericTemplateModel.getTemplate_id());
        if (c1876110yoQ != null && (c1876070yoM = c1876110yoQ.LIZIZ) != null) {
            NPGenericTemplateService nPGenericTemplateService = c1876070yoM.LIZ;
            if (nPGenericTemplateService == null) {
                Intrinsics.throwUninitializedPropertyAccessException("templateService");
                nPGenericTemplateService = null;
            }
            nPGenericTemplateService.cancelTask(j);
        }
    }

    public final NLEAlgorithmPath LJIJJ(GenericTemplate genericTemplate, VEAlgorithmPath veAlgorithmPath) {
        C1876110yoQ c1876110yoQ;
        Intrinsics.checkNotNullParameter(genericTemplate, "genericTemplate");
        Intrinsics.checkNotNullParameter(veAlgorithmPath, "veAlgorithmPath");
        CKGenericTemplateModel genericTemplateModel = genericTemplate.getGenericTemplateModel();
        if (genericTemplateModel != null && (c1876110yoQ = LJ.get(genericTemplateModel.getTemplate_id())) != null && c1876110yoQ.LIZIZ != null) {
            return C1876070yoM.LIZJ(veAlgorithmPath);
        }
        return null;
    }

    public static void LJJIII(TemplateRequestModel templateRequestModel, List list) {
        if (templateRequestModel.getNeedFilterKoutuTemplate() && list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                List<PixelRequireMaterial> listLJIILL = ExtensionKt.LJIILL((CKGenericTemplateModel) it.next());
                if (listLJIILL != null) {
                    ArrayList arrayList = (ArrayList) listLJIILL;
                    if (!arrayList.isEmpty()) {
                        Iterator it2 = arrayList.iterator();
                        while (true) {
                            if (it2.hasNext()) {
                                PixelRequireMaterial pixelRequireMaterial = (PixelRequireMaterial) it2.next();
                                if (pixelRequireMaterial.getPrepare() && pixelRequireMaterial.isKoutu()) {
                                    it.remove();
                                    break;
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    @Override // X.InterfaceC1876150yoU
    public final MaterialFeatureBean LJIIIZ(CKGenericTemplateModel cKGenericTemplateModel, Asset asset) {
        String template_id;
        C1876070yoM c1876070yoM;
        Intrinsics.checkNotNullParameter(asset, "asset");
        ToolsLogUtil.i(C1098190eZi.LIZIZ, "GenericTemplate, fetchRecommendList WithFeature json");
        LJJIJL();
        Context applicationContext = C2268221DjV.LIZIZ().getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        LJJIJIIJIL(applicationContext);
        LJIILL(new GenericTemplate(cKGenericTemplateModel));
        ConcurrentHashMap<String, C1876110yoQ> concurrentHashMap = LJ;
        if (cKGenericTemplateModel != null) {
            template_id = cKGenericTemplateModel.getTemplate_id();
        } else {
            template_id = null;
        }
        C1876110yoQ c1876110yoQ = concurrentHashMap.get(template_id);
        if (c1876110yoQ == null || (c1876070yoM = c1876110yoQ.LIZIZ) == null) {
            return null;
        }
        return c1876070yoM.LJIIIIZZ(asset);
    }

    public final void LJIILJJIL(GenericTemplate genericTemplate, NPPreset nPPreset) {
        String template_id;
        String template_id2;
        Intrinsics.checkNotNullParameter(genericTemplate, "genericTemplate");
        ConcurrentHashMap<String, C1876110yoQ> concurrentHashMap = LJ;
        CKGenericTemplateModel genericTemplateModel = genericTemplate.getGenericTemplateModel();
        NPPreset nPPreset2 = null;
        if (genericTemplateModel != null) {
            template_id = genericTemplateModel.getTemplate_id();
        } else {
            template_id = null;
        }
        C1876110yoQ c1876110yoQ = concurrentHashMap.get(template_id);
        if (c1876110yoQ != null) {
            c1876110yoQ.LIZ = nPPreset;
        }
        EditSlideGenericPerfMonitor.LJIILL(genericTemplate, System.currentTimeMillis());
        C1098190eZi c1098190eZi = C1098190eZi.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("addGenericTemplatePreset: ");
        CKGenericTemplateModel genericTemplateModel2 = genericTemplate.getGenericTemplateModel();
        if (genericTemplateModel2 != null) {
            template_id2 = genericTemplateModel2.getTemplate_id();
        } else {
            template_id2 = null;
        }
        C1876110yoQ c1876110yoQ2 = concurrentHashMap.get(template_id2);
        if (c1876110yoQ2 != null) {
            nPPreset2 = c1876110yoQ2.LIZ;
        }
        sb.append(nPPreset2);
        sb.append(", ");
        sb.append(nPPreset);
        ToolsLogUtil.i(c1098190eZi, StringBuilderCache.release(sb));
    }

    public final void LJIJJLI(CKTemplateCategoryRequest requestModel, C1875770yns listener) {
        Intrinsics.checkNotNullParameter(requestModel, "requestModel");
        Intrinsics.checkNotNullParameter(listener, "listener");
        C1098190eZi c1098190eZi = C1098190eZi.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("start fetchCategoryList: ");
        sb.append(requestModel);
        ToolsLogUtil.i(c1098190eZi, StringBuilderCache.release(sb));
        LJJIJL();
        try {
            CKResource.LJIIIIZZ.getClass();
            CKResource.LIZ(requestModel, null, listener);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.ga.ed.eff.ut.app15", "fetchCategoryList", "java/lang/Exception", ProfileManager.VERSION);
            C1098190eZi c1098190eZi2 = C1098190eZi.LIZIZ;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("exception : fetchCategoryList, children_category = ");
            sb2.append(requestModel.LJII);
            ToolsLogUtil.e(c1098190eZi2, StringBuilderCache.release(sb2));
            listener.onFail(null, new ExceptionResult(e));
        }
    }

    public final Observable<List<CKGenericTemplateModel>> LJJJI(long j, TemplateRequestModel request) {
        List<GenericTemplateCategory> categories;
        DataInfos data_infos;
        List<CKGenericTemplateModel> template_list;
        Intrinsics.checkNotNullParameter(request, "request");
        if (j == 0) {
            Observable<List<CKGenericTemplateModel>> observableError = Observable.error(new Exception("request category is empty"));
            Intrinsics.checkNotNullExpressionValue(observableError, "error(...)");
            return observableError;
        }
        GenericTemplatePanelData genericTemplatePanelData = LJII;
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
        Observable observableFlatMap = ((PixelTemplateApi) CreativeNetworkFactory.LIZ("https://aweme.snssdk.com", PixelTemplateApi.class, 1205, null)).requestTemplateList(request).flatMap(new AFunctionS462S0100000_29((Function1) new ALambdaS55S0100100_29(request, j, 19), 25));
        Intrinsics.checkNotNullExpressionValue(observableFlatMap, "flatMap(...)");
        return observableFlatMap;
    }

    public final NPDynamicSlotInfo LJJIIZ(NPApplyTarget target, CKGenericTemplateModel templateModel, String slotUUID) {
        C1876070yoM c1876070yoM;
        Intrinsics.checkNotNullParameter(target, "target");
        Intrinsics.checkNotNullParameter(templateModel, "templateModel");
        Intrinsics.checkNotNullParameter(slotUUID, "slotUUID");
        C1876110yoQ c1876110yoQ = LJ.get(templateModel.getTemplate_id());
        NPGenericTemplateService nPGenericTemplateService = null;
        if (c1876110yoQ == null || (c1876070yoM = c1876110yoQ.LIZIZ) == null) {
            return null;
        }
        NPGenericTemplateInfo nPGenericTemplateInfoLIZLLL = C1879550yty.LIZLLL(templateModel);
        NPGenericTemplateService nPGenericTemplateService2 = c1876070yoM.LIZ;
        if (nPGenericTemplateService2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("templateService");
        } else {
            nPGenericTemplateService = nPGenericTemplateService2;
        }
        return nPGenericTemplateService.getNPDynamicSlotInfo(target, nPGenericTemplateInfoLIZLLL, slotUUID);
    }

    public final void LJJJJI(NPApplyTarget target, CKGenericTemplateModel templateModel, NPDynamicSlotInfo npDynamicSlotInfo) {
        C1876070yoM c1876070yoM;
        Intrinsics.checkNotNullParameter(target, "target");
        Intrinsics.checkNotNullParameter(templateModel, "templateModel");
        Intrinsics.checkNotNullParameter(npDynamicSlotInfo, "npDynamicSlotInfo");
        target.setAlign_mode(LJJIJIIJI(templateModel.getTemplate_id()));
        C1876110yoQ c1876110yoQ = LJ.get(templateModel.getTemplate_id());
        if (c1876110yoQ != null && (c1876070yoM = c1876110yoQ.LIZIZ) != null) {
            c1876070yoM.LJIIJJI(target, templateModel, npDynamicSlotInfo, true);
        }
    }

    @Override // X.InterfaceC1876150yoU
    public final void LJFF(long j, GenericTemplate genericTemplate, boolean z) {
        C1876110yoQ c1876110yoQ;
        C1876070yoM c1876070yoM;
        Intrinsics.checkNotNullParameter(genericTemplate, "genericTemplate");
        C1098190eZi c1098190eZi = C1098190eZi.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("cancelPreProcessGenericTemplate prepare  ");
        sb.append(C1876170yoW.LIZ(genericTemplate));
        ToolsLogUtil.i(c1098190eZi, StringBuilderCache.release(sb));
        LJIILL(genericTemplate);
        CKGenericTemplateModel genericTemplateModel = genericTemplate.getGenericTemplateModel();
        if (genericTemplateModel != null && (c1876110yoQ = LJ.get(genericTemplateModel.getTemplate_id())) != null && (c1876070yoM = c1876110yoQ.LIZIZ) != null) {
            NPGenericTemplateService nPGenericTemplateService = c1876070yoM.LIZ;
            if (nPGenericTemplateService == null) {
                Intrinsics.throwUninitializedPropertyAccessException("templateService");
                nPGenericTemplateService = null;
            }
            nPGenericTemplateService.cancelTask(j, z);
        }
    }

    public final void LJIL(List materials, C1875260yn3 c1875260yn3, C1875200ymx callback) {
        C1876070yoM c1876070yoM;
        Intrinsics.checkNotNullParameter(materials, "materials");
        Intrinsics.checkNotNullParameter(callback, "callback");
        C1098190eZi c1098190eZi = C1098190eZi.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GenericTemplate, fetchDefaultEffectList: requestModel = ");
        sb.append(c1875260yn3);
        ToolsLogUtil.i(c1098190eZi, StringBuilderCache.release(sb));
        LJJIJL();
        Context applicationContext = C2268221DjV.LIZIZ().getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        LJJIJIIJIL(applicationContext);
        LJIILL((GenericTemplate) LIZJ.getValue());
        C1876110yoQ c1876110yoQ = LJ.get(LIZIZ);
        if (c1876110yoQ != null && (c1876070yoM = c1876110yoQ.LIZIZ) != null) {
            c1876070yoM.LIZLLL(materials, c1875260yn3, callback);
        }
    }

    public final InterfaceC1875160ymt LJJ(List<? extends Asset> materials, C1875260yn3 requestModel, InterfaceC1875220ymz callback) {
        C1876070yoM c1876070yoM;
        Intrinsics.checkNotNullParameter(materials, "materials");
        Intrinsics.checkNotNullParameter(requestModel, "requestModel");
        Intrinsics.checkNotNullParameter(callback, "callback");
        C1098190eZi c1098190eZi = C1098190eZi.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GenericTemplate, fetchRecommendList: material size = ");
        sb.append(materials.size());
        sb.append(", netRecommendConfig=");
        sb.append(requestModel.LIZIZ);
        sb.append(", featureExtractorConfig=");
        sb.append(requestModel.LIZ);
        ToolsLogUtil.i(c1098190eZi, StringBuilderCache.release(sb));
        LJJIJL();
        Context applicationContext = C2268221DjV.LIZIZ().getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        LJJIJIIJIL(applicationContext);
        LJIILL((GenericTemplate) LIZJ.getValue());
        C1876110yoQ c1876110yoQ = LJ.get(LIZIZ);
        if (c1876110yoQ != null && (c1876070yoM = c1876110yoQ.LIZIZ) != null) {
            return c1876070yoM.LJFF(materials, requestModel, callback);
        }
        return null;
    }

    public final void LJJIFFI(List<MaterialFeatureBean> materialFeatureList, C1875260yn3 requestModel, InterfaceC1875210ymy callback) {
        C1876070yoM c1876070yoM;
        Intrinsics.checkNotNullParameter(materialFeatureList, "materialFeatureList");
        Intrinsics.checkNotNullParameter(requestModel, "requestModel");
        Intrinsics.checkNotNullParameter(callback, "callback");
        ToolsLogUtil.i(C1098190eZi.LIZIZ, "GenericTemplate, fetchRecommendList WithFeature beanList");
        LJJIJL();
        Context applicationContext = C2268221DjV.LIZIZ().getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        LJJIJIIJIL(applicationContext);
        LJIILL((GenericTemplate) LIZJ.getValue());
        C1876110yoQ c1876110yoQ = LJ.get(LIZIZ);
        if (c1876110yoQ != null && (c1876070yoM = c1876110yoQ.LIZIZ) != null) {
            c1876070yoM.LJII().LIZIZ(materialFeatureList, requestModel, callback);
        }
    }

    public final void LJJII(CKGenericTemplateIdRequest requestModel, HashMap<String, Object> map, IEffectPlatformBaseListener<CKGenericTemplateList> listener) {
        Intrinsics.checkNotNullParameter(requestModel, "requestModel");
        Intrinsics.checkNotNullParameter(listener, "listener");
        C1098190eZi c1098190eZi = C1098190eZi.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("start fetchGenericTemplateByIds for checkGenericTemplateValid: ");
        sb.append(requestModel);
        ToolsLogUtil.i(c1098190eZi, StringBuilderCache.release(sb));
        LJJIJL();
        try {
            CKResource.LJIIIIZZ.fetchGenericTemplateByIds(requestModel, map, listener);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.ga.ed.eff.ut.app15", "fetchTemplateByIds", "java/lang/Exception", ProfileManager.VERSION);
            C1098190eZi c1098190eZi2 = C1098190eZi.LIZIZ;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("exception : fetchGenericTemplateByIds for checkGenericTemplateValid: templateId = ");
            sb2.append(requestModel.getTemplate_ids());
            ToolsLogUtil.i(c1098190eZi2, StringBuilderCache.release(sb2));
            listener.onFail(null, new ExceptionResult(e));
        }
        ToolsLogUtil.i(C1098190eZi.LIZIZ, "end fetchGenericTemplateByIds for checkGenericTemplateValid: templateId = " + requestModel.getTemplate_ids());
    }

    public final ArrayList<NPDynamicSlotInfo> LJJIIJZLJL(NPApplyTarget target, GenericTemplate genericTemplate, boolean z) {
        C1876110yoQ c1876110yoQ;
        C1876070yoM c1876070yoM;
        Intrinsics.checkNotNullParameter(target, "target");
        Intrinsics.checkNotNullParameter(genericTemplate, "genericTemplate");
        C1098190eZi c1098190eZi = C1098190eZi.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getMutableSlotInfos: genericTemplate: ");
        sb.append(C1876170yoW.LIZ(genericTemplate));
        ToolsLogUtil.i(c1098190eZi, StringBuilderCache.release(sb));
        LJJIJL();
        LJIILL(genericTemplate);
        CKGenericTemplateModel genericTemplateModel = genericTemplate.getGenericTemplateModel();
        if (genericTemplateModel != null && (c1876110yoQ = LJ.get(genericTemplateModel.getTemplate_id())) != null && (c1876070yoM = c1876110yoQ.LIZIZ) != null) {
            return c1876070yoM.LJI(target, genericTemplateModel, z);
        }
        return null;
    }

    public final ArrayList<TrackChangeInfo> LJJIZ(GenericTemplate genericTemplate, GenericTemplate genericTemplate2, NPApplyTarget toTarget) {
        String strLIZ;
        CKGenericTemplateModel genericTemplateModel;
        String template_id;
        long type;
        C1876070yoM c1876070yoM;
        Intrinsics.checkNotNullParameter(toTarget, "toTarget");
        C1098190eZi c1098190eZi = C1098190eZi.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("removeGenericTemplateWithPreprocess: ");
        ArrayList<TrackChangeInfo> arrayListRemoveGenericTemplateWithPreprocess = null;
        NPGenericTemplateService nPGenericTemplateService = null;
        arrayListRemoveGenericTemplateWithPreprocess = null;
        arrayListRemoveGenericTemplateWithPreprocess = null;
        arrayListRemoveGenericTemplateWithPreprocess = null;
        arrayListRemoveGenericTemplateWithPreprocess = null;
        if (genericTemplate != null) {
            strLIZ = C1876170yoW.LIZ(genericTemplate);
        } else {
            strLIZ = null;
        }
        sb.append(strLIZ);
        ToolsLogUtil.i(c1098190eZi, StringBuilderCache.release(sb));
        if (genericTemplate != null && (genericTemplateModel = genericTemplate.getGenericTemplateModel()) != null && (template_id = genericTemplateModel.getTemplate_id()) != null) {
            C1876110yoQ c1876110yoQ = LJ.get(template_id);
            if (c1876110yoQ != null && (c1876070yoM = c1876110yoQ.LIZIZ) != null) {
                NPGenericTemplateService nPGenericTemplateService2 = c1876070yoM.LIZ;
                if (nPGenericTemplateService2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("templateService");
                } else {
                    nPGenericTemplateService = nPGenericTemplateService2;
                }
                arrayListRemoveGenericTemplateWithPreprocess = nPGenericTemplateService.removeGenericTemplateWithPreprocess(template_id, toTarget);
                Intrinsics.checkNotNullExpressionValue(arrayListRemoveGenericTemplateWithPreprocess, "templateService.removeGe…ocess(templateID, target)");
            }
            if (genericTemplate2 != null) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                CKGenericTemplateModel genericTemplateModel2 = genericTemplate.getGenericTemplateModel();
                if (genericTemplateModel2 != null) {
                    type = genericTemplateModel2.getType();
                } else {
                    type = 0;
                }
                EditSlideGenericPerfMonitor.LJIIZILJ(genericTemplate2, jCurrentTimeMillis, template_id, Long.valueOf(type));
            }
            if (ToolsPresetApplyTemplateNleTrackOptimize.LIZ()) {
                toTarget.getDraft().LJJLL(LJIIIZ);
            }
        }
        return arrayListRemoveGenericTemplateWithPreprocess;
    }

    public final boolean LJJJIL(NPFollowShootParam npFollowShootParam, NPDynamicSlotInfo dynamicSlotInfo, CKGenericTemplateModel cKGenericTemplateModel) {
        String template_id;
        Intrinsics.checkNotNullParameter(npFollowShootParam, "npFollowShootParam");
        Intrinsics.checkNotNullParameter(dynamicSlotInfo, "dynamicSlotInfo");
        ToolsLogUtil.i(C1098190eZi.LIZIZ, "GenericTemplate, fetchRecommendList WithFeature json");
        LJJIJL();
        Context applicationContext = C2268221DjV.LIZIZ().getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        LJJIJIIJIL(applicationContext);
        LJIILL(new GenericTemplate(cKGenericTemplateModel));
        ConcurrentHashMap<String, C1876110yoQ> concurrentHashMap = LJ;
        if (cKGenericTemplateModel != null) {
            template_id = cKGenericTemplateModel.getTemplate_id();
        } else {
            template_id = null;
        }
        C1876110yoQ c1876110yoQ = concurrentHashMap.get(template_id);
        if (c1876110yoQ != null && c1876110yoQ.LIZIZ != null) {
            return NPFeatureInfoUtil.updateFollowShootParamWithFeatureInfo(npFollowShootParam, dynamicSlotInfo);
        }
        return false;
    }

    public final long LJJJJ(CKGenericTemplateModel templateModel, NPApplyTarget target, NPPreprocessParams preprocessParams) {
        C1876070yoM c1876070yoM;
        Intrinsics.checkNotNullParameter(templateModel, "templateModel");
        Intrinsics.checkNotNullParameter(target, "target");
        Intrinsics.checkNotNullParameter(preprocessParams, "preprocessParams");
        C1098190eZi c1098190eZi = C1098190eZi.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateMusicBeat: templateId = ");
        sb.append(templateModel.getTemplate_id());
        ToolsLogUtil.i(c1098190eZi, StringBuilderCache.release(sb));
        C1876110yoQ c1876110yoQ = LJ.get(templateModel.getTemplate_id());
        if (c1876110yoQ != null && (c1876070yoM = c1876110yoQ.LIZIZ) != null) {
            NPGenericTemplateInfo nPGenericTemplateInfoLIZLLL = C1879550yty.LIZLLL(templateModel);
            NPGenericTemplateService nPGenericTemplateService = c1876070yoM.LIZ;
            if (nPGenericTemplateService == null) {
                Intrinsics.throwUninitializedPropertyAccessException("templateService");
                nPGenericTemplateService = null;
            }
            return nPGenericTemplateService.updateMusicBeats(nPGenericTemplateInfoLIZLLL, target, preprocessParams);
        }
        return -1L;
    }

    @Override // X.InterfaceC1876150yoU
    public final void LJIIIIZZ(GenericTemplate genericTemplate, ResourcePriorityStrategy strategy, NPGenericTemplatePresetProcessCallback callback) {
        Object objCreateFailure;
        C1876110yoQ c1876110yoQ;
        C1876070yoM c1876070yoM;
        Intrinsics.checkNotNullParameter(genericTemplate, "genericTemplate");
        Intrinsics.checkNotNullParameter(strategy, "strategy");
        Intrinsics.checkNotNullParameter(callback, "callback");
        C1098190eZi c1098190eZi = C1098190eZi.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("fetchGenericTemplate: genericTemplate: ");
        sb.append(C1876170yoW.LIZ(genericTemplate));
        ToolsLogUtil.i(c1098190eZi, StringBuilderCache.release(sb));
        LJJIJL();
        try {
            GenericTemplateMusicFetcher genericTemplateMusicFetcher = GenericTemplateMusicFetcher.LIZ;
            CKGenericTemplateModel genericTemplateModel = genericTemplate.getGenericTemplateModel();
            genericTemplateMusicFetcher.getClass();
            GenericTemplateMusicFetcher.LIZIZ(genericTemplateModel);
            CKGenericTemplateModel genericTemplateModel2 = genericTemplate.getGenericTemplateModel();
            if (genericTemplateModel2 != null && (c1876110yoQ = LJ.get(genericTemplateModel2.getTemplate_id())) != null && (c1876070yoM = c1876110yoQ.LIZIZ) != null) {
                c1876070yoM.LJ(genericTemplateModel2, strategy, callback);
                objCreateFailure = Unit.INSTANCE;
            } else {
                objCreateFailure = null;
            }
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.ga.ed.eff.ut.app15", "fetgen2tem", "java/lang/Throwable", ProfileManager.VERSION);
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
    /* JADX WARN: Removed duplicated region for block: B:32:0x007b  */
    @Override // X.InterfaceC1876150yoU
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.ArrayList<com.bytedance.creationkit.jni.TrackChangeInfo> LJIIJ(com.ss.android.ugc.aweme.sticker.template.GenericTemplate r8, com.ss.android.ugc.aweme.sticker.template.GenericTemplate r9, com.bytedance.creationkit.jni.NPApplyTarget r10) {
        /*
            r7 = this;
            java.lang.String r0 = "toTarget"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
            X.0eZi r2 = X.C1098190eZi.LIZIZ
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "removeGenericTemplate: "
            r1.append(r0)
            r5 = 0
            if (r8 == 0) goto L8e
            java.lang.String r0 = X.C1876170yoW.LIZ(r8)
        L17:
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil.i(r2, r0)
            if (r8 == 0) goto L8a
            com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateModel r0 = r8.getGenericTemplateModel()
            if (r0 == 0) goto L8a
            java.lang.String r6 = r0.getTemplate_id()
        L2d:
            java.util.concurrent.ConcurrentHashMap<java.lang.String, X.0yoQ> r0 = com.ss.android.ugc.gamora.editor.effectsticker.utils.AppGenericTemplateService.LJ
            java.lang.Object r0 = r0.get(r6)
            X.0yoQ r0 = (X.C1876110yoQ) r0
            if (r0 == 0) goto L58
            X.0yoM r2 = r0.LIZIZ
            if (r2 == 0) goto L58
            com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateModel r0 = r8.getGenericTemplateModel()
            if (r0 == 0) goto L88
            java.lang.String r1 = r0.getTemplate_id()
        L45:
            com.bytedance.creationkit.jni.NPGenericTemplateService r0 = r2.LIZ
            if (r0 != 0) goto L4f
            java.lang.String r0 = "templateService"
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r0)
            r0 = r5
        L4f:
            java.util.ArrayList r5 = r0.removeGenericTemplate(r1, r10)
            java.lang.String r0 = "templateService.removeGe…ate(presetID, fromTarget)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r5, r0)
        L58:
            if (r9 == 0) goto L75
            long r1 = java.lang.System.currentTimeMillis()
            if (r6 != 0) goto L62
            java.lang.String r6 = ""
        L62:
            if (r8 == 0) goto L85
            com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateModel r0 = r8.getGenericTemplateModel()
            if (r0 == 0) goto L85
            long r3 = r0.getType()
        L6e:
            java.lang.Long r0 = java.lang.Long.valueOf(r3)
            com.ss.android.ugc.gamora.editor.effectsticker.mob.EditSlideGenericPerfMonitor.LJIIZILJ(r9, r1, r6, r0)
        L75:
            boolean r0 = com.ss.android.ugc.gamora.editor.effectsticker.ab.ToolsPresetApplyTemplateNleTrackOptimize.LIZ()
            if (r0 == 0) goto L84
            com.bytedance.ies.nle.editor_jni.NLEModel r1 = r10.getDraft()
            com.bytedance.ies.nle.editor_jni.NLETrackDurationType r0 = com.ss.android.ugc.gamora.editor.effectsticker.utils.AppGenericTemplateService.LJIIIZ
            r1.LJJLL(r0)
        L84:
            return r5
        L85:
            r3 = 0
            goto L6e
        L88:
            r1 = r5
            goto L45
        L8a:
            r6 = r5
            if (r8 == 0) goto L58
            goto L2d
        L8e:
            r0 = r5
            goto L17
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.gamora.editor.effectsticker.utils.AppGenericTemplateService.LJIIJ(com.ss.android.ugc.aweme.sticker.template.GenericTemplate, com.ss.android.ugc.aweme.sticker.template.GenericTemplate, com.bytedance.creationkit.jni.NPApplyTarget):java.util.ArrayList");
    }

    public final void LJJI(String featureJson, C1875260yn3 requestModel, final InterfaceC1875210ymy callback) {
        C1876070yoM c1876070yoM;
        Intrinsics.checkNotNullParameter(featureJson, "featureJson");
        Intrinsics.checkNotNullParameter(requestModel, "requestModel");
        Intrinsics.checkNotNullParameter(callback, "callback");
        ToolsLogUtil.i(C1098190eZi.LIZIZ, "GenericTemplate, fetchRecommendList WithFeature json");
        LJJIJL();
        Context applicationContext = C2268221DjV.LIZIZ().getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        LJJIJIIJIL(applicationContext);
        LJIILL((GenericTemplate) LIZJ.getValue());
        C1876110yoQ c1876110yoQ = LJ.get(LIZIZ);
        if (c1876110yoQ != null && (c1876070yoM = c1876110yoQ.LIZIZ) != null) {
            NetRecommend netRecommend = new NetRecommend(c1876070yoM.LJII().LIZ, requestModel);
            String strNLETemplateModel_getSupportFeatureList = NLETemplateJNI.NLETemplateModel_getSupportFeatureList();
            Intrinsics.checkNotNullExpressionValue(strNLETemplateModel_getSupportFeatureList, "getSupportFeatureList()");
            C1875270yn4 c1875270yn4 = netRecommend.LIZIZ.LIZIZ;
            String str = c1875270yn4.LIZIZ;
            String str2 = c1875270yn4.LIZJ;
            String str3 = c1875270yn4.LIZ;
            String str4 = c1875270yn4.LIZLLL;
            if (str4 == null) {
                str4 = "";
            }
            String str5 = (String) netRecommend.LIZJ.getValue();
            Intrinsics.checkNotNull(str5);
            CKResource.LJIIIIZZ.fetchGenericRecommendTemplateList(new CKGenericTemplateRecommendRequest(strNLETemplateModel_getSupportFeatureList, featureJson, str, str2, str3, str4, str5, false, null, 384, null), new HashMap<>(netRecommend.LIZIZ.LIZIZ.LJFF), new IEffectPlatformBaseListener<CKGenericTemplateRecommendData>() { // from class: X.0yn6
                @Override // com.ss.ugc.effectplatform.listener.IEffectPlatformBaseListener
                public final void onSuccess(CKGenericTemplateRecommendData cKGenericTemplateRecommendData) {
                    CKGenericTemplateRecommendData response = cKGenericTemplateRecommendData;
                    Intrinsics.checkNotNullParameter(response, "response");
                    C1874860ymP.LIZJ("net_recommend_creator ", "fetch Recommend Template List onSuccess");
                    callback.LIZ(response);
                }

                @Override // com.ss.ugc.effectplatform.listener.IEffectPlatformBaseListener
                public final void onFail(CKGenericTemplateRecommendData cKGenericTemplateRecommendData, ExceptionResult exception) {
                    Intrinsics.checkNotNullParameter(exception, "exception");
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("fetch Recommend Template List onFail, failedResult = ");
                    sb.append(cKGenericTemplateRecommendData);
                    sb.append(", exception = ");
                    sb.append(exception);
                    C1874860ymP.LIZIZ("net_recommend_creator ", StringBuilderCache.release(sb));
                    InterfaceC1875210ymy interfaceC1875210ymy = callback;
                    int i = exception.LIZ;
                    StringBuilder sb2 = StringBuilderCache.get();
                    String str6 = exception.LIZIZ;
                    String str7 = "";
                    if (str6 == null) {
                        str6 = "";
                    }
                    sb2.append(str6);
                    sb2.append('_');
                    String str8 = exception.LIZJ;
                    if (str8 != null) {
                        str7 = str8;
                    }
                    sb2.append(str7);
                    interfaceC1875210ymy.onError(i, StringBuilderCache.release(sb2));
                }
            });
        }
    }

    public final void LJJJJIZL(NPApplyTarget toTarget, GenericTemplate genericTemplate, NPDynamicSlotInfo npDynamicSlotInfo) {
        String template_id;
        C1876110yoQ c1876110yoQ;
        C1876070yoM c1876070yoM;
        Intrinsics.checkNotNullParameter(toTarget, "toTarget");
        Intrinsics.checkNotNullParameter(genericTemplate, "genericTemplate");
        Intrinsics.checkNotNullParameter(npDynamicSlotInfo, "npDynamicSlotInfo");
        C1098190eZi c1098190eZi = C1098190eZi.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateMutableSlotInfo: genericTemplate: ");
        sb.append(C1876170yoW.LIZ(genericTemplate));
        ToolsLogUtil.i(c1098190eZi, StringBuilderCache.release(sb));
        LJJIJL();
        LJIILL(genericTemplate);
        CKGenericTemplateModel genericTemplateModel = genericTemplate.getGenericTemplateModel();
        Object objCreateFailure = null;
        if (genericTemplateModel != null) {
            template_id = genericTemplateModel.getTemplate_id();
        } else {
            template_id = null;
        }
        toTarget.setAlign_mode(LJJIJIIJI(template_id));
        try {
            CKGenericTemplateModel genericTemplateModel2 = genericTemplate.getGenericTemplateModel();
            if (genericTemplateModel2 != null && (c1876110yoQ = LJ.get(genericTemplateModel2.getTemplate_id())) != null && (c1876070yoM = c1876110yoQ.LIZIZ) != null) {
                int i = C1876070yoM.LIZLLL;
                c1876070yoM.LJIIJJI(toTarget, genericTemplateModel2, npDynamicSlotInfo, true);
                objCreateFailure = Unit.INSTANCE;
            }
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.ga.ed.eff.ut.app15", "umut1sloi", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            C1098190eZi c1098190eZi2 = C1098190eZi.LIZIZ;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("updateMutableSlotInfo throw exception: e = ");
            sb2.append(thM1869exceptionOrNullimpl);
            sb2.append(",  genericTemplate: ");
            sb2.append(genericTemplate);
            ToolsLogUtil.e(c1098190eZi2, StringBuilderCache.release(sb2));
        }
    }

    public final boolean LJJIJLIJ(GenericTemplate genericTemplate, NPApplyTarget nPApplyTarget, String preProcessPath, ArrayList<NPFollowShootParam> arrayList) {
        C1876110yoQ c1876110yoQ;
        C1876070yoM c1876070yoM;
        Intrinsics.checkNotNullParameter(genericTemplate, "genericTemplate");
        Intrinsics.checkNotNullParameter(preProcessPath, "preProcessPath");
        LJJIJL();
        LJIILL(genericTemplate);
        CKGenericTemplateModel genericTemplateModel = genericTemplate.getGenericTemplateModel();
        if (genericTemplateModel != null && (c1876110yoQ = LJ.get(genericTemplateModel.getTemplate_id())) != null && (c1876070yoM = c1876110yoQ.LIZIZ) != null) {
            return c1876070yoM.LJIIIZ(genericTemplateModel, nPApplyTarget, arrayList, preProcessPath);
        }
        return false;
    }

    @Override // X.InterfaceC1876150yoU
    public final long LIZJ(GenericTemplate genericTemplate, ArrayList arrayList, ArrayList arrayList2, NPGenericTemplatePreprocessMaterialCallback nPGenericTemplatePreprocessMaterialCallback) {
        C1876110yoQ c1876110yoQ;
        C1876070yoM c1876070yoM;
        Intrinsics.checkNotNullParameter(genericTemplate, "genericTemplate");
        C1098190eZi c1098190eZi = C1098190eZi.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("preprocessGenericTemplate for prepare  ");
        sb.append(C1876170yoW.LIZ(genericTemplate));
        ToolsLogUtil.i(c1098190eZi, StringBuilderCache.release(sb));
        LJIILL(genericTemplate);
        CKGenericTemplateModel genericTemplateModel = genericTemplate.getGenericTemplateModel();
        if (genericTemplateModel != null && (c1876110yoQ = LJ.get(genericTemplateModel.getTemplate_id())) != null && (c1876070yoM = c1876110yoQ.LIZIZ) != null) {
            return c1876070yoM.LJIIJ(genericTemplateModel, arrayList, arrayList2, nPGenericTemplatePreprocessMaterialCallback);
        }
        return -1L;
    }

    @Override // X.InterfaceC1876150yoU
    public final void LIZ(GenericTemplate genericTemplate, NPApplyTarget toTarget, NPGenericTemplateApplyCallback callback, ArrayList arrayList) {
        String template_id;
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
        LJIILL(genericTemplate);
        if (ToolsPresetApplyTemplateNleTrackOptimize.LIZ()) {
            NLETrackDurationType nLETrackDurationTypeLJJLIIIIJ = toTarget.getDraft().LJJLIIIIJ();
            Intrinsics.checkNotNullExpressionValue(nLETrackDurationTypeLJJLIIIIJ, "getSequenceDurationType(...)");
            LJIIIZ = nLETrackDurationTypeLJJLIIIIJ;
            toTarget.getDraft().LJJLL(NLETrackDurationType.NLEDurationType_FollowMax);
        }
        CKGenericTemplateModel genericTemplateModel = genericTemplate.getGenericTemplateModel();
        if (genericTemplateModel != null) {
            template_id = genericTemplateModel.getTemplate_id();
        } else {
            template_id = null;
        }
        toTarget.setAlign_mode(LJJIJIIJI(template_id));
        CKGenericTemplateModel genericTemplateModel2 = genericTemplate.getGenericTemplateModel();
        if (genericTemplateModel2 != null) {
            EditSlideGenericPerfMonitor.LJIILJJIL(genericTemplate, System.currentTimeMillis());
            GenericTemplateMusicFetcher genericTemplateMusicFetcher = GenericTemplateMusicFetcher.LIZ;
            CKGenericTemplateModel genericTemplateModel3 = genericTemplate.getGenericTemplateModel();
            genericTemplateMusicFetcher.getClass();
            GenericTemplateMusicFetcher.LIZIZ(genericTemplateModel3);
            C1876110yoQ c1876110yoQ = LJ.get(genericTemplateModel2.getTemplate_id());
            if (c1876110yoQ != null && (c1876070yoM = c1876110yoQ.LIZIZ) != null) {
                C1876070yoM.LIZ(c1876070yoM, genericTemplateModel2, toTarget, arrayList, callback);
            }
        }
    }

    @Override // X.InterfaceC1876150yoU
    public final long LJIILIIL(GenericTemplate genericTemplate, NPApplyTarget toTarget, NPGenericTemplateApplyCallback nPGenericTemplateApplyCallback, NPPreprocessParams preprocessParams, ArrayList<NPFollowShootParam> arrayList) {
        String template_id;
        C1876070yoM c1876070yoM;
        Intrinsics.checkNotNullParameter(genericTemplate, "genericTemplate");
        Intrinsics.checkNotNullParameter(toTarget, "toTarget");
        Intrinsics.checkNotNullParameter(preprocessParams, "preprocessParams");
        C1098190eZi c1098190eZi = C1098190eZi.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("applyGenericTemplateWithPreprocess: ");
        sb.append(C1876170yoW.LIZ(genericTemplate));
        sb.append(", ");
        sb.append(toTarget);
        sb.append(", needPreprocess: ");
        sb.append(preprocessParams.getNeedPreprocess());
        sb.append(' ');
        sb.append(preprocessParams.getPreprocessPath());
        ToolsLogUtil.i(c1098190eZi, StringBuilderCache.release(sb));
        LJIILL(genericTemplate);
        if (ToolsPresetApplyTemplateNleTrackOptimize.LIZ()) {
            NLETrackDurationType nLETrackDurationTypeLJJLIIIIJ = toTarget.getDraft().LJJLIIIIJ();
            Intrinsics.checkNotNullExpressionValue(nLETrackDurationTypeLJJLIIIIJ, "getSequenceDurationType(...)");
            LJIIIZ = nLETrackDurationTypeLJJLIIIIJ;
            toTarget.getDraft().LJJLL(NLETrackDurationType.NLEDurationType_FollowMax);
        }
        CKGenericTemplateModel genericTemplateModel = genericTemplate.getGenericTemplateModel();
        if (genericTemplateModel != null) {
            template_id = genericTemplateModel.getTemplate_id();
        } else {
            template_id = null;
        }
        toTarget.setAlign_mode(LJJIJIIJI(template_id));
        CKGenericTemplateModel genericTemplateModel2 = genericTemplate.getGenericTemplateModel();
        if (genericTemplateModel2 != null) {
            EditSlideGenericPerfMonitor.LJIILJJIL(genericTemplate, System.currentTimeMillis());
            C1876110yoQ c1876110yoQ = LJ.get(genericTemplateModel2.getTemplate_id());
            if (c1876110yoQ != null && (c1876070yoM = c1876110yoQ.LIZIZ) != null) {
                return c1876070yoM.LIZIZ(genericTemplateModel2, toTarget, nPGenericTemplateApplyCallback, preprocessParams, arrayList);
            }
            return -1L;
        }
        return -1L;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC1876150yoU
    public final Long LJII(NPApplyTarget target, CKGenericTemplateModel templateModel, ArrayList arrayList, NPPreprocessParams nPPreprocessParams, boolean z, boolean z2) {
        C1876070yoM c1876070yoM;
        ArrayList arrayList2 = arrayList;
        Intrinsics.checkNotNullParameter(target, "target");
        Intrinsics.checkNotNullParameter(templateModel, "templateModel");
        target.setAlign_mode(LJJIJIIJI(templateModel.getTemplate_id()));
        C1876110yoQ c1876110yoQ = LJ.get(templateModel.getTemplate_id());
        if (c1876110yoQ == null || (c1876070yoM = c1876110yoQ.LIZIZ) == null) {
            return null;
        }
        NPGenericTemplateInfo nPGenericTemplateInfoLIZLLL = C1879550yty.LIZLLL(templateModel);
        if (arrayList2 == null) {
            arrayList2 = new ArrayList();
        }
        NPGenericTemplateService nPGenericTemplateService = c1876070yoM.LIZ;
        NPGenericTemplateService nPGenericTemplateService2 = nPGenericTemplateService;
        if (nPGenericTemplateService == null) {
            Intrinsics.throwUninitializedPropertyAccessException("templateService");
            nPGenericTemplateService2 = 0;
        }
        return Long.valueOf(nPGenericTemplateService2.updateMutableSlotInfoWithPreProcess(target, nPGenericTemplateInfoLIZLLL, (ArrayList<NPDynamicSlotInfo>) arrayList2, nPPreprocessParams, z, z2));
    }
}
