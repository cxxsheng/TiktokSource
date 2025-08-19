package com.bytedance.xbridge.cn.gen;

import X.AbstractC1221710hmw;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.utils.XBridgeKTXKt;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.aweme.commercialize.search.service.ISearchMotivateService;
import com.ss.android.ugc.aweme.detail.model.BatchDetailList;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.framework.services.dyext.ServiceManagerExt;
import com.ss.android.ugc.aweme.service.IGeneralSearchDataService;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes20.dex */
public class xbridge3_Creator_search_syncAwemeList {
    public static IDLXBridgeMethod create() {
        return new AbstractC1221710hmw() { // from class: X.0hmv
            public final String d = "search_motivate_aweme_list";

            @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(IBDXBridgeContext bridgeContext, XBaseParamModel xBaseParamModel, CompletionBlock callback) {
                List<Aweme> items;
                InterfaceC1221720hmx params = (InterfaceC1221720hmx) xBaseParamModel;
                Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                ServiceManager serviceManager = ServiceManager.get();
                Intrinsics.checkNotNullExpressionValue(serviceManager, "get(...)");
                ISearchMotivateService iSearchMotivateService = (ISearchMotivateService) ServiceManagerExt.getOrDowngrade(serviceManager, Reflection.getOrCreateKotlinClass(ISearchMotivateService.class));
                String cacheKey = params.getCacheKey();
                if (cacheKey == null) {
                    cacheKey = this.d;
                }
                iSearchMotivateService.setCacheKey(cacheKey);
                ServiceManager serviceManager2 = ServiceManager.get();
                Intrinsics.checkNotNullExpressionValue(serviceManager2, "get(...)");
                IGeneralSearchDataService iGeneralSearchDataService = (IGeneralSearchDataService) ServiceManagerExt.getOrDowngrade(serviceManager2, Reflection.getOrCreateKotlinClass(IGeneralSearchDataService.class));
                List<InterfaceC1221730hmy> awemeList = params.getAwemeList();
                if (awemeList != null) {
                    try {
                        ArrayList arrayList = new ArrayList();
                        Iterator<InterfaceC1221730hmy> it = awemeList.iterator();
                        while (it.hasNext()) {
                            Aweme aweme = (Aweme) GsonUtil.fromJson(it.next().getAweme(), new TypeToken<Aweme>() { // from class: X.0hmz
                            }.getType());
                            Intrinsics.checkNotNull(aweme);
                            arrayList.add(aweme);
                        }
                        String cacheKey2 = params.getCacheKey();
                        if (cacheKey2 == null) {
                            cacheKey2 = this.d;
                        }
                        BatchDetailList batchDetailListLIZIZ = iGeneralSearchDataService.LIZIZ(cacheKey2);
                        if (batchDetailListLIZIZ != null) {
                            if (Intrinsics.areEqual((Object) params.getSyncType(), (Object) 0) && (items = batchDetailListLIZIZ.getItems()) != null && items.size() > 0) {
                                arrayList.addAll(0, items);
                            }
                            batchDetailListLIZIZ.setItems(arrayList);
                            String cacheKey3 = params.getCacheKey();
                            if (cacheKey3 == null) {
                                cacheKey3 = this.d;
                            }
                            iGeneralSearchDataService.LIZ(batchDetailListLIZIZ, cacheKey3);
                        } else {
                            BatchDetailList batchDetailList = new BatchDetailList();
                            batchDetailList.setItems(arrayList);
                            String cacheKey4 = params.getCacheKey();
                            if (cacheKey4 == null) {
                                cacheKey4 = this.d;
                            }
                            iGeneralSearchDataService.LIZ(batchDetailList, cacheKey4);
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.motivate.js.XSearchSyncAwemeListMethod", "h", "java/lang/Exception", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    }
                }
                callback.onSuccess((XBaseResultModel) XBridgeKTXKt.createXModel(InterfaceC1221750hn0.class), "");
            }
        };
    }
}
