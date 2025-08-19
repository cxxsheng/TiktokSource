package com.bytedance.bdp.appbase.settings.expose;

import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS307S0000000_11;
import kotlin.jvm.internal.ALambdaS536S0200000_11;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class BdpABExposer {
    public final String LIZ;
    public final String LIZIZ;
    public final Lazy LIZJ;

    public BdpABExposer(String bdpAppId) {
        Intrinsics.checkNotNullParameter(bdpAppId, "bdpAppId");
        this.LIZ = bdpAppId;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BdpABExposer_");
        sb.append(bdpAppId);
        this.LIZIZ = StringBuilderCache.release(sb);
        this.LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(215));
    }

    public final void LIZ(String name, JSONObject jSONObject) {
        Long lValueOf;
        Intrinsics.checkNotNullParameter(name, "name");
        if (jSONObject != null && (lValueOf = Long.valueOf(jSONObject.optLong(name))) != null && lValueOf.longValue() != 0) {
            BdpPool.postIOQuickly(new ALambdaS536S0200000_11(this, lValueOf, 37));
        }
    }
}
