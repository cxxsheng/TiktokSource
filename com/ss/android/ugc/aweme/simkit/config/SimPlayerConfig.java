package com.ss.android.ugc.aweme.simkit.config;

import X.C13O2;
import X.C13UB;
import X.C20092213cj;
import X.InterfaceC20047513Pi;
import X.InterfaceC20051613Qx;
import X.InterfaceC20097413dZ;
import X.InterfaceC20099513du;
import android.content.Context;
import com.ss.android.ugc.aweme.video.config.ISimPlayerConfig;
import com.ss.android.ugc.playerkit.simapicommon.model.SimVideoUrlModel;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public abstract class SimPlayerConfig implements ISimPlayerConfig {
    @Override // com.ss.android.ugc.aweme.video.config.ISimPlayerConfig
    public /* synthetic */ boolean disableSleepResume(String str) {
        return ISimPlayerConfig.CC.$default$disableSleepResume(this, str);
    }

    public InterfaceC20047513Pi doCreateVideoUrlProcessor() {
        return null;
    }

    public C13UB doGetGlobalPlayListener() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.video.config.ISimPlayerConfig
    public /* synthetic */ boolean enableByteVc1FailCheckCountPolicy() {
        return ISimPlayerConfig.CC.$default$enableByteVc1FailCheckCountPolicy(this);
    }

    @Override // com.ss.android.ugc.aweme.video.config.ISimPlayerConfig
    public /* synthetic */ boolean enableFileIoOpt(String str) {
        return ISimPlayerConfig.CC.$default$enableFileIoOpt(this, str);
    }

    @Override // com.ss.android.ugc.aweme.video.config.ISimPlayerConfig
    public /* synthetic */ boolean enableForceUseH264CheckPolicy() {
        return ISimPlayerConfig.CC.$default$enableForceUseH264CheckPolicy(this);
    }

    @Override // com.ss.android.ugc.aweme.video.config.ISimPlayerConfig
    public /* synthetic */ boolean enableForceUseH264Global() {
        return ISimPlayerConfig.CC.$default$enableForceUseH264Global(this);
    }

    @Override // com.ss.android.ugc.aweme.video.config.ISimPlayerConfig
    public /* synthetic */ InterfaceC20051613Qx getBindCpuCore() {
        return InterfaceC20051613Qx.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.video.config.ISimPlayerConfig
    public /* synthetic */ int getBitrateQuality() {
        return ISimPlayerConfig.CC.$default$getBitrateQuality(this);
    }

    @Override // com.ss.android.ugc.aweme.video.config.ISimPlayerConfig
    public /* synthetic */ int getPlayerType() {
        return ISimPlayerConfig.CC.$default$getPlayerType(this);
    }

    @Override // com.ss.android.ugc.aweme.video.config.ISimPlayerConfig
    public /* synthetic */ InterfaceC20097413dZ getPreRenderConfig() {
        return ISimPlayerConfig.CC.$default$getPreRenderConfig(this);
    }

    @Override // com.ss.android.ugc.aweme.video.config.ISimPlayerConfig
    public /* synthetic */ int getTTPlayerPlan() {
        return ISimPlayerConfig.CC.$default$getTTPlayerPlan(this);
    }

    @Override // com.ss.android.ugc.aweme.video.config.ISimPlayerConfig
    public /* synthetic */ String getThumbCacheDir(Context context) {
        return ISimPlayerConfig.CC.$default$getThumbCacheDir(this, context);
    }

    @Override // com.ss.android.ugc.aweme.video.config.ISimPlayerConfig
    public /* synthetic */ boolean ignoreExoReleaseState() {
        return ISimPlayerConfig.CC.$default$ignoreExoReleaseState(this);
    }

    @Override // com.ss.android.ugc.aweme.video.config.ISimPlayerConfig
    public /* synthetic */ boolean isCacheAboveOrComplete(SimVideoUrlModel simVideoUrlModel, int i) {
        return ISimPlayerConfig.CC.$default$isCacheAboveOrComplete(this, simVideoUrlModel, i);
    }

    @Override // com.ss.android.ugc.aweme.video.config.ISimPlayerConfig
    public /* synthetic */ boolean isPlayerPreferchCaption() {
        return ISimPlayerConfig.CC.$default$isPlayerPreferchCaption(this);
    }

    @Override // com.ss.android.ugc.aweme.video.config.ISimPlayerConfig
    public /* synthetic */ boolean isUseLastNetworkSpeed() {
        return ISimPlayerConfig.CC.$default$isUseLastNetworkSpeed(this);
    }

    @Override // com.ss.android.ugc.aweme.video.config.ISimPlayerConfig
    public /* synthetic */ void onRecordFirstFrameTime(String str, long j, String str2, boolean z, int i) {
        ISimPlayerConfig.CC.$default$onRecordFirstFrameTime(this, str, j, str2, z, i);
    }

    @Override // com.ss.android.ugc.aweme.video.config.ISimPlayerConfig
    public /* synthetic */ void onRecordFirstFrameTime(String str, long j, String str2, boolean z, boolean z2) {
        ISimPlayerConfig.CC.$default$onRecordFirstFrameTime(this, str, j, str2, z, z2);
    }

    @Override // com.ss.android.ugc.aweme.video.config.ISimPlayerConfig
    public /* synthetic */ void onRecordPrepareTime(String str, long j, String str2, boolean z, int i) {
        ISimPlayerConfig.CC.$default$onRecordPrepareTime(this, str, j, str2, z, i);
    }

    @Override // com.ss.android.ugc.aweme.video.config.ISimPlayerConfig
    public /* synthetic */ void onRecordPrepareTime(String str, long j, String str2, boolean z, boolean z2) {
        ISimPlayerConfig.CC.$default$onRecordPrepareTime(this, str, j, str2, z, z2);
    }

    @Override // com.ss.android.ugc.aweme.video.config.ISimPlayerConfig
    public /* synthetic */ boolean perfEventEnabled() {
        return ISimPlayerConfig.CC.$default$perfEventEnabled(this);
    }

    @Override // com.ss.android.ugc.aweme.video.config.ISimPlayerConfig
    public final /* synthetic */ boolean perfEventEnabledInPlayRequest() {
        return ISimPlayerConfig.CC.$default$perfEventEnabledInPlayRequest(this);
    }

    @Override // com.ss.android.ugc.aweme.video.config.ISimPlayerConfig
    public /* synthetic */ InterfaceC20099513du surfaceOptimizer() {
        return ISimPlayerConfig.CC.$default$surfaceOptimizer(this);
    }

    @Override // com.ss.android.ugc.aweme.video.config.ISimPlayerConfig
    public final InterfaceC20047513Pi createVideoUrlProcessor() {
        InterfaceC20047513Pi interfaceC20047513PiDoCreateVideoUrlProcessor = doCreateVideoUrlProcessor();
        if (interfaceC20047513PiDoCreateVideoUrlProcessor == null) {
            return new C13O2();
        }
        return interfaceC20047513PiDoCreateVideoUrlProcessor;
    }

    @Override // com.ss.android.ugc.aweme.video.config.ISimPlayerConfig
    public final C13UB getGlobalPlayListener() {
        C13UB c13ubDoGetGlobalPlayListener = doGetGlobalPlayListener();
        if (c13ubDoGetGlobalPlayListener == null) {
            C20092213cj c20092213cj = C20092213cj.b;
            Intrinsics.checkNotNullExpressionValue(c20092213cj, "get(...)");
            return c20092213cj;
        }
        return c13ubDoGetGlobalPlayListener;
    }
}
