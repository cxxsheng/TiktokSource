package com.bytedance.xbridge.cn.gen;

import X.AbstractC518690KFs;
import android.app.Activity;
import android.view.View;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.utils.XBridgeKTXKt;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.base.utils.KeyboardUtils;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class xbridge3_Creator_imHideInputKeyboard {
    public static final xbridge3_Creator_imHideInputKeyboard INSTANCE = new xbridge3_Creator_imHideInputKeyboard();

    @JvmStatic
    public static final IDLXBridgeMethod create() {
        return new AbstractC518690KFs() { // from class: X.0KFv
            public long c;

            @Override // com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod
            public final String getName() {
                return "imHideInputKeyboard";
            }

            @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(IBDXBridgeContext bridgeContext, XBaseParamModel params, CompletionBlock callback) {
                View currentFocus;
                Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                this.c = System.currentTimeMillis();
                Activity currentActivity = PlatformAbility.LIZIZ.getApplication().getCurrentActivity();
                if (currentActivity != null) {
                    currentFocus = currentActivity.getCurrentFocus();
                } else {
                    currentFocus = null;
                }
                KeyboardUtils.dismissKeyboard(currentFocus);
                XBaseModel xBaseModelCreateXModel = XBridgeKTXKt.createXModel((Class<XBaseModel>) InterfaceC518680KFr.class);
                ((InterfaceC518680KFr) xBaseModelCreateXModel).setCode(1);
                CompletionBlock.DefaultImpls.onSuccess$default(callback, (XBaseResultModel) xBaseModelCreateXModel, null, 2, null);
                C553401yz.LIZ(0, "imHideInputKeyboard", System.currentTimeMillis() - this.c, String.valueOf(params.toJSON()), null, null);
            }
        };
    }
}
