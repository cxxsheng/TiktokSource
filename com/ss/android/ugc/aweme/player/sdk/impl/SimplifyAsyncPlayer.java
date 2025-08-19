package com.ss.android.ugc.aweme.player.sdk.impl;

import X.C13YV;
import X.C20058513To;
import X.C20073113Ze;
import X.C20086713bq;
import X.C20092013ch;
import X.C20110113fc;
import X.C20110613fh;
import X.HandlerC20073013Zd;
import X.InterfaceC20065613Wh;
import X.InterfaceC20093713cy;
import X.InterfaceC20097713dc;
import X.InterfaceC20099213dr;
import X.InterfaceC20110413ff;
import Y.ARunnableS0S0300200_40;
import android.os.Bundle;
import android.os.Looper;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Pair;
import android.view.Surface;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.player.sdk.PlayerLog;
import com.ss.android.ugc.aweme.player.sdk.api.ILogObtainListener;
import com.ss.android.ugc.aweme.player.sdk.api.INorPrepareEventTimeListener;
import com.ss.android.ugc.aweme.player.sdk.api.IPlayInfoCallback;
import com.ss.android.ugc.aweme.player.sdk.api.IPlayer;
import com.ss.android.ugc.aweme.player.sdk.api.IPrePrepareEventTimeListener;
import com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer;
import com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener;
import com.ss.android.ugc.aweme.player.sdk.api.PlayerCommand;
import com.ss.android.ugc.aweme.player.sdk.model.IResolution;
import com.ss.android.ugc.aweme.player.sdk.model.ManualResolution;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.playerkit.api.IEventListener;
import com.ss.android.ugc.playerkit.exp.PlayerSettingCenter;
import com.ss.android.ugc.playerkit.model.EffectInfo;
import com.ss.android.ugc.playerkit.model.PlayerConfig;
import com.ss.android.ugc.playerkit.model.PlayerEvent;
import com.ss.android.ugc.playerkit.model.PrepareData;

/* loaded from: classes36.dex */
public class SimplifyAsyncPlayer implements ISimplifyPlayer {
    public final ISimplifyPlayer a;
    public OnUIPlayListener b;
    public InterfaceC20110413ff c;
    public HandlerC20073013Zd d;
    public final C20073113Ze e;
    public final TransmitHandler f;
    public String g;
    public boolean h;

