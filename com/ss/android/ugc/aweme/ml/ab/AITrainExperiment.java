package com.ss.android.ugc.aweme.ml.ab;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS338S0000000_40;

@ABKey("client_ai_train")
/* loaded from: classes36.dex */
public final class AITrainExperiment {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS338S0000000_40.get$arr$(641));

    public static final class AITrainModel {

        @SerializedName("check_performance_method")
        public int checkPerformanceMethod;

        @SerializedName("enabled")
        public boolean enabled;

        @SerializedName("time_window")
        public int timeWindow = 300;

        @SerializedName("train_interval")
        public long trainInterval = 1000;

        @SerializedName("debounce")
        public long debounce = 86400;

        @SerializedName("report_sample_rate")
        public float reportSampleRate = 0.1f;

        public final int getCheckPerformanceMethod() {
            return this.checkPerformanceMethod;
        }

        public final long getDebounce() {
            return this.debounce;
        }

        public final boolean getEnabled() {
            return this.enabled;
        }

        public final float getReportSampleRate() {
            return this.reportSampleRate;
        }

        public final int getTimeWindow() {
            return this.timeWindow;
        }

        public final long getTrainInterval() {
            return this.trainInterval;
        }

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("SmartOhrModel{enabled=");
            sb.append(this.enabled);
            sb.append(", timeWindow=");
            sb.append(this.timeWindow);
            sb.append(", trainInterval=");
            sb.append(this.trainInterval);
            sb.append(", reportSampleRate=");
            sb.append(this.reportSampleRate);
            sb.append('}');
            return StringBuilderCache.release(sb);
        }

        public final void setCheckPerformanceMethod(int i) {
            this.checkPerformanceMethod = i;
        }

        public final void setDebounce(long j) {
            this.debounce = j;
        }

        public final void setEnabled(boolean z) {
            this.enabled = z;
        }

        public final void setReportSampleRate(float f) {
            this.reportSampleRate = f;
        }

        public final void setTimeWindow(int i) {
            this.timeWindow = i;
        }

        public final void setTrainInterval(long j) {
            this.trainInterval = j;
        }
    }
}
