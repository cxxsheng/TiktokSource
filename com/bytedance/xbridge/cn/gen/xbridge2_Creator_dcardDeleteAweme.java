package com.bytedance.xbridge.cn.gen;

import X.AbstractC1012030cKk;
import com.bytedance.ies.xbridge.IDLXBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.model.idl.CompletionBlock;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import com.bytedance.ies.xbridge.model.idl.XBaseResultModel;
import com.bytedance.ies.xbridge.utils.XBridgeKTXKt;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.poi.dcard.DCard;
import com.ss.android.ugc.aweme.poi.dcard.DCardVHDelegate;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public class xbridge2_Creator_dcardDeleteAweme {
    public static IDLXBridgeMethod create() {
        return new AbstractC1012030cKk() { // from class: X.0cKh
            @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(XBaseParamModel xBaseParamModel, CompletionBlock callback, XBridgePlatformType type) {
                String str;
                String aid;
                C1011150cJK c1011150cJK;
                C1011470cJq c1011470cJq;
                InterfaceC1012080cKp params = (InterfaceC1012080cKp) xBaseParamModel;
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                Intrinsics.checkNotNullParameter(type, "type");
                DCardVHDelegate dCardVHDelegate = (DCardVHDelegate) C1012160cKx.LIZJ(this, DCardVHDelegate.class);
                if (dCardVHDelegate == null) {
                    CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "No dcard vh delegate context found.", null, 4, null);
                    return;
                }
                DCard dCard = dCardVHDelegate.LIZLLL;
                if (dCard != null && (c1011150cJK = dCard.LIZIZ) != null && (c1011470cJq = c1011150cJK.LIZ) != null) {
                    str = c1011470cJq.LIZ;
                } else {
                    str = null;
                }
                if (Intrinsics.areEqual(str, params.getScene())) {
                    Aweme aweme = dCardVHDelegate.LJ;
                    if (aweme != null) {
                        aid = aweme.getAid();
                    } else {
                        aid = null;
                    }
                    if (Intrinsics.areEqual(aid, params.getAwemeID())) {
                        dCardVHDelegate.LIZJ().LIZ.LJIIJ(DCardVHDelegate.SkipCardReason.FROM_JSB);
                        CompletionBlock.DefaultImpls.onSuccess$default(callback, (XBaseResultModel) XBridgeKTXKt.createXModel(InterfaceC1012100cKr.class), null, 2, null);
                        return;
                    }
                }
                CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "Scene or aweme id not match.", null, 4, null);
            }
        };
    }
}
