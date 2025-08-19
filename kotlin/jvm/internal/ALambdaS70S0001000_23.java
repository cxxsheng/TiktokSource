package kotlin.jvm.internal;

import X.C1013240cMh;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes17.dex */
public class ALambdaS70S0001000_23 extends Lambda implements Function0 {
    public final int $t;
    public int i0;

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
            case 4:
                return invoke$4(this);
            case 5:
                return invoke$5(this);
            case 6:
                return invoke$6(this);
            case 7:
                return invoke$7(this);
            case 8:
                return invoke$8(this);
            case 9:
                return invoke$9(this);
            case 10:
                return invoke$10(this);
            case 11:
                return invoke$11(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS70S0001000_23 aLambdaS70S0001000_23) {
        C1013240cMh.LIZ(aLambdaS70S0001000_23.i0, 0, "read", null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS70S0001000_23 aLambdaS70S0001000_23) {
        C1013240cMh.LIZ(aLambdaS70S0001000_23.i0, 0, "write", null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS70S0001000_23 aLambdaS70S0001000_23) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("卡片[position=");
        sb.append(aLambdaS70S0001000_23.i0);
        sb.append("]开始预渲染");
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS70S0001000_23 aLambdaS70S0001000_23) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("卡片[position=");
        sb.append(aLambdaS70S0001000_23.i0);
        sb.append("]取消预渲染");
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS70S0001000_23 aLambdaS70S0001000_23) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("卡片[position=");
        sb.append(aLambdaS70S0001000_23.i0);
        sb.append("]找不到可以使用ViewHolder用于预渲染");
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS70S0001000_23 aLambdaS70S0001000_23) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("卡片[position=");
        sb.append(aLambdaS70S0001000_23.i0);
        sb.append("]创建的新ViewHolder尝试走bind失败");
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS70S0001000_23 aLambdaS70S0001000_23) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("卡片[position=");
        sb.append(aLambdaS70S0001000_23.i0);
        sb.append("]创建了一个新的ViewHolder用于预渲染");
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS70S0001000_23 aLambdaS70S0001000_23) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("卡片[position=");
        sb.append(aLambdaS70S0001000_23.i0);
        sb.append("]从RecycledViewPool中获取到的ViewHolder没走bind");
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS70S0001000_23 aLambdaS70S0001000_23) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("卡片[position=");
        sb.append(aLambdaS70S0001000_23.i0);
        sb.append("]从RecycledViewPool中获取到的ViewHolder尝试走bind失败");
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS70S0001000_23 aLambdaS70S0001000_23) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("卡片[position=");
        sb.append(aLambdaS70S0001000_23.i0);
        sb.append("]从RecycledViewPool中获取到ViewHolder用于预渲染");
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS70S0001000_23 aLambdaS70S0001000_23) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("卡片[position=");
        sb.append(aLambdaS70S0001000_23.i0);
        sb.append("]从RecycledViewPool中未获取到ViewHolder");
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS70S0001000_23 aLambdaS70S0001000_23) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("卡片[position=");
        sb.append(aLambdaS70S0001000_23.i0);
        sb.append("]从RecycledViewPool中未获取到ViewHolder");
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS70S0001000_23(int i, int i2) {
        super(0);
        this.$t = i2;
        this.i0 = i;
    }
}
