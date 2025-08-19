package com.bytedance.xbridge.cn.gen;

import android.app.Activity;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.ies.ugc.aweme.hunter.jsbmethod.comment.processor.inputpanel.JsbInputControllerBravo;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import defpackage.r0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public class xbridge3_Creator_openHunterCommentInputPanel {
    public static IDLXBridgeMethod create() {
        return new r0() { // from class: X.0dcj
            @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(IBDXBridgeContext bridgeContext, XBaseParamModel xBaseParamModel, CompletionBlock callback) {
                FragmentActivity fragmentActivity;
                InterfaceC1061670dco params = (InterfaceC1061670dco) xBaseParamModel;
                Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                C1062160ddb.LIZ(new C1062190dde(params.getTrackParams().getEnterFrom(), params.getServiceID().toString(), "openHunterCommentInputPanel"));
                Activity ownerActivity = bridgeContext.getOwnerActivity();
                if ((ownerActivity instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) ownerActivity) != null) {
                    new JsbInputControllerBravo(new C1061610dci(fragmentActivity, params, callback)).LIZLLL();
                }
            }
        };
    }
}
