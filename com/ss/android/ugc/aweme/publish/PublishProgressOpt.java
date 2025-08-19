package com.ss.android.ugc.aweme.publish;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS305S0000000_9;
import kotlin.jvm.internal.Intrinsics;

@ABKey("publish_progress_opt_switch")
/* loaded from: classes2.dex */
public final class PublishProgressOpt {

    @Group(isDefault = true)
    public static final Config LIZ = new Config(false, 0, null, false, false);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(457));

    public static final class Config {

        @SerializedName("import_progress_auto_hide_opt")
        public final boolean importProgressAutoHideOpt;

        @SerializedName("import_progress_opt")
        public final boolean importProgressOpt;

        @SerializedName("max_reset_progress_count")
        public final int maxResetProgressCount;

        @SerializedName("publish_retry_notice")
        public final String publishRetryNotice;

        @SerializedName("publish_retry_opt")
        public final boolean publishRetryOpt;

        public final Config copy(boolean z, int i, String str, boolean z2, boolean z3) {
            return new Config(z, i, str, z2, z3);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Config)) {
                return false;
            }
            Config config = (Config) obj;
            return this.publishRetryOpt == config.publishRetryOpt && this.maxResetProgressCount == config.maxResetProgressCount && Intrinsics.areEqual(this.publishRetryNotice, config.publishRetryNotice) && this.importProgressOpt == config.importProgressOpt && this.importProgressAutoHideOpt == config.importProgressAutoHideOpt;
        }

        public int hashCode() {
            int i = (((this.publishRetryOpt ? 1231 : 1237) * 31) + this.maxResetProgressCount) * 31;
            String str = this.publishRetryNotice;
            return ((((i + (str == null ? 0 : str.hashCode())) * 31) + (this.importProgressOpt ? 1231 : 1237)) * 31) + (this.importProgressAutoHideOpt ? 1231 : 1237);
        }

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Config(publishRetryOpt=");
            sb.append(this.publishRetryOpt);
            sb.append(", maxResetProgressCount=");
            sb.append(this.maxResetProgressCount);
            sb.append(", publishRetryNotice=");
            sb.append(this.publishRetryNotice);
            sb.append(", importProgressOpt=");
            sb.append(this.importProgressOpt);
            sb.append(", importProgressAutoHideOpt=");
            sb.append(this.importProgressAutoHideOpt);
            sb.append(')');
            return StringBuilderCache.release(sb);
        }

        public final boolean getImportProgressAutoHideOpt() {
            return this.importProgressAutoHideOpt;
        }

        public final boolean getImportProgressOpt() {
            return this.importProgressOpt;
        }

        public final int getMaxResetProgressCount() {
            return this.maxResetProgressCount;
        }

        public final String getPublishRetryNotice() {
            return this.publishRetryNotice;
        }

        public final boolean getPublishRetryOpt() {
            return this.publishRetryOpt;
        }

        public Config() {
            this(false, 0, null, false, false);
        }

        public Config(boolean z, int i, String str, boolean z2, boolean z3) {
            this.publishRetryOpt = z;
            this.maxResetProgressCount = i;
            this.publishRetryNotice = str;
            this.importProgressOpt = z2;
            this.importProgressAutoHideOpt = z3;
        }
    }

    public static final Config LIZ() {
        return (Config) LIZIZ.getValue();
    }
}
