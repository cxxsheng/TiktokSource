package com.bytedance.xbridge.cn.gen;

import X.AbstractC1062100ddV;
import android.app.Activity;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.ies.ugc.aweme.hunter.jsbmethod.comment.processor.DefaultHunterProcessor;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public class xbridge3_Creator_openHunterCommentListPanel {
    public static IDLXBridgeMethod create() {
        return new AbstractC1062100ddV() { // from class: X.0ddW
            @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(IBDXBridgeContext bridgeContext, XBaseParamModel xBaseParamModel, CompletionBlock callback) {
                InterfaceC1062090ddU params = (InterfaceC1062090ddU) xBaseParamModel;
                Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                if (C155800bx.LIZ) {
                    C1062160ddb.LIZ(new C1062190dde(params.getTrackParams().getEnterFrom(), params.getServiceID().toString(), "openHunterCommentListPanel"));
                    Activity ownerActivity = bridgeContext.getOwnerActivity();
                    if ((ownerActivity instanceof FragmentActivity) && ownerActivity != null) {
                        ArrayList arrayList = new ArrayList();
                        arrayList.add(new DefaultHunterProcessor());
                        Iterator it = arrayList.iterator();
                        if (it.hasNext()) {
                            AbstractC1062120ddX abstractC1062120ddX = (AbstractC1062120ddX) it.next();
                            abstractC1062120ddX.LIZ(params);
                            abstractC1062120ddX.LIZJ(bridgeContext, params, callback);
                            abstractC1062120ddX.LIZIZ(bridgeContext, callback);
                        }
                    }
                }
            }
        };
    }
}
