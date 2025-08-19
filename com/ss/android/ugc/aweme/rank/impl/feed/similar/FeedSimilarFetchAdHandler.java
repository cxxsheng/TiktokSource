package com.ss.android.ugc.aweme.rank.impl.feed.similar;

import X.C13FV;
import X.C13GW;
import X.C13GX;
import X.C13GY;
import Y.ACallableS68S0300000_40;
import bolts.Task;
import com.ss.android.ugc.aweme.rank.api.feed.FeedAsyncFetchConfig;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public final class FeedSimilarFetchAdHandler extends C13GX<C13FV> {
    public static final String LJ = FeedSimilarFetchAdHandler.class.getSimpleName();
    public volatile long LIZ = -1;
    public volatile long LIZIZ = -1;
    public volatile FeedSimilarFetchAdHandler$recordMap$1 LIZJ = new FeedSimilarFetchAdHandler$recordMap$1();
    public final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(854));

    public final List<Long> LIZJ() {
        return (List) this.LIZLLL.getValue();
    }

    @Override // X.C13GX
    public final void LIZ(C13GY c13gy, C13GW chain) {
        Intrinsics.checkNotNullParameter(chain, "chain");
        Task.callInBackground(new ACallableS68S0300000_40(chain, this, c13gy, 4));
    }

    public final void LIZIZ(FeedAsyncFetchConfig feedAsyncFetchConfig, long j) {
        synchronized (LIZJ()) {
            if (LIZJ().size() >= feedAsyncFetchConfig.LJIIL()) {
                LIZJ().remove(0);
            }
            LIZJ().add(Long.valueOf(j));
        }
    }
}
