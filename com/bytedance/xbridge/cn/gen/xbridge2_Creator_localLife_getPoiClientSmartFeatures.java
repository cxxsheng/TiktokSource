package com.bytedance.xbridge.cn.gen;

import X.AbstractC20775216Bf;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.xbridge.IDLXBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.model.idl.CompletionBlock;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import com.bytedance.ies.xbridge.utils.XBridgeKTXKt;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.poi.service.IPoiClientSmartService;
import com.ss.android.ugc.aweme.smart.PoiClientSmartServiceImpl;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public class xbridge2_Creator_localLife_getPoiClientSmartFeatures {
    public static IDLXBridgeMethod create() {
        return new AbstractC20775216Bf() { // from class: X.16Ba
            @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(XBaseParamModel xBaseParamModel, CompletionBlock callback, XBridgePlatformType type) {
                InterfaceC20775316Bg params = (InterfaceC20775316Bg) xBaseParamModel;
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                Intrinsics.checkNotNullParameter(type, "type");
                IPoiClientSmartService iPoiClientSmartServiceLJII = PoiClientSmartServiceImpl.LJII();
                InterfaceC20775116Be interfaceC20775116Be = (InterfaceC20775116Be) XBridgeKTXKt.createXModel(InterfaceC20775116Be.class);
                try {
                    List<String> localLifeKeys = params.getLocalLifeKeys();
                    if (localLifeKeys != null) {
                        interfaceC20775116Be.setLocalLifeFeatures(iPoiClientSmartServiceLJII.LIZ(localLifeKeys));
                    }
                    List<String> staticKeys = params.getStaticKeys();
                    if (staticKeys != null) {
                        interfaceC20775116Be.setStaticFeatures(iPoiClientSmartServiceLJII.LIZLLL(staticKeys));
                    }
                    List<String> solariaKeys = params.getSolariaKeys();
                    if (solariaKeys != null) {
                        interfaceC20775116Be.setSolariaFeatures(iPoiClientSmartServiceLJII.LIZJ(solariaKeys));
                    }
                    CompletionBlock.DefaultImpls.onSuccess$default(callback, interfaceC20775116Be, null, 2, null);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.br.xb.xlo1", "h", "java/lang/Exception", ProfileManager.VERSION);
                    String message = e.getMessage();
                    if (message == null) {
                        message = "catch exception";
                    }
                    CompletionBlock.DefaultImpls.onFailure$default(callback, 0, message, null, 4, null);
                }
            }
        };
    }
}
