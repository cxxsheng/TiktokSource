package com.ss.android.ugc.aweme.ad_xplayer_impl.experiment;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes35.dex */
public final class AdPushParamsExperiment {
    public static final Data LIZ = new Data(180000, 180000, 900000, 1800000);

    public static final class Data {
        public long first_interval;
        public long first_time_point;
        public long second_interval;
        public long second_time_point;

        private Object[] getObjects() {
            return new Object[]{Long.valueOf(this.first_interval), Long.valueOf(this.second_interval), Long.valueOf(this.first_time_point), Long.valueOf(this.second_time_point)};
        }

        public final Data copy(long j, long j2, long j3, long j4) {
            return new Data(j, j2, j3, j4);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof Data) {
                return CheckNpe.checkEqual(((Data) obj).getObjects(), getObjects());
            }
            return false;
        }

        public int hashCode() {
            return Objects.hash(getObjects());
        }

        public String toString() {
            return CheckNpe.toStringFormat("AdPushParamsExperiment$Data:%s,%s,%s,%s", getObjects());
        }

        public final long getFirst_interval() {
            return this.first_interval;
        }

        public final long getFirst_time_point() {
            return this.first_time_point;
        }

        public final long getSecond_interval() {
            return this.second_interval;
        }

        public final long getSecond_time_point() {
            return this.second_time_point;
        }

        public Data() {
            this(180000L, 180000L, 900000L, 1800000L);
        }

        public final void setFirst_interval(long j) {
            this.first_interval = j;
        }

        public final void setFirst_time_point(long j) {
            this.first_time_point = j;
        }

        public final void setSecond_interval(long j) {
            this.second_interval = j;
        }

        public final void setSecond_time_point(long j) {
            this.second_time_point = j;
        }

        public Data(long j, long j2, long j3, long j4) {
            this.first_interval = j;
            this.second_interval = j2;
            this.first_time_point = j3;
            this.second_time_point = j4;
        }
    }
}
