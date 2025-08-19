package com.bytedance.xbridge.cn.gen;

import X.AbstractC1211810hWy;
import Y.ACallableS389S0100000_1;
import android.app.Activity;
import bolts.Task;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.utils.XBridgeKTXKt;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.hotspot.ab.channel.HotSpotChannelCacheSourceAB;
import com.ss.android.ugc.aweme.search.model.HotSearchAwemeListModel;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes20.dex */
public class xbridge3_Creator_hotSpotBroadcast {
    public static IDLXBridgeMethod create() {
        return new AbstractC1211810hWy() { // from class: X.0hWx
            @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(IBDXBridgeContext bridgeContext, XBaseParamModel xBaseParamModel, CompletionBlock callback) {
                Object obj;
                String string;
                Activity ownerActivity;
                String string2;
                InterfaceC1211820hWz params = (InterfaceC1211820hWz) xBaseParamModel;
                Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                int iLIZIZ = C1320290kLw.LIZIZ(params.getSessionid());
                Map<String, Object> params2 = params.getParams();
                if (params2 != null && (obj = params2.get("hot_search_card_key")) != null && (string = obj.toString()) != null && string.length() > 0 && 1 != 0 && (ownerActivity = bridgeContext.getOwnerActivity()) != null) {
                    Object obj2 = params2.get("hotspot_word");
                    if (obj2 == null || (string2 = obj2.toString()) == null) {
                        string2 = "";
                    }
                    C0YDS c0ydsLIZ = C0YDH.LIZ(ownerActivity);
                    if (c0ydsLIZ != null) {
                        HotSearchAwemeListModel hotSearchAwemeListModelYk1 = c0ydsLIZ.Yk1(string2);
                        if (iLIZIZ != -1) {
                            List<Aweme> listLLLILZJ = C1IUN.LIZJ.LLLILZJ(iLIZIZ);
                            hotSearchAwemeListModelYk1.setData(string, listLLLILZJ);
                            HotSpotChannelCacheSourceAB.LIZ.getClass();
                            if (HotSpotChannelCacheSourceAB.LIZ()) {
                                Task.callInBackground(new ACallableS389S0100000_1(listLLLILZJ, 0));
                            }
                            CompletionBlock.DefaultImpls.onSuccess$default(callback, (XBaseResultModel) XBridgeKTXKt.createXModel(Reflection.getOrCreateKotlinClass(InterfaceC1211830hX0.class)), null, 2, null);
                            return;
                        }
                        CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "sessionId异常", null, 4, null);
                    }
                }
            }
        };
    }
}
