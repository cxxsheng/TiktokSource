package com.ss.android.ugc.aweme.search.cachalot.factory.dynamic;

import X.C0ZHL;
import X.C874120YAt;
import X.C891880Ys3;
import X.C893390YuU;
import X.C893560Yul;
import X.C893910YvK;
import X.C894160Yvj;
import X.C895480Yxr;
import X.C897930Z4i;
import X.C918490Zts;
import X.InterfaceC880970YaS;
import X.InterfaceC892290Ysi;
import X.InterfaceC896640Yzj;
import android.content.Context;
import android.net.Uri;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.android.anniex.ui.AnnieXLynxView;
import com.bytedance.android.anniex.ui.IAnnieXLifeCycle;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.internal.LinkedTreeMap;
import com.lynx.tasm.LynxError;
import com.lynx.tasm.LynxViewClient;
import com.lynx.tasm.TemplateBundle;
import com.lynx.tasm.behavior.ImageInterceptor;
import com.ss.android.ugc.aweme.discover.mixfeed.DynamicPatch;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.mix.SearchCommonCard;
import com.ss.android.ugc.aweme.search.channelmob.ChannelLogData;
import com.ss.android.ugc.aweme.search.dynamic.ability.mix.RecommendWordsAbility;
import com.ss.android.ugc.aweme.search.dynamic.base.model.DynamicCardData;
import com.ss.android.ugc.aweme.search.dynamic.core.DynamicCardContext;
import com.ss.android.ugc.aweme.search.dynamic.core.DynamicCardEngine;
import com.ss.android.ugc.aweme.search.dynamic.core.DynamicDocument;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import com.ss.android.ugc.aweme.search.op.utils.SearchJson;
import com.ss.ugc.android.cachalot.api.Trigger;
import com.ss.ugc.android.cachalot.core.CachalotContext;
import com.ss.ugc.android.cachalot.core.model.BusinessDataItem;
import com.ss.ugc.android.cachalot.core.model.FeedStructModel;
import com.ss.ugc.android.cachalot.core.model.RenderInfoItem;
import com.ss.ugc.android.cachalot.core.monitor.CachalotEvent;
import com.ss.ugc.android.cachalot.core.renderpipeline.RenderPipelineManager;
import java.util.Iterator;
import java.util.Map;
import javax.xml.transform.Transformer;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.ReplaceWith;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS319S0000000_21;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

@Deprecated(message = "新版容器化下废弃", replaceWith = @ReplaceWith(expression = "CachalotDynamicCardUnion", imports = {}))
/* loaded from: classes15.dex */
public final class MixCachalotDynamicCard extends SearchCommonCard<DynamicCardData> implements InterfaceC880970YaS, InterfaceC896640Yzj, IAnnieXLifeCycle, InterfaceC892290Ysi {
    public final String A;
    public final String B;
    public final Lazy C;
    public final Lazy D;
    public final Lazy E;
    public final CachalotContext z;

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.mix.SearchCommonCard
    public final boolean LJLI() {
        return true;
    }

    @Override // X.InterfaceC880970YaS
    public final int LJIIJ() {
        return getBindPosition();
    }

    @Override // X.InterfaceC892290Ysi
    public final DynamicCardContext LJIIJJI() {
        return LJLJL().h;
    }

    @Override // X.InterfaceC892290Ysi
    public final DynamicCardEngine LJLILLLLZI() {
        return LJLJL().i;
    }

    @Override // com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard
    public final void afterAsyncBind() {
        LJLJL().LLI();
    }

    @Override // com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard
    public final void afterPreBind() {
        LJLJL().LLL();
    }

    @Override // com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard
    public final void afterPreBindOnMainThread() {
        LJLJL().LLLLLIL();
    }

