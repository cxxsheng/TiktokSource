package kotlin.jvm.internal;

import com.bytedance.locallife.aweme.groupon.bizmodule.feed.model.NearbyC2CardData;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.bizmodule.common.moving.NearbyGrouponTabMovingReminderComponent;
import kotlin.jvm.functions.Function0;

/* loaded from: classes17.dex */
public class ALambdaS167S0101000_23 extends Lambda implements Function0 {
    public final int $t;
    public int i1;
    public Object l0;

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            case 3:
                return invoke$3(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS167S0101000_23 aLambdaS167S0101000_23) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("卡片[position=");
        sb.append(aLambdaS167S0101000_23.i1);
        sb.append("][数据为");
        sb.append(((NearbyC2CardData) aLambdaS167S0101000_23.l0).hashCode());
        sb.append("]已经预渲染过了，跳过本次预渲染");
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS167S0101000_23 aLambdaS167S0101000_23) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("卡片[position=");
        sb.append(aLambdaS167S0101000_23.i1);
        sb.append("][数据为");
        sb.append(((NearbyC2CardData) aLambdaS167S0101000_23.l0).hashCode());
        sb.append("]完成预渲染");
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS167S0101000_23 aLambdaS167S0101000_23) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("未获取到了缓存的卡片[position=");
        sb.append(aLambdaS167S0101000_23.i1);
        sb.append("[数据为");
        sb.append(((NearbyC2CardData) aLambdaS167S0101000_23.l0).hashCode());
        sb.append("]]<<<");
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: Removed duplicated region for block: B:145:0x0267  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00c4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$3(kotlin.jvm.internal.ALambdaS167S0101000_23 r19) {
        /*
            Method dump skipped, instructions count: 708
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS167S0101000_23.invoke$3(kotlin.jvm.internal.ALambdaS167S0101000_23):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS167S0101000_23(int i, NearbyC2CardData nearbyC2CardData, int i2) {
        super(0);
        this.$t = i2;
        this.i1 = i;
        this.l0 = nearbyC2CardData;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS167S0101000_23(NearbyGrouponTabMovingReminderComponent nearbyGrouponTabMovingReminderComponent, int i, int i2) {
        super(0);
        this.$t = i2;
        this.l0 = nearbyGrouponTabMovingReminderComponent;
        this.i1 = i;
    }
}
