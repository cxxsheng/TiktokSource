package com.bytedance.android.shopping.anchorv3.repository.api;

import com.bytedance.android.shopping.anchorv3.AnchorV3ParamKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes53.dex */
public final class AnchorV3PromotionRequestParamKt {
    public static final boolean isAdRequest(AnchorV3PromotionRequestParam anchorV3PromotionRequestParam) {
        Intrinsics.checkNotNullParameter(anchorV3PromotionRequestParam, "<this>");
        if (anchorV3PromotionRequestParam.getAggParams() != null) {
            return true;
        }
        return false;
    }

    public static final JSONObject toJSONObject(String str) {
        try {
            if (AnchorV3ParamKt.isNotNullOrEmpty(str)) {
                return new JSONObject(str);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.sh.anc.rep.api.anc115", "tjsonob", "java/lang/Exception", ProfileManager.VERSION);
        }
        return new JSONObject();
    }
}
