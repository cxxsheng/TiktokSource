package com.bytedance.xbridge.cn.gen;

import X.AbstractC1123150fDy;
import android.app.Activity;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.xbridge.IDLXBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.model.idl.CompletionBlock;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import com.bytedance.ies.xbridge.model.idl.XBaseResultModel;
import com.bytedance.ies.xbridge.utils.XBridgeKTXKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public class xbridge2_Creator_studioClosePublishEndPage {
    public static IDLXBridgeMethod create() {
        return new AbstractC1123150fDy() { // from class: X.0fDz
            @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(XBaseParamModel params, CompletionBlock callback, XBridgePlatformType type) {
                Activity activity;
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                Intrinsics.checkNotNullParameter(type, "type");
                ContextProviderFactory contextProviderFactory = (ContextProviderFactory) provideContext(ContextProviderFactory.class);
                if (contextProviderFactory != null && (activity = (Activity) contextProviderFactory.provideInstance(FragmentActivity.class)) != null) {
                    activity.finish();
                    CompletionBlock.DefaultImpls.onSuccess$default(callback, (XBaseResultModel) XBridgeKTXKt.createXModel(InterfaceC1123180fE1.class), null, 2, null);
                } else {
                    CompletionBlock.DefaultImpls.onFailure$default(callback, 0, null, null, 6, null);
                }
            }
        };
    }
}
