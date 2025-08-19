package com.bytedance.xbridge.cn.gen;

import X.AbstractC1191900h0r;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.xbridge.IDLXBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.model.idl.CompletionBlock;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import com.bytedance.ies.xbridge.model.idl.XBaseResultModel;
import com.bytedance.ies.xbridge.utils.XBridgeKTXKt;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes20.dex */
public class xbridge2_Creator_collectMusic {
    public static IDLXBridgeMethod create() {
        return new AbstractC1191900h0r() { // from class: X.0h0q
            @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(XBaseParamModel xBaseParamModel, CompletionBlock callback, XBridgePlatformType type) {
                Number status;
                InterfaceC1191910h0s params = (InterfaceC1191910h0s) xBaseParamModel;
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                Intrinsics.checkNotNullParameter(type, "type");
                try {
                    Number position = params.getPosition();
                    if (position != null) {
                        position.intValue();
                        String music_id = params.getMusic_id();
                        if (music_id != null && (status = params.getStatus()) != null) {
                            EventBusWrapper.post(new C812620VnV(music_id, status.intValue()));
                            CompletionBlock.DefaultImpls.onSuccess$default(callback, (XBaseResultModel) XBridgeKTXKt.createXModel(Reflection.getOrCreateKotlinClass(InterfaceC1191920h0t.class)), null, 2, null);
                        }
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.mu.cho1.bul.xb.id.xco2", "h", "java/lang/Exception", ProfileManager.VERSION);
                    String message = e.getMessage();
                    if (message == null) {
                        message = "collectMusic";
                    }
                    CompletionBlock.DefaultImpls.onFailure$default(callback, 0, message, null, 4, null);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
            }
        };
    }
}
