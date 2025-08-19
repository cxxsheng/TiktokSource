package com.ss.android.ugc.aweme.player.sdk.impl;

import X.InterfaceC20065613Wh;
import android.content.Context;
import android.os.Bundle;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.Surface;
import com.ss.android.ugc.aweme.player.sdk.api.IPlayer;
import com.ss.android.ugc.aweme.player.sdk.api.PlayerCommand;
import com.ss.android.ugc.playerkit.model.EffectInfo;
import com.ss.android.ugc.playerkit.model.PlayerConfig;

/* loaded from: classes50.dex */
public abstract class BasePlayer implements IPlayer {
    public final Context a;
    public final SparseIntArray b;
    public final SparseArray c;
    public final PlayerConfig d;

    @Override // com.ss.android.ugc.aweme.player.sdk.api.IPlayer
    public /* synthetic */ boolean LIZJ() {
        return IPlayer.CC.$default$isStopped(this);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.IPlayer
    public /* synthetic */ void LJIILL(EffectInfo effectInfo) {
        IPlayer.CC.$default$setEffect(this, effectInfo);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.IPlayer
    public /* synthetic */ void LJIJJLI(int i) {
        IPlayer.CC.$default$adjustPlayerKernelThreadPriority(this, i);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.IPlayer
    public final void LJJIFFI(int i, int i2) {
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.IPlayer
    public /* synthetic */ void LJJIIZ() {
        IPlayer.CC.$default$asyncInitDecoder(this, false);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.IPlayer
    public /* synthetic */ void LJJIJIIJI(boolean z) {
        IPlayer.CC.$default$configSkipStopWhenReleasing(this, z);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.IPlayer
    public /* synthetic */ boolean LJJIJIIJIL() {
        return IPlayer.CC.$default$isRenderPrepareEnabled(this);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.IPlayer
    public final /* synthetic */ boolean LJJIJIL() {
        return IPlayer.CC.$default$isNeedResetOnError(this);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.IPlayer
    public /* synthetic */ boolean LJJJI() {
        return IPlayer.CC.$default$checkHasRegisteredMdl(this);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.IPlayer
    public /* synthetic */ void LJJJJ() {
        IPlayer.CC.$default$tryToRegisterMdl(this);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.IPlayer
    public /* synthetic */ void LJJJLIIL(int i, int i2) {
        IPlayer.CC.$default$setLoopingStartEndTimeInMs(this, i, i2);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.IPlayer
    public /* synthetic */ void LJJJLL() {
        IPlayer.CC.$default$resetPrepareOnly(this);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.IPlayer
    public final /* synthetic */ void LJJLIIIJL(int i) {
        IPlayer.CC.$default$mayOpenOrCloseTextureRenderByVideoQuality(this, i);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.IPlayer
    public /* synthetic */ void configCropParams(boolean z, Bundle bundle) {
        IPlayer.CC.$default$configCropParams(this, z, bundle);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.IPlayer
    public /* synthetic */ void configGaussianParams(Bundle bundle) {
        IPlayer.CC.$default$configGaussianParams(this, bundle);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.IPlayer
    public /* synthetic */ void configLayoutParams(int i, Bundle bundle) {
        IPlayer.CC.$default$configLayoutParams(this, i, bundle);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.IPlayer, X.InterfaceC20049613Qd
    public /* synthetic */ Object execCommand(PlayerCommand playerCommand) {
        return IPlayer.CC.$default$execCommand(this, playerCommand);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.IPlayer
    public /* synthetic */ float getPlayerVolume() {
        return IPlayer.CC.$default$getPlayerVolume(this);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.IPlayer
    public /* synthetic */ Surface getSurface() {
        return IPlayer.CC.$default$getSurface(this);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.IPlayer
    public abstract /* synthetic */ IPlayer.VideoInfo getVideoInfo();

    @Override // com.ss.android.ugc.aweme.player.sdk.api.IPlayer
    public /* synthetic */ float getVolume() {
        return IPlayer.CC.$default$getVolume(this);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.IPlayer
    public /* synthetic */ int getWatchedDuration() {
        return IPlayer.CC.$default$getWatchedDuration(this);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.IPlayer
    public void init() {
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.IPlayer
    public /* synthetic */ boolean isLoading() {
        return IPlayer.CC.$default$isLoading(this);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.IPlayer
    public /* synthetic */ boolean isPaused() {
        return IPlayer.CC.$default$isPaused(this);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.IPlayer
    public /* synthetic */ void setAudioProcessorListener(InterfaceC20065613Wh interfaceC20065613Wh) {
        IPlayer.CC.$default$setAudioProcessorListener(this, interfaceC20065613Wh);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.IPlayer
    public /* synthetic */ void setEncodedKey(String str) {
        IPlayer.CC.$default$setEncodedKey(this, str);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.IPlayer
    public void setExternalLog(String str) {
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.IPlayer
    public /* synthetic */ void setRadioModeEnable(boolean z) {
        IPlayer.CC.$default$setRadioModeEnable(this, z);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.IPlayer
    public /* synthetic */ void sleep() {
        stop();
    }

    public BasePlayer(Context context, SparseIntArray sparseIntArray, SparseArray sparseArray, PlayerConfig playerConfig) {
        this.a = context;
        this.b = sparseIntArray == null ? new SparseIntArray() : sparseIntArray;
        this.c = sparseArray == null ? new SparseArray() : sparseArray;
        this.d = playerConfig;
    }
}
