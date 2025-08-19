package com.tt.miniapp.stoploss.lineupnew;

import android.text.TextUtils;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import com.tt.miniapp.stoploss.AbsStopLossStrategyModel;
import com.tt.miniapp.stoploss.StopLossEventReport;
import com.tt.miniapp.stoploss.StopLossService;
import java.util.List;
import java.util.Objects;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS872S0100000_41;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes37.dex */
public final class LineUpNewStrategyModel extends AbsStopLossStrategyModel {
    public static final Companion Companion = new Companion();
    public final Lazy bucket$delegate;
    public final BdpAppContext context;
    public final JSONObject issueConfig;
    public final Lazy issueId$delegate;
    public final Lazy keva$delegate;
    public final Lazy lineUpByAllScene$delegate;
    public final Lazy lineUpByApp$delegate;
    public final Lazy lineUpByPage$delegate;
    public final Lazy lineUpBySomeScene$delegate;
    public final Lazy lineUpPageList$delegate;
    public final Lazy lineUpRangeList$delegate;
    public final Lazy lineUpSceneList$delegate;
    public final Lazy lineUpTimeDown$delegate;
    public final Lazy lineUpTimeUp$delegate;
    public final Lazy lineUpTips$delegate;
    public final String mpId;
    public final String pushSource;
    public final Lazy reduplication$delegate;
    public final StopLossEventReport.ReportParams reportParams;
    public final Lazy strategyId$delegate;

    public static final class Companion {
    }

    public enum ReduplicationStrategy {
        ONCE_IN_STRATEGY,
        ONCE_IN_LAUNCH,
        UNKNOWN
    }

    public static final class RangeModel {
        public final int end;
        public final int start;

        private Object[] getObjects() {
            return new Object[]{Integer.valueOf(this.start), Integer.valueOf(this.end)};
        }

        public final RangeModel copy(int i, int i2) {
            return new RangeModel(i, i2);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof RangeModel) {
                return CheckNpe.checkEqual(((RangeModel) obj).getObjects(), getObjects());
            }
            return false;
        }

        public int hashCode() {
            return Objects.hash(getObjects());
        }

        public String toString() {
            return CheckNpe.toStringFormat("LineUpNewStrategyModel$RangeModel:%s,%s", getObjects());
        }

        public final int getEnd() {
            return this.end;
        }

        public final int getStart() {
            return this.start;
        }

