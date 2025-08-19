package com.ss.android.ugc.aweme.search.cachalot.factory;

import X.AbstractC878530YRs;
import X.C08FS;
import X.C0ZHL;
import X.C1214220har;
import X.C850710XIs;
import X.C874120YAt;
import X.C881540YbN;
import X.C885570Yhs;
import X.C887520Yl1;
import X.C887530Yl2;
import X.C892340Ysn;
import X.InterfaceC889500YoD;
import X.InterfaceC892030YsI;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.live.browser.UtilsKt;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.internal.LinkedTreeMap;
import com.ss.android.ugc.aweme.discover.mixfeed.SearchCardUiInfo;
import com.ss.android.ugc.aweme.discover.model.globaldoodle.SearchBackgroundConfig;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.mix.SearchCommonCard;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.ambient.SearchAmbientModule;
import com.ss.android.ugc.aweme.discover.webview.SearchWebViewContainer;
import com.ss.android.ugc.aweme.search.dynamic.base.model.DynamicCardData;
import com.ss.android.ugc.aweme.search.op.utils.SearchJson;
import com.ss.ugc.android.cachalot.core.CachalotContext;
import com.ss.ugc.android.cachalot.core.model.BusinessDataItem;
import com.ss.ugc.android.cachalot.core.model.FeedModel;
import com.ss.ugc.android.cachalot.core.model.FeedStructModel;
import com.ss.ugc.android.cachalot.core.model.RenderInfoItem;
import com.ss.ugc.android.cachalot.core.monitor.CachalotEvent;
import com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard;
import com.ss.ugc.android.cachalot.core.renderpipeline.RenderPipelineManager;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS546S0200000_21;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes12.dex */
public class SearchWebViewCardFactory extends AbstractC878530YRs<C892340Ysn> {
    public static volatile SearchWebViewCardFactory LIZJ;
    public final String LIZIZ = "2";

    public static SearchWebViewCardFactory LIZ() {
        if (LIZJ == null) {
            synchronized (SearchWebViewCardFactory.class) {
                if (LIZJ == null) {
                    LIZJ = new SearchWebViewCardFactory();
                }
            }
        }
        return LIZJ;
    }

    @Override // com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard.IFactory
    public String getCardType() {
        return null;
    }

    /* loaded from: classes15.dex */
    public static class WebViewCachalotCardImpl extends SearchCommonCard<C892340Ysn> {
        public final InterfaceC889500YoD A;
        public final Lazy B;
        public final InterfaceC892030YsI C;
        public final Lazy D;
        public final C1214220har E;
        public final CachalotContext z;

        @Override // com.ss.ugc.android.cachalot.api.IContainerGetter
        public final Object getContainer() {
            return null;
        }

        @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.mix.SearchCommonCard
        public final View LJJLIIJ() {
            return this.E;
        }

        @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.mix.SearchCommonCard, X.AbstractC887460Ykv, com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard
        public final void onViewRecycled() throws JSONException {
            ((SearchWebViewContainer) this.D.getValue()).onViewRecycled();
        }

        @Override // com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard
        public final JSONObject onParseLog(FeedStructModel model) {
            BusinessDataItem businessDataItem;
            FeedModel model2;
            JsonObject log;
            Intrinsics.checkNotNullParameter(model, "model");
            JSONObject jSONObjectOnParseLog = super.onParseLog(model);
            if ((Intrinsics.areEqual(this.z.LIZIZ, "general_abstract") || Intrinsics.areEqual(this.z.LIZIZ, "general_abstract_text") || Intrinsics.areEqual(this.z.LIZIZ, "general_abstract_graphic")) && (businessDataItem = model.getBusinessDataItem()) != null && (model2 = businessDataItem.getModel()) != null && (log = model2.getLog()) != null) {
                for (Map.Entry<String, Object> entry : UtilsKt.LIZLLL(log).entrySet()) {
                    SearchJson searchJson = SearchJson.LIZ;
                    String key = entry.getKey();
                    Object value = entry.getValue();
                    searchJson.getClass();
                    SearchJson.LJFF(jSONObjectOnParseLog, key, value);
                }
            }
            return jSONObjectOnParseLog;
        }

