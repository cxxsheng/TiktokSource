package com.bytedance.xbridge.cn.gen;

import X.AbstractC1493510orK;
import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.xbridge.IDLXBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.model.context.XContextProviderFactory;
import com.bytedance.ies.xbridge.model.idl.CompletionBlock;
import com.bytedance.ies.xbridge.model.idl.XBaseModel;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import com.bytedance.ies.xbridge.model.idl.XBaseResultModel;
import com.bytedance.ies.xbridge.utils.XBridgeKTXKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public class xbridge2_Creator_showAuthCaptchaPopUp {
    public static IDLXBridgeMethod create() {
        return new AbstractC1493510orK() { // from class: X.0orO
            @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(XBaseParamModel xBaseParamModel, final CompletionBlock callback, XBridgePlatformType type) {
                XContextProviderFactory contextProviderFactory;
                Context context;
                ContextProviderFactory contextProviderFactory2;
                InterfaceC1493560orP params = (InterfaceC1493560orP) xBaseParamModel;
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                Intrinsics.checkNotNullParameter(type, "type");
                XContextProviderFactory contextProviderFactory3 = getContextProviderFactory();
                if (((contextProviderFactory3 != null && (contextProviderFactory2 = (ContextProviderFactory) contextProviderFactory3.provideInstance(ContextProviderFactory.class)) != null && (context = (Context) contextProviderFactory2.provideInstance(Context.class)) != null) || ((contextProviderFactory = getContextProviderFactory()) != null && (context = (Context) contextProviderFactory.provideInstance(Context.class)) != null)) && (context instanceof FragmentActivity)) {
                    C2265651DfM.LIZ((FragmentActivity) context, params.getClientKey(), null, params.getMobile(), new InterfaceC2265671DfO() { // from class: X.0orN
                        @Override // X.InterfaceC2265671DfO
                        public final void onCancel() {
                            CompletionBlock<InterfaceC1493530orM> completionBlock = callback;
                            XBaseModel xBaseModelCreateXModel = XBridgeKTXKt.createXModel((Class<XBaseModel>) InterfaceC1493530orM.class);
                            InterfaceC1493530orM interfaceC1493530orM = (InterfaceC1493530orM) xBaseModelCreateXModel;
                            interfaceC1493530orM.setErrCode(-1);
                            interfaceC1493530orM.setErrMsg("cancel");
                            CompletionBlock.DefaultImpls.onSuccess$default(completionBlock, (XBaseResultModel) xBaseModelCreateXModel, null, 2, null);
                        }

                        @Override // X.InterfaceC2265671DfO
                        public final void onSuccess() {
                            CompletionBlock<InterfaceC1493530orM> completionBlock = callback;
                            XBaseModel xBaseModelCreateXModel = XBridgeKTXKt.createXModel((Class<XBaseModel>) InterfaceC1493530orM.class);
                            InterfaceC1493530orM interfaceC1493530orM = (InterfaceC1493530orM) xBaseModelCreateXModel;
                            interfaceC1493530orM.setErrCode(0);
                            interfaceC1493530orM.setErrMsg("success");
                            CompletionBlock.DefaultImpls.onSuccess$default(completionBlock, (XBaseResultModel) xBaseModelCreateXModel, null, 2, null);
                        }
                    });
                } else {
                    CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "activity is null", null, 4, null);
                }
            }
        };
    }
}
