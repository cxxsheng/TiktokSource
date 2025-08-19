package com.bytedance.ies.ugc.aweme.photos.detail.slides.mob.horizon;

import X.C1660030tBu;
import X.C1664670tJO;
import X.C1664690tJQ;
import X.C20092213cj;
import X.C2209221BRt;
import X.RunnableC1665890tLM;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.Observer;
import androidx.lifecycle.OnLifecycleEvent;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.horizon.api.ICommonHorizonView;
import com.ss.android.ugc.aweme.horizon.model.CommonHorizonParams;
import com.ss.android.ugc.aweme.horizon.model.HorizonEnterFrom;
import com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener;
import com.ss.android.ugc.aweme.player.sdk.model.IResolution;
import com.ss.android.ugc.aweme.player.sdk.model.ManualResolution;
import com.ss.android.ugc.playerkit.model.BarrageMaskData;
import com.ss.android.ugc.playerkit.model.MediaError;
import com.ss.android.ugc.playerkit.model.PlayerEvent;
import com.ss.android.ugc.playerkit.model.PlayerFirstFrameEvent;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS864S0100000_33;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes28.dex */
public class HorizonSlidesActivePlayMob extends HorizonSlidesAbsPlayMob implements OnUIPlayListener {
    public boolean B;
    public final boolean C;
    public RunnableC1665890tLM D;
    public final Lazy E;
    public final Lazy F;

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
    public final /* synthetic */ void onBuffering(String str, boolean z, PlayerEvent playerEvent) {
        OnUIPlayListener.CC.$default$onBuffering(this, str, z, playerEvent);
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
    public final /* synthetic */ void onMaskInfoCallback(String str, BarrageMaskData barrageMaskData) {
        OnUIPlayListener.CC.$default$onMaskInfoCallback(this, str, barrageMaskData);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onPausePlay(String str) {
        OnUIPlayListener.CC.$default$onPausePlay(this, str);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onPausePlay(String str, PlayerEvent playerEvent) {
        OnUIPlayListener.CC.$default$onPausePlay(this, str, playerEvent);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onPlayCompleted(String str) {
        OnUIPlayListener.CC.$default$onPlayCompleted(this, str);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onPlayCompleted(String str, int i) {
        OnUIPlayListener.CC.$default$onPlayCompleted(this, str, i);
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
    public final /* synthetic */ void onPlayPause(String str) {
        OnUIPlayListener.CC.$default$onPlayPause(this, str);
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
    public final /* synthetic */ void onPlayProgressChange(String str, long j, long j2) {
        OnUIPlayListener.CC.$default$onPlayProgressChange(this, str, j, j2);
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
    public final /* synthetic */ void onPlayStop(String str) {
        OnUIPlayListener.CC.$default$onPlayStop(this, str);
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
    public final /* synthetic */ void onResumePlay(String str, PlayerEvent playerEvent) {
        OnUIPlayListener.CC.$default$onResumePlay(this, str, playerEvent);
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
    public final /* synthetic */ void onSeekEnd(String str, boolean z) {
        OnUIPlayListener.CC.$default$onSeekEnd(this, str, z);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onSeekStart(String str, int i, float f) {
        OnUIPlayListener.CC.$default$onSeekStart(this, str, i, f);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onSpeedChanged(String str, float f) {
        OnUIPlayListener.CC.$default$onSpeedChanged(this, str, f);
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.detail.slides.mob.horizon.HorizonSlidesAbsPlayMob, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
        if (event == Lifecycle.Event.ON_RESUME) {
            onLifecycleResume();
        } else if (event == Lifecycle.Event.ON_PAUSE) {
            onLifecyclePause();
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onVideoBitrateChanged(String str, IResolution iResolution, int i) {
        OnUIPlayListener.CC.$default$onVideoBitrateChanged(this, str, iResolution, i);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onVideoSizeChanged(String str, int i, int i2) {
        OnUIPlayListener.CC.$default$onVideoSizeChanged(this, str, i, i2);
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
    private final void onLifecyclePause() {
        LJJIJLIJ("LifecyclePause", true);
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
    private final void onLifecycleResume() {
        LJJIJL("LifecycleResume", false);
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.detail.slides.mob.horizon.HorizonSlidesAbsPlayMob
    public final boolean LJIJJ() {
        if (!this.r && !this.B) {
            return false;
        }
        return true;
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.detail.slides.mob.horizon.HorizonSlidesAbsPlayMob, X.InterfaceC1661570tEO
    public void unbind() {
        super.unbind();
        RunnableC1665890tLM runnableC1665890tLM = this.D;
        if (runnableC1665890tLM != null) {
            this.D = null;
            ThreadUtils.LIZ(runnableC1665890tLM);
        }
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.detail.slides.mob.horizon.HorizonSlidesAbsPlayMob
    public final void onPause() {
        RunnableC1665890tLM runnableC1665890tLM = this.D;
        if (runnableC1665890tLM != null) {
            this.D = null;
            ThreadUtils.LIZ(runnableC1665890tLM);
        }
        LJJIJLIJ("LoopInactive", false);
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.detail.slides.mob.horizon.HorizonSlidesAbsPlayMob
    public final void LJJIFFI() {
        super.LJJIFFI();
        if (this.C) {
            C20092213cj.b.LJFF(this);
        }
        C2209221BRt c2209221BRt = (C2209221BRt) this.F.getValue();
        if (c2209221BRt != null) {
            LifecycleOwner lifecycleOwnerLJIILIIL = this.f;
            if (lifecycleOwnerLJIILIIL == null && (lifecycleOwnerLJIILIIL = LJIILIIL()) == null) {
                return;
            }
            c2209221BRt.c.LIZJ(lifecycleOwnerLJIILIIL, (Observer) this.E.getValue(), "page_root");
        }
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.detail.slides.mob.horizon.HorizonSlidesAbsPlayMob
    public final void LJJIJIL() {
        super.LJJIJIL();
        if (this.C) {
            C20092213cj.b.LJI(this);
        }
        C2209221BRt c2209221BRt = (C2209221BRt) this.F.getValue();
        if (c2209221BRt != null) {
            c2209221BRt.c.LJ("page_root", (Observer) this.E.getValue());
        }
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.detail.slides.mob.horizon.HorizonSlidesAbsPlayMob
    public final void LJIL(boolean z) {
        RunnableC1665890tLM runnableC1665890tLM = this.D;
        if (runnableC1665890tLM != null) {
            this.D = null;
            ThreadUtils.LIZ(runnableC1665890tLM);
        }
        LJJIJL("LoopActive", true);
        LJJIIZ("LoopActive", false);
    }

    public static Boolean LJJIL(Fragment fragment) {
        if (fragment == null) {
            return null;
        }
        if (fragment.isResumed() && fragment.isVisible() && fragment.getUserVisibleHint()) {
            for (Fragment parentFragment = fragment.getParentFragment(); parentFragment != null; parentFragment = parentFragment.getParentFragment()) {
                if (!parentFragment.isResumed() || !parentFragment.isVisible() || !parentFragment.getUserVisibleHint()) {
                    return Boolean.FALSE;
                }
            }
            return Boolean.TRUE;
        }
        return Boolean.FALSE;
    }

    public final void LJJIJL(String str, boolean z) {
        if (this.B) {
            return;
        }
        if (z) {
            LJJIZ(str, "", true);
            return;
        }
        if (Intrinsics.areEqual(LJJIL(this.f), Boolean.FALSE)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("activePage: trigger=");
            sb.append(str);
            sb.append(" NotVisibleToUser");
            LJIIL(StringBuilderCache.release(sb));
            return;
        }
        LJJIZ(str, "", true);
    }

    public final void LJJIJLIJ(String str, boolean z) {
        Lifecycle.State currentState;
        if (!this.B || this.d == HorizonEnterFrom.PIP) {
            return;
        }
        if (z) {
            LJJIZ(str, "", false);
            return;
        }
        Lifecycle lifecycle = (Lifecycle) this.g.getValue();
        if (lifecycle != null && (currentState = lifecycle.getCurrentState()) != null && !currentState.isAtLeast(Lifecycle.State.RESUMED)) {
            LJJIZ(str, "NotResumed", false);
            return;
        }
        if (Intrinsics.areEqual(LJJIL(this.f), Boolean.FALSE)) {
            LJJIZ(str, "NotVisibleToUser", false);
        } else if (this.B && this.f != null) {
            RunnableC1665890tLM runnableC1665890tLM = new RunnableC1665890tLM(this, str, 1);
            this.D = runnableC1665890tLM;
            ThreadUtils.LIZJ(50L, runnableC1665890tLM);
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onRenderFirstFrame(String str, PlayerFirstFrameEvent playerFirstFrameEvent) {
        C1664670tJO c1664670tJO;
        boolean z;
        if (str == null) {
            return;
        }
        if (!this.B) {
            if (Intrinsics.areEqual(LJJIL(this.f), Boolean.TRUE)) {
                this.B = true;
            } else {
                return;
            }
        }
        Aweme aweme = this.n;
        if (aweme == null || !Intrinsics.areEqual(str, aweme.getAid())) {
            return;
        }
        C1664690tJQ c1664690tJQLJIJI = LJIJI();
        if (c1664690tJQLJIJI != null && (c1664670tJO = c1664690tJQLJIJI.LIZ) != null) {
            synchronized (c1664670tJO) {
                z = c1664670tJO.g;
            }
            if (z && !c1664670tJO.LIZJ()) {
                return;
            }
        }
        LJJIIZ("FirstFrame", true);
    }

    public final void LJJIZ(String str, String str2, boolean z) {
        if (this.B == z) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setPageActive: isActive=");
        sb.append(z);
        sb.append(", isSelected=");
        sb.append(this.s);
        sb.append(", trigger=");
        sb.append(str);
        sb.append(' ');
        sb.append(str2);
        LJIIL(StringBuilderCache.release(sb));
        this.B = z;
        int i = C1660030tBu.LIZ[this.d.ordinal()];
        if (i != 1 && i != 3) {
            if ((i == 4 || i == 5 || i == 6) && !Intrinsics.areEqual(this.u, Boolean.TRUE)) {
                return;
            }
        } else if (!Intrinsics.areEqual(this.s, Boolean.TRUE)) {
            return;
        }
        if (!z) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(str);
            sb2.append(' ');
            sb2.append(str2);
            LJJI(StringBuilderCache.release(sb2));
            return;
        }
        if (!Intrinsics.areEqual(str, "LoopActive")) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(str);
            sb3.append(' ');
            sb3.append(str2);
            LJJII(StringBuilderCache.release(sb3));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HorizonSlidesActivePlayMob(ViewGroup container, CommonHorizonParams params, ICommonHorizonView photosView, HorizonEnterFrom enterFrom) {
        super(container, params, photosView, enterFrom);
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(photosView, "photosView");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        int i = C1660030tBu.LIZ[enterFrom.ordinal()];
        boolean z = true;
        if (i != 1 && i != 2) {
            z = false;
        }
        this.C = z;
        this.E = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 105));
        this.F = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 106));
    }
}
