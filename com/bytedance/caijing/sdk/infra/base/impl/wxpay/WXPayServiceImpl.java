package com.bytedance.caijing.sdk.infra.base.impl.wxpay;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.caijing.sdk.infra.base.api.plugin.PlugInWXPayService;
import com.bytedance.caijing.sdk.infra.base.api.wxpay.WXPayService;
import com.bytedance.caijing.sdk.infra.base.core.di.CJServiceManager;
import com.tencent.mm.opensdk.modelbase.BaseResp;
import com.tencent.mm.opensdk.modelbiz.WXLaunchMiniProgram;
import com.tencent.mm.opensdk.modelbiz.WXOpenBusinessWebview;
import com.tencent.mm.opensdk.modelpay.PayReq;
import com.tencent.mm.opensdk.openapi.IWXAPI;
import com.tencent.mm.opensdk.openapi.WXAPIFactory;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes35.dex */
public final class WXPayServiceImpl implements WXPayService {
    @Override // com.bytedance.caijing.sdk.infra.base.api.wxpay.WXPayService
    public final int getWXAppSupportAPI(Object obj) {
        IWXAPI iwxapi;
        if ((obj instanceof IWXAPI) && (iwxapi = (IWXAPI) obj) != null) {
            return iwxapi.getWXAppSupportAPI();
        }
        return 0;
    }

    @Override // com.bytedance.caijing.sdk.infra.base.api.wxpay.WXPayService
    public final boolean isWXAppInstalled(Object obj) {
        IWXAPI iwxapi;
        if ((obj instanceof IWXAPI) && (iwxapi = (IWXAPI) obj) != null) {
            return iwxapi.isWXAppInstalled();
        }
        return false;
    }

    @Override // com.bytedance.caijing.sdk.infra.base.api.wxpay.WXPayService
    public final void receiveMiniAppResp(Object resp) {
        Intrinsics.checkNotNullParameter(resp, "resp");
        PlugInWXPayService plugInWXPayService = (PlugInWXPayService) CJServiceManager.INSTANCE.getService(PlugInWXPayService.class);
        if (plugInWXPayService != null && plugInWXPayService.isMiniAppFromCJ() && (resp instanceof WXLaunchMiniProgram.Resp)) {
            BaseResp baseResp = (BaseResp) resp;
            if (baseResp.getType() == 19) {
                plugInWXPayService.notifyResult(plugInWXPayService.currentMiniAppSession(), String.valueOf(baseResp.errCode));
            }
        }
    }

    @Override // com.bytedance.caijing.sdk.infra.base.api.wxpay.WXPayService
    public final boolean registerApp(Object obj, String str) {
        IWXAPI iwxapi;
        if ((obj instanceof IWXAPI) && (iwxapi = (IWXAPI) obj) != null) {
            return iwxapi.registerApp(str);
        }
        return false;
    }

    @Override // com.bytedance.caijing.sdk.infra.base.api.wxpay.WXPayService
    public final Object getWxApi(Context context, String str) {
        Context applicationContext = null;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        if (context != null) {
            applicationContext = context.getApplicationContext();
        }
        return WXAPIFactory.createWXAPI(applicationContext, str, true);
    }

    @Override // com.bytedance.caijing.sdk.infra.base.api.wxpay.WXPayService
    public final boolean isWXUnInstalled(Context context, String str) {
        Context applicationContext;
        if (context != null) {
            applicationContext = context.getApplicationContext();
        } else {
            applicationContext = null;
        }
        IWXAPI iwxapiCreateWXAPI = WXAPIFactory.createWXAPI(applicationContext, str, true);
        if (iwxapiCreateWXAPI == null || !iwxapiCreateWXAPI.isWXAppInstalled()) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.caijing.sdk.infra.base.api.wxpay.WXPayService
    public final boolean sendMiniAppReq(Object obj, String str, String str2) {
        IWXAPI iwxapi;
        WXLaunchMiniProgram.Req req = new WXLaunchMiniProgram.Req();
        req.userName = str;
        req.path = str2;
        req.miniprogramType = 0;
        if (!(obj instanceof IWXAPI) || (iwxapi = (IWXAPI) obj) == null) {
            return false;
        }
        return iwxapi.sendReq(req);
    }

    @Override // com.bytedance.caijing.sdk.infra.base.api.wxpay.WXPayService
    public final void independentAppSign(Context context, String str, String str2) {
        IWXAPI iwxapi;
        WXOpenBusinessWebview.Req req = new WXOpenBusinessWebview.Req();
        req.businessType = 12;
        HashMap<String, String> map = new HashMap<>();
        Intrinsics.checkNotNull(str);
        map.put("pre_entrustweb_id", str);
        req.queryInfo = map;
        Object wxApi = getWxApi(context, str2);
        if ((wxApi instanceof IWXAPI) && (iwxapi = (IWXAPI) wxApi) != null) {
            iwxapi.sendReq(req);
        }
    }

    @Override // com.bytedance.caijing.sdk.infra.base.api.wxpay.WXPayService
    public final boolean sendReq(Object obj, String str, String str2, String str3, String str4, String timestamp, String str5, String str6) {
        IWXAPI iwxapi;
        Intrinsics.checkNotNullParameter(timestamp, "timestamp");
        PayReq payReq = new PayReq();
        payReq.appId = str;
        payReq.partnerId = str2;
        payReq.prepayId = str3;
        payReq.nonceStr = str4;
        payReq.timeStamp = timestamp;
        payReq.packageValue = str5;
        payReq.sign = str6;
        if ((obj instanceof IWXAPI) && (iwxapi = (IWXAPI) obj) != null) {
            return iwxapi.sendReq(payReq);
        }
        return false;
    }
}
