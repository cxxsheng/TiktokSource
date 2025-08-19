package com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.featurecenter;

import X.C0ZHL;
import X.C1211140hVt;
import X.C1212880hYh;
import X.C1213000hYt;
import X.C1213020hYv;
import X.C1213180hZB;
import X.C403680FlT;
import X.C897930Z4i;
import X.InterfaceC1213200hZD;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.search.smart.api.IFeatureCenter;
import com.ss.android.ugc.aweme.search.smart.api.IFeaturePool;
import com.ss.android.ugc.aweme.search.smart.common.utils.SearchSmartTools;
import com.ss.android.ugc.aweme.search.smart.rerank.CheckStatus;
import com.ss.android.ugc.aweme.search.smart.rerank.experiment.SearchBaseFeatureClientExp;
import com.ss.android.ugc.aweme.search.smart.rerank.experiment.SearchCommonBaseFeatureModel;
import com.ss.android.ugc.aweme.search.smart.rerank.strategy.SearchSmartTrigger;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.UUID;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes20.dex */
public final class SearchBaseFeatureDepend implements InterfaceC1213200hZD {
    public final C0ZHL a;
    public final Lazy b;
    public long c;

    @Override // X.InterfaceC1213200hZD
    public final void LIZ() {
    }

    @Override // X.InterfaceC1213200hZD
    public final void LIZJ() {
    }

    @Override // X.InterfaceC1213200hZD
    public final C1213020hYv LIZLLL() {
        return null;
    }

    @Override // X.InterfaceC1213200hZD
    public final LifecycleOwner getLifeCycleOwner() {
        return this.a.LIZIZ;
    }

    public final IFeatureCenter LJIIIZ() {
        return (IFeatureCenter) this.b.getValue();
    }

    @Override // X.InterfaceC1213200hZD
    public final void onSuccess() {
        Lazy lazy = SearchSmartTools.LIZ;
        if (SearchSmartTools.LIZ() && SearchSmartTools.LIZ()) {
            SearchSmartTools.LIZIZ("智能预基础特征算法包执行成功", false, true);
        }
    }

