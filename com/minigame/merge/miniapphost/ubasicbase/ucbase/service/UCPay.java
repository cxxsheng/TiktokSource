package com.minigame.merge.miniapphost.ubasicbase.ucbase.service;

import X.C0IYB;
import X.C0J87;
import android.app.Activity;
import android.text.TextUtils;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.appbase.chain.LinkChain;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.app.miniapp.business.appstatus.contextservice.MiniAppStatusService;
import com.bytedance.minigame.merge.cpapi.impl.minigame.handler.uc.UcEventListener;
import com.bytedance.minigame.merge.cpapi.impl.minigame.handler.uc.UcManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.minigame.merge.miniapp.extraWeb.control.ModalWebViewControl;
import com.tt.miniapp.audio.background.BgAudioManagerClient;
import com.tt.miniapp.jsbridge.JsRuntime;
import com.tt.miniapp.jsbridge.JsRuntimeService;
import java.util.LinkedHashSet;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.internal.ALambdaS948S0100000_11;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class UCPay {
    public static final LinkedHashSet<String> LIZ = new LinkedHashSet<>();
    public static final AtomicInteger LIZIZ = new AtomicInteger(0);
    public static final Object LIZJ = new Object();

    public static boolean LIZIZ(BdpAppContext bdpAppContext) {
        JsRuntimeService jsRuntimeService;
        Chain<JsRuntime> chainLoadJsRuntime;
        LinkChain map;
        try {
            AtomicInteger atomicInteger = LIZIZ;
            if (atomicInteger.get() != 0) {
                return true;
            }
            BdpLogger.i("UCPay", "init tma runtime");
            atomicInteger.set(1);
            if (bdpAppContext != null && (jsRuntimeService = (JsRuntimeService) bdpAppContext.getService(JsRuntimeService.class)) != null && (chainLoadJsRuntime = jsRuntimeService.loadJsRuntime()) != null && (map = chainLoadJsRuntime.map(new ALambdaS948S0100000_11(bdpAppContext, 487))) != null) {
                map.start();
            }
            BdpLogger.i("UCPay", "init success");
            atomicInteger.set(2);
            Object obj = LIZJ;
            synchronized (obj) {
                obj.notifyAll();
            }
            return true;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.mi.me.min1.ubasicbase.uc.se.ucp1", "in", "java/lang/Exception", ProfileManager.VERSION);
            BdpLogger.e("UCPay", "init fail", e);
            LIZIZ.set(3);
            Object obj2 = LIZJ;
            synchronized (obj2) {
                obj2.notifyAll();
                return false;
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v8, types: [X.0J85] */
    public static void LIZ(BdpAppContext appContext, String param, C0J87 listener) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(param, "param");
        Intrinsics.checkNotNullParameter(listener, "listener");
        try {
            if (C0IYB.LIZ.LIZ(appContext)) {
                new Object() { // from class: X.0J85
                    public final void LIZ(final BdpAppContext bdpAppContext, String params, final C0J87 listener2) {
                        Intrinsics.checkNotNullParameter(params, "params");
                        Intrinsics.checkNotNullParameter(listener2, "listener");
                        if (bdpAppContext == null) {
                            listener2.onFail(-1, "AppContext is null", "F");
                            return;
                        }
                        C485560IuF.LIZ.LIZ(new InterfaceC485580IuH() { // from class: X.0J83
                            @Override // X.InterfaceC485580IuH
                            public final boolean onBackPressed() {
                                return ((ModalWebViewControl) bdpAppContext.getService(ModalWebViewControl.class)).onBackPressed(100);
                            }
                        });
                        InterfaceC486840IwJ interfaceC486840IwJ = new InterfaceC486840IwJ() { // from class: X.0IwK
                            @Override // X.InterfaceC486840IwJ
                            public final void LIZIZ(Activity activity, BdpAppContext appContext2) {
                                Intrinsics.checkNotNullParameter(appContext2, "appContext");
                                Intrinsics.checkNotNullParameter(activity, "activity");
                                ((JsRuntimeService) bdpAppContext.getService(JsRuntimeService.class)).sendMsgToJsCore("onAppEnterBackground", null);
                            }

                            @Override // X.InterfaceC486840IwJ
                            public final void LIZ(Activity activity, BdpAppContext appContext2) {
                                Intrinsics.checkNotNullParameter(appContext2, "appContext");
                                Intrinsics.checkNotNullParameter(activity, "activity");
                                ((JsRuntimeService) bdpAppContext.getService(JsRuntimeService.class)).sendMsgToJsCore("onAppEnterForeground", null);
                                synchronized (C486830IwI.LIZ) {
                                    C486830IwI.LIZIZ.remove(this);
                                }
                            }
                        };
                        synchronized (C486830IwI.LIZ) {
                            C486830IwI.LIZIZ.add(interfaceC486840IwJ);
                        }
                        UcManager.getInst().setUcEventListener(new UcEventListener() { // from class: X.0J86
                            /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
                            @Override // com.bytedance.minigame.merge.cpapi.impl.minigame.handler.uc.UcEventListener
                            public final String handleEvent(String event, String str) {
                                Intrinsics.checkNotNullParameter(event, "event");
                                int i = -6;
                                switch (event.hashCode()) {
                                    case -1428214935:
                                        if (event.equals("ucPaySuccess")) {
                                            getClass();
                                            StringBuilder sb = StringBuilderCache.get();
                                            sb.append("pay success: ");
                                            sb.append(str);
                                            BdpLogger.i("UCGamePayment", StringBuilderCache.release(sb));
                                            if (str != null && !TextUtils.isEmpty(str)) {
                                                listener2.onSuccess(new JSONObject(str));
                                                ((MiniAppStatusService) bdpAppContext.getService(MiniAppStatusService.class)).getForeBackgroundManager().LIZJ();
                                                return null;
                                            }
                                            listener2.onFail(-6, "", "F");
                                            return null;
                                        }
                                        return null;
                                    case -691363368:
                                        event.equals("ucGetOrderStatus");
                                        return null;
                                    case 123253395:
                                        if (event.equals("ucPayComplete")) {
                                            getClass();
                                            BdpLogger.i("UCGamePayment", "pay complete");
                                            return null;
                                        }
                                        return null;
                                    case 597562744:
                                        if (event.equals("ucPayFail")) {
                                            getClass();
                                            StringBuilder sb2 = StringBuilderCache.get();
                                            sb2.append("pay fail: ");
                                            sb2.append(str);
                                            BdpLogger.i("UCGamePayment", StringBuilderCache.release(sb2));
                                            if (str != null && !TextUtils.isEmpty(str)) {
                                                JSONObject jSONObject = new JSONObject(str);
                                                String errMsg = jSONObject.optString(BgAudioManagerClient.API_CALLBACK_ERRMSG);
                                                int iOptInt = jSONObject.optInt("errCode");
                                                if (iOptInt != 0) {
                                                    i = iOptInt;
                                                }
                                                String errorType = jSONObject.optString("errorType");
                                                C0J87 c0j87 = listener2;
                                                Intrinsics.checkNotNullExpressionValue(errMsg, "errMsg");
                                                Intrinsics.checkNotNullExpressionValue(errorType, "errorType");
                                                c0j87.onFail(i, errMsg, errorType);
                                                ((MiniAppStatusService) bdpAppContext.getService(MiniAppStatusService.class)).getForeBackgroundManager().LIZJ();
                                                return null;
                                            }
                                            listener2.onFail(-6, "", "F");
                                            return null;
                                        }
                                        return null;
                                    default:
                                        return null;
                                }
                            }
                        });
                        ((MiniAppStatusService) bdpAppContext.getService(MiniAppStatusService.class)).getForeBackgroundManager().LIZ();
                        ((JsRuntimeService) bdpAppContext.getService(JsRuntimeService.class)).sendMsgToJsCore("ucGamePay", params);
                    }
                }.LIZ(appContext, param, listener);
            } else {
                listener.onFail(-5, "init runtime fail", "F");
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.mi.me.min1.ubasicbase.uc.se.ucp1", "gapay", "java/lang/Exception", ProfileManager.VERSION);
            String message = e.getMessage();
            if (message == null) {
                message = "";
            }
            listener.onFail(-6, message, "F");
        }
    }
}
