package com.bytedance.xbridge.cn.gen;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.xbridge.IDLXBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.model.context.XContextProviderFactory;
import com.bytedance.ies.xbridge.model.idl.CompletionBlock;
import com.bytedance.ies.xbridge.model.idl.XBaseModel;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import com.bytedance.ies.xbridge.model.idl.XBaseResultModel;
import com.bytedance.ies.xbridge.utils.XBridgeKTXKt;
import com.ss.android.ugc.aweme.openplatform.api.model.AuthJsbType;
import com.ss.android.ugc.aweme.openplatform.serviceimpl.OpenPlatformServiceImpl;
import defpackage.o0;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes5.dex */
public class xbridge2_Creator_of_showRealNamePage {
    public static IDLXBridgeMethod create() {
        return new o0() { // from class: X.0LJf
            @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(XBaseParamModel xBaseParamModel, final CompletionBlock callback, XBridgePlatformType type) {
                boolean zBooleanValue;
                XContextProviderFactory contextProviderFactory;
                Context context;
                ContextProviderFactory contextProviderFactory2;
                InterfaceC545110LJi params = (InterfaceC545110LJi) xBaseParamModel;
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                Intrinsics.checkNotNullParameter(type, "type");
                if (TextUtils.isEmpty(params.getClientKey())) {
                    CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "client_key is empty", null, 4, null);
                    return;
                }
                if (TextUtils.isEmpty(params.getSourceFrom())) {
                    CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "source_from is empty", null, 4, null);
                    return;
                }
                if (params.isLandspace() == null) {
                    zBooleanValue = false;
                } else {
                    Boolean boolIsLandspace = params.isLandspace();
                    Intrinsics.checkNotNull(boolIsLandspace);
                    zBooleanValue = boolIsLandspace.booleanValue();
                }
                String clientKey = params.getClientKey();
                Bundle bundle = new Bundle();
                bundle.putString("_bytedance_params_client_key", params.getClientKey());
                C0LJS c0ljs = new C0LJS(!zBooleanValue, clientKey, bundle, AuthJsbType.AUTH_NORMAL);
                XContextProviderFactory contextProviderFactory3 = getContextProviderFactory();
                if (((contextProviderFactory3 != null && (contextProviderFactory2 = (ContextProviderFactory) contextProviderFactory3.provideInstance(ContextProviderFactory.class)) != null && (context = (Context) contextProviderFactory2.provideInstance(Context.class)) != null) || ((contextProviderFactory = getContextProviderFactory()) != null && (context = (Context) contextProviderFactory.provideInstance(Context.class)) != null)) && (context instanceof FragmentActivity)) {
                    FragmentActivity fragmentActivity = (FragmentActivity) context;
                    if (fragmentActivity == null) {
                        CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "can not get activity", null, 4, null);
                        return;
                    } else {
                        OpenPlatformServiceImpl.LJJIII().LJIJI(fragmentActivity, c0ljs, new C0LIX() { // from class: X.0LJg
                            @Override // X.C0LIX
                            public final void onResult(boolean z, int i, String str, JSONObject jSONObject) {
                                String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
                                String str2 = str;
                                if (z) {
                                    CompletionBlock<InterfaceC545100LJh> completionBlock = callback;
                                    XBaseModel xBaseModelCreateXModel = XBridgeKTXKt.createXModel((Class<XBaseModel>) InterfaceC545100LJh.class);
                                    InterfaceC545100LJh interfaceC545100LJh = (InterfaceC545100LJh) xBaseModelCreateXModel;
                                    interfaceC545100LJh.setCode(1);
                                    interfaceC545100LJh.setErrorMsg("success");
                                    if (jSONObject != null) {
                                        strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
                                    } else {
                                        strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = null;
                                    }
                                    interfaceC545100LJh.setResponse(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                                    CompletionBlock.DefaultImpls.onSuccess$default(completionBlock, (XBaseResultModel) xBaseModelCreateXModel, null, 2, null);
                                    return;
                                }
                                CompletionBlock<InterfaceC545100LJh> completionBlock2 = callback;
                                if (str2 == null) {
                                    str2 = "unknown";
                                }
                                CompletionBlock.DefaultImpls.onFailure$default(completionBlock2, 0, str2, null, 4, null);
                            }
                        });
                        return;
                    }
                }
                CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "activity is null", null, 4, null);
            }
        };
    }
}
