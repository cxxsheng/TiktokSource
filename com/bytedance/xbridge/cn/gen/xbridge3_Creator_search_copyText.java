package com.bytedance.xbridge.cn.gen;

import android.app.Activity;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.utils.XBridgeKTXKt;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.data.AiCardClientDataHolder;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.viewmodel.SearchAiViewModel;
import com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.data.AiDataHolderViewModel;
import com.ss.ugc.android.cachalot.core.model.FeedStructModel;
import defpackage.g1;
import kotlin.jvm.internal.ALambdaS94S1200000_12;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes5.dex */
public class xbridge3_Creator_search_copyText {
    public static IDLXBridgeMethod create() {
        return new g1() { // from class: X.0KBk
            @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(IBDXBridgeContext bridgeContext, XBaseParamModel xBaseParamModel, CompletionBlock callback) {
                FragmentActivity fragmentActivity;
                InterfaceC517550KBi params = (InterfaceC517550KBi) xBaseParamModel;
                Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                Activity ownerActivity = bridgeContext.getOwnerActivity();
                if ((ownerActivity instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) ownerActivity) != null) {
                    SearchAiViewModel searchAiViewModelLIZ = C517580KBl.LIZ(fragmentActivity);
                    AiDataHolderViewModel aiDataHolderViewModelLIZ = C517530KBg.LIZ(fragmentActivity);
                    if (searchAiViewModelLIZ == null) {
                        CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "aiViewModel is null", null, 4, null);
                        return;
                    }
                    if (aiDataHolderViewModelLIZ == null) {
                        CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "dataHolderVM is null", null, 4, null);
                        return;
                    }
                    String searchID = params.getSearchID();
                    if (searchID.length() == 0) {
                        CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "searchId is empty", null, 4, null);
                        return;
                    }
                    AiCardClientDataHolder aiCardClientDataHolderCl1 = aiDataHolderViewModelLIZ.cl1(searchID, true);
                    StringBuilder sb = new StringBuilder();
                    FeedStructModel feedStructModel = aiCardClientDataHolderCl1.h;
                    if (feedStructModel != null) {
                        feedStructModel.traverseLeafNode(new ALambdaS94S1200000_12(searchID, aiCardClientDataHolderCl1, sb, 36));
                    }
                    if (sb.length() == 0) {
                        CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "copyContent is empty", null, 4, null);
                        return;
                    }
                    try {
                        C829170WXw.LIZ(fragmentActivity, sb.toString(), TokenCert.Companion.with("bpea-search_ai_copy_ai_result"));
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.ai.specificbiz.br.id.sea293", "h", "java/lang/Exception", ProfileManager.VERSION);
                        String message = e.getMessage();
                        if (message == null) {
                            message = "unknown";
                        }
                        CompletionBlock.DefaultImpls.onFailure$default(callback, 0, message, null, 4, null);
                    }
                    InterfaceC517540KBh interfaceC517540KBh = (InterfaceC517540KBh) XBridgeKTXKt.createXModel(Reflection.getOrCreateKotlinClass(InterfaceC517540KBh.class));
                    interfaceC517540KBh.setCode(1);
                    CompletionBlock.DefaultImpls.onSuccess$default(callback, interfaceC517540KBh, null, 2, null);
                    return;
                }
                CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "activity is null", null, 4, null);
            }
        };
    }
}
