package com.ss.android.ugc.aweme.simkit.config;

import X.C13UB;
import X.C13ZS;
import X.InterfaceC20047513Pi;
import X.InterfaceC20097413dZ;
import X.InterfaceC20099513du;
import android.content.Context;
import com.ss.android.ugc.aweme.player.sdk.v3.PlaySessionConfig;
import com.ss.android.ugc.aweme.video.config.ISimPlayerConfig;
import com.ss.android.ugc.playerkit.model.PlayerConfig;
import com.ss.android.ugc.playerkit.simapicommon.model.SimVideo;
import com.ss.android.ugc.playerkit.simapicommon.model.SimVideoUrlModel;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes36.dex */
public final class SimPlayerConfigWrapper extends SimPlayerConfig {
    public static final /* synthetic */ int LIZIZ = 0;
    public final ISimPlayerConfig LIZ;

    @Override // com.ss.android.ugc.aweme.video.config.ISimPlayerConfig
    public final void downloadFile(String str, String str2, String str3, String str4) {
        this.LIZ.downloadFile(str, str2, str3, str4);
    }

    @Override // com.ss.android.ugc.aweme.video.config.ISimPlayerConfig
    public final int getAverageSpeedInKBps() {
        return this.LIZ.getAverageSpeedInKBps();
    }

    @Override // com.ss.android.ugc.aweme.video.config.ISimPlayerConfig
    public final PlaySessionConfig getISimPlayerPlaySessionConfig(boolean z) {
        return this.LIZ.getISimPlayerPlaySessionConfig(z);
    }

    @Override // com.ss.android.ugc.aweme.video.config.ISimPlayerConfig
    public final PlayerConfig getPlayerConfig(PlayerConfig.Type type, boolean z, boolean z2) {
        return this.LIZ.getPlayerConfig(type, z, z2);
    }

    @Override // com.ss.android.ugc.aweme.video.config.ISimPlayerConfig
    public final SimVideoUrlModel getVideoPlayAddr(C13ZS c13zs, PlayerConfig.Type type) {
        return this.LIZ.getVideoPlayAddr(c13zs, type);
    }

    @Override // com.ss.android.ugc.aweme.video.config.ISimPlayerConfig
    public final SimVideoUrlModel getVideoPlayAddr(SimVideo simVideo, PlayerConfig.Type type) {
        return this.LIZ.getVideoPlayAddr(simVideo, type);
    }

    @Override // com.ss.android.ugc.aweme.video.config.ISimPlayerConfig
    public final boolean isCache(SimVideoUrlModel simVideoUrlModel) {
        return this.LIZ.isCache(simVideoUrlModel);
    }

    @Override // com.ss.android.ugc.aweme.video.config.ISimPlayerConfig
    public final boolean isCookieSharedUrl(Context context, String str) {
        return this.LIZ.isCookieSharedUrl(context, str);
    }

    @Override // com.ss.android.ugc.aweme.video.config.ISimPlayerConfig
    public final boolean isHttpsVideoUrlModel(SimVideoUrlModel simVideoUrlModel) {
        return this.LIZ.isHttpsVideoUrlModel(simVideoUrlModel);
    }

    @Override // com.ss.android.ugc.aweme.video.config.ISimPlayerConfig
    public final boolean isPluginApplied() {
        return this.LIZ.isPluginApplied();
    }

    @Override // com.ss.android.ugc.aweme.video.config.ISimPlayerConfig
    public final void recordMiscLog(Context context, String str, JSONObject jSONObject) {
        this.LIZ.recordMiscLog(context, str, jSONObject);
    }

    @Override // com.ss.android.ugc.aweme.video.config.ISimPlayerConfig
    public final boolean shouldPlayInBytevc1(C13ZS c13zs, PlayerConfig.Type type) {
        return this.LIZ.shouldPlayInBytevc1(c13zs, type);
    }

    @Override // com.ss.android.ugc.aweme.video.config.ISimPlayerConfig
    public final boolean shouldPlayInBytevc1(SimVideo simVideo, PlayerConfig.Type type) {
        return this.LIZ.shouldPlayInBytevc1(simVideo, type);
    }

    @Override // com.ss.android.ugc.aweme.simkit.config.SimPlayerConfig
    public final InterfaceC20047513Pi doCreateVideoUrlProcessor() {
        return this.LIZ.createVideoUrlProcessor();
    }

    @Override // com.ss.android.ugc.aweme.simkit.config.SimPlayerConfig
    public final C13UB doGetGlobalPlayListener() {
        return this.LIZ.getGlobalPlayListener();
    }

    @Override // com.ss.android.ugc.aweme.simkit.config.SimPlayerConfig, com.ss.android.ugc.aweme.video.config.ISimPlayerConfig
    public final boolean enableByteVc1FailCheckCountPolicy() {
        return this.LIZ.enableByteVc1FailCheckCountPolicy();
    }

    @Override // com.ss.android.ugc.aweme.simkit.config.SimPlayerConfig, com.ss.android.ugc.aweme.video.config.ISimPlayerConfig
    public final boolean enableForceUseH264CheckPolicy() {
        return this.LIZ.enableForceUseH264CheckPolicy();
    }

    @Override // com.ss.android.ugc.aweme.simkit.config.SimPlayerConfig, com.ss.android.ugc.aweme.video.config.ISimPlayerConfig
    public final boolean enableForceUseH264Global() {
        return this.LIZ.enableForceUseH264Global();
    }

