package com.minigame.merge.miniapphost.ubasicbase.stark.starksdk.modules;

import X.C0IYB;
import X.C0J88;
import X.C0J8A;
import X.C0J8B;
import X.C0J8E;
import X.C0J8L;
import X.C0J8N;
import X.C0JFO;
import X.C394401Yl;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.unbridge.IBridgeModule;
import com.bytedance.unbridge.UNBridge;
import com.bytedance.unbridge.UNBridgeContext;
import com.bytedance.unbridge.annotation.UNBridgeMethod;
import com.bytedance.unbridge.annotation.UNBridgeParam;
import com.minigame.merge.miniapphost.ubasicbase.ucbase.service.UCPay;
import com.tt.miniapp.jsbridge.JsRuntimeService;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class PayModule implements IBridgeModule {
    public final BdpAppContext LIZ;
    public final List<UNBridgeContext> LIZIZ = new CopyOnWriteArrayList();

    public PayModule(BdpAppContext bdpAppContext) {
        BdpLogger.d("PayModule", "PayModule constructor");
        this.LIZ = bdpAppContext;
    }

    @UNBridgeMethod
    public void ucPayInit(@UNBridgeParam UNBridgeContext uNBridgeContext) throws JSONException {
        BdpLogger.d("PayModule", "ucPayInit");
        LinkedHashSet<String> linkedHashSet = UCPay.LIZ;
        if (Boolean.valueOf(UCPay.LIZIZ(this.LIZ)).booleanValue()) {
            uNBridgeContext.callBackResult(new HashMap());
        } else {
            uNBridgeContext.callBackFailed(-1, "init failed");
        }
    }

    public void callBuyGiftCallback(JSONObject jSONObject) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("callBuyGiftCallback, param-->");
        sb.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
        sb.append(", callbacks count -->");
        sb.append(((CopyOnWriteArrayList) this.LIZIZ).size());
        BdpLogger.d("PayModule", StringBuilderCache.release(sb));
        if (((CopyOnWriteArrayList) this.LIZIZ).size() > 0) {
            Iterator it = ((CopyOnWriteArrayList) this.LIZIZ).iterator();
            while (it.hasNext()) {
                ((UNBridgeContext) it.next()).callBackResult(jSONObject);
            }
            ((CopyOnWriteArrayList) this.LIZIZ).clear();
            return;
        }
        UNBridge.call("onBuyGiftCallback", jSONObject);
    }

    @UNBridgeMethod
    public void onBuyGift(@UNBridgeParam UNBridgeContext uNBridgeContext) throws JSONException {
        String unitySDKVersion;
        BdpLogger.d("PayModule", "onBuyGift");
        try {
            if (C0IYB.LIZ.LIZ(this.LIZ)) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("method", "onBuyGift");
                ((JsRuntimeService) this.LIZ.getService(JsRuntimeService.class)).sendMsgToJsCore("onUNInvoke", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                VersionsModule versionsModule = C0JFO.LJI;
                if (versionsModule != null) {
                    unitySDKVersion = versionsModule.getUnitySDKVersion();
                } else {
                    unitySDKVersion = "";
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("UnitySDKVersion: ");
                sb.append(unitySDKVersion);
                BdpLogger.d("PayModule", StringBuilderCache.release(sb));
                if (C394401Yl.LIZ(unitySDKVersion) == 1) {
                    uNBridgeContext.callBackResult(new JSONObject());
                    return;
                } else {
                    ((CopyOnWriteArrayList) this.LIZIZ).add(uNBridgeContext);
                    return;
                }
            }
            uNBridgeContext.callBackFailed(-1, "init js runtime error", "F");
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.mi.me.min1.ubasicbase.sta.sta2.mod1.pay14", "obuygi", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public void callCSharpGetOrderStatus(String str, String str2) {
        HashMap map = new HashMap();
        map.put("orderNo", str);
        map.put("tradeTime", str2);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("call C# PayService.GetOrderStatus, orderNo: ");
        sb.append(str);
        sb.append(", tradeTime: ");
        sb.append(str2);
        BdpLogger.d("PayModule", StringBuilderCache.release(sb));
        UNBridge.call("PayService.GetOrderStatus", map);
    }

    @UNBridgeMethod
    public void requestGamePayment(@UNBridgeParam UNBridgeContext uNBridgeContext, @UNBridgeParam("param") JSONObject jSONObject) {
        if (jSONObject == null) {
            BdpLogger.e("PayModule", "jsonParams is null");
            uNBridgeContext.callBackFailed(-1, "Invalid params");
        } else {
            C0J8E.LIZ(this.LIZ, true, false, new C0J8A(this, jSONObject, uNBridgeContext));
        }
    }

    @UNBridgeMethod
    public void ucPay(@UNBridgeParam UNBridgeContext uNBridgeContext, @UNBridgeParam("param") JSONObject jSONObject) {
        if (jSONObject == null) {
            BdpLogger.e("PayModule", "jsonParams is null");
            uNBridgeContext.callBackFailed(-1, "Invalid params");
            return;
        }
        try {
            String string = JSONObjectProtectorUtils.getJSONObject(jSONObject, "orderInfo").get("trade_time").toString();
            String param = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("ucPay - tradeTime: ");
            sb.append(string);
            sb.append(" param: ");
            sb.append(param);
            BdpLogger.d("PayModule", StringBuilderCache.release(sb));
            LinkedHashSet<String> linkedHashSet = UCPay.LIZ;
            BdpAppContext bdpAppContext = this.LIZ;
            C0J8B c0j8b = new C0J8B(uNBridgeContext);
            C0J8L c0j8l = new C0J8L(this, string);
            Intrinsics.checkNotNullParameter(param, "param");
            try {
                AtomicInteger atomicInteger = UCPay.LIZIZ;
                int i = atomicInteger.get();
                if (i != 0) {
                    if (i != 1) {
                        if (i == 3) {
                            BdpLogger.i("UCPay", "callback fail for init fail");
                            c0j8b.onFail(-5, "init runtime fail");
                            return;
                        }
                    } else {
                        Object obj = UCPay.LIZJ;
                        synchronized (obj) {
                            BdpLogger.i("UCPay", "wait for js runtime ");
                            obj.wait(2000L);
                        }
                    }
                } else {
                    BdpLogger.i("UCPay", "not init yet,start init ...");
                    UCPay.LIZIZ(bdpAppContext);
                }
                if (atomicInteger.get() == 2) {
                    new C0J88().LIZ(bdpAppContext, param, c0j8b, c0j8l);
                } else {
                    c0j8b.onFail(-5, "init runtime fail");
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.mi.me.min1.ubasicbase.uc.se.ucp1", "ttpay", "java/lang/Exception", ProfileManager.VERSION);
                String message = e.getMessage();
                if (message == null) {
                    message = "";
                }
                c0j8b.onFail(-6, message);
            }
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.mi.me.min1.ubasicbase.sta.sta2.mod1.pay14", "ucpay", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("json param invalid: ");
            sb2.append(e2);
            BdpLogger.e("PayModule", StringBuilderCache.release(sb2));
        }
    }

    @UNBridgeMethod
    public void ucPayOrderStatus(@UNBridgeParam final UNBridgeContext uNBridgeContext, @UNBridgeParam("orderNo") String outOrderNo, @UNBridgeParam("tradeTime") String trade_time, @UNBridgeParam("status") int i) throws JSONException {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ucPayOrderStatus - orderNo: ");
        sb.append(outOrderNo);
        sb.append(", tradeTime: ");
        sb.append(trade_time);
        sb.append(", status: ");
        sb.append(i);
        BdpLogger.d("PayModule", StringBuilderCache.release(sb));
        LinkedHashSet<String> linkedHashSet = UCPay.LIZ;
        BdpAppContext bdpAppContext = this.LIZ;
        C0J8N c0j8n = new C0J8N() { // from class: X.0J8C
            @Override // X.C0J8N
            public final void onSuccess(int i2) throws JSONException {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("sendOrderStatusCode onSuccess, code: ");
                sb2.append(i2);
                BdpLogger.d("PayModule", StringBuilderCache.release(sb2));
                HashMap map = new HashMap();
                map.put("code", Integer.valueOf(i2));
                uNBridgeContext.callBackResult(map);
            }

            @Override // X.C0J8N
            public final void onFail(int i2, String str) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("sendOrderStatusCode onFail, code: ");
                sb2.append(i2);
                sb2.append(", msg: ");
                sb2.append(str);
                BdpLogger.e("PayModule", StringBuilderCache.release(sb2));
                uNBridgeContext.callBackFailed(i2, str);
            }
        };
        Intrinsics.checkNotNullParameter(outOrderNo, "outOrderNo");
        Intrinsics.checkNotNullParameter(trade_time, "trade_time");
        LinkedHashSet<String> linkedHashSet2 = UCPay.LIZ;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(outOrderNo);
        sb2.append('|');
        sb2.append(trade_time);
        if (!linkedHashSet2.contains(StringBuilderCache.release(sb2))) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("pay is closed: ");
            sb3.append(outOrderNo);
            sb3.append(" trade_time: ");
            sb3.append(trade_time);
            sb3.append(" code: ");
            sb3.append(i);
            BdpLogger.i("UCPay", StringBuilderCache.release(sb3));
            c0j8n.onFail(-6, "pay is closed");
            return;
        }
        if (bdpAppContext == null) {
            c0j8n.onFail(-6, "AppContext is null");
            return;
        }
        JsRuntimeService jsRuntimeService = (JsRuntimeService) bdpAppContext.getService(JsRuntimeService.class);
        if (jsRuntimeService == null) {
            BdpLogger.i("UCPay", "JsBridge service is null");
            c0j8n.onFail(-6, "JsBridge service is null");
        } else {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("code", i);
            jsRuntimeService.sendMsgToJsCore("getOrderStatusFromUc", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
        }
    }
}
