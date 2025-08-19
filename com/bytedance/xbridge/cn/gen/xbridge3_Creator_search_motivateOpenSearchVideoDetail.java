package com.bytedance.xbridge.cn.gen;

import X.AbstractC1219420hjF;
import android.os.Bundle;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.utils.XBridgeKTXKt;
import com.ss.android.ugc.aweme.detail.model.BatchDetailList;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.flowfeed.utils.p;
import com.ss.android.ugc.aweme.flowfeed.utils.q;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.framework.services.dyext.ServiceManagerExt;
import com.ss.android.ugc.aweme.service.IGeneralSearchDataService;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes20.dex */
public class xbridge3_Creator_search_motivateOpenSearchVideoDetail {
    public static IDLXBridgeMethod create() {
        return new AbstractC1219420hjF() { // from class: X.0hjE
            @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(IBDXBridgeContext bridgeContext, XBaseParamModel xBaseParamModel, CompletionBlock callback) {
                List<Aweme> items;
                List<Aweme> items2;
                InterfaceC1219430hjG params = (InterfaceC1219430hjG) xBaseParamModel;
                Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                ServiceManager serviceManager = ServiceManager.get();
                Intrinsics.checkNotNullExpressionValue(serviceManager, "get(...)");
                IGeneralSearchDataService iGeneralSearchDataService = (IGeneralSearchDataService) ServiceManagerExt.getOrDowngrade(serviceManager, Reflection.getOrCreateKotlinClass(IGeneralSearchDataService.class));
                String cacheKey = params.getCacheKey();
                if (cacheKey == null) {
                    cacheKey = "";
                }
                BatchDetailList batchDetailListLIZIZ = iGeneralSearchDataService.LIZIZ(cacheKey);
                if (batchDetailListLIZIZ != null && (items = batchDetailListLIZIZ.getItems()) != null && !items.isEmpty()) {
                    if (batchDetailListLIZIZ != null && (items2 = batchDetailListLIZIZ.getItems()) != null) {
                        if (params.getAwemeIndex().intValue() >= 0 && params.getAwemeIndex().intValue() < items2.size()) {
                            C562600LvD.LIZ = new AbstractC1023460cdB<Aweme, List<? extends Aweme>>(items2) { // from class: X.0Fvj
                                public final List<Aweme> a;

                                @Override // X.C0G80
                                public final boolean checkParams(Object... params2) {
                                    Intrinsics.checkNotNullParameter(params2, "params");
                                    return true;
                                }

                                @Override // X.AbstractC1023460cdB
                                public final boolean isHasMore() {
                                    return false;
                                }

                                @Override // X.AbstractC1023460cdB
                                public final void loadMoreList(Object... params2) {
                                    Intrinsics.checkNotNullParameter(params2, "params");
                                }

                                @Override // X.AbstractC1023460cdB
                                public final void refreshList(Object... params2) {
                                    Intrinsics.checkNotNullParameter(params2, "params");
                                }

                                @Override // X.AbstractC1023460cdB
                                public final List<Aweme> getItems() {
                                    return this.a;
                                }

                                /* JADX WARN: Multi-variable type inference failed */
                                {
                                    Intrinsics.checkNotNullParameter(items2, "awemeList");
                                    this.a = items2;
                                    this.mData = items2;
                                }
                            };
                            Aweme aweme = items2.get(params.getAwemeIndex().intValue());
                            Bundle bundle = new Bundle();
                            bundle.putString("id", aweme.getAid());
                            bundle.putString("refer", "general_search");
                            bundle.putString("video_from", "from_search_mix");
                            bundle.putInt("page_type", 9);
                            bundle.putBoolean("is_search_ad_motivate", true);
                            String strLIZ = p.LIZ("key_container_default", aweme.getAid());
                            String strLIZ2 = p.LIZ(null, aweme.getAid());
                            q qVar = q.a.LIZ;
                            p pVarLIZJ = qVar.LIZJ(strLIZ);
                            if ((pVarLIZJ != null || (pVarLIZJ = qVar.LIZJ(strLIZ2)) != null) && pVarLIZJ.LJI != null) {
                                C0Y1L.LIZIZ().LIZLLL(pVarLIZJ.LJI);
                                C0Y1L.LIZIZ().LIZJ = -1L;
                                C0Y1L.LIZIZ().LJII = true;
                                bundle.putString("search_share_id", strLIZ);
                            }
                            SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(bridgeContext.getOwnerActivity(), "//aweme/detail");
                            smartRouteBuildRoute.withParam(bundle);
                            smartRouteBuildRoute.open();
                            callback.onSuccess((XBaseResultModel) XBridgeKTXKt.createXModel(InterfaceC1219440hjH.class), "");
                            return;
                        }
                        CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "wrong index", null, 4, null);
                        return;
                    }
                    return;
                }
                CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "awemeList is empty", null, 4, null);
            }
        };
    }
}
