package com.ss.android.ugc.aweme.commerce.v5;

import X.AbstractC1506330pC0;
import X.InterfaceC537170KvI;
import android.app.Activity;
import android.content.Context;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.ec.host.api.core.api.IECBulletService;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.android.ec.sdk.ECSdkExtensionsKt;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.ss.android.ugc.aweme.bullet.utils.DefaultPathUtils;
import kotlin.jvm.internal.AFLambdaS389S0000000_31;
import kotlin.jvm.internal.ALambdaS909S0100000_25;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public final class OpenPanelMethod extends AbstractC1506330pC0 {
    public final String a;

    @Override // X.AbstractC1506330pC0, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
    public final String getName() {
        return this.a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OpenPanelMethod(ContextProviderFactory contextProviderFactory) {
        super(contextProviderFactory);
        Intrinsics.checkNotNullParameter(contextProviderFactory, "contextProviderFactory");
        this.a = "openPanel";
    }

    @Override // X.AbstractC1506330pC0
    public final void handle(JSONObject params, InterfaceC537170KvI iReturn) throws JSONException {
        IECBulletService iECBulletService;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(iReturn, "iReturn");
        Context context = getContext();
        if (!(context instanceof Activity)) {
            context = null;
        }
        String strOptString = params.optString("schema");
        JSONObject jSONObjectOptJSONObject = params.optJSONObject("params");
        int iOptInt = params.optInt("type", 0);
        int iOptInt2 = params.optInt("trigger_origin", 0);
        boolean zOptBoolean = params.optBoolean("show_close");
        int iOptInt3 = params.optInt("height", 0);
        String strOptString2 = params.optString("mask_color", "#00000000");
        boolean zOptBoolean2 = params.optBoolean("close_by_mask");
        boolean zOptBoolean3 = params.optBoolean("close_by_gesture");
        JSONObject jSONObjectOptJSONObject2 = params.optJSONObject("keyboard_style");
        JSONObject jSONObjectOptJSONObject3 = params.optJSONObject("style");
        boolean zOptBoolean4 = params.optBoolean("block_back_press", false);
        boolean zOptBoolean5 = params.optBoolean("listen_keyboard", false);
        String strOptString3 = params.optString("origin_container_id");
        if (DefaultPathUtils.INSTANCE.isNotNullOrEmpty(strOptString)) {
            if (context != null && (iECBulletService = ECSdkExtensionsKt.getIECBulletService(ECSdk.INSTANCE)) != null) {
                Intrinsics.checkNotNull(strOptString);
                int iDip2Px = (int) UIUtils.dip2Px(context, iOptInt3);
                Intrinsics.checkNotNull(strOptString2);
                Intrinsics.checkNotNull(strOptString3);
                iECBulletService.showBulletPanel(context, strOptString, jSONObjectOptJSONObject, iOptInt, iOptInt2, zOptBoolean, iDip2Px, strOptString2, zOptBoolean2, zOptBoolean3, jSONObjectOptJSONObject2, jSONObjectOptJSONObject3, zOptBoolean4, zOptBoolean5, strOptString3, new ALambdaS909S0100000_25(iReturn, 63), AFLambdaS389S0000000_31.get$arr$(96));
                return;
            }
            return;
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("code", -1);
        iReturn.onRawSuccess(jSONObject);
    }
}
