package com.ss.android.ugc.aweme.search.cachalot.factory.dynamic;

import X.C0ZHL;
import X.C874120YAt;
import X.C891880Ys3;
import X.C893560Yul;
import X.C893910YvK;
import X.C895480Yxr;
import X.InterfaceC889970Yoy;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.internal.LinkedTreeMap;
import com.ss.android.ugc.aweme.discover.mixfeed.DynamicPatch;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.mix.SearchCommonCard;
import com.ss.android.ugc.aweme.search.abtest.settings.SearchLynxCardPreferWhichRank;
import com.ss.android.ugc.aweme.search.dynamic.base.model.DynamicCardData;
import com.ss.android.ugc.aweme.search.dynamic.core.DynamicCardContext;
import com.ss.android.ugc.aweme.search.dynamic.core.DynamicCardEngine;
import com.ss.android.ugc.aweme.search.dynamic.core.DynamicDocument;
import com.ss.ugc.android.cachalot.core.CachalotContext;
import com.ss.ugc.android.cachalot.core.model.BusinessDataItem;
import com.ss.ugc.android.cachalot.core.model.FeedStructModel;
import com.ss.ugc.android.cachalot.core.model.RenderInfoItem;
import com.ss.ugc.android.cachalot.core.monitor.CachalotEvent;
import com.ss.ugc.android.cachalot.core.renderpipeline.RenderPipelineManager;
import java.util.Iterator;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.ReplaceWith;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

@Deprecated(message = "新版容器化下废弃", replaceWith = @ReplaceWith(expression = "CachalotDynamicCardUnion", imports = {}))
/* loaded from: classes15.dex */
public final class VerticalCachalotDynamicCard extends SearchCommonCard<DynamicCardData> implements InterfaceC889970Yoy {
    public final String A;
    public final String B;
    public final Lazy C;
    public final CachalotContext z;

    @Override // X.InterfaceC889970Yoy
    public final DynamicCardContext LJIIJJI() {
        return LJLJL().h;
    }

    @Override // X.InterfaceC889970Yoy
    public final DynamicCardEngine LJLILLLLZI() {
        return LJLJL().i;
    }

    @Override // com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard
    public final void afterAsyncBind() {
        LJLJL().LLI();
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
        return (C893560Yul) this.C.getValue();
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.mix.SearchCommonCard, X.AbstractC887460Ykv, com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard
    public final void onViewRecycled() throws JSONException {
        super.onViewRecycled();
        LJLJL().onViewRecycled();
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

    public final int LJLJJLL(JSONObject jSONObject) {
        int iJ2 = LJLJL().j2();
        if (iJ2 == -1) {
            iJ2 = getBindPosition();
        }
        if (!SearchLynxCardPreferWhichRank.LIZ()) {
            return jSONObject.optInt("rank", iJ2);
        }
        return iJ2;
    }

    @Override // com.ss.ugc.android.cachalot.common.renderpipeline.AbstractCachalotCard, com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard
    public final Object onParseData(FeedStructModel model) {
        Object data;
        Object objFromJson;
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
        if (dynamicCardData2 != null) {
            RenderInfoItem renderInfoItem = model.getRenderInfoItem();
            if (renderInfoItem != null && (jsonObjectLIZ = renderInfoItem.LIZ()) != null) {
                C891880Ys3.LIZ(jsonObjectLIZ, dynamicCardData2);
            }
            dynamicCardData2.setLogPbBean(model.getLogPbBean());
        }
        return dynamicCardData2;
    }

    /* JADX WARN: Removed duplicated region for block: B:113:0x01f0  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0215  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x021f  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0229  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0235  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x02db  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x02ec  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x02ef  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x02f2  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00dc  */
    @Override // com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final org.json.JSONObject onParseLog(com.ss.ugc.android.cachalot.core.model.FeedStructModel r13) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 831
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.search.cachalot.factory.dynamic.VerticalCachalotDynamicCard.onParseLog(com.ss.ugc.android.cachalot.core.model.FeedStructModel):org.json.JSONObject");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VerticalCachalotDynamicCard(CachalotContext cachalotContext, ViewGroup parent) {
        super(parent, cachalotContext);
        Intrinsics.checkNotNullParameter(cachalotContext, "cachalotContext");
        Intrinsics.checkNotNullParameter(parent, "parent");
        this.z = cachalotContext;
        this.A = "VerticalCachalotDynamicCard";
        this.B = cachalotContext.LIZIZ;
        this.C = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new ALambdaS852S0100000_21(this, 876));
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:145:0x02e0 A[PHI: r0
      0x02e0: PHI (r0v121 java.lang.String) = (r0v120 java.lang.String), (r0v123 java.lang.String) binds: [B:143:0x02dd, B:136:0x02c8] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0078 A[PHI: r7
      0x0078: PHI (r7v5 java.lang.String) = 
      (r7v0 java.lang.String)
      (r7v0 java.lang.String)
      (r7v0 java.lang.String)
      (r7v1 java.lang.String)
      (r7v0 java.lang.String)
      (r7v0 java.lang.String)
     binds: [B:20:0x0075, B:251:0x0541, B:237:0x04ca, B:174:0x0386, B:171:0x0376, B:156:0x0302] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:243:0x04d5 A[PHI: r12
      0x04d5: PHI (r12v3 java.lang.String) = (r12v0 java.lang.String), (r12v4 java.lang.String) binds: [B:242:0x04d3, B:240:0x04d0] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:245:0x04d9 A[PHI: r12
      0x04d9: PHI (r12v2 java.lang.String) = (r12v0 java.lang.String), (r12v3 java.lang.String) binds: [B:242:0x04d3, B:244:0x04d7] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Type inference failed for: r23v0, types: [X.0Yup] */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v12, types: [androidx.fragment.app.FragmentActivity] */
    /* JADX WARN: Type inference failed for: r5v31 */
    @Override // com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onBindData(java.lang.Object r26, org.json.JSONObject r27) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 1418
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.search.cachalot.factory.dynamic.VerticalCachalotDynamicCard.onBindData(java.lang.Object, org.json.JSONObject):void");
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
}
