package com.bytedance.xbridge.cn.gen;

import X.AbstractC2336561GRn;
import com.bytedance.android.locallife.core.service.LifeServiceManager;
import com.bytedance.ies.xbridge.IDLXBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.model.idl.CompletionBlock;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import com.bytedance.ies.xbridge.model.idl.XBaseResultModel;
import com.bytedance.ies.xbridge.utils.XBridgeKTXKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes48.dex */
public class xbridge2_Creator_openLiveLifeGrouponPage {
    public static IDLXBridgeMethod create() {
        return new AbstractC2336561GRn() { // from class: X.1GRt
            @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(XBaseParamModel xBaseParamModel, CompletionBlock callback, XBridgePlatformType type) {
                Integer numValueOf;
                InterfaceC2336591GRq params = (InterfaceC2336591GRq) xBaseParamModel;
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                Intrinsics.checkNotNullParameter(type, "type");
                if (C01KH.LIZ()) {
                    new AbstractC2336561GRn() { // from class: X.1GRs
                        @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod
                        /* renamed from: LIZJ, reason: merged with bridge method [inline-methods] */
                        public final void handle(InterfaceC2336591GRq params2, CompletionBlock<InterfaceC2336571GRo> callback2, XBridgePlatformType type2) {
                            Intrinsics.checkNotNullParameter(params2, "params");
                            Intrinsics.checkNotNullParameter(callback2, "callback");
                            Intrinsics.checkNotNullParameter(type2, "type");
                            ConcurrentHashMap<Class<?>, Object> concurrentHashMap = LifeServiceManager.LIZ;
                            ((InterfaceC1511230pJu) LifeServiceManager.LIZ(InterfaceC1511230pJu.class)).LJFF(params2);
                            CompletionBlock.DefaultImpls.onSuccess$default(callback2, (XBaseResultModel) XBridgeKTXKt.createXModel(InterfaceC2336571GRo.class), null, 2, null);
                        }
                    }.handle(params, callback, type);
                    return;
                }
                C1GS9 c1gs9 = new C1GS9();
                InterfaceC2336631GRu params2 = params.getParams();
                if (params2 != null) {
                    String pageSource = params.getPageSource();
                    String fromPosition = params2.getFromPosition();
                    String extraRequestParams = params2.getExtraRequestParams();
                    String couponIds = params2.getCouponIds();
                    if (StringUtilsKt.isNonNullOrEmpty(couponIds)) {
                        Number pageType = params.getPageType();
                        if (pageType != null) {
                            numValueOf = Integer.valueOf(pageType.intValue());
                        } else {
                            numValueOf = null;
                        }
                        c1gs9.LIZIZ = numValueOf;
                        c1gs9.LIZJ = couponIds;
                    }
                    c1gs9.LIZ = pageSource;
                    if (fromPosition == null || fromPosition.length() == 0) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("fromJSBMethod_");
                        sb.append(pageSource);
                        fromPosition = StringBuilderCache.release(sb);
                    }
                    c1gs9.LIZLLL = fromPosition;
                    c1gs9.LJ = extraRequestParams;
                }
                C2339711GbW.LIZIZ(c1gs9, null);
                CompletionBlock.DefaultImpls.onSuccess$default(callback, (XBaseResultModel) XBridgeKTXKt.createXModel(InterfaceC2336571GRo.class), null, 2, null);
            }
        };
    }
}
