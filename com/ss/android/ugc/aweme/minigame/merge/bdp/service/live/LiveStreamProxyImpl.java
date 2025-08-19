package com.ss.android.ugc.aweme.minigame.merge.bdp.service.live;

import android.os.Bundle;
import com.bytedance.android.livesdkapi.minigame.AudioFrame;
import com.bytedance.android.livesdkapi.minigame.IPushStream;
import com.bytedance.android.livesdkapi.minigame.LiveStreamCallback;
import com.bytedance.android.livesdkapi.minigame.PushParams;
import com.bytedance.android.livesdkapi.minigame.RoomParams;
import com.bytedance.android.livesdkapi.minigame.SeiMessageType;
import com.bytedance.android.livesdkapi.minigame.StreamErrorExtra;
import com.bytedance.android.livesdkapi.minigame.VideoFrame;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.app.minigame.live.api.IActionCallback;
import com.bytedance.minigame.merge.app.minigame.live.api.stream.ILivePushStream;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.ttm.player.MediaPlayer;
import com.tt.miniapphost.AppBrandLogger;
import com.tt.miniapphost.util.TimeMeter;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS158S0400000_39;
import kotlin.jvm.internal.ALambdaS183S0101000_39;
import kotlin.jvm.internal.ALambdaS40S1101000_39;
import kotlin.jvm.internal.ALambdaS870S0100000_39;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes35.dex */
public final class LiveStreamProxyImpl implements ILivePushStream, LiveStreamCallback {
    public final IPushStream LIZ;
    public volatile long LIZIZ;
    public long LIZJ;
    public volatile ILivePushStream.LiveStatusListener LIZLLL;
    public volatile boolean LJ;

    @Override // com.bytedance.minigame.merge.app.minigame.live.api.stream.ILivePushStream
    public final void destroy() {
        this.LJ = false;
    }

    @Override // com.bytedance.minigame.merge.app.minigame.live.api.stream.ILivePushStream
    public final boolean isPaused() {
        return this.LJ;
    }

    @Override // com.bytedance.minigame.merge.app.minigame.live.api.stream.ILivePushStream
    public final void changeGameFinish() {
        BdpPool.runOnMain(new ALambdaS870S0100000_39(this, 507));
    }

    @Override // com.bytedance.android.livesdkapi.minigame.LiveStreamCallback
    public final void onNetworkLow() {
        AppBrandLogger.d("GLive.host.stream", "StreamCallback onNetworkLow");
    }

    @Override // com.bytedance.android.livesdkapi.minigame.LiveStreamCallback
    public final void onReconnect() {
        AppBrandLogger.d("GLive.host.stream", "StreamCallback onReconnect");
    }

    @Override // com.bytedance.android.livesdkapi.minigame.LiveStreamCallback
    public final void onReconnected() {
        AppBrandLogger.d("GLive.host.stream", "StreamCallback onReconnected");
    }

    @Override // com.bytedance.minigame.merge.app.minigame.live.api.stream.ILivePushStream
    public final void pause() {
        this.LJ = true;
        BdpPool.runOnMain(new ALambdaS870S0100000_39(this, 508));
    }

    @Override // com.bytedance.minigame.merge.app.minigame.live.api.stream.ILivePushStream
    public final void resume() {
        this.LJ = false;
        BdpPool.runOnMain(new ALambdaS870S0100000_39(this, 509));
    }

    @Override // com.bytedance.minigame.merge.app.minigame.live.api.stream.ILivePushStream
    public final void stop() {
        this.LJ = false;
        BdpPool.runOnMain(new ALambdaS870S0100000_39(this, MediaPlayer.MEDIA_PLAYER_OPTION_LICENSE_DIR));
    }

