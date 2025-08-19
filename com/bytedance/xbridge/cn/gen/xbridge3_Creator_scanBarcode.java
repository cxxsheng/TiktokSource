package com.bytedance.xbridge.cn.gen;

import X.C0K7E;
import android.app.Activity;
import android.content.Context;
import com.bytedance.ies.xbridge.utils.XBridgeMethodHelper;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.utils.XBridgeKTXKt;
import com.bytedance.sdk.xbridge.cn.runtime.depend.IHostOpenDepend;
import com.ss.android.ugc.aweme.qrcode.presenter.IPerceptionScanCallback;
import com.ss.android.ugc.aweme.qrcode.presenter.PerceptionScanResult;
import com.ss.android.ugc.aweme.qrcode.presenter.PerceptionScanStartParam;
import com.ss.android.ugc.aweme.qrcode.presenter.QrCodeScanImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;

/* loaded from: classes26.dex */
public class xbridge3_Creator_scanBarcode {
    public static IDLXBridgeMethod create() {
        return new C0K7E() { // from class: X.0p12
            /* JADX WARN: Type inference failed for: r1v0, types: [X.0K7I] */
            @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(IBDXBridgeContext bridgeContext, XBaseParamModel params, final CompletionBlock callback) {
                Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                Boolean bool = Boolean.FALSE;
                final ?? r1 = new IHostOpenDepend.IScanResultCallback() { // from class: X.0K7I
                    @Override // com.bytedance.sdk.xbridge.cn.runtime.depend.IHostOpenDepend.IScanResultCallback
                    public final void onFailure(String msg) {
                        Intrinsics.checkNotNullParameter(msg, "msg");
                        CompletionBlock.DefaultImpls.onFailure$default(callback, 0, msg, null, 4, null);
                    }

                    @Override // com.bytedance.sdk.xbridge.cn.runtime.depend.IHostOpenDepend.IScanResultCallback
                    public final void onSuccess(String result) {
                        String str;
                        int i;
                        Intrinsics.checkNotNullParameter(result, "result");
                        CompletionBlock<C0K7H> completionBlock = callback;
                        XBaseModel xBaseModelCreateXModel = XBridgeKTXKt.createXModel((KClass<XBaseModel>) Reflection.getOrCreateKotlinClass(C0K7H.class));
                        C0K7H c0k7h = (C0K7H) xBaseModelCreateXModel;
                        if (result.length() == 0) {
                            str = "";
                        } else {
                            str = result;
                        }
                        c0k7h.setResult(str);
                        if (result.length() == 0) {
                            i = -7;
                        } else {
                            i = 1;
                        }
                        c0k7h.setCode(i);
                        CompletionBlock.DefaultImpls.onSuccess$default(completionBlock, (XBaseResultModel) xBaseModelCreateXModel, null, 2, null);
                    }
                };
                Activity ownerActivity = bridgeContext.getOwnerActivity();
                if (ownerActivity == null) {
                    r1.onFailure("Context cannot be null");
                    return;
                }
                IPerceptionScanCallback iPerceptionScanCallback = new IPerceptionScanCallback() { // from class: X.0p13
                    @Override // com.ss.android.ugc.aweme.qrcode.presenter.IPerceptionScanCallback
                    public final void onScanFinish(PerceptionScanResult perceptionScanResult) {
                        Intrinsics.checkNotNullParameter(perceptionScanResult, "perceptionScanResult");
                        r1.onSuccess(perceptionScanResult.getText());
                    }
                };
                boolean z = false;
                PerceptionScanStartParam perceptionScanStartParam = new PerceptionScanStartParam(false, 11, false);
                perceptionScanStartParam.setScene("XScanBarcodeMethod");
                if (bool == null) {
                    z = true;
                }
                perceptionScanStartParam.setDisableAutoJump(!z);
                Context actContext = XBridgeMethodHelper.INSTANCE.getActContext(ownerActivity);
                if (actContext == null) {
                    return;
                }
                QrCodeScanImpl.LJIIL().LJIIIIZZ(actContext, perceptionScanStartParam, iPerceptionScanCallback);
            }
        };
    }
}
