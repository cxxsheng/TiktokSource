package com.bytedance.ieslivestreamsdk.legacy;

import android.content.Context;
import android.view.Surface;
import android.view.SurfaceHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.avframework.livestreamv2.core.LiveCore;
import com.ss.avframework.player.IAVPlayer;

/* loaded from: classes8.dex */
public final class AVPlayerImpl implements IAVPlayer {
    public final IAVPlayer avPlayer;
    public final boolean useLiveCore;

    @Override // com.ss.avframework.player.IAVPlayer
    public float getVolume() {
        IAVPlayer iAVPlayer;
        LiveStreamPrinter.INSTANCE.println("AVPlayerImpl.getVolume()");
        if (!this.useLiveCore || (iAVPlayer = this.avPlayer) == null) {
            return 0.0f;
        }
        return iAVPlayer.getVolume();
    }

    @Override // com.ss.avframework.player.IAVPlayer
    public boolean isLoop() {
        IAVPlayer iAVPlayer;
        LiveStreamPrinter.INSTANCE.println("AVPlayerImpl.isLoop()");
        if (!this.useLiveCore || (iAVPlayer = this.avPlayer) == null) {
            return false;
        }
        return iAVPlayer.isLoop();
    }

    @Override // com.ss.avframework.player.IAVPlayer
    public boolean isPlaying() {
        IAVPlayer iAVPlayer;
        LiveStreamPrinter.INSTANCE.println("AVPlayerImpl.isPlaying()");
        if (!this.useLiveCore || (iAVPlayer = this.avPlayer) == null) {
            return false;
        }
        return iAVPlayer.isPlaying();
    }

    @Override // com.ss.avframework.player.IAVPlayer
    public void pause() {
        IAVPlayer iAVPlayer;
        LiveStreamPrinter.INSTANCE.println("AVPlayerImpl.pause()");
        if (this.useLiveCore && (iAVPlayer = this.avPlayer) != null) {
            iAVPlayer.pause();
        }
    }

    @Override // com.ss.avframework.player.IAVPlayer
    public void prepare() {
        IAVPlayer iAVPlayer;
        LiveStreamPrinter.INSTANCE.println("AVPlayerImpl.prepare()");
        if (this.useLiveCore && (iAVPlayer = this.avPlayer) != null) {
            iAVPlayer.prepare();
        }
    }

    @Override // com.ss.avframework.player.IAVPlayer
    public void prepareAsync() {
        IAVPlayer iAVPlayer;
        LiveStreamPrinter.INSTANCE.println("AVPlayerImpl.prepareAsync()");
        if (this.useLiveCore && (iAVPlayer = this.avPlayer) != null) {
            iAVPlayer.prepareAsync();
        }
    }

    @Override // com.ss.avframework.player.IAVPlayer
    public void release() {
        IAVPlayer iAVPlayer;
        LiveStreamPrinter.INSTANCE.println("AVPlayerImpl.release()");
        if (this.useLiveCore && (iAVPlayer = this.avPlayer) != null) {
            iAVPlayer.release();
        }
    }

    @Override // com.ss.avframework.player.IAVPlayer
    public void start() {
        IAVPlayer iAVPlayer;
        LiveStreamPrinter.INSTANCE.println("AVPlayerImpl.start()");
        if (this.useLiveCore && (iAVPlayer = this.avPlayer) != null) {
            iAVPlayer.start();
        }
    }

    @Override // com.ss.avframework.player.IAVPlayer
    public void stop() {
        IAVPlayer iAVPlayer;
        LiveStreamPrinter.INSTANCE.println("AVPlayerImpl.stop()");
        if (this.useLiveCore && (iAVPlayer = this.avPlayer) != null) {
            iAVPlayer.stop();
        }
    }

    @Override // com.ss.avframework.player.IAVPlayer
    public IAVPlayer.MetaData getMetaData() {
        IAVPlayer.MetaData metaData;
        LiveStreamPrinter.INSTANCE.println("AVPlayerImpl.getMetaData()");
        if (this.useLiveCore) {
            IAVPlayer iAVPlayer = this.avPlayer;
            if (iAVPlayer != null && (metaData = iAVPlayer.getMetaData()) != null) {
                return metaData;
            }
            return new IAVPlayer.MetaData();
        }
        return new IAVPlayer.MetaData();
    }

