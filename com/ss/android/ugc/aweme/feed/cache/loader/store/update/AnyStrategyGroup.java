package com.ss.android.ugc.aweme.feed.cache.loader.store.update;

import X.C1239980iGP;
import X.InterfaceC1239860iGD;
import com.bytedance.memoryx.StringBuilderCache;
import com.xiaomi.mipush.sdk.Constants;
import java.util.Collection;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS385S0000000_27;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class AnyStrategyGroup implements InterfaceC1239860iGD {
    public final List<InterfaceC1239860iGD> LIZ;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AnyStrategyGroup(");
        sb.append(CollectionsKt___CollectionsKt.joinToString$default(this.LIZ, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, AFLambdaS385S0000000_27.get$arr$(65), 30, null));
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public AnyStrategyGroup(List<? extends InterfaceC1239860iGD> updateStrategies) {
        Intrinsics.checkNotNullParameter(updateStrategies, "updateStrategies");
        this.LIZ = updateStrategies;
    }

    @Override // X.InterfaceC1239860iGD
    public final boolean LIZ(C1239980iGP instrumentation) {
        Intrinsics.checkNotNullParameter(instrumentation, "instrumentation");
        List<InterfaceC1239860iGD> list = this.LIZ;
        if ((list instanceof Collection) && list.isEmpty()) {
            return false;
        }
        for (InterfaceC1239860iGD interfaceC1239860iGD : list) {
            boolean zLIZ = interfaceC1239860iGD.LIZ(instrumentation);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("update: ");
            sb.append(interfaceC1239860iGD);
            sb.append("  ");
            sb.append(zLIZ);
            StringBuilderCache.release(sb);
            if (zLIZ) {
                return true;
            }
        }
        return false;
    }
}
