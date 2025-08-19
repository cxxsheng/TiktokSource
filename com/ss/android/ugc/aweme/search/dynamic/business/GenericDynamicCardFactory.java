package com.ss.android.ugc.aweme.search.dynamic.business;

import X.C179100fi;
import X.C889660YoT;
import X.C889670YoU;
import X.C892310Ysk;
import X.C893390YuU;
import X.C893400YuV;
import X.C893560Yul;
import X.C893570Yum;
import X.C893960YvP;
import X.C894500YwH;
import X.C894930Ywy;
import X.C895410Yxk;
import X.C895420Yxl;
import X.InterfaceC890160YpH;
import android.net.Uri;
import android.util.LruCache;
import android.view.View;
import com.bytedance.android.anniex.api.AnnieXApi;
import com.bytedance.android.anniex.api.AnnieXLynxModelBuilder;
import com.bytedance.android.anniex.assemble.AnnieX;
import com.bytedance.android.anniex.model.AnnieXLynxModel;
import com.bytedance.android.anniex.model.AnnieXLynxModelKt;
import com.bytedance.android.anniex.model.LynxViewBuilderParams;
import com.bytedance.android.anniex.model.LynxViewBuilderParamsKt;
import com.bytedance.android.anniex.ui.AnnieXLynxView;
import com.bytedance.crash.Ensure;
import com.bytedance.memoryx.StringBuilderCache;
import com.lynx.tasm.TemplateBundle;
import com.lynx.tasm.TemplateData;
import com.lynx.tasm.ThreadStrategyForRendering;
import com.lynx.tasm.base.TraceEvent;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.search.dynamic.base.model.DynamicCardData;
import com.ss.android.ugc.aweme.search.dynamic.core.DynamicCardContext;
import com.ss.android.ugc.aweme.search.dynamic.core.DynamicDocument;
import com.ss.android.ugc.aweme.search.dynamic.core.ability.ISearchDynamicAbility;
import com.ss.android.ugc.aweme.search.model.SearchDynamicPatch;
import com.ss.android.ugc.aweme.search.utils.DynamicTool;
import com.ss.android.ugc.aweme.search.utils.SearchDynamicTools;
import com.ss.android.ugc.aweme.search.utils.SearchTool;
import com.ss.android.ugc.aweme.utils.DynamicOptAB;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS494S0200000_21;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public class GenericDynamicCardFactory implements InterfaceC890160YpH {
    public final DynamicDocument LIZ;
    public final C893390YuU LIZIZ;
    public final AnnieXLynxModelBuilder LIZJ;
    public final LruCache<Integer, AnnieXLynxModel> LIZLLL;
    public final Lazy LJ;

    @Override // X.InterfaceC890160YpH
    public final C893560Yul LIZ() {
        if (DynamicTool.LIZIZ()) {
            TraceEvent.beginSection(0L, "CardSupplierFactory:createDynamicCard");
        }
        try {
            return new C893560Yul(LIZLLL());
        } finally {
            if (DynamicTool.LIZIZ()) {
                TraceEvent.endSection(0L, "CardSupplierFactory:createDynamicCard");
            }
        }
    }

    @Override // X.InterfaceC890160YpH
    public final DynamicCardContext LIZLLL() {
        if (!this.LIZIZ.LJIIIIZZ) {
            AnnieX.INSTANCE.ensureLynxInitialized(this.LIZ.a);
        }
        if (DynamicTool.LIZIZ()) {
            TraceEvent.beginSection(0L, "CardSupplierFactory:createCardContext");
        }
        try {
            DynamicDocument dynamicDocument = this.LIZ;
            DynamicCardContext dynamicCardContext = new DynamicCardContext(dynamicDocument, dynamicDocument.a, this.LIZIZ.LIZIZ, false);
            Map<String, ISearchDynamicAbility.IFactory> map = C893400YuV.LIZ;
            C893390YuU c893390YuU = this.LIZIZ;
            C893400YuV.LIZ(c893390YuU.LJFF, c893390YuU.LJI, dynamicCardContext.f12103m);
            C892310Ysk.LIZJ(dynamicCardContext, Boolean.valueOf(this.LIZIZ.LJIIZILJ));
            return dynamicCardContext;
        } finally {
            if (DynamicTool.LIZIZ()) {
                TraceEvent.endSection(0L, "CardSupplierFactory:createCardContext");
            }
        }
    }

    public String LJI(DynamicCardData cardData) {
        String schema;
        Intrinsics.checkNotNullParameter(cardData, "cardData");
        SearchDynamicPatch dynamicPatch = cardData.getDynamicPatch();
        if (dynamicPatch == null || (schema = dynamicPatch.getSchema()) == null) {
            return "";
        }
        return schema;
    }

    public final Uri LJIIJJI(DynamicCardData dynamicCardData) {
        if (DynamicTool.LIZIZ()) {
            TraceEvent.beginSection(0L, "CardSupplierFactory:resolveUri");
        }
        try {
            String strLJI = LJI(dynamicCardData);
            SearchDynamicTools searchDynamicTools = SearchDynamicTools.LIZ;
            C893390YuU c893390YuU = this.LIZ.c;
            return SearchDynamicTools.LIZ(searchDynamicTools, strLJI, c893390YuU.LIZIZ, false, c893390YuU.LJIILLIIL, 4);
        } finally {
            if (DynamicTool.LIZIZ()) {
                TraceEvent.endSection(0L, "CardSupplierFactory:resolveUri");
            }
        }
    }

    public GenericDynamicCardFactory(DynamicDocument document) {
        Intrinsics.checkNotNullParameter(document, "document");
        this.LIZ = document;
        this.LIZIZ = document.c;
        this.LIZJ = new AnnieXLynxModelBuilder("default_bid", MapsKt__MapsKt.emptyMap(), new LynxViewBuilderParams(false, ThreadStrategyForRendering.ALL_ON_UI, null, null, 0, 0, 1.0f, false, false, null, true, -1, -1, CollectionsKt__CollectionsKt.emptyList(), CollectionsKt__CollectionsKt.emptyList(), MapsKt__MapsKt.emptyMap(), null, false, true, false, false, null, false, 1.0f), false);
        this.LIZLLL = new LruCache<>(10);
        this.LJ = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 970));
    }

    @Override // X.InterfaceC890160YpH
    public final void LJ(List<C893960YvP> list) {
        String schema;
        SearchDynamicPatch dynamicPatch;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("prepareCardModel: size: ");
        sb.append(Integer.valueOf(((ArrayList) list).size()));
        StringBuilderCache.release(sb);
        if (!this.LIZIZ.LJIIIIZZ) {
            AnnieX.INSTANCE.ensureLynxInitialized(this.LIZ.a);
        }
        for (C893960YvP c893960YvP : list) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            LJIIIZ(c893960YvP, false);
            long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("prepareCardModel: timeCost: ");
            sb2.append(jCurrentTimeMillis2);
            sb2.append(" schema: ");
            DynamicCardData dynamicCardData = (DynamicCardData) C889670YoU.LIZ(c893960YvP);
            if (dynamicCardData != null && (dynamicPatch = dynamicCardData.getDynamicPatch()) != null) {
                schema = dynamicPatch.getSchema();
            } else {
                schema = null;
            }
            sb2.append(schema);
            sb2.append(' ');
            StringBuilderCache.release(sb2);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x00dd  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public com.bytedance.android.anniex.model.AnnieXLynxModel LJFF(X.C893960YvP r15) {
        /*
            Method dump skipped, instructions count: 254
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.search.dynamic.business.GenericDynamicCardFactory.LJFF(X.0YvP):com.bytedance.android.anniex.model.AnnieXLynxModel");
    }

    @Override // X.InterfaceC890160YpH
    public AnnieXLynxModel LIZJ(C893960YvP cardData) {
        TemplateData templateData;
        Boolean boolValueOf;
        TemplateData templateData2;
        Intrinsics.checkNotNullParameter(cardData, "cardData");
        if (!this.LIZIZ.LJIIIIZZ) {
            AnnieX.INSTANCE.ensureLynxInitialized(this.LIZ.a);
        }
        SearchDynamicPatch searchDynamicPatchLIZIZ = C889660YoT.LIZIZ(cardData);
        Intrinsics.checkNotNull(searchDynamicPatchLIZIZ);
        boolean z = C179100fi.LIZ;
        Boolean boolValueOf2 = null;
        if (z) {
            if (searchDynamicPatchLIZIZ.cardLynxModel != null && (searchDynamicPatchLIZIZ.cardLynxModel instanceof AnnieXLynxModel) && !searchDynamicPatchLIZIZ.used.get() && !searchDynamicPatchLIZIZ.isPatchUpdate()) {
                Object obj = searchDynamicPatchLIZIZ.cardLynxModel;
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.bytedance.android.anniex.model.AnnieXLynxModel");
                AnnieXLynxModel annieXLynxModel = (AnnieXLynxModel) obj;
                String rawData = searchDynamicPatchLIZIZ.getRawData();
                if (rawData != null && rawData.length() != 0 && (annieXLynxModel.getTemplateData() == null || ((templateData2 = annieXLynxModel.getTemplateData()) != null && !templateData2.checkIsLegalData()))) {
                    Exception exc = new Exception("templateData is illegal!!");
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("templateData legal: ");
                    TemplateData templateData3 = annieXLynxModel.getTemplateData();
                    if (templateData3 != null) {
                        boolValueOf = Boolean.valueOf(templateData3.checkIsLegalData());
                    } else {
                        boolValueOf = null;
                    }
                    sb.append(boolValueOf);
                    Ensure.ensureNotReachHereWithLogType("GenericCardFactory", exc, StringBuilderCache.release(sb));
                    SearchTool.LIZJ("templateData is illegal!!");
                } else {
                    searchDynamicPatchLIZIZ.used.set(true);
                    return annieXLynxModel;
                }
            }
            searchDynamicPatchLIZIZ.cardLynxModel = null;
        } else if (searchDynamicPatchLIZIZ.cardLynxModel != null && (searchDynamicPatchLIZIZ.cardLynxModel instanceof AnnieXLynxModel) && !searchDynamicPatchLIZIZ.isPatchUpdate()) {
            Object obj2 = searchDynamicPatchLIZIZ.cardLynxModel;
            Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type com.bytedance.android.anniex.model.AnnieXLynxModel");
            AnnieXLynxModel annieXLynxModel2 = (AnnieXLynxModel) obj2;
            String rawData2 = searchDynamicPatchLIZIZ.getRawData();
            if (rawData2 != null && rawData2.length() != 0 && (annieXLynxModel2.getTemplateData() == null || ((templateData = annieXLynxModel2.getTemplateData()) != null && !templateData.checkIsLegalData()))) {
                Exception exc2 = new Exception("templateData is illegal!!");
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("templateData legal: ");
                TemplateData templateData4 = annieXLynxModel2.getTemplateData();
                if (templateData4 != null) {
                    boolValueOf2 = Boolean.valueOf(templateData4.checkIsLegalData());
                }
                sb2.append(boolValueOf2);
                Ensure.ensureNotReachHereWithLogType("GenericCardFactory", exc2, StringBuilderCache.release(sb2));
                SearchTool.LIZJ("templateData is illegal!!");
            }
            return annieXLynxModel2;
        }
        searchDynamicPatchLIZIZ.cardLynxModel = null;
        System.currentTimeMillis();
        LJIIIZ(cardData, z);
        System.currentTimeMillis();
        if (searchDynamicPatchLIZIZ.cardLynxModel != null) {
            searchDynamicPatchLIZIZ.used.set(true);
            Object obj3 = searchDynamicPatchLIZIZ.cardLynxModel;
            Intrinsics.checkNotNull(obj3, "null cannot be cast to non-null type com.bytedance.android.anniex.model.AnnieXLynxModel");
            return (AnnieXLynxModel) obj3;
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("obtain card model is null, schema: ");
        sb3.append(searchDynamicPatchLIZIZ.getSchema());
        sb3.append(", rawData: ");
        sb3.append(searchDynamicPatchLIZIZ.getRawData());
        throw new IllegalArgumentException(StringBuilderCache.release(sb3));
    }

    public final void LJIIIZ(C893960YvP cardData, boolean z) {
        String str;
        String imprId;
        SearchDynamicPatch searchDynamicPatchLIZIZ = C889660YoT.LIZIZ(cardData);
        if (searchDynamicPatchLIZIZ != null) {
            if (searchDynamicPatchLIZIZ.geckoTemplateSource != null && (searchDynamicPatchLIZIZ.templateBundle == null || !searchDynamicPatchLIZIZ.templateBundle.isValid())) {
                int[] iArr = C895420Yxl.LIZ;
                Intrinsics.checkNotNullParameter(cardData, "cardData");
                if (DynamicTool.LIZIZ()) {
                    TraceEvent.beginSection(0L, "TemplateBundleManager:createTemplateBundle");
                }
                try {
                    DynamicCardData dynamicCardData = (DynamicCardData) C889670YoU.LIZ(cardData);
                    TemplateBundle templateBundle = null;
                    if (dynamicCardData != null && (str = dynamicCardData.geckoTemplateSource) != null) {
                        int iHashCode = str.hashCode();
                        C895410Yxk c895410Yxk = C895420Yxl.LIZIZ;
                        TemplateBundle templateBundle2 = c895410Yxk.get(Integer.valueOf(iHashCode));
                        if (templateBundle2 == null || !templateBundle2.isValid()) {
                            c895410Yxk.remove(Integer.valueOf(iHashCode));
                            byte[] bArrLIZ = C895420Yxl.LIZ(str);
                            if (bArrLIZ != null && bArrLIZ.length != 0) {
                                TemplateBundle templateBundleFromTemplate = TemplateBundle.fromTemplate(bArrLIZ);
                                if (templateBundleFromTemplate.isValid()) {
                                    c895410Yxk.put(Integer.valueOf(iHashCode), templateBundleFromTemplate);
                                    templateBundle = templateBundleFromTemplate;
                                } else {
                                    Pair[] pairArr = new Pair[3];
                                    pairArr[0] = TuplesKt.to("schema", dynamicCardData.getSchema());
                                    LogPbBean logPbBean = dynamicCardData.getLogPbBean();
                                    if (logPbBean != null) {
                                        imprId = logPbBean.getImprId();
                                    } else {
                                        imprId = null;
                                    }
                                    pairArr[1] = TuplesKt.to("searchId", imprId);
                                    pairArr[2] = TuplesKt.to("error", templateBundleFromTemplate.getErrorMessage());
                                    Ensure.ensureNotReachHere("templateBundle is invalid", (Map<String, String>) MapsKt__MapsKt.mapOf(pairArr));
                                }
                            }
                        } else {
                            templateBundle = templateBundle2;
                        }
                    }
                    searchDynamicPatchLIZIZ.templateBundle = templateBundle;
                } finally {
                    if (DynamicTool.LIZIZ()) {
                        TraceEvent.endSection(0L, "TemplateBundleManager:createTemplateBundle");
                    }
                }
            }
            if (searchDynamicPatchLIZIZ.cardLynxModel != null && !z) {
                return;
            }
            searchDynamicPatchLIZIZ.cardLynxModel = LJFF(cardData);
        }
    }

    @Override // X.InterfaceC890160YpH
    public AnnieXLynxView LIZIZ(DynamicCardContext cardContext, AnnieXLynxModel model) throws Throwable {
        long j;
        int iMakeMeasureSpec;
        ThreadStrategyForRendering threadStrategyForRendering;
        boolean z;
        boolean z2;
        AnnieXLynxView annieXLynxViewCreateLynxView;
        Intrinsics.checkNotNullParameter(cardContext, "cardContext");
        Intrinsics.checkNotNullParameter(model, "model");
        if (DynamicTool.LIZIZ()) {
            TraceEvent.beginSection(0L, "CardSupplierFactory:createLynxView");
        }
        try {
            int i = cardContext.h.LIZ;
            if (i > 0) {
                iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i, 1073741824);
            } else {
                iMakeMeasureSpec = 0;
            }
            if (cardContext.j.LIZLLL && iMakeMeasureSpec == 0) {
                iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(cardContext.a.getResources().getDisplayMetrics().widthPixels, 1073741824);
            }
            C893570Yum c893570Yum = cardContext.j;
            LynxViewBuilderParams uri = LynxViewBuilderParamsKt.parseUri(model.getLynxViewBuilderParams(), model.getOriginalUri());
            boolean z3 = c893570Yum.LJIILL;
            if (c893570Yum.LIZLLL) {
                threadStrategyForRendering = ThreadStrategyForRendering.MULTI_THREADS;
            } else {
                threadStrategyForRendering = c893570Yum.LJIILJJIL;
            }
            boolean z4 = DynamicOptAB.LIZIZ;
            if (z4 && c893570Yum.LIZJ) {
                z = true;
            } else {
                z = false;
            }
            boolean z5 = c893570Yum.LIZ;
            LynxViewBuilderParams lynxViewBuilderParamsCopy$default = LynxViewBuilderParams.copy$default(uri, z3, threadStrategyForRendering, null, null, 0, iMakeMeasureSpec, 0.0f, false, z, new ALambdaS494S0200000_21(cardContext, c893570Yum, 56), false, 0, 0, (List) this.LJ.getValue(), null, null, null, z5, false, false, false, null, false, 0.0f, 16637148, null);
            lynxViewBuilderParamsCopy$default.LJJI = model.getOriginalUri();
            try {
                AnnieXLynxModel annieXLynxModelCopy$default = AnnieXLynxModel.copy$default(model, null, null, null, null, null, lynxViewBuilderParamsCopy$default, null, null, null, false, false, null, null, false, null, 32735, null);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("createAnnieXLynxView context：");
                sb.append(cardContext.a);
                sb.append(" enablePendingJsTask: ");
                sb.append(c893570Yum.LIZ);
                sb.append("  enableSyncFlush: ");
                if (z4 && c893570Yum.LIZJ) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                sb.append(z2);
                StringBuilderCache.release(sb);
                if (c893570Yum.LJIL) {
                    annieXLynxViewCreateLynxView = AnnieXApi.LIZIZ(AnnieXApi.INSTANCE, cardContext.a, annieXLynxModelCopy$default);
                } else {
                    annieXLynxViewCreateLynxView = AnnieXApi.INSTANCE.createLynxView(cardContext.a, annieXLynxModelCopy$default);
                }
                if (DynamicTool.LIZIZ()) {
                    TraceEvent.endSection(0L, "CardSupplierFactory:createLynxView");
                }
                return annieXLynxViewCreateLynxView;
            } catch (Throwable th) {
                th = th;
                j = 0;
                if (DynamicTool.LIZIZ()) {
                    TraceEvent.endSection(j, "CardSupplierFactory:createLynxView");
                }
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            j = 0;
        }
    }

    public final AnnieXLynxModel LJII(DynamicCardData dynamicCardData, Map<String, Object> map, TemplateData templateData) {
        String schema;
        Boolean boolValueOf;
        String strLJI = LJI(dynamicCardData);
        int iHashCode = strLJI.hashCode();
        AnnieXLynxModel annieXLynxModel = this.LIZLLL.get(Integer.valueOf(iHashCode));
        if (annieXLynxModel != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(" cache when create model !!!: schema: ");
            SearchDynamicPatch dynamicPatch = dynamicCardData.getDynamicPatch();
            TemplateData templateDataDeepClone = null;
            if (dynamicPatch != null) {
                schema = dynamicPatch.getSchema();
            } else {
                schema = null;
            }
            sb.append(schema);
            sb.append(" key: ");
            sb.append(iHashCode);
            StringBuilderCache.release(sb);
            AnnieXLynxModel annieXLynxModel2 = annieXLynxModel;
            TemplateData globalProps = annieXLynxModel2.getGlobalProps();
            if (globalProps != null && !globalProps.checkIsLegalData()) {
                Exception exc = new Exception("cacheModel.globalProps is illegal!!");
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("templateData legal: ");
                TemplateData globalProps2 = annieXLynxModel2.getGlobalProps();
                if (globalProps2 != null) {
                    boolValueOf = Boolean.valueOf(globalProps2.checkIsLegalData());
                } else {
                    boolValueOf = null;
                }
                sb2.append(boolValueOf);
                Ensure.ensureNotReachHere("GenericCardFactory", exc, StringBuilderCache.release(sb2), (Map<String, String>) MapsKt__MapsJVMKt.mapOf(TuplesKt.to("schema", strLJI)));
            }
            TemplateData globalProps3 = annieXLynxModel2.getGlobalProps();
            if (globalProps3 != null) {
                templateDataDeepClone = globalProps3.deepClone();
            }
            if (map != null) {
                for (Map.Entry<String, Object> entry : map.entrySet()) {
                    if (templateDataDeepClone != null) {
                        templateDataDeepClone.put(entry.getKey(), entry.getValue());
                    }
                }
            }
            return this.LIZJ.copy(annieXLynxModel2, templateData, templateDataDeepClone);
        }
        SearchDynamicTools searchDynamicTools = SearchDynamicTools.LIZ;
        C893390YuU c893390YuU = this.LIZ.c;
        AnnieXLynxModel annieXLynxModelBuild = this.LIZJ.build(SearchDynamicTools.LIZ(searchDynamicTools, strLJI, c893390YuU.LIZIZ, false, c893390YuU.LJIILLIIL, 4), true, templateData, map, this.LIZIZ.LJIJJ);
        this.LIZLLL.put(Integer.valueOf(iHashCode), annieXLynxModelBuild);
        return annieXLynxModelBuild;
    }

    public final AnnieXLynxModel LJIIIIZZ(DynamicCardData dynamicCardData, Map<String, Object> map, TemplateData templateData) {
        String schema;
        Boolean boolValueOf;
        String strLJI = LJI(dynamicCardData);
        int iHashCode = strLJI.hashCode();
        AnnieXLynxModel annieXLynxModelBuild = this.LIZLLL.get(Integer.valueOf(iHashCode));
        TemplateData templateDataDeepClone = null;
        if (annieXLynxModelBuild != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(" cache when create model !!!: schema: ");
            SearchDynamicPatch dynamicPatch = dynamicCardData.getDynamicPatch();
            if (dynamicPatch != null) {
                schema = dynamicPatch.getSchema();
            } else {
                schema = null;
            }
            sb.append(schema);
            sb.append(" key: ");
            sb.append(iHashCode);
            StringBuilderCache.release(sb);
            TemplateData globalProps = annieXLynxModelBuild.getGlobalProps();
            if (globalProps != null && !globalProps.checkIsLegalData()) {
                Exception exc = new Exception("cacheModel.globalProps is illegal!!");
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("templateData legal: ");
                TemplateData globalProps2 = annieXLynxModelBuild.getGlobalProps();
                if (globalProps2 != null) {
                    boolValueOf = Boolean.valueOf(globalProps2.checkIsLegalData());
                } else {
                    boolValueOf = null;
                }
                sb2.append(boolValueOf);
                Ensure.ensureNotReachHere("GenericCardFactory", exc, StringBuilderCache.release(sb2), (Map<String, String>) MapsKt__MapsJVMKt.mapOf(TuplesKt.to("schema", strLJI)));
                SearchDynamicTools searchDynamicTools = SearchDynamicTools.LIZ;
                C893390YuU c893390YuU = this.LIZ.c;
                annieXLynxModelBuild = this.LIZJ.build(SearchDynamicTools.LIZ(searchDynamicTools, strLJI, c893390YuU.LIZIZ, false, c893390YuU.LJIILLIIL, 4), true, templateData, map, this.LIZIZ.LJIJJ);
                this.LIZLLL.put(Integer.valueOf(iHashCode), annieXLynxModelBuild);
            }
        } else {
            SearchDynamicTools searchDynamicTools2 = SearchDynamicTools.LIZ;
            C893390YuU c893390YuU2 = this.LIZ.c;
            annieXLynxModelBuild = this.LIZJ.build(SearchDynamicTools.LIZ(searchDynamicTools2, strLJI, c893390YuU2.LIZIZ, false, c893390YuU2.LJIILLIIL, 4), true, templateData, map, this.LIZIZ.LJIJJ);
            this.LIZLLL.put(Integer.valueOf(iHashCode), annieXLynxModelBuild);
        }
        TemplateData globalProps3 = annieXLynxModelBuild.getGlobalProps();
        if (globalProps3 != null) {
            globalProps3.markConcurrent();
        }
        TemplateData globalProps4 = annieXLynxModelBuild.getGlobalProps();
        if (globalProps4 != null) {
            templateDataDeepClone = globalProps4.deepClone();
        }
        if (map != null) {
            for (Map.Entry<String, Object> entry : map.entrySet()) {
                if (templateDataDeepClone != null) {
                    templateDataDeepClone.put(entry.getKey(), entry.getValue());
                }
            }
        }
        return this.LIZJ.copy(annieXLynxModelBuild, templateData, templateDataDeepClone);
    }

    public final AnnieXLynxModel LJIIJ(SearchDynamicPatch searchDynamicPatch, Uri uri, TemplateData templateData, Map<String, Object> map) {
        AnnieXLynxModel.ComparableByteArray comparableByteArray;
        byte[] bArrLIZ;
        byte[] bArrLIZ2 = C894930Ywy.LIZ(searchDynamicPatch.templateSource);
        if (bArrLIZ2 != null) {
            AnnieXLynxModelBuilder annieXLynxModelBuilder = this.LIZJ;
            String str = this.LIZIZ.LJIJJ;
            String str2 = searchDynamicPatch.hydrateSource;
            if (str2 != null && (bArrLIZ = C894930Ywy.LIZ(str2)) != null) {
                comparableByteArray = AnnieXLynxModelKt.toComparableByteArray(bArrLIZ);
            } else {
                comparableByteArray = null;
            }
            C894500YwH.LIZ.getClass();
            return annieXLynxModelBuilder.build(bArrLIZ2, uri, templateData, (Map<String, ? extends Object>) map, true, new AnnieXLynxModel.SSRHydrateConfig(comparableByteArray, C894500YwH.LIZIZ(searchDynamicPatch), templateData), str);
        }
        return this.LIZJ.build(uri, true, templateData, map, this.LIZIZ.LJIJJ);
    }
}