    @Override // com.ss.avframework.player.IAVPlayer
    public void seekTo(long j) {
        IAVPlayer iAVPlayer;
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AVPlayerImpl.seekTo(ms=");
        sb.append(j);
        sb.append(')');
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (this.useLiveCore && (iAVPlayer = this.avPlayer) != null) {
            iAVPlayer.seekTo(j);
        }
    }

    @Override // com.ss.avframework.player.IAVPlayer
    public void setConnectTimeoutMs(long j) {
        IAVPlayer iAVPlayer;
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AVPlayerImpl.setConnectTimeoutMs(ms=");
        sb.append(j);
        sb.append(')');
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (this.useLiveCore && (iAVPlayer = this.avPlayer) != null) {
            iAVPlayer.setConnectTimeoutMs(j);
        }
    }

    @Override // com.ss.avframework.player.IAVPlayer
    public void setDisplay(SurfaceHolder surfaceHolder) {
        IAVPlayer iAVPlayer;
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AVPlayerImpl.setDisplay(holder=");
        sb.append(surfaceHolder);
        sb.append(')');
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (this.useLiveCore && (iAVPlayer = this.avPlayer) != null) {
            iAVPlayer.setDisplay(surfaceHolder);
        }
    }

    @Override // com.ss.avframework.player.IAVPlayer
    public void setErrorListener(IAVPlayer.ErrorListener errorListener) {
        IAVPlayer iAVPlayer;
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AVPlayerImpl.setErrorListener(listener=");
        sb.append(errorListener);
        sb.append(')');
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (this.useLiveCore && (iAVPlayer = this.avPlayer) != null) {
            iAVPlayer.setErrorListener(errorListener);
        }
    }

    @Override // com.ss.avframework.player.IAVPlayer
    public void setEventListener(IAVPlayer.EventListener eventListener) {
        IAVPlayer iAVPlayer;
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AVPlayerImpl.setEventListener(listener=");
        sb.append(eventListener);
        sb.append(')');
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (this.useLiveCore && (iAVPlayer = this.avPlayer) != null) {
            iAVPlayer.setEventListener(eventListener);
        }
    }

    @Override // com.ss.avframework.player.IAVPlayer
    public void setLoop(boolean z) {
        IAVPlayer iAVPlayer;
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AVPlayerImpl.setLoop(loop=");
        sb.append(z);
        sb.append(')');
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (this.useLiveCore && (iAVPlayer = this.avPlayer) != null) {
            iAVPlayer.setLoop(z);
        }
    }

    @Override // com.ss.avframework.player.IAVPlayer
    public void setMixerEnable(boolean z) {
        IAVPlayer iAVPlayer;
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AVPlayerImpl.setMixerEnable(enable=");
        sb.append(z);
        sb.append(')');
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (this.useLiveCore && (iAVPlayer = this.avPlayer) != null) {
            iAVPlayer.setMixerEnable(z);
        }
    }

    @Override // com.ss.avframework.player.IAVPlayer
    public void setReconnectCounts(int i) {
        IAVPlayer iAVPlayer;
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AVPlayerImpl.setReconnectCounts(counts=");
        sb.append(i);
        sb.append(')');
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (this.useLiveCore && (iAVPlayer = this.avPlayer) != null) {
            iAVPlayer.setReconnectCounts(i);
        }
    }

    @Override // com.ss.avframework.player.IAVPlayer
    public void setReconnectDelayMaxMs(long j) {
        IAVPlayer iAVPlayer;
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AVPlayerImpl.setReconnectDelayMaxMs(ms=");
        sb.append(j);
        sb.append(')');
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (this.useLiveCore && (iAVPlayer = this.avPlayer) != null) {
            iAVPlayer.setReconnectDelayMaxMs(j);
        }
    }

    @Override // com.ss.avframework.player.IAVPlayer
    public void setVolume(float f) {
        IAVPlayer iAVPlayer;
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AVPlayerImpl.setVolume(volume=");
        sb.append(f);
        sb.append(')');
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (this.useLiveCore && (iAVPlayer = this.avPlayer) != null) {
            iAVPlayer.setVolume(f);
        }
    }

    @Override // com.ss.avframework.player.IAVPlayer
    public void setDisplay(Surface surface) {
        IAVPlayer iAVPlayer;
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AVPlayerImpl.setDisplay(holder=");
        sb.append(surface);
        sb.append(')');
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (this.useLiveCore && (iAVPlayer = this.avPlayer) != null) {
            iAVPlayer.setDisplay(surface);
        }
    }

    public AVPlayerImpl(LiveCore liveCore, boolean z) {
        IAVPlayer iAVPlayerCreatePlayer;
        this.useLiveCore = z;
        if (liveCore != null) {
            iAVPlayerCreatePlayer = liveCore.createPlayer();
        } else {
            iAVPlayerCreatePlayer = null;
        }
        this.avPlayer = iAVPlayerCreatePlayer;
    }

    @Override // com.ss.avframework.player.IAVPlayer
    public void setDataSource(Context context, String str) {
        IAVPlayer iAVPlayer;
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AVPlayerImpl.setDataSource(context=");
        sb.append(context);
        sb.append(", url=");
        sb.append(str);
        sb.append(')');
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (this.useLiveCore && (iAVPlayer = this.avPlayer) != null) {
            iAVPlayer.setDataSource(context, str);
        }
    }
}
