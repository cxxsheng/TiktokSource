package com.bytedance.ies.ugc.aweme.hunter.background_js.jsb;

import X.C1508310pFC;
import X.C1516550pSU;
import X.C1520780pZJ;
import X.C1GSN;
import android.content.Context;
import android.os.Looper;
import com.GlobalProxyLancet;
import com.bytedance.ies.security.lancet.lynx.LynxBridgeHook;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.sdk.xbridge.cn.platform.lynx.PiperDataProxy;
import com.bytedance.sdk.xbridge.cn.protocol.BDXBridge;
import com.bytedance.sdk.xbridge.cn.protocol.BridgeResultCallback;
import com.bytedance.sdk.xbridge.cn.protocol.entity.BaseBridgeCall;
import com.lynx.jsbridge.LynxMethod;
import com.lynx.jsbridge.LynxModule;
import com.lynx.react.bridge.Callback;
import com.lynx.react.bridge.JavaOnlyMap;
import com.lynx.react.bridge.PiperData;
import com.lynx.react.bridge.ReadableMap;
import com.lynx.tasm.LynxBackgroundRuntime;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public final class XBridgeBackgroundJSModule extends LynxModule {
    public static final C1516550pSU Companion = new Object() { // from class: X.0pSU
    };
    public final Context androidContext;
    public final Object bdxBridge;

    public final Context getAndroidContext() {
        return this.androidContext;
    }

    public final Object getBdxBridge() {
        return this.bdxBridge;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public XBridgeBackgroundJSModule(Context androidContext, Object bdxBridge) {
        super(androidContext, bdxBridge);
        Intrinsics.checkNotNullParameter(androidContext, "androidContext");
        Intrinsics.checkNotNullParameter(bdxBridge, "bdxBridge");
        this.androidContext = androidContext;
        this.bdxBridge = bdxBridge;
    }

    @LynxMethod
    public final void call(String bridgeName, ReadableMap params, final Callback callback) {
        String lastScriptUrl;
        String str;
        LynxBackgroundRuntime lynxBackgroundRuntime;
        LynxBridgeHook lynxBridgeHook = LynxBridgeHook.INSTANCE;
        if (lynxBridgeHook.hookParams(this.mContext, new String[]{"com/bytedance/ies/ugc/aweme/hunter/background_js/jsb/XBridgeBackgroundJSModule", "call", "(Ljava/lang/String;Lcom/lynx/react/bridge/ReadableMap;Lcom/lynx/react/bridge/Callback;)V"}, bridgeName, params, callback)) {
            return;
        }
        Intrinsics.checkNotNullParameter(bridgeName, "bridgeName");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        long jCurrentTimeMillis = System.currentTimeMillis();
        Object obj = this.bdxBridge;
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.bytedance.ies.ugc.aweme.hunter.background_js.jsb.BackgroundJSBDXBridge");
        BackgroundJSBDXBridge backgroundJSBDXBridge = (BackgroundJSBDXBridge) obj;
        C1GSN c1gsn = backgroundJSBDXBridge.LJIIJJI;
        if (c1gsn == null || (lynxBackgroundRuntime = c1gsn.a) == null || (lastScriptUrl = lynxBackgroundRuntime.getLastScriptUrl()) == null) {
            lastScriptUrl = "";
        }
        final C1508310pFC c1508310pFC = new C1508310pFC(bridgeName, params, lastScriptUrl);
        BDXBridge bDXBridge = (BDXBridge) this.bdxBridge;
        final C1520780pZJ c1520780pZJ = backgroundJSBDXBridge.LJIILIIL;
        bDXBridge.handleCall(c1508310pFC, new BridgeResultCallback<Object>(callback, c1508310pFC, c1520780pZJ) { // from class: X.0pFE
            public final Callback LIZJ;
            public final BaseBridgeCall<Object> LIZLLL;
            public Object LJ;

            @Override // com.bytedance.sdk.xbridge.cn.protocol.BridgeResultCallback
            public final JSONObject convertDataToJSONObject() {
                PiperDataProxy piperDataProxy;
                JSONObject jsonObject;
                JavaOnlyMap javaOnlyMap;
                JSONObject jSONObject;
                Object obj2 = this.LJ;
                if (obj2 != null) {
                    if (obj2 instanceof JavaOnlyMap) {
                        if (!(obj2 instanceof JavaOnlyMap) || (javaOnlyMap = (JavaOnlyMap) obj2) == null || (jSONObject = javaOnlyMap.toJSONObject()) == null) {
                            return super.convertDataToJSONObject();
                        }
                        return jSONObject;
                    }
                    if (obj2 instanceof PiperDataProxy) {
                        if (!(obj2 instanceof PiperDataProxy) || (piperDataProxy = (PiperDataProxy) obj2) == null || (jsonObject = piperDataProxy.toJsonObject()) == null) {
                            return super.convertDataToJSONObject();
                        }
                        return jsonObject;
                    }
                }
                return super.convertDataToJSONObject();
            }

            @Override // com.bytedance.sdk.xbridge.cn.protocol.BridgeResultCallback
            public final void dispatchPlatformInvoke(Object data) {
                Intrinsics.checkNotNullParameter(data, "data");
                this.LJ = data;
                if (data instanceof PiperDataProxy) {
                    Callback callback2 = this.LIZJ;
                    if (callback2 != null) {
                        Object[] objArr = new Object[1];
                        PiperData piperData = ((PiperDataProxy) data).LIZ;
                        if (piperData == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("piperData");
                            piperData = null;
                        }
                        objArr[0] = piperData;
                        callback2.invoke(objArr);
                    }
                } else {
                    Callback callback3 = this.LIZJ;
                    if (callback3 != null) {
                        callback3.invoke(data);
                    }
                }
                Intrinsics.areEqual(this.LIZLLL.LIZIZ(), "Loki");
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(c1508310pFC);
                Intrinsics.checkNotNullParameter(c1508310pFC, "bridgeCall");
                Intrinsics.checkNotNullParameter(c1520780pZJ, "lynxBridgeContext");
                this.LIZJ = callback;
                this.LIZLLL = c1508310pFC;
            }
        });
        StringBuilder sb = StringBuilderCache.get();
        sb.append((char) 12304);
        if (Intrinsics.areEqual(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), Looper.myLooper())) {
            str = "主线程";
        } else {
            str = "异步线程";
        }
        sb.append(str);
        sb.append((char) 12305);
        sb.append(bridgeName);
        sb.append(" jsb执行耗时为: ");
        sb.append(System.currentTimeMillis() - jCurrentTimeMillis);
        sb.append("ms");
        StringBuilderCache.release(sb);
        lynxBridgeHook.hookReturn(null);
    }
}
