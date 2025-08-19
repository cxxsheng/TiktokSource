package com.bytedance.xbridge.cn.gen;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.xbridge.IDLXBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.model.idl.CompletionBlock;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import com.bytedance.ies.xbridge.model.idl.XBaseResultModel;
import com.bytedance.ies.xbridge.utils.XBridgeKTXKt;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.h;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public class xbridge2_Creator_dyliteDialogLifeCycle {
    public static IDLXBridgeMethod create() {
        return new h() { // from class: X.0fiq
            @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(XBaseParamModel xBaseParamModel, CompletionBlock callback, XBridgePlatformType type) {
                InterfaceC1142300fir params = (InterfaceC1142300fir) xBaseParamModel;
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                Intrinsics.checkNotNullParameter(type, "type");
                try {
                    Map<String, InterfaceC1141840fi7> map = C1142140fib.LIZ;
                    String lifeScene = params.getLifeScene();
                    int iIntValue = params.getLifeState().intValue();
                    Intrinsics.checkNotNullParameter(lifeScene, "lifeScene");
                    InterfaceC1141840fi7 interfaceC1141840fi7 = (InterfaceC1141840fi7) ((LinkedHashMap) C1142140fib.LIZ).get(lifeScene);
                    if (interfaceC1141840fi7 != null) {
                        interfaceC1141840fi7.LIZ(iIntValue);
                    }
                    CompletionBlock.DefaultImpls.onSuccess$default(callback, (XBaseResultModel) XBridgeKTXKt.createXModel(InterfaceC1142310fis.class), null, 2, null);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.js.idl4.luc81", "h", "java/lang/Throwable", ProfileManager.VERSION);
                    String message = th.getMessage();
                    if (message == null) {
                        message = "unknown";
                    }
                    CompletionBlock.DefaultImpls.onFailure$default(callback, 0, message, null, 4, null);
                }
            }
        };
    }
}
