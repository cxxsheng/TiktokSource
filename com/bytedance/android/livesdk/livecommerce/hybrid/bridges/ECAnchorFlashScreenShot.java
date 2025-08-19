package com.bytedance.android.livesdk.livecommerce.hybrid.bridges;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.ec.host.api.hybrid.ECBaseBridgeMethod;
import com.bytedance.android.ec.sdk.log.ECLogService;
import com.bytedance.android.livesdk.livecommerce.room.controller.ControllerCenter;
import com.bytedance.android.livesdk.livecommerce.room.controller.business.FlashController;
import kotlin.jvm.internal.ALambdaS328S0300000_7;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes53.dex */
public final class ECAnchorFlashScreenShot extends ECBaseBridgeMethod {
    public final String a = "ec.AnchorFlashScreenShot";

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
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(iReturn, "iReturn");
        ECLogService.INSTANCE.tag("ECAnchorFlashScreenShot").d("ECAnchorFlashScreenShot");
        params.optInt("targetSize");
        FlashController flashControllerLJII = ControllerCenter.LJII(params.optString("roomID"), params.optString("roomUniqueKey"));
        flashControllerLJII.LJJIJLIJ(null, new ALambdaS328S0300000_7(this, flashControllerLJII, iReturn, 1));
    }
}
