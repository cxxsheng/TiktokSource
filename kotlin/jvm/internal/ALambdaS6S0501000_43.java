package kotlin.jvm.internal;

import X.C1621630sBy;
import X.C21071917Ri;
import X.C21072017Rj;
import X.C21072517Ro;
import android.widget.TextView;
import com.bytedance.android.live.profit.lottery.LotteryIconModel;
import com.bytedance.android.live.profit.lottery.LotteryTempStatusStrategy;
import com.bytedance.live.dynamicresource.client.DynamicLayoutClient;
import com.bytedance.live.dynamicresource.client.ResourceClientContext;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes39.dex */
public class ALambdaS6S0501000_43 extends Lambda implements Function1 {
    public final int $t;
    public int i5;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;
    public Object l4;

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

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS6S0501000_43 aLambdaS6S0501000_43, Object obj) {
        Throwable it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((DynamicLayoutClient) aLambdaS6S0501000_43.l4).LIZ(aLambdaS6S0501000_43.l3, aLambdaS6S0501000_43.i5 + 1, (ResourceClientContext) aLambdaS6S0501000_43.l0, (Function1) aLambdaS6S0501000_43.l2, (Function1) aLambdaS6S0501000_43.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS6S0501000_43 aLambdaS6S0501000_43, Object obj) {
        String strRelease;
        String strLJJIIJ;
        C21072017Rj c21072017Rj = (C21072017Rj) obj;
        if (c21072017Rj.LIZ == ((C21072517Ro) aLambdaS6S0501000_43.l0).LIZ) {
            int i = (int) c21072017Rj.LJ;
            int i2 = (int) c21072017Rj.LIZJ;
            TextView textView = (TextView) aLambdaS6S0501000_43.l3;
            if (i < i2) {
                strLJJIIJ = C1621630sBy.LJJIIJ(R.string.__res_0x7f11a57c, Integer.valueOf(i), Integer.valueOf(i2));
            } else {
                if (i <= 100) {
                    strRelease = String.valueOf(i);
                } else if (i < 10000) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append((i / 100) * 100);
                    sb.append('+');
                    strRelease = StringBuilderCache.release(sb);
                } else {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append((i / 1000) / 10.0d);
                    sb2.append("万+");
                    strRelease = StringBuilderCache.release(sb2);
                }
                strLJJIIJ = C1621630sBy.LJJIIJ(R.string.__res_0x7f11a57d, strRelease);
            }
            textView.setText(strLJJIIJ);
            ((LotteryIconModel) aLambdaS6S0501000_43.l4).l = ((TextView) aLambdaS6S0501000_43.l3).getText().toString();
            if (C21071917Ri.LIZIZ() && (!((LotteryIconModel) aLambdaS6S0501000_43.l4).p || aLambdaS6S0501000_43.i5 != LotteryTempStatusStrategy.STRATEGY_HOST.getStrategyNum())) {
                LotteryIconModel lotteryIconModel = (LotteryIconModel) aLambdaS6S0501000_43.l4;
                TextView textView2 = (TextView) aLambdaS6S0501000_43.l1;
                Intrinsics.checkNotNull(textView2);
                TextView textView3 = (TextView) aLambdaS6S0501000_43.l2;
                Intrinsics.checkNotNull(textView3);
                lotteryIconModel.LJJIIJZLJL(textView2, textView3, c21072017Rj.LIZLLL);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS6S0501000_43(C21072517Ro c21072517Ro, TextView textView, LotteryIconModel lotteryIconModel, int i, TextView textView2, TextView textView3, int i2) {
        super(1);
        this.$t = i2;
        this.l0 = c21072517Ro;
        this.l3 = textView;
        this.l4 = lotteryIconModel;
        this.i5 = i;
        this.l1 = textView2;
        this.l2 = textView3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS6S0501000_43(DynamicLayoutClient dynamicLayoutClient, DynamicLayoutClient<EntranceModel, LayoutConfig, RouterKey> dynamicLayoutClient2, RouterKey routerkey, int i, ResourceClientContext<EntranceModel, LayoutConfig, RouterKey> resourceClientContext, Function1<? super LayoutConfig, Unit> function1, Function1<? super Throwable, Unit> function12) {
        super(1);
        this.$t = function12;
        this.l4 = dynamicLayoutClient;
        this.l3 = dynamicLayoutClient2;
        this.i5 = routerkey;
        this.l0 = i;
        this.l2 = resourceClientContext;
        this.l1 = function1;
    }
}
