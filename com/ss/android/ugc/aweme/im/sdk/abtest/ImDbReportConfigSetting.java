package com.ss.android.ugc.aweme.im.sdk.abtest;

import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS334S0000000_36;

@SettingsKey("im_db_op_cost_config")
/* loaded from: classes31.dex */
public final class ImDbReportConfigSetting {

    @Group(isDefault = true, value = "线上")
    public static final ReportConfig LIZ = new ReportConfig(false, 0.01d);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS334S0000000_36.get$arr$(477));

    public static final class ReportConfig {

        @SerializedName("full_report")
        public final boolean fullReport;

        @SerializedName("report_rate")
        public final double reportRate;

        private Object[] getObjects() {
            return new Object[]{Boolean.valueOf(this.fullReport), Double.valueOf(this.reportRate)};
        }

        public final ReportConfig copy(boolean z, double d) {
            return new ReportConfig(z, d);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof ReportConfig) {
                return CheckNpe.checkEqual(((ReportConfig) obj).getObjects(), getObjects());
            }
            return false;
        }

        public int hashCode() {
            return Objects.hash(getObjects());
        }

        public String toString() {
            return CheckNpe.toStringFormat("ImDbReportConfigSetting$ReportConfig:%s,%s", getObjects());
        }

        public final boolean getFullReport() {
            return this.fullReport;
        }

        public final double getReportRate() {
            return this.reportRate;
        }

        public ReportConfig() {
            this(false, 0.01d);
        }

        public ReportConfig(boolean z, double d) {
            this.fullReport = z;
            this.reportRate = d;
        }
    }
}
