package com.bytedance.xbridge.cn.gen;

import X.AbstractC1504260p8f;
import com.bytedance.ies.xbridge.IDLXBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.model.idl.CompletionBlock;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import com.bytedance.ies.xbridge.model.idl.XBaseResultModel;
import com.bytedance.ies.xbridge.utils.XBridgeKTXKt;
import com.ss.android.ugc.aweme.profile.IProfileService;
import com.ss.android.ugc.aweme.profile.ProfileServiceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public class xbridge2_Creator_refreshPersonalProfile {
    public static IDLXBridgeMethod create() {
        return new AbstractC1504260p8f() { // from class: X.0p8j
            @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(XBaseParamModel xBaseParamModel, CompletionBlock callback, XBridgePlatformType type) {
                InterfaceC1504270p8g params = (InterfaceC1504270p8g) xBaseParamModel;
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                Intrinsics.checkNotNullParameter(type, "type");
                Integer numValueOf = null;
                CompletionBlock.DefaultImpls.onSuccess$default(callback, (XBaseResultModel) XBridgeKTXKt.createXModel(InterfaceC1504280p8h.class), null, 2, null);
                IProfileService iProfileServiceLIZ = ProfileServiceImpl.LIZ();
                Number force = params.getForce();
                if (force != null) {
                    numValueOf = Integer.valueOf(force.intValue());
                }
                iProfileServiceLIZ.refreshUserProfile(numValueOf);
            }
        };
    }
}
