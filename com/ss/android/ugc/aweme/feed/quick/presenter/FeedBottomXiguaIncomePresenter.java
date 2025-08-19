package com.ss.android.ugc.aweme.feed.quick.presenter;

import X.C20858516d2;
import android.view.View;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.lego.experiment.EnvDetectWindow;
import com.ss.ugc.aweme.XiGuaIncomeBarStruct;
import java.math.RoundingMode;
import java.text.NumberFormat;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.AFLambdaS340S0000000_42;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class FeedBottomXiguaIncomePresenter extends FeedBottomBasePresenter {

    /* renamed from: t, reason: collision with root package name */
    public static final C20858516d2 f10030t = new Object() { // from class: X.16d2
    };
    public static final Lazy<NumberFormat> u = LazyKt__LazyJVMKt.lazy(AFLambdaS340S0000000_42.get$arr$(113));
    public final boolean s = true;

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedBottomBasePresenter
    public final int LJJJJZ() {
        return R.color.__res_0x7f060095;
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedBottomBasePresenter
    public final boolean LJJJJLL() {
        return this.s;
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedBottomBasePresenter
    public final void LJJJLL() {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("category_name", "video_detail");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("click_incentive_entrance", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.quick.presenter.FeedBottomXiguaIncomePresenter", "com.ss.android.ugc.aweme.feed.quick.presenter.FeedBottomXiguaIncomePresenter", "mobClickImpl", "()V", "0");
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedBottomBasePresenter
    public final void LJJL() {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("category_name", "video_detail");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("incentive_entrance_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.quick.presenter.FeedBottomXiguaIncomePresenter", "com.ss.android.ugc.aweme.feed.quick.presenter.FeedBottomXiguaIncomePresenter", "mobShowRealImpl", "()V", "0");
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedBottomBasePresenter
    public final void LJJLIIIIJ(View view) {
        XiGuaIncomeBarStruct xiGuaIncomeBarStruct;
        String str;
        Aweme awemeLJJIJLIJ = LJJIJLIJ();
        if (awemeLJJIJLIJ != null && (xiGuaIncomeBarStruct = awemeLJJIJLIJ.xiguaIncomeBar) != null && (str = xiGuaIncomeBarStruct.schema) != null) {
            SmartRouter.buildRoute(getQContext().context(), str).open();
        }
    }

    public static String LJJLIIIJLJLI(double d) {
        Pair pair;
        if (d <= 0.0d) {
            pair = TuplesKt.to("0", "");
        } else if (d < 10000.0d) {
            pair = TuplesKt.to(LJJLIIJ(d, 2), "");
        } else if (d < 1.0E8d) {
            pair = TuplesKt.to(LJJLIIJ(d / 10000, 1), "万");
        } else {
            pair = TuplesKt.to(LJJLIIJ(d / EnvDetectWindow.WINDOW_MASK, 1), "亿");
        }
        String str = (String) pair.getFirst();
        String str2 = (String) pair.getSecond();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append(str2);
        return StringBuilderCache.release(sb);
    }

    public static String LJJLIIIJLLLLLLLZ(long j) {
        Pair pair;
        if (j <= 0) {
            pair = TuplesKt.to("0", "");
        } else if (j < ImSdkSlowDbOpCostLimitSettings.DEFAULT) {
            pair = TuplesKt.to(String.valueOf(j), "");
        } else if (j < 100000000) {
            pair = TuplesKt.to(LJJLIIJ(j / 10000, 1), "万");
        } else {
            pair = TuplesKt.to(LJJLIIJ(j / EnvDetectWindow.WINDOW_MASK, 1), "亿");
        }
        String str = (String) pair.getFirst();
        String str2 = (String) pair.getSecond();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append(str2);
        return StringBuilderCache.release(sb);
    }

    public static String LJJLIIJ(double d, int i) {
        f10030t.getClass();
        Lazy<NumberFormat> lazy = u;
        NumberFormat value = lazy.getValue();
        value.setGroupingUsed(false);
        value.setRoundingMode(RoundingMode.DOWN);
        value.setMinimumIntegerDigits(1);
        value.setMinimumFractionDigits(0);
        value.setMaximumFractionDigits(i);
        String str = lazy.getValue().format(d);
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x011c  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0120  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0149 A[PHI: r10
      0x0149: PHI (r10v1 double) = (r10v0 double), (r10v3 double) binds: [B:37:0x0145, B:14:0x009d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0150  */
    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedBottomBasePresenter, com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJJIL(android.view.View r13, com.ss.android.ugc.aweme.kiwi.model.QModel r14) {
        /*
            Method dump skipped, instructions count: 366
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.quick.presenter.FeedBottomXiguaIncomePresenter.LJJJIL(android.view.View, com.ss.android.ugc.aweme.kiwi.model.QModel):void");
    }
}
