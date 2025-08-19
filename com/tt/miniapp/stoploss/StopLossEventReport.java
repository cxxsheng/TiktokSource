package com.tt.miniapp.stoploss;

import com.bytedance.bdp.appbase.base.event.BdpAppEvent;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.core.IAppInfo;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class StopLossEventReport {
    public static final StopLossEventReport INSTANCE = new StopLossEventReport();

    /* loaded from: classes4.dex */
    public enum ExitType {
        USER_OUT("user_out"),
        QUEUE_OVER("queue_over"),
        DEFAULT("");

        public final String value;

        public final String getValue() {
            return this.value;
        }

        ExitType(String str) {
            this.value = str;
        }
    }

    public static final class ReportParams {
        public long duration;
        public String errorReason;
        public ExitType exitType;
        public String issueId;
        public final String mpId;
        public String pagePath;
        public final String pushSource;
        public String strategyId;

        private Object[] getObjects() {
            return new Object[]{this.mpId, this.issueId, this.strategyId, this.pagePath, this.pushSource, this.errorReason, Long.valueOf(this.duration), this.exitType};
        }

        public final ReportParams copy(String mpId, String issueId, String strategyId, String pagePath, String pushSource, String errorReason, long j, ExitType exitType) {
            Intrinsics.checkNotNullParameter(mpId, "mpId");
            Intrinsics.checkNotNullParameter(issueId, "issueId");
            Intrinsics.checkNotNullParameter(strategyId, "strategyId");
            Intrinsics.checkNotNullParameter(pagePath, "pagePath");
            Intrinsics.checkNotNullParameter(pushSource, "pushSource");
            Intrinsics.checkNotNullParameter(errorReason, "errorReason");
            Intrinsics.checkNotNullParameter(exitType, "exitType");
            return new ReportParams(mpId, issueId, strategyId, pagePath, pushSource, errorReason, j, exitType);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof ReportParams) {
                return CheckNpe.checkEqual(((ReportParams) obj).getObjects(), getObjects());
            }
            return false;
        }

        public int hashCode() {
            return Objects.hash(getObjects());
        }

        public String toString() {
            return CheckNpe.toStringFormat("StopLossEventReport$ReportParams:%s,%s,%s,%s,%s,%s,%s,%s", getObjects());
        }

        public final long getDuration() {
            return this.duration;
        }

        public final String getErrorReason() {
            return this.errorReason;
        }

        public final ExitType getExitType() {
            return this.exitType;
        }

        public final String getIssueId() {
            return this.issueId;
        }

        public final String getMpId() {
            return this.mpId;
        }

        public final String getPagePath() {
            return this.pagePath;
        }

        public final String getPushSource() {
            return this.pushSource;
        }

        public final String getStrategyId() {
            return this.strategyId;
        }

        public ReportParams() {
            this("", "", "", "", "", "", 0L, ExitType.DEFAULT);
        }

        public final void setDuration(long j) {
            this.duration = j;
        }

        public final void setErrorReason(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.errorReason = str;
        }

        public final void setExitType(ExitType exitType) {
            Intrinsics.checkNotNullParameter(exitType, "<set-?>");
            this.exitType = exitType;
        }

        public final void setIssueId(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.issueId = str;
        }

        public final void setPagePath(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.pagePath = str;
        }

        public final void setStrategyId(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.strategyId = str;
        }

        public ReportParams(String mpId, String issueId, String strategyId, String pagePath, String pushSource, String errorReason, long j, ExitType exitType) {
            Intrinsics.checkNotNullParameter(mpId, "mpId");
            Intrinsics.checkNotNullParameter(issueId, "issueId");
            Intrinsics.checkNotNullParameter(strategyId, "strategyId");
            Intrinsics.checkNotNullParameter(pagePath, "pagePath");
            Intrinsics.checkNotNullParameter(pushSource, "pushSource");
            Intrinsics.checkNotNullParameter(errorReason, "errorReason");
            Intrinsics.checkNotNullParameter(exitType, "exitType");
            this.mpId = mpId;
            this.issueId = issueId;
            this.strategyId = strategyId;
            this.pagePath = pagePath;
            this.pushSource = pushSource;
            this.errorReason = errorReason;
            this.duration = j;
            this.exitType = exitType;
        }
    }

    public final void reportBlockError(BdpAppContext bdpAppContext, ReportParams params) {
        IAppInfo appInfo;
        Intrinsics.checkNotNullParameter(params, "params");
        if (bdpAppContext != null) {
            appInfo = bdpAppContext.getAppInfo();
        } else {
            appInfo = null;
        }
        BdpAppEvent.Builder builder = new BdpAppEvent.Builder("mp_block_msg_error", appInfo);
        builder.kv("issue_id", params.getIssueId());
        builder.kv("push_source", params.getPushSource());
        builder.kv("error_reason", params.getErrorReason());
        builder.build().flush();
    }

    public final void reportBlockPageShow(BdpAppContext bdpAppContext, ReportParams params) {
        IAppInfo appInfo;
        Intrinsics.checkNotNullParameter(params, "params");
        if (bdpAppContext != null) {
            appInfo = bdpAppContext.getAppInfo();
        } else {
            appInfo = null;
        }
        BdpAppEvent.Builder builder = new BdpAppEvent.Builder("mp_block_page_show", appInfo);
        builder.kv("issue_id", params.getIssueId());
        builder.kv("push_source", params.getPushSource());
        builder.build().flush();
    }

    public final void reportLineUpEnter(BdpAppContext bdpAppContext, ReportParams params) {
        IAppInfo appInfo;
        Intrinsics.checkNotNullParameter(params, "params");
        if (bdpAppContext != null) {
            appInfo = bdpAppContext.getAppInfo();
        } else {
            appInfo = null;
        }
        BdpAppEvent.Builder builder = new BdpAppEvent.Builder("mp_queue_page_enter", appInfo);
        builder.kv("issue_id", params.getIssueId());
        builder.kv("strategy_id", params.getStrategyId());
        builder.kv("queue_page", params.getPagePath());
        builder.kv("push_source", params.getPushSource());
        builder.build().flush();
    }

    public final void reportLineUpError(BdpAppContext bdpAppContext, ReportParams params) {
        IAppInfo appInfo;
        Intrinsics.checkNotNullParameter(params, "params");
        if (bdpAppContext != null) {
            appInfo = bdpAppContext.getAppInfo();
        } else {
            appInfo = null;
        }
        BdpAppEvent.Builder builder = new BdpAppEvent.Builder("mp_queue_msg_error", appInfo);
        builder.kv("issue_id", params.getIssueId());
        builder.kv("strategy_id", params.getStrategyId());
        builder.kv("queue_page", params.getPagePath());
        builder.kv("push_source", params.getPushSource());
        builder.kv("error_reason", params.getErrorReason());
        builder.build().flush();
    }

    public final void reportLineUpStay(BdpAppContext bdpAppContext, ReportParams params) {
        IAppInfo appInfo;
        Intrinsics.checkNotNullParameter(params, "params");
        if (bdpAppContext != null) {
            appInfo = bdpAppContext.getAppInfo();
        } else {
            appInfo = null;
        }
        BdpAppEvent.Builder builder = new BdpAppEvent.Builder("mp_queue_page_stay", appInfo);
        builder.kv("issue_id", params.getIssueId());
        builder.kv("strategy_id", params.getStrategyId());
        builder.kv("queue_page", params.getPagePath());
        builder.kv("push_source", params.getPushSource());
        builder.kv("duration", Long.valueOf(params.getDuration()));
        builder.kv("exit_type", params.getExitType().getValue());
        builder.build().flush();
    }
}
