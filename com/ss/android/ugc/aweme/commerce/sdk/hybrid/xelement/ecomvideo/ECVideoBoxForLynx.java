package com.ss.android.ugc.aweme.commerce.sdk.hybrid.xelement.ecomvideo;

import X.C0LOC;
import X.C0XNL;
import X.C0YVD;
import X.C13T1;
import X.C202461143s;
import X.TextureViewSurfaceTextureListenerC202457143o;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.net.Uri;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.host.api.ui.xelement.IECVideoBoxView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.kit.resourceloader.ResourceLoader;
import com.bytedance.ies.bullet.kit.resourceloader.ResourceLoaderService;
import com.bytedance.ies.bullet.service.base.resourceloader.config.TaskConfig;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.drawable.ScalingUtils;
import com.facebook.drawee.generic.GenericDraweeHierarchy;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.components.video.playbox.VideoEventReporter;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener;
import com.ss.android.ugc.aweme.player.sdk.model.IResolution;
import com.ss.android.ugc.aweme.player.sdk.model.ManualResolution;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.video.IPlayerManager;
import com.ss.android.ugc.aweme.video.control.AVScene;
import com.ss.android.ugc.aweme.video.control.VideoControl;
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
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS327S0000000_29;
import kotlin.jvm.internal.ALambdaS13S0111000_40;
import kotlin.jvm.internal.ALambdaS165S1100000_40;
import kotlin.jvm.internal.ALambdaS871S0100000_40;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import org.greenrobot.eventbus.Subscribe;
import org.json.JSONObject;

/* loaded from: classes36.dex */
public final class ECVideoBoxForLynx extends IECVideoBoxView implements OnUIPlayListener, View.OnAttachStateChangeListener {
    public final VideoEventReporter A;
    public float[] B;
    public final ResourceLoaderService C;
    public boolean D;
    public int E;
    public boolean F;
    public VideoControl G;
    public Function2<? super String, ? super Map<String, ? extends Object>, Unit> H;
    public final boolean I;

    /* renamed from: J, reason: collision with root package name */
    public final Lazy f9074J;
    public final Lazy K;
    public KeepSurfaceTextureView L;
    public KeepSurfaceTextureView M;
    public final RemoteImageView N;
    public boolean a;
    public Uri b;
    public Aweme c;
    public boolean d;
    public int e;
    public String f;
    public boolean g;
    public int h;
    public boolean i;
    public String j;
    public String k;
    public float l;

    /* renamed from: m, reason: collision with root package name */
    public float f9075m;
    public int n;
    public int o;
    public String p;
    public boolean q;
    public float r;
    public float s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f9076t;
    public String u;
    public boolean v;
    public boolean w;
    public boolean x;
    public int y;
    public int z;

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

    @Override // com.bytedance.android.ec.host.api.ui.xelement.IECVideoBoxView
    public final void destroy() {
        onViewDetachedFromWindow(this);
    }

    @Override // com.bytedance.android.ec.host.api.ui.xelement.IECVideoBoxView
    public final void onPropsUpdateOnce() {
        if (this.f9076t) {
            LJII();
        }
    }

    private final IPlayerManager getPlayer() {
        return (IPlayerManager) this.f9074J.getValue();
    }

    private final TextureViewSurfaceTextureListenerC202457143o getSurfaceListener() {
        return (TextureViewSurfaceTextureListenerC202457143o) this.K.getValue();
    }

    @Override // com.bytedance.android.ec.host.api.ui.xelement.IECVideoBoxView
    public final boolean isPlaying() {
        IPlayerManager player = getPlayer();
        if (player == null || !player.isPlaying()) {
            return false;
        }
        return true;
    }

    @Override // com.bytedance.android.ec.host.api.ui.xelement.IECVideoBoxView
    public int getDuration() {
        IPlayerManager iPlayerManager;
        Video video;
        Aweme aweme = this.c;
        if (aweme != null && (video = aweme.getVideo()) != null) {
            return video.getDuration();
        }
        VideoControl videoControl = this.G;
        if (videoControl != null && (iPlayerManager = videoControl.LIZIZ) != null) {
            return (int) iPlayerManager.getDuration();
        }
        return 0;
    }