        @Override // com.ss.ugc.android.cachalot.common.renderpipeline.AbstractCachalotCard, com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard
        public final Object onParseData(FeedStructModel model) {
            JsonObject jsonObjectLIZ;
            Object objFromJson;
            String customSchema;
            DynamicCardData dynamicCardData;
            String cardTypeName;
            boolean z;
            boolean zContains;
            boolean zLJJLIIJ;
            Integer webLoadUseHeight;
            Integer numValueOf;
            JsonElement jsonElement;
            JsonElement jsonElement2;
            String customSchema2;
            JsonElement jsonElement3;
            Intrinsics.checkNotNullParameter(model, "model");
            RenderInfoItem renderInfoItem = model.getRenderInfoItem();
            String asString = null;
            if (renderInfoItem != null) {
                jsonObjectLIZ = renderInfoItem.LIZ();
            } else {
                jsonObjectLIZ = null;
            }
            BusinessDataItem businessDataItem = model.getBusinessDataItem();
            if (businessDataItem != null) {
                objFromJson = businessDataItem.getData();
            } else {
                objFromJson = null;
            }
            if (objFromJson instanceof LinkedTreeMap) {
                Gson gson = RenderPipelineManager.INSTANCE.getGson();
                objFromJson = GsonProtectorUtils.fromJson(gson, GsonProtectorUtils.toJsonTree(gson, objFromJson), (Class<Object>) DynamicCardData.class);
            }
            if (jsonObjectLIZ != null && (jsonElement3 = jsonObjectLIZ.get("schema")) != null) {
                customSchema = jsonElement3.getAsString();
            } else {
                customSchema = null;
            }
            if ((objFromJson instanceof DynamicCardData) && (dynamicCardData = (DynamicCardData) objFromJson) != null) {
                dynamicCardData.setLogPbBean(model.getLogPbBean());
                dynamicCardData.setRank(getBindPosition());
            } else {
                dynamicCardData = null;
            }
            String str = this.z.LIZIZ;
            if (dynamicCardData != null) {
                cardTypeName = dynamicCardData.getCardTypeName();
            } else {
                cardTypeName = null;
            }
            if (Intrinsics.areEqual(cardTypeName, "ai_chat_super_agent_entrance") && (customSchema2 = dynamicCardData.getCustomSchema()) != null && !StringsKt__StringsKt.isBlank(customSchema2)) {
                customSchema = dynamicCardData.getCustomSchema();
            }
            if (jsonObjectLIZ != null) {
                jsonObjectLIZ.addProperty("schema", customSchema);
            }
            if ((customSchema != null && StringsKt__StringsKt.contains$default((CharSequence) customSchema, (CharSequence) "enable_reuse=1", false, 2, (Object) null)) || ((Intrinsics.areEqual(str, "vision_question") && ABManager.getInstance().getIntValue(true, "search_vision_question_webview_reuse_opt", 31744, 0) == 1) || (Intrinsics.areEqual(str, "vision_general") && ABManager.getInstance().getIntValue(true, "search_vision_question_webview_reuse_opt", 31744, 0) == 1))) {
                z = true;
            } else {
                z = false;
            }
            JsonObject log = model.getLog();
            if (log != null && (jsonElement2 = log.get("impr_id")) != null) {
                asString = jsonElement2.getAsString();
            }
            String id = model.getId();
            Set<String> set = C08FS.LIZ;
            if (str == null) {
                zContains = false;
            } else {
                zContains = C08FS.LIZ.contains(str);
            }
            int bindPosition = getBindPosition();
            InterfaceC892030YsI interfaceC892030YsI = this.C;
            if (interfaceC892030YsI != null) {
                zLJJLIIJ = interfaceC892030YsI.LJJLIIJ();
            } else {
                zLJJLIIJ = false;
            }
            C892340Ysn c892340Ysn = new C892340Ysn(customSchema, str, z, dynamicCardData, model, asString, id, zContains, bindPosition, zLJJLIIJ, 454400);
            if (dynamicCardData != null && (webLoadUseHeight = dynamicCardData.getWebLoadUseHeight()) != null && webLoadUseHeight.intValue() == 1) {
                if (jsonObjectLIZ != null && (jsonElement = jsonObjectLIZ.get("height")) != null) {
                    numValueOf = Integer.valueOf(C850710XIs.LIZJ(jsonElement.getAsInt()));
                } else {
                    numValueOf = null;
                }
                c892340Ysn.l = numValueOf;
            }
            InterfaceC892030YsI interfaceC892030YsI2 = this.C;
            if (interfaceC892030YsI2 != null) {
                interfaceC892030YsI2.LLLILZJ(c892340Ysn);
            }
            return c892340Ysn;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r1v5 */
        /* JADX WARN: Type inference failed for: r1v6 */
        /* JADX WARN: Type inference failed for: r1v7, types: [java.lang.Object] */
        public WebViewCachalotCardImpl(CachalotContext cachalotContext, ViewGroup parent) {
            InterfaceC889500YoD c885570Yhs;
            C874120YAt c874120YAt;
            ?? next;
            super(parent, cachalotContext);
            Intrinsics.checkNotNullParameter(cachalotContext, "cachalotContext");
            Intrinsics.checkNotNullParameter(parent, "parent");
            this.z = cachalotContext;
            if (cachalotContext.LIZLLL(C0ZHL.class) != null) {
                c885570Yhs = new C881540YbN((C0ZHL) cachalotContext.LIZLLL(C0ZHL.class));
            } else if (parent instanceof RecyclerView) {
                c885570Yhs = new C885570Yhs(parent);
            } else {
                c885570Yhs = null;
            }
            this.A = c885570Yhs;
            this.B = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 871));
            C0ZHL c0zhlLJJLJ = LJJLJ();
            if (c0zhlLJJLJ != null && (c874120YAt = c0zhlLJJLJ.LIZLLL) != null) {
                Iterator it = c874120YAt.LIZIZ().iterator();
                while (true) {
                    if (it.hasNext()) {
                        next = it.next();
                        if (next instanceof InterfaceC892030YsI) {
                            break;
                        }
                    } else {
                        next = 0;
                        break;
                    }
                }
                interfaceC892030YsI = next instanceof InterfaceC892030YsI ? next : null;
            }
            this.C = interfaceC892030YsI;
            Lazy lazy = LazyKt__LazyJVMKt.lazy(new ALambdaS546S0200000_21(parent, this, 74));
            this.D = lazy;
            this.E = ((SearchWebViewContainer) lazy.getValue()).f;
        }

