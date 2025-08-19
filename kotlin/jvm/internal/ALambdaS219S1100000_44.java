package kotlin.jvm.internal;

import X.C03X1;
import X.C19LG;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.bottombtn.framework.strategy.FeedBottomBtnStrategy;
import com.ss.android.ugc.aweme.feed.bottombtn.framework.utils.FeedBottomBtnLog;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public class ALambdaS219S1100000_44 extends Lambda implements Function0 {
    public final int $t;
    public Object l1;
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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS219S1100000_44 aLambdaS219S1100000_44) {
        FeedBottomBtnLog.StageTag stageTag = FeedBottomBtnLog.StageTag.STRATEGY;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(aLambdaS219S1100000_44.s0);
        sb.append(", recordConsumed");
        FeedBottomBtnLog.LIZ(stageTag, StringBuilderCache.release(sb));
        C19LG c19lg = ((FeedBottomBtnStrategy) aLambdaS219S1100000_44.l1).a;
        String btnName = aLambdaS219S1100000_44.s0;
        c19lg.getClass();
        Intrinsics.checkNotNullParameter(btnName, "btnName");
        Keva exitRecordKeva = c19lg.LIZIZ;
        Intrinsics.checkNotNullExpressionValue(exitRecordKeva, "exitRecordKeva");
        exitRecordKeva.erase(C03X1.LIZ(btnName));
        exitRecordKeva.erase("btn_not_consumed_general");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS219S1100000_44 aLambdaS219S1100000_44) {
        FeedBottomBtnLog.StageTag stageTag = FeedBottomBtnLog.StageTag.STRATEGY;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(aLambdaS219S1100000_44.s0);
        sb.append(", recordNotConsumed");
        FeedBottomBtnLog.LIZ(stageTag, StringBuilderCache.release(sb));
        C19LG c19lg = ((FeedBottomBtnStrategy) aLambdaS219S1100000_44.l1).a;
        String btnName = aLambdaS219S1100000_44.s0;
        c19lg.getClass();
        Intrinsics.checkNotNullParameter(btnName, "btnName");
        Keva exitRecordKeva = c19lg.LIZIZ;
        Intrinsics.checkNotNullExpressionValue(exitRecordKeva, "exitRecordKeva");
        final long jCurrentTimeMillis = System.currentTimeMillis();
        C03X1.LIZIZ(exitRecordKeva, C03X1.LIZ(btnName), new Function1<List<Long>, Unit>() { // from class: com.ss.android.ugc.aweme.feed.bottombtn.framework.strategy.FeedBottomBtnNotConsumedRecordHelper$record$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(List<Long> list) {
                List<Long> it = list;
                Intrinsics.checkNotNullParameter(it, "it");
                it.add(Long.valueOf(jCurrentTimeMillis));
                return Unit.INSTANCE;
            }
        });
        C03X1.LIZIZ(exitRecordKeva, "btn_not_consumed_general", new Function1<List<Long>, Unit>() { // from class: com.ss.android.ugc.aweme.feed.bottombtn.framework.strategy.FeedBottomBtnNotConsumedRecordHelper$record$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(List<Long> list) {
                List<Long> it = list;
                Intrinsics.checkNotNullParameter(it, "it");
                it.add(Long.valueOf(jCurrentTimeMillis));
                return Unit.INSTANCE;
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS219S1100000_44(String str, FeedBottomBtnStrategy feedBottomBtnStrategy, int i) {
        super(0);
        this.$t = i;
        this.s0 = str;
        this.l1 = feedBottomBtnStrategy;
    }
}
