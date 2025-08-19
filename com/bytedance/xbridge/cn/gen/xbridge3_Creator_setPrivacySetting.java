package com.bytedance.xbridge.cn.gen;

import X.AbstractC516590K7q;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.utils.XBridgeKTXKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* loaded from: classes5.dex */
public class xbridge3_Creator_setPrivacySetting {
    public static IDLXBridgeMethod create() {
        return new AbstractC516590K7q() { // from class: X.0K7u
            @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(IBDXBridgeContext bridgeContext, XBaseParamModel xBaseParamModel, CompletionBlock callback) {
                InterfaceC516620K7t params = (InterfaceC516620K7t) xBaseParamModel;
                Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                try {
                    String key = params.getKey();
                    String value = params.getValue();
                    Integer intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(value);
                    if (intOrNull != null) {
                        C0W1N.LIZIZ.LIZJ(intOrNull.intValue(), key);
                    } else {
                        C0W1N c0w1n = C0W1N.LIZIZ;
                        if (value != null) {
                            c0w1n.LIZ.storeString(key, value);
                        } else {
                            c0w1n.getClass();
                        }
                    }
                    XBaseModel xBaseModelCreateXModel = XBridgeKTXKt.createXModel((Class<XBaseModel>) InterfaceC516600K7r.class);
                    ((InterfaceC516600K7r) xBaseModelCreateXModel).setCode(1);
                    CompletionBlock.DefaultImpls.onSuccess$default(callback, (XBaseResultModel) xBaseModelCreateXModel, null, 2, null);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.set.hy.set25", "h", "java/lang/Throwable", ProfileManager.VERSION);
                    String message = th.getMessage();
                    if (message == null) {
                        message = "";
                    }
                    XBaseModel xBaseModelCreateXModel2 = XBridgeKTXKt.createXModel((Class<XBaseModel>) InterfaceC516600K7r.class);
                    ((InterfaceC516600K7r) xBaseModelCreateXModel2).setCode(0);
                    callback.onFailure(0, message, (XBaseResultModel) xBaseModelCreateXModel2);
                }
            }
        };
    }
}
