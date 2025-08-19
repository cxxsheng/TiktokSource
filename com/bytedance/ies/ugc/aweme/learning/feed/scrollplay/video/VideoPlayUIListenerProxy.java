package com.bytedance.ies.ugc.aweme.learning.feed.scrollplay.video;

import X.AbstractC20184013rX;
import X.C105Y;
import X.InterfaceC20093313cu;
import X.InterfaceC20176413qJ;
import X.InterfaceC20176913qO;
import X.InterfaceC20182913rM;
import X.InterfaceViewOnAttachStateChangeListenerC20176513qK;
import android.graphics.SurfaceTexture;
import android.text.TextUtils;
import android.view.Surface;
import android.view.View;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener;
import com.ss.android.ugc.aweme.player.sdk.model.IResolution;
import com.ss.android.ugc.aweme.player.sdk.model.ManualResolution;
import com.ss.android.ugc.playerkit.model.BarrageMaskData;
import com.ss.android.ugc.playerkit.model.MediaError;
import com.ss.android.ugc.playerkit.model.PlayerEvent;
import com.ss.android.ugc.playerkit.model.PlayerFirstFrameEvent;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS338S0000000_40;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes36.dex */
public final class VideoPlayUIListenerProxy implements InterfaceC20176413qJ {
    public final AbstractC20184013rX a;
    public final InterfaceC20182913rM b;
    public final Lazy c;