        public RangeModel(int i, int i2) {
            this.start = i;
            this.end = i2;
        }
    }

    public final String getPushSource() {
        return this.pushSource;
    }

    private final int getBucket() {
        return ((Number) this.bucket$delegate.getValue()).intValue();
    }

    private final Keva getKeva() {
        Object value = this.keva$delegate.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "<get-keva>(...)");
        return (Keva) value;
    }

    private final boolean getLineUpByAllScene() {
        return ((Boolean) this.lineUpByAllScene$delegate.getValue()).booleanValue();
    }

    private final boolean getLineUpByApp() {
        return ((Boolean) this.lineUpByApp$delegate.getValue()).booleanValue();
    }

    private final List<String> getLineUpPageList() {
        return (List) this.lineUpPageList$delegate.getValue();
    }

    private final List<RangeModel> getLineUpRangeList() {
        return (List) this.lineUpRangeList$delegate.getValue();
    }

    private final List<AbsStopLossStrategyModel.SceneModel> getLineUpSceneList() {
        return (List) this.lineUpSceneList$delegate.getValue();
    }

    public final String getIssueId() {
        return (String) this.issueId$delegate.getValue();
    }

    public final boolean getLineUpByPage() {
        return ((Boolean) this.lineUpByPage$delegate.getValue()).booleanValue();
    }

    public final boolean getLineUpBySomeScene() {
        return ((Boolean) this.lineUpBySomeScene$delegate.getValue()).booleanValue();
    }

    public final int getLineUpTimeDown() {
        return ((Number) this.lineUpTimeDown$delegate.getValue()).intValue();
    }

    public final int getLineUpTimeUp() {
        return ((Number) this.lineUpTimeUp$delegate.getValue()).intValue();
    }

    public final String getLineUpTips() {
        return (String) this.lineUpTips$delegate.getValue();
    }

    public final ReduplicationStrategy getReduplication() {
        return (ReduplicationStrategy) this.reduplication$delegate.getValue();
    }

    public final String getStrategyId() {
        return (String) this.strategyId$delegate.getValue();
    }

    private final boolean matchLineUpRange() {
        for (RangeModel rangeModel : getLineUpRangeList()) {
            if (rangeModel.getStart() <= getBucket() && getBucket() <= rangeModel.getEnd()) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("matchLineUpRange: [");
                sb.append(rangeModel.getStart());
                sb.append(", ");
                sb.append(rangeModel.getEnd());
                sb.append(']');
                BdpLogger.d("StopLossService", StringBuilderCache.release(sb));
                return true;
            }
        }
        BdpLogger.d("StopLossService", "matchLineUpRange: not match");
        return false;
    }

    public final void setLineUpStatus(boolean z) {
        if (z && getReduplication() == ReduplicationStrategy.ONCE_IN_STRATEGY) {
            BdpLogger.d("StopLossService", "setLineUpStatus: write to keva");
            Keva keva = getKeva();
            StringBuilder sb = StringBuilderCache.get();
            sb.append(getIssueId());
            sb.append('_');
            sb.append(getStrategyId());
            keva.storeInt(StringBuilderCache.release(sb), 1);
        }
    }

    private final boolean needRepeatLineUp(StopLossService.TriggerType triggerType) {
        StopLossService stopLossService;
        BdpAppContext bdpAppContext = this.context;
        if (bdpAppContext != null && (stopLossService = (StopLossService) bdpAppContext.getService(StopLossService.class)) != null && stopLossService.alreadyLineUpInOnceLaunch() && triggerType != StopLossService.TriggerType.HOT) {
            return false;
        }
        if (getReduplication() == ReduplicationStrategy.ONCE_IN_STRATEGY) {
            Keva keva = getKeva();
            StringBuilder sb = StringBuilderCache.get();
            sb.append(getIssueId());
            sb.append('_');
            sb.append(getStrategyId());
            boolean zContains = keva.contains(StringBuilderCache.release(sb));
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("[once_in_strategy] needLineUp: ");
            sb2.append(!zContains);
            BdpLogger.d("StopLossService", StringBuilderCache.release(sb2));
            return !zContains;
        }
        if (getReduplication() != ReduplicationStrategy.ONCE_IN_LAUNCH) {
            return false;
        }
        BdpLogger.d("StopLossService", "[once_in_launch] needLineUp");
        return true;
    }

    private final boolean matchLineUpScene(String str, String str2) {
        return matchScene(str, str2, getLineUpByAllScene(), getLineUpBySomeScene(), getLineUpSceneList());
    }

    private final boolean matchLineUpPage(String str, boolean z) {
        if (getLineUpByApp() && z) {
            return true;
        }
        if (!getLineUpByPage()) {
            return false;
        }
        for (String str2 : getLineUpPageList()) {
            if (TextUtils.equals(str, str2)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("matchLineUpPage: ");
                sb.append(str2);
                BdpLogger.d("StopLossService", StringBuilderCache.release(sb));
                return true;
            }
        }
        return false;
    }

    public LineUpNewStrategyModel(BdpAppContext bdpAppContext, String mpId, String pushSource, JSONObject issueConfig) {
        Intrinsics.checkNotNullParameter(mpId, "mpId");
        Intrinsics.checkNotNullParameter(pushSource, "pushSource");
        Intrinsics.checkNotNullParameter(issueConfig, "issueConfig");
        this.context = bdpAppContext;
        this.mpId = mpId;
        this.pushSource = pushSource;
        this.issueConfig = issueConfig;
        this.keva$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS872S0100000_41(this, 239));
        this.reportParams = new StopLossEventReport.ReportParams(mpId, "", "", "", pushSource, "", 0L, StopLossEventReport.ExitType.DEFAULT);
        this.issueId$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS872S0100000_41(this, 238));
        this.strategyId$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS872S0100000_41(this, 251));
        this.reduplication$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS872S0100000_41(this, 250));
        this.lineUpByApp$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS872S0100000_41(this, 241));
        this.lineUpByPage$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS872S0100000_41(this, 242));
        this.lineUpPageList$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS872S0100000_41(this, 244));
        this.lineUpByAllScene$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS872S0100000_41(this, ReportExperiment.MASK_REPORT));
        this.lineUpBySomeScene$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS872S0100000_41(this, 243));
        this.lineUpSceneList$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS872S0100000_41(this, 246));
        this.lineUpRangeList$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS872S0100000_41(this, 245));
        this.lineUpTimeUp$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS872S0100000_41(this, 248));
        this.lineUpTimeDown$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS872S0100000_41(this, 247));
        this.lineUpTips$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS872S0100000_41(this, 249));
        this.bucket$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS872S0100000_41(this, 237));
    }

    public final boolean matchLineUpStrategy(String str, boolean z, String launchFrom, String entranceFrom, StopLossService.TriggerType triggerType) {
        String str2;
        boolean z2;
        Intrinsics.checkNotNullParameter(launchFrom, "launchFrom");
        Intrinsics.checkNotNullParameter(entranceFrom, "entranceFrom");
        Intrinsics.checkNotNullParameter(triggerType, "triggerType");
        StopLossEventReport.ReportParams reportParams = this.reportParams;
        if (str == null) {
            str2 = "";
        } else {
            str2 = str;
        }
        reportParams.setPagePath(str2);
        if (getIssueId().length() == 0 || getStrategyId().length() == 0) {
            return false;
        }
        if (matchLineUpPage(str, z) && matchLineUpScene(launchFrom, entranceFrom) && needRepeatLineUp(triggerType) && matchLineUpRange()) {
            z2 = true;
        } else {
            z2 = false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("matchLineUpStrategy: needLineUp: ");
        sb.append(z2);
        sb.append(", strategyId: ");
        sb.append(getStrategyId());
        sb.append(", issueId: ");
        sb.append(getIssueId());
        sb.append(", page: ");
        sb.append(str);
        sb.append(", isBoot: ");
        sb.append(z);
        sb.append(", launchFrom: ");
        sb.append(launchFrom);
        sb.append(", entranceFrom: ");
        sb.append(entranceFrom);
        BdpLogger.d("StopLossService", StringBuilderCache.release(sb));
        return z2;
    }
}