    @Override // com.ss.ugc.android.cachalot.api.IContainerGetter
    public final Object getContainer() {
        return LJLJL();
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.mix.SearchCommonCard
    public final View LJJLIIJ() {
        View itemView = LJLJL().itemView;
        Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
        return itemView;
    }

    public final C893560Yul LJLJL() {
        return (C893560Yul) this.D.getValue();
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.mix.SearchCommonCard, X.AbstractC887460Ykv, com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard
    public final void onViewRecycled() {
        super.onViewRecycled();
        C894160Yvj c894160Yvj = LJLJL().i.i;
        if (c894160Yvj != null) {
            c894160Yvj.LJIILJJIL(this);
        }
    }

    @Override // X.InterfaceC880970YaS
    public final void LJIJ() {
        Object next;
        Iterator<T> it = LJLJL().h.f12103m.LJI().iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (next instanceof RecommendWordsAbility) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        if (!(next instanceof RecommendWordsAbility)) {
            next = null;
        }
        RecommendWordsAbility recommendWordsAbility = (RecommendWordsAbility) next;
        if (recommendWordsAbility != null) {
            RecommendWordsAbility.LJIJJLI(recommendWordsAbility, null, false, 3);
        }
    }

    public final DynamicDocument LJLJJL() {
        C874120YAt c874120YAt;
        Object next;
        C0ZHL c0zhl = (C0ZHL) this.z.LIZLLL(C0ZHL.class);
        if (c0zhl == null || (c874120YAt = c0zhl.LIZLLL) == null) {
            return null;
        }
        Iterator<T> it = c874120YAt.LIZIZ().iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (next instanceof C895480Yxr) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        if (!(next instanceof C895480Yxr)) {
            next = null;
        }
        C895480Yxr c895480Yxr = (C895480Yxr) next;
        if (c895480Yxr == null) {
            return null;
        }
        return c895480Yxr.e;
    }

    @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
    public final void onDataUpdated(AnnieXLynxView annieXLynxView) {
        IAnnieXLifeCycle.DefaultImpls.onDataUpdated(this, annieXLynxView);
    }

    @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
    public final void onFirstScreen(AnnieXLynxView annieXLynxView) {
        IAnnieXLifeCycle.DefaultImpls.onFirstScreen(this, annieXLynxView);
    }

    @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
    public final void onPageUpdate(AnnieXLynxView annieXLynxView) {
        IAnnieXLifeCycle.DefaultImpls.onPageUpdate(this, annieXLynxView);
    }

    @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
    public final void onRuntimeReady(AnnieXLynxView annieXLynxView) {
        IAnnieXLifeCycle.DefaultImpls.onRuntimeReady(this, annieXLynxView);
    }

    @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
    public final void onScrollStart(LynxViewClient.ScrollInfo scrollInfo) {
        IAnnieXLifeCycle.DefaultImpls.onScrollStart(this, scrollInfo);
    }

    @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
    public final void onScrollStop(LynxViewClient.ScrollInfo scrollInfo) {
        IAnnieXLifeCycle.DefaultImpls.onScrollStop(this, scrollInfo);
    }

    @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
    public final void onTemplateBundleReady(TemplateBundle templateBundle) {
        IAnnieXLifeCycle.DefaultImpls.onTemplateBundleReady(this, templateBundle);
    }

    @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
    public final void onTimingSetup(Map<String, Object> map) {
        IAnnieXLifeCycle.DefaultImpls.onTimingSetup(this, map);
    }

    @Override // com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard
    public final void onPreBind(Trigger trigger) {
        LJLJL().z0(trigger);
    }

    @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
    public final String shouldRedirectImageUrl(String str) {
        return IAnnieXLifeCycle.DefaultImpls.shouldRedirectImageUrl(this, str);
    }

    @Override // X.InterfaceC880970YaS
    public final void LIZJ(int i) {
        Object next;
        Iterator<T> it = LJLJL().h.f12103m.LJI().iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (next instanceof RecommendWordsAbility) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        if (!(next instanceof RecommendWordsAbility)) {
            next = null;
        }
        RecommendWordsAbility recommendWordsAbility = (RecommendWordsAbility) next;
        if (recommendWordsAbility != null) {
            recommendWordsAbility.LJJI(i, null, null);
        }
    }

    @Override // com.ss.ugc.android.cachalot.common.renderpipeline.AbstractCachalotCard, com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard
    public final Object onParseData(FeedStructModel model) {
        Object data;
        Object objFromJson;
        RenderInfoItem renderInfoItem;
        JsonObject jsonObjectLIZ;
        DynamicCardData dynamicCardData;
        Intrinsics.checkNotNullParameter(model, "model");
        BusinessDataItem businessDataItem = model.getBusinessDataItem();
        Object data2 = null;
        if (businessDataItem != null) {
            data = businessDataItem.getData();
        } else {
            data = null;
        }
        if ((data instanceof LinkedTreeMap) && data != null) {
            Gson gson = RenderPipelineManager.INSTANCE.getGson();
            objFromJson = GsonProtectorUtils.fromJson(gson, GsonProtectorUtils.toJsonTree(gson, data), (Class<Object>) DynamicCardData.class);
        } else {
            objFromJson = null;
        }
        BusinessDataItem businessDataItem2 = model.getBusinessDataItem();
        if (businessDataItem2 != null) {
            data2 = businessDataItem2.getData();
        }
        if ((data2 instanceof DynamicCardData) && (dynamicCardData = (DynamicCardData) data2) != null) {
            objFromJson = dynamicCardData;
        }
        DynamicCardData dynamicCardData2 = (DynamicCardData) objFromJson;
        if (dynamicCardData2 != null && (renderInfoItem = model.getRenderInfoItem()) != null && (jsonObjectLIZ = renderInfoItem.LIZ()) != null) {
            C891880Ys3.LIZ(jsonObjectLIZ, dynamicCardData2);
        }
        if (model.getLogPbBean() != null) {
            if (dynamicCardData2 != null) {
                dynamicCardData2.setLogPbBean(model.getLogPbBean());
                dynamicCardData2.setRank(getBindPosition());
            }
        } else if (dynamicCardData2 != null) {
            dynamicCardData2.setRank(getBindPosition());
        }
        return dynamicCardData2;
    }

    @Override // com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard
    public final JSONObject onParseLog(FeedStructModel model) {
        String searchFrom;
        Intrinsics.checkNotNullParameter(model, "model");
        JSONObject jSONObjectOnParseLog = super.onParseLog(model);
        if (Intrinsics.areEqual(this.z.LIZIZ, "ai_chat")) {
            if (jSONObjectOnParseLog.opt("search_type") == null) {
                SearchJson searchJson = SearchJson.LIZ;
                String str = this.B;
                searchJson.getClass();
                SearchJson.LJFF(jSONObjectOnParseLog, "search_type", str);
            }
        } else {
            SearchJson searchJson2 = SearchJson.LIZ;
            String str2 = this.B;
            searchJson2.getClass();
            SearchJson.LJFF(jSONObjectOnParseLog, "search_type", str2);
        }
        if (jSONObjectOnParseLog.opt("search_source") == null) {
            SearchJson searchJson3 = SearchJson.LIZ;
            SearchResultParam searchResultParamLJIIIZ = C897930Z4i.LJIIIZ(LJJLJ());
            if (searchResultParamLJIIIZ != null) {
                searchFrom = searchResultParamLJIIIZ.getSearchFrom();
            } else {
                searchFrom = null;
            }
            searchJson3.getClass();
            SearchJson.LJFF(jSONObjectOnParseLog, "search_source", searchFrom);
        }
        return jSONObjectOnParseLog;
    }

    @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
    public final void onFirstLoadPerfReady(AnnieXLynxView annieXLynxView, JSONObject jSONObject) {
        IAnnieXLifeCycle.DefaultImpls.onFirstLoadPerfReady(this, annieXLynxView, jSONObject);
    }

    @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
    public final void onLoadFail(Uri uri, Throwable th) {
        IAnnieXLifeCycle.DefaultImpls.onLoadFail(this, uri, th);
    }

    @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
    public final void onLoadFailed(AnnieXLynxView annieXLynxView, String str) {
        IAnnieXLifeCycle.DefaultImpls.onLoadFailed(this, annieXLynxView, str);
    }

    @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
    public final void onLoadStart(Uri uri, AnnieXLynxView annieXLynxView) {
        IAnnieXLifeCycle.DefaultImpls.onLoadStart(this, uri, annieXLynxView);
    }

    @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
    public final void onLoadUriSuccess(Uri uri, AnnieXLynxView annieXLynxView) {
        IAnnieXLifeCycle.DefaultImpls.onLoadUriSuccess(this, uri, annieXLynxView);
    }

    @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
    public final void onPageStart(AnnieXLynxView annieXLynxView, String str) {
        IAnnieXLifeCycle.DefaultImpls.onPageStart(this, annieXLynxView, str);
    }

    @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
    public final void onReceivedError(AnnieXLynxView annieXLynxView, String str) {
        IAnnieXLifeCycle.DefaultImpls.onReceivedError(this, annieXLynxView, str);
    }

    @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
    public final void onTemplateReady(String str, boolean z) {
        IAnnieXLifeCycle.DefaultImpls.onTemplateReady(this, str, z);
    }

    @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
    public final void onUpdatePerfReady(AnnieXLynxView annieXLynxView, JSONObject jSONObject) {
        IAnnieXLifeCycle.DefaultImpls.onUpdatePerfReady(this, annieXLynxView, jSONObject);
    }

    @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
    public final void onReceivedError(AnnieXLynxView annieXLynxView, LynxError lynxError) {
        IAnnieXLifeCycle.DefaultImpls.onReceivedError(this, annieXLynxView, lynxError);
    }

    @Override // X.InterfaceC896640Yzj
    public final void LJJJJLI(String name, JSONObject params) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(params, "params");
        LJLJL().i.sendEvent(name, params);
    }

    public final int LJLJJLL(DynamicCardData dynamicCardData, JSONObject jSONObject) {
        C893390YuU c893390YuU;
        ChannelLogData channelLogData;
        Map<String, String> mutableMap;
        String str;
        DynamicDocument dynamicDocumentLJLJJL = LJLJJL();
        if (dynamicDocumentLJLJJL != null && (c893390YuU = dynamicDocumentLJLJJL.c) != null && c893390YuU.LJIILJJIL) {
            int iOptInt = jSONObject.optInt("rank", -1);
            if (iOptInt == -1) {
                if (dynamicCardData != null && (channelLogData = dynamicCardData.getChannelLogData()) != null && (mutableMap = channelLogData.toMutableMap()) != null && (str = mutableMap.get("rank")) != null) {
                    return C918490Zts.LIZLLL(str);
                }
                return getBindPosition();
            }
            return iOptInt;
        }
        return getBindPosition();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:149:0x02cc  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x02de  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x02f2  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x039a A[PHI: r0
      0x039a: PHI (r0v102 java.lang.String) = (r0v101 java.lang.String), (r0v104 java.lang.String) binds: [B:186:0x0397, B:167:0x0326] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:190:0x039f  */
    /* JADX WARN: Type inference failed for: r9v10, types: [X.0Xjc] */
    /* JADX WARN: Type inference failed for: r9v12 */
    /* JADX WARN: Type inference failed for: r9v13 */
    /* JADX WARN: Type inference failed for: r9v14 */
    /* JADX WARN: Type inference failed for: r9v15 */
    @Override // com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onBindData(java.lang.Object r18, org.json.JSONObject r19) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 1114
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.search.cachalot.factory.dynamic.MixCachalotDynamicCard.onBindData(java.lang.Object, org.json.JSONObject):void");
    }

    @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
    public final void onModuleMethodInvoked(String str, String str2, int i) {
        IAnnieXLifeCycle.DefaultImpls.onModuleMethodInvoked(this, str, str2, i);
    }

    @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
    public final void onTimingUpdate(Map<String, Object> map, Map<String, Long> map2, String str) {
        IAnnieXLifeCycle.DefaultImpls.onTimingUpdate(this, map, map2, str);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MixCachalotDynamicCard(CachalotContext cachalotContext, ViewGroup parent, String str) {
        super(parent, cachalotContext);
        Intrinsics.checkNotNullParameter(cachalotContext, "cachalotContext");
        Intrinsics.checkNotNullParameter(parent, "parent");
        this.z = cachalotContext;
        this.A = str;
        this.B = cachalotContext.LIZIZ;
        this.C = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 874));
        this.D = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new ALambdaS852S0100000_21(this, 875));
        this.E = LazyKt__LazyJVMKt.lazy(AFLambdaS319S0000000_21.get$arr$(472));
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x001e, code lost:
    
        r3.dl1(r4, r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0021, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0036, code lost:
    
        if (r0.al1() == 2) goto L10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x001c, code lost:
    
        if (((X.C897740Z3p) r0).LJI(r4) == 2) goto L10;
     */
    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.mix.SearchCommonCard
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJLIL(com.ss.android.ugc.aweme.discover.mixfeed.SearchRecomWordModel r3, int r4, boolean r5) {
        /*
            r2 = this;
            java.lang.String r0 = "searchRecomWordModel"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            boolean r0 = com.ss.android.ugc.aweme.search.abtest.experiment.SearchMultiColumnOptV1.LIZ()
            r1 = 2
            if (r0 == 0) goto L22
            com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.CachalotFeedViewModule r0 = r2.n
            if (r0 == 0) goto L39
            X.0YfX r0 = r0.LJJLIIIJJIZ()
            if (r0 == 0) goto L39
            X.0Z3p r0 = (X.C897740Z3p) r0
            int r0 = r0.LJI(r4)
            if (r0 != r1) goto L39
        L1e:
            r3.dl1(r4, r5)
            return
        L22:
            kotlin.Lazy<com.bytedance.keva.Keva> r0 = com.ss.android.ugc.aweme.discover.ui.MultiColumnViewModel.f9482m
            android.view.View r0 = r2.getView()
            android.content.Context r0 = r0.getContext()
            com.ss.android.ugc.aweme.discover.ui.MultiColumnViewModel r0 = X.C886210Yiu.LIZIZ(r0)
            if (r0 == 0) goto L39
            int r0 = r0.al1()
            if (r0 != r1) goto L39
            goto L1e
        L39:
            super.LJLIL(r3, r4, r5)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.search.cachalot.factory.dynamic.MixCachalotDynamicCard.LJLIL(com.ss.android.ugc.aweme.discover.mixfeed.SearchRecomWordModel, int, boolean):void");
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.mix.SearchCommonCard, X.AbstractC887460Ykv, com.ss.ugc.android.cachalot.common.renderpipeline.AbstractCachalotCard, com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard
    public final void onBindFinish(CachalotEvent cachalotEvent, FeedStructModel model, Object obj) {
        JsonObject jsonObjectLIZ;
        JsonElement jsonElement;
        String asString;
        C893910YvK c893910YvK;
        C893910YvK c893910YvK2;
        DynamicPatch dynamicPatch = (DynamicPatch) obj;
        Intrinsics.checkNotNullParameter(cachalotEvent, "cachalotEvent");
        Intrinsics.checkNotNullParameter(model, "model");
        super.onBindFinish(cachalotEvent, model, dynamicPatch);
        if (dynamicPatch != null) {
            String schema = dynamicPatch.getSchema();
            if (schema != null && (c893910YvK2 = cachalotEvent.LIZLLL) != null) {
                c893910YvK2.LIZ("lynx_schema", schema);
            }
            RenderInfoItem renderInfoItem = model.getRenderInfoItem();
            if (renderInfoItem != null && (jsonObjectLIZ = renderInfoItem.LIZ()) != null && (jsonElement = jsonObjectLIZ.get("card_type_name")) != null && (asString = jsonElement.getAsString()) != null && (c893910YvK = cachalotEvent.LIZLLL) != null) {
                c893910YvK.LIZ("card_type_name", asString);
            }
        }
    }

    @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
    public final void loadImage(Context context, String str, String str2, float f, float f2, Transformer transformer, ImageInterceptor.CompletionHandler completionHandler) {
        IAnnieXLifeCycle.DefaultImpls.loadImage(this, context, str, str2, f, f2, transformer, completionHandler);
    }
}
