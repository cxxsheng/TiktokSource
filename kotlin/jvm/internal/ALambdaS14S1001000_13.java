package kotlin.jvm.internal;

import com.ss.android.ugc.aweme.experiment.PlayletSegmentTabConfig;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.MentionState;
import kotlin.jvm.functions.Function1;

/* loaded from: classes6.dex */
public class ALambdaS14S1001000_13 extends Lambda implements Function1 {
    public final int $t;
    public int i1;
    public String s0;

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
            case 4:
                return invoke$4(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS14S1001000_13 aLambdaS14S1001000_13, Object obj) {
        MentionState setState = (MentionState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return new MentionState(aLambdaS14S1001000_13.s0, 11.0f, Integer.valueOf(aLambdaS14S1001000_13.i1), true, false);
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS14S1001000_13 aLambdaS14S1001000_13, Object obj) {
        MentionState setState = (MentionState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return new MentionState(aLambdaS14S1001000_13.s0, 11.0f, Integer.valueOf(aLambdaS14S1001000_13.i1), true, false);
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS14S1001000_13 aLambdaS14S1001000_13, Object obj) {
        boolean z;
        PlayletSegmentTabConfig it = (PlayletSegmentTabConfig) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.getType() != aLambdaS14S1001000_13.i1 && !Intrinsics.areEqual(it.getTabName(), aLambdaS14S1001000_13.s0)) {
            z = false;
        } else {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS14S1001000_13 aLambdaS14S1001000_13, Object obj) {
        boolean z;
        PlayletSegmentTabConfig it = (PlayletSegmentTabConfig) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.getType() != aLambdaS14S1001000_13.i1 && !Intrinsics.areEqual(it.getTabName(), aLambdaS14S1001000_13.s0)) {
            z = false;
        } else {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS14S1001000_13 aLambdaS14S1001000_13, Object obj) {
        boolean z;
        PlayletSegmentTabConfig it = (PlayletSegmentTabConfig) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.getType() != aLambdaS14S1001000_13.i1 && !Intrinsics.areEqual(it.getTabName(), aLambdaS14S1001000_13.s0)) {
            z = false;
        } else {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS14S1001000_13(int i, String str, int i2) {
        super(1);
        this.$t = i2;
        this.i1 = i;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS14S1001000_13(String str, int i, int i2) {
        super(1);
        this.$t = i2;
        this.s0 = str;
        this.i1 = i;
    }
}
