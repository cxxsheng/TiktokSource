package kotlin.jvm.internal;

import X.C15AM;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.notification.general.view.rips.GeneralNoticeContentUI;
import com.ss.ugc.effectplatform.task.ModelConfigArbiter;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes37.dex */
public class ALambdaS185S0101000_41 extends Lambda implements Function0 {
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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS185S0101000_41 aLambdaS185S0101000_41) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("curIndex:");
        sb.append(aLambdaS185S0101000_41.i1);
        sb.append(" endIndex:");
        sb.append(((List) aLambdaS185S0101000_41.l0).size() - 1);
        sb.append("  originData是空的，没有值");
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS185S0101000_41 aLambdaS185S0101000_41) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("curIndex:");
        sb.append(aLambdaS185S0101000_41.i1);
        sb.append(" endIndex:");
        sb.append(((List) aLambdaS185S0101000_41.l0).size() - 1);
        sb.append("  path is null or blank 直接跳过一次");
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS185S0101000_41 aLambdaS185S0101000_41) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("curIndex:");
        sb.append(aLambdaS185S0101000_41.i1);
        sb.append(" endIndex:");
        sb.append(((List) aLambdaS185S0101000_41.l0).size() - 1);
        sb.append("  赋值成功");
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS185S0101000_41 aLambdaS185S0101000_41) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("curIndex:");
        sb.append(aLambdaS185S0101000_41.i1);
        sb.append(" endIndex:");
        sb.append(((List) aLambdaS185S0101000_41.l0).size() - 1);
        sb.append(" 前面失败了");
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS185S0101000_41 aLambdaS185S0101000_41) throws Throwable {
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(((ViewGroup) aLambdaS185S0101000_41.l0).getContext());
        C15AM c15am = GeneralNoticeContentUI.Companion;
        int i = aLambdaS185S0101000_41.i1;
        c15am.getClass();
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(layoutInflaterFrom, C15AM.LIZ(i), (ViewGroup) aLambdaS185S0101000_41.l0, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS185S0101000_41 aLambdaS185S0101000_41) {
        try {
            Result.m1866constructorimpl(((ModelConfigArbiter) aLambdaS185S0101000_41.l0).LIZ(aLambdaS185S0101000_41.i1, false));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.u.eff1.ta.ModelConfigArbiter$requireDecidedConfigNonBlocking$1", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS185S0101000_41 aLambdaS185S0101000_41) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("curIndex:");
        sb.append(aLambdaS185S0101000_41.i1);
        sb.append(" endIndex:");
        sb.append(((List) aLambdaS185S0101000_41.l0).size() - 1);
        sb.append("     curIndex(");
        sb.append(aLambdaS185S0101000_41.i1);
        sb.append(")>=pathList.size(");
        sb.append(((List) aLambdaS185S0101000_41.l0).size());
        sb.append(")  不应该出现这种情况");
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS185S0101000_41(ModelConfigArbiter modelConfigArbiter, int i, int i2) {
        super(0);
        this.$t = i2;
        this.l0 = modelConfigArbiter;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS185S0101000_41(ViewGroup viewGroup, int i, int i2) {
        super(0);
        this.$t = i2;
        this.l0 = viewGroup;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS185S0101000_41(int i, List list, int i2) {
        super(0);
        this.$t = i2;
        this.i1 = i;
        this.l0 = list;
    }
}
