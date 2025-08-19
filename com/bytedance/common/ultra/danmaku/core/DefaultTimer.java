package com.bytedance.common.ultra.danmaku.core;

import com.bytedance.common.ultra.danmaku.core.IUpdateDriver;
import com.bytedance.common.ultra.danmaku.monitor.IDanmakuLog;
import com.bytedance.common.ultra.danmaku.view.DanmakuGlobalConfig;
import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes14.dex */
public final class DefaultTimer implements IDanmakuTimer, IUpdateDriver.Listener {
    public volatile float _speed;
    public volatile DanmakuTime danmakuTime;
    public long nano;
    public volatile long playTimeNano;
    public final boolean useDanmakuTime;
    public final boolean useNewObject;
    public volatile long videoTimeNano;
    public static final Companion Companion = new Companion();
    public static final int $stable = 8;

    @Override // com.bytedance.common.ultra.danmaku.core.IDanmakuTimer
    public DanmakuTime getDanmakuTime() {
        return this.danmakuTime;
    }

    @Override // com.bytedance.common.ultra.danmaku.core.IDanmakuTimer
    public float getPlaySpeed() {
        return this._speed;
    }

    @Override // com.bytedance.common.ultra.danmaku.core.IUpdateDriver.Listener
    public void onIdle() {
        IUpdateDriver.Listener.DefaultImpls.onIdle(this);
    }

    @Override // com.bytedance.common.ultra.danmaku.core.IUpdateDriver.Listener
    public void onResume() {
        IUpdateDriver.Listener.DefaultImpls.onResume(this);
    }

    @Override // com.bytedance.common.ultra.danmaku.core.IUpdateDriver.Listener
    public void onStart() {
        IUpdateDriver.Listener.DefaultImpls.onStart(this);
    }

    @Override // com.bytedance.common.ultra.danmaku.core.IUpdateDriver.Listener
    public void onStop() {
        IUpdateDriver.Listener.DefaultImpls.onStop(this);
    }

    public static final class Companion {
        public final long getSystemTime() {
            return System.nanoTime();
        }
    }

    private final long getPlayTimeNano() {
        if (this.useDanmakuTime) {
            return this.playTimeNano;
        }
        return this.videoTimeNano;
    }

    public DefaultTimer() {
        DanmakuGlobalConfig.Companion companion = DanmakuGlobalConfig.Companion;
        this.useDanmakuTime = companion.getInstance().getUseDanmakuTime();
        this.useNewObject = companion.getInstance().getTimerUseNewObject();
        this.danmakuTime = new DanmakuTime(this.videoTimeNano, getPlayTimeNano());
        this.nano = Companion.getSystemTime();
        this._speed = 1.0f;
    }

    private final void updateDanmakuTime() {
        if (this.useNewObject) {
            long j = 1000000;
            this.danmakuTime = new DanmakuTime(this.videoTimeNano / j, getPlayTimeNano() / j);
        } else {
            DanmakuTime danmakuTime = this.danmakuTime;
            long j2 = 1000000;
            danmakuTime.setVideoTime(this.videoTimeNano / j2);
            danmakuTime.setPlayTime(getPlayTimeNano() / j2);
        }
    }

    @Override // com.bytedance.common.ultra.danmaku.core.IUpdateDriver.Listener
    public void onUpdate(long j) {
        _add(j);
    }

    @Override // com.bytedance.common.ultra.danmaku.core.IDanmakuTimer
    public void setPlaySpeed(float f) {
        if (f != 0.0f && f != this._speed) {
            this._speed = f;
        }
    }

    private final synchronized void _add(long j) {
        long j2 = this.nano;
        this.nano = j;
        long j3 = j - j2;
        if (j3 > 0) {
            float f = j3;
            this.videoTimeNano += (long) (this._speed * f);
            this.playTimeNano = getPlayTimeNano() + ((long) (f * this._speed));
            updateDanmakuTime();
        }
    }

    private final synchronized void _set(long j, boolean z) {
        long j2 = j * 1000000;
        this.videoTimeNano = j2;
        if (z) {
            this.playTimeNano = j2;
        }
        updateDanmakuTime();
        this.nano = Companion.getSystemTime();
    }

    @Override // com.bytedance.common.ultra.danmaku.core.IDanmakuTimer
    public void reset(long j, boolean z) {
        IDanmakuLog logger = DanmakuGlobalConfig.Companion.getInstance().getLogger();
        if (logger != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("reset:before=");
            sb.append(this.videoTimeNano);
            sb.append(",after=");
            sb.append(j);
            IDanmakuLog.DefaultImpls.d$default(logger, "danmaku_timer", StringBuilderCache.release(sb), false, null, 12, null);
        }
        _set(j, z);
    }
}
