package com.tt.miniapp.component.nativeview.liveplayer.core.event.mp;

import android.os.SystemClock;
import com.tt.miniapp.base.MiniAppContext;
import com.tt.miniapp.component.nativeview.liveplayer.core.event.mp.LivePlayerMpEvent;
import com.tt.miniapp.event.Event;
import java.lang.ref.WeakReference;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes43.dex */
public final class LivePlayerMpLogger {
    public boolean isAdComponent;
    public volatile long mEndStuckTime;
    public volatile Map<String, ? extends Object> mErrorParamsBeforeFirstFrame;
    public volatile long mFirstFrameTime;
    public volatile boolean mHasCastError;
    public volatile boolean mHasPlayError;
    public volatile String mPlayUrl;
    public volatile long mStartCastTime;
    public volatile long mStartPlayTime;
    public volatile long mStartStuckTime;
    public final WeakReference<MiniAppContext> mWeakContext;

    public final boolean isAdComponent() {
        return this.isAdComponent;
    }

    private final void reset() {
        this.mStartPlayTime = -1L;
        this.mStartStuckTime = -1L;
        this.mEndStuckTime = -1L;
        this.mPlayUrl = null;
        this.mFirstFrameTime = -1L;
        this.mStartCastTime = -1L;
        this.mHasPlayError = false;
        this.mHasCastError = true;
        this.mErrorParamsBeforeFirstFrame = null;
    }

    public final synchronized long getPlayTimeCost() {
        if (this.mStartStuckTime == -1 || this.mFirstFrameTime == -1) {
            return -1L;
        }
        return this.mFirstFrameTime - this.mStartPlayTime;
    }

