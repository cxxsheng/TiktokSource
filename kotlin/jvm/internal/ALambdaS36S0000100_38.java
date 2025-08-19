package kotlin.jvm.internal;

import X.AbstractC851310XLa;
import X.C0XLP;
import X.C0XLX;
import X.C113H;
import android.os.SystemClock;
import com.ss.android.ugc.aweme.following.model.FollowerItemList;
import com.ss.android.ugc.aweme.following.repository.RelationListPreLoadData;
import com.ss.android.ugc.aweme.friends.friendlist.FamiliarUserList;
import com.ss.android.ugc.aweme.friends.viewmodel.FriendsListMonitor;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes33.dex */
public class ALambdaS36S0000100_38 extends Lambda implements Function1 {
    public final int $t;
    public long j0;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            case 3:
                return invoke$3(this, obj);
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS36S0000100_38(long j, int i) {
        super(1);
        this.$t = i;
        this.j0 = j;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS36S0000100_38 aLambdaS36S0000100_38, Object obj) {
        C113H c113h = (C113H) obj;
        FriendsListMonitor.LIZJ(c113h.LIZIZ.size(), c113h.LIZ.size(), true, SystemClock.elapsedRealtime() - aLambdaS36S0000100_38.j0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS36S0000100_38 aLambdaS36S0000100_38, Object obj) {
        AbstractC851310XLa abstractC851310XLa = RelationListPreLoadData.LIZ;
        RelationListPreLoadData.LJIIIIZZ = new C0XLX(new C0XLP(null, null, false, false, 15));
        RelationListPreLoadData.LJIIIZ = (FollowerItemList) obj;
        CountDownLatch countDownLatch = RelationListPreLoadData.LJIIJ;
        if (countDownLatch != null) {
            countDownLatch.countDown();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS36S0000100_38 aLambdaS36S0000100_38, Object obj) {
        AbstractC851310XLa abstractC851310XLa = RelationListPreLoadData.LIZ;
        RelationListPreLoadData.LIZ = new C0XLX(new C0XLP(null, null, false, false, 15));
        RelationListPreLoadData.LIZIZ = (Object[]) obj;
        CountDownLatch countDownLatch = RelationListPreLoadData.LIZJ;
        if (countDownLatch != null) {
            countDownLatch.countDown();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS36S0000100_38 aLambdaS36S0000100_38, Object obj) {
        int size;
        Pair pair = (Pair) obj;
        List<String> listLJJLIIIJLLLLLLLZ = ((FamiliarUserList) pair.getFirst()).LJJLIIIJLLLLLLLZ();
        if (listLJJLIIIJLLLLLLLZ != null) {
            size = listLJJLIIIJLLLLLLLZ.size();
        } else {
            size = 0;
        }
        FriendsListMonitor.LIZJ(size, ((List) pair.getSecond()).size(), false, SystemClock.elapsedRealtime() - aLambdaS36S0000100_38.j0);
        return Unit.INSTANCE;
    }
}
