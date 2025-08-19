package com.bytedance.xbridge.cn.gen;

import android.app.Activity;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.utils.XBridgeKTXKt;
import com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.data.AiDataHolderViewModel;
import defpackage.f1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;

/* loaded from: classes5.dex */
public class xbridge3_Creator_search_copyContentReady {
    public static IDLXBridgeMethod create() {
        return new f1() { // from class: X.0KBd
            @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(IBDXBridgeContext bridgeContext, XBaseParamModel xBaseParamModel, CompletionBlock callback) {
                FragmentActivity fragmentActivity;
                InterfaceC517490KBc params = (InterfaceC517490KBc) xBaseParamModel;
                Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                Activity ownerActivity = bridgeContext.getOwnerActivity();
                if ((ownerActivity instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) ownerActivity) != null) {
                    AiDataHolderViewModel aiDataHolderViewModelLIZ = C517530KBg.LIZ(fragmentActivity);
                    if (aiDataHolderViewModelLIZ == null) {
                        CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "dataHolderVM is null", null, 4, null);
                        return;
                    }
                    String searchID = params.getSearchID();
                    if (searchID.length() == 0) {
                        CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "searchId is empty", null, 4, null);
                        return;
                    }
                    if (params.getCardID().length() == 0) {
                        CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "cardId is empty", null, 4, null);
                        return;
                    }
                    aiDataHolderViewModelLIZ.cl1(searchID, true).LJIIJJI(params.getCardID(), params.getData());
                    XBaseModel xBaseModelCreateXModel = XBridgeKTXKt.createXModel((KClass<XBaseModel>) Reflection.getOrCreateKotlinClass(InterfaceC517470KBa.class));
                    ((InterfaceC517470KBa) xBaseModelCreateXModel).setCode(1);
                    CompletionBlock.DefaultImpls.onSuccess$default(callback, (XBaseResultModel) xBaseModelCreateXModel, null, 2, null);
                    return;
                }
                CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "activity is null", null, 4, null);
            }
        };
    }
}
