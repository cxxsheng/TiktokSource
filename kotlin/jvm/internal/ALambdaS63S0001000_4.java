package kotlin.jvm.internal;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.functions.Function0;

/* loaded from: classes45.dex */
public class ALambdaS63S0001000_4 extends Lambda implements Function0 {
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
            case 12:
                return invoke$12(this);
            case 13:
                return invoke$13(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS63S0001000_4 aLambdaS63S0001000_4) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("createLynxInjectRawData  unique_id: ");
        sb.append(aLambdaS63S0001000_4.i0);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS63S0001000_4 aLambdaS63S0001000_4) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("manual ");
        sb.append(aLambdaS63S0001000_4.i0);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS63S0001000_4 aLambdaS63S0001000_4) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("same day, current show times = ");
        sb.append(aLambdaS63S0001000_4.i0);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS63S0001000_4 aLambdaS63S0001000_4) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onPayProgress:");
        sb.append(aLambdaS63S0001000_4.i0);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS63S0001000_4 aLambdaS63S0001000_4) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("exceed donation time limit onTriggerDonation:");
        sb.append(aLambdaS63S0001000_4.i0);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS63S0001000_4 aLambdaS63S0001000_4) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onTriggerDonation:");
        sb.append(aLambdaS63S0001000_4.i0);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS63S0001000_4 aLambdaS63S0001000_4) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("createEventForChild: realHitVM is null,virtualViewId:");
        sb.append(aLambdaS63S0001000_4.i0);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS63S0001000_4 aLambdaS63S0001000_4) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("createNodeForChild: elementType is null,virtualViewId:");
        sb.append(aLambdaS63S0001000_4.i0);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS63S0001000_4 aLambdaS63S0001000_4) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("createNodeForChild: viewManagerAt is null,virtualViewId:");
        sb.append(aLambdaS63S0001000_4.i0);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS63S0001000_4 aLambdaS63S0001000_4) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("个性化通道切换结果：");
        sb.append(aLambdaS63S0001000_4.i0);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS63S0001000_4 aLambdaS63S0001000_4) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("stopMonitor address: ");
        sb.append(aLambdaS63S0001000_4.i0);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS63S0001000_4 aLambdaS63S0001000_4) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("clickTabToRefresh  tabId:");
        sb.append(aLambdaS63S0001000_4.i0);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS63S0001000_4 aLambdaS63S0001000_4) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onUpdateProp selectedTabId:");
        sb.append(aLambdaS63S0001000_4.i0);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS63S0001000_4 aLambdaS63S0001000_4) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onScrollStateChanged, state = ");
        sb.append(aLambdaS63S0001000_4.i0);
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS63S0001000_4(int i, int i2) {
        super(0);
        this.$t = i2;
        this.i0 = i;
    }
}
