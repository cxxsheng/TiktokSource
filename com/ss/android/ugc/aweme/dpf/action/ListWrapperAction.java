package com.ss.android.ugc.aweme.dpf.action;

import X.AbstractC1268410j0G;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.dpf.ScenarioAndActionContext;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS385S0000000_27;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class ListWrapperAction extends AbstractC1268410j0G {
    public final List<AbstractC1268410j0G> LIZ;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ListWrapperAction(");
        sb.append(CollectionsKt___CollectionsKt.joinToString$default(this.LIZ, null, null, null, 0, null, AFLambdaS385S0000000_27.get$arr$(53), 31, null));
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ListWrapperAction(List<? extends AbstractC1268410j0G> actionList) {
        Intrinsics.checkNotNullParameter(actionList, "actionList");
        this.LIZ = actionList;
    }

    @Override // X.AbstractC1268410j0G
    public final int LIZ(ScenarioAndActionContext actionContext) {
        Intrinsics.checkNotNullParameter(actionContext, "actionContext");
        int i = 0;
        int i2 = 0;
        for (Object obj : this.LIZ) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            if (((AbstractC1268410j0G) obj).LIZ(actionContext) < 0) {
                i += 1 << i2;
            }
            i2 = i3;
        }
        return i;
    }
}
