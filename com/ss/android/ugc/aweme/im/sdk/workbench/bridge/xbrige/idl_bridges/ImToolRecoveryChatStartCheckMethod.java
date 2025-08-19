package com.ss.android.ugc.aweme.im.sdk.workbench.bridge.xbrige.idl_bridges;

import X.AbstractC1497220oxJ;
import X.AbstractC517701tE;
import X.InterfaceC1497230oxK;
import Y.ACallableS125S0200000_31;
import bolts.Task;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS339S0000000_41;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public final class ImToolRecoveryChatStartCheckMethod extends AbstractC1497220oxJ {
    public final Lazy d = LazyKt__LazyJVMKt.lazy(AFLambdaS339S0000000_41.get$arr$(424));

    @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
    public final void handle(IBDXBridgeContext bridgeContext, XBaseParamModel params, CompletionBlock callback) {
        Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        boolean zLIZJ = ((AbstractC517701tE) this.d.getValue()).LIZJ();
        IMModuleTag iMModuleTag = IMModuleTag.DBRepair;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RepairFromService, start check isLogin=");
        sb.append(zLIZJ);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        if (!((AbstractC517701tE) this.d.getValue()).LIZJ()) {
            CompletionBlock.DefaultImpls.onSuccess$default(callback, new InterfaceC1497230oxK() { // from class: X.08Cm
                public Boolean LIZ = Boolean.FALSE;

                @Override // X.InterfaceC1497230oxK
                public final Boolean isDBCorrupted() {
                    return this.LIZ;
                }

                @Override // com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel
                public final JSONObject toJSON() {
                    return new JSONObject(convert());
                }

                @Override // com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel
                public final Map<String, Object> convert() {
                    return MapsKt__MapsKt.mutableMapOf(TuplesKt.to("isDBCorrupted", Boolean.FALSE));
                }

                @Override // X.InterfaceC1497230oxK
                public final void setDBCorrupted(Boolean bool) {
                    this.LIZ = bool;
                }
            }, null, 2, null);
        } else {
            Task.callInBackground(new ACallableS125S0200000_31(this, callback, 18));
        }
    }
}
