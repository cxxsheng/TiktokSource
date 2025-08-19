package com.ss.android.ugc.aweme.commerce.sdk.videosession;

import X.C0XNL;
import X.C19518811Hz;
import X.C20055213Sh;
import X.C20073313Zg;
import X.C20183113rO;
import X.C20183213rP;
import X.TextureViewSurfaceTextureListenerC20183313rQ;
import android.content.Context;
import android.view.MotionEvent;
import android.widget.RelativeLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.sdk.helper.ECALogService;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.shopping.api.video.AVScene;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeStatus;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener;
import com.ss.android.ugc.aweme.player.sdk.model.IResolution;
import com.ss.android.ugc.aweme.player.sdk.model.ManualResolution;
import com.ss.android.ugc.aweme.video.IPlayerManager;
import com.ss.android.ugc.aweme.video.PlayRequest;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.playerkit.model.BarrageMaskData;
import com.ss.android.ugc.playerkit.model.MediaError;
import com.ss.android.ugc.playerkit.model.PlayerEvent;
import com.ss.android.ugc.playerkit.model.PlayerFirstFrameEvent;
import com.ss.android.ugc.playerkit.session.Session;
import com.ss.android.ugc.playerkit.session.SessionManager;
import com.ss.android.ugc.playerkit.simapicommon.model.SimVideo;
import com.ss.android.ugc.playerkit.videoview.KeepSurfaceTextureView;
import defpackage.v2;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS871S0100000_40;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes36.dex */
public final class VideoPlayView extends RelativeLayout implements OnUIPlayListener {
    public static final /* synthetic */ int o = 0;
    public C20183113rO a;
    public Aweme b;
    public C20183213rP c;
    public KeepSurfaceTextureView d;
    public Function1<? super Long, Unit> e;
    public float f;
    public AVScene g;
    public boolean h;
    public int i;
    public int j;
    public boolean k;
    public final Lazy l;

