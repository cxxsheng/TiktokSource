package com.bytedance.xbridge.cn.gen;

import X.AbstractC1498790ozq;
import android.app.Activity;
import android.content.Context;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.utils.XBridgeKTXKt;
import com.bytedance.sdk.xbridge.cn.runtime.depend.IHostLocationPermissionDepend;
import com.bytedance.sdk.xbridge.cn.runtime.depend.IHostSystemActionDepend;
import com.bytedance.sdk.xbridge.cn.runtime.depend.OnPermissionGrantCallback;
import com.bytedance.sdk.xbridge.cn.runtime.depend.XBaseRuntime;
import com.bytedance.sdk.xbridge.cn.utils.XBridgeInjectLogger;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes26.dex */
public class xbridge3_Creator_x_getLocation {
    public static IDLXBridgeMethod create() {
        return new AbstractC1498790ozq() { // from class: X.0ozr
            @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(final IBDXBridgeContext bridgeContext, XBaseParamModel params, final CompletionBlock callback) {
                Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                final Activity ownerActivity = bridgeContext.getOwnerActivity();
                if (ownerActivity == null) {
                    CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "context can not convert to activity", null, 4, null);
                    return;
                }
                XBaseRuntime.INSTANCE.getClass();
                IHostLocationPermissionDepend iHostLocationPermissionDepend = XBaseRuntime.LJIILJJIL;
                if (iHostLocationPermissionDepend == null) {
                    CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "LocationPermissionDepend is null", null, 4, null);
                } else {
                    iHostLocationPermissionDepend.requestPermission(ownerActivity, bridgeContext, this.a, new OnPermissionGrantCallback() { // from class: X.0ozn
                        @Override // com.bytedance.sdk.xbridge.cn.runtime.depend.OnPermissionGrantCallback
                        public final void onNotGranted() {
                            InterfaceC1498780ozp interfaceC1498780ozp = (InterfaceC1498780ozp) XBridgeKTXKt.createXModel(Reflection.getOrCreateKotlinClass(InterfaceC1498780ozp.class));
                            interfaceC1498780ozp.setEnable(Boolean.FALSE);
                            interfaceC1498780ozp.setLongitude(null);
                            interfaceC1498780ozp.setLatitude(null);
                            CompletionBlock.DefaultImpls.onSuccess$default(callback, interfaceC1498780ozp, null, 2, null);
                        }

                        /* JADX WARN: Multi-variable type inference failed */
                        /* JADX WARN: Type inference failed for: r3v4, types: [X.0ozo] */
                        @Override // com.bytedance.sdk.xbridge.cn.runtime.depend.OnPermissionGrantCallback
                        public final void onAllGranted() {
                            try {
                                Context applicationContext = ownerActivity.getApplicationContext();
                                Intrinsics.checkNotNullExpressionValue(applicationContext, "activity.applicationContext");
                                final boolean zLJIIJ = C1518080pUx.LJIIJ(applicationContext);
                                XBaseRuntime.INSTANCE.getClass();
                                IHostSystemActionDepend iHostSystemActionDepend = XBaseRuntime.LJIILLIIL;
                                if (iHostSystemActionDepend == 0) {
                                    CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "HostSystemActionDepend is null", null, 4, null);
                                    return;
                                }
                                XBridgeInjectLogger.d(this.a, "location permission all granted", "BridgeProcessing", bridgeContext.getContainerID());
                                Context applicationContext2 = ownerActivity.getApplicationContext();
                                Intrinsics.checkNotNullExpressionValue(applicationContext2, "activity.applicationContext");
                                final C1498800ozr c1498800ozr = this;
                                final IBDXBridgeContext iBDXBridgeContext = bridgeContext;
                                final CompletionBlock<InterfaceC1498780ozp> completionBlock = callback;
                                iHostSystemActionDepend.LIZJ(applicationContext2, new InterfaceC1498830ozu() { // from class: X.0ozo
                                    @Override // X.InterfaceC1498830ozu
                                    public final void LIZ(C0ISS locationResult) {
                                        Intrinsics.checkNotNullParameter(locationResult, "locationResult");
                                        String str = c1498800ozr.a;
                                        StringBuilder sb = StringBuilderCache.get();
                                        sb.append("location permission all granted,enable:");
                                        sb.append(zLJIIJ);
                                        sb.append(",location:");
                                        sb.append(locationResult);
                                        XBridgeInjectLogger.d(str, StringBuilderCache.release(sb), "BridgeProcessing", iBDXBridgeContext.getContainerID());
                                        InterfaceC1498780ozp interfaceC1498780ozp = (InterfaceC1498780ozp) XBridgeKTXKt.createXModel(Reflection.getOrCreateKotlinClass(InterfaceC1498780ozp.class));
                                        interfaceC1498780ozp.setEnable(Boolean.valueOf(zLJIIJ));
                                        interfaceC1498780ozp.setLongitude(Double.valueOf(locationResult.LIZIZ));
                                        interfaceC1498780ozp.setLatitude(Double.valueOf(locationResult.LIZ));
                                        CompletionBlock.DefaultImpls.onSuccess$default(completionBlock, interfaceC1498780ozp, null, 2, null);
                                    }

                                    @Override // X.InterfaceC1498830ozu
                                    public final void onFail(String msg) {
                                        Intrinsics.checkNotNullParameter(msg, "msg");
                                        String str = c1498800ozr.a;
                                        StringBuilder sb = StringBuilderCache.get();
                                        sb.append("get location result is null,enable:");
                                        sb.append(zLJIIJ);
                                        XBridgeInjectLogger.d(str, StringBuilderCache.release(sb), "BridgeProcessing", iBDXBridgeContext.getContainerID());
                                        InterfaceC1498780ozp interfaceC1498780ozp = (InterfaceC1498780ozp) XBridgeKTXKt.createXModel(Reflection.getOrCreateKotlinClass(InterfaceC1498780ozp.class));
                                        interfaceC1498780ozp.setEnable(Boolean.valueOf(zLJIIJ));
                                        interfaceC1498780ozp.setLongitude(null);
                                        interfaceC1498780ozp.setLatitude(null);
                                        CompletionBlock.DefaultImpls.onSuccess$default(completionBlock, interfaceC1498780ozp, null, 2, null);
                                    }
                                });
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.b.sd.xb.cn.sys3.XGetLocationMethod$handle$1", "onAllGranted", "java/lang/Exception", ProfileManager.VERSION);
                                String str = this.a;
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("get location err:");
                                sb.append(e.getMessage());
                                XBridgeInjectLogger.d(str, StringBuilderCache.release(sb), "BridgeProcessing", bridgeContext.getContainerID());
                                CompletionBlock<InterfaceC1498780ozp> completionBlock2 = callback;
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("get location err:");
                                sb2.append(e.getMessage());
                                CompletionBlock.DefaultImpls.onFailure$default(completionBlock2, 0, StringBuilderCache.release(sb2), null, 4, null);
                            }
                        }
                    });
                }
            }
        };
    }
}
