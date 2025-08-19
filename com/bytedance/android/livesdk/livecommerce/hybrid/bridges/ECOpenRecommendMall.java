package com.bytedance.android.livesdk.livecommerce.hybrid.bridges;

import android.content.Context;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.bcm.api.model.BcmParams;
import com.bytedance.android.btm.api.model.BtmModel;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.ec.core.utils.BtmUtilsKt;
import com.bytedance.android.ec.host.api.hybrid.ECBaseBridgeMethod;
import com.bytedance.android.livesdk.livecommerce.utils.UtilityKotlinExtentionsKt;
import kotlin.jvm.internal.ALambdaS590S0200000_14;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public final class ECOpenRecommendMall extends ECBaseBridgeMethod {
    public final String a = "ecOpenRecommendMall";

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
        boolean z;
        String strLIZIZ;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(iReturn, "iReturn");
        String strOptString = params.optString("btm");
        String strOptString2 = params.optString("bcm");
        Context context = getContext();
        String strOptString3 = params.optString("mallScheme");
        Intrinsics.checkNotNull(strOptString3);
        if (strOptString3.length() > 0) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            strOptString3 = null;
        }
        BtmModel btmModelLJ = BtmUtilsKt.LJ(PageFinder.via(getECBaseBridgeExtraParams().getHybridView()), strOptString, BcmParams.Companion.fromJSON(strOptString2));
        if (strOptString3 != null) {
            strLIZIZ = BtmUtilsKt.LIZIZ(strOptString3, btmModelLJ);
        } else {
            strLIZIZ = null;
        }
        if (UtilityKotlinExtentionsKt.LIZLLL(context, strLIZIZ, new ALambdaS590S0200000_14(params, iReturn, 0)) == null) {
            iReturn.onFailed(0, null);
        }
    }
}
