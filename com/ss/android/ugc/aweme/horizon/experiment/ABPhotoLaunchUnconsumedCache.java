package com.ss.android.ugc.aweme.horizon.experiment;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;

@ABKey("ABPhotoLaunchUnconsumedCache")
/* loaded from: classes21.dex */
public final class ABPhotoLaunchUnconsumedCache {

    @Group("默认独立磁盘缓存")
    public static final Config LIZ = new Config(false, 1, 1);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(943));

    public static final class Config {

        @SerializedName("count")
        public final int count;

        @SerializedName("enable")
        public final boolean enable;

        @SerializedName("max_size")
        public final int maxSize;

        private Object[] getObjects() {
            return new Object[]{Boolean.valueOf(this.enable), Integer.valueOf(this.maxSize), Integer.valueOf(this.count)};
        }

        public final Config copy(boolean z, int i, int i2) {
            return new Config(z, i, i2);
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
            return CheckNpe.toStringFormat("ABPhotoLaunchUnconsumedCache$Config:%s,%s,%s", getObjects());
        }

        public final int getCount() {
            return this.count;
        }

        public final boolean getEnable() {
            return this.enable;
        }

        public final int getMaxSize() {
            return this.maxSize;
        }

        public Config() {
            this(false, 1, 1);
        }

        public Config(boolean z, int i, int i2) {
            this.enable = z;
            this.maxSize = i;
            this.count = i2;
        }
    }

    public static Config LIZ() {
        return (Config) LIZIZ.getValue();
    }
}
