package com.bytedance.xbridge.cn.gen;

import X.AbstractC516200K6d;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class xbridge3_Creator_openGroupQuestionPanel {
    public static final xbridge3_Creator_openGroupQuestionPanel INSTANCE = new xbridge3_Creator_openGroupQuestionPanel();

    @JvmStatic
    public static final IDLXBridgeMethod create() {
        return new AbstractC516200K6d() { // from class: X.0KAM
            @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(IBDXBridgeContext bridgeContext, XBaseParamModel params, CompletionBlock callback) {
                Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "not support", null, 4, null);
                DuxToast.showText(PlatformAbility.LIZIZ.getApplication().getApplicationContext(), R.string.__res_0x7f113aea);
                C553401yz.LIZ(0, this.a, System.currentTimeMillis() - 0, String.valueOf(params.toJSON()), null, null);
            }
        };
    }
}