        /* JADX WARN: Removed duplicated region for block: B:173:0x02e8  */
        /* JADX WARN: Removed duplicated region for block: B:175:0x02ee  */
        @Override // com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final void onBindData(java.lang.Object r19, org.json.JSONObject r20) throws java.lang.Exception {
            /*
                Method dump skipped, instructions count: 773
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.search.cachalot.factory.SearchWebViewCardFactory.WebViewCachalotCardImpl.onBindData(java.lang.Object, org.json.JSONObject):void");
        }

        @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.mix.SearchCommonCard, X.AbstractC887460Ykv, com.ss.ugc.android.cachalot.common.renderpipeline.AbstractCachalotCard, com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard
        public final void onBindFinish(CachalotEvent cachalotEvent, FeedStructModel model, Object obj) {
            SearchCardUiInfo uiInfo;
            SearchBackgroundConfig searchBackgroundConfigO0;
            Integer layoutType;
            DynamicCardData dynamicCardData;
            DynamicCardData dynamicCardData2;
            SearchCardUiInfo uiInfo2;
            C892340Ysn c892340Ysn = (C892340Ysn) obj;
            Intrinsics.checkNotNullParameter(cachalotEvent, "cachalotEvent");
            Intrinsics.checkNotNullParameter(model, "model");
            super.onBindFinish(cachalotEvent, model, c892340Ysn);
            if (LJJLIIIJLLLLLLLZ().getEnableAmbient()) {
                boolean z = true;
                if (c892340Ysn != null && (dynamicCardData2 = c892340Ysn.d) != null && (uiInfo2 = dynamicCardData2.getUiInfo()) != null) {
                    uiInfo2.setCornerForceByClip(true);
                }
                boolean zLJLIIIL = LJLIIIL();
                C1214220har c1214220har = this.E;
                int bindPosition = getBindPosition();
                DynamicCardData dynamicCardData3 = null;
                if (c892340Ysn != null && (dynamicCardData = c892340Ysn.d) != null) {
                    uiInfo = dynamicCardData.getUiInfo();
                } else {
                    uiInfo = null;
                }
                SearchAmbientModule searchAmbientModule = this.f9507m;
                if (searchAmbientModule != null) {
                    searchBackgroundConfigO0 = searchAmbientModule.O0();
                } else {
                    searchBackgroundConfigO0 = null;
                }
                if (c892340Ysn != null) {
                    dynamicCardData3 = c892340Ysn.d;
                }
                C887520Yl1 c887520Yl1 = this.p;
                String str = getContext().LIZIZ;
                Integer layoutType2 = model.getLayoutType();
                if ((layoutType2 == null || layoutType2.intValue() != 2) && ((layoutType = model.getLayoutType()) == null || layoutType.intValue() != 12)) {
                    z = false;
                }
                C887530Yl2.LJIIIIZZ(c1214220har, bindPosition, uiInfo, searchBackgroundConfigO0, dynamicCardData3, c887520Yl1, true, zLJLIIIL, str, z);
            }
        }
    }

    @Override // X.C0Z1K, com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard.IFactory
    public final String getRenderType() {
        return this.LIZIZ;
    }

    @Override // X.C0Z1K, com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard.IFactory
    public final String getViewType(CachalotContext cachalotContext, JsonObject jsonObject) {
        JsonElement jsonElement;
        String asString;
        Intrinsics.checkNotNullParameter(cachalotContext, "cachalotContext");
        if (jsonObject == null || (jsonElement = jsonObject.get("schema")) == null || (asString = jsonElement.getAsString()) == null) {
            return getCardType();
        }
        return asString;
    }

    @Override // com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard.IFactory
    public final CachalotCard<?> createRenderableCard(CachalotContext cachalotContext, ViewGroup parent, String str) {
        Intrinsics.checkNotNullParameter(cachalotContext, "cachalotContext");
        Intrinsics.checkNotNullParameter(parent, "parent");
        return new WebViewCachalotCardImpl(cachalotContext, parent);
    }
}
