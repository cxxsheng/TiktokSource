package com.ss.android.ugc.aweme.search.cachalot.factory.dynamic;

import X.AbstractC893690Yuy;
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
public final class CachalotDynamicCard extends AbstractC893690Yuy<DynamicCardData> implements InterfaceC889970Yoy {
    public final CachalotContext b;
    public final String c;
    public final String d;
    public final Lazy e;
    public final View f;

    @Override // com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard
    public final View getView() {
        return this.f;
    }

    @Override // X.InterfaceC889970Yoy
    public final DynamicCardContext LJIIJJI() {
        return LJJLIIIJJIZ().h;
    }

    @Override // X.InterfaceC889970Yoy
    public final DynamicCardEngine LJLILLLLZI() {
        return LJJLIIIJJIZ().i;
    }

    @Override // com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard
    public final void afterAsyncBind() {
        LJJLIIIJJIZ().LLI();
    }

    public final C893560Yul LJJLIIIJJIZ() {
        return (C893560Yul) this.e.getValue();
    }

    @Override // com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard
    public final void onViewRecycled() throws JSONException {
        super.onViewRecycled();
        LJJLIIIJJIZ().onViewRecycled();
    }

    public final DynamicDocument LJJLIIIJILLIZJL() {
        C874120YAt c874120YAt;
        Object obj;
        Object next;
        DynamicDocument dynamicDocument;
        C0ZHL c0zhl = (C0ZHL) this.b.LIZLLL(C0ZHL.class);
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
        return (DynamicDocument) this.b.LIZLLL(DynamicDocument.class);
    }

    public final int LJJLIIIJJI(JSONObject jSONObject) {
        int iJ2 = LJJLIIIJJIZ().j2();
        if (iJ2 == -1) {
            iJ2 = getBindPosition();
        }
        if (!SearchLynxCardPreferWhichRank.LIZ()) {
            return jSONObject.optInt("rank", iJ2);
        }
        return iJ2;
    }

    @Override // com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard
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

    /* JADX WARN: Removed duplicated region for block: B:124:0x020a  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x020c  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x020f  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x015c  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0181  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x018b  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0195  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x01a1  */
    @Override // com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final org.json.JSONObject onParseLog(com.ss.ugc.android.cachalot.core.model.FeedStructModel r12) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 604
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.search.cachalot.factory.dynamic.CachalotDynamicCard.onParseLog(com.ss.ugc.android.cachalot.core.model.FeedStructModel):org.json.JSONObject");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CachalotDynamicCard(CachalotContext cachalotContext, ViewGroup parent) {
        super(cachalotContext);
        Intrinsics.checkNotNullParameter(cachalotContext, "cachalotContext");
        Intrinsics.checkNotNullParameter(parent, "parent");
        this.b = cachalotContext;
        this.c = "CachalotDynamicCard";
        this.d = cachalotContext.LIZIZ;
        this.e = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new ALambdaS852S0100000_21(this, 872));
        View itemView = LJJLIIIJJIZ().itemView;
        Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
        this.f = itemView;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:166:0x0317 A[PHI: r0
      0x0317: PHI (r0v107 java.lang.String) = (r0v106 java.lang.String), (r0v109 java.lang.String) binds: [B:164:0x0314, B:157:0x02ff] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0075 A[PHI: r6
      0x0075: PHI (r6v5 java.lang.String) = 
      (r6v0 java.lang.String)
      (r6v0 java.lang.String)
      (r6v1 java.lang.String)
      (r6v0 java.lang.String)
      (r6v0 java.lang.String)
     binds: [B:20:0x0072, B:259:0x050d, B:196:0x03c9, B:193:0x03bb, B:178:0x0347] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:265:0x0518 A[PHI: r13
      0x0518: PHI (r13v3 java.lang.String) = (r13v0 java.lang.String), (r13v4 java.lang.String) binds: [B:264:0x0516, B:262:0x0513] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:267:0x051c A[PHI: r13
      0x051c: PHI (r13v2 java.lang.String) = (r13v0 java.lang.String), (r13v3 java.lang.String) binds: [B:264:0x0516, B:266:0x051a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00b6 A[PHI: r2 r3
      0x00b6: PHI (r2v36 java.lang.String) = (r2v41 java.lang.String), (r2v42 java.lang.String) binds: [B:39:0x00b4, B:37:0x00b1] A[DONT_GENERATE, DONT_INLINE]
      0x00b6: PHI (r3v7 int) = (r3v12 int), (r3v13 int) binds: [B:39:0x00b4, B:37:0x00b1] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00bc A[PHI: r2 r3
      0x00bc: PHI (r2v40 java.lang.String) = (r2v36 java.lang.String), (r2v41 java.lang.String) binds: [B:41:0x00ba, B:39:0x00b4] A[DONT_GENERATE, DONT_INLINE]
      0x00bc: PHI (r3v11 int) = (r3v7 int), (r3v12 int) binds: [B:41:0x00ba, B:39:0x00b4] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00bf A[PHI: r1 r2 r3
      0x00bf: PHI (r1v25 java.lang.String) = (r1v22 java.lang.String), (r1v26 java.lang.String) binds: [B:41:0x00ba, B:43:0x00bd] A[DONT_GENERATE, DONT_INLINE]
      0x00bf: PHI (r2v39 java.lang.String) = (r2v36 java.lang.String), (r2v40 java.lang.String) binds: [B:41:0x00ba, B:43:0x00bd] A[DONT_GENERATE, DONT_INLINE]
      0x00bf: PHI (r3v10 int) = (r3v7 int), (r3v11 int) binds: [B:41:0x00ba, B:43:0x00bd] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00c3 A[PHI: r1 r2 r3
      0x00c3: PHI (r1v23 java.lang.String) = (r1v25 java.lang.String), (r1v26 java.lang.String) binds: [B:45:0x00c1, B:43:0x00bd] A[DONT_GENERATE, DONT_INLINE]
      0x00c3: PHI (r2v37 java.lang.String) = (r2v39 java.lang.String), (r2v40 java.lang.String) binds: [B:45:0x00c1, B:43:0x00bd] A[DONT_GENERATE, DONT_INLINE]
      0x00c3: PHI (r3v8 int) = (r3v10 int), (r3v11 int) binds: [B:45:0x00c1, B:43:0x00bd] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Type inference failed for: r17v0, types: [X.0Yup] */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v12, types: [androidx.fragment.app.FragmentActivity] */
    /* JADX WARN: Type inference failed for: r2v44 */
    @Override // com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onBindData(java.lang.Object r20, org.json.JSONObject r21) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 1426
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.search.cachalot.factory.dynamic.CachalotDynamicCard.onBindData(java.lang.Object, org.json.JSONObject):void");
    }

    @Override // com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard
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
