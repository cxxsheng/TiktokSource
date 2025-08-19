package com.ss.android.ugc.aweme.simkit.config.player;

import X.C13UB;
import X.C13ZS;
import X.C20059413Tx;
import X.InterfaceC20047513Pi;
import X.InterfaceC20051613Qx;
import X.InterfaceC20097413dZ;
import X.InterfaceC20099513du;
import android.content.Context;
import android.util.SparseIntArray;
import com.ss.android.ugc.aweme.player.sdk.v3.PlaySessionConfig;
import com.ss.android.ugc.aweme.simkit.config.builder.PlayerType;
import com.ss.android.ugc.aweme.video.config.ISimPlayerConfig;
import com.ss.android.ugc.playerkit.PlayerKitUtils;
import com.ss.android.ugc.playerkit.model.PlayerConfig;
import com.ss.android.ugc.playerkit.simapicommon.model.SimVideo;
import com.ss.android.ugc.playerkit.simapicommon.model.SimVideoUrlModel;
import org.json.JSONObject;

/* loaded from: classes36.dex */
public class DefaultSimPlayerConfig implements ISimPlayerConfig {
    public final PlayerType LIZ;

    @Override // com.ss.android.ugc.aweme.video.config.ISimPlayerConfig
    public final InterfaceC20047513Pi createVideoUrlProcessor() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.video.config.ISimPlayerConfig
    public final /* synthetic */ boolean disableSleepResume(String str) {
        return ISimPlayerConfig.CC.$default$disableSleepResume(this, str);
    }

    @Override // com.ss.android.ugc.aweme.video.config.ISimPlayerConfig
    public final void downloadFile(String str, String str2, String str3, String str4) {
    }

    @Override // com.ss.android.ugc.aweme.video.config.ISimPlayerConfig
    public final /* synthetic */ boolean enableByteVc1FailCheckCountPolicy() {
        return ISimPlayerConfig.CC.$default$enableByteVc1FailCheckCountPolicy(this);
    }

    @Override // com.ss.android.ugc.aweme.video.config.ISimPlayerConfig
    public final /* synthetic */ boolean enableFileIoOpt(String str) {
        return ISimPlayerConfig.CC.$default$enableFileIoOpt(this, str);
    }

    @Override // com.ss.android.ugc.aweme.video.config.ISimPlayerConfig
    public final /* synthetic */ boolean enableForceUseH264CheckPolicy() {
        return ISimPlayerConfig.CC.$default$enableForceUseH264CheckPolicy(this);
    }

    @Override // com.ss.android.ugc.aweme.video.config.ISimPlayerConfig
    public final /* synthetic */ boolean enableForceUseH264Global() {
        return ISimPlayerConfig.CC.$default$enableForceUseH264Global(this);
    }

    @Override // com.ss.android.ugc.aweme.video.config.ISimPlayerConfig
    public final int getAverageSpeedInKBps() {
        return 0;
    }

