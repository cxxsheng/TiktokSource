package com.bytedance.common.ultra.danmaku.core;

import com.bytedance.common.ultra.danmaku.features.IDanmakuPlayback;
import com.bytedance.common.ultra.danmaku.monitor.GlobalMonitor;
import com.bytedance.common.ultra.danmaku.monitor.IDanmakuLog;
import com.bytedance.common.ultra.danmaku.view.DanmakuGlobalConfig;
import com.bytedance.common.ultra.danmaku.view.IDanmakuView;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.StateFlow;

/* loaded from: classes14.dex */
public final class DanmakuPlayer$mPlayback$1 implements IDanmakuPlayback {
    public final /* synthetic */ DanmakuPlayer this$0;

    public DanmakuPlayer$mPlayback$1(DanmakuPlayer danmakuPlayer) {
        this.this$0 = danmakuPlayer;
    }

    @Override // com.bytedance.common.ultra.danmaku.features.IDanmakuPlayback
    public Object prepare(Continuation<? super Unit> continuation) {
        if (this.this$0._playbackState.getValue() == IDanmakuPlayback.State.Init) {
            this.this$0._playbackState.setValue(IDanmakuPlayback.State.Prepared);
        }
        return Unit.INSTANCE;
    }

    @Override // com.bytedance.common.ultra.danmaku.features.IDanmakuPlayback
    public Object resume(Continuation<? super Unit> continuation) {
        if (this.this$0._playbackState.getValue() == IDanmakuPlayback.State.Paused) {
            IUpdateDriver iUpdateDriver = this.this$0.updateDriver;
            if (iUpdateDriver == null) {
                Intrinsics.throwUninitializedPropertyAccessException("updateDriver");
                iUpdateDriver = null;
            }
            iUpdateDriver.toggle(true);
            DefaultTimer defaultTimer = this.this$0.timer;
            defaultTimer.reset(defaultTimer.getDanmakuTime().getVideoTime(), false);
            this.this$0._playbackState.setValue(IDanmakuPlayback.State.Started);
        }
        return Unit.INSTANCE;
    }

    @Override // com.bytedance.common.ultra.danmaku.features.IDanmakuPlayback
    public Object pause(Continuation<? super Unit> continuation) {
        StateFlow<Boolean> viewVisibleState;
        if (this.this$0._playbackState.getValue() == IDanmakuPlayback.State.Started) {
            IUpdateDriver iUpdateDriver = this.this$0.updateDriver;
            if (iUpdateDriver == null) {
                Intrinsics.throwUninitializedPropertyAccessException("updateDriver");
                iUpdateDriver = null;
            }
            boolean z = false;
            iUpdateDriver.toggle(false);
            this.this$0._playbackState.setValue(IDanmakuPlayback.State.Paused);
            GlobalMonitor globalMonitor = GlobalMonitor.INSTANCE;
            DanmakuPlayer danmakuPlayer = this.this$0;
            IDanmakuView iDanmakuView = danmakuPlayer.mDanmakuView;
            if (iDanmakuView != null && (viewVisibleState = iDanmakuView.getViewVisibleState()) != null && viewVisibleState.getValue().booleanValue()) {
                z = true;
            }
            globalMonitor.onPause(danmakuPlayer, z);
            IDanmakuView iDanmakuView2 = this.this$0.mDanmakuView;
            if (iDanmakuView2 != null) {
                iDanmakuView2.requestNextFrame(-1);
            }
        }
        return Unit.INSTANCE;
    }

    @Override // com.bytedance.common.ultra.danmaku.features.IDanmakuPlayback
    public Object stop(Continuation<? super Unit> continuation) {
        IDanmakuPlayback.State value = this.this$0._playbackState.getValue();
        IDanmakuPlayback.State state = IDanmakuPlayback.State.Prepared;
        if (value.compareTo(state) > 0) {
            IUpdateDriver iUpdateDriver = this.this$0.updateDriver;
            DanmakuEngine danmakuEngine = null;
            if (iUpdateDriver == null) {
                Intrinsics.throwUninitializedPropertyAccessException("updateDriver");
                iUpdateDriver = null;
            }
            iUpdateDriver.toggle(false);
            DanmakuEngine danmakuEngine2 = this.this$0.engine;
            if (danmakuEngine2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("engine");
            } else {
                danmakuEngine = danmakuEngine2;
            }
            danmakuEngine.clearRenderDanmakus$feed_danmaku_sdk_release();
            this.this$0._playbackState.setValue(state);
            GlobalMonitor.INSTANCE.onStop(this.this$0);
            IDanmakuView iDanmakuView = this.this$0.mDanmakuView;
            if (iDanmakuView != null) {
                iDanmakuView.clearContents();
            }
        }
        return Unit.INSTANCE;
    }

