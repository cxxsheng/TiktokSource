package com.bytedance.ies.ugc.aweme.photos.ab;

import X.C02TQ;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS331S0000000_33;

@ABKey("AWESmartPlayTimePreloadAB")
/* loaded from: classes28.dex */
public final class SlidesSmartPlayTimePreloadAB {

    @Group
    public static final Config LIZ = new Config(false, 2, 5, 10);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) AFLambdaS331S0000000_33.get$arr$(43));

    public static final class Config {

        @SerializedName("enable")
        public final boolean isEnable;

        @SerializedName("stay_time_long_preload_count")
        public final int stayTimeLongPreloadCount;

        @SerializedName("stay_time_normal_preload_count")
        public final int stayTimeNormalPreloadCount;

        @SerializedName("stay_time_short_preload_count")
        public final int stayTimeShortPreloadCount;

        private Object[] getObjects() {
            return new Object[]{Boolean.valueOf(this.isEnable), Integer.valueOf(this.stayTimeShortPreloadCount), Integer.valueOf(this.stayTimeNormalPreloadCount), Integer.valueOf(this.stayTimeLongPreloadCount)};
        }

        public final Config copy(boolean z, int i, int i2, int i3) {
            return new Config(z, i, i2, i3);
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

        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
        java.lang.NullPointerException
         */
        public void setGsonField(String str, Object obj) {
            switch (str.hashCode()) {
                case -1298848381:
                    if (str.equals("enable")) {
                        this.isEnable = C02TQ.LIZ(obj);
                        break;
                    }
                    break;
                case -439013494:
                    if (str.equals("stay_time_short_preload_count")) {
                        this.stayTimeShortPreloadCount = C02TQ.LIZLLL(obj);
                        break;
                    }
                    break;
                case -129510963:
                    if (str.equals("stay_time_normal_preload_count")) {
                        this.stayTimeNormalPreloadCount = C02TQ.LIZLLL(obj);
                        break;
                    }
                    break;
                case 246773154:
                    if (str.equals("stay_time_long_preload_count")) {
                        this.stayTimeLongPreloadCount = C02TQ.LIZLLL(obj);
                        break;
                    }
                    break;
            }
        }

        public String toString() {
            return CheckNpe.toStringFormat("SlidesSmartPlayTimePreloadAB$Config:%s,%s,%s,%s", getObjects());
        }

        public final int getStayTimeLongPreloadCount() {
            return this.stayTimeLongPreloadCount;
        }

        public final int getStayTimeNormalPreloadCount() {
            return this.stayTimeNormalPreloadCount;
        }

        public final int getStayTimeShortPreloadCount() {
            return this.stayTimeShortPreloadCount;
        }

        public final boolean isEnable() {
            return this.isEnable;
        }

        public Config() {
            this(false, 2, 5, 10);
        }

        public Config(boolean z, int i, int i2, int i3) {
            this.isEnable = z;
            this.stayTimeShortPreloadCount = i;
            this.stayTimeNormalPreloadCount = i2;
            this.stayTimeLongPreloadCount = i3;
        }
    }
}
