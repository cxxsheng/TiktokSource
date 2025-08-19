package kotlin.jvm.internal;

import com.ss.android.ugc.aweme.autoretry.AutoRetryController;
import com.ss.android.ugc.aweme.scheduler.PublishScheduler;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes11.dex */
public class ALambdaS62S0010000_18 extends Lambda implements Function0 {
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
            case 7:
                return invoke$7(this);
            case 8:
                return invoke$8(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS62S0010000_18 aLambdaS62S0010000_18) {
        PublishScheduler.startCacheTask(aLambdaS62S0010000_18.z0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS62S0010000_18 aLambdaS62S0010000_18) {
        return Integer.valueOf(aLambdaS62S0010000_18.z0 ? 1 : 0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS62S0010000_18 aLambdaS62S0010000_18) {
        return Boolean.valueOf(aLambdaS62S0010000_18.z0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS62S0010000_18 aLambdaS62S0010000_18) {
        return Boolean.valueOf(aLambdaS62S0010000_18.z0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS62S0010000_18 aLambdaS62S0010000_18) {
        Lazy lazy = AutoRetryController.LIZ;
        AutoRetryController.LIZJ = false;
        AutoRetryController.LIZLLL.LIZ(aLambdaS62S0010000_18.z0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS62S0010000_18 aLambdaS62S0010000_18) {
        return Boolean.valueOf(!aLambdaS62S0010000_18.z0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS62S0010000_18 aLambdaS62S0010000_18) {
        return Boolean.valueOf(!aLambdaS62S0010000_18.z0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS62S0010000_18 aLambdaS62S0010000_18) {
        return Boolean.valueOf(!aLambdaS62S0010000_18.z0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS62S0010000_18 aLambdaS62S0010000_18) {
        return Boolean.valueOf(!aLambdaS62S0010000_18.z0);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS62S0010000_18(boolean z, int i) {
        super(0);
        this.$t = i;
        this.z0 = z;
    }
}
