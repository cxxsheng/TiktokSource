package kotlin.jvm.internal;

import com.ss.android.ugc.aweme.aggregation.repository.InfiniteMixFeedRepository;
import com.ss.android.ugc.aweme.aggregation.repository.PlayletFeedRepository;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes28.dex */
public class ALambdaS3S1102100_33 extends Lambda implements Function1 {
    public final int $t;
    public int i2;
    public int i3;
    public long j4;
    public Object l1;
    public String s0;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS3S1102100_33 aLambdaS3S1102100_33, Object obj) {
        InfiniteMixFeedRepository infiniteMixFeedRepository = (InfiniteMixFeedRepository) aLambdaS3S1102100_33.l1;
        int i = aLambdaS3S1102100_33.i2;
        String str = aLambdaS3S1102100_33.s0;
        infiniteMixFeedRepository.LJIILL(i, aLambdaS3S1102100_33.i3, aLambdaS3S1102100_33.j4, str);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS3S1102100_33 aLambdaS3S1102100_33, Object obj) {
        PlayletFeedRepository playletFeedRepository = (PlayletFeedRepository) aLambdaS3S1102100_33.l1;
        int i = aLambdaS3S1102100_33.i2;
        String str = aLambdaS3S1102100_33.s0;
        playletFeedRepository.LJIILL(i, aLambdaS3S1102100_33.i3, aLambdaS3S1102100_33.j4, str);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS3S1102100_33(PlayletFeedRepository playletFeedRepository, int i, String str, long j, int i2, int i3) {
        super(1);
        this.$t = i3;
        this.l1 = playletFeedRepository;
        this.i2 = i;
        this.s0 = str;
        this.j4 = j;
        this.i3 = i2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS3S1102100_33(InfiniteMixFeedRepository infiniteMixFeedRepository, int i, String str, long j, int i2, int i3) {
        super(1);
        this.$t = i3;
        this.l1 = infiniteMixFeedRepository;
        this.i2 = i;
        this.s0 = str;
        this.j4 = j;
        this.i3 = i2;
    }
}
