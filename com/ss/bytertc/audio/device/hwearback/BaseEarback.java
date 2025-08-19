package com.ss.bytertc.audio.device.hwearback;

import android.content.Context;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.realx.base.RXLogging;
import com.ss.bytertc.audio.device.webrtc.WebRtcAudioEarBack;

/* loaded from: classes35.dex */
public abstract class BaseEarback implements IHardWareEarback {
    public final Context context;
    public volatile EarbackState state = EarbackState.IDLE;
    public final WebRtcAudioEarBack webRtcAudioEarBack;

    public enum EarbackState {
        IDLE,
        INITIALIZING,
        INITIALIZED,
        RUNNING
    }

    public abstract boolean onClose();

    public abstract void onInit();

    public abstract boolean onIsSupportCall();

    public abstract boolean onOpen();

    public abstract void onRelease();

    public EarbackState getState() {
        return this.state;
    }

    @Override // com.ss.bytertc.audio.device.hwearback.IHardWareEarback
    public boolean isSupport() {
        if (this.state.ordinal() < EarbackState.INITIALIZED.ordinal()) {
            return false;
        }
        return onIsSupportCall();
    }

    @Override // com.ss.bytertc.audio.device.hwearback.IHardWareEarback
    public synchronized int close() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("close() with state: ");
        sb.append(this.state);
        RXLogging.i("BaseEarback", StringBuilderCache.release(sb));
        if (this.state != EarbackState.RUNNING) {
            return -2;
        }
        if (onClose()) {
            changeState(EarbackState.INITIALIZED);
            return 0;
        }
        return -1;
    }

    @Override // com.ss.bytertc.audio.device.hwearback.IHardWareEarback
    public synchronized int release() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("release() with state: ");
        sb.append(this.state);
        RXLogging.i("BaseEarback", StringBuilderCache.release(sb));
        EarbackState earbackState = this.state;
        EarbackState earbackState2 = EarbackState.IDLE;
        if (earbackState == earbackState2) {
            return 0;
        }
        onRelease();
        changeState(earbackState2);
        return 0;
    }

    @Override // com.ss.bytertc.audio.device.hwearback.IHardWareEarback
    public synchronized int init() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("init() with state: ");
        sb.append(this.state);
        RXLogging.i("BaseEarback", StringBuilderCache.release(sb));
        if (this.state.ordinal() >= EarbackState.INITIALIZED.ordinal()) {
            this.webRtcAudioEarBack.onHardwareEarbackSupported(isSupport());
        } else if (this.state == EarbackState.INITIALIZING) {
            return 0;
        }
        changeState(EarbackState.INITIALIZING);
        onInit();
        return 0;
    }

    @Override // com.ss.bytertc.audio.device.hwearback.IHardWareEarback
    public synchronized int open() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("open() with state: ");
        sb.append(this.state);
        RXLogging.i("BaseEarback", StringBuilderCache.release(sb));
        EarbackState earbackState = this.state;
        EarbackState earbackState2 = EarbackState.RUNNING;
        if (earbackState == earbackState2) {
            return 0;
        }
        if (this.state == EarbackState.INITIALIZED && isSupport()) {
            if (onOpen()) {
                changeState(earbackState2);
                return 0;
            }
            return -1;
        }
        return -2;
    }

    private void changeState(EarbackState earbackState) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("changeState: ");
        sb.append(this.state);
        sb.append(" -> ");
        sb.append(earbackState);
        RXLogging.i("BaseEarback", StringBuilderCache.release(sb));
        EarbackState earbackState2 = this.state;
        this.state = earbackState;
        if (earbackState2 != earbackState) {
            onStateChanged(earbackState2, earbackState);
        }
    }

    public synchronized void onInitResult(boolean z) {
        EarbackState earbackState;
        boolean z2;
        if (this.state == EarbackState.INITIALIZING) {
            if (!z) {
                earbackState = EarbackState.IDLE;
            } else {
                earbackState = EarbackState.INITIALIZED;
            }
            this.state = earbackState;
            WebRtcAudioEarBack webRtcAudioEarBack = this.webRtcAudioEarBack;
            if (z && isSupport()) {
                z2 = true;
            } else {
                z2 = false;
            }
            webRtcAudioEarBack.onHardwareEarbackSupported(z2);
        }
    }

    public synchronized void onStateChanged(EarbackState earbackState, EarbackState earbackState2) {
    }

    public BaseEarback(Context context, WebRtcAudioEarBack webRtcAudioEarBack) {
        this.context = context;
        this.webRtcAudioEarBack = webRtcAudioEarBack;
    }
}
