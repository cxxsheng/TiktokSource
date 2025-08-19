package com.bytedance.xbridge.cn.gen;

import X.AbstractC528260Kgv;
import android.text.TextUtils;
import com.bytedance.ies.xbridge.IDLXBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.model.idl.CompletionBlock;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import com.bytedance.ies.xbridge.model.idl.XBaseResultModel;
import com.bytedance.ies.xbridge.utils.XBridgeKTXKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes5.dex */
public class xbridge2_Creator_UpdateRecommendGroupState {
    public static IDLXBridgeMethod create() {
        return new AbstractC528260Kgv() { // from class: X.0Kgx
            public long d;

            @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(XBaseParamModel xBaseParamModel, CompletionBlock callback, XBridgePlatformType type) {
                InterfaceC528270Kgw params = (InterfaceC528270Kgw) xBaseParamModel;
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                Intrinsics.checkNotNullParameter(type, "type");
                this.d = System.currentTimeMillis();
                if (TextUtils.isEmpty(params.getRecommendId())) {
                    CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "userId is null", null, 4, null);
                    C553401yz.LIZ(1, this.a, System.currentTimeMillis() - this.d, String.valueOf(params.toJSON()), "userId is null", null);
                    return;
                }
                String recommendId = params.getRecommendId();
                Number updateType = params.getUpdateType();
                if (Intrinsics.areEqual((Object) updateType, (Object) 2)) {
                    C1754270vdu.LJI().LJJIIJ(recommendId, true);
                } else if (Intrinsics.areEqual((Object) updateType, (Object) 3)) {
                    C1754270vdu.LJI().LJJIJ(recommendId, true);
                }
                CompletionBlock.DefaultImpls.onSuccess$default(callback, (XBaseResultModel) XBridgeKTXKt.createXModel(Reflection.getOrCreateKotlinClass(C0KQF.class)), null, 2, null);
                C553401yz.LIZ(0, this.a, System.currentTimeMillis() - this.d, String.valueOf(params.toJSON()), null, null);
            }
        };
    }
}
