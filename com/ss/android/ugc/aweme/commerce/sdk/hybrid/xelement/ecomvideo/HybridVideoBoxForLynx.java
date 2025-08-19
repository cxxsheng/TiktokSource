package com.ss.android.ugc.aweme.commerce.sdk.hybrid.xelement.ecomvideo;

import X.AnonymousClass1440;
import X.C015P;
import X.C0LOC;
import X.C0O2J;
import X.C0XNL;
import X.C0YVD;
import X.C13T1;
import X.C202461143s;
import X.C214300lO;
import X.C592460N5l;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.SurfaceTexture;
import android.net.Uri;
import android.view.MotionEvent;
import android.view.TextureView;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.hybrid.ui.IHybridVideoBoxView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.bullet.kit.resourceloader.ResourceLoader;
import com.bytedance.ies.bullet.kit.resourceloader.ResourceLoaderService;
import com.bytedance.ies.bullet.service.base.ResourceInfo;
import com.bytedance.ies.bullet.service.base.resourceloader.config.TaskConfig;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.drawable.ScalingUtils;
import com.facebook.drawee.generic.GenericDraweeHierarchy;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.commerce.sdk.hybrid.xelement.ecomvideo.animation.MallHomePageDetailFeedAnimExtension;
import com.ss.android.ugc.aweme.components.video.playbox.VideoEventReporter;
import com.ss.android.ugc.aweme.detail.arch.DetailFeedRouter;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener;
import com.ss.android.ugc.aweme.player.sdk.model.IResolution;
import com.ss.android.ugc.aweme.player.sdk.model.ManualResolution;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.video.IPlayerManager;
import com.ss.android.ugc.aweme.video.control.AVScene;
import com.ss.android.ugc.aweme.video.control.VideoControl;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.playerkit.model.BarrageMaskData;
import com.ss.android.ugc.playerkit.model.MediaError;
import com.ss.android.ugc.playerkit.model.PlayerEvent;
import com.ss.android.ugc.playerkit.model.PlayerFirstFrameEvent;
import com.ss.android.ugc.playerkit.videoview.KeepSurfaceTextureView;
import defpackage.v2;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import org.greenrobot.eventbus.Subscribe;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes36.dex */
public final class HybridVideoBoxForLynx extends IHybridVideoBoxView implements OnUIPlayListener, View.OnAttachStateChangeListener {
    public VideoControl A;
    public Function2<? super String, ? super Map<String, ? extends Object>, Unit> B;
    public final Lazy C;
    public final Lazy D;
    public KeepSurfaceTextureView E;
    public KeepSurfaceTextureView F;
    public final RemoteImageView G;
    public boolean b;
    public Uri c;
    public Aweme d;
    public boolean e;
    public int f;
    public String g;
    public boolean h;
    public int i;
    public boolean j;
    public String k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public float f9077m;
    public boolean n;
    public String o;
    public boolean p;
    public boolean q;
    public boolean r;
    public int s;

    /* renamed from: t, reason: collision with root package name */
    public int f9078t;
    public final VideoEventReporter u;
    public float[] v;
    public final ResourceLoaderService w;
    public boolean x;
    public int y;
    public boolean z;

