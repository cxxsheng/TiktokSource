package com.bytedance.android.xr.business.rtcmanager.systemservice;

import X.C1812620xA1;
import X.C1822620xQ9;
import X.RunnableC1819930xLo;
import android.content.Context;
import android.media.AudioManager;
import android.media.MediaPlayer;
import com.bytedance.android.xferrari.context.XQContext;
import com.bytedance.android.xr.business.event.XrRtcMonitorHelper;
import com.bytedance.android.xr.utils.SystemInteractManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Lazy;
import kotlin.jvm.internal.ALambdaS310S0300000_36;

/* loaded from: classes31.dex */
public final class RingPlayer {
    public MediaPlayer LIZ;
    public boolean LIZIZ;
    public final RunnableC1819930xLo LIZJ;

    /* JADX WARN: Type inference failed for: r0v1, types: [X.0xLo] */
    public RingPlayer() {
        RingMode ringMode = RingMode.INCOMING;
        this.LIZJ = new Runnable() { // from class: X.0xLo
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Boolean boolValueOf;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("delay release player, isPlaying=");
                MediaPlayer mediaPlayer = this.a.LIZ;
                if (mediaPlayer != null) {
                    boolValueOf = Boolean.valueOf(mediaPlayer.isPlaying());
                } else {
                    boolValueOf = null;
                }
                sb.append(boolValueOf);
                StringBuilderCache.release(sb);
                MediaPlayer mediaPlayer2 = this.a.LIZ;
                if (mediaPlayer2 != null && mediaPlayer2.isPlaying()) {
                    this.a.LIZJ(6);
                }
            }
        };
    }

    public static AudioManager LIZ() {
        Object systemService;
        Context context = XQContext.INSTANCE.getContext();
        if (context != null) {
            systemService = context.getSystemService("audio");
        } else {
            systemService = null;
        }
        if (!(systemService instanceof AudioManager)) {
            return null;
        }
        return (AudioManager) systemService;
    }

    public static void LIZLLL(String str) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("tag", "ring_error");
        eventMapBuilderNewBuilder.appendParam("msg", str);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("rd_xrtc_invalid_event", eventMapBuilderNewBuilder.builder(), "com.bytedance.android.xr.business.rtcmanager.systemservice.RingPlayer", "com.bytedance.android.xr.business.rtcmanager.systemservice.RingPlayer", "sendInvalidEvent", "(Ljava/lang/String;)V", "0");
    }

    public final synchronized void LIZJ(int i) {
        RingMode ringMode = RingMode.INCOMING;
        if (this.LIZ != null) {
            XrRtcMonitorHelper xrRtcMonitorHelper = XrRtcMonitorHelper.LIZ;
            XrRtcMonitorHelper.LJJJ(2, Integer.valueOf(i));
            MediaPlayer mediaPlayer = this.LIZ;
            if (mediaPlayer != null) {
                mediaPlayer.release();
            }
            this.LIZ = null;
            Lazy<SystemInteractManager> lazy = SystemInteractManager.LJIIIIZZ;
            C1812620xA1.LIZ().LIZIZ().setMode(0);
        }
    }

    public final synchronized void LIZIZ(Context context, RingMode ringMode) {
        C1822620xQ9.LJ(new ALambdaS310S0300000_36(this, ringMode, context, 5));
    }
}