    @Override // X.InterfaceC20184713re
    public final View LJJLIIIJLLLLLLLZ() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ OnUIPlayListener getWrapperedListener() {
        return OnUIPlayListener.CC.$default$getWrapperedListener(this);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onBuffering(String str, boolean z, PlayerEvent playerEvent) {
        OnUIPlayListener.CC.$default$onBuffering(this, str, z, playerEvent);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onDecoderBuffering(String str, boolean z, PlayerEvent playerEvent) {
        OnUIPlayListener.CC.$default$onDecoderBuffering(this, str, z, playerEvent);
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
    public final /* synthetic */ void onPlayCompletedFirstTime(String str, PlayerEvent playerEvent) {
        OnUIPlayListener.CC.$default$onPlayCompletedFirstTime(this, str, playerEvent);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onPlayFailed(String str, MediaError mediaError, PlayerEvent playerEvent) {
        OnUIPlayListener.CC.$default$onPlayFailed(this, str, mediaError, playerEvent);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onPlayPrepared(String str) {
        OnUIPlayListener.CC.$default$onPlayPrepared(this, str);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onPlayProgressChange(String str, long j, long j2, boolean z) {
        OnUIPlayListener.CC.$default$onPlayProgressChange(this, str, j, j2, z);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onPlayStop(String str, JSONObject jSONObject, PlayerEvent playerEvent) {
        OnUIPlayListener.CC.$default$onPlayStop(this, str, jSONObject, playerEvent);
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
    public final /* synthetic */ void onPreparePlay(String str, PlayerEvent playerEvent) {
        OnUIPlayListener.CC.$default$onPreparePlay(this, str, playerEvent);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onResumePlay(String str, PlayerEvent playerEvent) {
        OnUIPlayListener.CC.$default$onResumePlay(this, str, playerEvent);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onRetryOnError(String str, MediaError mediaError, PlayerEvent playerEvent) {
        OnUIPlayListener.CC.$default$onRetryOnError(this, str, mediaError, playerEvent);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onSpeedChanged(String str, float f) {
        OnUIPlayListener.CC.$default$onSpeedChanged(this, str, f);
    }

    public final Set<InterfaceC20176413qJ> LIZ() {
        return (Set) this.c.getValue();
    }

    @Override // X.InterfaceC20176413qJ, X.InterfaceC20176913qO
    public final void onSurfaceDestroyed() {
        C105Y.LIZ(this, "onSurfaceDestroyed");
        Iterator<T> it = LIZ().iterator();
        while (it.hasNext()) {
            ((InterfaceC20176413qJ) it.next()).onSurfaceDestroyed();
        }
    }

    @Override // X.InterfaceViewOnAttachStateChangeListenerC20176513qK, X.InterfaceC20184713re
    public final void LJIIIIZZ() {
        C105Y.LIZ(this, "contextPause");
        for (InterfaceViewOnAttachStateChangeListenerC20176513qK interfaceViewOnAttachStateChangeListenerC20176513qK : LIZ()) {
            if (!Intrinsics.areEqual(interfaceViewOnAttachStateChangeListenerC20176513qK, this.b)) {
                interfaceViewOnAttachStateChangeListenerC20176513qK.LJIIIIZZ();
            }
        }
    }

    @Override // X.InterfaceViewOnAttachStateChangeListenerC20176513qK, X.InterfaceC20184713re
    public final void LJIIIZ() {
        C105Y.LIZ(this, "pauseMedia");
        for (InterfaceViewOnAttachStateChangeListenerC20176513qK interfaceViewOnAttachStateChangeListenerC20176513qK : LIZ()) {
            if (!Intrinsics.areEqual(interfaceViewOnAttachStateChangeListenerC20176513qK, this.b)) {
                interfaceViewOnAttachStateChangeListenerC20176513qK.LJIIIZ();
            }
        }
    }

    @Override // X.InterfaceViewOnAttachStateChangeListenerC20176513qK, X.InterfaceC20184713re
    public final void LJJLIIIJLJLI() {
        C105Y.LIZ(this, "playMedia");
        for (InterfaceViewOnAttachStateChangeListenerC20176513qK interfaceViewOnAttachStateChangeListenerC20176513qK : LIZ()) {
            if (!Intrinsics.areEqual(interfaceViewOnAttachStateChangeListenerC20176513qK, this.b)) {
                interfaceViewOnAttachStateChangeListenerC20176513qK.LJJLIIIJLJLI();
            }
        }
    }

    @Override // X.InterfaceViewOnAttachStateChangeListenerC20176513qK
    public final boolean S3() {
        boolean zS3 = true;
        for (InterfaceViewOnAttachStateChangeListenerC20176513qK interfaceViewOnAttachStateChangeListenerC20176513qK : LIZ()) {
            if (!Intrinsics.areEqual(interfaceViewOnAttachStateChangeListenerC20176513qK, this.b)) {
                zS3 &= interfaceViewOnAttachStateChangeListenerC20176513qK.S3();
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("playMediaCheck: ");
        sb.append(zS3);
        C105Y.LIZ(this, StringBuilderCache.release(sb));
        return zS3;
    }

    @Override // X.InterfaceViewOnAttachStateChangeListenerC20176513qK, X.InterfaceC20184713re
    public final void releaseMedia() {
        C105Y.LIZ(this, "releaseMedia");
        for (InterfaceViewOnAttachStateChangeListenerC20176513qK interfaceViewOnAttachStateChangeListenerC20176513qK : LIZ()) {
            if (!Intrinsics.areEqual(interfaceViewOnAttachStateChangeListenerC20176513qK, this.b)) {
                interfaceViewOnAttachStateChangeListenerC20176513qK.releaseMedia();
            }
        }
    }

    @Override // X.InterfaceViewOnAttachStateChangeListenerC20176513qK
    public final void yu() {
        C105Y.LIZ(this, "fakeEnterDetailPause");
        for (InterfaceViewOnAttachStateChangeListenerC20176513qK interfaceViewOnAttachStateChangeListenerC20176513qK : LIZ()) {
            if (!Intrinsics.areEqual(interfaceViewOnAttachStateChangeListenerC20176513qK, this.b)) {
                interfaceViewOnAttachStateChangeListenerC20176513qK.yu();
            }
        }
    }

    public final boolean LIZIZ(String str) {
        Aweme aweme = this.a.LIZLLL;
        if (aweme == null) {
            return false;
        }
        return TextUtils.equals(str, aweme.getAid());
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    @Deprecated(message = "use with sourceId")
    public final void onBuffering(boolean z) {
        C105Y.LIZ(this, "onBuffering");
        Iterator<T> it = LIZ().iterator();
        while (it.hasNext()) {
            ((OnUIPlayListener) it.next()).onBuffering(z);
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    @Deprecated(message = "use with sourceId")
    public final void onDecoderBuffering(boolean z) {
        C105Y.LIZ(this, "onDecoderBuffering");
        Iterator<T> it = LIZ().iterator();
        while (it.hasNext()) {
            ((OnUIPlayListener) it.next()).onDecoderBuffering(z);
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    @Deprecated(message = "use with sourceId")
    public final void onPlayFailed(MediaError mediaError) {
        C105Y.LIZ(this, "onPlayFailed");
        Iterator<T> it = LIZ().iterator();
        while (it.hasNext()) {
            ((OnUIPlayListener) it.next()).onPlayFailed(mediaError);
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    @Deprecated(message = "use with sourceId")
    public final void onRenderFirstFrame(PlayerFirstFrameEvent playerFirstFrameEvent) {
        C105Y.LIZ(this, "onRenderFirstFrame");
        Iterator<T> it = LIZ().iterator();
        while (it.hasNext()) {
            ((OnUIPlayListener) it.next()).onRenderFirstFrame(playerFirstFrameEvent);
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    @Deprecated(message = "use onRenderFirstFrame")
    public final void onRenderReady(PlayerEvent playerEvent) {
        C105Y.LIZ(this, "onRenderReady");
        Iterator<T> it = LIZ().iterator();
        while (it.hasNext()) {
            ((OnUIPlayListener) it.next()).onRenderReady(playerEvent);
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    @Deprecated(message = "use with sourceId")
    public final void onRetryOnError(MediaError mediaError) {
        C105Y.LIZ(this, "onRetryOnError");
        Iterator<T> it = LIZ().iterator();
        while (it.hasNext()) {
            ((OnUIPlayListener) it.next()).onRetryOnError(mediaError);
        }
    }

    @Override // X.InterfaceC20176913qO
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        C105Y.LIZ(this, "onSurfaceTextureUpdated");
        Iterator<T> it = LIZ().iterator();
        while (it.hasNext()) {
            ((InterfaceC20176913qO) it.next()).onSurfaceTextureUpdated(surfaceTexture);
        }
    }

    @Override // X.InterfaceC20176413qJ
    public final void LJJLJLI(int i) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updatePlayStatusView: action=");
        sb.append(i);
        C105Y.LIZ(this, StringBuilderCache.release(sb));
        for (InterfaceC20176413qJ interfaceC20176413qJ : LIZ()) {
            if (!Intrinsics.areEqual(interfaceC20176413qJ, this.b)) {
                interfaceC20176413qJ.LJJLJLI(i);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPausePlay(String str) {
        if (!LIZIZ(str)) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onPausePlay: sourceId=");
        sb.append(str);
        C105Y.LIZ(this, StringBuilderCache.release(sb));
        Iterator<T> it = LIZ().iterator();
        while (it.hasNext()) {
            ((OnUIPlayListener) it.next()).onPausePlay(str);
        }
    }

    @Override // X.InterfaceC20176413qJ, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPlayCompletedFirstTime(String str) {
        if (!LIZIZ(str)) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onPlayCompletedFirstTime: sourceId=");
        sb.append(str);
        C105Y.LIZ(this, StringBuilderCache.release(sb));
        Iterator<T> it = LIZ().iterator();
        while (it.hasNext()) {
            ((InterfaceC20176413qJ) it.next()).onPlayCompletedFirstTime(str);
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPlayPause(String str) {
        if (!LIZIZ(str)) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onPlayPause: sourceId=");
        sb.append(str);
        C105Y.LIZ(this, StringBuilderCache.release(sb));
        Iterator<T> it = LIZ().iterator();
        while (it.hasNext()) {
            ((OnUIPlayListener) it.next()).onPlayPause(str);
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPlayPrepare(String str) {
        if (!LIZIZ(str)) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onPlayPrepare: sourceId=");
        sb.append(str);
        C105Y.LIZ(this, StringBuilderCache.release(sb));
        Iterator<T> it = LIZ().iterator();
        while (it.hasNext()) {
            ((OnUIPlayListener) it.next()).onPlayPrepare(str);
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPlayRelease(String str) {
        if (!LIZIZ(str)) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onPlayRelease: sourceId=");
        sb.append(str);
        C105Y.LIZ(this, StringBuilderCache.release(sb));
        Iterator<T> it = LIZ().iterator();
        while (it.hasNext()) {
            ((OnUIPlayListener) it.next()).onPlayRelease(str);
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPlaying(String str) {
        if (!LIZIZ(str)) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onPlaying: sourceId=");
        sb.append(str);
        C105Y.LIZ(this, StringBuilderCache.release(sb));
        Iterator<T> it = LIZ().iterator();
        while (it.hasNext()) {
            ((OnUIPlayListener) it.next()).onPlaying(str);
        }
    }

    @Override // X.InterfaceC20176413qJ, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    @Deprecated(message = "use onPlayPrepare")
    public final void onPreparePlay(String str) {
        if (!LIZIZ(str)) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onPreparePlay: sourceId=");
        sb.append(str);
        C105Y.LIZ(this, StringBuilderCache.release(sb));
        Iterator<T> it = LIZ().iterator();
        while (it.hasNext()) {
            ((InterfaceC20176413qJ) it.next()).onPreparePlay(str);
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    @Deprecated(message = "特殊场景使用")
    public final void onRenderFirstFrameFromResume(String str) {
        if (!LIZIZ(str)) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onRenderFirstFrameFromResume: sourceId=");
        sb.append(str);
        C105Y.LIZ(this, StringBuilderCache.release(sb));
        Iterator<T> it = LIZ().iterator();
        while (it.hasNext()) {
            ((OnUIPlayListener) it.next()).onRenderFirstFrameFromResume(str);
        }
    }

    @Override // X.InterfaceC20176413qJ, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onResumePlay(String str) {
        if (!LIZIZ(str)) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onResumePlay: sourceId=");
        sb.append(str);
        C105Y.LIZ(this, StringBuilderCache.release(sb));
        Iterator<T> it = LIZ().iterator();
        while (it.hasNext()) {
            ((InterfaceC20176413qJ) it.next()).onResumePlay(str);
        }
    }

    @Override // X.InterfaceViewOnAttachStateChangeListenerC20176513qK, android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View v) {
        Intrinsics.checkNotNullParameter(v, "v");
        C105Y.LIZ(this, "onViewAttachedToWindow");
        for (InterfaceViewOnAttachStateChangeListenerC20176513qK interfaceViewOnAttachStateChangeListenerC20176513qK : LIZ()) {
            if (!Intrinsics.areEqual(interfaceViewOnAttachStateChangeListenerC20176513qK, this.b)) {
                interfaceViewOnAttachStateChangeListenerC20176513qK.onViewAttachedToWindow(v);
            }
        }
    }

    @Override // X.InterfaceViewOnAttachStateChangeListenerC20176513qK, android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View v) {
        Intrinsics.checkNotNullParameter(v, "v");
        C105Y.LIZ(this, "onViewDetachedFromWindow");
        for (InterfaceViewOnAttachStateChangeListenerC20176513qK interfaceViewOnAttachStateChangeListenerC20176513qK : LIZ()) {
            if (!Intrinsics.areEqual(interfaceViewOnAttachStateChangeListenerC20176513qK, this.b)) {
                interfaceViewOnAttachStateChangeListenerC20176513qK.onViewDetachedFromWindow(v);
            }
        }
    }

    @Override // X.InterfaceC20176413qJ, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPlayCompleted(String str) {
        if (!LIZIZ(str)) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onPlayCompleted: sourceId=");
        sb.append(str);
        C105Y.LIZ(this, StringBuilderCache.release(sb));
        Iterator<T> it = LIZ().iterator();
        while (it.hasNext()) {
            ((InterfaceC20176413qJ) it.next()).onPlayCompleted(str);
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    @Deprecated(message = "use with sourceId")
    public final void onPlayProgressChange(float f) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onPlayProgressChange: progress=");
        sb.append(f);
        C105Y.LIZ(this, StringBuilderCache.release(sb));
        Iterator<T> it = LIZ().iterator();
        while (it.hasNext()) {
            ((OnUIPlayListener) it.next()).onPlayProgressChange(f);
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPlayStop(String str) {
        if (!LIZIZ(str)) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onPlayStop: sourceId=");
        sb.append(str);
        C105Y.LIZ(this, StringBuilderCache.release(sb));
        Iterator<T> it = LIZ().iterator();
        while (it.hasNext()) {
            ((OnUIPlayListener) it.next()).onPlayStop(str);
        }
    }

    @Override // X.InterfaceC20176913qO
    public final void onSurfaceDestroyed(InterfaceC20093313cu interfaceC20093313cu, Surface surface) {
        onSurfaceDestroyed();
    }

    @Override // X.InterfaceC20176913qO
    public final void onSurfaceTextureUpdated(InterfaceC20093313cu interfaceC20093313cu, SurfaceTexture surfaceTexture) {
        onSurfaceTextureUpdated(surfaceTexture);
    }

    @Override // X.InterfaceC20176413qJ, X.InterfaceC20176913qO
    public final void onSurfaceAvailable(int i, int i2) {
        C105Y.LIZ(this, "onSurfaceAvailable");
        Iterator<T> it = LIZ().iterator();
        while (it.hasNext()) {
            ((InterfaceC20176413qJ) it.next()).onSurfaceAvailable(i, i2);
        }
    }

    @Override // X.InterfaceC20176913qO
    public final void onSurfaceTextureSizeChanged(int i, int i2) {
        C105Y.LIZ(this, "onSurfaceTextureSizeChanged");
        Iterator<T> it = LIZ().iterator();
        while (it.hasNext()) {
            ((InterfaceC20176913qO) it.next()).onSurfaceTextureSizeChanged(i, i2);
        }
    }

    public VideoPlayUIListenerProxy(AbstractC20184013rX dataProvider, InterfaceC20182913rM playCore) {
        Intrinsics.checkNotNullParameter(dataProvider, "dataProvider");
        Intrinsics.checkNotNullParameter(playCore, "playCore");
        this.a = dataProvider;
        this.b = playCore;
        this.c = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) AFLambdaS338S0000000_40.get$arr$(67));
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onBufferedTimeMs(String str, long j) {
        if (!LIZIZ(str)) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onBufferedTimeMs: sourceId=");
        sb.append(str);
        C105Y.LIZ(this, StringBuilderCache.release(sb));
        Iterator<T> it = LIZ().iterator();
        while (it.hasNext()) {
            ((OnUIPlayListener) it.next()).onBufferedTimeMs(str, j);
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onBuffering(String str, boolean z) {
        if (!LIZIZ(str)) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onBuffering: sourceId=");
        sb.append(str);
        C105Y.LIZ(this, StringBuilderCache.release(sb));
        Iterator<T> it = LIZ().iterator();
        while (it.hasNext()) {
            ((OnUIPlayListener) it.next()).onBuffering(str, z);
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onCompleteLoaded(String str, boolean z) {
        if (!LIZIZ(str)) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onCompleteLoaded: sourceId=");
        sb.append(str);
        C105Y.LIZ(this, StringBuilderCache.release(sb));
        Iterator<T> it = LIZ().iterator();
        while (it.hasNext()) {
            ((OnUIPlayListener) it.next()).onCompleteLoaded(str, z);
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onDecoderBuffering(String str, boolean z) {
        if (!LIZIZ(str)) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onDecoderBuffering: sourceId=");
        sb.append(str);
        C105Y.LIZ(this, StringBuilderCache.release(sb));
        Iterator<T> it = LIZ().iterator();
        while (it.hasNext()) {
            ((OnUIPlayListener) it.next()).onDecoderBuffering(str, z);
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPlayCompleted(String str, int i) {
        if (!LIZIZ(str)) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onPlayCompleted: sourceId=");
        sb.append(str);
        C105Y.LIZ(this, StringBuilderCache.release(sb));
        Iterator<T> it = LIZ().iterator();
        while (it.hasNext()) {
            ((OnUIPlayListener) it.next()).onPlayCompleted(str, i);
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPlayFailed(String str, MediaError mediaError) {
        if (!LIZIZ(str)) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onPlayFailed: sourceId=");
        sb.append(str);
        C105Y.LIZ(this, StringBuilderCache.release(sb));
        Iterator<T> it = LIZ().iterator();
        while (it.hasNext()) {
            ((OnUIPlayListener) it.next()).onPlayFailed(str, mediaError);
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPlayStop(String str, boolean z) {
        if (!LIZIZ(str)) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onPlayStop: sourceId=");
        sb.append(str);
        C105Y.LIZ(this, StringBuilderCache.release(sb));
        Iterator<T> it = LIZ().iterator();
        while (it.hasNext()) {
            ((OnUIPlayListener) it.next()).onPlayStop(str, z);
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onRenderFirstFrame(String str, PlayerFirstFrameEvent playerFirstFrameEvent) {
        if (!LIZIZ(str)) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onRenderFirstFrame: sourceId=");
        sb.append(str);
        C105Y.LIZ(this, StringBuilderCache.release(sb));
        Iterator<T> it = LIZ().iterator();
        while (it.hasNext()) {
            ((OnUIPlayListener) it.next()).onRenderFirstFrame(str, playerFirstFrameEvent);
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onRetryOnError(String str, MediaError mediaError) {
        if (!LIZIZ(str)) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onRetryOnError: sourceId=");
        sb.append(str);
        C105Y.LIZ(this, StringBuilderCache.release(sb));
        Iterator<T> it = LIZ().iterator();
        while (it.hasNext()) {
            ((OnUIPlayListener) it.next()).onRetryOnError(str, mediaError);
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onSeekEnd(String str, boolean z) {
        if (!LIZIZ(str)) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onSeekEnd: sourceId=");
        sb.append(str);
        C105Y.LIZ(this, StringBuilderCache.release(sb));
        Iterator<T> it = LIZ().iterator();
        while (it.hasNext()) {
            ((OnUIPlayListener) it.next()).onSeekEnd(str, z);
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPlayStop(String str, JSONObject jSONObject) {
        if (!LIZIZ(str)) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onPlayStop: sourceId=");
        sb.append(str);
        C105Y.LIZ(this, StringBuilderCache.release(sb));
        Iterator<T> it = LIZ().iterator();
        while (it.hasNext()) {
            ((OnUIPlayListener) it.next()).onPlayStop(str, jSONObject);
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onBufferedPercent(String str, long j, int i) {
        if (!LIZIZ(str)) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onBufferedPercent: sourceId=");
        sb.append(str);
        C105Y.LIZ(this, StringBuilderCache.release(sb));
        Iterator<T> it = LIZ().iterator();
        while (it.hasNext()) {
            ((OnUIPlayListener) it.next()).onBufferedPercent(str, j, i);
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPlayProgressChange(String str, long j, long j2) {
        if (!LIZIZ(str)) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onPlayProgressChange: sourceId=");
        sb.append(str);
        sb.append(", progress=");
        sb.append(j);
        C105Y.LIZ(this, StringBuilderCache.release(sb));
        Iterator<T> it = LIZ().iterator();
        while (it.hasNext()) {
            ((OnUIPlayListener) it.next()).onPlayProgressChange(str, j, j2);
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public void onPlayerInternalEvent(String str, int i, JSONObject jSONObject) {
        if (!LIZIZ(str)) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onPlayerInternalEvent: sourceId=");
        sb.append(str);
        C105Y.LIZ(this, StringBuilderCache.release(sb));
        Iterator<T> it = LIZ().iterator();
        while (it.hasNext()) {
            ((OnUIPlayListener) it.next()).onPlayerInternalEvent(str, i, jSONObject);
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onSeekStart(String str, int i, float f) {
        if (!LIZIZ(str)) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onSeekStart: sourceId=");
        sb.append(str);
        C105Y.LIZ(this, StringBuilderCache.release(sb));
        Iterator<T> it = LIZ().iterator();
        while (it.hasNext()) {
            ((OnUIPlayListener) it.next()).onSeekStart(str, i, f);
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onVideoBitrateChanged(String str, IResolution iResolution, int i) {
        if (!LIZIZ(str)) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onVideoBitrateChanged: sourceId=");
        sb.append(str);
        C105Y.LIZ(this, StringBuilderCache.release(sb));
        Iterator<T> it = LIZ().iterator();
        while (it.hasNext()) {
            ((OnUIPlayListener) it.next()).onVideoBitrateChanged(str, iResolution, i);
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onVideoSizeChanged(String str, int i, int i2) {
        if (!LIZIZ(str)) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onVideoSizeChanged: sourceId=");
        sb.append(str);
        C105Y.LIZ(this, StringBuilderCache.release(sb));
        Iterator<T> it = LIZ().iterator();
        while (it.hasNext()) {
            ((OnUIPlayListener) it.next()).onVideoSizeChanged(str, i, i2);
        }
    }

    @Override // X.InterfaceC20176913qO
    public final void onSurfaceAvailable(InterfaceC20093313cu interfaceC20093313cu, Surface surface, int i, int i2) {
        onSurfaceAvailable(i, i2);
    }

    @Override // X.InterfaceC20176913qO
    public final void onSurfaceTextureSizeChanged(InterfaceC20093313cu interfaceC20093313cu, Surface surface, int i, int i2) {
        onSurfaceTextureSizeChanged(i, i2);
    }
}