    @Override // com.bytedance.common.ultra.danmaku.features.IDanmakuPlayback
    public Object reStart(Continuation<? super Unit> continuation) {
        long videoTime;
        if (this.this$0.isPrepared) {
            DanmakuPlayer danmakuPlayer = this.this$0;
            IDanmakuLog logger = DanmakuGlobalConfig.Companion.getInstance().getLogger();
            IUpdateDriver iUpdateDriver = null;
            if (logger != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("reStart:playTime=");
                sb.append(danmakuPlayer.timer.getDanmakuTime());
                sb.append(",gap=");
                sb.append(danmakuPlayer.timer.getDanmakuTime().getVideoTime() - danmakuPlayer.mDataSource.duration());
                sb.append(",replayCnt=");
                DanmakuEngine danmakuEngine = danmakuPlayer.engine;
                if (danmakuEngine == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("engine");
                    danmakuEngine = null;
                }
                sb.append(danmakuEngine.getRePlayCount());
                IDanmakuLog.DefaultImpls.i$default(logger, "danmaku_play", StringBuilderCache.release(sb), false, null, 12, null);
            }
            DanmakuPlayer danmakuPlayer2 = this.this$0;
            danmakuPlayer2.lastUpdateFrameTimeNanos = 0L;
            DanmakuEngine danmakuEngine2 = danmakuPlayer2.engine;
            if (danmakuEngine2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("engine");
                danmakuEngine2 = null;
            }
            danmakuEngine2.beforeRestart();
            DanmakuEngine danmakuEngine3 = this.this$0.engine;
            if (danmakuEngine3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("engine");
                danmakuEngine3 = null;
            }
            long[] rePlayPlayTime = danmakuEngine3.getRePlayPlayTime();
            DanmakuEngine danmakuEngine4 = this.this$0.engine;
            if (danmakuEngine4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("engine");
                danmakuEngine4 = null;
            }
            int rePlayCount = danmakuEngine4.getRePlayCount();
            DanmakuEngine danmakuEngine5 = this.this$0.engine;
            if (danmakuEngine5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("engine");
                danmakuEngine5 = null;
            }
            int maxReplayCount = rePlayCount % danmakuEngine5.getMaxReplayCount();
            IUpdateDriver iUpdateDriver2 = this.this$0.updateDriver;
            if (iUpdateDriver2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("updateDriver");
                iUpdateDriver2 = null;
            }
            if (iUpdateDriver2.isIdle()) {
                videoTime = this.this$0.mDataSource.duration();
            } else {
                videoTime = this.this$0.timer.getDanmakuTime().getVideoTime();
            }
            rePlayPlayTime[maxReplayCount] = videoTime;
            DanmakuEngine danmakuEngine6 = this.this$0.engine;
            if (danmakuEngine6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("engine");
                danmakuEngine6 = null;
            }
            danmakuEngine6.setRePlayCount(danmakuEngine6.getRePlayCount() + 1);
            this.this$0.timer.reset(0L, false);
            IUpdateDriver iUpdateDriver3 = this.this$0.updateDriver;
            if (iUpdateDriver3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("updateDriver");
            } else {
                iUpdateDriver = iUpdateDriver3;
            }
            iUpdateDriver.cancelIdle();
        }
        return Unit.INSTANCE;
    }

    @Override // com.bytedance.common.ultra.danmaku.features.IDanmakuPlayback
    public Object speed(float f, Continuation<? super Unit> continuation) {
        this.this$0.timer.setPlaySpeed(f);
        if (this.this$0.isPrepared) {
            IUpdateDriver iUpdateDriver = this.this$0.updateDriver;
            if (iUpdateDriver == null) {
                Intrinsics.throwUninitializedPropertyAccessException("updateDriver");
                iUpdateDriver = null;
            }
            iUpdateDriver.cancelIdle();
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00e1  */
    @Override // com.bytedance.common.ultra.danmaku.features.IDanmakuPlayback
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object seek(long r23, kotlin.coroutines.Continuation<? super kotlin.Unit> r25) {
        /*
            Method dump skipped, instructions count: 240
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.common.ultra.danmaku.core.DanmakuPlayer$mPlayback$1.seek(long, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x00c6  */
    @Override // com.bytedance.common.ultra.danmaku.features.IDanmakuPlayback
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object start(long r21, kotlin.coroutines.Continuation<? super kotlin.Unit> r23) {
        /*
            Method dump skipped, instructions count: 213
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.common.ultra.danmaku.core.DanmakuPlayer$mPlayback$1.start(long, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
