package kotlin.jvm.internal;

import X.C1023730cdc;
import X.C1023750cde;
import X.C19362310iI;
import X.InterfaceC1019820cXJ;
import com.ss.android.ugc.aweme.familiar.card.FamiliarFeedMateInserter;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.utils.RelationLog;
import kotlin.Lazy;
import kotlin.jvm.functions.Function0;

/* loaded from: classes17.dex */
public class ALambdaS1S1011000_23 extends Lambda implements Function0 {
    public final int $t;
    public int i2;
    public String s0;
    public boolean z1;

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS1S1011000_23 aLambdaS1S1011000_23) {
        FamiliarFeedMateInserter familiarFeedMateInserter = FamiliarFeedMateInserter.LIZ;
        boolean z = aLambdaS1S1011000_23.z1;
        int i = aLambdaS1S1011000_23.i2;
        String str = aLambdaS1S1011000_23.s0;
        familiarFeedMateInserter.getClass();
        if (!C19362310iI.LIZIZ.LIZIZ()) {
            RelationLog.i("MateInserter", "【2. 固定位置】插大卡实验判断不满足，不插入，跳出");
            return C1023750cde.LIZ;
        }
        Lazy lazy = FamiliarFeedMateInserter.LIZJ;
        Aweme awemeLIZ = ((InterfaceC1019820cXJ) lazy.getValue()).LIZ(z);
        if (awemeLIZ == null) {
            RelationLog.i("MateInserter", "【2. 固定位置】插大卡，数据不满足，不插入，跳出");
            return C1023750cde.LIZ;
        }
        ((InterfaceC1019820cXJ) lazy.getValue()).LIZLLL();
        return new C1023730cdc("rec_mate_card", i, awemeLIZ, str);
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS1S1011000_23 aLambdaS1S1011000_23) {
        FamiliarFeedMateInserter familiarFeedMateInserter = FamiliarFeedMateInserter.LIZ;
        boolean z = aLambdaS1S1011000_23.z1;
        int i = aLambdaS1S1011000_23.i2;
        String str = aLambdaS1S1011000_23.s0;
        familiarFeedMateInserter.getClass();
        if (!C19362310iI.LIZIZ.LIZ()) {
            RelationLog.i("MateInserter", "【2. 固定位置】插三卡实验判断不满足，不插入，跳出");
            return C1023750cde.LIZ;
        }
        Lazy lazy = FamiliarFeedMateInserter.LIZLLL;
        Aweme awemeLIZ = ((InterfaceC1019820cXJ) lazy.getValue()).LIZ(z);
        if (awemeLIZ == null) {
            RelationLog.i("MateInserter", "【2. 固定位置】插三卡，数据不满足，不插入，跳出");
            return C1023750cde.LIZ;
        }
        ((InterfaceC1019820cXJ) lazy.getValue()).LIZLLL();
        return new C1023730cdc("rec_mate_list", i, awemeLIZ, str);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1S1011000_23(boolean z, int i, String str, int i2) {
        super(0);
        this.$t = i2;
        this.z1 = z;
        this.i2 = i;
        this.s0 = str;
    }
}
