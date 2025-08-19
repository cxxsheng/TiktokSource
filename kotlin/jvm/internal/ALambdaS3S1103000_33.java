package kotlin.jvm.internal;

import com.ss.android.ugc.aweme.aggregation.repository.InfiniteMixFeedRepository;
import com.ss.android.ugc.aweme.aggregation.repository.PlayletFeedRepository;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes28.dex */
public class ALambdaS3S1103000_33 extends Lambda implements Function1 {
    public final int $t;
    public int i2;
    public int i3;
    public int i4;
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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS3S1103000_33 aLambdaS3S1103000_33, Object obj) {
        InfiniteMixFeedRepository infiniteMixFeedRepository = (InfiniteMixFeedRepository) aLambdaS3S1103000_33.l1;
        int i = aLambdaS3S1103000_33.i3;
        String str = aLambdaS3S1103000_33.s0;
        long j = aLambdaS3S1103000_33.i2;
        int i2 = 1;
        if (aLambdaS3S1103000_33.i4 != 1) {
            i2 = 2;
        }
        infiniteMixFeedRepository.LJIILL(i, i2, j, str);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS3S1103000_33 aLambdaS3S1103000_33, Object obj) {
        PlayletFeedRepository playletFeedRepository = (PlayletFeedRepository) aLambdaS3S1103000_33.l1;
        int i = aLambdaS3S1103000_33.i3;
        String str = aLambdaS3S1103000_33.s0;
        long j = aLambdaS3S1103000_33.i2;
        int i2 = 1;
        if (aLambdaS3S1103000_33.i4 != 1) {
            i2 = 2;
        }
        playletFeedRepository.LJIILL(i, i2, j, str);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS3S1103000_33(PlayletFeedRepository playletFeedRepository, int i, String str, int i2, int i3, int i4) {
        super(1);
        this.$t = i4;
        this.l1 = playletFeedRepository;
        this.i3 = i;
        this.s0 = str;
        this.i2 = i2;
        this.i4 = i3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS3S1103000_33(InfiniteMixFeedRepository infiniteMixFeedRepository, int i, String str, int i2, int i3, int i4) {
        super(1);
        this.$t = i4;
        this.l1 = infiniteMixFeedRepository;
        this.i3 = i;
        this.s0 = str;
        this.i2 = i2;
        this.i4 = i3;
    }
}
