package kotlin.jvm.internal;

import android.widget.FrameLayout;
import com.bytedance.ug.sdk.luckydog.api.log.LuckyDogLogger;
import com.bytedance.ug.sdk.luckydog.task.keep.LuckyDogTaskConfig;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes37.dex */
public class ALambdaS7S1301000_41 extends Lambda implements Function0 {
    public final int $t;
    public int i4;
    public Object l1;
    public Object l2;
    public Object l3;
    public String s0;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS7S1301000_41 aLambdaS7S1301000_41) {
        LuckyDogLogger.i("LuckyDogTaskConfig", "showTimerTaskPendant in checkTaskPendantShowerIfNeeded");
        ((LuckyDogTaskConfig) aLambdaS7S1301000_41.l3).checkTaskPendantShowerIfNeeded(aLambdaS7S1301000_41.s0, (FrameLayout) aLambdaS7S1301000_41.l1, (FrameLayout.LayoutParams) aLambdaS7S1301000_41.l2, aLambdaS7S1301000_41.i4, LiveAudienceAvatarConfig.DEFAULT);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS7S1301000_41 aLambdaS7S1301000_41) {
        LuckyDogLogger.i("LuckyDogTaskConfig", "showTimerTaskPendantRobust in checkTaskPendantShowerIfNeeded");
        ((LuckyDogTaskConfig) aLambdaS7S1301000_41.l3).checkTaskPendantShowerIfNeeded(aLambdaS7S1301000_41.s0, (FrameLayout) aLambdaS7S1301000_41.l1, (FrameLayout.LayoutParams) aLambdaS7S1301000_41.l2, aLambdaS7S1301000_41.i4, "robust");
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS7S1301000_41(LuckyDogTaskConfig luckyDogTaskConfig, String str, FrameLayout frameLayout, FrameLayout.LayoutParams layoutParams, int i, int i2) {
        super(0);
        this.$t = i2;
        this.l3 = luckyDogTaskConfig;
        this.s0 = str;
        this.l1 = frameLayout;
        this.l2 = layoutParams;
        this.i4 = i;
    }
}