    @Override // com.bytedance.android.livesdkapi.minigame.LiveStreamCallback
    public final void onStreamStart() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("StreamCallback onStreamStart, mListener=");
        sb.append(this.LIZLLL);
        AppBrandLogger.i("GLive.host.stream", StringBuilderCache.release(sb));
        ILivePushStream.LiveStatusListener liveStatusListener = this.LIZLLL;
        if (liveStatusListener != null) {
            liveStatusListener.onStatusChanged(1);
        }
    }

    @Override // com.bytedance.android.livesdkapi.minigame.LiveStreamCallback
    public final void onNetworkStatus(int i) {
        LiveStreamCallback.DefaultImpls.onNetworkStatus(this, i);
    }

    @Override // com.bytedance.minigame.merge.app.minigame.live.api.stream.ILivePushStream
    public final void setLiveStatusListener(ILivePushStream.LiveStatusListener liveStatusListener) {
        this.LIZLLL = liveStatusListener;
    }

    @Override // com.bytedance.minigame.merge.app.minigame.live.api.stream.ILivePushStream
    public final void hideSeiMessage(int i) {
        BdpPool.runOnMain(new ALambdaS183S0101000_39(this, i, 12));
    }

    @Override // com.bytedance.android.livesdkapi.minigame.LiveStreamCallback
    public final void onAudioCaptureChanged(ArrayList<Bundle> arrayList) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("StreamCallback onAudioCaptureChanged=");
        sb.append(arrayList);
        AppBrandLogger.d("GLive.host.stream", StringBuilderCache.release(sb));
    }

    @Override // com.bytedance.android.livesdkapi.minigame.LiveStreamCallback
    public final void onFpsInfo(float f) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("StreamCallback onFpsInfo fps=");
        sb.append(f);
        AppBrandLogger.d("GLive.host.stream", StringBuilderCache.release(sb));
    }

    @Override // com.bytedance.android.livesdkapi.minigame.LiveStreamCallback
    public final void onInfo(float f) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("StreamCallback onInfo kbps=");
        sb.append(f);
        AppBrandLogger.d("GLive.host.stream", StringBuilderCache.release(sb));
    }

    @Override // com.bytedance.android.livesdkapi.minigame.LiveStreamCallback
    public final void onVideoCaptureChanged(ArrayList<Bundle> arrayList) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("StreamCallback onVideoCaptureChanged=");
        sb.append(arrayList);
        AppBrandLogger.d("GLive.host.stream", StringBuilderCache.release(sb));
    }

    public LiveStreamProxyImpl(IPushStream iPushStream) {
        this.LIZ = iPushStream;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LiveStreamProxyImpl init proxy=");
        sb.append(iPushStream);
        AppBrandLogger.i("GLive.host.stream", StringBuilderCache.release(sb));
        if (iPushStream != null) {
            iPushStream.setStreamCallback(this);
        }
    }

    public static int LIZ(int i) {
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    return SeiMessageType.CHANGE_GAME.getCode();
                }
                return SeiMessageType.REAL_NAME_AUTH.getCode();
            }
            return SeiMessageType.ADS.getCode();
        }
        return SeiMessageType.RECHARGE.getCode();
    }

    @Override // com.bytedance.minigame.merge.app.minigame.live.api.stream.ILivePushStream
    public final void showSeiMessage(int i, String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        BdpPool.runOnMain(new ALambdaS40S1101000_39(i, msg, this, 4));
    }

    @Override // com.bytedance.android.livesdkapi.minigame.LiveStreamCallback
    public final void onStreamEnd(int i, StreamErrorExtra streamErrorExtra) {
        this.LJ = false;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("StreamCallback onStreamEnd code=");
        sb.append(i);
        sb.append(", mListener=");
        sb.append(this.LIZLLL);
        AppBrandLogger.i("GLive.host.stream", StringBuilderCache.release(sb));
        ILivePushStream.LiveStatusListener liveStatusListener = this.LIZLLL;
        if (liveStatusListener != null) {
            liveStatusListener.onStatusChanged(0);
        }
    }

    @Override // com.bytedance.minigame.merge.app.minigame.live.api.stream.ILivePushStream
    public final void changeGame(final String newGameId, final String newLiveTitle, final String msg) {
        Intrinsics.checkNotNullParameter(newGameId, "newGameId");
        Intrinsics.checkNotNullParameter(newLiveTitle, "newLiveTitle");
        Intrinsics.checkNotNullParameter(msg, "msg");
        BdpPool.runOnMain(new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.minigame.merge.bdp.service.live.LiveStreamProxyImpl.changeGame.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("call changeGame:");
                sb.append(newGameId);
                sb.append(", title=");
                sb.append(newLiveTitle);
                sb.append(", msg=");
                sb.append(msg);
                sb.append(" proxy=");
                sb.append(this.LIZ);
                AppBrandLogger.i("GLive.host.stream", StringBuilderCache.release(sb));
                IPushStream iPushStream = this.LIZ;
                if (iPushStream != null) {
                    iPushStream.changeGame(newGameId, newLiveTitle, msg);
                }
                return Unit.INSTANCE;
            }
        });
    }

    @Override // com.bytedance.minigame.merge.app.minigame.live.api.stream.ILivePushStream
    public final int pushVideoFrame(ByteBuffer buffer, int i, int i2, int i3, long j) {
        Intrinsics.checkNotNullParameter(buffer, "buffer");
        if (this.LIZ == null) {
            return -1;
        }
        VideoFrame videoFrame = new VideoFrame(i, i2, i3, j, buffer);
        if (TimeMeter.nowDiff(this.LIZIZ) > PageSessionHandleDelay.DEFAULT) {
            this.LIZIZ = TimeMeter.currentMillis();
            AppBrandLogger.d("GLive.host.stream", "pushVideoFrame");
        }
        this.LIZ.pushVideoFrame(videoFrame);
        return 0;
    }

    @Override // com.bytedance.minigame.merge.app.minigame.live.api.stream.ILivePushStream
    public final int pushAudioFrame(ByteBuffer buffer, int i, int i2, int i3, int i4, long j) {
        Intrinsics.checkNotNullParameter(buffer, "buffer");
        if (this.LIZ == null) {
            return -1;
        }
        AudioFrame audioFrame = new AudioFrame(i, i2, i3, i4, j, buffer);
        if (TimeMeter.nowDiff(this.LIZJ) > PageSessionHandleDelay.DEFAULT) {
            this.LIZJ = TimeMeter.currentMillis();
            AppBrandLogger.d("GLive.host.stream", "pushAudioFrame");
        }
        this.LIZ.pushAudioFrame(audioFrame);
        return 0;
    }

    @Override // com.bytedance.minigame.merge.app.minigame.live.api.stream.ILivePushStream
    public final void startStreaming(String title, String str, String appId, String appName, boolean z, ILivePushStream.PushParams pushParams, IActionCallback callback) {
        PushParams pushParams2;
        String str2 = str;
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(appId, "appId");
        Intrinsics.checkNotNullParameter(appName, "appName");
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (str2 == null) {
            str2 = "";
        }
        RoomParams roomParams = new RoomParams(title, str2, appId, appName, Boolean.valueOf(z));
        if (pushParams == null) {
            pushParams2 = null;
        } else {
            pushParams2 = new PushParams(pushParams.getWidth(), pushParams.getHeight(), pushParams.getDefaultBitrate(), pushParams.getMinBitrate(), pushParams.getMaxBitrate(), pushParams.getFps(), pushParams.getGopSec());
        }
        BdpPool.runOnMain(new ALambdaS158S0400000_39(this, roomParams, pushParams2, callback, 8));
    }
}
