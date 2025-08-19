package com.ss.android.ugc.aweme.exit;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import com.xiaomi.camera.sdk.BuildConfig;

/* loaded from: classes49.dex */
public final class Summary {

    @SerializedName("act_name")
    public String act;

    @SerializedName("block_count")
    public long blockCount;

    @SerializedName("block_ratio")
    public float blockRatio;

    @SerializedName("boot_time")
    public long bootTime;

    @SerializedName("exit_des")
    public String exitDes;

    @SerializedName("exit_type")
    public int exitType;

    @SerializedName("frag_name")
    public String frag;

    @SerializedName("last_boot_time")
    public long lastBootTime;

    @SerializedName("last_use_time")
    public long lastUseTime;

    @SerializedName("last_wall_time")
    public long lastWallTime;

    @SerializedName("pid")
    public int pid;

    @SerializedName("sample_time")
    public long sampleTime;

    @SerializedName("stages")
    public Stage[] stages;

    @SerializedName("use_time")
    public long useTime;

    @SerializedName("wall_time")
    public long wallTime;

    public static String exitReasonStr(int i) {
        if (i == 110) {
            return "KILL_SIGNALED";
        }
        if (i == 130) {
            return "KILL_BY_SYSTEM";
        }
        if (i == 140) {
            return "KILL_UPGRADE";
        }
        if (i == 150) {
            return "KILL_EXIT_SELF";
        }
        switch (i) {
            case 120:
                return "KILL_ANR";
            case BuildConfig.VERSION_CODE /* 121 */:
                return "KILL_CRASH_JAVA";
            case 122:
                return "KILL_CRASH_NATIVE";
            default:
                switch (i) {
                    case BalanceExecutionNormalLow.ID /* 160 */:
                        return "KILL_USER_REQUESTED";
                    case 161:
                        return "KILL_FORCE_STOP";
                    case 162:
                        return "KILL_REMOVE_TASK";
                    default:
                        switch (i) {
                            case 210:
                                return "BACK_TIMEOUT";
                            case 211:
                                return "BACK_TIMEOUT_BACK";
                            case 212:
                                return "BACK_TIMEOUT_HOME";
                            case 213:
                                return "BACK_TIMEOUT_POWER";
                            default:
                                return "UNKNOWN";
                        }
                }
        }
    }

    public static final class Stage {

        @SerializedName("battery")
        public int battery;

        @SerializedName("block_count")
        public long blockCount;

        @SerializedName("block_gc_count")
        public long blockGcCount;

        @SerializedName("block_ratio_avg")
        public float blockRatioAvg;

        @SerializedName("java_mem_ratio")
        public float javaMemRatio;

        @SerializedName("temperature")
        public float temperature;

        @SerializedName("ts")
        public long ts;

        @SerializedName("type")
        public int type;

        @SerializedName("weak_net_count")
        public int weakNetCount;

        public void regulateBlock() {
            long j = this.blockCount;
            if (j <= 0) {
                this.blockRatioAvg = 0.0f;
            } else {
                this.blockRatioAvg /= j;
            }
        }

        public String toString() {
            return "[Stage]: " + this.type + " " + this.ts + " " + this.blockCount + " " + this.blockRatioAvg + " " + this.javaMemRatio + " " + this.blockGcCount + " " + this.weakNetCount + " " + this.temperature + " " + this.battery;
        }

        public void regulateNet(int i) {
            if (i < 5) {
                this.weakNetCount++;
            }
        }
    }

    public String toString() {
        return "[Summary]: " + this.exitType + " " + this.exitDes + " " + this.pid + " " + this.bootTime + " " + this.useTime + " " + this.wallTime + " " + this.sampleTime + " " + this.blockCount + " " + this.blockRatio + " " + this.act + " " + this.frag;
    }
}
