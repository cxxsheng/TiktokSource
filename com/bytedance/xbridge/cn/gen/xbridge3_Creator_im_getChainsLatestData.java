package com.bytedance.xbridge.cn.gen;

import X.C18HM;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.utils.XBridgeKTXKt;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public class xbridge3_Creator_im_getChainsLatestData {
    public static IDLXBridgeMethod create() {
        return new C18HM() { // from class: X.18HP
            @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(IBDXBridgeContext bridgeContext, XBaseParamModel xBaseParamModel, CompletionBlock callback) {
                C18HO params = (C18HO) xBaseParamModel;
                Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                String chainsId = params.getChainsId();
                String conversationId = params.getConversationId();
                long jCurrentTimeMillis = System.currentTimeMillis();
                if (chainsId.length() > 0) {
                    C1731270v2o c1731270v2oLIZIZ = C1754270vdu.LIZIZ().LIZIZ(conversationId, chainsId);
                    if (c1731270v2oLIZIZ != null) {
                        if (C581720Mkx.LJI(c1731270v2oLIZIZ)) {
                            CompletionBlock.DefaultImpls.onFailure$default(callback, -3, null, null, 6, null);
                            C553401yz.LIZ(-3, this.a, System.currentTimeMillis() - jCurrentTimeMillis, String.valueOf(params.toJSON()), null, null);
                            return;
                        }
                        ArrayList arrayList = new ArrayList();
                        List<C18HR> listLIZ = c1731270v2oLIZIZ.LIZ();
                        if (listLIZ != null) {
                            for (C18HR c18hr : listLIZ) {
                                C18HQ c18hq = (C18HQ) XBridgeKTXKt.createXModel(C18HQ.class);
                                c18hq.setEntryId(c18hr.LIZ());
                                c18hq.setEntryText(c18hr.LIZIZ());
                                c18hq.setEntryCreateUid(c18hr.LIZJ());
                                arrayList.add(c18hq);
                            }
                        }
                        C18HN c18hn = (C18HN) XBridgeKTXKt.createXModel(C18HN.class);
                        c18hn.setServerCode(Integer.valueOf(c1731270v2oLIZIZ.LJ()));
                        c18hn.setServerMessage(c1731270v2oLIZIZ.LJFF());
                        c18hn.setChainsInfoList(arrayList);
                        CompletionBlock.DefaultImpls.onSuccess$default(callback, c18hn, null, 2, null);
                        C553401yz.LIZ(1, this.a, System.currentTimeMillis() - jCurrentTimeMillis, String.valueOf(params.toJSON()), null, null);
                        return;
                    }
                    CompletionBlock.DefaultImpls.onSuccess$default(callback, (XBaseResultModel) XBridgeKTXKt.createXModel(C18HN.class), null, 2, null);
                    C553401yz.LIZ(1, this.a, System.currentTimeMillis() - jCurrentTimeMillis, String.valueOf(params.toJSON()), "response is null", null);
                    return;
                }
                CompletionBlock.DefaultImpls.onFailure$default(callback, 0, null, null, 6, null);
                C553401yz.LIZ(0, this.a, System.currentTimeMillis() - jCurrentTimeMillis, String.valueOf(params.toJSON()), null, null);
            }
        };
    }
}
