package com.bytedance.xbridge.cn.gen;

import X.AbstractC531540KmD;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.xbridge.IDLXBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.model.idl.CompletionBlock;
import com.bytedance.ies.xbridge.model.idl.XBaseModel;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import com.bytedance.ies.xbridge.model.idl.XBaseResultModel;
import com.bytedance.ies.xbridge.utils.XBridgeKTXKt;
import com.ss.ugc.effectplatform.listener.IEffectPlatformBaseListener;
import com.ss.ugc.effectplatform.model.ExceptionResult;
import com.ss.ugc.effectplatform.model.net.EffectNameModel;
import com.ss.ugc.effectplatform.model.net.RecommendSearchWordsModel;
import com.ss.ugc.effectplatform.model.net.RecommendSearchWordsResponse;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public class xbridge2_Creator_studio_prop_searchRecommendWords {
    public static IDLXBridgeMethod create() {
        return new AbstractC531540KmD() { // from class: X.0KmH
            @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(XBaseParamModel params, final CompletionBlock callback, XBridgePlatformType type) {
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                Intrinsics.checkNotNullParameter(type, "type");
                ContextProviderFactory contextProviderFactory = (ContextProviderFactory) provideContext(ContextProviderFactory.class);
                if (contextProviderFactory == null) {
                    CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "ContextProviderFactory not found", null, 4, null);
                    return;
                }
                C0GDR c0gdr = (C0GDR) contextProviderFactory.provideInstance(C0GU1.class);
                if (c0gdr == null) {
                    CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "IEffectPlatform not found", null, 4, null);
                } else {
                    c0gdr.LJJJJIZL(null, null, new IEffectPlatformBaseListener<RecommendSearchWordsResponse>() { // from class: X.0KmG
                        @Override // com.ss.ugc.effectplatform.listener.IEffectPlatformBaseListener
                        public final void onSuccess(RecommendSearchWordsResponse recommendSearchWordsResponse) {
                            ArrayList arrayList;
                            String search_tips;
                            List<EffectNameModel> effects;
                            RecommendSearchWordsResponse response = recommendSearchWordsResponse;
                            Intrinsics.checkNotNullParameter(response, "response");
                            CompletionBlock<InterfaceC531550KmE> completionBlock = callback;
                            XBaseModel xBaseModelCreateXModel = XBridgeKTXKt.createXModel((Class<XBaseModel>) InterfaceC531550KmE.class);
                            InterfaceC531550KmE interfaceC531550KmE = (InterfaceC531550KmE) xBaseModelCreateXModel;
                            RecommendSearchWordsModel data = response.getData();
                            if (data != null && (effects = data.getEffects()) != null) {
                                arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(effects, 10));
                                Iterator<T> it = effects.iterator();
                                while (it.hasNext()) {
                                    String name = ((EffectNameModel) it.next()).getName();
                                    if (name == null) {
                                        name = "";
                                    }
                                    arrayList.add(name);
                                }
                            } else {
                                arrayList = null;
                            }
                            interfaceC531550KmE.setRecommendWords(arrayList);
                            RecommendSearchWordsModel data2 = response.getData();
                            if (data2 != null) {
                                search_tips = data2.getSearch_tips();
                            } else {
                                search_tips = null;
                            }
                            interfaceC531550KmE.setSearchTips(search_tips);
                            CompletionBlock.DefaultImpls.onSuccess$default(completionBlock, (XBaseResultModel) xBaseModelCreateXModel, null, 2, null);
                        }

                        @Override // com.ss.ugc.effectplatform.listener.IEffectPlatformBaseListener
                        public final void onFail(RecommendSearchWordsResponse recommendSearchWordsResponse, ExceptionResult exception) {
                            Intrinsics.checkNotNullParameter(exception, "exception");
                            InterfaceC531590KmI interfaceC531590KmI = (InterfaceC531590KmI) XBridgeKTXKt.createXModel(InterfaceC531590KmI.class);
                            interfaceC531590KmI.setErrorCode(Integer.valueOf(exception.LIZ));
                            String str = exception.LIZIZ;
                            if (str == null) {
                                str = "error";
                            }
                            interfaceC531590KmI.setErrorDesc(str);
                            CompletionBlock<InterfaceC531550KmE> completionBlock = callback;
                            XBaseModel xBaseModelCreateXModel = XBridgeKTXKt.createXModel((Class<XBaseModel>) InterfaceC531550KmE.class);
                            ((InterfaceC531550KmE) xBaseModelCreateXModel).setError(interfaceC531590KmI);
                            completionBlock.onFailure(0, "", (XBaseResultModel) xBaseModelCreateXModel);
                        }
                    });
                }
            }
        };
    }
}