    @Override // com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer
    public final /* synthetic */ int LJ(String str) {
        return ISimplifyPlayer.CC.$default$getPreRenderState(this, str);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer
    public final /* synthetic */ IPlayer.VideoInfo LJIIIIZZ(String str) {
        return getVideoInfo();
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer
    public final /* synthetic */ float LJIIIZ(int i, String str) {
        return LJJI(i);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer
    public final /* synthetic */ int[] LJIIL() {
        return ISimplifyPlayer.CC.$default$getSurfaceWH(this);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer
    public final /* synthetic */ boolean LJIILIIL(String str) {
        return LIZLLL();
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer
    public final /* synthetic */ PrepareData LJIIZILJ() {
        return ISimplifyPlayer.CC.$default$getInnerCurrentPrepareData(this);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer
    public final /* synthetic */ void LJIJJLI(int i) {
        ISimplifyPlayer.CC.$default$adjustPlayerKernelThreadPriority(this, i);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer
    public final /* synthetic */ PrepareData LJJII() {
        return ISimplifyPlayer.CC.$default$getInnerMidrollPrepareData(this);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer
    public final /* synthetic */ void LJJIIZ(int i, String str) {
        LJIJJLI(i);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer
    public final /* synthetic */ void LJJIIZI(boolean z) {
        ISimplifyPlayer.CC.$default$setIsReleasing(this, true);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer
    public final /* synthetic */ void LJJIJ(String str) {
        ISimplifyPlayer.CC.$default$postResumeMessage(this, str);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer
    public final /* synthetic */ void LJJIJIIJI() {
        ISimplifyPlayer.CC.$default$initDecoder(this);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer
    public final /* synthetic */ void LJJIJIIJIL(PrepareData prepareData) {
        ISimplifyPlayer.CC.$default$nextPrepare(this, prepareData);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer
    public final /* synthetic */ float LJJIJIL(float f) {
        ISimplifyPlayer.CC.$default$getSinglePlayerProgress(this, f);
        return f;
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer
    public final /* synthetic */ void LJJIJL() {
        ISimplifyPlayer.CC.$default$updatePlayProgress(this);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer
    public final /* synthetic */ void LJJIJLIJ(Surface surface) {
        ISimplifyPlayer.CC.$default$setMidRollSurfaceDirectly(this, surface);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer
    public final /* synthetic */ void LJJIL(PrepareData prepareData) {
        ISimplifyPlayer.CC.$default$prepareMidRollAd(this, prepareData);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer
    public final /* synthetic */ boolean LJJJI(float f) {
        return ISimplifyPlayer.CC.$default$isMidrollAdPlayerHit(this, f);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer
    public final /* synthetic */ boolean LJJJJ() {
        return ISimplifyPlayer.CC.$default$isMidRollPlayerMode(this);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer
    public final /* synthetic */ void LJJJJIZL(C20110613fh c20110613fh) {
        ISimplifyPlayer.CC.$default$preCreateAheadSession(this, c20110613fh);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer
    public final /* synthetic */ void LJJJJJ(InterfaceC20099213dr interfaceC20099213dr) {
        ISimplifyPlayer.CC.$default$setPrepareTimeInfoCallback(this, interfaceC20099213dr);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer
    public final /* synthetic */ String LJJJJJL(String str) {
        return LJJIII();
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer
    public final /* synthetic */ void clearMidRollAd() {
        ISimplifyPlayer.CC.$default$clearMidRollAd(this);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer
    public final /* synthetic */ long getCurrentPosition(String str) {
        return getCurrentPosition();
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer
    public final /* synthetic */ long getDuration(String str) {
        return getDuration();
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer
    public final /* synthetic */ float getPlayerVolume() {
        return getVolume();
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer
    public final /* synthetic */ void playAdWithInitialStart(int i) {
        ISimplifyPlayer.CC.$default$playAdWithInitialStart(this, i);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer
    public final /* synthetic */ void resetAcceleratePlaySession() {
        ISimplifyPlayer.CC.$default$resetAcceleratePlaySession(this);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer
    public final /* synthetic */ void setAdOnUIPlayListener(OnUIPlayListener onUIPlayListener) {
        ISimplifyPlayer.CC.$default$setAdOnUIPlayListener(this, onUIPlayListener);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer
    public final /* synthetic */ void setMidRollSurface(Surface surface) {
        ISimplifyPlayer.CC.$default$setMidRollSurface(this, surface);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer
    public final /* synthetic */ void setOnSurfaceSwitchListener(InterfaceC20097713dc interfaceC20097713dc) {
        ISimplifyPlayer.CC.$default$setOnSurfaceSwitchListener(this, interfaceC20097713dc);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer
    public final /* synthetic */ void sleep() {
        stop();
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer
    public final /* synthetic */ void startSamplePlayProgress() {
        LIZIZ(300);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer
    public final void LJJJJI() {
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer
    public final OnUIPlayListener getOnUIPlayListener() {
        return this.b;
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer
    public final IResolution[] LIZ() {
        return this.a.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer
    public final boolean LIZJ() {
        return this.a.LIZJ();
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer
    public final boolean LIZLLL() {
        return this.a.LIZLLL();
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer
    public final ManualResolution LJI() {
        return this.a.LJI();
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer
    public final ManualResolution[] LJII() {
        return this.a.LJII();
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer
    public final int LJIILJJIL() {
        return this.a.LJIILJJIL();
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer
    public final boolean LJIILLIIL() {
        return this.a.LJIILLIIL();
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer
    public final void LJIJI() {
        this.a.LJIJI();
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer
    public final String LJJIII() {
        return this.a.LJJIII();
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer
    public final IResolution getCurrentResolution() {
        return this.a.getCurrentResolution();
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer
    public final int getOption() {
        return this.a.getOption();
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer
    public final PlayerConfig.Type getPlayerType() {
        return this.a.getPlayerType();
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer
    public final int getState() {
        return this.a.getState();
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer
    public final float getVolume() {
        return this.a.getVolume();
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer
    public final int getWatchedDuration() {
        return this.a.getWatchedDuration();
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer
    public final boolean isLoading() {
        return this.a.isLoading();
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer
    public final boolean isMute() {
        return this.a.isMute();
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer
    public final boolean isPaused() {
        return this.a.isPaused();
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer
    public final boolean isPlaying() {
        return this.a.isPlaying();
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer
    public final IPlayer.VideoMediaMeta LJFF() {
        ISimplifyPlayer iSimplifyPlayer = this.a;
        if (iSimplifyPlayer != null) {
            return iSimplifyPlayer.LJFF();
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer
    public final long getCurrentPosition() {
        return this.a.getCurrentPosition();
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer
    public final long getDuration() {
        return this.a.getDuration();
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer
    public final String getVersion() {
        ISimplifyPlayer iSimplifyPlayer = this.a;
        if (iSimplifyPlayer != null) {
            return iSimplifyPlayer.getVersion();
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer
    public final IPlayer.VideoInfo getVideoInfo() {
        ISimplifyPlayer iSimplifyPlayer = this.a;
        if (iSimplifyPlayer != null) {
            return iSimplifyPlayer.getVideoInfo();
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer
    public final void init() {
        HandlerC20073013Zd handlerC20073013Zd = this.d;
        if (handlerC20073013Zd != null) {
            handlerC20073013Zd.sendEmptyMessage(16);
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer
    public final void stopSamplePlayProgress() {
        HandlerC20073013Zd handlerC20073013Zd = this.d;
        if (handlerC20073013Zd != null) {
            QmiHandler.removeMessages2(handlerC20073013Zd, 12);
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer
    public final void resume() {
        if (PlayerLog.LIZ) {
            PlayerLog.LIZIZ("SimplifyAsyncPlayer", "resume()");
        }
        HandlerC20073013Zd handlerC20073013Zd = this.d;
        if (handlerC20073013Zd != null) {
            handlerC20073013Zd.obtainMessage(4).sendToTarget();
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer
    public final void LJJ() {
        if (PlayerLog.LIZ) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("render()");
            sb.append(this.g);
            PlayerLog.LIZIZ("SimplifyAsyncPlayer", StringBuilderCache.release(sb));
        }
        HandlerC20073013Zd handlerC20073013Zd = this.d;
        if (handlerC20073013Zd != null) {
            handlerC20073013Zd.sendEmptyMessage(8);
        }
    }

    public final void LJJIIJZLJL() {
        Looper looperLIZIZ;
        try {
            this.c = C20110113fc.LIZ().LIZIZ("play_thread");
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pl.sd.im.sim34", "inplth", "java/lang/Exception", ProfileManager.VERSION);
            this.c = null;
        }
        C20092013ch c20092013ch = new C20092013ch(this);
        InterfaceC20110413ff interfaceC20110413ff = this.c;
        if (interfaceC20110413ff == null) {
            looperLIZIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper();
        } else {
            looperLIZIZ = interfaceC20110413ff.LIZIZ();
        }
        HandlerC20073013Zd handlerC20073013Zd = new HandlerC20073013Zd(this, c20092013ch, looperLIZIZ, this.a);
        QmiHandler.setName2(handlerC20073013Zd, "SimplifyAsyncPlayer_initPlayThread_mPlayHandler");
        this.d = handlerC20073013Zd;
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer
    public final void pause() {
        if (PlayerLog.LIZ) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("pause()");
            sb.append(this.g);
            PlayerLog.LIZIZ("SimplifyAsyncPlayer", StringBuilderCache.release(sb));
        }
        HandlerC20073013Zd handlerC20073013Zd = this.d;
        if (handlerC20073013Zd != null) {
            handlerC20073013Zd.sendEmptyMessage(5);
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer
    public final void release() {
        if (PlayerLog.LIZ) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("release()");
            sb.append(this.g);
            PlayerLog.LIZIZ("SimplifyAsyncPlayer", StringBuilderCache.release(sb));
        }
        HandlerC20073013Zd handlerC20073013Zd = this.d;
        if (handlerC20073013Zd != null) {
            QmiHandler.removeCallbacksAndMessages2(handlerC20073013Zd, null);
            this.d.sendEmptyMessage(7);
            this.d.sendEmptyMessage(10);
            this.h = true;
            this.d = null;
        }
        this.g = null;
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer
    public final void releaseCurrentPlayerManually() {
        if (PlayerLog.LIZ) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("releaseLastPlayerManualy()");
            sb.append(this.g);
            PlayerLog.LIZIZ("SimplifyAsyncPlayer", StringBuilderCache.release(sb));
        }
        this.a.releaseCurrentPlayerManually();
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer
    public final void start() {
        if (PlayerLog.LIZ) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("start()");
            sb.append(this.g);
            PlayerLog.LIZIZ("SimplifyAsyncPlayer", StringBuilderCache.release(sb));
        }
        HandlerC20073013Zd handlerC20073013Zd = this.d;
        if (handlerC20073013Zd != null) {
            handlerC20073013Zd.sendEmptyMessage(3);
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer
    public final void stop() {
        if (PlayerLog.LIZ) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("stop()");
            sb.append(this.g);
            PlayerLog.LIZIZ("SimplifyAsyncPlayer", StringBuilderCache.release(sb));
        }
        HandlerC20073013Zd handlerC20073013Zd = this.d;
        if (handlerC20073013Zd != null) {
            handlerC20073013Zd.sendEmptyMessage(6);
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer
    public final void LJIIJJI(IPrePrepareEventTimeListener iPrePrepareEventTimeListener) {
        this.a.LJIIJJI(iPrePrepareEventTimeListener);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer
    public final void LJIJ(INorPrepareEventTimeListener iNorPrepareEventTimeListener) {
        this.a.LJIJ(iNorPrepareEventTimeListener);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer
    public final void LJIJJ(IEventListener iEventListener) {
        this.a.LJIJJ(iEventListener);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer
    public final float LJJI(int i) {
        return this.a.LJJI(i);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer
    public final void LJJIZ(ILogObtainListener iLogObtainListener) {
        this.a.LJJIZ(iLogObtainListener);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer
    public final void LJJJIL(IPlayInfoCallback iPlayInfoCallback) {
        this.a.LJJJIL(iPlayInfoCallback);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer
    public final void configGaussianParams(Bundle bundle) {
        ISimplifyPlayer iSimplifyPlayer = this.a;
        if (iSimplifyPlayer != null) {
            iSimplifyPlayer.configGaussianParams(bundle);
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer
    public final void configManualResolution(ManualResolution manualResolution) {
        this.a.configManualResolution(manualResolution);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer
    public final void configResolution(IResolution iResolution) {
        this.a.configResolution(iResolution);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer
    public final void setAudioProcessorListener(InterfaceC20065613Wh interfaceC20065613Wh) {
        ISimplifyPlayer iSimplifyPlayer = this.a;
        if (iSimplifyPlayer != null) {
            iSimplifyPlayer.setAudioProcessorListener(interfaceC20065613Wh);
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer
    public final void setExternalLog(String str) {
        this.a.setExternalLog(str);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer
    public final void setLoop(boolean z) {
        this.a.setLoop(z);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer
    public final void setOnUIPlayListener(OnUIPlayListener onUIPlayListener) {
        this.b = onUIPlayListener;
        this.a.setOnUIPlayListener(onUIPlayListener);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer
    public final void setPlaySpeed(float f) {
        this.a.setPlaySpeed(f);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer
    public final void setRadioModeEnable(boolean z) {
        this.a.setRadioModeEnable(z);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer
    public final void LIZIZ(int i) {
        HandlerC20073013Zd handlerC20073013Zd = this.d;
        if (handlerC20073013Zd != null) {
            if (i > 0) {
                handlerC20073013Zd.s = i;
            }
            this.d.sendEmptyMessage(12);
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer
    public final void LJIILL(EffectInfo effectInfo) {
        HandlerC20073013Zd handlerC20073013Zd = this.d;
        if (handlerC20073013Zd != null) {
            handlerC20073013Zd.obtainMessage(17, effectInfo).sendToTarget();
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer
    public final <T> T execCommand(PlayerCommand<T> playerCommand) {
        return (T) this.a.execCommand(playerCommand);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer
    public final boolean LJIL(OnUIPlayListener onUIPlayListener) {
        OnUIPlayListener onUIPlayListener2 = this.b;
        if (onUIPlayListener2 != null && onUIPlayListener2.getWrapperedListener() != null && this.b.getWrapperedListener().equals(onUIPlayListener)) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer
    public final void seekTo(float f) {
        HandlerC20073013Zd handlerC20073013Zd = this.d;
        if (handlerC20073013Zd != null) {
            handlerC20073013Zd.obtainMessage(11, Float.valueOf(f)).sendToTarget();
        }
    }

    public SimplifyAsyncPlayer(ISimplifyPlayer iSimplifyPlayer) {
        InterfaceC20093713cy.L2.getClass();
        this.e = C20073113Ze.a;
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "SimplifyAsyncPlayer_<init>_uiHandler");
        this.f = transmitHandler;
        this.a = iSimplifyPlayer;
        LJJIIJZLJL();
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer
    public final void LJIIJ(Surface surface) {
        if (PlayerLog.LIZ) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("setSurfaceDirectly(), surface = ");
            sb.append(surface);
            sb.append(", mSimplifyPlayer = ");
            sb.append(this.a);
            sb.append(", ");
            sb.append(this.g);
            PlayerLog.LIZIZ("SimplifyAsyncPlayer", StringBuilderCache.release(sb));
        }
        this.a.LJIIJ(surface);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer
    public final void resume(String str) {
        if (PlayerLog.LIZ) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("resume()");
            sb.append(this.g);
            PlayerLog.LIZIZ("SimplifyAsyncPlayer", StringBuilderCache.release(sb));
        }
        HandlerC20073013Zd handlerC20073013Zd = this.d;
        if (handlerC20073013Zd != null) {
            handlerC20073013Zd.obtainMessage(4, str).sendToTarget();
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer
    public final void setSurface(Surface surface) {
        if (PlayerLog.LIZ) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("setSurface(), surface = ");
            sb.append(surface);
            sb.append(", mSimplifyPlayer = ");
            sb.append(this.a);
            sb.append(", ");
            sb.append(this.g);
            PlayerLog.LIZIZ("SimplifyAsyncPlayer", StringBuilderCache.release(sb));
        }
        this.a.setSurface(surface);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer
    public final void prepare(PrepareData prepareData) {
        String str;
        if (PlayerLog.LIZ) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("prepare()");
            if (prepareData != null) {
                str = prepareData.LJI;
            } else {
                str = "null";
            }
            sb.append(str);
            PlayerLog.LIZIZ("SimplifyAsyncPlayer", StringBuilderCache.release(sb));
        }
        if (prepareData == null) {
            return;
        }
        if (PlayerSettingCenter.INSTANCE.getFixCrossTalkStrategy() == 2) {
            StackTraceElement[] stackTrace = ThreadMethodProxy.currentThread().getStackTrace();
            if (stackTrace.length > 0) {
                StringBuilder sb2 = new StringBuilder();
                for (StackTraceElement stackTraceElement : stackTrace) {
                    sb2.append(stackTraceElement.toString());
                    sb2.append("\n");
                }
                prepareData.LJZI = sb2.toString();
            }
        }
        if (this.h) {
            PlayerLog.LIZLLL("SimplifyAsyncPlayer", "mIsLastPlayThreadQuiting when prepare");
            return;
        }
        prepareData.LJLJJI = 1;
        this.g = prepareData.LJI;
        long jCurrentTimeMillis = System.currentTimeMillis();
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (prepareData.LJJIIJ) {
            C13YV.LIZ(C20058513To.LIZIZ(prepareData.LJI, prepareData, "prepare"));
            if (this.b != null) {
                PlayerEvent playerEvent = new PlayerEvent(prepareData.LJI);
                playerEvent.LJII = isMute();
                this.e.LIZJ(new C20086713bq(prepareData.LJI, new ARunnableS0S0300200_40(this, prepareData, playerEvent, jCurrentTimeMillis, jElapsedRealtime, 1)));
            }
        }
        if (prepareData.LJJIII) {
            if (this.d == null) {
                LJJIIJZLJL();
            }
            this.d.obtainMessage(1, prepareData).sendToTarget();
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer
    public final boolean LJJIIJ(String str, String str2) {
        return TextUtils.equals(str, this.g);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer
    public final void configCropParams(boolean z, Bundle bundle) {
        ISimplifyPlayer iSimplifyPlayer = this.a;
        if (iSimplifyPlayer != null) {
            iSimplifyPlayer.configCropParams(z, bundle);
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer
    public final void configLayoutParams(int i, Bundle bundle) {
        ISimplifyPlayer iSimplifyPlayer = this.a;
        if (iSimplifyPlayer != null) {
            iSimplifyPlayer.configLayoutParams(i, bundle);
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer
    public final <T> T execCommand(String str, PlayerCommand<T> playerCommand) {
        return (T) this.a.execCommand(str, playerCommand);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer
    public final void LJJIFFI(int i, int i2) {
        HandlerC20073013Zd handlerC20073013Zd = this.d;
        if (handlerC20073013Zd != null) {
            handlerC20073013Zd.obtainMessage(13, new Pair(Integer.valueOf(i), Integer.valueOf(i2))).sendToTarget();
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer
    public final void setVolume(float f, float f2) {
        HandlerC20073013Zd handlerC20073013Zd = this.d;
        if (handlerC20073013Zd != null) {
            handlerC20073013Zd.obtainMessage(9, new Pair(Float.valueOf(f), Float.valueOf(f2))).sendToTarget();
        }
    }
}
