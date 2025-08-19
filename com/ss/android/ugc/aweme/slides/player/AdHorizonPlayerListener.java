package com.ss.android.ugc.aweme.slides.player;

import X.C1025120cfr;
import X.C1036660cyT;
import X.C1673830tYA;
import X.C951690alQ;
import X.InterfaceC20181013r3;
import androidx.lifecycle.ViewModelProvider;
import com.bytedance.ies.ugc.aweme.commercialize.splash.util.SplashAdLogger;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.ad.base.lifecycle.player.AdFeedPlayerVM;
import com.ss.android.ugc.aweme.player.sdk.model.IResolution;
import com.ss.android.ugc.playerkit.model.MediaError;
import com.ss.android.ugc.playerkit.model.PlayerFirstFrameEvent;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS853S0100000_22;
import org.json.JSONObject;

/* loaded from: classes28.dex */
public final class AdHorizonPlayerListener implements InterfaceC20181013r3 {
    public Map<String, Integer> a = MapsKt__MapsKt.emptyMap();
    public int b = -1;
    public int c = -1;
    public int d = -1;
    public final AdFeedPlayerVM e;
    public final Lazy f;

    @Override // X.InterfaceC20181013r3
    public final void LLILZIL() {
    }

    @Override // X.InterfaceC20181013r3
    public final void onBufferedPercent(String str, long j, int i) {
    }

    @Override // X.InterfaceC20181013r3
    public final void onBufferedTimeMs(String str, long j) {
    }

    @Override // X.InterfaceC20181013r3
    public final void onBuffering(String str, boolean z) {
    }

    @Override // X.InterfaceC20181013r3
    public final void onCompleteLoaded(String str, boolean z) {
    }

    @Override // X.InterfaceC20181013r3
    public final void onDecoderBuffering(String str, boolean z) {
    }

    @Override // X.InterfaceC20181013r3
    public final void onPausePlay(String str) {
    }

    @Override // X.InterfaceC20181013r3
    public final void onPlayCompleted(String str, int i) {
    }

    @Override // X.InterfaceC20181013r3
    public final void onPlayCompletedFirstTime(String str) {
    }

    @Override // X.InterfaceC20181013r3
    public final void onPlayFailed(String str, MediaError mediaError) {
    }

    @Override // X.InterfaceC20181013r3
    public final void onPlayPause(String str) {
    }

    @Override // X.InterfaceC20181013r3
    public final void onPlayPrepare(String str) {
    }

    @Override // X.InterfaceC20181013r3
    public final void onPlayRelease(String str) {
    }

    @Override // X.InterfaceC20181013r3
    public final void onPlayStop(String str) {
    }

    @Override // X.InterfaceC20181013r3
    public final void onPlayStop(String str, JSONObject jSONObject) {
    }

    @Override // X.InterfaceC20181013r3
    public final void onPlaying(String str) {
    }

    @Override // X.InterfaceC20181013r3
    public final void onPreRenderReady(String str) {
    }

    @Override // X.InterfaceC20181013r3
    public final void onPreparePlay(String str) {
    }

    @Override // X.InterfaceC20181013r3
    public final void onResumePlay(String str) {
    }

    @Override // X.InterfaceC20181013r3
    public final void onRetryOnError(String str, MediaError mediaError) {
    }

    @Override // X.InterfaceC20181013r3
    public final void onSeekEnd(String str, boolean z) {
    }

    @Override // X.InterfaceC20181013r3
    public final void onSeekStart(String str, int i, float f) {
    }

    @Override // X.InterfaceC20181013r3
    public final void onVideoBitrateChanged(String str, IResolution iResolution, int i) {
    }

    @Override // X.InterfaceC20181013r3
    public final void onVideoSizeChanged(String str, int i, int i2) {
    }

    public AdHorizonPlayerListener(C1025120cfr c1025120cfr) {
        ViewModelProvider viewModelProviderLIZ = C951690alQ.LIZ(c1025120cfr, null, true);
        this.e = viewModelProviderLIZ != null ? (AdFeedPlayerVM) viewModelProviderLIZ.get(AdFeedPlayerVM.class) : null;
        this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS853S0100000_22(c1025120cfr, 778));
    }

    @Override // X.InterfaceC20181013r3
    public final void onPlayCompleted(String str) {
        int iIntValue;
        C1673830tYA<Integer> c1673830tYA;
        SplashAdLogger splashAdLogger = SplashAdLogger.COMMON;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onPlayCompleted:");
        sb.append(this.a.get(str));
        splashAdLogger.d("AdSlidesPlayerListener", StringBuilderCache.release(sb));
        Integer num = this.a.get(str);
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 0;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("checkPlayCompleted:");
        sb2.append(iIntValue);
        sb2.append(" : ");
        sb2.append(this.c);
        splashAdLogger.d("AdSlidesPlayerListener", StringBuilderCache.release(sb2));
        if (iIntValue != this.c) {
            this.c = iIntValue;
            this.b = -1;
            AdFeedPlayerVM adFeedPlayerVM = this.e;
            if (adFeedPlayerVM != null && (c1673830tYA = adFeedPlayerVM.u) != null) {
                c1673830tYA.setValue(Integer.valueOf(iIntValue));
            }
        }
    }

    @Override // X.InterfaceC20181013r3
    public final void onRenderFirstFrame(String str, PlayerFirstFrameEvent playerFirstFrameEvent) {
        int iIntValue;
        C1673830tYA<Integer> c1673830tYA;
        C1673830tYA<String> c1673830tYA2;
        AdFeedPlayerVM adFeedPlayerVM = this.e;
        if (adFeedPlayerVM != null && (c1673830tYA2 = adFeedPlayerVM.s) != null) {
            c1673830tYA2.setValue(str);
        }
        SplashAdLogger splashAdLogger = SplashAdLogger.COMMON;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onRenderFirstFrame:");
        sb.append(this.a.get(str));
        splashAdLogger.d("AdSlidesPlayerListener", StringBuilderCache.release(sb));
        Integer num = this.a.get(str);
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 0;
        }
        this.d = iIntValue;
        this.b = -1;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("checkPlayStart:");
        sb2.append(iIntValue);
        sb2.append(" : ");
        sb2.append(this.b);
        splashAdLogger.d("AdSlidesPlayerListener", StringBuilderCache.release(sb2));
        if (iIntValue != this.b) {
            this.b = iIntValue;
            this.c = -1;
            AdFeedPlayerVM adFeedPlayerVM2 = this.e;
            if (adFeedPlayerVM2 != null && (c1673830tYA = adFeedPlayerVM2.f8461t) != null) {
                c1673830tYA.setValue(Integer.valueOf(iIntValue));
            }
        }
    }

    @Override // X.InterfaceC20181013r3
    public void onPlayerInternalEvent(String str, int i, JSONObject jSONObject) {
        C1036660cyT.onPlayerInternalEvent(this, str, i, jSONObject);
    }

    @Override // X.InterfaceC20181013r3
    public final void onPlayProgressChange(String str, long j, long j2) {
        int iIntValue;
        C1673830tYA<Pair<Integer, Long>> c1673830tYA;
        Integer num = this.a.get(str);
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 0;
        }
        if (this.d != iIntValue) {
            onRenderFirstFrame(str, null);
        }
        AdFeedPlayerVM adFeedPlayerVM = this.e;
        if (adFeedPlayerVM != null && (c1673830tYA = adFeedPlayerVM.w) != null) {
            c1673830tYA.setValue(new Pair<>(Integer.valueOf(iIntValue), Long.valueOf(j)));
        }
    }
}
