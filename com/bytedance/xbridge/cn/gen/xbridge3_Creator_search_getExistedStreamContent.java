package com.bytedance.xbridge.cn.gen;

import X.C0KBO;
import android.app.Activity;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.crash.Ensure;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.utils.XBridgeKTXKt;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.data.AiCardClientDataHolder;
import com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.data.AiDataHolderViewModel;
import com.ss.android.ugc.aweme.search.dynamic.core.DynamicCardContext;
import com.ss.android.ugc.aweme.search.utils.SearchTool;
import java.util.List;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;

/* loaded from: classes5.dex */
public class xbridge3_Creator_search_getExistedStreamContent {
    public static IDLXBridgeMethod create() {
        return new C0KBO() { // from class: X.0KBe
            @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(IBDXBridgeContext bridgeContext, XBaseParamModel xBaseParamModel, CompletionBlock callback) {
                DynamicCardContext dynamicCardContext;
                List<String> listEmptyList;
                FragmentActivity fragmentActivity;
                List<String> list;
                C0KBP params = (C0KBP) xBaseParamModel;
                Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                if (Intrinsics.areEqual(params.getSearchType(), "general")) {
                    try {
                        ContextProviderFactory contextProviderFactory = (ContextProviderFactory) bridgeContext.getService(ContextProviderFactory.class);
                        if (contextProviderFactory != null) {
                            dynamicCardContext = (DynamicCardContext) contextProviderFactory.provideInstance(DynamicCardContext.class);
                        } else {
                            dynamicCardContext = null;
                        }
                        String cardID = params.getCardID();
                        if (dynamicCardContext != null && cardID != null) {
                            XBaseModel xBaseModelCreateXModel = XBridgeKTXKt.createXModel((KClass<XBaseModel>) Reflection.getOrCreateKotlinClass(C0KBM.class));
                            C0KBM c0kbm = (C0KBM) xBaseModelCreateXModel;
                            InterfaceC892650YtI interfaceC892650YtI = dynamicCardContext.c.d;
                            if (interfaceC892650YtI == null || (listEmptyList = interfaceC892650YtI.LJIILLIIL(cardID)) == null) {
                                listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                            }
                            c0kbm.setContent(listEmptyList);
                            CompletionBlock.DefaultImpls.onSuccess$default(callback, (C0KBM) xBaseModelCreateXModel, null, 2, null);
                            return;
                        }
                        return;
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sea.ai.specificbiz.br.id.sea194", "h", "java/lang/Throwable", ProfileManager.VERSION);
                        Lazy lazy = SearchTool.LIZ;
                        String message = th.getMessage();
                        if (message == null) {
                            message = "getExistedStreamContent error";
                        }
                        SearchTool.LJIILL(message);
                        CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "no content", null, 4, null);
                        return;
                    }
                }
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
                    String cardID2 = params.getCardID();
                    if (cardID2 != null && cardID2.length() != 0) {
                        try {
                            XBaseModel xBaseModelCreateXModel2 = XBridgeKTXKt.createXModel((KClass<XBaseModel>) Reflection.getOrCreateKotlinClass(C0KBM.class));
                            C0KBM c0kbm2 = (C0KBM) xBaseModelCreateXModel2;
                            AiCardClientDataHolder aiCardClientDataHolderCl1 = aiDataHolderViewModelLIZ.cl1(searchID, false);
                            String cardID3 = params.getCardID();
                            if (cardID3 == null) {
                                aiCardClientDataHolderCl1.getClass();
                                list = null;
                            } else {
                                list = aiCardClientDataHolderCl1.LJIIIIZZ().get(cardID3);
                            }
                            c0kbm2.setContent(list);
                            CompletionBlock.DefaultImpls.onSuccess$default(callback, (C0KBM) xBaseModelCreateXModel2, null, 2, null);
                            return;
                        } catch (Throwable th2) {
                            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.sea.ai.specificbiz.br.id.sea194", "h", "java/lang/Throwable", ProfileManager.VERSION);
                            Ensure.ensureNotReachHere(th2);
                            String message2 = th2.getMessage();
                            if (message2 == null) {
                                message2 = "unknown error";
                            }
                            CompletionBlock.DefaultImpls.onFailure$default(callback, 0, message2, null, 4, null);
                            return;
                        }
                    }
                    CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "cardID is empty", null, 4, null);
                    return;
                }
                CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "activity is null", null, 4, null);
            }
        };
    }
}
