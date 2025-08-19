package com.ss.android.ugc.aweme.commerce.sdk.hybrid.xelement.ecomgiftlist;

import X.C0LOC;
import X.C0XNL;
import X.C0YVD;
import X.C13T1;
import X.C144D;
import X.C144E;
import X.C144F;
import X.C144I;
import X.C202467143y;
import X.C202511145q;
import X.TextureViewSurfaceTextureListenerC202468143z;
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
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.commerce.sdk.hybrid.xelement.ecomgiftlist.ECVideoBoxForGiftList;
import com.ss.android.ugc.aweme.components.video.playbox.VideoEventReporter;
import com.ss.android.ugc.aweme.detail.arch.DetailFeedRouter;
import com.ss.android.ugc.aweme.detail.extensions.data.DetailDataEvent;
import com.ss.android.ugc.aweme.detail.extensions.data.FixedFeedDataExtension;
import com.ss.android.ugc.aweme.detail.listener.IDetailFeedListener;
import com.ss.android.ugc.aweme.detail.model.VideoViewLocation;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener;
import com.ss.android.ugc.aweme.player.sdk.model.IResolution;
import com.ss.android.ugc.aweme.player.sdk.model.ManualResolution;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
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
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AFLambdaS327S0000000_29;
import kotlin.jvm.internal.ALambdaS13S0111000_40;
import kotlin.jvm.internal.ALambdaS165S1100000_40;
import kotlin.jvm.internal.ALambdaS871S0100000_40;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes36.dex */
public final class ECVideoBoxForGiftList extends IECVideoBoxView implements OnUIPlayListener, View.OnAttachStateChangeListener, C144I, C144D {
    public boolean A;
    public Function3<? super Integer, ? super String, ? super Integer, Unit> B;
    public final Lazy C;
    public final Lazy D;
    public KeepSurfaceTextureView E;
    public KeepSurfaceTextureView F;
    public final RemoteImageView G;
    public C144F H;
    public C202467143y I;

    /* renamed from: J, reason: collision with root package name */
    public int f9069J;
    public float K;
    public float L;
    public Runnable M;
    public boolean a;
    public Uri b;
    public Aweme c;
    public List<? extends Aweme> d;
    public boolean e;
    public int f;
    public String g;
    public boolean h;
    public int i;
    public boolean j;
    public String k;
    public UrlModel l;

    /* renamed from: m, reason: collision with root package name */
    public float f9070m;
    public boolean n;
    public String o;
    public boolean p;
    public boolean q;
    public boolean r;
    public int s;

