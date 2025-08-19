package com.ss.android.ugc.aweme.commerce.sdk.hybrid.xelement.ecomvideo;

import X.C015P;
import X.C0O2J;
import X.C0XNL;
import X.C13T1;
import X.C144L;
import X.C202461143s;
import X.C214300lO;
import X.C592460N5l;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.net.Uri;
import android.view.MotionEvent;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.hybrid.ui.IHybridVideoBoxView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.shopping.api.video.AVScene;
import com.bytedance.android.shopping.api.video.CopyBitmapFromSurfaceListener;
import com.bytedance.android.shopping.api.video.ECPlayerOptions;
import com.bytedance.android.shopping.api.video.IECVideoView;
import com.bytedance.android.shopping.api.video.ScaleType;
import com.bytedance.android.shopping.api.video.SimPlayerStrategyConfig;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.bullet.kit.resourceloader.ResourceLoader;
import com.bytedance.ies.bullet.kit.resourceloader.ResourceLoaderService;
import com.bytedance.ies.bullet.service.base.resourceloader.config.TaskConfig;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.drawable.ScalingUtils;
import com.facebook.drawee.generic.GenericDraweeHierarchy;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.commerce.sdk.hybrid.xelement.ecomvideo.animation.MallHomePageDetailFeedAnimExtension;
import com.ss.android.ugc.aweme.commerce.sdk.hybrid.xelement.ecomvideo.animation.MallHomePageDetailFeedAnimExtensionV2;
import com.ss.android.ugc.aweme.detail.arch.DetailFeedRouter;
import com.ss.android.ugc.aweme.detail.extensions.anim.DetailFeedAnimExtension;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener;
import com.ss.android.ugc.aweme.player.sdk.model.IResolution;
import com.ss.android.ugc.aweme.player.sdk.model.ManualResolution;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.video.IPlayerManager;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.playerkit.model.BarrageMaskData;
import com.ss.android.ugc.playerkit.model.MediaError;
import com.ss.android.ugc.playerkit.model.PlayerEvent;
import com.ss.android.ugc.playerkit.model.PlayerFirstFrameEvent;
import com.vivo.push.BuildConfig;
import defpackage.v2;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS165S1100000_40;
import kotlin.jvm.internal.ALambdaS871S0100000_40;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import org.greenrobot.eventbus.Subscribe;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes36.dex */
public final class SimVideoBoxForNative extends IHybridVideoBoxView implements OnUIPlayListener, View.OnAttachStateChangeListener {
    public final RemoteImageView A;
    public boolean b;
    public Uri c;
    public Aweme d;
    public boolean e;
    public String f;
    public boolean g;
    public int h;
    public boolean i;
    public String j;
    public boolean k;
    public float l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f9081m;
    public String n;
    public boolean o;
    public boolean p;
    public boolean q;
    public int r;
    public int s;

