package kotlin.jvm.internal;

import X.C1640740sgn;
import X.C1641900sif;
import X.C1642720sjz;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.repo.GiftMostlyUsedRepo;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.RefreshGiftMostlyUsedStatus;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes27.dex */
public class ALambdaS0S0102200_32 extends Lambda implements Function1 {
    public final int $t;
    public int i1;
    public int i2;
    public long j3;
    public long j4;
    public Object l0;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS0S0102200_32 aLambdaS0S0102200_32, Object obj) {
        GiftMostlyUsedRepo giftMostlyUsedRepo = (GiftMostlyUsedRepo) aLambdaS0S0102200_32.l0;
        long j = aLambdaS0S0102200_32.j3;
        int i = aLambdaS0S0102200_32.i2;
        giftMostlyUsedRepo.a.L3(j, aLambdaS0S0102200_32.i1, i, giftMostlyUsedRepo.b.LIZ());
        C1640740sgn.LIZ.LJIJ(aLambdaS0S0102200_32.i2, aLambdaS0S0102200_32.j3, aLambdaS0S0102200_32.j4, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS0S0102200_32 aLambdaS0S0102200_32, Object obj) {
        Throwable th = (Throwable) obj;
        GiftMostlyUsedRepo giftMostlyUsedRepo = (GiftMostlyUsedRepo) aLambdaS0S0102200_32.l0;
        long j = aLambdaS0S0102200_32.j3;
        int i = aLambdaS0S0102200_32.i2;
        int i2 = aLambdaS0S0102200_32.i1;
        giftMostlyUsedRepo.getClass();
        C1642720sjz c1642720sjzLJ = C1641900sif.LJ();
        if (c1642720sjzLJ != null) {
            c1642720sjzLJ.LIZ(new RefreshGiftMostlyUsedStatus(j, i, i2, false));
        }
        C1640740sgn.LIZ.LJIJ(aLambdaS0S0102200_32.i2, aLambdaS0S0102200_32.j3, aLambdaS0S0102200_32.j4, th);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS0S0102200_32(GiftMostlyUsedRepo giftMostlyUsedRepo, long j, long j2, int i, int i2, int i3) {
        super(1);
        this.$t = i3;
        this.l0 = giftMostlyUsedRepo;
        this.j3 = j;
        this.j4 = j2;
        this.i2 = i;
        this.i1 = i2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS0S0102200_32(GiftMostlyUsedRepo giftMostlyUsedRepo, long j, int i, int i2, long j2, int i3) {
        super(1);
        this.$t = i3;
        this.l0 = giftMostlyUsedRepo;
        this.j3 = j;
        this.i2 = i;
        this.i1 = i2;
        this.j4 = j2;
    }
}
