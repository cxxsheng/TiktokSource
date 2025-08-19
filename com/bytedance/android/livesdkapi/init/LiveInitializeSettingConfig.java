package com.bytedance.android.livesdkapi.init;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes47.dex */
public final class LiveInitializeSettingConfig {
    public static final /* synthetic */ int LJIIJ = 0;

    @SerializedName("live_register_service_opt")
    public boolean LIZ;

    @SerializedName("handle_schema_opt")
    public boolean LIZIZ;

    @SerializedName("schedule_thread_pool_size")
    public int LIZJ = 1;

    @SerializedName("schedule_io_thread_pool_size")
    public int LIZLLL = 5;

    @SerializedName("sdk_launch_task_opt")
    public boolean LJ;

    @SerializedName("ai_init_opt")
    public boolean LJFF;

    @SerializedName("feature_init_opt")
    public boolean LJI;

    @SerializedName("strategy_optimizer_opt")
    public boolean LJII;

    @SerializedName("pre_init_live_opt_v2")
    public boolean LJIIIIZZ;

    @SerializedName("res_util_get_opt")
    public boolean LJIIIZ;

    public final boolean LIZ() {
        return this.LJIIIIZZ;
    }

    public final boolean LIZIZ() {
        return this.LJIIIZ;
    }

    public final boolean getAiInitOpt() {
        return this.LJFF;
    }

    public final boolean getFeatureInitOpt() {
        return this.LJI;
    }

    public final boolean getHandleSchemaOpt() {
        return this.LIZIZ;
    }

    public final int getIoThreadPoolSize() {
        return this.LIZLLL;
    }

    public final boolean getLiveRegisterServiceOpt() {
        return this.LIZ;
    }

    public final boolean getSdkLaunchTaskOpt() {
        return this.LJ;
    }

    public final boolean getStrategyOptimizerOpt() {
        return this.LJII;
    }

    public final int getThreadPoolSize() {
        return this.LIZJ;
    }
}
