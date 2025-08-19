package com.ss.android.ugc.aweme.poi.dcard.poi.feedcard.experiment;

import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS321S0000000_23;

@SettingsKey("nearby_reaching_poi_msg_pull_setting")
/* loaded from: classes17.dex */
public final class MsgPullSetting {

    @Group(isDefault = true, value = "默认配置")
    public static final Config LIZ = new Config(100, 1, 2000);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS321S0000000_23.get$arr$(797));

    public static final class Config {

        @SerializedName("max_msg_count")
        public final int maxMsgCount;

        @SerializedName("max_validity_time")
        public final long maxValidityTime;

        @SerializedName("wait_push_time")
        public final long waitPushTime;

        private Object[] getObjects() {
            return new Object[]{Integer.valueOf(this.maxMsgCount), Long.valueOf(this.maxValidityTime), Long.valueOf(this.waitPushTime)};
        }

        public final Config copy(int i, long j, long j2) {
            return new Config(i, j, j2);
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
            return CheckNpe.toStringFormat("MsgPullSetting$Config:%s,%s,%s", getObjects());
        }

        public final int getMaxMsgCount() {
            return this.maxMsgCount;
        }

        public final long getMaxValidityTime() {
            return this.maxValidityTime;
        }

        public final long getWaitPushTime() {
            return this.waitPushTime;
        }

        public Config() {
            this(100, 1L, 2000L);
        }

        public Config(int i, long j, long j2) {
            this.maxMsgCount = i;
            this.maxValidityTime = j;
            this.waitPushTime = j2;
        }
    }
}
