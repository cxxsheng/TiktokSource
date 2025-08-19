package com.bytedance.xbridge.cn.gen;

import X.AbstractC1016940cSf;
import android.app.Activity;
import android.content.Intent;
import com.GlobalProxyLancet;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.utils.XBridgeKTXKt;
import com.ss.android.ugc.aweme.chsi_auth.ChsiAuthActivity;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes17.dex */
public class xbridge3_Creator_localLife_openStudentCert {
    public static IDLXBridgeMethod create() {
        return new AbstractC1016940cSf() { // from class: X.0cSg
            @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(IBDXBridgeContext bridgeContext, XBaseParamModel xBaseParamModel, final CompletionBlock callback) {
                InterfaceC1016960cSh params = (InterfaceC1016960cSh) xBaseParamModel;
                Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                Activity ownerActivity = bridgeContext.getOwnerActivity();
                if (ownerActivity != null) {
                    ChsiAuthActivity.x = new InterfaceC1018500cVB() { // from class: X.0cSd
                        @Override // X.InterfaceC1018500cVB
                        public final void onSuccess() {
                            CompletionBlock<InterfaceC1016930cSe> completionBlock = callback;
                            XBaseModel xBaseModelCreateXModel = XBridgeKTXKt.createXModel((Class<XBaseModel>) InterfaceC1016930cSe.class);
                            ((InterfaceC1016930cSe) xBaseModelCreateXModel).setResult("");
                            CompletionBlock.DefaultImpls.onSuccess$default(completionBlock, (XBaseResultModel) xBaseModelCreateXModel, null, 2, null);
                        }

                        @Override // X.InterfaceC1018500cVB
                        public final void onFail(int i, String failureMsg) throws JSONException {
                            Intrinsics.checkNotNullParameter(failureMsg, "failureMsg");
                            CompletionBlock<InterfaceC1016930cSe> completionBlock = callback;
                            XBaseModel xBaseModelCreateXModel = XBridgeKTXKt.createXModel((Class<XBaseModel>) InterfaceC1016930cSe.class);
                            JSONObject jSONObject = new JSONObject();
                            jSONObject.put("code", i);
                            jSONObject.put("message", failureMsg);
                            ((InterfaceC1016930cSe) xBaseModelCreateXModel).setResult(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                            CompletionBlock.DefaultImpls.onSuccess$default(completionBlock, (XBaseResultModel) xBaseModelCreateXModel, null, 2, null);
                        }
                    };
                    Intent intent = new Intent(ownerActivity, (Class<?>) ChsiAuthActivity.class);
                    intent.putExtra("configInfo", params.getConfigInfo());
                    GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(ownerActivity, intent);
                }
            }
        };
    }
}
