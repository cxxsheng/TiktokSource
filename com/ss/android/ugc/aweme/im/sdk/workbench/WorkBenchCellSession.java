package com.ss.android.ugc.aweme.im.sdk.workbench;

import X.AbstractC1859050yMu;
import X.C1754050vdY;
import X.C1866560yZ1;
import android.content.Context;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.sdk.module.session.event.SessionPageEventUtils;
import com.ss.android.ugc.aweme.im.service.session.IAction;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.internal.AFLambdaS309S0000000_12;
import kotlin.jvm.internal.ALambdaS537S0200000_12;
import kotlin.jvm.internal.ALambdaS843S0100000_12;

/* loaded from: classes5.dex */
public final class WorkBenchCellSession extends AbstractC1859050yMu {

    @SerializedName("work_bench_model")
    public WorkBenchModel q;

    @Override // X.AbstractC1859050yMu
    public final String LJIIZILJ() {
        return "work_bench_cell_session_id";
    }

    @Override // X.AbstractC1859050yMu
    public final int LJJ() {
        return 33;
    }

    public final WorkBenchModel LJJJJZ() {
        return this.q;
    }

    @Override // X.AbstractC1859050yMu
    public final IAction LIZ() {
        return new IAction() { // from class: com.ss.android.ugc.aweme.im.sdk.workbench.WorkBenchCellSession$createAction$1
            @Override // com.ss.android.ugc.aweme.im.service.session.IAction
            public final void LIZ(Context context, AbstractC1859050yMu abstractC1859050yMu, int i, int i2, Map<String, String> map) {
                int i3;
                int i4;
                if (i == 0) {
                    C1866560yZ1 c1866560yZ1 = C1866560yZ1.LIZ;
                    if (this.LIZ.LJIILL() > 0) {
                        i3 = R.drawable.__res_0x7f08285a;
                    } else {
                        i3 = R.drawable.__res_0x7f082858;
                    }
                    if (this.LIZ.LJIILL() > 0) {
                        i4 = R.string.__res_0x7f113bf7;
                    } else {
                        i4 = R.string.__res_0x7f114b3a;
                    }
                    String string = context.getString(i4);
                    ALambdaS843S0100000_12 aLambdaS843S0100000_12 = new ALambdaS843S0100000_12(this.LIZ, 168);
                    c1866560yZ1.getClass();
                    C1866560yZ1.LIZ(i3, string, false, aLambdaS843S0100000_12);
                    C1866560yZ1.LIZ(R.drawable.__res_0x7f082852, context.getString(R.string.__res_0x7f113e57), true, new ALambdaS537S0200000_12(this.LIZ, context, 48));
                    SessionPageEventUtils.LJIILJJIL("workbench_delete_show", AFLambdaS309S0000000_12.get$arr$(278), null);
                    SessionPageEventUtils.LJIILJJIL("workbench_top_show", AFLambdaS309S0000000_12.get$arr$(279), null);
                    C1866560yZ1.LJI(ActivityStack.getTopActivity());
                }
            }
        };
    }

    @Override // X.AbstractC1859050yMu
    public final void LJJIIZ() {
        int i;
        if (C1754050vdY.LJ().LJJLIIIJJI()) {
            i = 50;
        } else {
            i = 0;
        }
        LJJJJIZL(i);
    }

    public final Pair<Long, Long> LJJJJZI() {
        List<WorkBenchCellModel> cardsInfo;
        long j;
        List<WorkBenchCellModel> cardsInfo2;
        long jLongValue;
        long jLongValue2;
        WorkBenchModel workBenchModel = this.q;
        if (workBenchModel == null || (cardsInfo = workBenchModel.getCardsInfo()) == null || cardsInfo.isEmpty()) {
            return null;
        }
        WorkBenchModel workBenchModel2 = this.q;
        long j2 = 0;
        if (workBenchModel2 != null && (cardsInfo2 = workBenchModel2.getCardsInfo()) != null) {
            j = 0;
            j2 = 0;
            for (WorkBenchCellModel workBenchCellModel : cardsInfo2) {
                if (workBenchCellModel.isMute()) {
                    Long unreadCnt = workBenchCellModel.getUnreadCnt();
                    if (unreadCnt != null) {
                        jLongValue = unreadCnt.longValue();
                    } else {
                        jLongValue = 0;
                    }
                    j += jLongValue;
                } else {
                    Long unreadCnt2 = workBenchCellModel.getUnreadCnt();
                    if (unreadCnt2 != null) {
                        jLongValue2 = unreadCnt2.longValue();
                    } else {
                        jLongValue2 = 0;
                    }
                    j2 += jLongValue2;
                }
            }
        } else {
            j = 0;
        }
        return new Pair<>(Long.valueOf(j2), Long.valueOf(j));
    }
}
