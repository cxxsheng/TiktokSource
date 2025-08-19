package com.ss.android.ugc.aweme.components.video.playbox;

import X.AbstractC2349481GrH;
import X.C0LOC;
import X.C0XNL;
import X.C0Y1C;
import X.C0YVD;
import X.C0YZY;
import X.C1024360ced;
import X.C1221040hlr;
import X.C13J7;
import X.C144J;
import X.C167000dl;
import X.C167100dm;
import X.C202461143s;
import X.C202465143w;
import X.InterfaceC20053613Rr;
import X.RunnableC823060WAj;
import X.TextureViewSurfaceTextureListenerC202462143t;
import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.net.Uri;
import android.os.Looper;
import android.view.MotionEvent;
import android.view.View;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.DigestUtils;
import com.bytedance.ies.bullet.kit.resourceloader.ResourceLoader;
import com.bytedance.ies.bullet.kit.resourceloader.ResourceLoaderService;
import com.bytedance.ies.bullet.service.base.resourceloader.config.TaskConfig;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.drawable.ScalingUtils;
import com.facebook.drawee.generic.GenericDraweeHierarchy;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.bullet.api.IBulletService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.flowfeed.utils.p;
import com.ss.android.ugc.aweme.flowfeed.utils.q;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener;
import com.ss.android.ugc.aweme.player.sdk.model.IResolution;
import com.ss.android.ugc.aweme.player.sdk.model.ManualResolution;
import com.ss.android.ugc.aweme.services.IMainService;
import com.ss.android.ugc.aweme.services.MainServiceImpl;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.video.IPlayerManager;
import com.ss.android.ugc.aweme.video.control.VideoControl;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.playerkit.model.BarrageMaskData;
import com.ss.android.ugc.playerkit.model.MediaError;
import com.ss.android.ugc.playerkit.model.PlayerEvent;
import com.ss.android.ugc.playerkit.model.PlayerFirstFrameEvent;
import com.ss.android.ugc.playerkit.videoview.KeepSurfaceTextureView;
import defpackage.v2;
import java.lang.ref.SoftReference;
import java.util.HashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AFLambdaS309S0000000_12;
import kotlin.jvm.internal.AFLambdaS338S0000000_40;
import kotlin.jvm.internal.ALambdaS13S0111000_40;
import kotlin.jvm.internal.ALambdaS165S1100000_40;
import kotlin.jvm.internal.ALambdaS871S0100000_40;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import org.greenrobot.eventbus.Subscribe;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes36.dex */
public final class DeclarativeVideoPlayBox extends AbstractC2349481GrH implements OnUIPlayListener, InterfaceC20053613Rr, ByteXGenericLifecycleObserver {
    public static SoftReference<IPlayerManager> Q;
    public final ResourceLoaderService A;
    public final boolean B;
    public boolean C;
    public boolean D;
    public final RunnableC823060WAj E;
    public boolean F;
    public int G;
    public boolean H;
    public VideoControl I;

    /* renamed from: J, reason: collision with root package name */
    public Function3<? super String, ? super Map<String, ? extends Object>, ? super AbstractC2349481GrH, Unit> f9258J;
    public final Lazy K;
    public final Lazy L;
    public final Lazy M;
    public KeepSurfaceTextureView N;

    /* renamed from: O, reason: collision with root package name */
    public KeepSurfaceTextureView f9259O;
    public final RemoteImageView P;
    public boolean b;
    public Uri c;
    public Aweme d;
    public boolean e;
    public int f;
    public String g;
    public boolean h;
    public boolean i;
    public int j;
    public boolean k;
    public String l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f9260m;
    public boolean n;
    public boolean o;
    public float p;
    public float q;
    public boolean r;
    public String s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f9261t;
    public boolean u;
    public int v;
    public int w;
    public final Lazy x;
    public final VideoEventReporter y;
    public float[] z;

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ OnUIPlayListener getWrapperedListener() {
        return OnUIPlayListener.CC.$default$getWrapperedListener(this);
    }

