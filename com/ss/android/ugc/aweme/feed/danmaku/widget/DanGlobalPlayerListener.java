package com.ss.android.ugc.aweme.feed.danmaku.widget;

import X.C01VX;
import X.C03V6;
import X.InterfaceC893803Un;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener;
import com.ss.android.ugc.aweme.player.sdk.model.IResolution;
import com.ss.android.ugc.aweme.player.sdk.model.ManualResolution;
import com.ss.android.ugc.playerkit.model.BarrageMaskData;
import com.ss.android.ugc.playerkit.model.MediaError;
import com.ss.android.ugc.playerkit.model.PlayerEvent;
import com.ss.android.ugc.playerkit.model.PlayerFirstFrameEvent;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS398S0000000_40;
import kotlin.jvm.internal.ALambdaS46S0010000_40;
import kotlin.jvm.internal.ALambdaS53S0001000_40;
import kotlin.jvm.internal.ALambdaS924S0100000_40;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes36.dex */
public final class DanGlobalPlayerListener implements OnUIPlayListener {
    public static final DanGlobalPlayerListener a;
    public static final CopyOnWriteArrayList<InterfaceC893803Un> b;
    public static final LinkedHashMap<String, C03V6> c;

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ OnUIPlayListener getWrapperedListener() {
        return OnUIPlayListener.CC.$default$getWrapperedListener(this);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onBufferedPercent(String str, long j, int i) {
        OnUIPlayListener.CC.$default$onBufferedPercent(this, str, j, i);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onBufferedTimeMs(String str, long j) {
        OnUIPlayListener.CC.$default$onBufferedTimeMs(this, str, j);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onBuffering(String str, boolean z) {
        OnUIPlayListener.CC.$default$onBuffering(this, str, z);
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
    public final /* synthetic */ void onDecoderBuffering(String str, boolean z, PlayerEvent playerEvent) {
        OnUIPlayListener.CC.$default$onDecoderBuffering(this, str, z, playerEvent);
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
    public final /* synthetic */ void onPlayCompleted(String str) {
        OnUIPlayListener.CC.$default$onPlayCompleted(this, str);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onPlayCompletedFirstTime(String str) {
        OnUIPlayListener.CC.$default$onPlayCompletedFirstTime(this, str);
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
    public final /* synthetic */ void onPlayFailed(String str, MediaError mediaError) {
        OnUIPlayListener.CC.$default$onPlayFailed(this, str, mediaError);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onPlayFailed(String str, MediaError mediaError, PlayerEvent playerEvent) {
        OnUIPlayListener.CC.$default$onPlayFailed(this, str, mediaError, playerEvent);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPlayPause(String str) {
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onPlayPrepare(String str) {
        OnUIPlayListener.CC.$default$onPlayPrepare(this, str);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onPlayPrepared(String str) {
        OnUIPlayListener.CC.$default$onPlayPrepared(this, str);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onPlayProgressChange(float f) {
        OnUIPlayListener.CC.$default$onPlayProgressChange(this, f);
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
    public final /* synthetic */ void onPlaying(String str) {
        OnUIPlayListener.CC.$default$onPlaying(this, str);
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
    public final /* synthetic */ void onPreparePlay(String str) {
        OnUIPlayListener.CC.$default$onPreparePlay(this, str);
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
    public final /* synthetic */ void onResumePlay(String str) {
        OnUIPlayListener.CC.$default$onResumePlay(this, str);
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
    public final /* synthetic */ void onVideoBitrateChanged(String str, IResolution iResolution, int i) {
        OnUIPlayListener.CC.$default$onVideoBitrateChanged(this, str, iResolution, i);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onVideoSizeChanged(String str, int i, int i2) {
        OnUIPlayListener.CC.$default$onVideoSizeChanged(this, str, i, i2);
    }

    static {
        DanGlobalPlayerListener danGlobalPlayerListener = new DanGlobalPlayerListener();
        a = danGlobalPlayerListener;
        b = new CopyOnWriteArrayList<>();
        c = new LinkedHashMap<>();
        C01VX.LIZ().addGlobalPlayListener(danGlobalPlayerListener);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPausePlay(String str) {
        OnUIPlayListener.CC.$default$onPausePlay(this, str);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPlayStop(String str) {
        c.remove(str);
        LIZIZ(str, AFLambdaS398S0000000_40.get$arr$(46));
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPlayCompleted(String str, int i) {
        LIZIZ(str, new ALambdaS53S0001000_40(i, 0));
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onSeekEnd(String str, boolean z) {
        LIZIZ(str, new ALambdaS46S0010000_40(z, 1));
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onSpeedChanged(String str, final float f) {
        LIZIZ(str, new Function1<InterfaceC893803Un, Unit>() { // from class: com.ss.android.ugc.aweme.feed.danmaku.widget.DanGlobalPlayerListener.onSpeedChanged.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC893803Un interfaceC893803Un) {
                InterfaceC893803Un it = interfaceC893803Un;
                Intrinsics.checkNotNullParameter(it, "it");
                it.LJLLJ(f);
                return Unit.INSTANCE;
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onMaskInfoCallback(String str, BarrageMaskData barrageMaskData) {
        C03V6 c03v6 = c.get(str);
        if (c03v6 == null || (c03v6.LIZ & 2) == 2) {
            return;
        }
        LIZIZ(str, new ALambdaS924S0100000_40(barrageMaskData, 74));
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPausePlay(String str, PlayerEvent playerEvent) {
        OnUIPlayListener.CC.$default$onPausePlay(this, str, playerEvent);
        C03V6 c03v6 = c.get(str);
        if (c03v6 != null) {
            c03v6.LIZ |= 2;
        }
        LIZIZ(str, AFLambdaS398S0000000_40.get$arr$(45));
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onRenderFirstFrame(String str, PlayerFirstFrameEvent playerFirstFrameEvent) {
        LinkedHashMap<String, C03V6> linkedHashMap = c;
        if (linkedHashMap.get(str) == null) {
            linkedHashMap.put(str, new C03V6());
        }
        LIZIZ(str, AFLambdaS398S0000000_40.get$arr$(47));
    }

    public static void LIZ(InterfaceC893803Un listener, boolean z) {
        C03V6 c03v6;
        Intrinsics.checkNotNullParameter(listener, "listener");
        CopyOnWriteArrayList<InterfaceC893803Un> copyOnWriteArrayList = b;
        if (!copyOnWriteArrayList.contains(listener)) {
            if (z && (c03v6 = c.get(listener.P0())) != null && (c03v6.LIZ & 1) == 1) {
                listener.onRenderFirstFrame();
                if ((c03v6.LIZ & 2) == 2) {
                    listener.onPlayPause();
                }
            }
            copyOnWriteArrayList.add(listener);
        }
    }

    public static void LIZIZ(String str, Function1 function1) {
        Iterator<InterfaceC893803Un> it = b.iterator();
        while (it.hasNext()) {
            InterfaceC893803Un next = it.next();
            if (next.isActive() && Intrinsics.areEqual(next.P0(), str)) {
                Intrinsics.checkNotNull(next);
                function1.invoke(next);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onResumePlay(String str, PlayerEvent playerEvent) {
        Long lValueOf;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onResumePlay: ");
        sb.append(str);
        sb.append(", event.current=");
        if (playerEvent != null) {
            lValueOf = Long.valueOf(playerEvent.LJFF);
        } else {
            lValueOf = null;
        }
        sb.append(lValueOf);
        sb.append('}');
        StringBuilderCache.release(sb);
        C03V6 c03v6 = c.get(str);
        if (c03v6 != null) {
            c03v6.LIZ &= -3;
        }
        LIZIZ(str, AFLambdaS398S0000000_40.get$arr$(48));
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onBuffering(String str, boolean z, PlayerEvent playerEvent) {
        LIZIZ(str, new ALambdaS46S0010000_40(z, 0));
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onSeekStart(String str, final int i, final float f) {
        LIZIZ(str, new Function1<InterfaceC893803Un, Unit>() { // from class: com.ss.android.ugc.aweme.feed.danmaku.widget.DanGlobalPlayerListener.onSeekStart.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC893803Un interfaceC893803Un) {
                InterfaceC893803Un it = interfaceC893803Un;
                Intrinsics.checkNotNullParameter(it, "it");
                it.LJLLLLLL(f, i);
                return Unit.INSTANCE;
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPlayProgressChange(String str, final long j, final long j2) {
        C03V6 c03v6 = c.get(str);
        if (c03v6 == null) {
            return;
        }
        c03v6.LIZIZ = j;
        if ((c03v6.LIZ & 2) == 2) {
            return;
        }
        LIZIZ(str, new Function1<InterfaceC893803Un, Unit>() { // from class: com.ss.android.ugc.aweme.feed.danmaku.widget.DanGlobalPlayerListener.onPlayProgressChange.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC893803Un interfaceC893803Un) {
                InterfaceC893803Un it = interfaceC893803Un;
                Intrinsics.checkNotNullParameter(it, "it");
                it.Q0(j, j2);
                return Unit.INSTANCE;
            }
        });
    }
}
