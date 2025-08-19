package com.ss.android.ugc.aweme.im.sdk.workbench.bridge.xbrige.idl_bridges;

import X.AbstractC500201qP;
import X.AbstractC517701tE;
import X.InterfaceC497901q2;
import android.util.Pair;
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

/* loaded from: classes.dex */
public final class ImToolRecoveryDBSizeLimitForRecoveryMethod extends AbstractC500201qP {
    public final Lazy d = LazyKt__LazyJVMKt.lazy(AFLambdaS339S0000000_41.get$arr$(425));

    @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
    public final void handle(IBDXBridgeContext bridgeContext, XBaseParamModel params, CompletionBlock callback) {
        Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        IMModuleTag iMModuleTag = IMModuleTag.DBRepair;
        IMLog2.LJIIJ(iMModuleTag, "RepairFromAIService, start tool_get_memory_size_for_recovery", null);
        if (!((AbstractC517701tE) this.d.getValue()).LIZJ()) {
            CompletionBlock.DefaultImpls.onSuccess$default(callback, new InterfaceC497901q2() { // from class: X.01au
                public Number LIZ = 0;

                @Override // X.InterfaceC497901q2
                public final Number getSize() {
                    return this.LIZ;
                }

                @Override // com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel
                public final JSONObject toJSON() {
                    return new JSONObject(convert());
                }

                @Override // com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel
                public final Map<String, Object> convert() {
                    return MapsKt__MapsKt.mutableMapOf(TuplesKt.to("size", 0));
                }

                @Override // X.InterfaceC497901q2
                public final void setSize(Number number) {
                    this.LIZ = number;
                }
            }, null, 2, null);
            return;
        }
        Pair<Long, Long> pairLIZIZ = ((AbstractC517701tE) this.d.getValue()).LIZIZ(0L);
        long j = 1024;
        long jLongValue = ((Number) pairLIZIZ.first).longValue() / j;
        final long jLongValue2 = ((Number) pairLIZIZ.second).longValue() / j;
        CompletionBlock.DefaultImpls.onSuccess$default(callback, new InterfaceC497901q2(jLongValue2) { // from class: X.01av
            public Number LIZ;
            public final /* synthetic */ long LIZIZ;

            @Override // X.InterfaceC497901q2
            public final Number getSize() {
                return this.LIZ;
            }

            @Override // com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel
            public final JSONObject toJSON() {
                return new JSONObject(convert());
            }

            @Override // com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel
            public final Map<String, Object> convert() {
                return MapsKt__MapsKt.mutableMapOf(TuplesKt.to("size", Long.valueOf(this.LIZIZ)));
            }

            @Override // X.InterfaceC497901q2
            public final void setSize(Number number) {
                this.LIZ = number;
            }

            {
                this.LIZIZ = jLongValue2;
                this.LIZ = Long.valueOf(jLongValue2);
            }
        }, null, 2, null);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RepairFromAIService, tool_get_memory_size_for_recovery=");
        sb.append(jLongValue);
        sb.append("_recoveryLimit=");
        sb.append(jLongValue2);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
    }
}
