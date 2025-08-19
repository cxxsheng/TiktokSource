package kotlin.jvm.internal;

import X.C1789860wZJ;
import X.C1790010wZY;
import com.ss.android.ugc.aweme.pizza_impl.db.cache.PzJournalCacheDatabase;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes30.dex */
public class ALambdaS4S0000200_35 extends Lambda implements Function1 {
    public final int $t;
    public long j0;
    public long j1;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS4S0000200_35 aLambdaS4S0000200_35, Object obj) {
        PzJournalCacheDatabase pzJournalCacheDatabase = (PzJournalCacheDatabase) obj;
        if (pzJournalCacheDatabase != null) {
            long j = aLambdaS4S0000200_35.j0;
            long j2 = aLambdaS4S0000200_35.j1;
            C1789860wZJ c1789860wZJ = pzJournalCacheDatabase.LIZJ.get(Long.valueOf(j));
            if (c1789860wZJ != null) {
                C1790010wZY c1790010wZY = c1789860wZJ.LIZ;
                pzJournalCacheDatabase.LIZLLL(j, new C1789860wZJ(new C1790010wZY(c1790010wZY.LIZ, c1790010wZY.LIZIZ, c1790010wZY.LIZJ, c1790010wZY.LIZLLL, c1790010wZY.LJ, c1790010wZY.LJFF, j2, c1790010wZY.LJII), c1789860wZJ.LIZIZ, c1789860wZJ.LIZJ));
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS4S0000200_35 aLambdaS4S0000200_35, Object obj) {
        PzJournalCacheDatabase pzJournalCacheDatabase = (PzJournalCacheDatabase) obj;
        if (pzJournalCacheDatabase != null) {
            long j = aLambdaS4S0000200_35.j0;
            long j2 = aLambdaS4S0000200_35.j1;
            C1789860wZJ c1789860wZJ = pzJournalCacheDatabase.LIZJ.get(Long.valueOf(j));
            if (c1789860wZJ != null) {
                C1790010wZY c1790010wZY = c1789860wZJ.LIZ;
                pzJournalCacheDatabase.LIZLLL(j, new C1789860wZJ(new C1790010wZY(c1790010wZY.LIZ, c1790010wZY.LIZIZ, c1790010wZY.LIZJ, c1790010wZY.LIZLLL, c1790010wZY.LJ, c1790010wZY.LJFF, c1790010wZY.LJI, j2), c1789860wZJ.LIZIZ, c1789860wZJ.LIZJ));
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS4S0000200_35(long j, long j2, int i) {
        super(1);
        this.$t = i;
        this.j0 = j;
        this.j1 = j2;
    }
}