    public final synchronized long getStuckDuration() {
        if (this.mStartStuckTime == -1 || this.mEndStuckTime == -1) {
            return -1L;
        }
        return this.mEndStuckTime - this.mStartStuckTime;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x000f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final synchronized boolean isPlayFailed() {
        /*
            r5 = this;
            monitor-enter(r5)
            long r3 = r5.mFirstFrameTime     // Catch: java.lang.Throwable -> L12
            r1 = 0
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 >= 0) goto Lf
            boolean r0 = r5.mHasPlayError     // Catch: java.lang.Throwable -> L12
            if (r0 == 0) goto Lf
            r0 = 1
            goto L10
        Lf:
            r0 = 0
        L10:
            monitor-exit(r5)
            return r0
        L12:
            r0 = move-exception
            monitor-exit(r5)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tt.miniapp.component.nativeview.liveplayer.core.event.mp.LivePlayerMpLogger.isPlayFailed():boolean");
    }

    public final void onStuck() {
        if (this.mStartStuckTime == -1) {
            synchronized (this) {
                if (this.mStartStuckTime == -1) {
                    this.mStartStuckTime = SystemClock.elapsedRealtime();
                }
            }
        }
    }

    public final void onEndStuck() {
        if (this.mEndStuckTime == -1) {
            synchronized (this) {
                if (this.mEndStuckTime == -1) {
                    this.mEndStuckTime = SystemClock.elapsedRealtime();
                    LivePlayerMpEvent.MpParamsBuilder mpParamsBuilder = new LivePlayerMpEvent.MpParamsBuilder();
                    String str = this.mPlayUrl;
                    if (str == null) {
                        str = "no url";
                    }
                    mpParamsBuilder.src(str);
                    mpParamsBuilder.isWeb(false);
                    mpParamsBuilder.duration(getStuckDuration());
                    flush(new LivePlayerMpEvent("mp_live_player_stuck", mpParamsBuilder.build()));
                }
            }
        }
    }

    public final void onFirstFrame() {
        String str;
        if (this.mFirstFrameTime == -1) {
            synchronized (this) {
                if (this.mFirstFrameTime == -1) {
                    this.mFirstFrameTime = SystemClock.elapsedRealtime();
                    if (isPlayFailed()) {
                        str = "success";
                    } else {
                        str = "fail";
                    }
                    LivePlayerMpEvent.MpParamsBuilder mpParamsBuilder = new LivePlayerMpEvent.MpParamsBuilder();
                    mpParamsBuilder.all(this.mErrorParamsBeforeFirstFrame);
                    String str2 = this.mPlayUrl;
                    if (str2 == null) {
                        str2 = "no url";
                    }
                    mpParamsBuilder.src(str2);
                    mpParamsBuilder.isWeb(false);
                    mpParamsBuilder.duration(getPlayTimeCost());
                    mpParamsBuilder.status(str);
                    flush(new LivePlayerMpEvent("mp_live_player_initial_play_result", mpParamsBuilder.build()));
                }
            }
        }
    }

    public final void setAdComponent(boolean z) {
        this.isAdComponent = z;
    }

    public LivePlayerMpLogger(MiniAppContext miniAppContext) {
        Intrinsics.checkNotNullParameter(miniAppContext, "miniAppContext");
        this.mWeakContext = new WeakReference<>(miniAppContext);
        this.mStartPlayTime = -1L;
        this.mStartStuckTime = -1L;
        this.mEndStuckTime = -1L;
        this.mFirstFrameTime = -1L;
        this.mStartCastTime = -1L;
    }

    public final void onCastError(LivePlayerMpEvent mpEvent) {
        Intrinsics.checkNotNullParameter(mpEvent, "mpEvent");
        synchronized (this) {
            if (!this.mHasCastError) {
                flush(mpEvent);
            }
            this.mHasCastError = true;
        }
    }

    public final void onPlayError(LivePlayerMpEvent mpEvent) {
        Intrinsics.checkNotNullParameter(mpEvent, "mpEvent");
        synchronized (this) {
            if (!this.mHasPlayError && this.mFirstFrameTime < 0) {
                this.mErrorParamsBeforeFirstFrame = mpEvent.getParams();
            }
            this.mHasPlayError = true;
            flush(mpEvent);
        }
    }

    public final void flush(LivePlayerMpEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (this.isAdComponent) {
            event.setMpName(StringsKt__StringsJVMKt.replaceFirst$default(event.getMpName(), "mp_", "mp_ad_", false, 4, (Object) null));
        }
        Event.Builder builder = Event.builder(event.getMpName(), this.mWeakContext.get(), null, null);
        for (String str : event.getParams().keySet()) {
            builder.kv(str, event.getParams().get(str));
        }
        builder.flush();
    }

    public final void onCastPlay(String str) {
        if (this.mStartCastTime == -1) {
            synchronized (this) {
                String str2 = this.mPlayUrl;
                if (str2 != null && str2.length() != 0 && !Intrinsics.areEqual(this.mPlayUrl, str)) {
                    reset();
                    this.mPlayUrl = str;
                }
                if (this.mStartCastTime == -1) {
                    this.mStartCastTime = SystemClock.elapsedRealtime();
                    LivePlayerMpEvent.MpParamsBuilder mpParamsBuilder = new LivePlayerMpEvent.MpParamsBuilder();
                    String str3 = this.mPlayUrl;
                    if (str3 == null) {
                        str3 = "no url";
                    }
                    mpParamsBuilder.src(str3);
                    flush(new LivePlayerMpEvent("mp_live_player_casting", mpParamsBuilder.build()));
                }
            }
        }
    }

    public final void onPlay(String str) {
        if (this.mStartPlayTime == -1) {
            synchronized (this) {
                String str2 = this.mPlayUrl;
                if (str2 != null && str2.length() != 0 && !Intrinsics.areEqual(this.mPlayUrl, str)) {
                    reset();
                    this.mPlayUrl = str;
                }
                if (this.mStartPlayTime == -1) {
                    this.mStartPlayTime = SystemClock.elapsedRealtime();
                    LivePlayerMpEvent.MpParamsBuilder mpParamsBuilder = new LivePlayerMpEvent.MpParamsBuilder();
                    String str3 = this.mPlayUrl;
                    if (str3 == null) {
                        str3 = "no url";
                    }
                    mpParamsBuilder.src(str3);
                    flush(new LivePlayerMpEvent("mp_live_player_initial_play", mpParamsBuilder.build()));
                }
            }
        }
    }
}