    @Override // com.ss.android.ugc.aweme.simkit.config.SimPlayerConfig, com.ss.android.ugc.aweme.video.config.ISimPlayerConfig
    public final int getBitrateQuality() {
        return this.LIZ.getBitrateQuality();
    }

    @Override // com.ss.android.ugc.aweme.simkit.config.SimPlayerConfig, com.ss.android.ugc.aweme.video.config.ISimPlayerConfig
    public final int getPlayerType() {
        return this.LIZ.getPlayerType();
    }

    @Override // com.ss.android.ugc.aweme.simkit.config.SimPlayerConfig, com.ss.android.ugc.aweme.video.config.ISimPlayerConfig
    public final int getTTPlayerPlan() {
        return this.LIZ.getTTPlayerPlan();
    }

    @Override // com.ss.android.ugc.aweme.simkit.config.SimPlayerConfig, com.ss.android.ugc.aweme.video.config.ISimPlayerConfig
    public final boolean ignoreExoReleaseState() {
        return this.LIZ.ignoreExoReleaseState();
    }

    @Override // com.ss.android.ugc.aweme.simkit.config.SimPlayerConfig, com.ss.android.ugc.aweme.video.config.ISimPlayerConfig
    public final boolean isPlayerPreferchCaption() {
        return this.LIZ.isPlayerPreferchCaption();
    }

    @Override // com.ss.android.ugc.aweme.simkit.config.SimPlayerConfig, com.ss.android.ugc.aweme.video.config.ISimPlayerConfig
    public final boolean isUseLastNetworkSpeed() {
        return this.LIZ.isUseLastNetworkSpeed();
    }

    @Override // com.ss.android.ugc.aweme.simkit.config.SimPlayerConfig, com.ss.android.ugc.aweme.video.config.ISimPlayerConfig
    public final boolean perfEventEnabled() {
        return this.LIZ.perfEventEnabled();
    }

    @Override // com.ss.android.ugc.aweme.simkit.config.SimPlayerConfig, com.ss.android.ugc.aweme.video.config.ISimPlayerConfig
    public final InterfaceC20099513du surfaceOptimizer() {
        return this.LIZ.surfaceOptimizer();
    }

    @Override // com.ss.android.ugc.aweme.simkit.config.SimPlayerConfig, com.ss.android.ugc.aweme.video.config.ISimPlayerConfig
    public final InterfaceC20097413dZ getPreRenderConfig() {
        InterfaceC20097413dZ preRenderConfig = this.LIZ.getPreRenderConfig();
        Intrinsics.checkNotNullExpressionValue(preRenderConfig, "getPreRenderConfig(...)");
        return preRenderConfig;
    }

    public SimPlayerConfigWrapper(ISimPlayerConfig iSimPlayerConfig) {
        this.LIZ = iSimPlayerConfig;
    }

    @Override // com.ss.android.ugc.aweme.simkit.config.SimPlayerConfig, com.ss.android.ugc.aweme.video.config.ISimPlayerConfig
    public final boolean disableSleepResume(String str) {
        return this.LIZ.disableSleepResume(str);
    }

    @Override // com.ss.android.ugc.aweme.simkit.config.SimPlayerConfig, com.ss.android.ugc.aweme.video.config.ISimPlayerConfig
    public final boolean enableFileIoOpt(String str) {
        return this.LIZ.enableFileIoOpt(str);
    }

    @Override // com.ss.android.ugc.aweme.simkit.config.SimPlayerConfig, com.ss.android.ugc.aweme.video.config.ISimPlayerConfig
    public final String getThumbCacheDir(Context context) {
        return this.LIZ.getThumbCacheDir(context);
    }

    @Override // com.ss.android.ugc.aweme.simkit.config.SimPlayerConfig, com.ss.android.ugc.aweme.video.config.ISimPlayerConfig
    public final boolean isCacheAboveOrComplete(SimVideoUrlModel simVideoUrlModel, int i) {
        return this.LIZ.isCacheAboveOrComplete(simVideoUrlModel, i);
    }

    @Override // com.ss.android.ugc.aweme.simkit.config.SimPlayerConfig, com.ss.android.ugc.aweme.video.config.ISimPlayerConfig
    public final void onRecordFirstFrameTime(String str, long j, String str2, boolean z, int i) {
        this.LIZ.onRecordFirstFrameTime(str, j, str2, z, i);
    }

    @Override // com.ss.android.ugc.aweme.simkit.config.SimPlayerConfig, com.ss.android.ugc.aweme.video.config.ISimPlayerConfig
    public final void onRecordPrepareTime(String str, long j, String str2, boolean z, boolean z2) {
        this.LIZ.onRecordPrepareTime(str, j, str2, z, z2);
    }

    @Override // com.ss.android.ugc.aweme.simkit.config.SimPlayerConfig, com.ss.android.ugc.aweme.video.config.ISimPlayerConfig
    public final void onRecordFirstFrameTime(String str, long j, String str2, boolean z, boolean z2) {
        this.LIZ.onRecordFirstFrameTime(str, j, str2, z, z2);
    }

    @Override // com.ss.android.ugc.aweme.simkit.config.SimPlayerConfig, com.ss.android.ugc.aweme.video.config.ISimPlayerConfig
    public final void onRecordPrepareTime(String str, long j, String str2, boolean z, int i) {
        this.LIZ.onRecordPrepareTime(str, j, str2, z, i);
    }
}
