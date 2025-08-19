package com.bytedance.xbridge.cn.gen;

import X.AbstractC528400Kh9;
import com.bytedance.ies.bullet.base.utils.logger.HybridLogger;
import com.bytedance.ies.bullet.base.utils.logger.LoggerContext;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.utils.XBridgeKTXKt;
import com.bytedance.sdk.xbridge.cn.runtime.depend.IHostRouterDepend;
import java.util.List;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes5.dex */
public class xbridge3_Creator_x_close {
    public static IDLXBridgeMethod create() {
        return new AbstractC528400Kh9() { // from class: X.0KhB
            @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(IBDXBridgeContext bridgeContext, XBaseParamModel xBaseParamModel, CompletionBlock callback) {
                String str;
                Object objValueOf;
                InterfaceC528430KhC params = (InterfaceC528430KhC) xBaseParamModel;
                Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                String containerID = params.getContainerID();
                List<String> containerIDs = params.getContainerIDs();
                boolean animated = params.getAnimated();
                String containerID2 = bridgeContext.getContainerID();
                LoggerContext loggerContext = new LoggerContext();
                loggerContext.pushStage("session_id", containerID2);
                HybridLogger hybridLogger = HybridLogger.INSTANCE;
                Pair[] pairArr = new Pair[5];
                pairArr[0] = TuplesKt.to("method", this.a);
                Object obj = "null";
                if (containerID == null) {
                    str = "null";
                } else {
                    str = containerID;
                }
                pairArr[1] = TuplesKt.to("containerID", str);
                if (containerIDs != null) {
                    obj = containerIDs;
                }
                pairArr[2] = TuplesKt.to("containerIDs", obj);
                pairArr[3] = TuplesKt.to("animated", Boolean.valueOf(animated));
                pairArr[4] = TuplesKt.to("curSession", containerID2);
                hybridLogger.i("BridgeParam", "x.closeParam", MapsKt__MapsKt.mapOf(pairArr), loggerContext);
                if (containerIDs != null && (!containerIDs.isEmpty())) {
                    loop0: while (true) {
                        objValueOf = null;
                        for (String str2 : containerIDs) {
                            IHostRouterDepend iHostRouterDependLJI = C0KVJ.LJI();
                            if (iHostRouterDependLJI != null) {
                                objValueOf = Boolean.valueOf(iHostRouterDependLJI.closeView(bridgeContext, str2, animated));
                            }
                        }
                    }
                } else {
                    IHostRouterDepend iHostRouterDependLJI2 = C0KVJ.LJI();
                    if (iHostRouterDependLJI2 != null) {
                        objValueOf = Boolean.valueOf(iHostRouterDependLJI2.closeView(bridgeContext, containerID, animated));
                    } else {
                        objValueOf = null;
                    }
                }
                XBaseResultModel xBaseResultModel = (XBaseResultModel) XBridgeKTXKt.createXModel(Reflection.getOrCreateKotlinClass(InterfaceC528410KhA.class));
                HybridLogger hybridLogger2 = HybridLogger.INSTANCE;
                Pair[] pairArr2 = new Pair[3];
                pairArr2[0] = TuplesKt.to("method", this.a);
                if (objValueOf == null) {
                    objValueOf = "unknown";
                }
                pairArr2[1] = TuplesKt.to("closeSuccess", objValueOf);
                pairArr2[2] = TuplesKt.to("callback", String.valueOf(xBaseResultModel.convert()));
                hybridLogger2.i("BridgeResult", "x.closeResult", MapsKt__MapsKt.mapOf(pairArr2), loggerContext);
                CompletionBlock.DefaultImpls.onSuccess$default(callback, xBaseResultModel, null, 2, null);
            }
        };
    }
}
