package com.ss.android.ugc.aweme.sdk.wallet.module.pay;

import X.InterfaceC19857112fu;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.base.TerminalMonitor;
import com.ss.android.ugc.aweme.sdk.wallet.app.WXOrderInfo;
import com.ss.android.ugc.aweme.sdk.wallet.app.WalletSDKContext;
import com.tencent.mm.opensdk.modelpay.PayReq;
import com.tencent.mm.opensdk.openapi.IWXAPI;
import com.xiaomi.mipush.sdk.Constants;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public class WXPay implements IPay {
    public static WXPayResultCallback sPayResultCallback;

    public interface WXPayResultCallback {
        void onPayResult(int i, String str);
    }

    @Override // com.ss.android.ugc.aweme.sdk.wallet.module.pay.IPay
    public void checkOrderStatus() {
    }

    @Override // com.ss.android.ugc.aweme.sdk.wallet.module.pay.IPay
    public void createOrder() {
    }

    public static WXPayResultCallback getWXPayResultCallback() {
        return sPayResultCallback;
    }

    private void createCallback(final InterfaceC19857112fu interfaceC19857112fu) {
        sPayResultCallback = new WXPayResultCallback() { // from class: com.ss.android.ugc.aweme.sdk.wallet.module.pay.WXPay.1
            @Override // com.ss.android.ugc.aweme.sdk.wallet.module.pay.WXPay.WXPayResultCallback
            public void onPayResult(int i, String str) throws JSONException {
                WXPay.sPayResultCallback = null;
                try {
                    JSONObject jSONObject = new JSONObject();
                    if (i != 0) {
                        jSONObject.put("code", 0);
                        if (i == -2) {
                            jSONObject.put("message", "支付取消");
                        } else {
                            jSONObject.put("message", "支付失败");
                        }
                    } else {
                        jSONObject.put("code", 1);
                        jSONObject.put("message", "支付成功");
                    }
                    TerminalMonitor.monitorStatusRate("aweme_live_charge_status", i, jSONObject);
                    jSONObject.put("order_id", str);
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("type", "weixin");
                    jSONObject2.put("args", jSONObject);
                    interfaceC19857112fu.onSuccess(jSONObject2);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sd.wal.mod.pay1.WXPay$1", "onPayResult", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    interfaceC19857112fu.onFail(e);
                }
            }
        };
    }

    public static boolean isAvailable(IWXAPI iwxapi) {
        if (iwxapi.getWXAppSupportAPI() >= 570425345) {
            return true;
        }
        return false;
    }

    private boolean callWXPay(WXOrderInfo wXOrderInfo, IWXAPI iwxapi) {
        if (wXOrderInfo == null || iwxapi == null) {
            return false;
        }
        if (!iwxapi.isWXAppInstalled()) {
            UIUtils.displayToast(AppContextManager.INSTANCE.getApplicationContext(), "微信未安装!");
            return false;
        }
        if (!isAvailable(iwxapi)) {
            return false;
        }
        PayReq payReq = new PayReq();
        payReq.appId = wXOrderInfo.getWXAppId();
        payReq.partnerId = wXOrderInfo.getWXPartnerId();
        payReq.prepayId = wXOrderInfo.getWXPrePayId();
        payReq.packageValue = "Sign=WXPay";
        payReq.nonceStr = wXOrderInfo.getWXNonceString();
        payReq.timeStamp = wXOrderInfo.getWXTimeStamp();
        payReq.sign = wXOrderInfo.getWXSign();
        return iwxapi.sendReq(payReq);
    }

    @Override // com.ss.android.ugc.aweme.sdk.wallet.module.pay.IPay
    public boolean pay(JSONObject jSONObject, InterfaceC19857112fu interfaceC19857112fu) {
        WXOrderInfo wXOrderInfo = new WXOrderInfo();
        wXOrderInfo.mWXAppId = jSONObject.optString(Constants.APP_ID);
        wXOrderInfo.mWXPrePayId = jSONObject.optString("prepay_id");
        wXOrderInfo.mWXTimeStamp = jSONObject.optString("timestamp");
        wXOrderInfo.mWXNonceString = jSONObject.optString("nonce_str");
        wXOrderInfo.mOrderId = jSONObject.optString("order_id");
        wXOrderInfo.mWXPartnerId = jSONObject.optString("partner_id");
        wXOrderInfo.mWXSign = jSONObject.optString("sign");
        WalletSDKContext.getInstance().setCurrentOrderId(wXOrderInfo.mOrderId);
        createCallback(interfaceC19857112fu);
        return callWXPay(wXOrderInfo, WalletSDKContext.getInstance().createWXAPI(AppContextManager.INSTANCE.getApplicationContext()));
    }
}
