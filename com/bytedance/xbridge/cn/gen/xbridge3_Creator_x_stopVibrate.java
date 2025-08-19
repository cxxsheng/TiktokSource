package com.bytedance.xbridge.cn.gen;

import X.AbstractC519310KIc;
import android.app.Activity;
import android.os.Vibrator;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.xbridge.cn.XBridge;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.utils.XBridgeKTXKt;
import com.bytedance.sdk.xbridge.cn.utils.XBridgeInjectLogger;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes5.dex */
public class xbridge3_Creator_x_stopVibrate {
    public static IDLXBridgeMethod create() {
        return new AbstractC519310KIc() { // from class: X.0KUJ
            public final String d = "x.stopVibrate";

            @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(IBDXBridgeContext bridgeContext, XBaseParamModel params, CompletionBlock callback) {
                Object obj;
                Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                String containerID = bridgeContext.getContainerID();
                Activity ownerActivity = bridgeContext.getOwnerActivity();
                String str = this.d;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("context:");
                if (ownerActivity == null) {
                    obj = "null";
                } else {
                    obj = ownerActivity;
                }
                sb.append(obj);
                XBridgeInjectLogger.i(str, StringBuilderCache.release(sb), "BridgeParam", containerID);
                if (ownerActivity == null) {
                    XBridge.LIZ("Context is null");
                    CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "Context is null.", null, 4, null);
                    return;
                }
                try {
                    Object systemService = ownerActivity.getSystemService("vibrator");
                    Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.os.Vibrator");
                    ((Vibrator) systemService).cancel();
                    callback.onSuccess((XBaseResultModel) XBridgeKTXKt.createXModel(Reflection.getOrCreateKotlinClass(InterfaceC519330KIe.class)), "stop vibrate execute success.");
                    XBridgeInjectLogger.i(this.d, "message:stop vibrate execute success", "BridgeResult", containerID);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.sd.xb.cn.sys3.xst1", "h", "java/lang/Exception", ProfileManager.VERSION);
                    CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "Can not get vibrate service.", null, 4, null);
                    String str2 = this.d;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("stop vibrate err:");
                    sb2.append(e.getMessage());
                    XBridgeInjectLogger.i(str2, StringBuilderCache.release(sb2), "BridgeResult", containerID);
                }
            }
        };
    }
}
