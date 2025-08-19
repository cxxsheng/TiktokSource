package kotlin.jvm.internal;

import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.sync.v4.presistence.DBServiceImplV4;
import com.bytedance.sync.v4.protocal.Bucket;
import java.util.List;
import kotlin.jvm.functions.Function0;

/* loaded from: classes37.dex */
public class ALambdaS40S1201000_41 extends Lambda implements Function0 {
    public final int $t;
    public int i3;
    public Object l1;
    public Object l2;
    public String s0;

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS40S1201000_41 aLambdaS40S1201000_41) {
        return ((DBServiceImplV4) aLambdaS40S1201000_41.l2).LJLJLLL().LJIIIZ((Bucket) aLambdaS40S1201000_41.l1, aLambdaS40S1201000_41.s0, aLambdaS40S1201000_41.i3);
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS40S1201000_41 aLambdaS40S1201000_41) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("curIndex:");
        sb.append(aLambdaS40S1201000_41.i3);
        sb.append(" endIndex:");
        sb.append(((List) aLambdaS40S1201000_41.l1).size() - 1);
        sb.append("    到了最后一个位置，包含path  ");
        sb.append(aLambdaS40S1201000_41.s0);
        sb.append(" = ");
        sb.append(aLambdaS40S1201000_41.l2);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS40S1201000_41 aLambdaS40S1201000_41) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("curIndex:");
        sb.append(aLambdaS40S1201000_41.i3);
        sb.append(" endIndex:");
        sb.append(((List) aLambdaS40S1201000_41.l1).size() - 1);
        sb.append("    到了最后一个位置，不包含path  ");
        sb.append(aLambdaS40S1201000_41.s0);
        sb.append(" = ");
        sb.append(aLambdaS40S1201000_41.l2);
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS40S1201000_41(int i, List list, String str, Object obj, int i2) {
        super(0);
        this.$t = i2;
        this.i3 = i;
        this.l1 = list;
        this.s0 = str;
        this.l2 = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS40S1201000_41(DBServiceImplV4 dBServiceImplV4, Bucket bucket, String str, int i, int i2) {
        super(0);
        this.$t = i2;
        this.l2 = dBServiceImplV4;
        this.l1 = bucket;
        this.s0 = str;
        this.i3 = i;
    }
}
