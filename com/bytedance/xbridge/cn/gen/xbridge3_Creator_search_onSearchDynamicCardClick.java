package com.bytedance.xbridge.cn.gen;

import X.C0K8B;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.playet.SearchPlayletRecommendModule;
import com.ss.android.ugc.aweme.discover.ui.search.jsbridge.xbridge.idl_bridges.DynamicCardClickAction;
import com.ss.android.ugc.aweme.search.dynamic.core.DynamicCardContext;
import com.ss.ugc.android.cachalot.core.CachalotContext;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public class xbridge3_Creator_search_onSearchDynamicCardClick {
    public static IDLXBridgeMethod create() {
        return new C0K8B() { // from class: X.0KBf
            /* JADX WARN: Type inference failed for: r0v8, types: [X.0YsM] */
            @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(IBDXBridgeContext bridgeContext, XBaseParamModel xBaseParamModel, CompletionBlock callback) {
                DynamicCardContext dynamicCardContext;
                C0K8D params = (C0K8D) xBaseParamModel;
                Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                ContextProviderFactory contextProviderFactory = (ContextProviderFactory) bridgeContext.getService(ContextProviderFactory.class);
                if (contextProviderFactory != null && (dynamicCardContext = (DynamicCardContext) contextProviderFactory.provideInstance(DynamicCardContext.class)) != null && Intrinsics.areEqual(params.getAction(), DynamicCardClickAction.PLAYLET_RECOMMEND.getAction())) {
                    new Object() { // from class: X.0YsM
                        public final void LIZ(DynamicCardContext cardContext, C0K8D params2) {
                            CachalotContext cachalotContext;
                            C0ZHL c0zhl;
                            C874120YAt c874120YAt;
                            Object next;
                            Intrinsics.checkNotNullParameter(cardContext, "cardContext");
                            Intrinsics.checkNotNullParameter(params2, "params");
                            C0YD0 c0yd0LIZ = cardContext.l.LIZ();
                            String cid = null;
                            if ((c0yd0LIZ instanceof C0YD0) && c0yd0LIZ != null) {
                                List<String> list = C892120YsR.LIZ;
                                String cardTypeName = c0yd0LIZ.LIZ.getCardTypeName();
                                C892150YsU c892150YsU = C892120YsR.LIZIZ;
                                if (c892150YsU.LIZIZ() && CollectionsKt___CollectionsKt.contains(C892120YsR.LIZ, cardTypeName) && c892150YsU.LIZ() && (cachalotContext = (CachalotContext) cardContext.LIZ("extra_cachalot_context")) != null && (c0zhl = (C0ZHL) cachalotContext.LIZLLL(C0ZHL.class)) != null && (c874120YAt = c0zhl.LIZLLL) != null) {
                                    Iterator<T> it = c874120YAt.LIZIZ().iterator();
                                    while (true) {
                                        if (it.hasNext()) {
                                            next = it.next();
                                            if (next instanceof SearchPlayletRecommendModule) {
                                                break;
                                            }
                                        } else {
                                            next = null;
                                            break;
                                        }
                                    }
                                    if (!(next instanceof SearchPlayletRecommendModule)) {
                                        next = null;
                                    }
                                    SearchPlayletRecommendModule searchPlayletRecommendModule = (SearchPlayletRecommendModule) next;
                                    if (searchPlayletRecommendModule != null) {
                                        C0K8C params3 = params2.getParams();
                                        if (params3 != null) {
                                            cid = params3.getCid();
                                        }
                                        searchPlayletRecommendModule.K0(cid, cardContext);
                                    }
                                }
                            }
                        }
                    }.LIZ(dynamicCardContext, params);
                }
            }
        };
    }
}
