package com.bytedance.android.livesdkapi.roomplayer;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class VideoEffectInitConfigBuilder {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public String LIZLLL;
    public boolean LJ;
    public String LJFF;
    public String LJI;
    public PlayerEffectLogLevel LJII;
    public VideoEffectMessageListener LJIIIIZZ;
    public VideoEffectCallback LJIIIZ;
    public VideoEffectResourceFinder LJIIJ;

    public final VideoEffectInitConfig build() {
        return new VideoEffectInitConfig(this);
    }

    public final VideoEffectInitConfigBuilder callBack(VideoEffectCallback videoEffectCallback) {
        this.LJIIIZ = videoEffectCallback;
        return this;
    }

    public final VideoEffectInitConfigBuilder messageListener(VideoEffectMessageListener videoEffectMessageListener) {
        this.LJIIIIZZ = videoEffectMessageListener;
        return this;
    }

    public final VideoEffectInitConfigBuilder useGL30(boolean z) {
        this.LJ = z;
        return this;
    }

    public final VideoEffectInitConfigBuilder videoEffectResourceFinder(VideoEffectResourceFinder videoEffectResourceFinder) {
        this.LJIIJ = videoEffectResourceFinder;
        return this;
    }

    public final VideoEffectInitConfigBuilder deviceName(String deviceName) {
        Intrinsics.checkNotNullParameter(deviceName, "deviceName");
        this.LJFF = deviceName;
        return this;
    }

    public final VideoEffectInitConfigBuilder license(String license) {
        Intrinsics.checkNotNullParameter(license, "license");
        this.LIZLLL = license;
        return this;
    }

    public final VideoEffectInitConfigBuilder logKey(String logKey) {
        Intrinsics.checkNotNullParameter(logKey, "logKey");
        this.LJI = logKey;
        return this;
    }

    public final VideoEffectInitConfigBuilder logLevel(PlayerEffectLogLevel level) {
        Intrinsics.checkNotNullParameter(level, "level");
        this.LJII = level;
        return this;
    }

    public VideoEffectInitConfigBuilder(String platformConfig, String cachePath, String abConfig) {
        Intrinsics.checkNotNullParameter(platformConfig, "platformConfig");
        Intrinsics.checkNotNullParameter(cachePath, "cachePath");
        Intrinsics.checkNotNullParameter(abConfig, "abConfig");
        this.LIZ = platformConfig;
        this.LIZIZ = cachePath;
        this.LIZJ = abConfig;
        this.LIZLLL = "live";
        this.LJ = true;
        this.LJFF = "";
        this.LJI = "live_player_sdk";
        this.LJII = PlayerEffectLogLevel.LevelDebug;
    }
}
