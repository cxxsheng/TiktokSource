package com.tt.miniapp.stoploss.lineupnew;

import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.tt.miniapp.stoploss.StopLossEventReport;
import com.tt.miniapp.stoploss.StopLossService;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS872S0100000_41;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes37.dex */
public final class LineUpNewConfigModel {
    public static final Companion Companion = new Companion();
    public final JSONObject configMeta;
    public final BdpAppContext context;
    public final Lazy enableLineUp$delegate;
    public final StopLossEventReport.ReportParams errReportParams;
    public final Lazy issueList$delegate;
    public final String mpId;
    public final Lazy pushSource$delegate;
    public final Lazy queue$delegate;
    public final Lazy randomConfigV2$delegate;

    public static final class Companion {
    }

    private final List<LineUpNewStrategyModel> getIssueList() {
        return (List) this.issueList$delegate.getValue();
    }

    public final boolean getEnableLineUp() {
        return ((Boolean) this.enableLineUp$delegate.getValue()).booleanValue();
    }

    public final String getPushSource() {
        return (String) this.pushSource$delegate.getValue();
    }

    public final JSONObject getQueue() {
        return (JSONObject) this.queue$delegate.getValue();
    }

    public final JSONObject getRandomConfigV2() {
        return (JSONObject) this.randomConfigV2$delegate.getValue();
    }

    public LineUpNewConfigModel(BdpAppContext bdpAppContext, String mpId, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(mpId, "mpId");
        this.context = bdpAppContext;
        this.mpId = mpId;
        this.configMeta = jSONObject;
        this.queue$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS872S0100000_41(this, 235));
        this.pushSource$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS872S0100000_41(this, 234));
        this.enableLineUp$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS872S0100000_41(this, 232));
        this.errReportParams = new StopLossEventReport.ReportParams(mpId, "", "", "", getPushSource(), "", 0L, StopLossEventReport.ExitType.DEFAULT);
        this.randomConfigV2$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS872S0100000_41(this, 236));
        this.issueList$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS872S0100000_41(this, 233));
    }

    public final LineUpNewStrategyModel hitLineUpStrategy(String str, boolean z, String launchFrom, String entranceFrom, StopLossService.TriggerType triggerType) {
        String str2;
        Intrinsics.checkNotNullParameter(launchFrom, "launchFrom");
        Intrinsics.checkNotNullParameter(entranceFrom, "entranceFrom");
        Intrinsics.checkNotNullParameter(triggerType, "triggerType");
        if (!getEnableLineUp()) {
            return null;
        }
        StopLossEventReport.ReportParams reportParams = this.errReportParams;
        if (str == null) {
            str2 = "";
        } else {
            str2 = str;
        }
        reportParams.setPagePath(str2);
        for (LineUpNewStrategyModel lineUpNewStrategyModel : getIssueList()) {
            if (lineUpNewStrategyModel.matchLineUpStrategy(str, z, launchFrom, entranceFrom, triggerType)) {
                return lineUpNewStrategyModel;
            }
        }
        return null;
    }
}
