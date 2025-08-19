package com.ss.android.ugc.aweme.search.cachalot.factory.dynamic;

import X.C0YYL;
import X.C0ZHL;
import X.C874120YAt;
import X.C891880Ys3;
import X.C893390YuU;
import X.C893560Yul;
import X.C893910YvK;
import X.C894160Yvj;
import X.C895480Yxr;
import X.C897930Z4i;
import X.InterfaceC880970YaS;
import X.InterfaceC889970Yoy;
import X.InterfaceC892010YsG;
import X.InterfaceC893320YuN;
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
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.search.dynamic.ability.mix.RecommendWordsAbility;
import com.ss.android.ugc.aweme.search.dynamic.base.model.DynamicCardData;
import com.ss.android.ugc.aweme.search.dynamic.business.mix.MixCardLayoutProvider;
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
import java.util.LinkedHashMap;
import java.util.Map;
import javax.xml.transform.Transformer;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS319S0000000_21;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes15.dex */
public final class CachalotDynamicCardUnion extends SearchCommonCard<DynamicCardData> implements InterfaceC889970Yoy, InterfaceC880970YaS, InterfaceC896640Yzj, IAnnieXLifeCycle {
    public final String A;
    public final String B;
    public final String C;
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

    @Override // X.InterfaceC889970Yoy
    public final DynamicCardContext LJIIJJI() {
        return LJLJJLL().h;
    }

    @Override // X.InterfaceC889970Yoy
    public final DynamicCardEngine LJLILLLLZI() {
        return LJLJJLL().i;
    }

    @Override // com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard
    public final void afterAsyncBind() {
        LJLJJLL().LLI();
    }

    @Override // com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard
    public final void afterPreBind() {
        LJLJJLL().LLL();
    }

    @Override // com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard
    public final void afterPreBindOnMainThread() {
        LJLJJLL().LLLLLIL();
    }

