package com.bytedance.xbridge.cn.gen;

import X.AbstractC1503530p7U;
import Y.ACListenerS555S0100000_31;
import android.app.Activity;
import android.content.DialogInterface;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.utils.XBridgeKTXKt;
import com.bytedance.sdk.xbridge.cn.runtime.depend.DialogBuilder;
import com.bytedance.sdk.xbridge.cn.runtime.depend.IHostStyleUIDepend;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;

/* loaded from: classes26.dex */
public class xbridge3_Creator_x_showModal {
    public static IDLXBridgeMethod create() {
        return new AbstractC1503530p7U() { // from class: X.0p7S
            @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod, com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod
            public final boolean canRunInBackground() {
                return false;
            }

            @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(IBDXBridgeContext bridgeContext, XBaseParamModel xBaseParamModel, final CompletionBlock callback) {
                String confirmText;
                String cancelText;
                ACListenerS555S0100000_31 aCListenerS555S0100000_31;
                DialogInterface.OnCancelListener onCancelListener;
                InterfaceC1503520p7T params = (InterfaceC1503520p7T) xBaseParamModel;
                Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                Activity ownerActivity = bridgeContext.getOwnerActivity();
                if (ownerActivity == null) {
                    CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "Context not provided in host", null, 4, null);
                    return;
                }
                boolean tapMaskToDismiss = params.getTapMaskToDismiss();
                String confirmText2 = params.getConfirmText();
                if (confirmText2 != null && confirmText2.length() > 0) {
                    confirmText = params.getConfirmText();
                } else {
                    confirmText = "confirm";
                }
                String content = params.getContent();
                String title = params.getTitle();
                ACListenerS555S0100000_31 aCListenerS555S0100000_312 = new ACListenerS555S0100000_31(callback, 12);
                Boolean boolShowDialog = null;
                if (params.getShowCancel()) {
                    String cancelText2 = params.getCancelText();
                    if (cancelText2 != null && cancelText2.length() > 0) {
                        cancelText = params.getCancelText();
                    } else {
                        cancelText = "cancel";
                    }
                    aCListenerS555S0100000_31 = new ACListenerS555S0100000_31(callback, 11);
                } else {
                    cancelText = null;
                    aCListenerS555S0100000_31 = null;
                }
                if (tapMaskToDismiss) {
                    onCancelListener = new DialogInterface.OnCancelListener() { // from class: X.0p7V
                        @Override // android.content.DialogInterface.OnCancelListener
                        public final void onCancel(DialogInterface dialogInterface) {
                            CompletionBlock<InterfaceC1503550p7W> completionBlock = callback;
                            XBaseModel xBaseModelCreateXModel = XBridgeKTXKt.createXModel((KClass<XBaseModel>) Reflection.getOrCreateKotlinClass(InterfaceC1503550p7W.class));
                            ((InterfaceC1503550p7W) xBaseModelCreateXModel).setAction("mask");
                            CompletionBlock.DefaultImpls.onSuccess$default(completionBlock, (XBaseResultModel) xBaseModelCreateXModel, null, 2, null);
                        }
                    };
                } else {
                    onCancelListener = null;
                }
                DialogBuilder dialogBuilder = new DialogBuilder(ownerActivity, title, content, confirmText, aCListenerS555S0100000_312, cancelText, aCListenerS555S0100000_31, onCancelListener, tapMaskToDismiss);
                IHostStyleUIDepend iHostStyleUIDependLJII = C0KVJ.LJII(bridgeContext);
                if (iHostStyleUIDependLJII != null) {
                    boolShowDialog = iHostStyleUIDependLJII.showDialog(dialogBuilder);
                }
                if (Intrinsics.areEqual(boolShowDialog, Boolean.TRUE)) {
                    return;
                }
                new C1501490p4C().showDialog(dialogBuilder);
            }
        };
    }
}
