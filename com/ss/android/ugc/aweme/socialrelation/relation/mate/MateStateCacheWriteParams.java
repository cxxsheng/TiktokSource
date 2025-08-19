package com.ss.android.ugc.aweme.socialrelation.relation.mate;

import X.AbstractC382070Eri;
import X.AbstractC382080Erj;
import X.C103M;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS396S0000000_38;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class MateStateCacheWriteParams extends AbstractC382080Erj {
    public final List<C103M> LIZIZ;
    public final String LIZJ;
    public boolean LIZLLL;
    public boolean LJ;

    @Override // X.AbstractC382070Eri
    public final String LIZIZ() {
        String strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(this.LIZIZ, null, null, null, 0, null, AFLambdaS396S0000000_38.get$arr$(713), 31, null);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("items:[");
        sb.append(strJoinToString$default);
        sb.append(']');
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MateStateCacheWriteParams(final String key, List items) {
        new AbstractC382070Eri(key) { // from class: X.0Erj
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(key);
                Intrinsics.checkNotNullParameter(key, "key");
            }
        };
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(items, "items");
        this.LIZIZ = items;
        this.LIZJ = "manual_change";
        this.LIZLLL = true;
    }
}
