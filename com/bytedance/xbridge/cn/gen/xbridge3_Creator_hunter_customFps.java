package com.bytedance.xbridge.cn.gen;

import X.C14YZ;
import com.bytedance.ies.ugc.aweme.hunter.jsbmethod.HunterFpsMonitor;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.utils.XBridgeKTXKt;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;

/* loaded from: classes37.dex */
public class xbridge3_Creator_hunter_customFps {
    public static IDLXBridgeMethod create() {
        return new C14YZ() { // from class: X.14Yc
            @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(IBDXBridgeContext bridgeContext, XBaseParamModel xBaseParamModel, CompletionBlock callback) {
                C14YY params = (C14YY) xBaseParamModel;
                Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                if (Intrinsics.areEqual(params.getFpsTimeSlot(), "start")) {
                    long jLIZ = C20325214Yd.LIZ(params.getFpsType());
                    XBaseModel xBaseModelCreateXModel = XBridgeKTXKt.createXModel((KClass<XBaseModel>) Reflection.getOrCreateKotlinClass(InterfaceC20324914Ya.class));
                    ((InterfaceC20324914Ya) xBaseModelCreateXModel).setFpsTimeStart(Long.valueOf(jLIZ));
                    CompletionBlock.DefaultImpls.onSuccess$default(callback, (XBaseResultModel) xBaseModelCreateXModel, null, 2, null);
                    return;
                }
                if (!Intrinsics.areEqual(params.getFpsTimeSlot(), "end")) {
                    return;
                }
                String scene = params.getFpsType();
                Intrinsics.checkNotNullParameter(scene, "scene");
                HunterFpsMonitor hunterFpsMonitor = (HunterFpsMonitor) ((HashMap) C20325214Yd.LIZ).get(scene);
                if (hunterFpsMonitor == null) {
                    CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "fps type not start yet", null, 4, null);
                    return;
                }
                long j = hunterFpsMonitor.LJFF;
                if (j >= 1) {
                    if (hunterFpsMonitor.LIZLLL > hunterFpsMonitor.LJ) {
                        hunterFpsMonitor.LJII.LIZ = (j * 1.0E9f) / (r5 - r0);
                    }
                }
                C20325414Yf c20325414Yf = hunterFpsMonitor.LJII;
                c20325414Yf.LIZJ = c20325414Yf.LIZIZ / j;
                hunterFpsMonitor.LIZ.removeFrameCallback((ChoreographerFrameCallbackC20325314Ye) hunterFpsMonitor.LJIIIIZZ.getValue());
                hunterFpsMonitor.LIZJ = false;
                long jLongValue = 0;
                hunterFpsMonitor.LJFF = 0L;
                hunterFpsMonitor.LJ = 0L;
                hunterFpsMonitor.LIZLLL = 0L;
                Long l = (Long) ((HashMap) C20325214Yd.LIZIZ).get(scene);
                if (l != null) {
                    jLongValue = l.longValue();
                }
                c20325414Yf.LJI = jLongValue;
                XBaseModel xBaseModelCreateXModel2 = XBridgeKTXKt.createXModel((KClass<XBaseModel>) Reflection.getOrCreateKotlinClass(InterfaceC20324914Ya.class));
                InterfaceC20324914Ya interfaceC20324914Ya = (InterfaceC20324914Ya) xBaseModelCreateXModel2;
                interfaceC20324914Ya.setFpsTime(Float.valueOf(c20325414Yf.LIZ));
                interfaceC20324914Ya.setDropMax(Integer.valueOf(c20325414Yf.LIZLLL));
                interfaceC20324914Ya.setDrop3(Integer.valueOf(c20325414Yf.LJ));
                interfaceC20324914Ya.setDrop7(Integer.valueOf(c20325414Yf.LJFF));
                interfaceC20324914Ya.setLostRate(Float.valueOf(c20325414Yf.LIZJ));
                interfaceC20324914Ya.setFpsTimeStart(Long.valueOf(c20325414Yf.LJI));
                interfaceC20324914Ya.setFpsTimeEnd(Long.valueOf(System.currentTimeMillis()));
                CompletionBlock.DefaultImpls.onSuccess$default(callback, (XBaseResultModel) xBaseModelCreateXModel2, null, 2, null);
            }
        };
    }
}
