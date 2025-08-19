package com.ss.android.ugc.aweme.image.experiment;

import X.C02TQ;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS335S0000000_37;

@ABKey("AWEHangoutHistoryImageCacheConfig")
/* loaded from: classes32.dex */
public final class ABHangoutHistoryCustomCache {

    @Group("默认独立磁盘缓存")
    public static final Config LIZ = new Config(true, 1);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS335S0000000_37.get$arr$(546));

    public static final class Config {

        @SerializedName("enable")
        public final boolean enable;

        @SerializedName("max_size")
        public final int maxSize;

        private Object[] getObjects() {
            return new Object[]{Boolean.valueOf(this.enable), Integer.valueOf(this.maxSize)};
        }

        public final Config copy(boolean z, int i) {
            return new Config(z, i);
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

        public Class getGsonSetClass() {
            return Config.class;
        }

        public int hashCode() {
            return Objects.hash(getObjects());
        }

        public void setGsonField(String str, Object obj) {
            int iHashCode = str.hashCode();
            if (iHashCode == -1298848381) {
                if (str.equals("enable")) {
                    this.enable = C02TQ.LIZ(obj);
                }
            } else if (iHashCode == 408072700 && str.equals("max_size")) {
                this.maxSize = C02TQ.LIZLLL(obj);
            }
        }

        public String toString() {
            return CheckNpe.toStringFormat("ABHangoutHistoryCustomCache$Config:%s,%s", getObjects());
        }

        public final boolean getEnable() {
            return this.enable;
        }

        public final int getMaxSize() {
            return this.maxSize;
        }

        public Config() {
            this(true, 1);
        }

        public Config(boolean z, int i) {
            this.enable = z;
            this.maxSize = i;
        }
    }

    public static Config LIZ() {
        return (Config) LIZIZ.getValue();
    }
}