    @Override // com.bytedance.android.ec.hybrid.ui.IHybridVideoBoxView
    public final void LIZJ(Function1<? super Bitmap, Unit> cb) {
        Intrinsics.checkNotNullParameter(cb, "cb");
    }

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
    public final /* synthetic */ void onPlayCompleted(String str, int i) {
        OnUIPlayListener.CC.$default$onPlayCompleted(this, str, i);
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
    public final /* synthetic */ void onPlayFailed(String str, MediaError mediaError, PlayerEvent playerEvent) {
        OnUIPlayListener.CC.$default$onPlayFailed(this, str, mediaError, playerEvent);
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
    public final /* synthetic */ void onResumePlay(String str, PlayerEvent playerEvent) {
        OnUIPlayListener.CC.$default$onResumePlay(this, str, playerEvent);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onRetryOnError(MediaError mediaError) {
        OnUIPlayListener.CC.$default$onRetryOnError(this, mediaError);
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

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onVideoBitrateChanged(String str, IResolution iResolution, int i) {
        OnUIPlayListener.CC.$default$onVideoBitrateChanged(this, str, iResolution, i);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onVideoSizeChanged(String str, int i, int i2) {
        OnUIPlayListener.CC.$default$onVideoSizeChanged(this, str, i, i2);
    }

    @Override // com.bytedance.android.ec.hybrid.ui.IHybridVideoBoxView
    public final void LIZ() {
        onViewDetachedFromWindow(this);
    }

    static {
        new Object() { // from class: X.0NCT
        };
    }

    private final IPlayerManager getPlayer() {
        return (IPlayerManager) this.C.getValue();
    }

    private final AnonymousClass1440 getSurfaceListener() {
        return (AnonymousClass1440) this.D.getValue();
    }

    @Override // com.bytedance.android.ec.hybrid.ui.IHybridVideoBoxView
    public final boolean LJ() {
        IPlayerManager player = getPlayer();
        if (player == null || !player.isPlaying()) {
            return false;
        }
        return true;
    }

    @Override // com.bytedance.android.ec.hybrid.ui.IHybridVideoBoxView
    public final void LJI() {
        IPlayerManager player;
        VideoControl videoControl = this.A;
        if (videoControl != null) {
            videoControl.LJFF();
        }
        this.u.LJIIJ();
        if (this.f > 0 && (player = getPlayer()) != null) {
            player.stopSamplePlayProgress();
        }
        this.z = true;
    }

    @Override // com.bytedance.android.ec.hybrid.ui.IHybridVideoBoxView
    public int getDuration() {
        IPlayerManager iPlayerManager;
        Video video;
        Aweme aweme = this.d;
        if (aweme != null && (video = aweme.getVideo()) != null) {
            return video.getDuration();
        }
        VideoControl videoControl = this.A;
        if (videoControl != null && (iPlayerManager = videoControl.LIZIZ) != null) {
            return (int) iPlayerManager.getDuration();
        }
        return 0;
    }

    public final void LJIIJ() {
        IPlayerManager player;
        if (this.p) {
            return;
        }
        if (this.f > 0 && (player = getPlayer()) != null) {
            player.stopSamplePlayProgress();
        }
        VideoControl videoControl = this.A;
        if (videoControl != null) {
            videoControl.LJFF();
        }
        VideoControl videoControl2 = this.A;
        if (videoControl2 != null) {
            videoControl2.LIZJ();
        }
    }

    @Override // android.widget.RelativeLayout, android.view.View, android.view.ViewParent
    public final void requestLayout() {
        super.requestLayout();
        if (!this.q && getWidth() > 0 && getHeight() > 0) {
            measure(View.MeasureSpec.makeMeasureSpec(getWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(getHeight(), 1073741824));
            layout(getPaddingLeft() + getLeft(), getPaddingTop() + getTop(), getWidth() + getPaddingLeft() + getLeft(), getHeight() + getPaddingTop() + getTop());
        }
    }

    @Override // com.bytedance.android.ec.hybrid.ui.IHybridVideoBoxView
    public void setAutoPlay(boolean z) {
        this.h = z;
    }

    @Override // com.bytedance.android.ec.hybrid.ui.IHybridVideoBoxView
    public void setDeviceChangeAware(boolean z) {
        this.l = z;
    }

    @Override // com.bytedance.android.ec.hybrid.ui.IHybridVideoBoxView
    public void setLoop(boolean z) {
        this.j = z;
    }

    @Override // com.bytedance.android.ec.hybrid.ui.IHybridVideoBoxView
    public void setRate(int i) {
        this.f = i;
    }

    @Override // com.bytedance.android.ec.hybrid.ui.IHybridVideoBoxView
    public void setStateChangeReporter(Function2<? super String, ? super Map<String, ? extends Object>, Unit> function2) {
        this.B = function2;
    }

    @Override // com.bytedance.android.ec.hybrid.ui.IHybridVideoBoxView
    public final void LJFF(boolean z) {
        if (this.n) {
            LJIILIIL(z);
        }
    }

    public final boolean LJIIJJI(boolean z) {
        if (z) {
            this.n = true;
        }
        return z;
    }

    @Subscribe
    public final void onEvent(C202461143s event) {
        Intrinsics.checkNotNullParameter(event, "event");
        throw null;
    }

    @Override // com.bytedance.android.ec.hybrid.ui.IHybridVideoBoxView
    public void setObjectFit(String objectFit) {
        Intrinsics.checkNotNullParameter(objectFit, "objectFit");
        this.g = objectFit;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View v) {
        Intrinsics.checkNotNullParameter(v, "v");
        this.p = false;
    }

    @Override // com.bytedance.android.ec.hybrid.ui.IHybridVideoBoxView
    public void setInitTime(int i) {
        boolean z;
        if (this.i != i) {
            z = true;
        } else {
            z = false;
        }
        LJIIJJI(z);
        this.i = i;
    }

    @Override // com.bytedance.android.ec.hybrid.ui.IHybridVideoBoxView
    public void setLogExtra(HashMap<String, Object> logExtra) {
        Intrinsics.checkNotNullParameter(logExtra, "logExtra");
        this.u.LJIIL(logExtra);
    }

    @Override // com.bytedance.android.ec.hybrid.ui.IHybridVideoBoxView
    public void setMuted(boolean z) {
        boolean z2;
        if (this.e != z) {
            z2 = true;
        } else {
            z2 = false;
        }
        LJIIJJI(z2);
        this.e = z;
    }

    @Override // com.bytedance.android.ec.hybrid.ui.IHybridVideoBoxView
    public void setVideoHeight(int i) {
        boolean z;
        if (i != this.f9078t) {
            z = true;
        } else {
            z = false;
        }
        LJIIJJI(z);
        this.f9078t = i;
    }

    @Override // com.bytedance.android.ec.hybrid.ui.IHybridVideoBoxView
    public void setVideoWidth(int i) {
        boolean z;
        if (i != this.s) {
            z = true;
        } else {
            z = false;
        }
        LJIIJJI(z);
        this.s = i;
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPlayCompletedFirstTime(String str) {
        if (LJIILLIIL(str)) {
            LJIIL("onFirstCompleted", new HashMap());
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPlayPause(String str) {
        if (LJIILLIIL(str)) {
            LJIIL("onPause", new HashMap());
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPlayPrepare(String str) {
        if (LJIILLIIL(str)) {
            LJIIL("onPreparePlay", new HashMap());
            this.u.onPlayPrepare(str);
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    @Deprecated(message = "Deprecated in Java")
    public final void onRenderReady(PlayerEvent playerEvent) {
        Intrinsics.checkNotNullParameter(playerEvent, "playerEvent");
        if (LJIILLIIL(playerEvent.LIZ)) {
            LJIIL("onRenderReady", new HashMap());
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onResumePlay(String str) {
        if (LJIILLIIL(str)) {
            LJIIL("onPlay", new HashMap());
        }
    }

    @Override // com.bytedance.android.ec.hybrid.ui.IHybridVideoBoxView
    public void setBorderRadius(float[] fArr) {
        if (!Arrays.equals(this.v, fArr)) {
            this.n = true;
            this.b = true;
        }
        this.v = fArr;
        invalidate();
    }

    @Override // com.bytedance.android.ec.hybrid.ui.IHybridVideoBoxView
    public void setPoster(String poster) {
        Intrinsics.checkNotNullParameter(poster, "poster");
        LJIIJJI(!Intrinsics.areEqual(this.k, poster));
        this.k = poster;
    }

    @Override // com.bytedance.android.ec.hybrid.ui.IHybridVideoBoxView
    public void setVolume(float f) {
        boolean z;
        if (this.f9077m == f) {
            z = true;
        } else {
            z = false;
        }
        LJIIJJI(!z);
        this.f9077m = f;
    }

    public final boolean LJIILLIIL(String str) {
        String queryParameter;
        if (this.r) {
            return Intrinsics.areEqual(str, this.o);
        }
        Uri uri = this.c;
        String aid = null;
        if (uri != null && uri.isHierarchical()) {
            queryParameter = uri.getQueryParameter("play_url");
        } else {
            queryParameter = null;
        }
        if (!Intrinsics.areEqual(str, queryParameter)) {
            Aweme aweme = this.d;
            if (aweme != null) {
                aid = aweme.getAid();
            }
            if (!Intrinsics.areEqual(str, aid)) {
                return false;
            }
            return true;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    @Deprecated(message = "Deprecated in Java")
    public final void onPlayProgressChange(float f) {
        long currentPosition;
        Pair[] pairArr = new Pair[1];
        IPlayerManager player = getPlayer();
        if (player != null) {
            currentPosition = player.getCurrentPosition();
        } else {
            currentPosition = 0;
        }
        pairArr[0] = TuplesKt.to("progress", Integer.valueOf((int) currentPosition));
        LJIIL("onProgressChange", MapsKt__MapsKt.hashMapOf(pairArr));
    }

    @Override // com.bytedance.android.ec.hybrid.ui.IHybridVideoBoxView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.hy.xe.eco40.HybridVideoBoxForLynx", "com_ss_android_ugc_aweme_commerce_sdk_hybrid_xelement_ecomvideo_HybridVideoBoxForLynx_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View v) {
        Intrinsics.checkNotNullParameter(v, "v");
        this.x = true;
        LJIIJ();
        if (!this.p) {
            int i = C0YVD.LIZJ;
            C0LOC.LIZ.LIZIZ(getPlayer());
            RemoteImageView remoteImageView = this.G;
            if (remoteImageView.getTag() != null) {
                remoteImageView.setAlpha(1.0f);
            }
        }
        EventBusWrapper.unregister(this);
        this.u.release();
    }

    @Override // com.bytedance.android.ec.hybrid.ui.IHybridVideoBoxView
    public void setVideoData(String videoData) {
        String aid;
        Intrinsics.checkNotNullParameter(videoData, "videoData");
        C13T1.LIZ.getClass();
        Aweme awemeLIZJ = C13T1.LIZJ(videoData);
        if (this.c == null) {
            Aweme aweme = this.d;
            String aid2 = null;
            if (aweme != null) {
                aid = aweme.getAid();
            } else {
                aid = null;
            }
            if (awemeLIZJ != null) {
                aid2 = awemeLIZJ.getAid();
            }
            if (!Intrinsics.areEqual(aid, aid2)) {
                this.n = true;
                this.b = true;
            }
        }
        this.d = awemeLIZJ;
        this.u.setAweme(awemeLIZJ);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HybridVideoBoxForLynx(Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.f = 166;
        this.g = "fill";
        this.k = "";
        this.f9077m = 1.0f;
        this.o = "";
        this.u = new VideoEventReporter();
        this.w = ResourceLoader.INSTANCE.with("default_bid", "default_bid");
        this.y = 1;
        this.z = true;
        this.C = LazyKt__LazyJVMKt.lazy((HybridVideoBoxForLynx$player$2) new Function0<IPlayerManager>() { // from class: com.ss.android.ugc.aweme.commerce.sdk.hybrid.xelement.ecomvideo.HybridVideoBoxForLynx$player$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ IPlayerManager invoke() {
                int i = C0YVD.LIZJ;
                return C0LOC.LIZ.LIZ();
            }
        });
        this.D = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new Function0<AnonymousClass1440>() { // from class: com.ss.android.ugc.aweme.commerce.sdk.hybrid.xelement.ecomvideo.HybridVideoBoxForLynx$surfaceListener$2
            {
                super(0);
            }

            /* JADX WARN: Type inference failed for: r1v0, types: [X.1440] */
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ AnonymousClass1440 invoke() {
                final HybridVideoBoxForLynx hybridVideoBoxForLynx = this.this$0;
                return new TextureView.SurfaceTextureListener() { // from class: X.1440
                    @Override // android.view.TextureView.SurfaceTextureListener
                    public final boolean onSurfaceTextureDestroyed(SurfaceTexture surface) {
                        Intrinsics.checkNotNullParameter(surface, "surface");
                        return false;
                    }

                    @Override // android.view.TextureView.SurfaceTextureListener
                    public final void onSurfaceTextureUpdated(SurfaceTexture surface) {
                        Intrinsics.checkNotNullParameter(surface, "surface");
                    }

                    /* JADX WARN: Removed duplicated region for block: B:6:0x0014  */
                    @Override // android.view.TextureView.SurfaceTextureListener
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final void onSurfaceTextureAvailable(android.graphics.SurfaceTexture r9, int r10, int r11) {
                        /*
                            r8 = this;
                            java.lang.String r0 = "surface"
                            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
                            com.ss.android.ugc.aweme.commerce.sdk.hybrid.xelement.ecomvideo.HybridVideoBoxForLynx r0 = r1
                            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r0.d
                            if (r0 == 0) goto L14
                            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
                            com.ss.android.ugc.aweme.feed.model.Video r0 = r0.getVideo()
                            if (r0 != 0) goto L1a
                        L14:
                            com.ss.android.ugc.aweme.commerce.sdk.hybrid.xelement.ecomvideo.HybridVideoBoxForLynx r0 = r1
                            android.net.Uri r0 = r0.c
                            if (r0 == 0) goto L45
                        L1a:
                            com.ss.android.ugc.aweme.commerce.sdk.hybrid.xelement.ecomvideo.HybridVideoBoxForLynx r1 = r1
                            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r1.d
                            if (r0 == 0) goto L4b
                            com.ss.android.ugc.aweme.feed.model.Video r0 = r0.getVideo()
                            if (r0 == 0) goto L4b
                            int r4 = r0.getWidth()
                        L2a:
                            com.ss.android.ugc.aweme.commerce.sdk.hybrid.xelement.ecomvideo.HybridVideoBoxForLynx r0 = r1
                            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r0.d
                            if (r0 == 0) goto L46
                            com.ss.android.ugc.aweme.feed.model.Video r0 = r0.getVideo()
                            if (r0 == 0) goto L46
                            int r5 = r0.getHeight()
                        L3a:
                            com.ss.android.ugc.aweme.commerce.sdk.hybrid.xelement.ecomvideo.HybridVideoBoxForLynx r0 = r1
                            com.ss.android.ugc.playerkit.videoview.KeepSurfaceTextureView r6 = r0.E
                            java.lang.String r7 = r0.g
                            r3 = r11
                            r2 = r10
                            r1.LJIILJJIL(r2, r3, r4, r5, r6, r7)
                        L45:
                            return
                        L46:
                            com.ss.android.ugc.aweme.commerce.sdk.hybrid.xelement.ecomvideo.HybridVideoBoxForLynx r0 = r1
                            int r5 = r0.f9078t
                            goto L3a
                        L4b:
                            com.ss.android.ugc.aweme.commerce.sdk.hybrid.xelement.ecomvideo.HybridVideoBoxForLynx r0 = r1
                            int r4 = r0.s
                            goto L2a
                        */
                        throw new UnsupportedOperationException("Method not decompiled: X.AnonymousClass1440.onSurfaceTextureAvailable(android.graphics.SurfaceTexture, int, int):void");
                    }

                    /* JADX WARN: Removed duplicated region for block: B:6:0x0014  */
                    @Override // android.view.TextureView.SurfaceTextureListener
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final void onSurfaceTextureSizeChanged(android.graphics.SurfaceTexture r9, int r10, int r11) {
                        /*
                            r8 = this;
                            java.lang.String r0 = "surface"
                            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
                            com.ss.android.ugc.aweme.commerce.sdk.hybrid.xelement.ecomvideo.HybridVideoBoxForLynx r0 = r1
                            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r0.d
                            if (r0 == 0) goto L14
                            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
                            com.ss.android.ugc.aweme.feed.model.Video r0 = r0.getVideo()
                            if (r0 != 0) goto L1a
                        L14:
                            com.ss.android.ugc.aweme.commerce.sdk.hybrid.xelement.ecomvideo.HybridVideoBoxForLynx r0 = r1
                            android.net.Uri r0 = r0.c
                            if (r0 == 0) goto L45
                        L1a:
                            com.ss.android.ugc.aweme.commerce.sdk.hybrid.xelement.ecomvideo.HybridVideoBoxForLynx r1 = r1
                            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r1.d
                            if (r0 == 0) goto L4b
                            com.ss.android.ugc.aweme.feed.model.Video r0 = r0.getVideo()
                            if (r0 == 0) goto L4b
                            int r4 = r0.getWidth()
                        L2a:
                            com.ss.android.ugc.aweme.commerce.sdk.hybrid.xelement.ecomvideo.HybridVideoBoxForLynx r0 = r1
                            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r0.d
                            if (r0 == 0) goto L46
                            com.ss.android.ugc.aweme.feed.model.Video r0 = r0.getVideo()
                            if (r0 == 0) goto L46
                            int r5 = r0.getHeight()
                        L3a:
                            com.ss.android.ugc.aweme.commerce.sdk.hybrid.xelement.ecomvideo.HybridVideoBoxForLynx r0 = r1
                            com.ss.android.ugc.playerkit.videoview.KeepSurfaceTextureView r6 = r0.E
                            java.lang.String r7 = r0.g
                            r3 = r11
                            r2 = r10
                            r1.LJIILJJIL(r2, r3, r4, r5, r6, r7)
                        L45:
                            return
                        L46:
                            com.ss.android.ugc.aweme.commerce.sdk.hybrid.xelement.ecomvideo.HybridVideoBoxForLynx r0 = r1
                            int r5 = r0.f9078t
                            goto L3a
                        L4b:
                            com.ss.android.ugc.aweme.commerce.sdk.hybrid.xelement.ecomvideo.HybridVideoBoxForLynx r0 = r1
                            int r4 = r0.s
                            goto L2a
                        */
                        throw new UnsupportedOperationException("Method not decompiled: X.AnonymousClass1440.onSurfaceTextureSizeChanged(android.graphics.SurfaceTexture, int, int):void");
                    }
                };
            }
        });
        RemoteImageView remoteImageView = new RemoteImageView(context);
        this.G = remoteImageView;
        addView(remoteImageView, -1, -1);
        addOnAttachStateChangeListener(this);
    }

    @Override // com.bytedance.android.ec.hybrid.ui.IHybridVideoBoxView
    public final void LJII(final Function0<Unit> function0) {
        boolean zLJI;
        IPlayerManager player;
        this.u.TT();
        if (this.j) {
            VideoControl videoControl = this.A;
            if (videoControl != null) {
                zLJI = videoControl.LIZIZ(this.i);
            } else {
                return;
            }
        } else {
            VideoControl videoControl2 = this.A;
            if (videoControl2 == null) {
                return;
            } else {
                zLJI = videoControl2.LJI(this.i);
            }
        }
        if (!zLJI && !this.x) {
            TimonTransmit.android_view_View_postDelayed(this, new Runnable() { // from class: X.0NBr
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.LJII(function0);
                }
            }, 100L);
            return;
        }
        this.i = 0;
        if (this.e) {
            VideoControl videoControl3 = this.A;
            if (videoControl3 != null) {
                videoControl3.LJ();
            }
        } else {
            VideoControl videoControl4 = this.A;
            if (videoControl4 != null) {
                float f = this.f9077m;
                IPlayerManager iPlayerManager = videoControl4.LIZIZ;
                if (iPlayerManager != null) {
                    iPlayerManager.LJIIJJI(f, f);
                }
            }
        }
        if (this.f > 0 && (player = getPlayer()) != null) {
            player.LIZIZ(this.f);
        }
        this.z = false;
        if (function0 == null) {
            return;
        }
        function0.invoke();
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        float[] fArr = this.v;
        if (fArr != null) {
            canvas.save();
            Path path = new Path();
            path.addRoundRect(new RectF(getPaddingLeft(), getPaddingTop(), getWidth() - getPaddingRight(), getHeight() - getPaddingBottom()), fArr, Path.Direction.CW);
            canvas.clipPath(path);
            super.draw(canvas);
            canvas.restore();
            return;
        }
        super.draw(canvas);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPlayCompleted(String str) {
        IPlayerManager player;
        if (LJIILLIIL(str)) {
            int i = this.y;
            this.y = i + 1;
            LJIIL("onCompleted", MapsKt__MapsKt.hashMapOf(TuplesKt.to("times", Integer.valueOf(i))));
            if (!this.j) {
                VideoControl videoControl = this.A;
                if (videoControl != null) {
                    videoControl.LJFF();
                }
                this.u.LJIIJ();
                if (this.f > 0 && (player = getPlayer()) != null) {
                    player.stopSamplePlayProgress();
                }
            }
        }
    }

    public final void LJIILIIL(boolean z) {
        AVScene aVScene;
        ScalingUtils.ScaleType scaleType;
        if (this.b) {
            LJIIJ();
            this.F = this.E;
            KeepSurfaceTextureView keepSurfaceTextureView = new KeepSurfaceTextureView(getContext(), null);
            keepSurfaceTextureView.setAlpha(0.0f);
            this.E = keepSurfaceTextureView;
            addView(keepSurfaceTextureView, -1, -1);
            KeepSurfaceTextureView keepSurfaceTextureView2 = this.E;
            if (C015P.LIZ()) {
                aVScene = AVScene.MALL_PREVIEW_NATIVE_HEVC;
            } else {
                aVScene = AVScene.MALL_PREVIEW_NATIVE;
            }
            VideoControl videoControl = new VideoControl(keepSurfaceTextureView2, this, aVScene);
            this.A = videoControl;
            videoControl.LIZIZ = getPlayer();
            this.u.Pv(getPlayer(), Boolean.FALSE);
            KeepSurfaceTextureView keepSurfaceTextureView3 = this.E;
            if (keepSurfaceTextureView3 != null) {
                keepSurfaceTextureView3.setSurfaceTextureListener(getSurfaceListener());
            }
            VideoControl videoControl2 = this.A;
            if (videoControl2 != null) {
                Uri uri = this.c;
                if (uri != null && uri.isHierarchical()) {
                    videoControl2.LJFF = this.o;
                } else {
                    videoControl2.LJ = this.d;
                }
            }
            requestLayout();
            String str = this.k;
            if (!Intrinsics.areEqual(this.G.getTag(), this.k) && this.k.length() > 0 && str != null) {
                RemoteImageView remoteImageView = this.G;
                remoteImageView.setAlpha(1.0f);
                GenericDraweeHierarchy hierarchy = remoteImageView.getHierarchy();
                String str2 = this.g;
                if (Intrinsics.areEqual(str2, "contain")) {
                    scaleType = ScalingUtils.ScaleType.FIT_CENTER;
                } else if (Intrinsics.areEqual(str2, "cover")) {
                    scaleType = ScalingUtils.ScaleType.CENTER_CROP;
                } else {
                    scaleType = ScalingUtils.ScaleType.FIT_XY;
                }
                hierarchy.setActualImageScaleType(scaleType);
                FrescoHelper.bindImage(remoteImageView, this.k);
                remoteImageView.setTag(this.k);
            }
        } else if (this.e) {
            VideoControl videoControl3 = this.A;
            if (videoControl3 != null) {
                videoControl3.LJ();
            }
        } else {
            VideoControl videoControl4 = this.A;
            if (videoControl4 != null) {
                float f = this.f9077m;
                IPlayerManager iPlayerManager = videoControl4.LIZIZ;
                if (iPlayerManager != null) {
                    iPlayerManager.LJIIJJI(f, f);
                }
            }
        }
        if (z) {
            LJII(new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.commerce.sdk.hybrid.xelement.ecomvideo.HybridVideoBoxForLynx$renderOnceWithParams$5
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    HybridVideoBoxForLynx hybridVideoBoxForLynx = this.this$0;
                    if (!hybridVideoBoxForLynx.h) {
                        hybridVideoBoxForLynx.z = true;
                    }
                    return Unit.INSTANCE;
                }
            });
        }
        if (this.l) {
            EventBusWrapper.register(this);
        }
        this.n = false;
        this.b = false;
    }

    @Override // com.bytedance.android.ec.hybrid.ui.IHybridVideoBoxView
    public void setSrc(String src) {
        Object objLIZLLL;
        final String queryParameter;
        Intrinsics.checkNotNullParameter(src, "src");
        String aid = null;
        boolean booleanQueryParameter = false;
        if (StringsKt__StringsJVMKt.startsWith$default(src, "video://", false, 2, null)) {
            objLIZLLL = Uri.parse(src);
        } else {
            C13T1.LIZ.getClass();
            objLIZLLL = C13T1.LIZLLL(src);
        }
        if (objLIZLLL != null) {
            if (objLIZLLL instanceof Uri) {
                if (!Intrinsics.areEqual(this.c, objLIZLLL)) {
                    this.n = true;
                    this.b = true;
                }
                Uri uri = (Uri) objLIZLLL;
                this.c = uri;
                this.q = uri.getBooleanQueryParameter("newLayout", false);
                Uri uri2 = this.c;
                if (uri2 != null) {
                    booleanQueryParameter = uri2.getBooleanQueryParameter("enableOffline", false);
                }
                this.r = booleanQueryParameter;
                Uri uri3 = this.c;
                if (uri3 != null && uri3.isHierarchical() && (queryParameter = uri3.getQueryParameter("play_url")) != null) {
                    if (this.r) {
                        this.w.loadAsync(queryParameter, new TaskConfig(""), new Function1<ResourceInfo, Unit>() { // from class: com.ss.android.ugc.aweme.commerce.sdk.hybrid.xelement.ecomvideo.HybridVideoBoxForLynx$parsePlayUrl$2$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Unit invoke(ResourceInfo resourceInfo) {
                                String strRelease;
                                ResourceInfo it = resourceInfo;
                                Intrinsics.checkNotNullParameter(it, "it");
                                if (it.getFilePath() != null) {
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append("file:/");
                                    sb.append(it.getFilePath());
                                    strRelease = StringBuilderCache.release(sb);
                                } else {
                                    strRelease = queryParameter;
                                }
                                HybridVideoBoxForLynx hybridVideoBoxForLynx = this;
                                boolean z = !Intrinsics.areEqual(strRelease, hybridVideoBoxForLynx.o);
                                if (z) {
                                    hybridVideoBoxForLynx.n = true;
                                }
                                hybridVideoBoxForLynx.b = z;
                                HybridVideoBoxForLynx hybridVideoBoxForLynx2 = this;
                                hybridVideoBoxForLynx2.o = strRelease;
                                hybridVideoBoxForLynx2.LJIILIIL(true);
                                return Unit.INSTANCE;
                            }
                        }, new Function1<Throwable, Unit>() { // from class: com.ss.android.ugc.aweme.commerce.sdk.hybrid.xelement.ecomvideo.HybridVideoBoxForLynx$parsePlayUrl$2$2
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                                Throwable it = th;
                                Intrinsics.checkNotNullParameter(it, "it");
                                HybridVideoBoxForLynx hybridVideoBoxForLynx = this.this$0;
                                boolean z = !Intrinsics.areEqual(queryParameter, hybridVideoBoxForLynx.o);
                                if (z) {
                                    hybridVideoBoxForLynx.n = true;
                                }
                                hybridVideoBoxForLynx.b = z;
                                HybridVideoBoxForLynx hybridVideoBoxForLynx2 = this.this$0;
                                hybridVideoBoxForLynx2.o = queryParameter;
                                hybridVideoBoxForLynx2.LJIILIIL(true);
                                return Unit.INSTANCE;
                            }
                        });
                    } else {
                        this.o = queryParameter;
                    }
                }
                this.u.LJIILIIL(this.c);
                return;
            }
            if (!(objLIZLLL instanceof Aweme)) {
                return;
            }
            Aweme aweme = (Aweme) objLIZLLL;
            AwemeService.LJIJI().LLIIIZ(aweme);
            if (this.c == null) {
                Aweme aweme2 = this.d;
                if (aweme2 != null) {
                    aid = aweme2.getAid();
                }
                if (!Intrinsics.areEqual(aid, aweme.getAid())) {
                    this.n = true;
                    this.b = true;
                }
            }
            this.d = aweme;
            this.u.setAweme(aweme);
        }
    }

    public final void LJIIL(String str, Map<String, ? extends Object> map) {
        Function2<? super String, ? super Map<String, ? extends Object>, Unit> function2 = this.B;
        if (function2 != null) {
            function2.invoke(str, map);
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onDecoderBuffering(String str, boolean z) {
        if (LJIILLIIL(str)) {
            this.u.onDecoderBuffering(str, z);
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPlayFailed(String str, MediaError error) {
        Intrinsics.checkNotNullParameter(error, "error");
        if (LJIILLIIL(error.sourceId)) {
            LJIIL("onPlayFailed", new HashMap());
            this.u.onPlayFailed(error.sourceId, error);
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPlayStop(String str, JSONObject playinfo) {
        Intrinsics.checkNotNullParameter(playinfo, "playinfo");
        if (LJIILLIIL(str)) {
            this.u.onPlayStop(str, playinfo);
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onRetryOnError(String str, MediaError obj) {
        Intrinsics.checkNotNullParameter(obj, "obj");
        LJIIL("onError", MapsKt__MapsKt.hashMapOf(TuplesKt.to("message", obj.toString())));
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onBuffering(String str, boolean z) {
        if (LJIILLIIL(str)) {
            LJIIL("onBuffering", MapsKt__MapsKt.hashMapOf(TuplesKt.to("buffer", Integer.valueOf(z ? 1 : 0))));
            this.u.onBuffering(str, z);
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onRenderFirstFrame(String str, PlayerFirstFrameEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (LJIILLIIL(event.getId())) {
            KeepSurfaceTextureView keepSurfaceTextureView = this.E;
            if (keepSurfaceTextureView != null) {
                keepSurfaceTextureView.setAlpha(1.0f);
            }
            this.G.setAlpha(0.0f);
            KeepSurfaceTextureView keepSurfaceTextureView2 = this.F;
            if (keepSurfaceTextureView2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(this, keepSurfaceTextureView2);
            }
            LJIIL("onFirstFrame", new HashMap());
            if (this.z) {
                LJI();
            } else {
                LJIIL("onPlay", new HashMap());
            }
            this.u.onRenderFirstFrame(event.getId(), event);
        }
    }

    @Override // com.bytedance.android.ec.hybrid.ui.IHybridVideoBoxView
    public final void LIZIZ(View view, HashMap params) {
        String strLIZIZ;
        Intrinsics.checkNotNullParameter(params, "params");
        Object obj = params.get("schema");
        if ((obj instanceof String) && (strLIZIZ = (String) obj) != null) {
            this.p = true;
            C592460N5l.LIZ.getClass();
            if (C592460N5l.LIZ().LJII()) {
                Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("enter_detail_continue_video_play", ProfileManager.VERSION), TuplesKt.to("transition_video_container_gone_delay", Integer.valueOf(C214300lO.LIZ)));
                C13T1.LIZ.getClass();
                strLIZIZ = C13T1.LIZIZ(strLIZIZ, mapMutableMapOf);
            }
            int[] iArr = new int[2];
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(this, iArr);
            C0O2J c0o2j = C0O2J.LIZ;
            Integer numValueOf = Integer.valueOf(iArr[0]);
            c0o2j.getClass();
            C0O2J.LIZJ = numValueOf;
            C0O2J.LIZLLL = Integer.valueOf(iArr[1]);
            C0O2J.LJ = Integer.valueOf(getWidth());
            C0O2J.LJFF = Integer.valueOf(getHeight());
            C0O2J.LIZIZ = this.d;
            C0O2J.LJI = 200L;
            IPlayerManager player = getPlayer();
            if (player != null) {
                DetailFeedRouter.Companion companion = DetailFeedRouter.Companion;
                Context context = getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                DetailFeedRouter detailFeedRouterBuildRoute = companion.buildRoute(context);
                detailFeedRouterBuildRoute.animExtension(MallHomePageDetailFeedAnimExtension.class);
                detailFeedRouterBuildRoute.continuePlay(player, -1L);
                if (SettingsManager.getInstance().getBooleanValue("ec_mall_video_card_quit_report_play_time", true)) {
                    detailFeedRouterBuildRoute.withParam("report_play_time_in_detail", true);
                }
                detailFeedRouterBuildRoute.withUrl(strLIZIZ);
                detailFeedRouterBuildRoute.open();
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x004a, code lost:
    
        if (r11.equals("fill") != false) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x004e, code lost:
    
        if (r2 <= r1) goto L16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x005b, code lost:
    
        if (r11.equals("cover") == false) goto L27;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIILJJIL(int r6, int r7, int r8, int r9, com.ss.android.ugc.playerkit.videoview.KeepSurfaceTextureView r10, java.lang.String r11) {
        /*
            r5 = this;
            if (r7 <= 0) goto L43
            if (r6 <= 0) goto L43
            if (r8 <= 0) goto L43
            if (r9 <= 0) goto L43
            float r2 = (float) r7
            float r0 = (float) r6
            float r2 = r2 / r0
            float r1 = (float) r9
            float r0 = (float) r8
            float r1 = r1 / r0
            int r4 = r11.hashCode()
            r0 = 3143043(0x2ff583, float:4.404341E-39)
            r3 = 1065353216(0x3f800000, float:1.0)
            if (r4 == r0) goto L44
            r0 = 94852023(0x5a753b7, float:1.5735357E-35)
            if (r4 == r0) goto L55
            r0 = 951526612(0x38b724d4, float:8.73298E-5)
            if (r4 != r0) goto L5d
            java.lang.String r0 = "contain"
            boolean r0 = r11.equals(r0)
            if (r0 == 0) goto L5d
            int r0 = (r2 > r1 ? 1 : (r2 == r1 ? 0 : -1))
            if (r0 <= 0) goto L50
        L2f:
            float r1 = r1 / r2
        L30:
            if (r10 == 0) goto L43
            android.graphics.Matrix r4 = new android.graphics.Matrix
            r4.<init>()
            int r0 = r6 >> 1
            float r2 = (float) r0
            int r0 = r7 >> 1
            float r0 = (float) r0
            r4.setScale(r3, r1, r2, r0)
            r10.setTransform(r4)
        L43:
            return
        L44:
            java.lang.String r0 = "fill"
            boolean r0 = r11.equals(r0)
            if (r0 == 0) goto L5d
        L4c:
            int r0 = (r2 > r1 ? 1 : (r2 == r1 ? 0 : -1))
            if (r0 <= 0) goto L2f
        L50:
            float r2 = r2 / r1
            r1 = 1065353216(0x3f800000, float:1.0)
            r3 = r2
            goto L30
        L55:
            java.lang.String r0 = "cover"
            boolean r0 = r11.equals(r0)
            if (r0 != 0) goto L4c
        L5d:
            r1 = 1065353216(0x3f800000, float:1.0)
            goto L30
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.commerce.sdk.hybrid.xelement.ecomvideo.HybridVideoBoxForLynx.LJIILJJIL(int, int, int, int, com.ss.android.ugc.playerkit.videoview.KeepSurfaceTextureView, java.lang.String):void");
    }
}
