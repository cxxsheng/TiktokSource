package com.ss.android.ugc.aweme.commerce.sdk.hybrid.jsb;

import X.AbstractC20844716ao;
import X.C1788870wXi;
import X.C20844516am;
import X.C20844916aq;
import X.C2325121Ft5;
import X.C434901fs;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.ec.host.api.hybrid.ECBaseBridgeMethod;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.commerce.sdk.aiassistant.middle.history.SaveHistoryMiddleware;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import kotlin.jvm.internal.ALambdaS145S0201000_35;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes38.dex */
public final class ECShoppingGuideQueryDataMethod extends ECBaseBridgeMethod {
    public final String a = "shoppingGuideQueryData";

    @Override // com.bytedance.android.ec.host.api.hybrid.ECBaseBridgeMethod, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.ec.model.hybrid.IECBridgeMethod
    public final String getName() {
        return this.a;
    }

    @Override // com.bytedance.android.ec.host.api.hybrid.ECBaseBridgeMethod
    public final void handle(JSONObject params, ECBaseBridgeMethod.IReturn iReturn) {
        int iOptInt;
        String strOptString;
        int iOptInt2;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(iReturn, "iReturn");
        JSONObject jSONObjectOptJSONObject = params.optJSONObject("params");
        if (jSONObjectOptJSONObject != null) {
            iOptInt = jSONObjectOptJSONObject.optInt("scene_type", -1);
        } else {
            iOptInt = -1;
        }
        String strOptString2 = null;
        if (jSONObjectOptJSONObject != null) {
            strOptString = jSONObjectOptJSONObject.optString("message_id");
        } else {
            strOptString = null;
        }
        int iOptInt3 = 0;
        if (jSONObjectOptJSONObject != null) {
            iOptInt2 = jSONObjectOptJSONObject.optInt("start_index", 0);
            iOptInt3 = jSONObjectOptJSONObject.optInt("sort_type", 0);
        } else {
            iOptInt2 = 0;
        }
        int iOptInt4 = UserPublishActiveness.INVALID_VALUE;
        if (jSONObjectOptJSONObject != null) {
            iOptInt4 = jSONObjectOptJSONObject.optInt("length", UserPublishActiveness.INVALID_VALUE);
        }
        if (jSONObjectOptJSONObject != null) {
            strOptString2 = jSONObjectOptJSONObject.optString("agent_name", "ai_helper");
        }
        AbstractC20844716ao abstractC20844716aoLIZ = C20844516am.LIZ(strOptString2);
        if (abstractC20844716aoLIZ == null) {
            abstractC20844716aoLIZ = C20844916aq.LJIIIZ;
        }
        if (iOptInt4 > 0 && iOptInt2 >= 0) {
            SaveHistoryMiddleware saveHistoryMiddleware = new SaveHistoryMiddleware(new C2325121Ft5(abstractC20844716aoLIZ.LJII, C434901fs.LIZ(abstractC20844716aoLIZ.LIZLLL)), new C1788870wXi(abstractC20844716aoLIZ.LJI));
            saveHistoryMiddleware.LIZIZ(strOptString, iOptInt, iOptInt2, iOptInt4, iOptInt3, new ALambdaS145S0201000_35(iOptInt, iReturn, saveHistoryMiddleware, 2));
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("startIndex(");
        sb.append(iOptInt2);
        sb.append(") must >= 0 and length(");
        sb.append(iOptInt4);
        sb.append(") must > 0");
        iReturn.onFailed(-1, StringBuilderCache.release(sb));
    }
}