    public SearchBaseFeatureDepend(C0ZHL moduleContext) {
        Intrinsics.checkNotNullParameter(moduleContext, "moduleContext");
        this.a = moduleContext;
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 170));
    }

    @Override // X.InterfaceC1213200hZD
    public final CheckStatus LJFF(C1213000hYt searchSmartContext) {
        Intrinsics.checkNotNullParameter(searchSmartContext, "searchSmartContext");
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - this.c >= ((SearchCommonBaseFeatureModel) SearchBaseFeatureClientExp.LIZIZ.getValue()).getIntervalDuration()) {
            this.c = jCurrentTimeMillis;
            return CheckStatus.INTERMEDIATE_ALLOW;
        }
        return CheckStatus.FORBIDDEN_BY_INTERVAL;
    }

    @Override // X.InterfaceC1213200hZD
    public final C1213000hYt LIZIZ(String triggerSource) {
        String str;
        IFeaturePool commonFeaturePool;
        IFeaturePool commonFeaturePool2;
        Intrinsics.checkNotNullParameter(triggerSource, "triggerSource");
        String businessName = ((SearchCommonBaseFeatureModel) SearchBaseFeatureClientExp.LIZIZ.getValue()).getBusinessName();
        if (businessName == null) {
            businessName = "";
        }
        IFeatureCenter iFeatureCenterLJIIIZ = LJIIIZ();
        String str2 = null;
        if (iFeatureCenterLJIIIZ != null && (commonFeaturePool2 = iFeatureCenterLJIIIZ.getCommonFeaturePool()) != null) {
            str = (String) commonFeaturePool2.getFeatureAsClass("search_source");
        } else {
            str = null;
        }
        String strLJFF = C897930Z4i.LJFF(this.a);
        IFeatureCenter iFeatureCenterLJIIIZ2 = LJIIIZ();
        if (iFeatureCenterLJIIIZ2 != null && (commonFeaturePool = iFeatureCenterLJIIIZ2.getCommonFeaturePool()) != null) {
            str2 = (String) commonFeaturePool.getFeatureAsClass("search_id");
        }
        C1212880hYh c1212880hYh = new C1212880hYh(businessName, str, strLJFF, str2);
        String str3 = c1212880hYh.LIZ;
        long jCurrentTimeMillis = System.currentTimeMillis();
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        C1213000hYt c1213000hYt = new C1213000hYt(str3, triggerSource, jCurrentTimeMillis, c1212880hYh, string);
        c1213000hYt.LJI = "general_search";
        c1213000hYt.LJFF = "calculate_feature";
        return c1213000hYt;
    }

    @Override // X.InterfaceC1213200hZD
    public final JSONObject LJI(C1213000hYt searchSmartContext) {
        JsonObject jsonObject;
        IFeaturePool commonFeaturePool;
        Intrinsics.checkNotNullParameter(searchSmartContext, "searchSmartContext");
        JSONObject jSONObject = new JSONObject();
        try {
            LJIIIIZZ(jSONObject);
            IFeatureCenter iFeatureCenterLJIIIZ = LJIIIZ();
            if (iFeatureCenterLJIIIZ != null && (commonFeaturePool = iFeatureCenterLJIIIZ.getCommonFeaturePool()) != null) {
                jsonObject = (JsonObject) commonFeaturePool.getFeatureAsClass("query_info");
            } else {
                jsonObject = null;
            }
            jSONObject.putOpt("query_info", jsonObject);
            LJII(searchSmartContext, jSONObject);
            Result.m1866constructorimpl(Unit.INSTANCE);
            return jSONObject;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.d.ui.fee1.mod1.pag.mod.fea4.SearchBaseFeatureDepend", "gald", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
            return jSONObject;
        }
    }

    public final void LJIIIIZZ(JSONObject jSONObject) throws JSONException {
        C403680FlT c403680FlT;
        List<C1211140hVt> listLIZ;
        Object objPut;
        IFeaturePool commonFeaturePool;
        IFeatureCenter iFeatureCenterLJIIIZ = LJIIIZ();
        if (iFeatureCenterLJIIIZ != null && (commonFeaturePool = iFeatureCenterLJIIIZ.getCommonFeaturePool()) != null) {
            c403680FlT = (C403680FlT) commonFeaturePool.getFeatureAsClass("cur_page_list_status");
        } else {
            c403680FlT = null;
        }
        HashMap map = new HashMap();
        if (c403680FlT != null && (listLIZ = c403680FlT.LIZ()) != null) {
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLIZ, 10));
            for (C1211140hVt c1211140hVt : listLIZ) {
                String strLIZ = c1211140hVt.LIZ();
                if (strLIZ != null) {
                    objPut = map.put(strLIZ, c1211140hVt);
                } else {
                    objPut = null;
                }
                arrayList.add(objPut);
            }
        }
        jSONObject.putOpt("search_result_list", FormatExtensionKtKt.toJSONObject(map));
    }

    @Override // X.InterfaceC1213200hZD
    public final void onError(int i, String str) {
        Lazy lazy = SearchSmartTools.LIZ;
        if (SearchSmartTools.LIZ()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("智能预基础特征算法包执行出错：errorCode=");
            sb.append(i);
            sb.append(", errorMsg=");
            sb.append(str);
            String strRelease = StringBuilderCache.release(sb);
            if (SearchSmartTools.LIZ()) {
                SearchSmartTools.LIZIZ(strRelease, false, true);
            }
        }
    }

    public final void LJII(C1213000hYt c1213000hYt, JSONObject jSONObject) throws JSONException {
        Object featureAsClass;
        String strLJFF;
        Object featureAsClass2;
        IFeaturePool commonFeaturePool;
        IFeaturePool commonFeaturePool2;
        IFeatureCenter iFeatureCenterLJIIIZ = LJIIIZ();
        String str = null;
        if (iFeatureCenterLJIIIZ != null && (commonFeaturePool2 = iFeatureCenterLJIIIZ.getCommonFeaturePool()) != null) {
            featureAsClass = commonFeaturePool2.getFeatureAsClass("search_id");
        } else {
            featureAsClass = null;
        }
        C0ZHL c0zhl = this.a;
        if (c0zhl != null) {
            strLJFF = C897930Z4i.LJFF(c0zhl);
        } else {
            strLJFF = null;
        }
        IFeatureCenter iFeatureCenterLJIIIZ2 = LJIIIZ();
        if (iFeatureCenterLJIIIZ2 != null && (commonFeaturePool = iFeatureCenterLJIIIZ2.getCommonFeaturePool()) != null) {
            featureAsClass2 = commonFeaturePool.getFeatureAsClass("search_time");
        } else {
            featureAsClass2 = null;
        }
        if (!Intrinsics.areEqual(c1213000hYt.LIZIZ, SearchSmartTrigger.REFRESH.getTrigger()) && !Intrinsics.areEqual(c1213000hYt.LIZIZ, SearchSmartTrigger.PULL_REFRESH.getTrigger())) {
            if (Intrinsics.areEqual(c1213000hYt.LIZIZ, SearchSmartTrigger.LOAD_MORE.getTrigger())) {
                str = "loadmore";
            }
        } else {
            str = "search";
        }
        jSONObject.putOpt("search_id", featureAsClass);
        jSONObject.putOpt("enter_from", strLJFF);
        jSONObject.putOpt("search_time", featureAsClass2);
        if (str != null) {
            jSONObject.putOpt("trigger_source", str);
        }
    }

    @Override // X.InterfaceC1213200hZD
    public final void LJ(JSONObject result, C1213000hYt searchSmartContext, C1213180hZB callback) {
        Intrinsics.checkNotNullParameter(result, "result");
        Intrinsics.checkNotNullParameter(searchSmartContext, "searchSmartContext");
        Intrinsics.checkNotNullParameter(callback, "callback");
        callback.onSuccess();
    }
}
