package com.bytedance.bdp.live.livecontainer.openapi;

import X.C1095390eVC;
import com.bytedance.bdp.live.livecontainer.base.ILivePluginMessageChannel$ILivePluginMessageCallback;
import com.bytedance.bdp.live.livecontainer.base.ILivePluginMessageChannel$ILivePluginMessageHandler;
import com.bytedance.bdp.live.livecontainer.openapi.HostMethodManager;
import com.bytedance.bdp.serviceapi.hostimpl.hostmethod.BdpHostMethodCallback;
import com.bytedance.bdp.serviceapi.hostimpl.hostmethod.BdpHostMethodResult;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes30.dex */
public final class HostMethodManager {
    public static final HostMethodManager INSTANCE = new HostMethodManager();
    public static final AtomicInteger LIZ = new AtomicInteger(0);
    public static final Map<String, ILivePluginMessageChannel$ILivePluginMessageHandler> LIZIZ = new LinkedHashMap();

    public final void processMethodCall(String str, JSONObject jSONObject, final BdpHostMethodCallback bdpHostMethodCallback) {
        ILivePluginMessageChannel$ILivePluginMessageHandler iLivePluginMessageChannel$ILivePluginMessageHandler = (ILivePluginMessageChannel$ILivePluginMessageHandler) ((LinkedHashMap) LIZIZ).get(str);
        if (iLivePluginMessageChannel$ILivePluginMessageHandler == null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("无法处理该方法调用, method: ");
            sb.append(jSONObject);
            StringBuilderCache.release(sb);
            C1095390eVC.LIZ();
            BdpHostMethodResult bdpHostMethodResultBuild = BdpHostMethodResult.Builder.createFail("message handler is null").build();
            Intrinsics.checkExpressionValueIsNotNull(bdpHostMethodResultBuild, "BdpHostMethodResult.Buil…teFail(extraInfo).build()");
            bdpHostMethodCallback.onResponse(bdpHostMethodResultBuild);
            return;
        }
        iLivePluginMessageChannel$ILivePluginMessageHandler.onJsMessage(jSONObject.optInt("__event_id", LIZ.getAndIncrement()), jSONObject, new ILivePluginMessageChannel$ILivePluginMessageCallback(bdpHostMethodCallback) { // from class: X.0x6a
            public final BdpHostMethodCallback LIZ;

            {
                this.LIZ = bdpHostMethodCallback;
            }

            @Override // com.bytedance.bdp.live.livecontainer.base.ILivePluginMessageChannel$ILivePluginMessageCallback
            public final void onSuccess(int i, JSONObject jSONObject2) {
                BdpHostMethodCallback bdpHostMethodCallback2 = this.LIZ;
                HostMethodManager.INSTANCE.getClass();
                BdpHostMethodResult bdpHostMethodResultBuild2 = BdpHostMethodResult.Builder.createOk(jSONObject2).build();
                Intrinsics.checkExpressionValueIsNotNull(bdpHostMethodResultBuild2, "BdpHostMethodResult.Buil…eOk(responseData).build()");
                bdpHostMethodCallback2.onResponse(bdpHostMethodResultBuild2);
            }

            @Override // com.bytedance.bdp.live.livecontainer.base.ILivePluginMessageChannel$ILivePluginMessageCallback
            public final void onError(int i, JSONObject jSONObject2, Throwable th) {
                String message;
                BdpHostMethodCallback bdpHostMethodCallback2 = this.LIZ;
                HostMethodManager hostMethodManager = HostMethodManager.INSTANCE;
                if (th != null) {
                    message = th.getMessage();
                } else {
                    message = null;
                }
                hostMethodManager.getClass();
                BdpHostMethodResult bdpHostMethodResultBuild2 = BdpHostMethodResult.Builder.createFail(message, jSONObject2).build();
                Intrinsics.checkExpressionValueIsNotNull(bdpHostMethodResultBuild2, "BdpHostMethodResult.Buil…fo, responseData).build()");
                bdpHostMethodCallback2.onResponse(bdpHostMethodResultBuild2);
            }
        });
    }
}
