package com.ss.android.ugc.nimbleworker.core;

import com.ss.android.ugc.nimbleworker.NimbleConfig;
import com.ss.android.ugc.nimbleworker.scheduler.config.IntervalSchedulerConfig;

/* loaded from: classes21.dex */
public final class EnvSchedulerConfig implements NimbleConfig.EnvConfig {
    public final NimbleConfig.EnvConfig config;
    public volatile IntervalSchedulerConfig high0Config;
    public volatile IntervalSchedulerConfig high1Config;
    public volatile boolean initHigh0;
    public volatile boolean initHigh1;
    public volatile boolean initNormalDefault;
    public volatile boolean initNormalLow;
    public volatile IntervalSchedulerConfig normalDefaultConfig;
    public volatile IntervalSchedulerConfig normalLowConfig;

    @Override // com.ss.android.ugc.nimbleworker.NimbleConfig.EnvConfig
    public IntervalSchedulerConfig getHigh0Config() {
        if (!this.initHigh0) {
            synchronized (this) {
                if (!this.initHigh0) {
                    NimbleConfig.EnvConfig envConfig = this.config;
                    if (envConfig != null) {
                        this.high0Config = envConfig.getHigh0Config();
                    }
                    this.initHigh0 = true;
                }
            }
        }
        return this.high0Config;
    }

    @Override // com.ss.android.ugc.nimbleworker.NimbleConfig.EnvConfig
    public IntervalSchedulerConfig getHigh1Config() {
        if (!this.initHigh1) {
            synchronized (this) {
                if (!this.initHigh1) {
                    NimbleConfig.EnvConfig envConfig = this.config;
                    if (envConfig != null) {
                        this.high1Config = envConfig.getHigh1Config();
                    }
                    this.initHigh1 = true;
                }
            }
        }
        return this.high1Config;
    }

    @Override // com.ss.android.ugc.nimbleworker.NimbleConfig.EnvConfig
    public IntervalSchedulerConfig getNormalDefaultConfig() {
        if (!this.initNormalDefault) {
            synchronized (this) {
                if (!this.initNormalDefault) {
                    NimbleConfig.EnvConfig envConfig = this.config;
                    if (envConfig != null) {
                        this.normalDefaultConfig = envConfig.getNormalDefaultConfig();
                    }
                    this.initNormalDefault = true;
                }
            }
        }
        return this.normalDefaultConfig;
    }

    @Override // com.ss.android.ugc.nimbleworker.NimbleConfig.EnvConfig
    public IntervalSchedulerConfig getNormalLowConfig() {
        if (!this.initNormalLow) {
            synchronized (this) {
                if (!this.initNormalLow) {
                    NimbleConfig.EnvConfig envConfig = this.config;
                    if (envConfig != null) {
                        this.normalLowConfig = envConfig.getNormalLowConfig();
                    }
                    this.initNormalLow = true;
                }
            }
        }
        return this.normalLowConfig;
    }

    public EnvSchedulerConfig(NimbleConfig.EnvConfig envConfig) {
        this.config = envConfig;
    }
}
