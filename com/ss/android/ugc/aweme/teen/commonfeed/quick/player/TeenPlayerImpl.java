package com.ss.android.ugc.aweme.teen.commonfeed.quick.player;

import X.C1399070mP0;
import X.InterfaceC1308480k2t;
import android.view.Surface;
import com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener;
import com.ss.android.ugc.aweme.player.sdk.model.IResolution;
import com.ss.android.ugc.aweme.player.sdk.model.ManualResolution;
import com.ss.android.ugc.aweme.simkit.api.IPlayListener;
import com.ss.android.ugc.aweme.teen.launch.util.TeenLaunchTaskUtils;
import com.ss.android.ugc.aweme.video.PlayRequest;
import com.ss.android.ugc.aweme.video.simplayer.ISimPlayer;
import com.ss.android.ugc.playerkit.model.BarrageMaskData;
import com.ss.android.ugc.playerkit.model.MediaError;
import com.ss.android.ugc.playerkit.model.PlayerEvent;
import com.ss.android.ugc.playerkit.model.PlayerFirstFrameEvent;
import io.reactivex.Observable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.Callable;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS326S0000000_28;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes22.dex */
public final class TeenPlayerImpl implements InterfaceC1308480k2t, OnUIPlayListener {
    public String a;
    public final Lazy b;
    public final ISimPlayer c;
    public IPlayListener d;
    public OnUIPlayListener e;
    public final ArrayList<OnUIPlayListener> f;

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ OnUIPlayListener getWrapperedListener() {
        return OnUIPlayListener.CC.$default$getWrapperedListener(this);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onBufferedTimeMs(String str, long j) {
        OnUIPlayListener.CC.$default$onBufferedTimeMs(this, str, j);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onBuffering(String str, boolean z, PlayerEvent playerEvent) {
        OnUIPlayListener.CC.$default$onBuffering(this, str, z, playerEvent);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onBuffering(boolean z) {
        OnUIPlayListener.CC.$default$onBuffering(this, z);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onCompleteLoaded(String str, boolean z) {
        OnUIPlayListener.CC.$default$onCompleteLoaded(this, str, z);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onDecoderBuffering(String str, boolean z) {
        OnUIPlayListener.CC.$default$onDecoderBuffering(this, str, z);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onDecoderBuffering(boolean z) {
        OnUIPlayListener.CC.$default$onDecoderBuffering(this, z);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onFrameAboutToBeRendered(int i, long j, long j2, Map map) {
        OnUIPlayListener.CC.$default$onFrameAboutToBeRendered(this, i, j, j2, map);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onManualResolutionChanged(String str, ManualResolution manualResolution, int i) {
        OnUIPlayListener.CC.$default$onManualResolutionChanged(this, str, manualResolution, i);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onMaskInfoCallback(String str, BarrageMaskData barrageMaskData) {
        OnUIPlayListener.CC.$default$onMaskInfoCallback(this, str, barrageMaskData);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onPausePlay(String str, PlayerEvent playerEvent) {
        OnUIPlayListener.CC.$default$onPausePlay(this, str, playerEvent);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onPlayCompleted(String str, int i) {
        OnUIPlayListener.CC.$default$onPlayCompleted(this, str, i);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onPlayCompletedFirstTime(String str, PlayerEvent playerEvent) {
        OnUIPlayListener.CC.$default$onPlayCompletedFirstTime(this, str, playerEvent);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onPlayFailed(MediaError mediaError) {
        OnUIPlayListener.CC.$default$onPlayFailed(this, mediaError);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onPlayFailed(String str, MediaError mediaError, PlayerEvent playerEvent) {
        OnUIPlayListener.CC.$default$onPlayFailed(this, str, mediaError, playerEvent);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onPlayPause(String str) {
        OnUIPlayListener.CC.$default$onPlayPause(this, str);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onPlayProgressChange(String str, long j, long j2, boolean z) {
        OnUIPlayListener.CC.$default$onPlayProgressChange(this, str, j, j2, z);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onPlayRelease(String str) {
        OnUIPlayListener.CC.$default$onPlayRelease(this, str);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onPlayStop(String str, JSONObject jSONObject) {
        OnUIPlayListener.CC.$default$onPlayStop(this, str, jSONObject);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onPlayStop(String str, JSONObject jSONObject, PlayerEvent playerEvent) {
        OnUIPlayListener.CC.$default$onPlayStop(this, str, jSONObject, playerEvent);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onPlayStop(String str, boolean z) {
        OnUIPlayListener.CC.$default$onPlayStop(this, str, z);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onPlayerInternalEvent(String str, int i, JSONObject jSONObject) {
        OnUIPlayListener.CC.$default$onPlayerInternalEvent(this, str, i, jSONObject);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onPlaying(String str, PlayerEvent playerEvent) {
        OnUIPlayListener.CC.$default$onPlaying(this, str, playerEvent);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onPreRenderSessionMissed(String str) {
        OnUIPlayListener.CC.$default$onPreRenderSessionMissed(this, str);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    @Deprecated(message = "Deprecated in Java")
    public final void onPreparePlay(String str) {
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onPreparePlay(String str, PlayerEvent playerEvent) {
        OnUIPlayListener.CC.$default$onPreparePlay(this, str, playerEvent);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onRenderFirstFrame(PlayerFirstFrameEvent playerFirstFrameEvent) {
        OnUIPlayListener.CC.$default$onRenderFirstFrame(this, playerFirstFrameEvent);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onRenderFirstFrameFromResume(String str) {
        OnUIPlayListener.CC.$default$onRenderFirstFrameFromResume(this, str);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onRenderReady(PlayerEvent playerEvent) {
        OnUIPlayListener.CC.$default$onRenderReady(this, playerEvent);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onResumePlay(String str, PlayerEvent playerEvent) {
        OnUIPlayListener.CC.$default$onResumePlay(this, str, playerEvent);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onRetryOnError(MediaError mediaError) {
        OnUIPlayListener.CC.$default$onRetryOnError(this, mediaError);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onRetryOnError(String str, MediaError mediaError) {
        OnUIPlayListener.CC.$default$onRetryOnError(this, str, mediaError);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onRetryOnError(String str, MediaError mediaError, PlayerEvent playerEvent) {
        OnUIPlayListener.CC.$default$onRetryOnError(this, str, mediaError, playerEvent);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onSpeedChanged(String str, float f) {
        OnUIPlayListener.CC.$default$onSpeedChanged(this, str, f);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onVideoBitrateChanged(String str, IResolution iResolution, int i) {
        OnUIPlayListener.CC.$default$onVideoBitrateChanged(this, str, iResolution, i);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onVideoSizeChanged(String str, int i, int i2) {
        OnUIPlayListener.CC.$default$onVideoSizeChanged(this, str, i, i2);
    }

    @Override // X.InterfaceC1308480k2t
    public final ISimPlayer LLIIJLIL() {
        return this.c;
    }

    @Override // X.InterfaceC1308480k2t
    public final void pause() {
        this.c.pause();
    }

    @Override // X.InterfaceC1308480k2t
    public final void resume() {
        this.c.resume();
    }

    @Override // X.InterfaceC1308480k2t
    public final void stop() {
        this.c.stop();
    }

    @Override // X.InterfaceC1308480k2t
    public final void clear() {
        this.c.release();
        this.c.reset();
    }

    @Override // X.InterfaceC1308480k2t
    public final long getCurPosition() {
        ISimPlayer.IVideoInfoProvider videoInfoProvider = this.c.getVideoInfoProvider();
        if (videoInfoProvider != null) {
            return videoInfoProvider.getCurrentPosition();
        }
        return 0L;
    }

    @Override // X.InterfaceC1308480k2t
    public final void stopSamplePlayProgress() {
        ISimPlayer.IVideoInfoProvider videoInfoProvider = this.c.getVideoInfoProvider();
        if (videoInfoProvider != null) {
            videoInfoProvider.stopSamplePlayProgress();
        }
    }

    public TeenPlayerImpl() {
        Lazy lazy = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 749));
        this.b = lazy;
        this.c = (ISimPlayer) lazy.getValue();
        this.f = new ArrayList<>();
    }

    @Override // X.InterfaceC1308480k2t
    public final void LJFF() {
        TeenLaunchTaskUtils.LIZIZ(new ALambdaS859S0100000_28(this, 750), AFLambdaS326S0000000_28.get$arr$(562));
    }

    @Override // X.InterfaceC1308480k2t
    public final void LJIIJ(OnUIPlayListener onUIPlayListener) {
        this.e = onUIPlayListener;
    }

    @Override // X.InterfaceC1308480k2t
    public final void LJIIJJI(IPlayListener iPlayListener) {
        this.d = iPlayListener;
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPlayPrepared(String str) {
        OnUIPlayListener.CC.$default$onPlayPrepared(this, str);
    }

    @Override // X.InterfaceC1308480k2t
    public final void seek(float f) {
        this.c.seek(f);
    }

    @Override // X.InterfaceC1308480k2t
    public final void setLoop(boolean z) {
        this.c.setLoop(z);
    }

    @Override // X.InterfaceC1308480k2t
    public final void setSpeed(float f) {
        this.c.setSpeed(f);
    }

    @Override // X.InterfaceC1308480k2t
    public final void LIZ(OnUIPlayListener onUIPlayListener) {
        if (onUIPlayListener != null && !this.f.contains(onUIPlayListener)) {
            this.f.add(onUIPlayListener);
        }
    }

    @Override // X.InterfaceC1308480k2t
    public final void LIZIZ(int i) {
        ISimPlayer.IVideoInfoProvider videoInfoProvider = this.c.getVideoInfoProvider();
        if (videoInfoProvider != null) {
            videoInfoProvider.LIZIZ(300);
        }
    }

    @Override // X.InterfaceC1308480k2t
    public final void LJI(IPlayListener iPlayListener) {
        if (Intrinsics.areEqual(iPlayListener, this.d)) {
            this.d = null;
        }
    }

    @Override // X.InterfaceC1308480k2t
    public final Observable<C1399070mP0> LJ(float f) {
        Callable<C1399070mP0> callableLJ;
        ISimPlayer.IVideoInfoProvider videoInfoProvider = this.c.getVideoInfoProvider();
        if (videoInfoProvider != null && (callableLJ = videoInfoProvider.LJ(f)) != null) {
            return Observable.fromCallable(callableLJ);
        }
        return null;
    }

    @Override // X.InterfaceC1308480k2t
    public final void LJIIL(OnUIPlayListener onUIPlayListener) {
        if (onUIPlayListener == null) {
            return;
        }
        if (this.f.contains(onUIPlayListener)) {
            this.f.remove(onUIPlayListener);
        } else if (Intrinsics.areEqual(onUIPlayListener, this.e)) {
            this.e = null;
        }
    }

    @Override // X.InterfaceC1308480k2t
    public final void prepareNext(PlayRequest playRequest) {
        Intrinsics.checkNotNullParameter(playRequest, "playRequest");
        ((ISimPlayer) this.b.getValue()).prepareNext(playRequest);
    }

    @Override // X.InterfaceC1308480k2t
    public final void LJII(PlayRequest playRequest) {
        OnUIPlayListener onUIPlayListener;
        if (playRequest != null) {
            this.c.prepare(playRequest);
        }
        ISimPlayer.IVideoInfoProvider videoInfoProvider = this.c.getVideoInfoProvider();
        String str = null;
        if (videoInfoProvider != null) {
            onUIPlayListener = videoInfoProvider.getOnUIPlayListener();
        } else {
            onUIPlayListener = null;
        }
        if (!Intrinsics.areEqual(onUIPlayListener, this)) {
            this.c.setOnUIPlayListener(this);
        }
        if (playRequest != null) {
            str = playRequest.LJIIZILJ;
        }
        this.a = str;
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPausePlay(String str) {
        IPlayListener iPlayListener = this.d;
        if (iPlayListener != null) {
            iPlayListener.onPausePlay(str);
        }
        OnUIPlayListener onUIPlayListener = this.e;
        if (onUIPlayListener != null) {
            onUIPlayListener.onPausePlay(str);
        }
        Iterator<OnUIPlayListener> it = this.f.iterator();
        while (it.hasNext()) {
            it.next().onPausePlay(str);
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPlayCompleted(String str) {
        IPlayListener iPlayListener = this.d;
        if (iPlayListener != null) {
            iPlayListener.onPlayCompleted(str);
        }
        OnUIPlayListener onUIPlayListener = this.e;
        if (onUIPlayListener != null) {
            onUIPlayListener.onPlayCompleted(str);
        }
        Iterator<OnUIPlayListener> it = this.f.iterator();
        while (it.hasNext()) {
            it.next().onPlayCompleted(str);
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPlayCompletedFirstTime(String str) {
        IPlayListener iPlayListener = this.d;
        if (iPlayListener != null) {
            iPlayListener.onPlayCompletedFirstTime(str);
        }
        OnUIPlayListener onUIPlayListener = this.e;
        if (onUIPlayListener != null) {
            onUIPlayListener.onPlayCompletedFirstTime(str);
        }
        Iterator<OnUIPlayListener> it = this.f.iterator();
        while (it.hasNext()) {
            it.next().onPlayCompletedFirstTime(str);
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPlayPrepare(String str) {
        IPlayListener iPlayListener = this.d;
        if (iPlayListener != null) {
            iPlayListener.onPlayPrepare(str);
        }
        OnUIPlayListener onUIPlayListener = this.e;
        if (onUIPlayListener != null) {
            onUIPlayListener.onPlayPrepare(str);
        }
        Iterator<OnUIPlayListener> it = this.f.iterator();
        while (it.hasNext()) {
            it.next().onPlayPrepare(str);
        }
        LJFF();
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPlayStop(String str) {
        IPlayListener iPlayListener = this.d;
        if (iPlayListener != null) {
            iPlayListener.onPlayStop(str);
        }
        OnUIPlayListener onUIPlayListener = this.e;
        if (onUIPlayListener != null) {
            onUIPlayListener.onPlayStop(str);
        }
        Iterator<OnUIPlayListener> it = this.f.iterator();
        while (it.hasNext()) {
            it.next().onPlayStop(str);
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPlaying(String str) {
        IPlayListener iPlayListener = this.d;
        if (iPlayListener != null) {
            iPlayListener.onPlaying(str);
        }
        OnUIPlayListener onUIPlayListener = this.e;
        if (onUIPlayListener != null) {
            onUIPlayListener.onPlaying(str);
        }
        Iterator<OnUIPlayListener> it = this.f.iterator();
        while (it.hasNext()) {
            it.next().onPlaying(str);
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onResumePlay(String str) {
        IPlayListener iPlayListener = this.d;
        if (iPlayListener != null) {
            iPlayListener.onResumePlay(str);
        }
        OnUIPlayListener onUIPlayListener = this.e;
        if (onUIPlayListener != null) {
            onUIPlayListener.onResumePlay(str);
        }
        Iterator<OnUIPlayListener> it = this.f.iterator();
        while (it.hasNext()) {
            it.next().onResumePlay(str);
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPlayProgressChange(float f) {
        IPlayListener iPlayListener = this.d;
        if (iPlayListener != null) {
            iPlayListener.onPlayProgressChange(f);
        }
        OnUIPlayListener onUIPlayListener = this.e;
        if (onUIPlayListener != null) {
            onUIPlayListener.onPlayProgressChange(f);
        }
        Iterator<OnUIPlayListener> it = this.f.iterator();
        while (it.hasNext()) {
            it.next().onPlayProgressChange(f);
        }
    }

    @Override // X.InterfaceC1308480k2t
    public final void LIZJ(Surface surface, boolean z) {
        OnUIPlayListener onUIPlayListener;
        this.c.setSurface(surface, z);
        ISimPlayer.IVideoInfoProvider videoInfoProvider = this.c.getVideoInfoProvider();
        if (videoInfoProvider != null) {
            onUIPlayListener = videoInfoProvider.getOnUIPlayListener();
        } else {
            onUIPlayListener = null;
        }
        if (!Intrinsics.areEqual(onUIPlayListener, this)) {
            this.c.setOnUIPlayListener(this);
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onBuffering(String str, boolean z) {
        IPlayListener iPlayListener = this.d;
        if (iPlayListener != null) {
            iPlayListener.onBuffering(str, z);
        }
        OnUIPlayListener onUIPlayListener = this.e;
        if (onUIPlayListener != null) {
            onUIPlayListener.onBuffering(str, z);
        }
        Iterator<OnUIPlayListener> it = this.f.iterator();
        while (it.hasNext()) {
            it.next().onBuffering(str, z);
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPlayFailed(String str, MediaError mediaError) {
        IPlayListener iPlayListener = this.d;
        if (iPlayListener != null) {
            iPlayListener.onPlayFailed(str, mediaError);
        }
        OnUIPlayListener onUIPlayListener = this.e;
        if (onUIPlayListener != null) {
            onUIPlayListener.onPlayFailed(str, mediaError);
        }
        Iterator<OnUIPlayListener> it = this.f.iterator();
        while (it.hasNext()) {
            it.next().onPlayFailed(str, mediaError);
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onRenderFirstFrame(String str, PlayerFirstFrameEvent playerFirstFrameEvent) {
        IPlayListener iPlayListener = this.d;
        if (iPlayListener != null) {
            iPlayListener.onRenderFirstFrame(str, playerFirstFrameEvent);
        }
        OnUIPlayListener onUIPlayListener = this.e;
        if (onUIPlayListener != null) {
            onUIPlayListener.onRenderFirstFrame(str, playerFirstFrameEvent);
        }
        Iterator<OnUIPlayListener> it = this.f.iterator();
        while (it.hasNext()) {
            it.next().onRenderFirstFrame(str, playerFirstFrameEvent);
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onSeekEnd(String str, boolean z) {
        IPlayListener iPlayListener = this.d;
        if (iPlayListener != null) {
            iPlayListener.onSeekEnd(str, z);
        }
        OnUIPlayListener onUIPlayListener = this.e;
        if (onUIPlayListener != null) {
            onUIPlayListener.onSeekEnd(str, z);
        }
        Iterator<OnUIPlayListener> it = this.f.iterator();
        while (it.hasNext()) {
            it.next().onSeekEnd(str, z);
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onBufferedPercent(String str, long j, int i) {
        OnUIPlayListener.CC.$default$onBufferedPercent(this, str, j, i);
        IPlayListener iPlayListener = this.d;
        if (iPlayListener != null) {
            iPlayListener.onBufferedPercent(str, j, i);
        }
        OnUIPlayListener onUIPlayListener = this.e;
        if (onUIPlayListener != null) {
            onUIPlayListener.onBufferedPercent(str, j, i);
        }
        Iterator<OnUIPlayListener> it = this.f.iterator();
        while (it.hasNext()) {
            it.next().onBufferedPercent(str, j, i);
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onDecoderBuffering(String str, boolean z, PlayerEvent playerEvent) {
        IPlayListener iPlayListener = this.d;
        if (iPlayListener != null) {
            iPlayListener.onDecoderBuffering(str, z);
        }
        OnUIPlayListener onUIPlayListener = this.e;
        if (onUIPlayListener != null) {
            onUIPlayListener.onDecoderBuffering(str, z, playerEvent);
        }
        Iterator<OnUIPlayListener> it = this.f.iterator();
        while (it.hasNext()) {
            it.next().onDecoderBuffering(str, z, playerEvent);
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPlayProgressChange(String str, long j, long j2) {
        IPlayListener iPlayListener = this.d;
        if (iPlayListener != null) {
            iPlayListener.onPlayProgressChange(str, j, j2);
        }
        OnUIPlayListener onUIPlayListener = this.e;
        if (onUIPlayListener != null) {
            onUIPlayListener.onPlayProgressChange(str, j, j2);
        }
        Iterator<OnUIPlayListener> it = this.f.iterator();
        while (it.hasNext()) {
            it.next().onPlayProgressChange(str, j, j2);
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onSeekStart(String str, int i, float f) {
        IPlayListener iPlayListener = this.d;
        if (iPlayListener != null) {
            iPlayListener.onSeekStart(str, i, f);
        }
        OnUIPlayListener onUIPlayListener = this.e;
        if (onUIPlayListener != null) {
            onUIPlayListener.onSeekStart(str, i, f);
        }
        Iterator<OnUIPlayListener> it = this.f.iterator();
        while (it.hasNext()) {
            it.next().onSeekStart(str, i, f);
        }
    }
}
