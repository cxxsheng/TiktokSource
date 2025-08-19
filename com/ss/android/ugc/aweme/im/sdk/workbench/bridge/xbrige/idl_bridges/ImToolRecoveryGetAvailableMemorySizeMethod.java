package com.ss.android.ugc.aweme.im.sdk.workbench.bridge.xbrige.idl_bridges;

import X.AbstractC500101qO;
import X.AbstractC517701tE;
import X.InterfaceC497801q1;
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
public final class ImToolRecoveryGetAvailableMemorySizeMethod extends AbstractC500101qO {
    public final Lazy d = LazyKt__LazyJVMKt.lazy(AFLambdaS339S0000000_41.get$arr$(426));

    @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
    public final void handle(IBDXBridgeContext bridgeContext, XBaseParamModel params, CompletionBlock callback) {
        Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        IMModuleTag iMModuleTag = IMModuleTag.DBRepair;
        IMLog2.LJIIJ(iMModuleTag, "RepairFromAIService, start tool_get_avaliable_memory_size", null);
        if (!((AbstractC517701tE) this.d.getValue()).LIZJ()) {
            CompletionBlock.DefaultImpls.onSuccess$default(callback, new InterfaceC497801q1() { // from class: X.01aw
                public Number LIZ = 0;

                @Override // X.InterfaceC497801q1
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

                @Override // X.InterfaceC497801q1
                public final void setSize(Number number) {
                    this.LIZ = number;
                }
            }, null, 2, null);
            return;
        }
        Pair<Long, Long> pairLIZIZ = ((AbstractC517701tE) this.d.getValue()).LIZIZ(0L);
        long j = 1024;
        final long jLongValue = ((Number) pairLIZIZ.first).longValue() / j;
        long jLongValue2 = ((Number) pairLIZIZ.second).longValue() / j;
        CompletionBlock.DefaultImpls.onSuccess$default(callback, new InterfaceC497801q1(jLongValue) { // from class: X.01ax
            public Number LIZ;
            public final /* synthetic */ long LIZIZ;

            @Override // X.InterfaceC497801q1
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

            @Override // X.InterfaceC497801q1
            public final void setSize(Number number) {
                this.LIZ = number;
            }

            {
                this.LIZIZ = jLongValue;
                this.LIZ = Long.valueOf(jLongValue);
            }
        }, null, 2, null);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RepairFromAIService, tool_get_avaliable_memory_size=");
        sb.append(jLongValue);
        sb.append("_recoveryLimit=");
        sb.append(jLongValue2);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
    }
}