    /* renamed from: t, reason: collision with root package name */
    public int f9071t;
    public final VideoEventReporter u;
    public float[] v;
    public final ResourceLoaderService w;
    public boolean x;
    public boolean y;
    public VideoControl z;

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
    public final void onPlayCompletedFirstTime(String str) {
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
    public final void onPlayPause(String str) {
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onPlayPrepared(String str) {
        OnUIPlayListener.CC.$default$onPlayPrepared(this, str);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    @Deprecated(message = "Deprecated in Java")
    public final void onPlayProgressChange(float f) {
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
    @Deprecated(message = "Deprecated in Java")
    public final void onRenderReady(PlayerEvent playerEvent) {
        Intrinsics.checkNotNullParameter(playerEvent, "playerEvent");
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onResumePlay(String str) {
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
    public final void onRetryOnError(String str, MediaError obj) {
        Intrinsics.checkNotNullParameter(obj, "obj");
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
    public void setDeviceChangeAware(boolean z) {
    }

    @Override // com.bytedance.android.ec.host.api.ui.xelement.IECVideoBoxView
    public void setStateChangeReporter(Function2<? super String, ? super Map<String, ? extends Object>, Unit> function2) {
    }

    @Override // X.C144I
    public final void LIZJ() {
        destroy();
    }

    @Override // X.C144D
    public int getPosition() {
        return this.f9069J;
    }

    @Override // com.bytedance.android.ec.host.api.ui.xelement.IECVideoBoxView
    public final void onPropsUpdateOnce() {
        if (this.n) {
            LJFF();
        }
    }

    private final IPlayerManager getPlayer() {
        return (IPlayerManager) this.C.getValue();
    }

    private final TextureViewSurfaceTextureListenerC202468143z getSurfaceListener() {
        return (TextureViewSurfaceTextureListenerC202468143z) this.D.getValue();
    }

    @Override // X.C144D
    public final void LIZ() {
        TimonTransmit.android_view_View_removeCallbacks(this, this.M);
        pause();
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
        VideoControl videoControl = this.z;
        if (videoControl != null && (iPlayerManager = videoControl.LIZIZ) != null) {
            return (int) iPlayerManager.getDuration();
        }
        return 0;
    }

    @Override // com.bytedance.android.ec.host.api.ui.xelement.IECVideoBoxView
    public final void pause() {
        IPlayerManager player;
        VideoControl videoControl = this.z;
        if (videoControl != null) {
            videoControl.LJFF();
        }
        this.u.LJIIJ();
        if (this.f > 0 && (player = getPlayer()) != null) {
            player.stopSamplePlayProgress();
        }
        this.y = true;
    }

    public final void LJI() {
        this.A = false;
        KeepSurfaceTextureView keepSurfaceTextureView = this.E;
        if (keepSurfaceTextureView != null) {
            keepSurfaceTextureView.setAlpha(1.0f);
        }
        this.G.setAlpha(0.0f);
        VideoControl videoControl = this.z;
        if (videoControl != null) {
            VideoControl.LJIIIIZZ(videoControl);
        }
        VideoControl videoControl2 = this.z;
        if (videoControl2 != null) {
            videoControl2.LJ();
        }
        TimonTransmit.android_view_View_postDelayed(this, new Runnable() { // from class: X.144A
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                VideoControl videoControl3 = this.a.z;
                if (videoControl3 != null) {
                    VideoControl.LJIIIIZZ(videoControl3);
                }
            }
        }, 500L);
    }

    @Override // com.bytedance.android.ec.host.api.ui.xelement.IECVideoBoxView
    public final void destroy() {
        IPlayerManager player;
        onViewDetachedFromWindow(this);
        this.x = true;
        if (this.f > 0 && (player = getPlayer()) != null) {
            player.stopSamplePlayProgress();
        }
        VideoControl videoControl = this.z;
        if (videoControl != null) {
            videoControl.LJFF();
        }
        VideoControl videoControl2 = this.z;
        if (videoControl2 != null) {
            videoControl2.LIZJ();
        }
        if (!this.p) {
            int i = C0YVD.LIZJ;
            C0LOC.LIZ.LIZIZ(getPlayer());
            RemoteImageView remoteImageView = this.G;
            if (remoteImageView.getTag() != null) {
                remoteImageView.setAlpha(1.0f);
            }
        }
        this.u.release();
    }

    @Override // android.widget.RelativeLayout, android.view.View, android.view.ViewParent
    public final void requestLayout() {
        super.requestLayout();
        if (!this.q && getWidth() > 0 && getHeight() > 0) {
            measure(View.MeasureSpec.makeMeasureSpec(getWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(getHeight(), 1073741824));
            layout(getPaddingLeft() + getLeft(), getPaddingTop() + getTop(), getWidth() + getPaddingLeft() + getLeft(), getHeight() + getPaddingTop() + getTop());
        }
    }

    public final void LJFF() {
        String uri;
        ScalingUtils.ScaleType scaleType;
        String str;
        ScalingUtils.ScaleType scaleType2;
        IPlayerManager player;
        if (this.a) {
            if (this.f > 0 && (player = getPlayer()) != null) {
                player.stopSamplePlayProgress();
            }
            VideoControl videoControl = this.z;
            if (videoControl != null) {
                videoControl.LJFF();
            }
            VideoControl videoControl2 = this.z;
            if (videoControl2 != null) {
                videoControl2.LIZJ();
            }
            this.F = this.E;
            String uri2 = null;
            KeepSurfaceTextureView keepSurfaceTextureView = new KeepSurfaceTextureView(getContext(), null);
            keepSurfaceTextureView.setAlpha(0.0f);
            this.E = keepSurfaceTextureView;
            addView(keepSurfaceTextureView, -1, -1);
            VideoControl videoControl3 = new VideoControl(this.E, this, AVScene.ORDER_GIFT_LIST);
            this.z = videoControl3;
            videoControl3.LIZIZ = getPlayer();
            this.u.Pv(getPlayer(), Boolean.FALSE);
            KeepSurfaceTextureView keepSurfaceTextureView2 = this.E;
            if (keepSurfaceTextureView2 != null) {
                keepSurfaceTextureView2.setSurfaceTextureListener(getSurfaceListener());
            }
            VideoControl videoControl4 = this.z;
            if (videoControl4 != null) {
                Uri uri3 = this.b;
                if (uri3 != null && uri3.isHierarchical()) {
                    videoControl4.LJFF = this.o;
                } else {
                    videoControl4.LJ = this.c;
                }
            }
            requestLayout();
            if (!Intrinsics.areEqual(this.G.getTag(), this.k) && (str = this.k) != null && str.length() > 0) {
                RemoteImageView remoteImageView = this.G;
                remoteImageView.setAlpha(1.0f);
                GenericDraweeHierarchy hierarchy = remoteImageView.getHierarchy();
                String str2 = this.g;
                if (Intrinsics.areEqual(str2, "contain")) {
                    scaleType2 = ScalingUtils.ScaleType.FIT_CENTER;
                } else if (Intrinsics.areEqual(str2, "cover")) {
                    scaleType2 = ScalingUtils.ScaleType.CENTER_CROP;
                } else {
                    scaleType2 = ScalingUtils.ScaleType.FIT_XY;
                }
                hierarchy.setActualImageScaleType(scaleType2);
                FrescoHelper.bindImage(remoteImageView, this.k);
                remoteImageView.setTag(this.k);
            } else {
                Object tag = this.G.getTag();
                UrlModel urlModel = this.l;
                if (urlModel != null) {
                    uri = urlModel.getUri();
                } else {
                    uri = null;
                }
                if (!Intrinsics.areEqual(tag, uri) && this.l != null) {
                    RemoteImageView remoteImageView2 = this.G;
                    remoteImageView2.setAlpha(1.0f);
                    GenericDraweeHierarchy hierarchy2 = remoteImageView2.getHierarchy();
                    String str3 = this.g;
                    if (Intrinsics.areEqual(str3, "contain")) {
                        scaleType = ScalingUtils.ScaleType.FIT_CENTER;
                    } else if (Intrinsics.areEqual(str3, "cover")) {
                        scaleType = ScalingUtils.ScaleType.CENTER_CROP;
                    } else {
                        scaleType = ScalingUtils.ScaleType.FIT_XY;
                    }
                    hierarchy2.setActualImageScaleType(scaleType);
                    FrescoHelper.LJIIJJI(this.l, remoteImageView2);
                    UrlModel urlModel2 = this.l;
                    if (urlModel2 != null) {
                        uri2 = urlModel2.getUri();
                    }
                    remoteImageView2.setTag(uri2);
                }
            }
        } else if (this.e) {
            VideoControl videoControl5 = this.z;
            if (videoControl5 != null) {
                videoControl5.LJ();
            }
        } else {
            VideoControl videoControl6 = this.z;
            if (videoControl6 != null) {
                float f = this.f9070m;
                IPlayerManager iPlayerManager = videoControl6.LIZIZ;
                if (iPlayerManager != null) {
                    iPlayerManager.LJIIJJI(f, f);
                }
            }
        }
        playReal(new ALambdaS871S0100000_40(this, 77));
        this.n = false;
        this.a = false;
    }

    @Override // com.bytedance.android.ec.host.api.ui.xelement.IECVideoBoxView
    public void setAutoPlay(boolean z) {
        this.h = z;
    }

    @Override // com.bytedance.android.ec.host.api.ui.xelement.IECVideoBoxView
    public void setLoop(boolean z) {
        this.j = z;
    }

    public final void setPosition(int i) {
        this.f9069J = i;
    }

    @Override // com.bytedance.android.ec.host.api.ui.xelement.IECVideoBoxView
    public void setRate(int i) {
        this.f = i;
    }

    public final boolean LJ(boolean z) {
        if (z) {
            this.n = true;
        }
        return z;
    }

    @Override // com.bytedance.android.ec.host.api.ui.xelement.IECVideoBoxView
    public void setObjectFit(String objectFit) {
        Intrinsics.checkNotNullParameter(objectFit, "objectFit");
        this.g = objectFit;
    }

    public final void setOnVideoScrollListener(Function3<? super Integer, ? super String, ? super Integer, Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.B = listener;
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPlayPrepare(String str) {
        if (LJIIJ(str)) {
            this.u.onPlayPrepare(str);
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View v) {
        Intrinsics.checkNotNullParameter(v, "v");
        C202467143y c202467143y = this.I;
        if (c202467143y != null) {
            c202467143y.a.remove(this);
        }
    }

    @Override // android.view.View
    public final void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        if (z && this.A) {
            LJI();
        }
    }

    @Override // com.bytedance.android.ec.host.api.ui.xelement.IECVideoBoxView
    public void setInitTime(int i) {
        boolean z;
        if (this.i != i) {
            z = true;
        } else {
            z = false;
        }
        LJ(z);
        this.i = i;
    }

    @Override // com.bytedance.android.ec.host.api.ui.xelement.IECVideoBoxView
    public void setLogExtra(HashMap<String, Object> logExtra) {
        Intrinsics.checkNotNullParameter(logExtra, "logExtra");
        this.u.LJIIL(logExtra);
    }

    @Override // com.bytedance.android.ec.host.api.ui.xelement.IECVideoBoxView
    public void setMuted(boolean z) {
        boolean z2;
        if (this.e != z) {
            z2 = true;
        } else {
            z2 = false;
        }
        LJ(z2);
        this.e = z;
    }

    public final void setPosterUrlModel(UrlModel urlModel) {
        LJ(!Intrinsics.areEqual(this.l, urlModel));
        this.l = urlModel;
    }

    @Override // com.bytedance.android.ec.host.api.ui.xelement.IECVideoBoxView
    public void setVideoHeight(int i) {
        boolean z;
        if (i != this.f9071t) {
            z = true;
        } else {
            z = false;
        }
        LJ(z);
        this.f9071t = i;
    }

    @Override // com.bytedance.android.ec.host.api.ui.xelement.IECVideoBoxView
    public void setVideoWidth(int i) {
        boolean z;
        if (i != this.s) {
            z = true;
        } else {
            z = false;
        }
        LJ(z);
        this.s = i;
    }

    @Override // com.bytedance.android.ec.host.api.ui.xelement.IECVideoBoxView
    public void setBorderRadius(float[] fArr) {
        if (!Arrays.equals(this.v, fArr)) {
            this.n = true;
            this.a = true;
        }
        this.v = fArr;
        invalidate();
    }

    @Override // com.bytedance.android.ec.host.api.ui.xelement.IECVideoBoxView
    public void setPoster(String poster) {
        Intrinsics.checkNotNullParameter(poster, "poster");
        LJ(!Intrinsics.areEqual(this.k, poster));
        this.k = poster;
    }

    @Override // com.bytedance.android.ec.host.api.ui.xelement.IECVideoBoxView
    public void setVolume(float f) {
        boolean z;
        if (this.f9070m == f) {
            z = true;
        } else {
            z = false;
        }
        LJ(!z);
        this.f9070m = f;
    }

    public final boolean LJIIJ(String str) {
        String queryParameter;
        if (this.r) {
            return Intrinsics.areEqual(str, this.o);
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

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPlayCompleted(String str) {
        IPlayerManager player;
        if (LJIIJ(str) && !this.j) {
            VideoControl videoControl = this.z;
            if (videoControl != null) {
                videoControl.LJFF();
            }
            this.u.LJIIJ();
            if (this.f > 0 && (player = getPlayer()) != null) {
                player.stopSamplePlayProgress();
            }
        }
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.hy.xe.eco6.ECVideoBoxForGiftList", "com_ss_android_ugc_aweme_commerce_sdk_hybrid_xelement_ecomgiftlist_ECVideoBoxForGiftList_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View v) {
        Float fValueOf;
        KeepSurfaceTextureView keepSurfaceTextureView;
        Intrinsics.checkNotNullParameter(v, "v");
        this.p = false;
        C202467143y c202467143y = C144E.LIZIZ;
        this.I = c202467143y;
        if (c202467143y != null) {
            c202467143y.a.add(this);
        }
        KeepSurfaceTextureView keepSurfaceTextureView2 = this.E;
        if (keepSurfaceTextureView2 != null) {
            fValueOf = Float.valueOf(keepSurfaceTextureView2.getAlpha());
        } else {
            fValueOf = null;
        }
        if (!Intrinsics.areEqual(fValueOf, 0.0f) && this.G.getAlpha() != 0.0f && (keepSurfaceTextureView = this.E) != null) {
            keepSurfaceTextureView.setAlpha(0.0f);
        }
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
                this.n = true;
                this.a = true;
            }
        }
        this.c = awemeLIZJ;
        this.u.setAweme(awemeLIZJ);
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

    @Override // com.bytedance.android.ec.host.api.ui.xelement.IECVideoBoxView
    public final void playReal(final Function0<Unit> function0) {
        boolean zLJI;
        IPlayerManager player;
        this.u.TT();
        if (this.j) {
            VideoControl videoControl = this.z;
            if (videoControl != null) {
                zLJI = videoControl.LIZIZ(this.i);
            } else {
                return;
            }
        } else {
            VideoControl videoControl2 = this.z;
            if (videoControl2 == null) {
                return;
            } else {
                zLJI = videoControl2.LJI(this.i);
            }
        }
        if (!zLJI && !this.x) {
            TimonTransmit.android_view_View_postDelayed(this, new Runnable() { // from class: X.1449
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.playReal(function0);
                }
            }, 100L);
            return;
        }
        this.i = 0;
        if (this.e) {
            VideoControl videoControl3 = this.z;
            if (videoControl3 != null) {
                videoControl3.LJ();
            }
        } else {
            VideoControl videoControl4 = this.z;
            if (videoControl4 != null) {
                float f = this.f9070m;
                IPlayerManager iPlayerManager = videoControl4.LIZIZ;
                if (iPlayerManager != null) {
                    iPlayerManager.LJIIJJI(f, f);
                }
            }
        }
        if (this.f > 0 && (player = getPlayer()) != null) {
            player.LIZIZ(this.f);
        }
        this.y = false;
        if (function0 == null) {
            return;
        }
        function0.invoke();
    }

    @Override // com.bytedance.android.ec.host.api.ui.xelement.IECVideoBoxView
    public final void enterDetail(HashMap<String, Object> params) {
        String str;
        String aid;
        Intrinsics.checkNotNullParameter(params, "params");
        this.G.setAlpha(0.0f);
        KeepSurfaceTextureView keepSurfaceTextureView = this.E;
        if (keepSurfaceTextureView != null) {
            keepSurfaceTextureView.setAlpha(1.0f);
        }
        Object obj = params.get("schema");
        if (obj instanceof String) {
            str = (String) obj;
        } else {
            str = null;
        }
        this.p = true;
        int[] iArr = new int[2];
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(this, iArr);
        IDetailFeedListener iDetailFeedListener = new IDetailFeedListener() { // from class: X.143x
            @Override // com.ss.android.ugc.aweme.detail.listener.IDetailFeedListener
            public final void onExit() {
                IDetailFeedListener.DefaultImpls.onExit(this);
            }

            @Override // com.ss.android.ugc.aweme.detail.listener.IDetailFeedListener
            public final void O1(DetailDataEvent detailDataEvent) {
                IDetailFeedListener.DefaultImpls.onDataChange(this, detailDataEvent);
            }

            @Override // com.ss.android.ugc.aweme.detail.listener.IDetailFeedListener
            public final void LJIIJ(Aweme aweme) {
                int i;
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                List<? extends Aweme> list = this.a.d;
                if (list != null) {
                    Iterator<? extends Aweme> it = list.iterator();
                    i = 0;
                    while (it.hasNext()) {
                        if (Intrinsics.areEqual(it.next().getAid(), aweme.getAid())) {
                            break;
                        } else {
                            i++;
                        }
                    }
                    i = -1;
                } else {
                    i = -1;
                }
                boolean z = true;
                int i2 = i + 1;
                if (this.a.f9069J != i2) {
                    z = false;
                }
                EventBusWrapper.post(new C961170b0i(i2, z));
                if (z) {
                    this.a.LJI();
                    return;
                }
                ECVideoBoxForGiftList eCVideoBoxForGiftList = this.a;
                eCVideoBoxForGiftList.A = false;
                KeepSurfaceTextureView keepSurfaceTextureView2 = eCVideoBoxForGiftList.E;
                if (keepSurfaceTextureView2 != null) {
                    keepSurfaceTextureView2.setAlpha(0.0f);
                }
                this.a.G.setAlpha(1.0f);
                VideoControl videoControl = this.a.z;
                if (videoControl != null) {
                    VideoControl.LJIIIIZZ(videoControl);
                }
                VideoControl videoControl2 = this.a.z;
                if (videoControl2 != null) {
                    videoControl2.LJ();
                }
                final ECVideoBoxForGiftList eCVideoBoxForGiftList2 = this.a;
                TimonTransmit.android_view_View_postDelayed(eCVideoBoxForGiftList2, new Runnable() { // from class: X.1447
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        VideoControl videoControl3 = eCVideoBoxForGiftList2.z;
                        if (videoControl3 != null) {
                            VideoControl.LJIIIIZZ(videoControl3);
                        }
                        VideoControl videoControl4 = eCVideoBoxForGiftList2.z;
                        if (videoControl4 != null) {
                            videoControl4.LJFF();
                        }
                    }
                }, 500L);
            }

            @Override // com.ss.android.ugc.aweme.detail.listener.IDetailFeedListener
            public final void LJLIIL(Aweme aweme) {
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                List<? extends Aweme> list = this.a.d;
                int i = -1;
                if (list != null) {
                    Iterator<? extends Aweme> it = list.iterator();
                    int i2 = 0;
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        if (Intrinsics.areEqual(it.next().getAid(), aweme.getAid())) {
                            i = i2;
                            break;
                        }
                        i2++;
                    }
                }
                Function3<? super Integer, ? super String, ? super Integer, Unit> function3 = this.a.B;
                if (function3 != null) {
                    Integer numValueOf = Integer.valueOf(i + 1);
                    String aid2 = aweme.getAid();
                    if (aid2 == null) {
                        aid2 = "";
                    }
                    function3.invoke(numValueOf, aid2, 1);
                }
            }
        };
        IPlayerManager player = getPlayer();
        if (player != null) {
            VideoViewLocation videoViewLocation = new VideoViewLocation();
            videoViewLocation.x = iArr[0] + ((int) this.K);
            videoViewLocation.y = iArr[1] + ((int) this.L);
            float f = 2;
            videoViewLocation.width = getWidth() - ((int) (this.K * f));
            videoViewLocation.height = getHeight() - ((int) (this.L * f));
            Aweme aweme = this.c;
            if (aweme != null) {
                aid = aweme.getAid();
            } else {
                aid = null;
            }
            videoViewLocation.aid = aid;
            videoViewLocation.oneOff = false;
            videoViewLocation.token = System.currentTimeMillis();
            videoViewLocation.transitionDuration = CameraPositionSearchWaitTime.DEFAULT;
            VideoViewLocation.aweme = this.c;
            this.A = true;
            C202467143y c202467143y = this.I;
            if (c202467143y != null) {
                int i = this.f9069J;
                Set<C144D> set = c202467143y.a;
                ArrayList arrayList = new ArrayList();
                for (C144D c144d : set) {
                    if (c144d.getPosition() != i) {
                        arrayList.add(c144d);
                    }
                }
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    ((C144D) it.next()).LIZ();
                }
            }
            if (this.c != null) {
                DetailFeedRouter.Companion companion = DetailFeedRouter.Companion;
                Context context = getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                DetailFeedRouter detailFeedRouterBuildRoute = companion.buildRoute(context);
                detailFeedRouterBuildRoute.dataExtension(FixedFeedDataExtension.class, this.d);
                detailFeedRouterBuildRoute.listener(iDetailFeedListener, null);
                detailFeedRouterBuildRoute.animConfig(new C202511145q(videoViewLocation, player));
                detailFeedRouterBuildRoute.withUrl(str);
                detailFeedRouterBuildRoute.open();
            }
        }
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
                    this.n = true;
                    this.a = true;
                }
                Uri uri = (Uri) objLIZLLL;
                this.b = uri;
                this.q = uri.getBooleanQueryParameter("newLayout", false);
                Uri uri2 = this.b;
                if (uri2 != null) {
                    booleanQueryParameter = uri2.getBooleanQueryParameter("enableOffline", false);
                }
                this.r = booleanQueryParameter;
                Uri uri3 = this.b;
                if (uri3 != null && uri3.isHierarchical() && (queryParameter = uri3.getQueryParameter("play_url")) != null) {
                    if (this.r) {
                        this.w.loadAsync(queryParameter, new TaskConfig(""), new ALambdaS165S1100000_40(queryParameter, this, 2), new ALambdaS165S1100000_40(this, queryParameter, 3));
                    } else {
                        this.o = queryParameter;
                    }
                }
                this.u.LJIILIIL(this.b);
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
                    this.n = true;
                    this.a = true;
                }
            }
            this.c = aweme;
            this.u.setAweme(aweme);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ECVideoBoxForGiftList(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onBuffering(String str, boolean z) {
        if (LJIIJ(str)) {
            this.u.onBuffering(str, z);
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onDecoderBuffering(String str, boolean z) {
        if (LJIIJ(str)) {
            this.u.onDecoderBuffering(str, z);
        }
    }

    @Override // com.bytedance.android.ec.host.api.ui.xelement.IECVideoBoxView
    public final void seek(int i, boolean z) {
        this.i = i;
        playReal(new ALambdaS13S0111000_40(this, z, i, 1));
    }

    @Override // X.C144D
    public final void LIZIZ(int i, boolean z) {
        if (z) {
            Runnable runnable = new Runnable() { // from class: X.1443
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    String aid;
                    ECVideoBoxForGiftList eCVideoBoxForGiftList = this.a;
                    Function3<? super Integer, ? super String, ? super Integer, Unit> function3 = eCVideoBoxForGiftList.B;
                    if (function3 != null) {
                        Integer numValueOf = Integer.valueOf(eCVideoBoxForGiftList.f9069J);
                        Aweme aweme = this.a.c;
                        if (aweme == null || (aid = aweme.getAid()) == null) {
                            aid = "";
                        }
                        function3.invoke(numValueOf, aid, 0);
                    }
                }
            };
            this.M = runnable;
            TimonTransmit.android_view_View_postDelayed(this, runnable, 500L);
        }
        this.i = i;
        IECVideoBoxView.playReal$default(this, null, 1, null);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPlayFailed(String str, MediaError error) {
        Intrinsics.checkNotNullParameter(error, "error");
        if (LJIIJ(error.sourceId)) {
            this.u.onPlayFailed(error.sourceId, error);
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPlayStop(String str, JSONObject playinfo) {
        Intrinsics.checkNotNullParameter(playinfo, "playinfo");
        if (LJIIJ(str)) {
            this.u.onPlayStop(str, playinfo);
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onRenderFirstFrame(String str, PlayerFirstFrameEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (LJIIJ(event.getId())) {
            KeepSurfaceTextureView keepSurfaceTextureView = this.E;
            if (keepSurfaceTextureView != null) {
                keepSurfaceTextureView.setAlpha(1.0f);
            }
            this.G.setAlpha(0.0f);
            KeepSurfaceTextureView keepSurfaceTextureView2 = this.F;
            if (keepSurfaceTextureView2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(this, keepSurfaceTextureView2);
            }
            if (this.y) {
                pause();
            }
            this.u.onRenderFirstFrame(event.getId(), event);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ECVideoBoxForGiftList(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.f = 166;
        this.g = "fill";
        this.k = "";
        this.f9070m = 1.0f;
        this.o = "";
        this.u = new VideoEventReporter();
        this.w = ResourceLoader.INSTANCE.with("default_bid", "default_bid");
        this.y = true;
        this.C = LazyKt__LazyJVMKt.lazy(AFLambdaS327S0000000_29.get$arr$(232));
        this.D = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new ALambdaS871S0100000_40(this, 78));
        RemoteImageView remoteImageView = new RemoteImageView(context);
        this.G = remoteImageView;
        this.f9069J = -1;
        addView(remoteImageView, -1, -1);
        addOnAttachStateChangeListener(this);
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0055  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJII(int r9, int r10, int r11, int r12, com.ss.android.ugc.playerkit.videoview.KeepSurfaceTextureView r13, java.lang.String r14) {
        /*
            r8 = this;
            if (r10 <= 0) goto L4c
            if (r9 <= 0) goto L4c
            if (r11 <= 0) goto L4c
            if (r12 <= 0) goto L4c
            float r6 = (float) r10
            float r5 = (float) r9
            float r7 = r6 / r5
            float r2 = (float) r12
            float r0 = (float) r11
            float r2 = r2 / r0
            int r1 = r14.hashCode()
            r0 = 3143043(0x2ff583, float:4.404341E-39)
            r3 = 1065353216(0x3f800000, float:1.0)
            if (r1 == r0) goto L4d
            r0 = 94852023(0x5a753b7, float:1.5735357E-35)
            if (r1 == r0) goto L5b
            r0 = 951526612(0x38b724d4, float:8.73298E-5)
            if (r1 != r0) goto L63
            java.lang.String r0 = "contain"
            boolean r0 = r14.equals(r0)
            if (r0 == 0) goto L63
            int r1 = (r7 > r2 ? 1 : (r7 == r2 ? 0 : -1))
            r0 = 1073741824(0x40000000, float:2.0)
            if (r1 <= 0) goto L66
            float r4 = r2 / r7
            float r5 = r5 * r2
            float r6 = r6 - r5
            float r6 = r6 / r0
            r8.L = r6
        L39:
            if (r13 == 0) goto L4c
            android.graphics.Matrix r2 = new android.graphics.Matrix
            r2.<init>()
            int r0 = r9 >> 1
            float r1 = (float) r0
            int r0 = r10 >> 1
            float r0 = (float) r0
            r2.setScale(r3, r4, r1, r0)
            r13.setTransform(r2)
        L4c:
            return
        L4d:
            java.lang.String r0 = "fill"
            boolean r0 = r14.equals(r0)
            if (r0 == 0) goto L63
        L55:
            int r0 = (r7 > r2 ? 1 : (r7 == r2 ? 0 : -1))
            if (r0 <= 0) goto L70
            float r7 = r7 / r2
            goto L6c
        L5b:
            java.lang.String r0 = "cover"
            boolean r0 = r14.equals(r0)
            if (r0 != 0) goto L55
        L63:
            r4 = 1065353216(0x3f800000, float:1.0)
            goto L39
        L66:
            float r7 = r7 / r2
            float r6 = r6 / r2
            float r5 = r5 - r6
            float r5 = r5 / r0
            r8.K = r5
        L6c:
            r4 = 1065353216(0x3f800000, float:1.0)
            r3 = r7
            goto L39
        L70:
            float r2 = r2 / r7
            r4 = r2
            goto L39
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.commerce.sdk.hybrid.xelement.ecomgiftlist.ECVideoBoxForGiftList.LJII(int, int, int, int, com.ss.android.ugc.playerkit.videoview.KeepSurfaceTextureView, java.lang.String):void");
    }
}
