package com.ss.android.ugc.aweme.search.intermediate.dynamic.factory;

import X.C1168380gOv;
import X.C1168440gP1;
import X.C1168460gP3;
import X.C1168940gPp;
import X.C889670YoU;
import X.C893390YuU;
import X.C893960YvP;
import X.C894280Yvv;
import X.C896070Yyo;
import X.InterfaceC1168100gOT;
import X.InterfaceC1168590gPG;
import com.bytedance.android.anniex.api.AnnieXLynxModelBuilder;
import com.bytedance.android.anniex.model.AnnieXLynxModel;
import com.bytedance.android.anniex.model.LynxViewBuilderParams;
import com.bytedance.android.anniex.ui.AnnieXLynxView;
import com.lynx.tasm.LynxUpdateMeta;
import com.lynx.tasm.TemplateData;
import com.lynx.tasm.ThreadStrategyForRendering;
import com.lynx.tasm.base.TraceEvent;
import com.ss.android.ugc.aweme.bullet.impl.BulletService;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchIntermediateCommonOptimizeExperiment;
import com.ss.android.ugc.aweme.search.dynamic.base.model.DynamicCardData;
import com.ss.android.ugc.aweme.search.dynamic.business.GenericDynamicCardFactory;
import com.ss.android.ugc.aweme.search.dynamic.core.DynamicCardContext;
import com.ss.android.ugc.aweme.search.dynamic.core.DynamicDocument;
import com.ss.android.ugc.aweme.search.model.SearchDynamicPatch;
import com.ss.android.ugc.aweme.search.model.SearchEnterParam;
import com.ss.android.ugc.aweme.search.utils.DynamicTool;
import com.ss.android.ugc.aweme.search.utils.SearchDynamicTools;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class SearchIntermediateDynamicCardFactory extends GenericDynamicCardFactory {
    public final Lazy LJFF;
    public final Lazy LJI;
    public final Lazy LJII;
    public final Lazy LJIIIIZZ;
    public String LJIIIZ;

    public final C896070Yyo LJIIL() {
        return (C896070Yyo) this.LJIIIIZZ.getValue();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchIntermediateDynamicCardFactory(DynamicDocument document) {
        super(document);
        Intrinsics.checkNotNullParameter(document, "document");
        this.LJFF = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(document, 939));
        this.LJI = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 940));
        this.LJII = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 942));
        this.LJIIIIZZ = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 941));
    }

    public final void LJIILIIL(AnnieXLynxView annieXLynxView) {
        if (LJIIL().LJ && annieXLynxView.getIsFromEngine()) {
            TemplateData templateDataEmpty = TemplateData.empty();
            C1168940gPp.LIZIZ(templateDataEmpty, this.LIZ);
            Intrinsics.checkNotNullExpressionValue(templateDataEmpty, "apply(...)");
            TemplateData templateDataEmpty2 = TemplateData.empty();
            templateDataEmpty2.put("is_real_render", 1);
            LynxUpdateMeta.Builder builder = new LynxUpdateMeta.Builder();
            builder.setUpdatedGlobalProps(templateDataEmpty);
            builder.setUpdatedData(templateDataEmpty2);
            annieXLynxView.updateMetaData(builder.build());
        }
    }

    @Override // com.ss.android.ugc.aweme.search.dynamic.business.GenericDynamicCardFactory
    public final AnnieXLynxModel LJFF(C893960YvP data) {
        String schema;
        SearchDynamicPatch dynamicPatch;
        Intrinsics.checkNotNullParameter(data, "data");
        if (DynamicTool.LIZIZ()) {
            TraceEvent.beginSection(0L, "qqq#createLynxModel");
        }
        try {
            BulletService.createIBulletServicebyMonsterPlugin(false).getBulletBid();
            DynamicCardData dynamicCardData = (DynamicCardData) C889670YoU.LIZ(data);
            DynamicDocument dynamicDocument = this.LIZ;
            Map<String, ? extends Object> mapLIZIZ = dynamicDocument.c.LJ.LIZIZ(dynamicDocument.a, data);
            DynamicDocument dynamicDocument2 = this.LIZ;
            TemplateData templateDataLIZ = dynamicDocument2.c.LJ.LIZ(dynamicDocument2.a, data);
            if (dynamicCardData == null || (dynamicPatch = dynamicCardData.getDynamicPatch()) == null || (schema = dynamicPatch.getSchema()) == null) {
                schema = "";
            }
            SearchDynamicTools searchDynamicTools = SearchDynamicTools.LIZ;
            C893390YuU c893390YuU = this.LIZ.c;
            return new AnnieXLynxModelBuilder("default_bid", MapsKt__MapsKt.emptyMap(), new LynxViewBuilderParams(false, ThreadStrategyForRendering.ALL_ON_UI, null, null, 0, 0, 1.0f, false, false, null, true, -1, -1, CollectionsKt__CollectionsKt.emptyList(), CollectionsKt__CollectionsKt.emptyList(), MapsKt__MapsKt.emptyMap(), null, false, true, false, false, null, false, 1.0f), false).build(SearchDynamicTools.LIZ(searchDynamicTools, schema, c893390YuU.LIZIZ, false, c893390YuU.LJIILLIIL, 4), false, templateDataLIZ, mapLIZIZ, this.LIZIZ.LJIJJ);
        } finally {
            if (DynamicTool.LIZIZ()) {
                TraceEvent.endSection(0L, "qqq#createLynxModel");
            }
        }
    }

    public final void LJIILJJIL(AnnieXLynxView annieXLynxView) {
        SearchEnterParam searchEnterParam;
        TemplateData templateDataFromMap;
        TemplateData templateDataLJ;
        if (DynamicTool.LIZIZ()) {
            TraceEvent.beginSection(0L, "qqq#handleContextFreePreload");
        }
        try {
            if (LJIIL().LJ && annieXLynxView.getIsFromEngine()) {
                if (((Boolean) SearchIntermediateCommonOptimizeExperiment.LIZLLL.getValue()).booleanValue()) {
                    C894280Yvv.LIZ(annieXLynxView, null);
                }
                if (Intrinsics.areEqual(this.LJIIIZ, "search_task")) {
                    templateDataFromMap = TemplateData.empty();
                    Intrinsics.checkNotNullExpressionValue(templateDataFromMap, "empty(...)");
                    templateDataLJ = TemplateData.empty();
                    Intrinsics.checkNotNullExpressionValue(templateDataLJ, "empty(...)");
                } else {
                    InterfaceC1168590gPG interfaceC1168590gPGLJIIZILJ = ((InterfaceC1168100gOT) this.LJII.getValue()).LJIIZILJ();
                    if (interfaceC1168590gPGLJIIZILJ != null && (searchEnterParam = (SearchEnterParam) this.LJI.getValue()) != null) {
                        templateDataFromMap = TemplateData.fromMap(interfaceC1168590gPGLJIIZILJ.LIZLLL(searchEnterParam));
                        Intrinsics.checkNotNullExpressionValue(templateDataFromMap, "fromMap(...)");
                        templateDataLJ = interfaceC1168590gPGLJIIZILJ.LJ(searchEnterParam);
                    }
                }
                C1168940gPp.LIZIZ(templateDataFromMap, this.LIZ);
                templateDataLJ.put("is_real_render", 1);
                LynxUpdateMeta.Builder builder = new LynxUpdateMeta.Builder();
                builder.setUpdatedGlobalProps(templateDataFromMap);
                builder.setUpdatedData(templateDataLJ);
                annieXLynxView.updateMetaData(builder.build());
            }
        } finally {
            if (DynamicTool.LIZIZ()) {
                TraceEvent.endSection(0L, "qqq#handleContextFreePreload");
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0048 A[Catch: all -> 0x00a2, TryCatch #0 {all -> 0x00a2, blocks: (B:7:0x001c, B:9:0x0022, B:10:0x0028, B:12:0x0030, B:14:0x0040, B:25:0x0075, B:27:0x0079, B:28:0x007f, B:30:0x0083, B:16:0x0048, B:18:0x0050, B:20:0x005a, B:22:0x0068, B:24:0x006c, B:31:0x008a), top: B:76:0x001c }] */
    @Override // com.ss.android.ugc.aweme.search.dynamic.business.GenericDynamicCardFactory, X.InterfaceC890160YpH
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.bytedance.android.anniex.model.AnnieXLynxModel LIZJ(X.C893960YvP r8) {
        /*
            Method dump skipped, instructions count: 311
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.search.intermediate.dynamic.factory.SearchIntermediateDynamicCardFactory.LIZJ(X.0YvP):com.bytedance.android.anniex.model.AnnieXLynxModel");
    }

    @Override // com.ss.android.ugc.aweme.search.dynamic.business.GenericDynamicCardFactory, X.InterfaceC890160YpH
    public final AnnieXLynxView LIZIZ(DynamicCardContext cardContext, AnnieXLynxModel model) {
        Intrinsics.checkNotNullParameter(cardContext, "cardContext");
        Intrinsics.checkNotNullParameter(model, "model");
        if (DynamicTool.LIZIZ()) {
            TraceEvent.beginSection(0L, "qqq#createAnnieXLynxView");
        }
        try {
            AnnieXLynxView annieXLynxViewLIZIZ = super.LIZIZ(cardContext, model);
            C1168460gP3 c1168460gP3 = C1168440gP1.LIZ;
            C1168380gOv c1168380gOv = C1168440gP1.LIZIZ;
            if (c1168380gOv != null) {
                c1168380gOv.LIZJ = System.currentTimeMillis();
            }
            if (SearchIntermediateCommonOptimizeExperiment.LIZ().LIZJ()) {
                LJIILJJIL(annieXLynxViewLIZIZ);
            } else {
                LJIILIIL(annieXLynxViewLIZIZ);
            }
            return annieXLynxViewLIZIZ;
        } finally {
            if (DynamicTool.LIZIZ()) {
                TraceEvent.endSection(0L, "qqq#createAnnieXLynxView");
            }
        }
    }
}
