package com.bytedance.xbridge.cn.gen;

import X.AbstractC1323030kQM;
import android.app.Activity;
import com.bytedance.dux.toast.DuxToastContent;
import com.bytedance.dux.toast.DuxToastTopLocation;
import com.bytedance.dux.toast.DuxToastV2;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.utils.XBridgeKTXKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes22.dex */
public final class xbridge3_Creator_showRoundToast {
    public static final xbridge3_Creator_showRoundToast INSTANCE = new xbridge3_Creator_showRoundToast();

    @JvmStatic
    public static final IDLXBridgeMethod create() {
        return new AbstractC1323030kQM() { // from class: X.0kQK
            @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(IBDXBridgeContext bridgeContext, XBaseParamModel xBaseParamModel, CompletionBlock callback) {
                InterfaceC1323050kQO params = (InterfaceC1323050kQO) xBaseParamModel;
                Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
                if (currentActivity == null) {
                    CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "current activity is null", null, 4, null);
                } else if (DuxToastV2.INSTANCE.LJFF(currentActivity, new DuxToastContent.DuxToastTextContent(params.getText()), new C954403hT(100), new DuxToastTopLocation(0, params.getOffsetY().intValue()), 3000, true, false, false) != null) {
                    CompletionBlock.DefaultImpls.onSuccess$default(callback, (XBaseResultModel) XBridgeKTXKt.createXModel(Reflection.getOrCreateKotlinClass(InterfaceC1323020kQL.class)), null, 2, null);
                } else {
                    CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "toast is null", null, 4, null);
                }
            }
        };
    }
}
