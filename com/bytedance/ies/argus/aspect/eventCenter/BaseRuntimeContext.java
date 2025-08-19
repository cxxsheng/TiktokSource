package com.bytedance.ies.argus.aspect.eventCenter;

import X.AbstractC1524090pee;
import X.C1524950pg2;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS862S0100000_31;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public abstract class BaseRuntimeContext extends AbstractC1524090pee {
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS862S0100000_31(this, 164));
    public String LIZIZ;
    public String LIZJ;

    public abstract String LJIIIIZZ();

    public final void LJI(String id, String updateFrom) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(updateFrom, "updateFrom");
        this.LIZIZ = id;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("set ");
        sb.append(LJIIIIZZ());
        sb.append(" argus_biz_id=");
        sb.append(id);
        sb.append(", update from: ");
        sb.append(updateFrom);
        C1524950pg2.LIZJ("RuntimeContext", StringBuilderCache.release(sb));
    }

    public final void LJII(String tag, String updateFrom) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(updateFrom, "updateFrom");
        this.LIZJ = tag;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("set ");
        sb.append("container");
        sb.append(" argus_scene=");
        sb.append(tag);
        sb.append(", update from: ");
        sb.append(updateFrom);
        C1524950pg2.LIZJ("RuntimeContext", StringBuilderCache.release(sb));
    }
}