    /* renamed from: m, reason: collision with root package name */
    public final ArrayList<OnUIPlayListener> f9122m;
    public final Lazy n;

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
    public final /* synthetic */ void onPausePlay(String str, PlayerEvent playerEvent) {
        OnUIPlayListener.CC.$default$onPausePlay(this, str, playerEvent);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onPlayCompleted(String str, int i) {
        OnUIPlayListener.CC.$default$onPlayCompleted(this, str, i);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onPlayCompletedFirstTime(String str, PlayerEvent playerEvent) {
        OnUIPlayListener.CC.$default$onPlayCompletedFirstTime(this, str, playerEvent);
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
    public final /* synthetic */ void onPlayPrepared(String str) {
        OnUIPlayListener.CC.$default$onPlayPrepared(this, str);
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
    public final /* synthetic */ void onPreparePlay(String str, PlayerEvent playerEvent) {
        OnUIPlayListener.CC.$default$onPreparePlay(this, str, playerEvent);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onRenderFirstFrame(String str, PlayerFirstFrameEvent playerFirstFrameEvent) {
        OnUIPlayListener.CC.$default$onRenderFirstFrame(this, str, playerFirstFrameEvent);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onRenderFirstFrameFromResume(String str) {
        OnUIPlayListener.CC.$default$onRenderFirstFrameFromResume(this, str);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onResumePlay(String str, PlayerEvent playerEvent) {
        OnUIPlayListener.CC.$default$onResumePlay(this, str, playerEvent);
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
    public final /* synthetic */ void onSpeedChanged(String str, float f) {
        OnUIPlayListener.CC.$default$onSpeedChanged(this, str, f);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onVideoBitrateChanged(String str, IResolution iResolution, int i) {
        OnUIPlayListener.CC.$default$onVideoBitrateChanged(this, str, iResolution, i);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onVideoSizeChanged(String str, int i, int i2) {
        OnUIPlayListener.CC.$default$onVideoSizeChanged(this, str, i, i2);
    }

    public final AVScene getAvScene() {
        return this.g;
    }

    public final KeepSurfaceTextureView getTextureView() {
        return this.d;
    }

    public final IPlayerManager getPlayerManager() {
        return getSmartPlayer();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.h = false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.h = true;
    }

    private final IPlayerManager getSmartPlayer() {
        return (IPlayerManager) this.l.getValue();
    }

    private final TextureViewSurfaceTextureListenerC20183313rQ getSurfaceListener() {
        return (TextureViewSurfaceTextureListenerC20183313rQ) this.n.getValue();
    }

    public final long getWatchedDuration() {
        IPlayerManager iPlayerManager;
        C20183213rP c20183213rP = this.c;
        if (c20183213rP == null || (iPlayerManager = c20183213rP.LIZLLL) == null) {
            return 0L;
        }
        return iPlayerManager.getWatchedDuration();
    }

    public final void LIZ() {
        IPlayerManager iPlayerManager;
        C20183113rO c20183113rO = this.a;
        if (c20183113rO != null) {
            Integer numValueOf = Integer.valueOf(c20183113rO.LJFF);
            if (numValueOf.intValue() > 0) {
                int iIntValue = numValueOf.intValue();
                C20183213rP c20183213rP = this.c;
                if (c20183213rP != null && (iPlayerManager = c20183213rP.LIZLLL) != null) {
                    iPlayerManager.LIZIZ(iIntValue);
                }
            }
        }
    }

    public final void LIZIZ() {
        IPlayerManager iPlayerManager;
        IPlayerManager iPlayerManager2;
        C20183213rP c20183213rP = this.c;
        if (c20183213rP != null && (iPlayerManager2 = c20183213rP.LIZLLL) != null) {
            iPlayerManager2.LJIIIZ();
        }
        C20183213rP c20183213rP2 = this.c;
        if (c20183213rP2 != null && (iPlayerManager = c20183213rP2.LIZLLL) != null) {
            iPlayerManager.stopSamplePlayProgress();
        }
    }

    public final void LIZJ() {
        this.b.getClass();
        C20183113rO c20183113rO = this.a;
        c20183113rO.getClass();
        String str = c20183113rO.LJII;
        if (Intrinsics.areEqual(str, "reuse")) {
            if (this.c == null) {
                KeepSurfaceTextureView keepSurfaceTextureView = new KeepSurfaceTextureView(getContext(), null);
                this.d = keepSurfaceTextureView;
                addView(keepSurfaceTextureView, -1, -1);
                this.c = new C20183213rP(this.d, this, this.g);
            }
        } else if (Intrinsics.areEqual(str, "layer") && this.k) {
            KeepSurfaceTextureView keepSurfaceTextureView2 = new KeepSurfaceTextureView(getContext(), null);
            this.d = keepSurfaceTextureView2;
            addView(keepSurfaceTextureView2, -1, -1);
            this.c = new C20183213rP(this.d, this, this.g);
        }
        C20183213rP c20183213rP = this.c;
        if (c20183213rP != null) {
            c20183213rP.LIZLLL = getSmartPlayer();
        }
        KeepSurfaceTextureView keepSurfaceTextureView3 = this.d;
        if (keepSurfaceTextureView3 != null) {
            keepSurfaceTextureView3.setSurfaceTextureListener(getSurfaceListener());
        }
        C20183213rP c20183213rP2 = this.c;
        if (c20183213rP2 != null) {
            c20183213rP2.LJ = this.b;
        }
        LJ(new ALambdaS871S0100000_40(this, 84));
    }

    public final void setAvScene(AVScene aVScene) {
        Intrinsics.checkNotNullParameter(aVScene, "<set-?>");
        this.g = aVScene;
    }

    public final void setPlayListener(OnUIPlayListener playListener) {
        Intrinsics.checkNotNullParameter(playListener, "playListener");
        this.f9122m.add(playListener);
    }

    public final void setSpeed(float f) {
        IPlayerManager iPlayerManager;
        this.f = f;
        C20183213rP c20183213rP = this.c;
        if (c20183213rP != null && (iPlayerManager = c20183213rP.LIZLLL) != null) {
            iPlayerManager.setSpeed(f);
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onBuffering(boolean z) {
        new HashMap();
        Iterator<OnUIPlayListener> it = this.f9122m.iterator();
        while (it.hasNext()) {
            it.next().onBuffering(z);
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onDecoderBuffering(boolean z) {
        new HashMap();
        Iterator<OnUIPlayListener> it = this.f9122m.iterator();
        while (it.hasNext()) {
            it.next().onDecoderBuffering(z);
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPlayPrepare(String str) {
        Iterator<OnUIPlayListener> it = this.f9122m.iterator();
        while (it.hasNext()) {
            it.next().onPlayPrepare(str);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VideoPlayView(Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.f = 1.0f;
        this.g = AVScene.CONTENT_DEFAULT;
        this.i = 1;
        this.j = 1;
        this.l = LazyKt__LazyJVMKt.lazy(new ALambdaS871S0100000_40(this, 85));
        this.f9122m = new ArrayList<>();
        this.n = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new ALambdaS871S0100000_40(this, 86));
    }

    public final void LJFF(Aweme aweme) {
        String str;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        if (!Intrinsics.areEqual(this.b, aweme)) {
            C20183113rO c20183113rO = this.a;
            if (c20183113rO != null) {
                str = c20183113rO.LJII;
            } else {
                str = null;
            }
            if (Intrinsics.areEqual(str, "layer")) {
                this.k = true;
            }
        }
        this.b = aweme;
    }

    public final boolean LJI(String str) {
        String aid;
        Aweme aweme = this.b;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        if (!Intrinsics.areEqual(str, aid) && !Intrinsics.areEqual(str, (Object) null) && !Intrinsics.areEqual(str, (Object) null)) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPausePlay(String str) {
        if (LJI(str)) {
            new HashMap();
        }
        Iterator<OnUIPlayListener> it = this.f9122m.iterator();
        while (it.hasNext()) {
            it.next().onPausePlay(str);
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPlayCompletedFirstTime(String str) {
        if (LJI(str)) {
            new HashMap();
        }
        Iterator<OnUIPlayListener> it = this.f9122m.iterator();
        while (it.hasNext()) {
            it.next().onPlayCompletedFirstTime(str);
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPlayFailed(MediaError error) {
        Intrinsics.checkNotNullParameter(error, "error");
        if (LJI(error.sourceId)) {
            new HashMap();
        }
        Iterator<OnUIPlayListener> it = this.f9122m.iterator();
        while (it.hasNext()) {
            it.next().onPlayFailed(error);
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPreparePlay(String str) {
        if (LJI(str)) {
            new HashMap();
        }
        Iterator<OnUIPlayListener> it = this.f9122m.iterator();
        while (it.hasNext()) {
            it.next().onPreparePlay(str);
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onRenderReady(PlayerEvent playerEvent) {
        IPlayerManager iPlayerManager;
        Intrinsics.checkNotNullParameter(playerEvent, "playerEvent");
        if (LJI(playerEvent.LIZ)) {
            new HashMap();
        }
        Iterator<OnUIPlayListener> it = this.f9122m.iterator();
        while (it.hasNext()) {
            it.next().onRenderReady(playerEvent);
        }
        C20183213rP c20183213rP = this.c;
        if (c20183213rP != null && (iPlayerManager = c20183213rP.LIZLLL) != null) {
            iPlayerManager.setSpeed(this.f);
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onResumePlay(String str) {
        if (LJI(str)) {
            new HashMap();
        }
        Iterator<OnUIPlayListener> it = this.f9122m.iterator();
        while (it.hasNext()) {
            it.next().onResumePlay(str);
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onRetryOnError(MediaError obj) {
        Intrinsics.checkNotNullParameter(obj, "obj");
        MapsKt__MapsKt.hashMapOf(TuplesKt.to("message", obj.toString()));
        Iterator<OnUIPlayListener> it = this.f9122m.iterator();
        while (it.hasNext()) {
            it.next().onRetryOnError(obj);
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.videosession.VideoPlayView", "com_ss_android_ugc_aweme_commerce_sdk_videosession_VideoPlayView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPlayCompleted(String str) {
        if (LJI(str)) {
            int i = this.i;
            this.i = i + 1;
            MapsKt__MapsKt.hashMapOf(TuplesKt.to("times", Integer.valueOf(i)));
            C20183113rO c20183113rO = this.a;
            if (c20183113rO != null && !c20183113rO.LIZJ) {
                LIZIZ();
            }
        }
        Iterator<OnUIPlayListener> it = this.f9122m.iterator();
        while (it.hasNext()) {
            it.next().onPlayCompleted(str);
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPlayProgressChange(float f) {
        long currentPosition;
        Long lValueOf;
        IPlayerManager iPlayerManager;
        IPlayerManager iPlayerManager2;
        Pair[] pairArr = new Pair[1];
        C20183213rP c20183213rP = this.c;
        if (c20183213rP != null && (iPlayerManager2 = c20183213rP.LIZLLL) != null) {
            currentPosition = iPlayerManager2.getCurrentPosition();
        } else {
            currentPosition = 0;
        }
        pairArr[0] = TuplesKt.to("progress", Integer.valueOf((int) currentPosition));
        MapsKt__MapsKt.hashMapOf(pairArr);
        Function1<? super Long, Unit> function1 = this.e;
        if (function1 != null) {
            C20183213rP c20183213rP2 = this.c;
            if (c20183213rP2 != null && (iPlayerManager = c20183213rP2.LIZLLL) != null) {
                lValueOf = Long.valueOf(iPlayerManager.getCurrentPosition());
            } else {
                lValueOf = null;
            }
            function1.invoke(lValueOf);
        }
        Iterator<OnUIPlayListener> it = this.f9122m.iterator();
        while (it.hasNext()) {
            it.next().onPlayProgressChange(f);
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onRenderFirstFrame(PlayerFirstFrameEvent event) {
        String str;
        Intrinsics.checkNotNullParameter(event, "event");
        if (LJI(event.getId())) {
            new HashMap();
            C20183113rO c20183113rO = this.a;
            String str2 = null;
            if (c20183113rO != null) {
                str = c20183113rO.LJII;
            } else {
                str = null;
            }
            if (Intrinsics.areEqual(str, "reuse")) {
                setAlpha(1.0f);
            }
            C20183113rO c20183113rO2 = this.a;
            if (c20183113rO2 != null) {
                str2 = c20183113rO2.LJII;
            }
            if (Intrinsics.areEqual(str2, "layer") && getChildCount() == 2) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeViewAt(this, 0);
            }
        }
        Iterator<OnUIPlayListener> it = this.f9122m.iterator();
        while (it.hasNext()) {
            it.next().onRenderFirstFrame(event);
        }
    }

    public final void LJ(final Function0<Unit> function0) {
        Aweme aweme;
        Function1 function1;
        Video video;
        Aweme aweme2;
        AwemeStatus status;
        C20183213rP c20183213rP = this.c;
        if (c20183213rP != null) {
            C20183113rO c20183113rO = this.a;
            Intrinsics.checkNotNull(c20183113rO);
            int i = c20183113rO.LJI;
            if (!c20183213rP.LJFF.isTextureAvailable() || ((aweme = c20183213rP.LJ) != null && aweme.getStatus() != null && (aweme2 = c20183213rP.LJ) != null && (status = aweme2.getStatus()) != null && status.isDelete())) {
                if (!this.h) {
                    TimonTransmit.android_view_View_postDelayed(this, new Runnable() { // from class: X.13rS
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            this.a.LJ(function0);
                        }
                    }, 100L);
                    return;
                }
            } else {
                Aweme aweme3 = c20183213rP.LJ;
                if (aweme3 != null) {
                    C19518811Hz c19518811Hz = c20183213rP.LJI;
                    c19518811Hz.getClass();
                    Object obj = ((LinkedHashMap) c19518811Hz.LIZ).get(Aweme.class);
                    if (obj != null && TypeIntrinsics.isFunctionOfArity(obj, 1) && (function1 = (Function1) obj) != null && (video = (Video) function1.invoke(aweme3)) != null) {
                        IPlayerManager iPlayerManager = c20183213rP.LIZLLL;
                        if (iPlayerManager != null) {
                            iPlayerManager.setOnUIPlayListener(c20183213rP.LIZ);
                        }
                        IPlayerManager iPlayerManager2 = c20183213rP.LIZLLL;
                        if (iPlayerManager2 != null) {
                            iPlayerManager2.setSurface(c20183213rP.LJFF.getSurface());
                        }
                        Session sessionLJI = SessionManager.LJJIIZ.LJI();
                        Aweme aweme4 = c20183213rP.LJ;
                        if (aweme4 != null && Intrinsics.areEqual(sessionLJI.sourceId, aweme4.getAid())) {
                            IPlayerManager iPlayerManager3 = c20183213rP.LIZLLL;
                            if (iPlayerManager3 != null) {
                                iPlayerManager3.LLD(video, c20183213rP.LIZ, i, "commerce_video_control");
                            }
                        } else {
                            IPlayerManager iPlayerManager4 = c20183213rP.LIZLLL;
                            if (iPlayerManager4 != null) {
                                C20073313Zg c20073313Zg = new C20073313Zg();
                                c20073313Zg.LIZ.LJII = true;
                                SimVideo simVideoLJIIIZ = C20055213Sh.LJIIIZ(video);
                                PlayRequest playRequest = c20073313Zg.LIZ;
                                playRequest.LIZJ = simVideoLJIIIZ;
                                playRequest.LJIIIZ = true;
                                playRequest.setInitialStartTimeMs(i);
                                c20073313Zg.LJFF(c20183213rP.LIZJ.getTag());
                                c20073313Zg.LJ(c20183213rP.LIZJ.getSubTag());
                                ECALogService eCALogService = ECALogService.INSTANCE;
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("init tag: ");
                                sb.append(c20183213rP.LIZJ.getTag());
                                sb.append(", subTag: ");
                                sb.append(c20183213rP.LIZJ.getSubTag());
                                eCALogService.logINFO("VideoControl", StringBuilderCache.release(sb));
                                iPlayerManager4.LJLJLLL(c20073313Zg.LIZ());
                            }
                        }
                    }
                }
            }
            if (function0 == null) {
                return;
            }
            function0.invoke();
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onSeekEnd(String str, boolean z) {
        Iterator<OnUIPlayListener> it = this.f9122m.iterator();
        while (it.hasNext()) {
            it.next().onSeekEnd(str, z);
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onSeekStart(String str, int i, float f) {
        Iterator<OnUIPlayListener> it = this.f9122m.iterator();
        while (it.hasNext()) {
            it.next().onSeekStart(str, i, f);
        }
    }
}
