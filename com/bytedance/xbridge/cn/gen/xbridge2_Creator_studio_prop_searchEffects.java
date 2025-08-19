package com.bytedance.xbridge.cn.gen;

import X.AbstractC1838460xph;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.xbridge.IDLXBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.model.idl.CompletionBlock;
import com.bytedance.ies.xbridge.model.idl.XBaseModel;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import com.bytedance.ies.xbridge.model.idl.XBaseResultModel;
import com.bytedance.ies.xbridge.utils.XBridgeKTXKt;
import com.ss.android.ugc.effectmanager.common.task.ExceptionResult;
import com.ss.android.ugc.effectmanager.effect.listener.ISearchEffectListenerV2;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.effectmanager.effect.model.SearchEffectModel;
import com.ss.android.ugc.effectmanager.effect.model.net.SearchEffectResponseV2;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public class xbridge2_Creator_studio_prop_searchEffects {
    public static IDLXBridgeMethod create() {
        return new AbstractC1838460xph() { // from class: X.0xpi
            @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(XBaseParamModel xBaseParamModel, final CompletionBlock callback, XBridgePlatformType type) {
                InterfaceC1838480xpj params = (InterfaceC1838480xpj) xBaseParamModel;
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
                    return;
                }
                final C0RHL c0rhl = (C0RHL) contextProviderFactory.provideInstance(C0RHL.class);
                if (c0rhl == null) {
                    CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "StickerCoreApiComponent not found", null, 4, null);
                    return;
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                Object xValue = getXValue(params.getExtraParameters());
                if (xValue instanceof Map) {
                    for (Map.Entry entry : ((Map) xValue).entrySet()) {
                        if (entry.getKey() != null && entry.getValue() != null && (entry.getKey() instanceof String)) {
                            Object key = entry.getKey();
                            Intrinsics.checkNotNull(key, "null cannot be cast to non-null type kotlin.String");
                            linkedHashMap.put(key, String.valueOf(entry.getValue()));
                        }
                    }
                }
                c0gdr.LJJJJZ(null, params.getSearchID(), params.getPageCount().intValue(), params.getCursor().intValue(), params.getKeyword(), linkedHashMap, new ISearchEffectListenerV2() { // from class: X.0xpe
                    @Override // com.ss.android.ugc.effectmanager.effect.listener.ISearchEffectListenerV2
                    public final void onFail(ExceptionResult e) {
                        Intrinsics.checkNotNullParameter(e, "e");
                        InterfaceC1838490xpk interfaceC1838490xpk = (InterfaceC1838490xpk) XBridgeKTXKt.createXModel(InterfaceC1838490xpk.class);
                        interfaceC1838490xpk.setErrorCode(Integer.valueOf(e.getErrorCode()));
                        String msg = e.getMsg();
                        if (msg == null) {
                            msg = "error";
                        }
                        interfaceC1838490xpk.setErrorDesc(msg);
                        CompletionBlock<InterfaceC1838450xpg> completionBlock = callback;
                        XBaseModel xBaseModelCreateXModel = XBridgeKTXKt.createXModel((Class<XBaseModel>) InterfaceC1838450xpg.class);
                        ((InterfaceC1838450xpg) xBaseModelCreateXModel).setError(interfaceC1838490xpk);
                        completionBlock.onFailure(0, "", (XBaseResultModel) xBaseModelCreateXModel);
                    }

                    @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
                    public final void onSuccess(SearchEffectResponseV2 searchEffectResponseV2) {
                        String search_id;
                        int cursor;
                        Boolean boolValueOf;
                        Boolean use_hot;
                        String search_tips;
                        List<Effect> collectionList;
                        List<Effect> bindEffects;
                        List<Effect> effectList;
                        SearchEffectResponseV2 response = searchEffectResponseV2;
                        Intrinsics.checkNotNullParameter(response, "response");
                        XBaseModel xBaseModelCreateXModel = XBridgeKTXKt.createXModel((Class<XBaseModel>) InterfaceC1838440xpf.class);
                        C0RHL c0rhl2 = c0rhl;
                        InterfaceC1838440xpf interfaceC1838440xpf = (InterfaceC1838440xpf) xBaseModelCreateXModel;
                        SearchEffectModel data = response.getData();
                        if (data == null || (search_id = data.getSearch_id()) == null) {
                            search_id = "";
                        }
                        interfaceC1838440xpf.setSearchID(search_id);
                        SearchEffectModel data2 = response.getData();
                        if (data2 != null) {
                            cursor = data2.getCursor();
                        } else {
                            cursor = 0;
                        }
                        interfaceC1838440xpf.setCursor(Integer.valueOf(cursor));
                        SearchEffectModel data3 = response.getData();
                        if (data3 != null) {
                            boolValueOf = Boolean.valueOf(data3.getHas_more());
                        } else {
                            boolValueOf = Boolean.FALSE;
                        }
                        interfaceC1838440xpf.setHasMore(boolValueOf);
                        SearchEffectModel data4 = response.getData();
                        if (data4 == null || (use_hot = data4.getUse_hot()) == null) {
                            use_hot = Boolean.FALSE;
                        }
                        interfaceC1838440xpf.setUseHot(use_hot);
                        SearchEffectModel data5 = response.getData();
                        if (data5 == null || (search_tips = data5.getSearch_tips()) == null) {
                            search_tips = "";
                        }
                        interfaceC1838440xpf.setSearchTips(search_tips);
                        SearchEffectModel data6 = response.getData();
                        if (data6 != null && (effectList = data6.getEffectList()) != null) {
                            List<Effect> mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) effectList);
                            c0rhl2.B().LJJIJIIJIL().LIZ().LIZ("", mutableList);
                            interfaceC1838440xpf.setEffects(C1423590n2Y.LIZ(mutableList));
                        }
                        SearchEffectModel data7 = response.getData();
                        if (data7 != null && (bindEffects = data7.getBindEffects()) != null) {
                            List<Effect> mutableList2 = CollectionsKt___CollectionsKt.toMutableList((Collection) bindEffects);
                            c0rhl2.B().LJJIJIIJIL().LIZ().LIZ("", mutableList2);
                            interfaceC1838440xpf.setBindEffects(C1423590n2Y.LIZ(mutableList2));
                        }
                        SearchEffectModel data8 = response.getData();
                        if (data8 != null && (collectionList = data8.getCollectionList()) != null) {
                            List<Effect> mutableList3 = CollectionsKt___CollectionsKt.toMutableList((Collection) collectionList);
                            c0rhl2.B().LJJIJIIJIL().LIZ().LIZ("", mutableList3);
                            interfaceC1838440xpf.setCollection(C1423590n2Y.LIZ(mutableList3));
                        }
                        CompletionBlock<InterfaceC1838450xpg> completionBlock = callback;
                        XBaseModel xBaseModelCreateXModel2 = XBridgeKTXKt.createXModel((Class<XBaseModel>) InterfaceC1838450xpg.class);
                        ((InterfaceC1838450xpg) xBaseModelCreateXModel2).setSearchEffectsModel(interfaceC1838440xpf);
                        CompletionBlock.DefaultImpls.onSuccess$default(completionBlock, (XBaseResultModel) xBaseModelCreateXModel2, null, 2, null);
                    }
                });
            }
        };
    }
}
