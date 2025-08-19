package com.ss.android.ugc.aweme.commerce.sdk.hybrid.xelement.ecomgiftlist;

import X.AnonymousClass1442;
import X.C0LOC;
import X.C0XNL;
import X.C0YVD;
import X.C13T1;
import X.C202511145q;
import X.C871930Y2i;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.net.Uri;
import android.view.MotionEvent;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.host.api.ui.xelement.IECGiftVideoBoxView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.kit.resourceloader.ResourceLoader;
import com.bytedance.ies.bullet.kit.resourceloader.ResourceLoaderService;
import com.bytedance.ies.bullet.service.base.resourceloader.config.TaskConfig;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.drawable.ScalingUtils;
import com.facebook.drawee.generic.GenericDraweeHierarchy;
import com.google.gson.JsonSyntaxException;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.commerce.sdk.hybrid.xelement.ecomgiftlist.ECVideoBoxForGift;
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
import com.ss.android.ugc.aweme.utils.GsonUtil;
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
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS327S0000000_29;
import kotlin.jvm.internal.ALambdaS165S1100000_40;
import kotlin.jvm.internal.ALambdaS871S0100000_40;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import org.greenrobot.eventbus.Subscribe;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes36.dex */
public final class ECVideoBoxForGift extends IECGiftVideoBoxView implements OnUIPlayListener, View.OnAttachStateChangeListener {
    public final Lazy A;
    public KeepSurfaceTextureView B;
    public KeepSurfaceTextureView C;
    public final RemoteImageView D;
    public float E;
    public float F;
    public boolean a;
    public Uri b;
    public Aweme c;
    public boolean d;
    public final int e;
    public String f;
    public boolean g;
    public boolean h;
    public final String i;
    public UrlModel j;
    public final float k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public String f9067m;
    public boolean n;
    public boolean o;
    public boolean p;
    public final VideoEventReporter q;
    public float[] r;
    public final ResourceLoaderService s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f9068t;
    public boolean u;
    public VideoControl v;
    public Function2<? super String, ? super Map<String, ? extends Object>, Unit> w;
    public boolean x;
    public boolean y;
    public final Lazy z;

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

    @Override // com.bytedance.android.ec.host.api.ui.xelement.IECGiftVideoBoxView
    public final void destroy() {
        onViewDetachedFromWindow(this);
    }

    @Override // com.bytedance.android.ec.host.api.ui.xelement.IECGiftVideoBoxView
    public final void onPropsUpdateOnce() {
        if (this.l) {
            LIZJ();
        }
    }

    private final IPlayerManager getPlayer() {
        return (IPlayerManager) this.z.getValue();
    }

    private final AnonymousClass1442 getSurfaceListener() {
        return (AnonymousClass1442) this.A.getValue();
    }

    @Override // com.bytedance.android.ec.host.api.ui.xelement.IECGiftVideoBoxView
    public final void stop() {
        IPlayerManager iPlayerManager;
        VideoControl videoControl = this.v;
        if (videoControl != null && (iPlayerManager = videoControl.LIZIZ) != null) {
            iPlayerManager.stopPlay();
        }
    }

    @Override // com.bytedance.android.ec.host.api.ui.xelement.IECGiftVideoBoxView
    public final void pause() {
        IPlayerManager player;
        VideoControl videoControl = this.v;
        if (videoControl != null) {
            videoControl.LJFF();
        }
        this.q.LJIIJ();
        if (this.e > 0 && (player = getPlayer()) != null) {
            player.stopSamplePlayProgress();
        }
        this.u = true;
    }

