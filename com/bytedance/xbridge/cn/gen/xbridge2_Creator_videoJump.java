package com.bytedance.xbridge.cn.gen;

import X.AbstractC1185330gqG;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.xbridge.IDLXBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.model.idl.CompletionBlock;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public class xbridge2_Creator_videoJump {
    public static IDLXBridgeMethod create() {
        return new AbstractC1185330gqG() { // from class: X.0gqJ
            @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(XBaseParamModel xBaseParamModel, CompletionBlock callback, XBridgePlatformType type) {
                InterfaceC1185340gqH params = (InterfaceC1185340gqH) xBaseParamModel;
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                Intrinsics.checkNotNullParameter(type, "type");
                try {
                    int iIntValue = params.getTimestamp().intValue();
                    if (iIntValue < 0) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("timestamp ");
                        sb.append(iIntValue);
                        sb.append(" < 0");
                        CompletionBlock.DefaultImpls.onFailure$default(callback, 0, StringBuilderCache.release(sb), null, 4, null);
                        return;
                    }
                    C1201010hFY c1201010hFY = (C1201010hFY) C1185370gqK.LIZIZ(getContextProviderFactory(), C1201010hFY.class);
                    if (c1201010hFY != null) {
                        c1201010hFY.Yk1(iIntValue);
                    }
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("video jump ");
                    sb2.append(iIntValue);
                    sb2.append(" success");
                    CompletionBlock.DefaultImpls.onFailure$default(callback, 1, StringBuilderCache.release(sb2), null, 4, null);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.ui.sea.j.xb.id.xv", "h", "java/lang/Exception", ProfileManager.VERSION);
                    C1166420gLl.LIZ(e, "XVideoJumpMethod");
                    String message = e.getMessage();
                    if (message == null) {
                        message = "";
                    }
                    CompletionBlock.DefaultImpls.onFailure$default(callback, 0, message, null, 4, null);
                }
            }
        };
    }
}