    @Override // com.bytedance.android.ec.host.api.ui.xelement.IECVideoBoxView
    public final void pause() {
        IPlayerManager player;
        VideoControl videoControl = this.G;
        if (videoControl != null) {
            videoControl.LJFF();
        }
        this.A.LJIIJ();
        if (this.e > 0 && (player = getPlayer()) != null) {
            player.stopSamplePlayProgress();
        }
        this.F = true;
    }

    public final void LJ() {
        IPlayerManager player;
        if (this.v) {
            return;
        }
        if (this.e > 0 && (player = getPlayer()) != null) {
            player.stopSamplePlayProgress();
        }
        VideoControl videoControl = this.G;
        if (videoControl != null) {
            videoControl.LJFF();
        }
        VideoControl videoControl2 = this.G;
        if (videoControl2 != null) {
            videoControl2.LIZJ();
        }
    }

    @Override // android.widget.RelativeLayout, android.view.View, android.view.ViewParent
    public final void requestLayout() {
        super.requestLayout();
        if (!this.w && getWidth() > 0 && getHeight() > 0) {
            measure(View.MeasureSpec.makeMeasureSpec(getWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(getHeight(), 1073741824));
            layout(getPaddingLeft() + getLeft(), getPaddingTop() + getTop(), getWidth() + getPaddingLeft() + getLeft(), getHeight() + getPaddingTop() + getTop());
        }
    }

    public final void LJII() {
        AVScene aVScene;
        ScalingUtils.ScaleType scaleType;
        if (this.a) {
            LJ();
            this.M = this.L;
            KeepSurfaceTextureView keepSurfaceTextureView = new KeepSurfaceTextureView(getContext(), null);
            keepSurfaceTextureView.setAlpha(0.0f);
            this.L = keepSurfaceTextureView;
            addView(keepSurfaceTextureView, -1, -1);
            if (this.I) {
                aVScene = AVScene.MALL_PREVIEW_NATIVE;
            } else {
                aVScene = AVScene.MALL_PREVIEW_LYNX;
            }
            String str = this.j;
            if (str != null && (!StringsKt__StringsKt.isBlank(str))) {
                aVScene.setTag(str);
            }
            String str2 = this.k;
            if (str2 != null && (!StringsKt__StringsKt.isBlank(str2))) {
                aVScene.setSubTag(str2);
            }
            VideoControl videoControl = new VideoControl(this.L, this, aVScene);
            this.G = videoControl;
            videoControl.LIZIZ = getPlayer();
            this.A.Pv(getPlayer(), Boolean.FALSE);
            KeepSurfaceTextureView keepSurfaceTextureView2 = this.L;
            if (keepSurfaceTextureView2 != null) {
                keepSurfaceTextureView2.setSurfaceTextureListener(getSurfaceListener());
            }
            VideoControl videoControl2 = this.G;
            if (videoControl2 != null) {
                Uri uri = this.b;
                if (uri != null && uri.isHierarchical()) {
                    videoControl2.LJFF = this.u;
                } else {
                    videoControl2.LJ = this.c;
                }
            }
            requestLayout();
            String str3 = this.p;
            if (!Intrinsics.areEqual(this.N.getTag(), this.p) && this.p.length() > 0 && str3 != null) {
                RemoteImageView remoteImageView = this.N;
                remoteImageView.setAlpha(1.0f);
                GenericDraweeHierarchy hierarchy = remoteImageView.getHierarchy();
                String str4 = this.f;
                if (Intrinsics.areEqual(str4, "contain")) {
                    scaleType = ScalingUtils.ScaleType.FIT_CENTER;
                } else if (Intrinsics.areEqual(str4, "cover")) {
                    scaleType = ScalingUtils.ScaleType.CENTER_CROP;
                } else {
                    scaleType = ScalingUtils.ScaleType.FIT_XY;
                }
                hierarchy.setActualImageScaleType(scaleType);
                FrescoHelper.bindImage(remoteImageView, this.p);
                remoteImageView.setTag(this.p);
            }
        } else if (this.d) {
            VideoControl videoControl3 = this.G;
            if (videoControl3 != null) {
                videoControl3.LJ();
            }
        } else {
            VideoControl videoControl4 = this.G;
            if (videoControl4 != null) {
                float f = this.r;
                IPlayerManager iPlayerManager = videoControl4.LIZIZ;
                if (iPlayerManager != null) {
                    iPlayerManager.LJIIJJI(f, f);
                }
            }
        }
        playReal(new ALambdaS871S0100000_40(this, 79));
        if (this.q) {
            EventBusWrapper.register(this);
        }
        this.f9076t = false;
        this.a = false;
    }

    @Override // com.bytedance.android.ec.host.api.ui.xelement.IECVideoBoxView
    public void setAutoPlay(boolean z) {
        this.g = z;
    }

    @Override // com.bytedance.android.ec.host.api.ui.xelement.IECVideoBoxView
    public void setDeviceChangeAware(boolean z) {
        this.q = z;
    }

    @Override // com.bytedance.android.ec.host.api.ui.xelement.IECVideoBoxView
    public void setLoop(boolean z) {
        this.i = z;
    }

    @Override // com.bytedance.android.ec.host.api.ui.xelement.IECVideoBoxView
    public void setLoopCount(int i) {
        this.n = i;
    }

    @Override // com.bytedance.android.ec.host.api.ui.xelement.IECVideoBoxView
    public void setLoopEndTime(float f) {
        this.f9075m = f;
    }

    @Override // com.bytedance.android.ec.host.api.ui.xelement.IECVideoBoxView
    public void setLoopStartTime(float f) {
        this.l = f;
    }

    @Override // com.bytedance.android.ec.host.api.ui.xelement.IECVideoBoxView
    public void setRate(int i) {
        this.e = i;
    }

    @Override // com.bytedance.android.ec.host.api.ui.xelement.IECVideoBoxView
    public void setStateChangeReporter(Function2<? super String, ? super Map<String, ? extends Object>, Unit> function2) {
        this.H = function2;
    }

    public final boolean LJFF(boolean z) {
        if (z) {
            this.f9076t = true;
        }
        return z;
    }

    @Subscribe
    public final void onEvent(C202461143s event) {
        Intrinsics.checkNotNullParameter(event, "event");
        throw null;
    }

    @Override // com.bytedance.android.ec.host.api.ui.xelement.IECVideoBoxView
    public void setObjectFit(String objectFit) {
        Intrinsics.checkNotNullParameter(objectFit, "objectFit");
        this.f = objectFit;
    }

    @Override // com.bytedance.android.ec.host.api.ui.xelement.IECVideoBoxView
    public void setSubTag(String subTag) {
        Intrinsics.checkNotNullParameter(subTag, "subTag");
        this.k = subTag;
    }

    @Override // com.bytedance.android.ec.host.api.ui.xelement.IECVideoBoxView
    public void setTag(String tag) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        this.j = tag;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View v) {
        Intrinsics.checkNotNullParameter(v, "v");
        this.v = false;
    }

