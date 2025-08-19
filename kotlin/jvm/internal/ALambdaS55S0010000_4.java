package kotlin.jvm.internal;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.functions.Function0;

/* loaded from: classes45.dex */
public class ALambdaS55S0010000_4 extends Lambda implements Function0 {
    public final int $t;
    public boolean z0;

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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS55S0010000_4 aLambdaS55S0010000_4) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("topActivities.size=1 isFinishing=");
        sb.append(aLambdaS55S0010000_4.z0);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS55S0010000_4 aLambdaS55S0010000_4) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("first show, reuse: ");
        sb.append(aLambdaS55S0010000_4.z0);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS55S0010000_4 aLambdaS55S0010000_4) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("isHasRealAddOrRemoveAnimItem=");
        sb.append(aLambdaS55S0010000_4.z0);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS55S0010000_4 aLambdaS55S0010000_4) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("addSendLogFilter(): ");
        sb.append(aLambdaS55S0010000_4.z0);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS55S0010000_4 aLambdaS55S0010000_4) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("isEntranceRoom: ");
        sb.append(aLambdaS55S0010000_4.z0);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS55S0010000_4 aLambdaS55S0010000_4) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ifMustReport: ");
        sb.append(aLambdaS55S0010000_4.z0);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS55S0010000_4 aLambdaS55S0010000_4) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("is_track_queue_enable:");
        sb.append(aLambdaS55S0010000_4.z0);
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS55S0010000_4(boolean z, int i) {
        super(0);
        this.$t = i;
        this.z0 = z;
    }
}
