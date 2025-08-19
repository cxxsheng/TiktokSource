package com.ss.android.ugc.aweme.compliance.business.report.ab;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS339S0000000_41;

@ABKey("new_apps_ad_config")
/* loaded from: classes37.dex */
public final class NewAppsAdConfigExp {

    @Group(isDefault = true)
    public static final NewAppsAdConfig LIZ = new NewAppsAdConfig(false);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS339S0000000_41.get$arr$(172));

    public static final class NewAppsAdConfig {

        @SerializedName("hard_ad_use_new_report_url")
        public final boolean hardAdUseNewReportUrl;

        private Object[] getObjects() {
            return new Object[]{Boolean.valueOf(this.hardAdUseNewReportUrl)};
        }

        public final NewAppsAdConfig copy(boolean z) {
            return new NewAppsAdConfig(z);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof NewAppsAdConfig) {
                return CheckNpe.checkEqual(((NewAppsAdConfig) obj).getObjects(), getObjects());
            }
            return false;
        }

        public int hashCode() {
            return Objects.hash(getObjects());
        }

        public String toString() {
            return CheckNpe.toStringFormat("NewAppsAdConfigExp$NewAppsAdConfig:%s", getObjects());
        }

        public final boolean getHardAdUseNewReportUrl() {
            return this.hardAdUseNewReportUrl;
        }

        public NewAppsAdConfig() {
            this(false);
        }

        public NewAppsAdConfig(boolean z) {
            this.hardAdUseNewReportUrl = z;
        }
    }
}