    @Override // com.bytedance.android.ec.host.api.ui.xelement.IECVideoBoxView
    public void setInitTime(int i) {
        boolean z;
        if (this.h != i) {
            z = true;
        } else {
            z = false;
        }
        LJFF(z);
        this.h = i;
    }

    @Override // com.bytedance.android.ec.host.api.ui.xelement.IECVideoBoxView
    public void setLogExtra(HashMap<String, Object> logExtra) {
        Intrinsics.checkNotNullParameter(logExtra, "logExtra");
        this.A.LJIIL(logExtra);
    }

    @Override // com.bytedance.android.ec.host.api.ui.xelement.IECVideoBoxView
    public void setMuted(boolean z) {
        boolean z2;
        if (this.d != z) {
            z2 = true;
        } else {
            z2 = false;
        }
        LJFF(z2);
        this.d = z;
    }

    @Override // com.bytedance.android.ec.host.api.ui.xelement.IECVideoBoxView
    public void setVideoHeight(int i) {
        boolean z;
        if (i != this.z) {
            z = true;
        } else {
            z = false;
        }
        LJFF(z);
        this.z = i;
    }

    @Override // com.bytedance.android.ec.host.api.ui.xelement.IECVideoBoxView
    public void setVideoWidth(int i) {
        boolean z;
        if (i != this.y) {
            z = true;
        } else {
            z = false;
        }
        LJFF(z);
        this.y = i;
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPlayCompletedFirstTime(String str) {
        if (LJIIJJI(str)) {
            LJI("onFirstCompleted", new HashMap());
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPlayPause(String str) {
        if (LJIIJJI(str)) {
            LJI("onPause", new HashMap());
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPlayPrepare(String str) {
        if (LJIIJJI(str)) {
            LJI("onPreparePlay", new HashMap());
            this.A.onPlayPrepare(str);
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    @Deprecated(message = "Deprecated in Java")
    public final void onRenderReady(PlayerEvent playerEvent) {
        Intrinsics.checkNotNullParameter(playerEvent, "playerEvent");
        if (LJIIJJI(playerEvent.LIZ)) {
            LJI("onRenderReady", new HashMap());
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onResumePlay(String str) {
        if (LJIIJJI(str)) {
            LJI("onPlay", new HashMap());
        }
    }

    @Override // com.bytedance.android.ec.host.api.ui.xelement.IECVideoBoxView
    public void setBorderRadius(float[] fArr) {
        if (!Arrays.equals(this.B, fArr)) {
            this.f9076t = true;
            this.a = true;
        }
        this.B = fArr;
        invalidate();
    }

    @Override // com.bytedance.android.ec.host.api.ui.xelement.IECVideoBoxView
    public void setPoster(String poster) {
        Intrinsics.checkNotNullParameter(poster, "poster");
        LJFF(!Intrinsics.areEqual(this.p, poster));
        this.p = poster;
    }

    @Override // com.bytedance.android.ec.host.api.ui.xelement.IECVideoBoxView
    public void setVolume(float f) {
        boolean z;
        if (this.r == f) {
            z = true;
        } else {
            z = false;
        }
        LJFF(!z);
        this.r = f;
    }

    public final boolean LJIIJJI(String str) {
        String queryParameter;
        if (this.x) {
            return Intrinsics.areEqual(str, this.u);
        }
        Uri uri = this.b;
        String aid = null;
        if (uri != null && uri.isHierarchical()) {
            queryParameter = uri.getQueryParameter("play_url");
        } else {
            queryParameter = null;
        }
        if (!Intrinsics.areEqual(str, queryParameter)) {
            Aweme aweme = this.c;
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

    @Override // com.bytedance.android.ec.host.api.ui.xelement.IECVideoBoxView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.hy.xe.eco40.ECVideoBoxForLynx", "com_ss_android_ugc_aweme_commerce_sdk_hybrid_xelement_ecomvideo_ECVideoBoxForLynx_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View v) {
        Intrinsics.checkNotNullParameter(v, "v");
        this.D = true;
        LJ();
        if (!this.v) {
            int i = C0YVD.LIZJ;
            C0LOC.LIZ.LIZIZ(getPlayer());
            RemoteImageView remoteImageView = this.N;
            if (remoteImageView.getTag() != null) {
                remoteImageView.setAlpha(1.0f);
            }
        }
        EventBusWrapper.unregister(this);
        this.A.release();
    }

    @Override // com.bytedance.android.ec.host.api.ui.xelement.IECVideoBoxView
    public void setVideoData(String videoData) {
        String aid;
        Intrinsics.checkNotNullParameter(videoData, "videoData");
        C13T1.LIZ.getClass();
        Aweme awemeLIZJ = C13T1.LIZJ(videoData);
        if (this.b == null) {
            Aweme aweme = this.c;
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
                this.f9076t = true;
                this.a = true;
            }
        }
        this.c = awemeLIZJ;
        this.A.setAweme(awemeLIZJ);
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        float[] fArr = this.B;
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
        if (LJIIJJI(str)) {
            int i = this.E;
            this.E = i + 1;
            LJI("onCompleted", MapsKt__MapsKt.hashMapOf(TuplesKt.to("times", Integer.valueOf(i))));
            if (!this.i) {
                VideoControl videoControl = this.G;
                if (videoControl != null) {
                    videoControl.LJFF();
                }
                this.A.LJIIJ();
                if (this.e > 0 && (player = getPlayer()) != null) {
                    player.stopSamplePlayProgress();
                }
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    @Deprecated(message = "Deprecated in Java")
    public final void onPlayProgressChange(float f) {
        long currentPosition;
        IPlayerManager iPlayerManager;
        float f2 = this.s;
        this.s = f;
        if (f >= 0.0f && f < f2) {
            int i = this.o + 1;
            this.o = i;
            int i2 = this.n;
            if (1 <= i2 && i2 <= i) {
                VideoControl videoControl = this.G;
                if (videoControl != null && (iPlayerManager = videoControl.LIZIZ) != null) {
                    iPlayerManager.stopPlay();
                }
                this.o = 0;
                this.s = 0.0f;
                LJI("loopEnd", new HashMap());
            }
        }
        Pair[] pairArr = new Pair[1];
        IPlayerManager player = getPlayer();
        if (player != null) {
            currentPosition = player.getCurrentPosition();
        } else {
            currentPosition = 0;
        }
        pairArr[0] = TuplesKt.to("progress", Integer.valueOf((int) currentPosition));
        LJI("onProgressChange", MapsKt__MapsKt.hashMapOf(pairArr));
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0080  */
    @Override // com.bytedance.android.ec.host.api.ui.xelement.IECVideoBoxView
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void enterDetail(java.util.HashMap<java.lang.String, java.lang.Object> r6) throws org.json.JSONException {
        /*
            r5 = this;
            java.lang.String r0 = "params"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            java.lang.String r0 = "schema"
            java.lang.Object r4 = r6.get(r0)
            boolean r0 = r4 instanceof java.lang.String
            if (r0 == 0) goto Lc8
            java.lang.String r4 = (java.lang.String) r4
            if (r4 == 0) goto Lc8
            r3 = 1
            r5.v = r3
            X.0N5l r0 = X.C592460N5l.LIZ
            r0.getClass()
            X.0N4x r0 = X.C592460N5l.LIZ()
            boolean r0 = r0.LJII()
            if (r0 == 0) goto L2e
            X.13T1 r0 = X.C13T1.LIZ
            r0.getClass()
            java.lang.String r4 = X.C13T1.LIZ(r4)
        L2e:
            r0 = 2
            int[] r2 = new int[r0]
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(r5, r2)
            X.0O2J r1 = X.C0O2J.LIZ
            r0 = 0
            r0 = r2[r0]
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r1.getClass()
            X.C0O2J.LIZJ = r0
            r0 = r2[r3]
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            X.C0O2J.LIZLLL = r0
            int r0 = r5.getWidth()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            X.C0O2J.LJ = r0
            int r0 = r5.getHeight()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            X.C0O2J.LJFF = r0
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r5.c
            X.C0O2J.LIZIZ = r0
            r0 = 200(0xc8, double:9.9E-322)
            X.C0O2J.LJI = r0
            com.ss.android.ugc.aweme.video.IPlayerManager r3 = r5.getPlayer()
            if (r3 == 0) goto La9
            java.lang.String r1 = "animationType"
            boolean r0 = r6.containsKey(r1)
            if (r0 == 0) goto L80
            java.lang.Object r1 = r6.get(r1)
            boolean r0 = r1 instanceof java.lang.String
            if (r0 == 0) goto L80
            java.lang.String r1 = (java.lang.String) r1
            if (r1 != 0) goto L82
        L80:
            java.lang.String r1 = ""
        L82:
            java.lang.String r0 = "alpha"
            boolean r0 = android.text.TextUtils.equals(r1, r0)
            java.lang.String r2 = "getContext(...)"
            if (r0 == 0) goto Laa
            com.ss.android.ugc.aweme.detail.arch.DetailFeedRouter$Companion r1 = com.ss.android.ugc.aweme.detail.arch.DetailFeedRouter.Companion
            android.content.Context r0 = r5.getContext()
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r2)
            com.ss.android.ugc.aweme.detail.arch.DetailFeedRouter r2 = r1.buildRoute(r0)
            java.lang.Class<com.ss.android.ugc.aweme.commerce.sdk.hybrid.xelement.ecomvideo.animation.ImmersionMallDetailFeedAnimExtension> r0 = com.ss.android.ugc.aweme.commerce.sdk.hybrid.xelement.ecomvideo.animation.ImmersionMallDetailFeedAnimExtension.class
            r2.animExtension(r0)
            r0 = -1
            r2.continuePlay(r3, r0)
            r2.withUrl(r4)
            r2.open()
        La9:
            return
        Laa:
            com.ss.android.ugc.aweme.detail.arch.DetailFeedRouter$Companion r1 = com.ss.android.ugc.aweme.detail.arch.DetailFeedRouter.Companion
            android.content.Context r0 = r5.getContext()
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r2)
            com.ss.android.ugc.aweme.detail.arch.DetailFeedRouter r2 = r1.buildRoute(r0)
            java.lang.Class<com.ss.android.ugc.aweme.commerce.sdk.hybrid.xelement.ecomvideo.animation.MallHomePageDetailFeedAnimExtension> r0 = com.ss.android.ugc.aweme.commerce.sdk.hybrid.xelement.ecomvideo.animation.MallHomePageDetailFeedAnimExtension.class
            r2.animExtension(r0)
            r0 = -1
            r2.continuePlay(r3, r0)
            r2.withUrl(r4)
            r2.open()
            return
        Lc8:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.commerce.sdk.hybrid.xelement.ecomvideo.ECVideoBoxForLynx.enterDetail(java.util.HashMap):void");
    }

    @Override // com.bytedance.android.ec.host.api.ui.xelement.IECVideoBoxView
    public void setSrc(String src) {
        Object objLIZLLL;
        String queryParameter;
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
                if (!Intrinsics.areEqual(this.b, objLIZLLL)) {
                    this.f9076t = true;
                    this.a = true;
                }
                Uri uri = (Uri) objLIZLLL;
                this.b = uri;
                this.w = uri.getBooleanQueryParameter("newLayout", false);
                Uri uri2 = this.b;
                if (uri2 != null) {
                    booleanQueryParameter = uri2.getBooleanQueryParameter("enableOffline", false);
                }
                this.x = booleanQueryParameter;
                Uri uri3 = this.b;
                if (uri3 != null && uri3.isHierarchical() && (queryParameter = uri3.getQueryParameter("play_url")) != null) {
                    if (this.x) {
                        this.C.loadAsync(queryParameter, new TaskConfig(""), new ALambdaS165S1100000_40(queryParameter, this, 4), new ALambdaS165S1100000_40(this, queryParameter, 5));
                    } else {
                        this.u = queryParameter;
                    }
                }
                this.A.LJIILIIL(this.b);
                return;
            }
            if (!(objLIZLLL instanceof Aweme)) {
                return;
            }
            Aweme aweme = (Aweme) objLIZLLL;
            AwemeService.LJIJI().LLIIIZ(aweme);
            if (this.b == null) {
                Aweme aweme2 = this.c;
                if (aweme2 != null) {
                    aid = aweme2.getAid();
                }
                if (!Intrinsics.areEqual(aid, aweme.getAid())) {
                    this.f9076t = true;
                    this.a = true;
                }
            }
            this.c = aweme;
            this.A.setAweme(aweme);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x002f  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x003e  */
    @Override // com.bytedance.android.ec.host.api.ui.xelement.IECVideoBoxView
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void playReal(final kotlin.jvm.functions.Function0<kotlin.Unit> r12) {
        /*
            Method dump skipped, instructions count: 319
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.commerce.sdk.hybrid.xelement.ecomvideo.ECVideoBoxForLynx.playReal(kotlin.jvm.functions.Function0):void");
    }

    public final void LJI(String str, Map<String, ? extends Object> map) {
        Function2<? super String, ? super Map<String, ? extends Object>, Unit> function2 = this.H;
        if (function2 != null) {
            function2.invoke(str, map);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ECVideoBoxForLynx(Context context, boolean z) {
        this(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.I = z;
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onDecoderBuffering(String str, boolean z) {
        if (LJIIJJI(str)) {
            this.A.onDecoderBuffering(str, z);
        }
    }

    @Override // com.bytedance.android.ec.host.api.ui.xelement.IECVideoBoxView
    public final void seek(int i, boolean z) {
        this.h = i;
        playReal(new ALambdaS13S0111000_40(this, z, i, 2));
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPlayStop(String str, JSONObject playinfo) {
        Intrinsics.checkNotNullParameter(playinfo, "playinfo");
        if (LJIIJJI(str)) {
            this.A.onPlayStop(str, playinfo);
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onRetryOnError(String str, MediaError obj) {
        Intrinsics.checkNotNullParameter(obj, "obj");
        LJI("onError", MapsKt__MapsKt.hashMapOf(TuplesKt.to("message", obj.toString())));
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onBuffering(String str, boolean z) {
        if (LJIIJJI(str)) {
            LJI("onBuffering", MapsKt__MapsKt.hashMapOf(TuplesKt.to("buffer", Integer.valueOf(z ? 1 : 0))));
            this.A.onBuffering(str, z);
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPlayFailed(String str, MediaError error) {
        Intrinsics.checkNotNullParameter(error, "error");
        if (LJIIJJI(error.sourceId)) {
            LJI("onPlayFailed", MapsKt__MapsKt.hashMapOf(TuplesKt.to("message", error.toString())));
            this.A.onPlayFailed(error.sourceId, error);
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onRenderFirstFrame(String str, PlayerFirstFrameEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (LJIIJJI(event.getId())) {
            KeepSurfaceTextureView keepSurfaceTextureView = this.L;
            if (keepSurfaceTextureView != null) {
                keepSurfaceTextureView.setAlpha(1.0f);
            }
            this.N.setAlpha(0.0f);
            KeepSurfaceTextureView keepSurfaceTextureView2 = this.M;
            if (keepSurfaceTextureView2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(this, keepSurfaceTextureView2);
            }
            this.s = 0.0f;
            LJI("onFirstFrame", new HashMap());
            if (this.F) {
                pause();
            } else {
                LJI("onPlay", new HashMap());
            }
            this.A.onRenderFirstFrame(event.getId(), event);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ECVideoBoxForLynx(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.e = 166;
        this.f = "fill";
        this.l = -1.0f;
        this.f9075m = -1.0f;
        this.n = -1;
        this.p = "";
        this.r = 1.0f;
        this.u = "";
        this.A = new VideoEventReporter();
        this.C = ResourceLoader.INSTANCE.with("default_bid", "default_bid");
        this.E = 1;
        this.F = true;
        this.f9074J = LazyKt__LazyJVMKt.lazy(AFLambdaS327S0000000_29.get$arr$(233));
        this.K = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new ALambdaS871S0100000_40(this, 80));
        RemoteImageView remoteImageView = new RemoteImageView(context);
        this.N = remoteImageView;
        addView(remoteImageView, -1, -1);
        addOnAttachStateChangeListener(this);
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
    public final void LJIIJ(int r6, int r7, int r8, int r9, com.ss.android.ugc.playerkit.videoview.KeepSurfaceTextureView r10, java.lang.String r11) {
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
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.commerce.sdk.hybrid.xelement.ecomvideo.ECVideoBoxForLynx.LJIIJ(int, int, int, int, com.ss.android.ugc.playerkit.videoview.KeepSurfaceTextureView, java.lang.String):void");
    }
}