    @Override // X.InterfaceC20053613Rr
    public final void onAllUrlInvalid(String str, boolean z) {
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
    public final void onBuffering(boolean z) {
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onDecoderBuffering(String str, boolean z, PlayerEvent playerEvent) {
        OnUIPlayListener.CC.$default$onDecoderBuffering(this, str, z, playerEvent);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onDecoderBuffering(boolean z) {
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onFrameAboutToBeRendered(int i, long j, long j2, Map map) {
        OnUIPlayListener.CC.$default$onFrameAboutToBeRendered(this, i, j, j2, map);
    }

    @Override // X.InterfaceC20053613Rr
    public /* bridge */ /* synthetic */ void onLogInfoEvent(long j, long j2, String str) {
        C1024360ced.LIZ(this, j, j2, str);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onManualResolutionChanged(String str, ManualResolution manualResolution, int i) {
        OnUIPlayListener.CC.$default$onManualResolutionChanged(this, str, manualResolution, i);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onMaskInfoCallback(String str, BarrageMaskData barrageMaskData) {
        OnUIPlayListener.CC.$default$onMaskInfoCallback(this, str, barrageMaskData);
    }

    @Override // X.InterfaceC20053613Rr
    public /* bridge */ /* synthetic */ void onMdlInternalEvent(int i, JSONObject jSONObject) {
        C1024360ced.LIZIZ(this, i, jSONObject);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPausePlay(String str) {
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
    public final void onPreparePlay(String str) {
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

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_RESUME) {
            onHostResume(lifecycleOwner);
        } else if (event == Lifecycle.Event.ON_PAUSE) {
            onHostPause(lifecycleOwner);
        } else if (event == Lifecycle.Event.ON_DESTROY) {
            onHostDestroy();
        }
    }

    @Override // X.InterfaceC20053613Rr
    public /* bridge */ /* synthetic */ void onStrategyEvent(String str, int i, int i2, String str2) {
        C1024360ced.LIZJ(this, str, i, i2, str2);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onVideoBitrateChanged(String str, IResolution iResolution, int i) {
        OnUIPlayListener.CC.$default$onVideoBitrateChanged(this, str, iResolution, i);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onVideoSizeChanged(String str, int i, int i2) {
        OnUIPlayListener.CC.$default$onVideoSizeChanged(this, str, i, i2);
    }

    @Override // X.AbstractC2349481GrH
    public final void LIZ() {
        if (this.r) {
            LJIIL();
        }
    }

    @Override // X.AbstractC2349481GrH
    public final void LIZIZ() {
        LJIIJ();
        this.H = true;
    }

    private final IPlayerManager getMPlayer() {
        return (IPlayerManager) this.K.getValue();
    }

    private final String getMReactSessionId() {
        return (String) this.M.getValue();
    }

    private final C202465143w getMVideoPreloadHandler() {
        return (C202465143w) this.x.getValue();
    }

    private final TextureViewSurfaceTextureListenerC202462143t getSurfaceListener() {
        return (TextureViewSurfaceTextureListenerC202462143t) this.L.getValue();
    }

    @Override // X.AbstractC2349481GrH
    public final void LJ() {
        Activity topActivity = ActivityStack.getTopActivity();
        if (topActivity != null) {
            topActivity.finish();
        }
    }

    private final String getMShareId() {
        Aweme aweme = this.d;
        if (aweme != null) {
            return p.LIZ("key_container_dig_mix", aweme.getAid());
        }
        return null;
    }

    public final void LJIIJ() {
        IPlayerManager mPlayer;
        VideoControl videoControl = this.I;
        if (videoControl != null) {
            videoControl.LJFF();
        }
        this.y.LJIIJ();
        if (this.f > 0 && (mPlayer = getMPlayer()) != null) {
            mPlayer.stopSamplePlayProgress();
        }
    }

    @Override // X.AbstractC2349481GrH
    public int getDuration() {
        IPlayerManager iPlayerManager;
        Video video;
        Aweme aweme = this.d;
        if (aweme != null && (video = aweme.getVideo()) != null) {
            return video.getDuration();
        }
        VideoControl videoControl = this.I;
        if (videoControl != null && (iPlayerManager = videoControl.LIZIZ) != null) {
            return (int) iPlayerManager.getDuration();
        }
        return 0;
    }

    @Override // X.AbstractC2349481GrH
    public final void destroy() {
        LifecycleOwner lifecycleOwner;
        Lifecycle lifecycle;
        ContextWrapper contextWrapper;
        if (this.C) {
            if (!this.D) {
                ThreadUtils.LIZ(this.E);
            }
            Context context = getContext();
            Object baseContext = null;
            if ((context instanceof ContextWrapper) && (contextWrapper = (ContextWrapper) context) != null) {
                baseContext = contextWrapper.getBaseContext();
            }
            if ((baseContext instanceof LifecycleOwner) && (lifecycleOwner = (LifecycleOwner) baseContext) != null && (lifecycle = lifecycleOwner.getLifecycle()) != null) {
                lifecycle.removeObserver(this);
            }
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void onHostDestroy() {
        LifecycleOwner lifecycleOwner;
        Lifecycle lifecycle;
        ContextWrapper contextWrapper;
        Context context = getContext();
        Object baseContext = null;
        if ((context instanceof ContextWrapper) && (contextWrapper = (ContextWrapper) context) != null) {
            baseContext = contextWrapper.getBaseContext();
        }
        if ((baseContext instanceof LifecycleOwner) && (lifecycleOwner = (LifecycleOwner) baseContext) != null && (lifecycle = lifecycleOwner.getLifecycle()) != null) {
            lifecycle.removeObserver(this);
        }
    }

    @Override // X.AbstractC2349481GrH
    public final void LIZJ() {
        String queryParameter;
        EventBusWrapper.register(this);
        Aweme aweme = this.d;
        if (this.u) {
            LJIIJ();
            IMainService iMainServiceCreateIMainServicebyMonsterPlugin = MainServiceImpl.createIMainServicebyMonsterPlugin(false);
            if (iMainServiceCreateIMainServicebyMonsterPlugin != null) {
                Context context = getContext();
                String str = this.s;
                iMainServiceCreateIMainServicebyMonsterPlugin.startVideoPlayActivity(context, str, "", this.k, str, DigestUtils.md5Hex(str), "hybrid", "", this.q);
            }
            this.q = 0.0f;
            return;
        }
        Uri uri = this.c;
        if (uri == null || !uri.isHierarchical() || (queryParameter = uri.getQueryParameter("play_url")) == null) {
            return;
        }
        LJIIJ();
        IMainService iMainServiceCreateIMainServicebyMonsterPlugin2 = MainServiceImpl.createIMainServicebyMonsterPlugin(false);
        if (iMainServiceCreateIMainServicebyMonsterPlugin2 != null) {
            iMainServiceCreateIMainServicebyMonsterPlugin2.startVideoPlayActivity(getContext(), queryParameter, "", this.k, queryParameter, DigestUtils.md5Hex(queryParameter), "hybrid", "", this.q);
        }
        this.q = 0.0f;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        String mShareId;
        IPlayerManager mPlayer;
        super.onDetachedFromWindow();
        this.F = true;
        if (this.f > 0 && (mPlayer = getMPlayer()) != null) {
            mPlayer.stopSamplePlayProgress();
        }
        VideoControl videoControl = this.I;
        if (videoControl != null) {
            videoControl.LJFF();
        }
        VideoControl videoControl2 = this.I;
        if (videoControl2 != null) {
            videoControl2.LIZJ();
        }
        if (C167100dm.LIZ && (mShareId = getMShareId()) != null) {
            q.a.LIZ.LJ(mShareId);
        }
        if (C167000dl.LIZ && !this.h) {
            int i = C0YVD.LIZJ;
            C0LOC.LIZ.LIZIZ(getMPlayer());
            RemoteImageView remoteImageView = this.P;
            if (remoteImageView.getTag() != null) {
                remoteImageView.setAlpha(1.0f);
            }
        }
        EventBusWrapper.unregister(this);
        C13J7.LIZ().LJFF(this);
        this.y.release();
    }

    @Override // android.widget.RelativeLayout, android.view.View, android.view.ViewParent
    public final void requestLayout() {
        super.requestLayout();
        if (!this.f9261t && getWidth() > 0 && getHeight() > 0) {
            measure(View.MeasureSpec.makeMeasureSpec(getWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(getHeight(), 1073741824));
            layout(getPaddingLeft() + getLeft(), getPaddingTop() + getTop(), getWidth() + getPaddingLeft() + getLeft(), getHeight() + getPaddingTop() + getTop());
        }
    }

    public final void LJIIL() {
        String str;
        ScalingUtils.ScaleType scaleType;
        IPlayerManager mPlayer;
        if (this.b) {
            if (this.f > 0 && (mPlayer = getMPlayer()) != null) {
                mPlayer.stopSamplePlayProgress();
            }
            VideoControl videoControl = this.I;
            if (videoControl != null) {
                videoControl.LJFF();
            }
            VideoControl videoControl2 = this.I;
            if (videoControl2 != null) {
                videoControl2.LIZJ();
            }
            this.f9259O = this.N;
            KeepSurfaceTextureView keepSurfaceTextureView = new KeepSurfaceTextureView(getContext(), null);
            keepSurfaceTextureView.setAlpha(0.0f);
            this.N = keepSurfaceTextureView;
            addView(keepSurfaceTextureView, -1, -1);
            VideoControl videoControl3 = new VideoControl(this.N, this);
            this.I = videoControl3;
            videoControl3.LIZIZ = getMPlayer();
            this.y.Pv(getMPlayer(), Boolean.FALSE);
            KeepSurfaceTextureView keepSurfaceTextureView2 = this.N;
            if (keepSurfaceTextureView2 != null) {
                keepSurfaceTextureView2.setSurfaceTextureListener(getSurfaceListener());
            }
            VideoControl videoControl4 = this.I;
            if (videoControl4 != null) {
                Uri uri = this.c;
                if (uri != null && uri.isHierarchical()) {
                    videoControl4.LJFF = this.s;
                } else {
                    videoControl4.LJ = this.d;
                }
            }
            requestLayout();
            String str2 = this.l;
            if (!Intrinsics.areEqual(this.P.getTag(), this.l) && (str = this.l) != null && str.length() > 0 && str2 != null) {
                RemoteImageView remoteImageView = this.P;
                remoteImageView.setAlpha(1.0f);
                GenericDraweeHierarchy hierarchy = remoteImageView.getHierarchy();
                String str3 = this.g;
                if (Intrinsics.areEqual(str3, "contain")) {
                    scaleType = ScalingUtils.ScaleType.FIT_CENTER;
                } else if (Intrinsics.areEqual(str3, "cover")) {
                    scaleType = ScalingUtils.ScaleType.CENTER_CROP;
                } else {
                    scaleType = ScalingUtils.ScaleType.FIT_XY;
                }
                hierarchy.setActualImageScaleType(scaleType);
                FrescoHelper.bindImage(remoteImageView, this.l);
                remoteImageView.setTag(this.l);
            }
        } else if (this.e) {
            VideoControl videoControl5 = this.I;
            if (videoControl5 != null) {
                videoControl5.LJ();
            }
        } else {
            VideoControl videoControl6 = this.I;
            if (videoControl6 != null) {
                float f = this.p;
                IPlayerManager iPlayerManager = videoControl6.LIZIZ;
                if (iPlayerManager != null) {
                    iPlayerManager.LJIIJJI(f, f);
                }
            }
        }
        LJFF(new ALambdaS871S0100000_40(this, 98));
        if (this.n) {
            EventBusWrapper.register(this);
        }
        this.r = false;
        this.b = false;
    }

    @Override // X.AbstractC2349481GrH
    public void setAutoPlay(boolean z) {
        this.i = z;
    }

    @Override // X.AbstractC2349481GrH
    public void setDeviceChangeAware(boolean z) {
        this.n = z;
    }

    @Override // X.AbstractC2349481GrH
    public void setLoop(boolean z) {
        this.k = z;
    }

    @Override // X.AbstractC2349481GrH
    public void setPreload(boolean z) {
        this.o = z;
    }

    @Override // X.AbstractC2349481GrH
    public void setRate(int i) {
        this.f = i;
    }

    @Override // X.AbstractC2349481GrH
    public void setSinglePlayer(boolean z) {
        this.h = z;
    }

    @Override // X.AbstractC2349481GrH
    public void setStateChangeReporter(Function3<? super String, ? super Map<String, ? extends Object>, ? super AbstractC2349481GrH, Unit> function3) {
        this.f9258J = function3;
    }

    public final boolean LJII(boolean z) {
        if (z) {
            this.r = true;
        }
        return z;
    }

    @Subscribe
    public final void onEvent(C144J event) {
        Intrinsics.checkNotNullParameter(event, "event");
        throw null;
    }

    @Override // X.AbstractC2349481GrH
    public void setObjectFit(String objectFit) {
        Intrinsics.checkNotNullParameter(objectFit, "objectFit");
        this.g = objectFit;
    }

    @Subscribe
    public final void onEvent(C202461143s event) {
        Intrinsics.checkNotNullParameter(event, "event");
        throw null;
    }

    @Override // X.AbstractC2349481GrH
    public void setInitTime(int i) {
        boolean z;
        if (this.j != i) {
            z = true;
        } else {
            z = false;
        }
        LJII(z);
        this.j = i;
    }

    @Override // X.AbstractC2349481GrH
    public void setLogExtra(HashMap<String, Object> logExtra) {
        Intrinsics.checkNotNullParameter(logExtra, "logExtra");
        this.y.LJIIL(logExtra);
    }

    @Override // X.AbstractC2349481GrH
    public void setMuted(boolean z) {
        boolean z2;
        if (this.e != z) {
            z2 = true;
        } else {
            z2 = false;
        }
        LJII(z2);
        this.e = z;
    }

    @Override // X.AbstractC2349481GrH
    public void setVideoHeight(int i) {
        boolean z;
        if (i != this.w) {
            z = true;
        } else {
            z = false;
        }
        LJII(z);
        this.w = i;
    }

    @Override // X.AbstractC2349481GrH
    public void setVideoWidth(int i) {
        boolean z;
        if (i != this.v) {
            z = true;
        } else {
            z = false;
        }
        LJII(z);
        this.v = i;
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
    public final void onHostPause(LifecycleOwner source) {
        Intrinsics.checkNotNullParameter(source, "source");
        IPlayerManager mPlayer = getMPlayer();
        if (mPlayer != null && mPlayer.isPlaying() && this.f9260m && !this.h) {
            LJIIJ();
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPlayCompletedFirstTime(String str) {
        if (LJIILIIL(str)) {
            LJIIJJI("onFirstCompleted", new HashMap());
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPlayFailed(MediaError error) {
        Intrinsics.checkNotNullParameter(error, "error");
        if (LJIILIIL(error.sourceId)) {
            LJIIJJI("onPlayFailed", new HashMap());
            this.y.onPlayFailed(error.sourceId, error);
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPlayPause(String str) {
        if (LJIILIIL(str)) {
            LJIIJJI("onPause", new HashMap());
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPlayPrepare(String str) {
        if (LJIILIIL(str)) {
            LJIIJJI("onPreparePlay", new HashMap());
            this.y.onPlayPrepare(str);
        }
        C13J7.LIZ().LJJIJLIJ(this);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onRenderReady(PlayerEvent playerEvent) {
        Intrinsics.checkNotNullParameter(playerEvent, "playerEvent");
        if (LJIILIIL(playerEvent.LIZ)) {
            LJIIJJI("onRenderReady", new HashMap());
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onResumePlay(String str) {
        if (LJIILIIL(str)) {
            LJIIJJI("onPlay", new HashMap());
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onRetryOnError(MediaError obj) {
        Intrinsics.checkNotNullParameter(obj, "obj");
        LJIIJJI("onError", MapsKt__MapsKt.hashMapOf(TuplesKt.to("message", obj.toString())));
    }

    @Override // X.AbstractC2349481GrH
    public void setBorderRadius(float[] fArr) {
        if (!Intrinsics.areEqual(this.z, fArr)) {
            this.r = true;
            this.b = true;
        }
        this.z = fArr;
        invalidate();
    }

    @Override // X.AbstractC2349481GrH
    public void setPoster(String poster) {
        Intrinsics.checkNotNullParameter(poster, "poster");
        LJII(!Intrinsics.areEqual(this.l, poster));
        this.l = poster;
    }

    @Override // X.AbstractC2349481GrH
    public void setVolume(float f) {
        boolean z;
        if (this.p == f) {
            z = true;
        } else {
            z = false;
        }
        LJII(!z);
        this.p = f;
    }

    public final boolean LJIILIIL(String str) {
        String queryParameter;
        if (this.u) {
            return Intrinsics.areEqual(str, this.s);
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

    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
    public final void onHostResume(LifecycleOwner source) {
        Intrinsics.checkNotNullParameter(source, "source");
        IPlayerManager mPlayer = getMPlayer();
        if (mPlayer != null && !mPlayer.isPlaying() && this.f9260m && !this.H && !this.h) {
            LJFF(null);
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPlayCompleted(String str) {
        if (LJIILIIL(str)) {
            int i = this.G;
            this.G = i + 1;
            LJIIJJI("onCompleted", MapsKt__MapsKt.hashMapOf(TuplesKt.to("times", Integer.valueOf(i))));
            if (!this.k) {
                LJIIJ();
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPlayProgressChange(float f) {
        long currentPosition;
        this.q = f;
        Pair[] pairArr = new Pair[1];
        IPlayerManager mPlayer = getMPlayer();
        if (mPlayer != null) {
            currentPosition = mPlayer.getCurrentPosition();
        } else {
            currentPosition = 0;
        }
        pairArr[0] = TuplesKt.to("progress", Integer.valueOf((int) currentPosition));
        LJIIJJI("onProgressChange", MapsKt__MapsKt.hashMapOf(pairArr));
    }

    @Override // X.AbstractC2349481GrH, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com7.vi.pla55.dec19", "com_ss_android_ugc_aweme_components_video_playbox_DeclarativeVideoPlayBox_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        float[] fArr = this.z;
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
    public final void onRenderFirstFrame(PlayerFirstFrameEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (LJIILIIL(event.getId())) {
            KeepSurfaceTextureView keepSurfaceTextureView = this.N;
            if (keepSurfaceTextureView != null) {
                keepSurfaceTextureView.setAlpha(1.0f);
            }
            this.P.setAlpha(0.0f);
            KeepSurfaceTextureView keepSurfaceTextureView2 = this.f9259O;
            if (keepSurfaceTextureView2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(this, keepSurfaceTextureView2);
            }
            this.q = 0.0f;
            LJIIJJI("onFirstFrame", new HashMap());
            if (this.H) {
                LIZIZ();
            } else {
                LJIIJJI("onPlay", new HashMap());
            }
            this.y.onRenderFirstFrame(event.getId(), event);
        }
    }

    @Override // X.AbstractC2349481GrH
    public void setAutoLifecycle(boolean z) {
        Thread looperThread;
        LifecycleOwner lifecycleOwner;
        Lifecycle lifecycle;
        ContextWrapper contextWrapper;
        this.f9260m = z;
        if (z && !this.C && this.B) {
            this.C = true;
            Looper looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper();
            Object baseContext = null;
            if (looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper != null) {
                looperThread = ThreadMethodProxy.getLooperThread(looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper);
            } else {
                looperThread = null;
            }
            boolean zAreEqual = Intrinsics.areEqual(looperThread, ThreadMethodProxy.currentThread());
            this.D = zAreEqual;
            if (zAreEqual) {
                Context context = getContext();
                if ((context instanceof ContextWrapper) && (contextWrapper = (ContextWrapper) context) != null) {
                    baseContext = contextWrapper.getBaseContext();
                }
                if ((baseContext instanceof LifecycleOwner) && (lifecycleOwner = (LifecycleOwner) baseContext) != null && (lifecycle = lifecycleOwner.getLifecycle()) != null) {
                    lifecycle.addObserver(this);
                    return;
                }
                return;
            }
            ThreadUtils.runOnUiThread(this.E);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v12, types: [X.0WAj] */
    public DeclarativeVideoPlayBox(final Context context) {
        boolean zHitJsbMemoryOptimization;
        LifecycleOwner lifecycleOwner;
        Lifecycle lifecycle;
        ContextWrapper contextWrapper;
        IBulletService iBulletService;
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        Object baseContext = null;
        this.f = 166;
        this.g = "fill";
        this.l = "";
        this.p = 1.0f;
        this.s = "";
        this.x = LazyKt__LazyJVMKt.lazy(AFLambdaS338S0000000_40.get$arr$(245));
        this.y = new VideoEventReporter();
        this.A = ResourceLoader.INSTANCE.with("default_bid", "default_bid");
        ServiceManager serviceManager = ServiceManager.get();
        if (serviceManager != null && (iBulletService = (IBulletService) serviceManager.getService(IBulletService.class)) != null) {
            zHitJsbMemoryOptimization = iBulletService.hitJsbMemoryOptimization();
        } else {
            zHitJsbMemoryOptimization = true;
        }
        this.B = zHitJsbMemoryOptimization;
        this.D = true;
        this.E = new Runnable() { // from class: X.0WAj
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                LifecycleOwner lifecycleOwner2;
                Lifecycle lifecycle2;
                ContextWrapper contextWrapper2;
                Context context2 = context;
                Object baseContext2 = null;
                if ((context2 instanceof ContextWrapper) && (contextWrapper2 = (ContextWrapper) context2) != null) {
                    baseContext2 = contextWrapper2.getBaseContext();
                }
                if ((baseContext2 instanceof LifecycleOwner) && (lifecycleOwner2 = (LifecycleOwner) baseContext2) != null && (lifecycle2 = lifecycleOwner2.getLifecycle()) != null) {
                    lifecycle2.addObserver(this);
                }
            }
        };
        this.G = 1;
        this.H = true;
        this.K = LazyKt__LazyJVMKt.lazy(new Function0<IPlayerManager>() { // from class: com.ss.android.ugc.aweme.components.video.playbox.DeclarativeVideoPlayBox$mPlayer$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ IPlayerManager invoke() {
                if (this.this$0.h) {
                    SoftReference<IPlayerManager> softReference = DeclarativeVideoPlayBox.Q;
                    if (softReference == null || softReference.get() == null) {
                        int i = C0YVD.LIZJ;
                        DeclarativeVideoPlayBox.Q = new SoftReference<>(C0LOC.LIZ.LIZ());
                    }
                    SoftReference<IPlayerManager> softReference2 = DeclarativeVideoPlayBox.Q;
                    if (softReference2 == null) {
                        return null;
                    }
                    return softReference2.get();
                }
                int i2 = C0YVD.LIZJ;
                return C0LOC.LIZ.LIZ();
            }
        });
        this.L = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new ALambdaS871S0100000_40(this, 99));
        this.M = LazyKt__LazyJVMKt.lazy(AFLambdaS309S0000000_12.get$arr$(100));
        RemoteImageView remoteImageView = new RemoteImageView(context);
        this.P = remoteImageView;
        addView(remoteImageView, -1, -1);
        if (!zHitJsbMemoryOptimization) {
            if ((context instanceof ContextWrapper) && (contextWrapper = (ContextWrapper) context) != null) {
                baseContext = contextWrapper.getBaseContext();
            }
            if ((baseContext instanceof LifecycleOwner) && (lifecycleOwner = (LifecycleOwner) baseContext) != null && (lifecycle = lifecycleOwner.getLifecycle()) != null) {
                lifecycle.addObserver(this);
            }
        }
    }

    @Override // X.AbstractC2349481GrH
    public final void LJFF(final Function0<Unit> function0) {
        boolean zLJI;
        String mShareId;
        IPlayerManager mPlayer;
        this.y.TT();
        if (this.k) {
            VideoControl videoControl = this.I;
            if (videoControl != null) {
                zLJI = videoControl.LIZIZ(this.j);
            } else {
                return;
            }
        } else {
            VideoControl videoControl2 = this.I;
            if (videoControl2 == null) {
                return;
            } else {
                zLJI = videoControl2.LJI(this.j);
            }
        }
        if (!zLJI && !this.F) {
            TimonTransmit.android_view_View_postDelayed(this, new Runnable() { // from class: X.143u
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.LJFF(function0);
                }
            }, 100L);
            return;
        }
        this.j = 0;
        if (this.e) {
            VideoControl videoControl3 = this.I;
            if (videoControl3 != null) {
                videoControl3.LJ();
            }
        } else {
            VideoControl videoControl4 = this.I;
            if (videoControl4 != null) {
                float f = this.p;
                IPlayerManager iPlayerManager = videoControl4.LIZIZ;
                if (iPlayerManager != null) {
                    iPlayerManager.LJIIJJI(f, f);
                }
            }
        }
        if (this.f > 0 && (mPlayer = getMPlayer()) != null) {
            mPlayer.LIZIZ(this.f);
        }
        this.H = false;
        if (C167100dm.LIZ && (mShareId = getMShareId()) != null) {
            Aweme aweme = this.d;
            Intrinsics.checkNotNull(aweme);
            p pVar = new p(aweme, new C0Y1C(1), mShareId);
            pVar.LJI = getMPlayer();
            q.a.LIZ.LIZLLL(pVar, mShareId);
        }
        if (function0 == null) {
            return;
        }
        function0.invoke();
    }

    @Override // X.AbstractC2349481GrH
    public void setSrc(String src) {
        Object objCreateFailure;
        String queryParameter;
        Intrinsics.checkNotNullParameter(src, "src");
        String aid = null;
        boolean booleanQueryParameter = false;
        try {
            if (StringsKt__StringsJVMKt.startsWith$default(src, "video://", false, 2, null)) {
                objCreateFailure = Uri.parse(src);
            } else {
                objCreateFailure = new C1221040hlr(Aweme.class).LIZ(src);
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com7.vi.pla55.dec19", "paaw", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
            if (Result.m1872isFailureimpl(objCreateFailure)) {
                return;
            }
        }
        if (objCreateFailure == null) {
            return;
        }
        if (objCreateFailure instanceof Uri) {
            if (!Intrinsics.areEqual(this.c, objCreateFailure)) {
                this.r = true;
                this.b = true;
            }
            Uri uri = (Uri) objCreateFailure;
            this.c = uri;
            this.f9261t = uri.getBooleanQueryParameter("newLayout", false);
            Uri uri2 = this.c;
            if (uri2 != null) {
                booleanQueryParameter = uri2.getBooleanQueryParameter("enableOffline", false);
            }
            this.u = booleanQueryParameter;
            Uri uri3 = this.c;
            if (uri3 != null && uri3.isHierarchical() && (queryParameter = uri3.getQueryParameter("play_url")) != null) {
                if (this.u) {
                    ResourceLoaderService resourceLoaderService = this.A;
                    if (resourceLoaderService != null) {
                        resourceLoaderService.loadAsync(queryParameter, new TaskConfig(""), new ALambdaS165S1100000_40(queryParameter, this, 10), new ALambdaS165S1100000_40(this, queryParameter, 11));
                    }
                } else {
                    this.s = queryParameter;
                }
            }
            this.y.LJIILIIL(this.c);
            return;
        }
        if (!(objCreateFailure instanceof Aweme)) {
            return;
        }
        if (this.c == null) {
            Aweme aweme = this.d;
            if (aweme != null) {
                aid = aweme.getAid();
            }
            if (!Intrinsics.areEqual(aid, ((Aweme) objCreateFailure).getAid())) {
                this.r = true;
                this.b = true;
            }
        }
        Aweme aweme2 = (Aweme) objCreateFailure;
        this.d = aweme2;
        this.y.setAweme(aweme2);
    }

    @Override // X.AbstractC2349481GrH
    public final void LJI(int i, boolean z) {
        this.j = i;
        LJFF(new ALambdaS13S0111000_40(this, z, i, 4));
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onDecoderBuffering(String str, boolean z) {
        if (LJIILIIL(str)) {
            this.y.onDecoderBuffering(str, z);
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onCompleteLoaded(String str, boolean z) {
        Aweme aweme;
        if (z && this.o) {
            synchronized (C0YZY.LIZ) {
                aweme = C0YZY.LIZIZ;
            }
            if (this.d == null || aweme != null) {
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPlayStop(String str, JSONObject playinfo) {
        Intrinsics.checkNotNullParameter(playinfo, "playinfo");
        if (LJIILIIL(str)) {
            this.y.onPlayStop(str, playinfo);
        }
    }

    public final void LJIIJJI(String str, Map<String, ? extends Object> map) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DeclarativeVideoPlayBox- ");
        sb.append(str);
        sb.append(" , data:");
        sb.append(map);
        System.out.println((Object) StringBuilderCache.release(sb));
        Function3<? super String, ? super Map<String, ? extends Object>, ? super AbstractC2349481GrH, Unit> function3 = this.f9258J;
        if (function3 != null) {
            function3.invoke(str, map, this);
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onBuffering(String str, boolean z) {
        if (LJIILIIL(str)) {
            LJIIJJI("onBuffering", MapsKt__MapsKt.hashMapOf(TuplesKt.to("buffer", Integer.valueOf(z ? 1 : 0))));
            this.y.onBuffering(str, z);
        }
    }

    @Override // X.InterfaceC20053613Rr
    public final void onDownloadProgress(String str, long j, long j2) {
        Aweme aweme;
        if (this.o) {
            synchronized (C0YZY.LIZ) {
                aweme = C0YZY.LIZIZ;
            }
            if (this.d == null || aweme != null) {
            }
        }
    }
}
