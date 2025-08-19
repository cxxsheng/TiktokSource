package com.ss.android.ugc.aweme.wavepublish.infini.tasks.common;

import X.AbstractC753930Tb2;
import X.C0R93;
import X.C0T42;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.wave.core.WaveNode;
import java.util.UUID;
import kotlin.jvm.internal.AFLambdaS316S0000000_18;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class EmptyTask extends AbstractC753930Tb2 {
    public static final /* synthetic */ int a = 0;

    public static final class Companion {
        public static WaveNode LIZ() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("EmptyTask(");
            sb.append(UUID.randomUUID());
            sb.append(')');
            return new WaveNode(StringBuilderCache.release(sb), AFLambdaS316S0000000_18.get$arr$(821));
        }
    }

    @Override // X.AbstractC753930Tb2
    public final void LIZJ(C0T42 args, C0R93 nodeCallback) {
        Intrinsics.checkNotNullParameter(args, "args");
        Intrinsics.checkNotNullParameter(nodeCallback, "nodeCallback");
        ((WaveNode.StartNodeCallback) nodeCallback).LIZIZ(null, true);
    }
}
