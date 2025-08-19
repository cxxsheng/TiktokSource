package com.bytedance.xbridge.cn.gen;

import X.AbstractC1012050cKm;
import com.bytedance.ies.xbridge.IDLXBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.model.idl.CompletionBlock;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import com.ss.android.ugc.aweme.poi.dcard.DCardVHDelegate;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public class xbridge2_Creator_dcardShowLongPressPanel {
    public static IDLXBridgeMethod create() {
        return new AbstractC1012050cKm() { // from class: X.0cKl
            @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(XBaseParamModel xBaseParamModel, CompletionBlock callback, XBridgePlatformType type) {
                InterfaceC1012060cKn params = (InterfaceC1012060cKn) xBaseParamModel;
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                Intrinsics.checkNotNullParameter(type, "type");
                DCardVHDelegate dCardVHDelegate = (DCardVHDelegate) C1012160cKx.LIZJ(this, DCardVHDelegate.class);
                if (dCardVHDelegate == null) {
                    CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "No dcard vh delegate context found.", null, 4, null);
                } else {
                    dCardVHDelegate.LIZJ().LIZ(params.getScene(), params, callback);
                }
            }
        };
    }
}
