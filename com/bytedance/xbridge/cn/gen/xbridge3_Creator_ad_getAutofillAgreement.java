package com.bytedance.xbridge.cn.gen;

import X.AbstractC1497370oxY;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.utils.XBridgeKTXKt;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.bullet.bridge.commerce.UserAuthStatusApi;
import java.util.concurrent.ExecutionException;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public class xbridge3_Creator_ad_getAutofillAgreement {
    public static IDLXBridgeMethod create() {
        return new AbstractC1497370oxY() { // from class: X.0oxc
            @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(IBDXBridgeContext bridgeContext, XBaseParamModel params, CompletionBlock callback) throws ExecutionException, InterruptedException {
                Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                UserAuthStatusApi.RealApi realApi = UserAuthStatusApi.LIZ;
                String curUserId = AccountProxyService.userService().getCurUserId();
                JsonObject jsonObject = new JsonObject();
                jsonObject.addProperty("user_id", curUserId);
                UserAuthStatusApi.AuthResponse authResponse = UserAuthStatusApi.LIZ.userAuthStatus(jsonObject).get();
                Intrinsics.checkNotNullExpressionValue(authResponse, "get(...)");
                UserAuthStatusApi.AuthResponse authResponse2 = authResponse;
                if (authResponse2 != null && authResponse2.getStatus() == 200) {
                    XBaseModel xBaseModelCreateXModel = XBridgeKTXKt.createXModel((Class<XBaseModel>) InterfaceC1497380oxZ.class);
                    InterfaceC1497380oxZ interfaceC1497380oxZ = (InterfaceC1497380oxZ) xBaseModelCreateXModel;
                    boolean z = true;
                    if (authResponse2.isAuthorized() != 1) {
                        z = false;
                    }
                    interfaceC1497380oxZ.setAgree(Boolean.valueOf(z));
                    CompletionBlock.DefaultImpls.onSuccess$default(callback, (XBaseResultModel) xBaseModelCreateXModel, null, 2, null);
                    return;
                }
                XBaseModel xBaseModelCreateXModel2 = XBridgeKTXKt.createXModel((Class<XBaseModel>) InterfaceC1497380oxZ.class);
                ((InterfaceC1497380oxZ) xBaseModelCreateXModel2).setAgree(Boolean.FALSE);
                CompletionBlock.DefaultImpls.onSuccess$default(callback, (XBaseResultModel) xBaseModelCreateXModel2, null, 2, null);
            }
        };
    }
}