    @Override // android.widget.RelativeLayout, android.view.View, android.view.ViewParent
    public final void requestLayout() {
        super.requestLayout();
        if (!this.o && getWidth() > 0 && getHeight() > 0) {
            measure(View.MeasureSpec.makeMeasureSpec(getWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(getHeight(), 1073741824));
            layout(getPaddingLeft() + getLeft(), getPaddingTop() + getTop(), getWidth() + getPaddingLeft() + getLeft(), getHeight() + getPaddingTop() + getTop());
        }
    }

    public final void LIZJ() {
        String uri;
        ScalingUtils.ScaleType scaleType;
        String str;
        ScalingUtils.ScaleType scaleType2;
        IPlayerManager player;
        if (this.a) {
            if (this.e > 0 && (player = getPlayer()) != null) {
                player.stopSamplePlayProgress();
            }
            VideoControl videoControl = this.v;
            if (videoControl != null) {
                videoControl.LJFF();
            }
            VideoControl videoControl2 = this.v;
            if (videoControl2 != null) {
                videoControl2.LIZJ();
            }
            this.C = this.B;
            String uri2 = null;
            KeepSurfaceTextureView keepSurfaceTextureView = new KeepSurfaceTextureView(getContext(), null);
            keepSurfaceTextureView.setAlpha(0.0f);
            this.B = keepSurfaceTextureView;
            addView(keepSurfaceTextureView, -1, -1);
            VideoControl videoControl3 = new VideoControl(this.B, this, AVScene.ORDER_GIFT_DEFAULT);
            this.v = videoControl3;
            videoControl3.LIZIZ = getPlayer();
            this.q.Pv(getPlayer(), Boolean.FALSE);
            KeepSurfaceTextureView keepSurfaceTextureView2 = this.B;
            if (keepSurfaceTextureView2 != null) {
                keepSurfaceTextureView2.setSurfaceTextureListener(getSurfaceListener());
            }
            VideoControl videoControl4 = this.v;
            if (videoControl4 != null) {
                Uri uri3 = this.b;
                if (uri3 != null && uri3.isHierarchical()) {
                    videoControl4.LJFF = this.f9067m;
                } else {
                    videoControl4.LJ = this.c;
                }
            }
            requestLayout();
            if (!Intrinsics.areEqual(this.D.getTag(), this.i) && (str = this.i) != null && str.length() > 0) {
                RemoteImageView remoteImageView = this.D;
                remoteImageView.setAlpha(1.0f);
                GenericDraweeHierarchy hierarchy = remoteImageView.getHierarchy();
                String str2 = this.f;
                if (Intrinsics.areEqual(str2, "contain")) {
                    scaleType2 = ScalingUtils.ScaleType.FIT_CENTER;
                } else if (Intrinsics.areEqual(str2, "cover")) {
                    scaleType2 = ScalingUtils.ScaleType.CENTER_CROP;
                } else {
                    scaleType2 = ScalingUtils.ScaleType.FIT_XY;
                }
                hierarchy.setActualImageScaleType(scaleType2);
                FrescoHelper.bindImage(remoteImageView, this.i);
                remoteImageView.setTag(this.i);
            } else {
                Object tag = this.D.getTag();
                UrlModel urlModel = this.j;
                if (urlModel != null) {
                    uri = urlModel.getUri();
                } else {
                    uri = null;
                }
                if (!Intrinsics.areEqual(tag, uri) && this.j != null) {
                    RemoteImageView remoteImageView2 = this.D;
                    remoteImageView2.setAlpha(1.0f);
                    GenericDraweeHierarchy hierarchy2 = remoteImageView2.getHierarchy();
                    String str3 = this.f;
                    if (Intrinsics.areEqual(str3, "contain")) {
                        scaleType = ScalingUtils.ScaleType.FIT_CENTER;
                    } else if (Intrinsics.areEqual(str3, "cover")) {
                        scaleType = ScalingUtils.ScaleType.CENTER_CROP;
                    } else {
                        scaleType = ScalingUtils.ScaleType.FIT_XY;
                    }
                    hierarchy2.setActualImageScaleType(scaleType);
                    FrescoHelper.LJIIJJI(this.j, remoteImageView2);
                    UrlModel urlModel2 = this.j;
                    if (urlModel2 != null) {
                        uri2 = urlModel2.getUri();
                    }
                    remoteImageView2.setTag(uri2);
                }
            }
        } else if (this.d) {
            VideoControl videoControl5 = this.v;
            if (videoControl5 != null) {
                videoControl5.LJ();
            }
        } else {
            VideoControl videoControl6 = this.v;
            if (videoControl6 != null) {
                float f = this.k;
                IPlayerManager iPlayerManager = videoControl6.LIZIZ;
                if (iPlayerManager != null) {
                    iPlayerManager.LJIIJJI(f, f);
                }
            }
        }
        LIZ(new ALambdaS871S0100000_40(this, 75));
        EventBusWrapper.register(this);
        this.l = false;
        this.a = false;
    }

    @Override // com.bytedance.android.ec.host.api.ui.xelement.IECGiftVideoBoxView
    public void setAutoPlay(boolean z) {
        this.g = z;
    }

    @Override // com.bytedance.android.ec.host.api.ui.xelement.IECGiftVideoBoxView
    public void setLoop(boolean z) {
        this.h = z;
    }

    @Override // com.bytedance.android.ec.host.api.ui.xelement.IECGiftVideoBoxView
    public void setStateChangeReporter(Function2<? super String, ? super Map<String, ? extends Object>, Unit> function2) {
        this.w = function2;
    }

    @Override // com.bytedance.android.ec.host.api.ui.xelement.IECGiftVideoBoxView
    public void setObjectFit(String objectFit) {
        Intrinsics.checkNotNullParameter(objectFit, "objectFit");
        this.f = objectFit;
    }

    private final void setPosterUrlModel(UrlModel urlModel) {
        if (!Intrinsics.areEqual(this.j, urlModel)) {
            this.l = true;
        }
        this.j = urlModel;
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPlayPrepare(String str) {
        if (LJFF(str)) {
            this.q.onPlayPrepare(str);
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View v) {
        Intrinsics.checkNotNullParameter(v, "v");
        this.n = false;
    }

    @Override // com.bytedance.android.ec.host.api.ui.xelement.IECGiftVideoBoxView
    public void setMuted(boolean z) {
        if (this.d != z) {
            this.l = true;
        }
        this.d = z;
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPlayPause(String str) {
        if (LJFF(str)) {
            LIZIZ("onPause", new HashMap());
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    @Deprecated(message = "Deprecated in Java")
    public final void onRenderReady(PlayerEvent playerEvent) {
        Intrinsics.checkNotNullParameter(playerEvent, "playerEvent");
        if (LJFF(playerEvent.LIZ)) {
            LIZIZ("onReadyDisplay", new HashMap());
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onResumePlay(String str) {
        if (LJFF(str)) {
            LIZIZ("onPlay", new HashMap());
        }
    }

    @Override // com.bytedance.android.ec.host.api.ui.xelement.IECGiftVideoBoxView
    public void setBorderRadius(float[] fArr) {
        if (!Arrays.equals(this.r, fArr)) {
            this.l = true;
            this.a = true;
        }
        this.r = fArr;
        invalidate();
    }

    public final boolean LJFF(String str) {
        String queryParameter;
        if (this.p) {
            return Intrinsics.areEqual(str, this.f9067m);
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
        if (LJFF(str) && !this.h) {
            VideoControl videoControl = this.v;
            if (videoControl != null) {
                videoControl.LJFF();
            }
            this.q.LJIIJ();
            if (this.e > 0 && (player = getPlayer()) != null) {
                player.stopSamplePlayProgress();
            }
        }
    }

    @Override // com.bytedance.android.ec.host.api.ui.xelement.IECGiftVideoBoxView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.hy.xe.eco6.ecv11", "com_ss_android_ugc_aweme_commerce_sdk_hybrid_xelement_ecomgiftlist_ECVideoBoxForGift_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Subscribe
    public final void onVideoStatus(C871930Y2i event) {
        Intrinsics.checkNotNullParameter(event, "event");
        int i = event.LIZJ;
        if (i != 3) {
            if (i == 4) {
                LIZIZ("onVideoStatus", MapsKt__MapsKt.hashMapOf(TuplesKt.to("status", 1)));
                this.y = true;
                return;
            }
            return;
        }
        LIZIZ("onVideoStatus", MapsKt__MapsKt.hashMapOf(TuplesKt.to("status", 0)));
        this.y = false;
    }

    @Override // android.view.View
    public final void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        if (z && this.x) {
            this.x = false;
            VideoControl videoControl = this.v;
            if (videoControl != null) {
                VideoControl.LJIIIIZZ(videoControl);
            }
            VideoControl videoControl2 = this.v;
            if (videoControl2 != null) {
                videoControl2.LJ();
            }
            TimonTransmit.android_view_View_postDelayed(this, new Runnable() { // from class: X.1446
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    VideoControl videoControl3;
                    VideoControl videoControl4 = this.a.v;
                    if (videoControl4 != null) {
                        VideoControl.LJIIIIZZ(videoControl4);
                    }
                    ECVideoBoxForGift eCVideoBoxForGift = this.a;
                    if (eCVideoBoxForGift.y && (videoControl3 = eCVideoBoxForGift.v) != null) {
                        videoControl3.LJFF();
                    }
                }
            }, 500L);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ECVideoBoxForGift(Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.e = 166;
        this.f = "fill";
        this.i = "";
        this.k = 1.0f;
        this.f9067m = "";
        this.q = new VideoEventReporter();
        this.s = ResourceLoader.INSTANCE.with("default_bid", "default_bid");
        this.u = true;
        this.z = LazyKt__LazyJVMKt.lazy(AFLambdaS327S0000000_29.get$arr$(231));
        this.A = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new ALambdaS871S0100000_40(this, 76));
        RemoteImageView remoteImageView = new RemoteImageView(context);
        this.D = remoteImageView;
        addView(remoteImageView, -1, -1);
        addOnAttachStateChangeListener(this);
    }

    @Override // com.bytedance.android.ec.host.api.ui.xelement.IECGiftVideoBoxView
    public final void LIZ(final Function0<Unit> function0) {
        boolean zLJI;
        IPlayerManager player;
        this.q.TT();
        if (this.h) {
            VideoControl videoControl = this.v;
            if (videoControl != null) {
                zLJI = videoControl.LIZIZ(0);
            } else {
                return;
            }
        } else {
            VideoControl videoControl2 = this.v;
            if (videoControl2 == null) {
                return;
            } else {
                zLJI = videoControl2.LJI(0);
            }
        }
        if (!zLJI && !this.f9068t) {
            TimonTransmit.android_view_View_postDelayed(this, new Runnable() { // from class: X.1448
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.LIZ(function0);
                }
            }, 100L);
            return;
        }
        if (this.d) {
            VideoControl videoControl3 = this.v;
            if (videoControl3 != null) {
                videoControl3.LJ();
            }
        } else {
            VideoControl videoControl4 = this.v;
            if (videoControl4 != null) {
                float f = this.k;
                IPlayerManager iPlayerManager = videoControl4.LIZIZ;
                if (iPlayerManager != null) {
                    iPlayerManager.LJIIJJI(f, f);
                }
            }
        }
        if (this.e > 0 && (player = getPlayer()) != null) {
            player.LIZIZ(this.e);
        }
        this.u = false;
        if (function0 == null) {
            return;
        }
        function0.invoke();
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        float[] fArr = this.r;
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

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View v) {
        IPlayerManager player;
        Intrinsics.checkNotNullParameter(v, "v");
        this.f9068t = true;
        if (this.e > 0 && (player = getPlayer()) != null) {
            player.stopSamplePlayProgress();
        }
        VideoControl videoControl = this.v;
        if (videoControl != null) {
            videoControl.LJFF();
        }
        VideoControl videoControl2 = this.v;
        if (videoControl2 != null) {
            videoControl2.LIZJ();
        }
        if (!this.n) {
            int i = C0YVD.LIZJ;
            C0LOC.LIZ.LIZIZ(getPlayer());
            RemoteImageView remoteImageView = this.D;
            if (remoteImageView.getTag() != null) {
                remoteImageView.setAlpha(1.0f);
            }
        }
        EventBusWrapper.unregister(this);
        this.q.release();
    }

    @Override // com.bytedance.android.ec.host.api.ui.xelement.IECGiftVideoBoxView
    public void setAweme(String str) {
        UrlModel cover;
        String aid;
        try {
            Aweme aweme = (Aweme) GsonUtil.fromJson(str, Aweme.class);
            if (this.b == null) {
                Aweme aweme2 = this.c;
                String aid2 = null;
                if (aweme2 != null) {
                    aid = aweme2.getAid();
                } else {
                    aid = null;
                }
                if (aweme != null) {
                    aid2 = aweme.getAid();
                }
                if (!Intrinsics.areEqual(aid, aid2)) {
                    this.l = true;
                    this.a = true;
                }
            }
            this.c = aweme;
            this.q.setAweme(aweme);
            Video video = aweme.getVideo();
            if (video != null && (cover = video.getCover()) != null) {
                setPosterUrlModel(cover);
            }
            setObjectFit("contain");
            setMuted(true);
        } catch (JsonSyntaxException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.hy.xe.eco6.ecv11", "seaw", "com/google/gson/JsonSyntaxException", ProfileManager.VERSION);
        }
    }

    @Override // com.bytedance.android.ec.host.api.ui.xelement.IECGiftVideoBoxView
    public final void enterDetail(HashMap<String, Object> params) {
        String str;
        String aid;
        Intrinsics.checkNotNullParameter(params, "params");
        Object obj = params.get("schema");
        if (obj instanceof String) {
            str = (String) obj;
        } else {
            str = null;
        }
        this.n = true;
        int[] iArr = new int[2];
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(this, iArr);
        IDetailFeedListener iDetailFeedListener = new IDetailFeedListener() { // from class: X.1441
            @Override // com.ss.android.ugc.aweme.detail.listener.IDetailFeedListener
            public final void onExit() {
                IDetailFeedListener.DefaultImpls.onExit(this);
            }

            @Override // com.ss.android.ugc.aweme.detail.listener.IDetailFeedListener
            public final void LJLIIL(Aweme aweme) {
                IDetailFeedListener.DefaultImpls.onFeedScroll(this, aweme);
            }

            @Override // com.ss.android.ugc.aweme.detail.listener.IDetailFeedListener
            public final void O1(DetailDataEvent detailDataEvent) {
                IDetailFeedListener.DefaultImpls.onDataChange(this, detailDataEvent);
            }

            @Override // com.ss.android.ugc.aweme.detail.listener.IDetailFeedListener
            public final void LJIIJ(Aweme aweme) {
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                ECVideoBoxForGift eCVideoBoxForGift = this.a;
                eCVideoBoxForGift.x = false;
                VideoControl videoControl = eCVideoBoxForGift.v;
                if (videoControl != null) {
                    VideoControl.LJIIIIZZ(videoControl);
                }
                VideoControl videoControl2 = this.a.v;
                if (videoControl2 != null) {
                    videoControl2.LJ();
                }
                final ECVideoBoxForGift eCVideoBoxForGift2 = this.a;
                TimonTransmit.android_view_View_postDelayed(eCVideoBoxForGift2, new Runnable() { // from class: X.1445
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        VideoControl videoControl3;
                        VideoControl videoControl4 = eCVideoBoxForGift2.v;
                        if (videoControl4 != null) {
                            VideoControl.LJIIIIZZ(videoControl4);
                        }
                        ECVideoBoxForGift eCVideoBoxForGift3 = eCVideoBoxForGift2;
                        if (eCVideoBoxForGift3.y && (videoControl3 = eCVideoBoxForGift3.v) != null) {
                            videoControl3.LJFF();
                        }
                    }
                }, 500L);
            }
        };
        IPlayerManager player = getPlayer();
        if (player != null) {
            VideoViewLocation videoViewLocation = new VideoViewLocation();
            videoViewLocation.x = iArr[0] + ((int) this.E);
            videoViewLocation.y = iArr[1] + ((int) this.F);
            float f = 2;
            videoViewLocation.width = getWidth() - ((int) (this.E * f));
            videoViewLocation.height = getHeight() - ((int) (this.F * f));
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
            Aweme aweme2 = this.c;
            VideoViewLocation.aweme = aweme2;
            this.x = true;
            if (aweme2 != null) {
                DetailFeedRouter.Companion companion = DetailFeedRouter.Companion;
                Context context = getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                DetailFeedRouter detailFeedRouterBuildRoute = companion.buildRoute(context);
                detailFeedRouterBuildRoute.dataExtension(FixedFeedDataExtension.class, CollectionsKt__CollectionsJVMKt.listOf(aweme2));
                detailFeedRouterBuildRoute.listener(iDetailFeedListener, null);
                detailFeedRouterBuildRoute.animConfig(new C202511145q(videoViewLocation, player));
                detailFeedRouterBuildRoute.withUrl(str);
                detailFeedRouterBuildRoute.open();
            }
        }
    }

    @Override // com.bytedance.android.ec.host.api.ui.xelement.IECGiftVideoBoxView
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
            setMuted(true);
            if (objLIZLLL instanceof Uri) {
                if (!Intrinsics.areEqual(this.b, objLIZLLL)) {
                    this.l = true;
                    this.a = true;
                }
                Uri uri = (Uri) objLIZLLL;
                this.b = uri;
                this.o = uri.getBooleanQueryParameter("newLayout", false);
                Uri uri2 = this.b;
                if (uri2 != null) {
                    booleanQueryParameter = uri2.getBooleanQueryParameter("enableOffline", false);
                }
                this.p = booleanQueryParameter;
                Uri uri3 = this.b;
                if (uri3 != null && uri3.isHierarchical() && (queryParameter = uri3.getQueryParameter("play_url")) != null) {
                    if (this.p) {
                        this.s.loadAsync(queryParameter, new TaskConfig(""), new ALambdaS165S1100000_40(queryParameter, this, 0), new ALambdaS165S1100000_40(this, queryParameter, 1));
                    } else {
                        this.f9067m = queryParameter;
                    }
                }
                this.q.LJIILIIL(this.b);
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
                    this.l = true;
                    this.a = true;
                }
            }
            this.c = aweme;
            this.q.setAweme(aweme);
        }
    }

    public final void LIZIZ(String str, Map<String, ? extends Object> map) {
        Function2<? super String, ? super Map<String, ? extends Object>, Unit> function2 = this.w;
        if (function2 != null) {
            function2.invoke(str, map);
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onBuffering(String str, boolean z) {
        if (LJFF(str)) {
            this.q.onBuffering(str, z);
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onDecoderBuffering(String str, boolean z) {
        if (LJFF(str)) {
            this.q.onDecoderBuffering(str, z);
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPlayFailed(String str, MediaError error) {
        Intrinsics.checkNotNullParameter(error, "error");
        if (LJFF(error.sourceId)) {
            this.q.onPlayFailed(error.sourceId, error);
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPlayStop(String str, JSONObject playinfo) {
        Intrinsics.checkNotNullParameter(playinfo, "playinfo");
        if (LJFF(str)) {
            this.q.onPlayStop(str, playinfo);
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onRenderFirstFrame(String str, PlayerFirstFrameEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (LJFF(event.getId())) {
            KeepSurfaceTextureView keepSurfaceTextureView = this.B;
            if (keepSurfaceTextureView != null) {
                keepSurfaceTextureView.setAlpha(1.0f);
            }
            this.D.setAlpha(0.0f);
            KeepSurfaceTextureView keepSurfaceTextureView2 = this.C;
            if (keepSurfaceTextureView2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(this, keepSurfaceTextureView2);
            }
            LIZIZ("onFirstFrame", new HashMap());
            if (this.u) {
                pause();
            } else {
                LIZIZ("onPlay", new HashMap());
            }
            this.q.onRenderFirstFrame(event.getId(), event);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0055  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJ(int r9, int r10, int r11, int r12, com.ss.android.ugc.playerkit.videoview.KeepSurfaceTextureView r13, java.lang.String r14) {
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
            r8.F = r6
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
            r8.E = r5
        L6c:
            r4 = 1065353216(0x3f800000, float:1.0)
            r3 = r7
            goto L39
        L70:
            float r2 = r2 / r7
            r4 = r2
            goto L39
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.commerce.sdk.hybrid.xelement.ecomgiftlist.ECVideoBoxForGift.LJ(int, int, int, int, com.ss.android.ugc.playerkit.videoview.KeepSurfaceTextureView, java.lang.String):void");
    }
}