    @Override // com.ss.android.ugc.aweme.video.config.ISimPlayerConfig
    public final /* synthetic */ InterfaceC20051613Qx getBindCpuCore() {
        return InterfaceC20051613Qx.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.video.config.ISimPlayerConfig
    public final /* synthetic */ int getBitrateQuality() {
        return ISimPlayerConfig.CC.$default$getBitrateQuality(this);
    }

    @Override // com.ss.android.ugc.aweme.video.config.ISimPlayerConfig
    public final /* synthetic */ C13UB getGlobalPlayListener() {
        return ISimPlayerConfig.CC.$default$getGlobalPlayListener(this);
    }

    @Override // com.ss.android.ugc.aweme.video.config.ISimPlayerConfig
    public final /* synthetic */ InterfaceC20097413dZ getPreRenderConfig() {
        return ISimPlayerConfig.CC.$default$getPreRenderConfig(this);
    }

    @Override // com.ss.android.ugc.aweme.video.config.ISimPlayerConfig
    public final /* synthetic */ int getTTPlayerPlan() {
        return ISimPlayerConfig.CC.$default$getTTPlayerPlan(this);
    }

    @Override // com.ss.android.ugc.aweme.video.config.ISimPlayerConfig
    public final /* synthetic */ String getThumbCacheDir(Context context) {
        return ISimPlayerConfig.CC.$default$getThumbCacheDir(this, context);
    }

    @Override // com.ss.android.ugc.aweme.video.config.ISimPlayerConfig
    public final /* synthetic */ boolean ignoreExoReleaseState() {
        return ISimPlayerConfig.CC.$default$ignoreExoReleaseState(this);
    }

    @Override // com.ss.android.ugc.aweme.video.config.ISimPlayerConfig
    public final boolean isCache(SimVideoUrlModel simVideoUrlModel) {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.video.config.ISimPlayerConfig
    public final /* synthetic */ boolean isCacheAboveOrComplete(SimVideoUrlModel simVideoUrlModel, int i) {
        return ISimPlayerConfig.CC.$default$isCacheAboveOrComplete(this, simVideoUrlModel, i);
    }

    @Override // com.ss.android.ugc.aweme.video.config.ISimPlayerConfig
    public final boolean isCookieSharedUrl(Context context, String str) {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.video.config.ISimPlayerConfig
    public final boolean isHttpsVideoUrlModel(SimVideoUrlModel simVideoUrlModel) {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.video.config.ISimPlayerConfig
    public final boolean isPlayerPreferchCaption() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.video.config.ISimPlayerConfig
    public final boolean isPluginApplied() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.video.config.ISimPlayerConfig
    public final /* synthetic */ boolean isUseLastNetworkSpeed() {
        return ISimPlayerConfig.CC.$default$isUseLastNetworkSpeed(this);
    }

    @Override // com.ss.android.ugc.aweme.video.config.ISimPlayerConfig
    public final void onRecordFirstFrameTime(String str, long j, String str2, boolean z, int i) {
    }

    @Override // com.ss.android.ugc.aweme.video.config.ISimPlayerConfig
    public final /* synthetic */ void onRecordFirstFrameTime(String str, long j, String str2, boolean z, boolean z2) {
        ISimPlayerConfig.CC.$default$onRecordFirstFrameTime(this, str, j, str2, z, z2);
    }

    @Override // com.ss.android.ugc.aweme.video.config.ISimPlayerConfig
    public final void onRecordPrepareTime(String str, long j, String str2, boolean z, int i) {
    }

    @Override // com.ss.android.ugc.aweme.video.config.ISimPlayerConfig
    public final /* synthetic */ void onRecordPrepareTime(String str, long j, String str2, boolean z, boolean z2) {
        ISimPlayerConfig.CC.$default$onRecordPrepareTime(this, str, j, str2, z, z2);
    }

    @Override // com.ss.android.ugc.aweme.video.config.ISimPlayerConfig
    public final /* synthetic */ boolean perfEventEnabled() {
        return ISimPlayerConfig.CC.$default$perfEventEnabled(this);
    }

    @Override // com.ss.android.ugc.aweme.video.config.ISimPlayerConfig
    public final /* synthetic */ boolean perfEventEnabledInPlayRequest() {
        return ISimPlayerConfig.CC.$default$perfEventEnabledInPlayRequest(this);
    }

    @Override // com.ss.android.ugc.aweme.video.config.ISimPlayerConfig
    public void recordMiscLog(Context context, String str, JSONObject jSONObject) {
    }

    @Override // com.ss.android.ugc.aweme.video.config.ISimPlayerConfig
    public final /* synthetic */ InterfaceC20099513du surfaceOptimizer() {
        return ISimPlayerConfig.CC.$default$surfaceOptimizer(this);
    }

    public DefaultSimPlayerConfig() {
    }

    @Override // com.ss.android.ugc.aweme.video.config.ISimPlayerConfig
    public final int getPlayerType() {
        if (this.LIZ == PlayerType.ExoPlayer) {
            return 1;
        }
        return 0;
    }

    public DefaultSimPlayerConfig(PlayerType playerType) {
        this.LIZ = playerType;
    }

    @Override // com.ss.android.ugc.aweme.video.config.ISimPlayerConfig
    public final PlaySessionConfig getISimPlayerPlaySessionConfig(boolean z) {
        return new PlaySessionConfig();
    }

    @Override // com.ss.android.ugc.aweme.video.config.ISimPlayerConfig
    public final SimVideoUrlModel getVideoPlayAddr(C13ZS c13zs, PlayerConfig.Type type) {
        if (c13zs != null) {
            if (shouldPlayInBytevc1(c13zs, type)) {
                return c13zs.LIZLLL();
            }
            return c13zs.LJ();
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.video.config.ISimPlayerConfig
    public final boolean shouldPlayInBytevc1(SimVideo simVideo, PlayerConfig.Type type) {
        if (PlayerKitUtils.LIZIZ(simVideo.getPlayAddrBytevc1()) && PlayerKitUtils.LIZ(type)) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.video.config.ISimPlayerConfig
    public final SimVideoUrlModel getVideoPlayAddr(SimVideo simVideo, PlayerConfig.Type type) {
        if (simVideo != null) {
            if (shouldPlayInBytevc1(simVideo, type)) {
                return simVideo.getPlayAddrBytevc1();
            }
            return simVideo.getPlayAddrH264();
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.video.config.ISimPlayerConfig
    public final boolean shouldPlayInBytevc1(C13ZS c13zs, PlayerConfig.Type type) {
        if (PlayerKitUtils.LIZIZ(c13zs.LIZLLL()) && PlayerKitUtils.LIZ(type)) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.video.config.ISimPlayerConfig
    public final PlayerConfig getPlayerConfig(PlayerConfig.Type type, boolean z, boolean z2) {
        int i;
        PlayerConfig playerConfig = new PlayerConfig();
        SparseIntArray sparseIntArray = new SparseIntArray();
        if (this.LIZ == PlayerType.ExoPlayer) {
            i = 0;
        } else {
            i = 1;
        }
        sparseIntArray.put(15, i);
        sparseIntArray.put(3, 1000);
        playerConfig.LJFF = sparseIntArray;
        playerConfig.LIZIZ = type;
        playerConfig.LIZ = C20059413Tx.LIZ;
        return playerConfig;
    }
}