    /* renamed from: t, reason: collision with root package name */
    public float[] f9082t;
    public final ResourceLoaderService u;
    public boolean v;
    public int w;
    public boolean x;
    public Function2<? super String, ? super Map<String, ? extends Object>, Unit> y;
    public C144L z;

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
    public final void onDecoderBuffering(String str, boolean z) {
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
    public final void onPlayStop(String str, JSONObject playinfo) {
        Intrinsics.checkNotNullParameter(playinfo, "playinfo");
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
    public void setLogExtra(HashMap<String, Object> logExtra) {
        Intrinsics.checkNotNullParameter(logExtra, "logExtra");
    }

    @Override // com.bytedance.android.ec.hybrid.ui.IHybridVideoBoxView
    public void setRate(int i) {
    }

    @Override // com.bytedance.android.ec.hybrid.ui.IHybridVideoBoxView
    public final void LIZ() {
        onViewDetachedFromWindow(this);
    }

    @Override // com.bytedance.android.ec.hybrid.ui.IHybridVideoBoxView
    public final boolean LJ() {
        C144L c144l = this.z;
        if (c144l == null || !c144l.isPlaying()) {
            return false;
        }
        return true;
    }

    @Override // com.bytedance.android.ec.hybrid.ui.IHybridVideoBoxView
    public final void LJI() {
        C144L c144l = this.z;
        if (c144l != null) {
            c144l.pause();
        }
        this.x = true;
    }

    @Override // com.bytedance.android.ec.hybrid.ui.IHybridVideoBoxView
    public int getDuration() {
        Video video;
        Aweme aweme = this.d;
        if (aweme != null && (video = aweme.getVideo()) != null) {
            return video.getDuration();
        }
        C144L c144l = this.z;
        if (c144l != null) {
            return (int) c144l.getDuration();
        }
        return 0;
    }

    @Override // android.widget.RelativeLayout, android.view.View, android.view.ViewParent
    public final void requestLayout() {
        super.requestLayout();
        if (!this.p && getWidth() > 0 && getHeight() > 0) {
            measure(View.MeasureSpec.makeMeasureSpec(getWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(getHeight(), 1073741824));
            layout(getPaddingLeft() + getLeft(), getPaddingTop() + getTop(), getWidth() + getPaddingLeft() + getLeft(), getHeight() + getPaddingTop() + getTop());
        }
    }

    @Override // com.bytedance.android.ec.hybrid.ui.IHybridVideoBoxView
    public void setAutoPlay(boolean z) {
        this.g = z;
    }

    @Override // com.bytedance.android.ec.hybrid.ui.IHybridVideoBoxView
    public void setDeviceChangeAware(boolean z) {
        this.k = z;
    }

    @Override // com.bytedance.android.ec.hybrid.ui.IHybridVideoBoxView
    public void setLoop(boolean z) {
        this.i = z;
    }

    @Override // com.bytedance.android.ec.hybrid.ui.IHybridVideoBoxView
    public void setStateChangeReporter(Function2<? super String, ? super Map<String, ? extends Object>, Unit> function2) {
        this.y = function2;
    }

    @Override // com.bytedance.android.ec.hybrid.ui.IHybridVideoBoxView
    public final void LJFF(boolean z) {
        if (this.f9081m) {
            LJIIL(z);
        }
    }

    public final boolean LJIIJ(boolean z) {
        if (z) {
            this.f9081m = true;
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
        this.f = objectFit;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View v) {
        Intrinsics.checkNotNullParameter(v, "v");
        this.o = false;
    }

    @Override // com.bytedance.android.ec.hybrid.ui.IHybridVideoBoxView
    public void setInitTime(int i) {
        boolean z;
        if (this.h != i) {
            z = true;
        } else {
            z = false;
        }
        LJIIJ(z);
        this.h = i;
    }

    @Override // com.bytedance.android.ec.hybrid.ui.IHybridVideoBoxView
    public void setMuted(boolean z) {
        boolean z2;
        if (this.e != z) {
            z2 = true;
        } else {
            z2 = false;
        }
        LJIIJ(z2);
        this.e = z;
    }

    @Override // com.bytedance.android.ec.hybrid.ui.IHybridVideoBoxView
    public void setVideoHeight(int i) {
        boolean z;
        if (i != this.s) {
            z = true;
        } else {
            z = false;
        }
        LJIIJ(z);
        this.s = i;
    }

    @Override // com.bytedance.android.ec.hybrid.ui.IHybridVideoBoxView
    public void setVideoWidth(int i) {
        boolean z;
        if (i != this.r) {
            z = true;
        } else {
            z = false;
        }
        LJIIJ(z);
        this.r = i;
    }

    @Override // com.bytedance.android.ec.hybrid.ui.IHybridVideoBoxView
    public final void LIZJ(final Function1<? super Bitmap, Unit> cb) {
        Intrinsics.checkNotNullParameter(cb, "cb");
        C144L c144l = this.z;
        if (c144l != null) {
            c144l.getBitmap(new CopyBitmapFromSurfaceListener() { // from class: X.0ODI
                @Override // com.bytedance.android.shopping.api.video.CopyBitmapFromSurfaceListener
                public final void onFinish(Bitmap bitmap) {
                    cb.invoke(bitmap);
                }
            });
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPlayCompletedFirstTime(String str) {
        if (LJIILJJIL(str)) {
            LJIIJJI("onFirstCompleted", new HashMap());
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPlayPause(String str) {
        if (LJIILJJIL(str)) {
            LJIIJJI("onPause", new HashMap());
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPlayPrepare(String str) {
        if (LJIILJJIL(str)) {
            LJIIJJI("onPreparePlay", new HashMap());
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    @Deprecated(message = "Deprecated in Java")
    public final void onRenderReady(PlayerEvent playerEvent) {
        Intrinsics.checkNotNullParameter(playerEvent, "playerEvent");
        if (LJIILJJIL(playerEvent.LIZ)) {
            LJIIJJI("onRenderReady", new HashMap());
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onResumePlay(String str) {
        if (LJIILJJIL(str)) {
            LJIIJJI("onPlay", new HashMap());
        }
    }

    @Override // com.bytedance.android.ec.hybrid.ui.IHybridVideoBoxView
    public void setBorderRadius(float[] fArr) {
        if (!Arrays.equals(this.f9082t, fArr)) {
            this.f9081m = true;
            this.b = true;
        }
        this.f9082t = fArr;
        invalidate();
    }

    @Override // com.bytedance.android.ec.hybrid.ui.IHybridVideoBoxView
    public void setPoster(String poster) {
        Intrinsics.checkNotNullParameter(poster, "poster");
        LJIIJ(!Intrinsics.areEqual(this.j, poster));
        this.j = poster;
    }

    @Override // com.bytedance.android.ec.hybrid.ui.IHybridVideoBoxView
    public void setVolume(float f) {
        boolean z;
        if (this.l == f) {
            z = true;
        } else {
            z = false;
        }
        LJIIJ(!z);
        this.l = f;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SimVideoBoxForNative(Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.f = "fill";
        this.j = "";
        this.l = 1.0f;
        this.n = "";
        this.u = ResourceLoader.INSTANCE.with("default_bid", "default_bid");
        this.w = 1;
        this.x = true;
        RemoteImageView remoteImageView = new RemoteImageView(context);
        this.A = remoteImageView;
        addView(remoteImageView, -1, -1);
        addOnAttachStateChangeListener(this);
    }

    public final boolean LJIILJJIL(String str) {
        String queryParameter;
        if (this.q) {
            return Intrinsics.areEqual(str, this.n);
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
    public final void onPlayCompleted(String str) {
        C144L c144l;
        if (LJIILJJIL(str)) {
            int i = this.w;
            this.w = i + 1;
            LJIIJJI("onCompleted", MapsKt__MapsKt.hashMapOf(TuplesKt.to("times", Integer.valueOf(i))));
            if (!this.i && (c144l = this.z) != null) {
                c144l.pause();
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    @Deprecated(message = "Deprecated in Java")
    public final void onPlayProgressChange(float f) {
        long curPosition;
        Pair[] pairArr = new Pair[1];
        C144L c144l = this.z;
        if (c144l != null) {
            curPosition = c144l.getCurPosition();
        } else {
            curPosition = 0;
        }
        pairArr[0] = TuplesKt.to("progress", Integer.valueOf((int) curPosition));
        LJIIJJI("onProgressChange", MapsKt__MapsKt.hashMapOf(pairArr));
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.hy.xe.eco40.SimVideoBoxForNative", "com_ss_android_ugc_aweme_commerce_sdk_hybrid_xelement_ecomvideo_SimVideoBoxForNative_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View v) {
        Intrinsics.checkNotNullParameter(v, "v");
        this.v = true;
        if (!this.o) {
            C144L c144l = this.z;
            if (c144l != null) {
                c144l.pause();
            }
            C144L c144l2 = this.z;
            if (c144l2 != null) {
                c144l2.stop();
            }
        }
        if (!this.o) {
            C144L c144l3 = this.z;
            if (c144l3 != null) {
                c144l3.LIZJ(this);
            }
            C144L c144l4 = this.z;
            if (c144l4 != null) {
                c144l4.release();
            }
            RemoteImageView remoteImageView = this.A;
            if (remoteImageView.getTag() != null) {
                remoteImageView.setAlpha(1.0f);
            }
        }
        EventBusWrapper.unregister(this);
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
                this.f9081m = true;
                this.b = true;
            }
        }
        this.d = awemeLIZJ;
    }

    @Override // com.bytedance.android.ec.hybrid.ui.IHybridVideoBoxView
    public final void LJII(final Function0<Unit> function0) {
        ECPlayerOptions eCPlayerOptions = new ECPlayerOptions(this.e, this.i, this.h, 0, 0, false, false, false, null, BuildConfig.VERSION_CODE, null);
        C144L c144l = this.z;
        if (c144l != null) {
            c144l.mergeVideoPlayOptions(eCPlayerOptions);
        }
        C144L c144l2 = this.z;
        if ((c144l2 == null || !c144l2.play()) && !this.v) {
            TimonTransmit.android_view_View_postDelayed(this, new Runnable() { // from class: X.0NG2
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.LJII(function0);
                }
            }, 100L);
            return;
        }
        this.h = 0;
        if (this.e) {
            C144L c144l3 = this.z;
            if (c144l3 != null) {
                c144l3.mute(true);
            }
        } else {
            C144L c144l4 = this.z;
            if (c144l4 != null) {
                float f = this.l;
                c144l4.LJIIJJI(f, f);
            }
        }
        this.x = false;
        if (function0 == null) {
            return;
        }
        function0.invoke();
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        float[] fArr = this.f9082t;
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

    @Override // com.bytedance.android.ec.hybrid.ui.IHybridVideoBoxView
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
                if (!Intrinsics.areEqual(this.c, objLIZLLL)) {
                    this.f9081m = true;
                    this.b = true;
                }
                Uri uri = (Uri) objLIZLLL;
                this.c = uri;
                this.p = uri.getBooleanQueryParameter("newLayout", false);
                Uri uri2 = this.c;
                if (uri2 != null) {
                    booleanQueryParameter = uri2.getBooleanQueryParameter("enableOffline", false);
                }
                this.q = booleanQueryParameter;
                Uri uri3 = this.c;
                if (uri3 != null && uri3.isHierarchical() && (queryParameter = uri3.getQueryParameter("play_url")) != null) {
                    if (this.q) {
                        this.u.loadAsync(queryParameter, new TaskConfig(""), new ALambdaS165S1100000_40(queryParameter, this, 8), new ALambdaS165S1100000_40(this, queryParameter, 9));
                        return;
                    } else {
                        this.n = queryParameter;
                        return;
                    }
                }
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
                    this.f9081m = true;
                    this.b = true;
                }
            }
            this.d = aweme;
        }
    }

    public final void LJIIL(boolean z) {
        ScalingUtils.ScaleType scaleType;
        C144L c144l;
        AVScene aVScene;
        Aweme aweme;
        boolean z2;
        Video video;
        Video video2;
        if (this.b) {
            if (!this.o) {
                C144L c144l2 = this.z;
                if (c144l2 != null) {
                    c144l2.pause();
                }
                C144L c144l3 = this.z;
                if (c144l3 != null) {
                    c144l3.stop();
                }
            }
            if (this.z == null) {
                if (C015P.LIZ()) {
                    aVScene = AVScene.MALL_HEVC;
                } else {
                    aVScene = AVScene.MALL;
                }
                Aweme aweme2 = this.d;
                if ((aweme2 != null && (video2 = aweme2.getVideo()) != null && video2.getWidth() == 0) || ((aweme = this.d) != null && (video = aweme.getVideo()) != null && video.getHeight() == 0)) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                SimPlayerStrategyConfig simPlayerStrategyConfig = new SimPlayerStrategyConfig(aVScene, true, true, 0, false, null, false, z2, 120, null);
                Context context = getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                C144L c144l4 = new C144L(context, simPlayerStrategyConfig);
                addView(c144l4, -1, -1);
                this.z = c144l4;
                c144l4.setPlayListener(this);
            }
            Aweme aweme3 = this.d;
            if (aweme3 != null) {
                C144L c144l5 = this.z;
                if (c144l5 != null) {
                    c144l5.LIZLLL(aweme3);
                }
                String str = this.f;
                if (Intrinsics.areEqual(str, "contain")) {
                    C144L c144l6 = this.z;
                    if (c144l6 != null) {
                        IECVideoView.DefaultImpls.setScaleType$default(c144l6, ScaleType.FIT_CENTER, null, 2, null);
                    }
                } else if (Intrinsics.areEqual(str, "cover") && (c144l = this.z) != null) {
                    IECVideoView.DefaultImpls.setScaleType$default(c144l, ScaleType.CENTER_CROP, null, 2, null);
                }
            }
            requestLayout();
            String str2 = this.j;
            if (!Intrinsics.areEqual(this.A.getTag(), this.j) && this.j.length() > 0 && str2 != null) {
                RemoteImageView remoteImageView = this.A;
                remoteImageView.setAlpha(1.0f);
                GenericDraweeHierarchy hierarchy = remoteImageView.getHierarchy();
                String str3 = this.f;
                if (Intrinsics.areEqual(str3, "contain")) {
                    scaleType = ScalingUtils.ScaleType.FIT_CENTER;
                } else if (Intrinsics.areEqual(str3, "cover")) {
                    scaleType = ScalingUtils.ScaleType.CENTER_CROP;
                } else {
                    scaleType = ScalingUtils.ScaleType.FIT_XY;
                }
                hierarchy.setActualImageScaleType(scaleType);
                FrescoHelper.bindImage(remoteImageView, this.j);
                remoteImageView.setTag(this.j);
            }
        } else if (this.e) {
            C144L c144l7 = this.z;
            if (c144l7 != null) {
                c144l7.mute(true);
            }
        } else {
            C144L c144l8 = this.z;
            if (c144l8 != null) {
                float f = this.l;
                c144l8.LJIIJJI(f, f);
            }
        }
        if (z) {
            LJII(new ALambdaS871S0100000_40(this, 82));
        }
        if (this.k) {
            EventBusWrapper.register(this);
        }
        this.f9081m = false;
        this.b = false;
    }

    public final void LJIIJJI(String str, Map<String, ? extends Object> map) {
        Function2<? super String, ? super Map<String, ? extends Object>, Unit> function2 = this.y;
        if (function2 != null) {
            function2.invoke(str, map);
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onBuffering(String str, boolean z) {
        if (LJIILJJIL(str)) {
            LJIIJJI("onBuffering", MapsKt__MapsKt.hashMapOf(TuplesKt.to("buffer", Integer.valueOf(z ? 1 : 0))));
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onCompleteLoaded(String str, boolean z) {
        if (LJIILJJIL(str)) {
            LJIIJJI("onCompleteLoaded", new HashMap());
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPlayFailed(String str, MediaError error) {
        Intrinsics.checkNotNullParameter(error, "error");
        if (LJIILJJIL(error.sourceId)) {
            LJIIJJI("onPlayFailed", new HashMap());
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onRetryOnError(String str, MediaError obj) {
        Intrinsics.checkNotNullParameter(obj, "obj");
        LJIIJJI("onError", MapsKt__MapsKt.hashMapOf(TuplesKt.to("message", obj.toString())));
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onRenderFirstFrame(String str, PlayerFirstFrameEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (LJIILJJIL(event.getId())) {
            C144L c144l = this.z;
            if (c144l != null) {
                c144l.setAlpha(1.0f);
            }
            this.A.setAlpha(0.0f);
            LJIIJJI("onFirstFrame", new HashMap());
            if (this.x) {
                LJI();
            } else {
                LJIIJJI("onPlay", new HashMap());
            }
        }
    }

    @Override // com.bytedance.android.ec.hybrid.ui.IHybridVideoBoxView
    public final void LIZIZ(View view, HashMap params) {
        String strLIZIZ;
        Class<? extends DetailFeedAnimExtension<? extends FeedParam>> cls;
        Intrinsics.checkNotNullParameter(params, "params");
        Object obj = params.get("schema");
        if ((obj instanceof String) && (strLIZIZ = (String) obj) != null) {
            this.o = true;
            C592460N5l.LIZ.getClass();
            if (C592460N5l.LIZ().LJII()) {
                Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("enter_detail_continue_video_play", ProfileManager.VERSION), TuplesKt.to("transition_video_container_gone_delay", Integer.valueOf(C214300lO.LIZ)));
                C13T1.LIZ.getClass();
                strLIZIZ = C13T1.LIZIZ(strLIZIZ, mapMutableMapOf);
            }
            if (view != null) {
                Rect rect = new Rect();
                if (view.getGlobalVisibleRect(rect)) {
                    LJIILIIL(rect.left, rect.top, rect.width(), rect.height(), this.d, 500L, 343L, Float.valueOf(2.366f), Float.valueOf(2.0f));
                }
                cls = MallHomePageDetailFeedAnimExtensionV2.class;
            } else {
                int[] iArr = new int[2];
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(this, iArr);
                LJIILIIL(iArr[0], iArr[1], getWidth(), getHeight(), this.d, 200L, null, null, null);
                cls = MallHomePageDetailFeedAnimExtension.class;
            }
            C144L c144l = this.z;
            if (c144l != null) {
                if (ABManager.getInstance().getBooleanValue(true, "mall_video_card_audio_focus_rob", 31744, false)) {
                    c144l.LJIILIIL();
                }
                IPlayerManager playerManager = c144l.getPlayerManager();
                if (playerManager != null) {
                    DetailFeedRouter.Companion companion = DetailFeedRouter.Companion;
                    Context context = getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    DetailFeedRouter detailFeedRouterBuildRoute = companion.buildRoute(context);
                    detailFeedRouterBuildRoute.continuePlay(playerManager, -1L);
                    detailFeedRouterBuildRoute.animExtension(cls);
                    if (SettingsManager.getInstance().getBooleanValue("ec_mall_video_card_quit_report_play_time", true)) {
                        detailFeedRouterBuildRoute.withParam("report_play_time_in_detail", true);
                    }
                    detailFeedRouterBuildRoute.withUrl(strLIZIZ);
                    detailFeedRouterBuildRoute.open();
                }
            }
        }
    }

    public static void LJIILIIL(int i, int i2, int i3, int i4, Aweme aweme, long j, Long l, Float f, Float f2) {
        C0O2J c0o2j = C0O2J.LIZ;
        Integer numValueOf = Integer.valueOf(i);
        c0o2j.getClass();
        C0O2J.LIZJ = numValueOf;
        C0O2J.LIZLLL = Integer.valueOf(i2);
        C0O2J.LJ = Integer.valueOf(i3);
        C0O2J.LJFF = Integer.valueOf(i4);
        C0O2J.LIZIZ = aweme;
        C0O2J.LJI = j;
        C0O2J.LJII = l;
        if (f != null) {
            C0O2J.LJIIIIZZ = f.floatValue();
        }
        C0O2J.LJIIIZ = f2;
    }
}
