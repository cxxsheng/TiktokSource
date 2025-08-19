package com.ss.android.ugc.aweme.bizmodule.fullfeed.feedCard.statistic;

import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS321S0000000_23;

@SettingsKey("nearby_card_exposure_record_config")
/* loaded from: classes17.dex */
public final class ConsumeRecordSetting {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS321S0000000_23.get$arr$(352));

    @Group(isDefault = true, value = "默认配置")
    public static final Config LIZIZ = new Config(24, 100);

    public static final class Config {

        @SerializedName("max_upload_count")
        public int maxUploadCount;

        @SerializedName("timeout_hour")
        public int timeoutHour;

        private Object[] getObjects() {
            return new Object[]{Integer.valueOf(this.timeoutHour), Integer.valueOf(this.maxUploadCount)};
        }

        public final Config copy(int i, int i2) {
            return new Config(i, i2);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof Config) {
                return CheckNpe.checkEqual(((Config) obj).getObjects(), getObjects());
            }
            return false;
        }

        public int hashCode() {
            return Objects.hash(getObjects());
        }

        public String toString() {
            return CheckNpe.toStringFormat("ConsumeRecordSetting$Config:%s,%s", getObjects());
        }

        public final int getMaxUploadCount() {
            return this.maxUploadCount;
        }

        public final int getTimeoutHour() {
            return this.timeoutHour;
        }

        public Config() {
            this(24, 100);
        }

        public final void setMaxUploadCount(int i) {
            this.maxUploadCount = i;
        }

        public final void setTimeoutHour(int i) {
            this.timeoutHour = i;
        }

        public Config(int i, int i2) {
            this.timeoutHour = i;
            this.maxUploadCount = i2;
        }
    }
}
