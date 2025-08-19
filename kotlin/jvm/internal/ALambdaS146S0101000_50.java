package kotlin.jvm.internal;

import X.C2324941Fsn;
import android.animation.ValueAnimator;
import com.ss.android.ugc.aweme.commerce.sdk.aiassistant.repo.content.HistoryReceiveTextDataItem;
import com.ss.android.ugc.aweme.common.widget.nestscroll.view.ParentPullDownView;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes47.dex */
public class ALambdaS146S0101000_50 extends Lambda implements Function1 {
    public final int $t;
    public int i1;
    public Object l0;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS146S0101000_50 aLambdaS146S0101000_50, Object obj) {
        C2324941Fsn saveHistoryData = (C2324941Fsn) obj;
        Intrinsics.checkNotNullParameter(saveHistoryData, "$this$saveHistoryData");
        HistoryReceiveTextDataItem historyReceiveTextDataItem = (HistoryReceiveTextDataItem) aLambdaS146S0101000_50.l0;
        return historyReceiveTextDataItem.copy(historyReceiveTextDataItem.text, Integer.valueOf(aLambdaS146S0101000_50.i1), historyReceiveTextDataItem.id, historyReceiveTextDataItem.cardId, historyReceiveTextDataItem.limitLine);
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS146S0101000_50 aLambdaS146S0101000_50, Object obj) {
        int iIntValue = ((Number) obj).intValue();
        ((ParentPullDownView) aLambdaS146S0101000_50.l0).setCurrentHeight(iIntValue);
        if (iIntValue == aLambdaS146S0101000_50.i1) {
            ValueAnimator valueAnimator = ((ParentPullDownView) aLambdaS146S0101000_50.l0).c;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            ((ParentPullDownView) aLambdaS146S0101000_50.l0).c = null;
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS146S0101000_50(ParentPullDownView parentPullDownView, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l0 = parentPullDownView;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS146S0101000_50(HistoryReceiveTextDataItem historyReceiveTextDataItem, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l0 = historyReceiveTextDataItem;
        this.i1 = i;
    }
}
