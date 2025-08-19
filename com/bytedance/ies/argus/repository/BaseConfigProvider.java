package com.bytedance.ies.argus.repository;

import X.C1524410pfA;
import X.C1524950pg2;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import org.json.JSONObject;

/* loaded from: classes45.dex */
public abstract class BaseConfigProvider<T> {
    public final CoroutineScope LIZ;
    public final CopyOnWriteArrayList<Function1<T, Unit>> LIZIZ;
    public C1524410pfA LIZJ;

    public abstract T LIZ(JSONObject jSONObject, C1524410pfA c1524410pfA);

    public BaseConfigProvider(CoroutineScope scope) {
        Intrinsics.checkNotNullParameter(scope, "scope");
        this.LIZ = scope;
        this.LIZIZ = new CopyOnWriteArrayList<>();
    }

    public final void LIZIZ(JSONObject data, C1524410pfA info) {
        Long l;
        Pair pair;
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(info, "info");
        Long l2 = info.LIZJ;
        C1524410pfA c1524410pfA = this.LIZJ;
        if (c1524410pfA != null) {
            l = c1524410pfA.LIZJ;
        } else {
            l = null;
        }
        if (l2 != null && Intrinsics.areEqual(l2, l)) {
            Boolean bool = Boolean.FALSE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("timeStamp is same: ");
            sb.append(l2);
            pair = new Pair(bool, StringBuilderCache.release(sb));
        } else {
            pair = new Pair(Boolean.TRUE, "");
        }
        this.LIZJ = info;
        boolean zBooleanValue = ((Boolean) pair.getFirst()).booleanValue();
        String str = (String) pair.getSecond();
        if (zBooleanValue) {
            T tLIZ = LIZ(data, info);
            if (tLIZ != null && (!this.LIZIZ.isEmpty())) {
                StateFlow stateFlowAsStateFlow = FlowKt.asStateFlow(StateFlowKt.MutableStateFlow(tLIZ));
                Iterator<Function1<T, Unit>> it = this.LIZIZ.iterator();
                while (it.hasNext()) {
                    BuildersKt__Builders_commonKt.launch$default(this.LIZ, null, null, new BaseConfigProvider$onConfigUpdate$1$1(stateFlowAsStateFlow, it.next(), null), 3, null);
                }
                return;
            }
            return;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("no need update ");
        sb2.append(getClass().getSimpleName());
        sb2.append(", ");
        sb2.append(str);
        C1524950pg2.LIZJ("ArgusConfigManager", StringBuilderCache.release(sb2));
    }
}
