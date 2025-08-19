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

@ABKey("AWESmartScrollSpeedPreloadAB")
/* loaded from: classes28.dex */
public final class SlidesSmartScrollSpeedPreloadAB {

    @Group
    public static final Config LIZ = new Config(false, 6, 2, 5, 3, 4, 4);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) AFLambdaS331S0000000_33.get$arr$(44));

    public static final class Config {

        @SerializedName("fast_horizontal_preload_count")
        public final int fastHorizontalPreloadCount;

        @SerializedName("fast_vertical_preload_count")
        public final int fastVerticalPreloadCount;

        @SerializedName("enable")
        public final boolean isEnable;

        @SerializedName("normal_horizontal_preload_count")
        public final int normalHorizontalPreloadCount;

        @SerializedName("normal_vertical_preload_count")
        public final int normalVerticalPreloadCount;

        @SerializedName("slow_horizontal_preload_count")
        public final int slowHorizontalPreloadCount;

        @SerializedName("slow_vertical_preload_count")
        public final int slowVerticalPreloadCount;

        private Object[] getObjects() {
            return new Object[]{Boolean.valueOf(this.isEnable), Integer.valueOf(this.fastVerticalPreloadCount), Integer.valueOf(this.fastHorizontalPreloadCount), Integer.valueOf(this.normalVerticalPreloadCount), Integer.valueOf(this.normalHorizontalPreloadCount), Integer.valueOf(this.slowVerticalPreloadCount), Integer.valueOf(this.slowHorizontalPreloadCount)};
        }

        public final Config copy(boolean z, int i, int i2, int i3, int i4, int i5, int i6) {
            return new Config(z, i, i2, i3, i4, i5, i6);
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
                case -2068379245:
                    if (str.equals("fast_vertical_preload_count")) {
                        this.fastVerticalPreloadCount = C02TQ.LIZLLL(obj);
                        break;
                    }
                    break;
                case -1302700330:
                    if (str.equals("normal_horizontal_preload_count")) {
                        this.normalHorizontalPreloadCount = C02TQ.LIZLLL(obj);
                        break;
                    }
                    break;
                case -1298848381:
                    if (str.equals("enable")) {
                        this.isEnable = C02TQ.LIZ(obj);
                        break;
                    }
                    break;
                case -625327364:
                    if (str.equals("slow_horizontal_preload_count")) {
                        this.slowHorizontalPreloadCount = C02TQ.LIZLLL(obj);
                        break;
                    }
                    break;
                case 1214816513:
                    if (str.equals("fast_horizontal_preload_count")) {
                        this.fastHorizontalPreloadCount = C02TQ.LIZLLL(obj);
                        break;
                    }
                    break;
                case 1245198504:
                    if (str.equals("normal_vertical_preload_count")) {
                        this.normalVerticalPreloadCount = C02TQ.LIZLLL(obj);
                        break;
                    }
                    break;
                case 1701768782:
                    if (str.equals("slow_vertical_preload_count")) {
                        this.slowVerticalPreloadCount = C02TQ.LIZLLL(obj);
                        break;
                    }
                    break;
            }
        }

        public String toString() {
            return CheckNpe.toStringFormat("SlidesSmartScrollSpeedPreloadAB$Config:%s,%s,%s,%s,%s,%s,%s", getObjects());
        }

        public final int getFastHorizontalPreloadCount() {
            return this.fastHorizontalPreloadCount;
        }

        public final int getFastVerticalPreloadCount() {
            return this.fastVerticalPreloadCount;
        }

        public final int getNormalHorizontalPreloadCount() {
            return this.normalHorizontalPreloadCount;
        }

        public final int getNormalVerticalPreloadCount() {
            return this.normalVerticalPreloadCount;
        }

        public final int getSlowHorizontalPreloadCount() {
            return this.slowHorizontalPreloadCount;
        }

        public final int getSlowVerticalPreloadCount() {
            return this.slowVerticalPreloadCount;
        }

        public final boolean isEnable() {
            return this.isEnable;
        }

        public Config() {
            this(false, 6, 2, 5, 3, 4, 4);
        }

        public Config(boolean z, int i, int i2, int i3, int i4, int i5, int i6) {
            this.isEnable = z;
            this.fastVerticalPreloadCount = i;
            this.fastHorizontalPreloadCount = i2;
            this.normalVerticalPreloadCount = i3;
            this.normalHorizontalPreloadCount = i4;
            this.slowVerticalPreloadCount = i5;
            this.slowHorizontalPreloadCount = i6;
        }
    }

    public static Config LIZ() {
        return (Config) LIZIZ.getValue();
    }
}
