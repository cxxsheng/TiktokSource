package com.bytedance.android.shopping.hybrid.bridges;

import android.content.Context;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.ec.host.api.hybrid.ECBaseBridgeMethod;
import com.bytedance.android.ec.host.api.service.IECHostService;
import com.bytedance.android.ec.host.api.share.IECSaveQrCodeService;
import com.bytedance.android.ec.sdk.ECSdk;
import kotlin.jvm.internal.ALambdaS583S0200000_7;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes53.dex */
public final class ECSaveQRCodeMethod extends ECBaseBridgeMethod {
    public final String a = "ecSaveQrCode";

    @Override // com.bytedance.android.ec.host.api.hybrid.ECBaseBridgeMethod, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.ec.model.hybrid.IECBridgeMethod
    public final String getName() {
        return this.a;
    }

    @Override // com.bytedance.android.ec.host.api.hybrid.ECBaseBridgeMethod
    public final void handle(JSONObject params, ECBaseBridgeMethod.IReturn iReturn) throws JSONException {
        IECHostService iECHostService;
        IECSaveQrCodeService iECSaveQrCodeService;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(iReturn, "iReturn");
        String strOptString = params.optString("imagePath", "");
        int iOptInt = params.optInt("type", 2);
        if (strOptString != null && strOptString.length() != 0) {
            Context context = getContext();
            if (context != null && (iECHostService = (IECHostService) ECSdk.INSTANCE.getService(IECHostService.class)) != null && (iECSaveQrCodeService = iECHostService.getIECSaveQrCodeService()) != null) {
                iECSaveQrCodeService.saveQrCode(context, strOptString, iOptInt, new ALambdaS583S0200000_7(this, iReturn, 13));
                return;
            }
            return;
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("status", false);
        iReturn.onRawSuccess(jSONObject);
    }
}
