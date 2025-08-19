package com.ss.android.ugc.aweme.experiment;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;
import kotlin.jvm.internal.Intrinsics;

@ABKey("sub_process_opt_v1")
/* loaded from: classes13.dex */
public final class SubProcessOptAB {

    @Group(english = "close", isDefault = true, value = "关闭")
    public static final Config[] LIZ = new Config[0];
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(LivePhotoEditExperiments.DEFAULT));

    public static final class Config {

        @SerializedName("delay")
        public long delay;

        @SerializedName("name")
        public String name;

        @SerializedName("timeout")
        public long timeout;

        public final Config copy(String str, long j, long j2) {
            return new Config(str, j, j2);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Config)) {
                return false;
            }
            Config config = (Config) obj;
            return Intrinsics.areEqual(this.name, config.name) && this.delay == config.delay && this.timeout == config.timeout;
        }

        public int hashCode() {
            String str = this.name;
            int iHashCode = str == null ? 0 : str.hashCode();
            long j = this.delay;
            int i = ((iHashCode * 31) + ((int) (j ^ (j >>> 32)))) * 31;
            long j2 = this.timeout;
            return i + ((int) (j2 ^ (j2 >>> 32)));
        }

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Config(name=");
            sb.append(this.name);
            sb.append(", delay=");
            sb.append(this.delay);
            sb.append(", timeout=");
            sb.append(this.timeout);
            sb.append(')');
            return StringBuilderCache.release(sb);
        }

        public final long getDelay() {
            return this.delay;
        }

        public final String getName() {
            return this.name;
        }

        public final long getTimeout() {
            return this.timeout;
        }

        public Config() {
            this("", 0L, 0L);
        }

        public final void setDelay(long j) {
            this.delay = j;
        }

        public final void setName(String str) {
            this.name = str;
        }

        public final void setTimeout(long j) {
            this.timeout = j;
        }

        public Config(String str, long j, long j2) {
            this.name = str;
            this.delay = j;
            this.timeout = j2;
        }
    }
}