    @Override // com.ss.ugc.android.cachalot.api.IContainerGetter
    public final Object getContainer() {
        return LJLJJLL();
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.mix.SearchCommonCard
    public final View LJJLIIJ() {
        View itemView = LJLJJLL().itemView;
        Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
        return itemView;
    }

    public final C893560Yul LJLJJLL() {
        return (C893560Yul) this.D.getValue();
    }

    public final boolean LJLJL() {
        InterfaceC893320YuN interfaceC893320YuN;
        DynamicDocument dynamicDocumentLJLJJL = LJLJJL();
        if (dynamicDocumentLJLJJL != null) {
            interfaceC893320YuN = dynamicDocumentLJLJJL.g;
        } else {
            interfaceC893320YuN = null;
        }
        return interfaceC893320YuN instanceof MixCardLayoutProvider;
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.mix.SearchCommonCard, X.AbstractC887460Ykv, com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard
    public final void onViewRecycled() throws JSONException {
        super.onViewRecycled();
        LJLJJLL().onViewRecycled();
        C894160Yvj c894160Yvj = LJLJJLL().i.i;
        if (c894160Yvj != null) {
            c894160Yvj.LJIILJJIL(this);
        }
    }

    @Override // X.InterfaceC880970YaS
    public final void LJIJ() {
        Object next;
        Iterator<T> it = LJLJJLL().h.f12103m.LJI().iterator();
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
        Object obj;
        Object next;
        DynamicDocument dynamicDocument;
        C0ZHL c0zhl = (C0ZHL) this.z.LIZLLL(C0ZHL.class);
        if (c0zhl != null && (c874120YAt = c0zhl.LIZLLL) != null) {
            Iterator<T> it = c874120YAt.LIZIZ().iterator();
            while (true) {
                obj = null;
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
            if (next instanceof C895480Yxr) {
                obj = next;
            }
            C895480Yxr c895480Yxr = (C895480Yxr) obj;
            if (c895480Yxr != null && (dynamicDocument = c895480Yxr.e) != null) {
                return dynamicDocument;
            }
        }
        return (DynamicDocument) this.z.LIZLLL(DynamicDocument.class);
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
        LJLJJLL().z0(trigger);
    }

    @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
    public final String shouldRedirectImageUrl(String str) {
        return IAnnieXLifeCycle.DefaultImpls.shouldRedirectImageUrl(this, str);
    }

    @Override // X.InterfaceC880970YaS
    public final void LIZJ(int i) {
        Object next;
        Iterator<T> it = LJLJJLL().h.f12103m.LJI().iterator();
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
        LogPbBean logPbBean = model.getLogPbBean();
        if (logPbBean != null && dynamicCardData2 != null) {
            dynamicCardData2.setLogPbBean(logPbBean);
        }
        if (LJLJL() && dynamicCardData2 != null) {
            dynamicCardData2.setRank(getBindPosition());
        }
        return dynamicCardData2;
    }

    @Override // com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard
    public final JSONObject onParseLog(FeedStructModel model) {
        SearchResultParam searchResultParamLJIIIZ;
        C893390YuU c893390YuU;
        InterfaceC892010YsG interfaceC892010YsG;
        SearchResultParam searchResultParamLJIIIZ2;
        Intrinsics.checkNotNullParameter(model, "model");
        JSONObject jSONObjectOnParseLog = super.onParseLog(model);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        String strLIZ = C0YYL.LIZ(this.z);
        if (strLIZ != null) {
            linkedHashMap.put("extra_enter_from", strLIZ);
        }
        C0ZHL c0zhl = (C0ZHL) this.z.LIZLLL(C0ZHL.class);
        String searchFrom = null;
        if (c0zhl != null && (searchResultParamLJIIIZ2 = C897930Z4i.LJIIIZ(c0zhl)) != null) {
            linkedHashMap.put("search_result_params", searchResultParamLJIIIZ2);
        }
        DynamicDocument dynamicDocumentLJLJJL = LJLJJL();
        if (dynamicDocumentLJLJJL != null && (c893390YuU = dynamicDocumentLJLJJL.c) != null && (interfaceC892010YsG = c893390YuU.LJIILL) != null) {
            interfaceC892010YsG.LIZ(linkedHashMap, jSONObjectOnParseLog);
        }
        if (jSONObjectOnParseLog.opt("search_type") == null) {
            SearchJson searchJson = SearchJson.LIZ;
            String str = this.C;
            searchJson.getClass();
            SearchJson.LJFF(jSONObjectOnParseLog, "search_type", str);
        }
        if (jSONObjectOnParseLog.opt("search_source") == null) {
            SearchJson searchJson2 = SearchJson.LIZ;
            C0ZHL c0zhl2 = (C0ZHL) this.z.LIZLLL(C0ZHL.class);
            if (c0zhl2 != null && (searchResultParamLJIIIZ = C897930Z4i.LJIIIZ(c0zhl2)) != null) {
                searchFrom = searchResultParamLJIIIZ.getSearchFrom();
            }
            searchJson2.getClass();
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
        LJLJJLL().i.sendEvent(name, params);
    }

    /* JADX WARN: Removed duplicated region for block: B:216:0x0430 A[PHI: r0
      0x0430: PHI (r0v91 java.lang.String) = (r0v90 java.lang.String), (r0v93 java.lang.String) binds: [B:214:0x042d, B:196:0x03b8] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onBindData(java.lang.Object r15, org.json.JSONObject r16) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 1245
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.search.cachalot.factory.dynamic.CachalotDynamicCardUnion.onBindData(java.lang.Object, org.json.JSONObject):void");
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
    public CachalotDynamicCardUnion(CachalotContext cachalotContext, ViewGroup parent, String str) {
        super(parent, cachalotContext);
        Intrinsics.checkNotNullParameter(cachalotContext, "cachalotContext");
        Intrinsics.checkNotNullParameter(parent, "parent");
        this.z = cachalotContext;
        this.A = str;
        this.B = "DynamicCardUnion";
        this.C = cachalotContext.LIZIZ;
        this.D = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new ALambdaS852S0100000_21(this, 873));
        this.E = LazyKt__LazyJVMKt.lazy(AFLambdaS319S0000000_21.get$arr$(471));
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
