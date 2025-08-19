package com.ss.android.ugc.aweme.commerce.sdk.hybrid.xelement.ecomvideo;

import X.C015P;
import X.C0XNL;
import X.C13T1;
import X.C144L;
import X.C202461143s;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.net.Uri;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import com.bytedance.android.ec.host.api.ui.xelement.IECVideoBoxView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.shopping.api.video.AVScene;
import com.bytedance.android.shopping.api.video.ECPlayItem;
import com.bytedance.android.shopping.api.video.ECVideoModel;
import com.bytedance.android.shopping.api.video.ECVideoModelBuilder;
import com.bytedance.android.shopping.api.video.IECVideoView;
import com.bytedance.android.shopping.api.video.PlayItemBuilder;
import com.bytedance.android.shopping.api.video.ScaleType;
import com.bytedance.android.shopping.api.video.SimPlayerStrategyConfig;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.kit.resourceloader.ResourceLoader;
import com.bytedance.ies.bullet.kit.resourceloader.ResourceLoaderService;
import com.bytedance.ies.bullet.kit.resourceloader.loader.LoaderUtil;
import com.bytedance.ies.bullet.service.base.resourceloader.config.TaskConfig;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.drawable.ScalingUtils;
import com.facebook.drawee.generic.GenericDraweeHierarchy;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener;
import com.ss.android.ugc.aweme.player.sdk.model.IResolution;
import com.ss.android.ugc.aweme.player.sdk.model.ManualResolution;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.playerkit.model.BarrageMaskData;
import com.ss.android.ugc.playerkit.model.MediaError;
import com.ss.android.ugc.playerkit.model.PlayerEvent;
import com.ss.android.ugc.playerkit.model.PlayerFirstFrameEvent;
import defpackage.v2;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS13S0111000_40;
import kotlin.jvm.internal.ALambdaS165S1100000_40;
import kotlin.jvm.internal.ALambdaS871S0100000_40;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import org.greenrobot.eventbus.Subscribe;
import org.json.JSONObject;

/* loaded from: classes36.dex */
public final class SimVideoBoxForLynx extends IECVideoBoxView implements OnUIPlayListener, View.OnAttachStateChangeListener {
    public int A;
    public boolean B;
    public int C;
    public boolean D;
    public Function2<? super String, ? super Map<String, ? extends Object>, Unit> E;
    public final RemoteImageView F;
    public C144L G;
    public boolean a;
    public Uri b;
    public Aweme c;
    public boolean d;
    public String e;
    public boolean f;
    public int g;
    public boolean h;
    public String i;
    public boolean j;
    public float k;
    public float l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f9079m;
    public String n;
    public boolean o;
    public boolean p;
    public boolean q;
    public int r;
    public int s;

    /* renamed from: t, reason: collision with root package name */
    public float[] f9080t;
    public final ResourceLoaderService u;
    public String v;
    public String w;
    public float x;
    public float y;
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

    @Override // com.bytedance.android.ec.host.api.ui.xelement.IECVideoBoxView
    public void setLogExtra(HashMap<String, Object> logExtra) {
        Intrinsics.checkNotNullParameter(logExtra, "logExtra");
    }

    @Override // com.bytedance.android.ec.host.api.ui.xelement.IECVideoBoxView
    public void setRate(int i) {
    }

    @Override // com.bytedance.android.ec.host.api.ui.xelement.IECVideoBoxView
    public final void destroy() {
        onViewDetachedFromWindow(this);
    }

    @Override // com.bytedance.android.ec.host.api.ui.xelement.IECVideoBoxView
    public final void onPropsUpdateOnce() {
        if (this.f9079m) {
            LJII();
        }
    }

    @Override // com.bytedance.android.ec.host.api.ui.xelement.IECVideoBoxView
    public final boolean isPlaying() {
        C144L c144l = this.G;
        if (c144l == null || !c144l.isPlaying()) {
            return false;
        }
        return true;
    }

    @Override // com.bytedance.android.ec.host.api.ui.xelement.IECVideoBoxView
    public final void pause() {
        C144L c144l = this.G;
        if (c144l != null) {
            c144l.pause();
        }
        this.D = true;
    }

    @Override // com.bytedance.android.ec.host.api.ui.xelement.IECVideoBoxView
    public int getDuration() {
        Video video;
        Aweme aweme = this.c;
        if (aweme != null && (video = aweme.getVideo()) != null) {
            return video.getDuration();
        }
        C144L c144l = this.G;
        if (c144l != null) {
            return (int) c144l.getDuration();
        }
        return 0;
    }

    public final void LJ() {
        C144L c144l;
        String str = this.e;
        if (Intrinsics.areEqual(str, "contain")) {
            C144L c144l2 = this.G;
            if (c144l2 != null) {
                IECVideoView.DefaultImpls.setScaleType$default(c144l2, ScaleType.FIT_CENTER, null, 2, null);
                return;
            }
            return;
        }
        if (!Intrinsics.areEqual(str, "cover") || (c144l = this.G) == null) {
            return;
        }
        IECVideoView.DefaultImpls.setScaleType$default(c144l, ScaleType.CENTER_CROP, null, 2, null);
    }

    @Override // android.widget.RelativeLayout, android.view.View, android.view.ViewParent
    public final void requestLayout() {
        super.requestLayout();
        if (!this.p && getWidth() > 0 && getHeight() > 0) {
            measure(View.MeasureSpec.makeMeasureSpec(getWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(getHeight(), 1073741824));
            layout(getPaddingLeft() + getLeft(), getPaddingTop() + getTop(), getWidth() + getPaddingLeft() + getLeft(), getHeight() + getPaddingTop() + getTop());
        }
    }

    public final void LJII() {
        C144L c144l;
        ScalingUtils.ScaleType scaleType;
        AVScene aVScene;
        if (this.a) {
            if (!this.o) {
                C144L c144l2 = this.G;
                if (c144l2 != null) {
                    c144l2.pause();
                }
                C144L c144l3 = this.G;
                if (c144l3 != null) {
                    c144l3.stop();
                }
            }
            if (this.G == null) {
                if (C015P.LIZ()) {
                    aVScene = AVScene.MALL_HEVC;
                } else {
                    aVScene = AVScene.MALL;
                }
                String str = this.v;
                if (str != null && (!StringsKt__StringsKt.isBlank(str))) {
                    aVScene.setTag(str);
                }
                String str2 = this.w;
                if (str2 != null && (!StringsKt__StringsKt.isBlank(str2))) {
                    aVScene.setSubTag(str2);
                }
                SimPlayerStrategyConfig simPlayerStrategyConfig = new SimPlayerStrategyConfig(aVScene, true, true, 0, false, null, false, true, 120, null);
                Context context = getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                C144L c144l4 = new C144L(context, simPlayerStrategyConfig);
                addView(c144l4, -1, -1);
                this.G = c144l4;
                c144l4.setPlayListener(this);
            }
            Aweme aweme = this.c;
            if (aweme != null) {
                C144L c144l5 = this.G;
                if (c144l5 != null) {
                    c144l5.LIZLLL(aweme);
                }
                LJ();
            } else if (LoaderUtil.INSTANCE.isNotNullOrEmpty(this.n)) {
                PlayItemBuilder playItemBuilder = new PlayItemBuilder();
                playItemBuilder.setVideoKey(this.n);
                playItemBuilder.setKey(this.n);
                playItemBuilder.addUrl(this.n);
                ECPlayItem eCPlayItemBuild = playItemBuilder.build();
                if (eCPlayItemBuild != null) {
                    ECVideoModelBuilder eCVideoModelBuilder = new ECVideoModelBuilder();
                    eCVideoModelBuilder.addPlayItem(eCPlayItemBuild);
                    eCVideoModelBuilder.setVid(this.n);
                    eCVideoModelBuilder.setVideoSize(this.s, this.r);
                    ECVideoModel eCVideoModelBuild = eCVideoModelBuilder.build();
                    if (eCVideoModelBuild != null && (c144l = this.G) != null) {
                        c144l.bindVideoModel(eCVideoModelBuild);
                    }
                    LJ();
                }
            }
            requestLayout();
            String str3 = this.i;
            if (!Intrinsics.areEqual(this.F.getTag(), this.i) && this.i.length() > 0 && str3 != null) {
                RemoteImageView remoteImageView = this.F;
                remoteImageView.setAlpha(1.0f);
                GenericDraweeHierarchy hierarchy = remoteImageView.getHierarchy();
                String str4 = this.e;
                if (Intrinsics.areEqual(str4, "contain")) {
                    scaleType = ScalingUtils.ScaleType.FIT_CENTER;
                } else if (Intrinsics.areEqual(str4, "cover")) {
                    scaleType = ScalingUtils.ScaleType.CENTER_CROP;
                } else {
                    scaleType = ScalingUtils.ScaleType.FIT_XY;
                }
                hierarchy.setActualImageScaleType(scaleType);
                FrescoHelper.bindImage(remoteImageView, this.i);
                remoteImageView.setTag(this.i);
            }
        } else if (this.d) {
            C144L c144l6 = this.G;
            if (c144l6 != null) {
                c144l6.mute(true);
            }
        } else {
            C144L c144l7 = this.G;
            if (c144l7 != null) {
                float f = this.k;
                c144l7.LJIIJJI(f, f);
            }
        }
        playReal(new ALambdaS871S0100000_40(this, 81));
        if (this.j) {
            EventBusWrapper.register(this);
        }
        this.f9079m = false;
        this.a = false;
    }

    @Override // com.bytedance.android.ec.host.api.ui.xelement.IECVideoBoxView
    public void setAutoPlay(boolean z) {
        this.f = z;
    }

    @Override // com.bytedance.android.ec.host.api.ui.xelement.IECVideoBoxView
    public void setDeviceChangeAware(boolean z) {
        this.j = z;
    }

    @Override // com.bytedance.android.ec.host.api.ui.xelement.IECVideoBoxView
    public void setLoop(boolean z) {
        this.h = z;
    }

    @Override // com.bytedance.android.ec.host.api.ui.xelement.IECVideoBoxView
    public void setLoopCount(int i) {
        this.z = i;
    }

    @Override // com.bytedance.android.ec.host.api.ui.xelement.IECVideoBoxView
    public void setLoopEndTime(float f) {
        this.y = f;
    }

    @Override // com.bytedance.android.ec.host.api.ui.xelement.IECVideoBoxView
    public void setLoopStartTime(float f) {
        this.x = f;
    }

    @Override // com.bytedance.android.ec.host.api.ui.xelement.IECVideoBoxView
    public void setStateChangeReporter(Function2<? super String, ? super Map<String, ? extends Object>, Unit> function2) {
        this.E = function2;
    }

    public final boolean LJFF(boolean z) {
        if (z) {
            this.f9079m = true;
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
        this.e = objectFit;
    }

    @Override // com.bytedance.android.ec.host.api.ui.xelement.IECVideoBoxView
    public void setSubTag(String subTag) {
        Intrinsics.checkNotNullParameter(subTag, "subTag");
        this.w = subTag;
    }

    @Override // com.bytedance.android.ec.host.api.ui.xelement.IECVideoBoxView
    public void setTag(String tag) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        this.v = tag;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View v) {
        Intrinsics.checkNotNullParameter(v, "v");
        this.o = false;
    }

    @Override // com.bytedance.android.ec.host.api.ui.xelement.IECVideoBoxView
    public void setInitTime(int i) {
        boolean z;
        if (this.g != i) {
            z = true;
        } else {
            z = false;
        }
        LJFF(z);
        this.g = i;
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
        if (i != this.s) {
            z = true;
        } else {
            z = false;
        }
        LJFF(z);
        this.s = i;
    }

    @Override // com.bytedance.android.ec.host.api.ui.xelement.IECVideoBoxView
    public void setVideoWidth(int i) {
        boolean z;
        if (i != this.r) {
            z = true;
        } else {
            z = false;
        }
        LJFF(z);
        this.r = i;
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPlayCompletedFirstTime(String str) {
        if (LJIIJ(str)) {
            LJI("onFirstCompleted", new HashMap());
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPlayPause(String str) {
        if (LJIIJ(str)) {
            LJI("onPause", new HashMap());
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPlayPrepare(String str) {
        if (LJIIJ(str)) {
            LJI("onPreparePlay", new HashMap());
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    @Deprecated(message = "Deprecated in Java")
    public final void onRenderReady(PlayerEvent playerEvent) {
        Intrinsics.checkNotNullParameter(playerEvent, "playerEvent");
        if (LJIIJ(playerEvent.LIZ)) {
            LJI("onRenderReady", new HashMap());
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onResumePlay(String str) {
        if (LJIIJ(str)) {
            LJI("onPlay", new HashMap());
        }
    }

    @Override // com.bytedance.android.ec.host.api.ui.xelement.IECVideoBoxView
    public void setBorderRadius(float[] fArr) {
        if (!Arrays.equals(this.f9080t, fArr)) {
            this.f9079m = true;
            this.a = true;
        }
        this.f9080t = fArr;
        invalidate();
    }

    @Override // com.bytedance.android.ec.host.api.ui.xelement.IECVideoBoxView
    public void setPoster(String poster) {
        Intrinsics.checkNotNullParameter(poster, "poster");
        LJFF(!Intrinsics.areEqual(this.i, poster));
        this.i = poster;
    }

    @Override // com.bytedance.android.ec.host.api.ui.xelement.IECVideoBoxView
    public void setVolume(float f) {
        boolean z;
        if (this.k == f) {
            z = true;
        } else {
            z = false;
        }
        LJFF(!z);
        this.k = f;
    }

    public final boolean LJIIJ(String str) {
        String queryParameter;
        if (this.q) {
            return Intrinsics.areEqual(str, this.n);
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
        C144L c144l;
        if (LJIIJ(str)) {
            int i = this.C;
            this.C = i + 1;
            LJI("onCompleted", MapsKt__MapsKt.hashMapOf(TuplesKt.to("times", Integer.valueOf(i))));
            if (!this.h && (c144l = this.G) != null) {
                c144l.pause();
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.hy.xe.eco40.SimVideoBoxForLynx", "com_ss_android_ugc_aweme_commerce_sdk_hybrid_xelement_ecomvideo_SimVideoBoxForLynx_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View v) {
        Intrinsics.checkNotNullParameter(v, "v");
        this.B = true;
        if (!this.o) {
            C144L c144l = this.G;
            if (c144l != null) {
                c144l.pause();
            }
            C144L c144l2 = this.G;
            if (c144l2 != null) {
                c144l2.stop();
            }
        }
        if (!this.o) {
            C144L c144l3 = this.G;
            if (c144l3 != null) {
                c144l3.LIZJ(this);
            }
            C144L c144l4 = this.G;
            if (c144l4 != null) {
                c144l4.release();
            }
            RemoteImageView remoteImageView = this.F;
            if (remoteImageView.getTag() != null) {
                remoteImageView.setAlpha(1.0f);
            }
        }
        EventBusWrapper.unregister(this);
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
                this.f9079m = true;
                this.a = true;
            }
        }
        this.c = awemeLIZJ;
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        float[] fArr = this.f9080t;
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
    @Deprecated(message = "Deprecated in Java")
    public final void onPlayProgressChange(float f) {
        float f2 = this.l;
        this.l = f;
        if (f >= 0.0f && f < f2) {
            int i = this.A + 1;
            this.A = i;
            int i2 = this.z;
            if (1 <= i2 && i2 <= i) {
                C144L c144l = this.G;
                if (c144l != null) {
                    c144l.stop();
                }
                this.A = 0;
                this.l = 0.0f;
                LJI("loopEnd", new HashMap());
            }
        }
        LJI("onProgressChange", MapsKt__MapsKt.hashMapOf(TuplesKt.to("progress", Integer.valueOf((int) f))));
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0066  */
    @Override // com.bytedance.android.ec.host.api.ui.xelement.IECVideoBoxView
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void playReal(final kotlin.jvm.functions.Function0<kotlin.Unit> r14) {
        /*
            r13 = this;
            float r2 = r13.x
            r0 = 0
            int r0 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r0 < 0) goto L66
            float r1 = r13.y
            int r0 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
            if (r0 <= 0) goto L66
            int r4 = r13.g
            r0 = 1000(0x3e8, float:1.401E-42)
            float r0 = (float) r0
            float r2 = r2 * r0
            int r5 = (int) r2
            float r1 = r1 * r0
            int r6 = (int) r1
            boolean r2 = r13.d
            com.bytedance.android.shopping.api.video.ECPlayerOptions r1 = new com.bytedance.android.shopping.api.video.ECPlayerOptions
            r3 = 1
            r7 = 0
            r10 = 0
            r11 = 480(0x1e0, float:6.73E-43)
            r8 = r7
            r9 = r7
            r12 = r10
            r1.<init>(r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12)
        L25:
            X.144L r0 = r13.G
            if (r0 == 0) goto L2c
            r0.mergeVideoPlayOptions(r1)
        L2c:
            X.144L r0 = r13.G
            r2 = 0
            if (r0 == 0) goto L37
            boolean r0 = r0.play()
            if (r0 != 0) goto L46
        L37:
            boolean r0 = r13.B
            if (r0 != 0) goto L46
            X.144O r2 = new X.144O
            r2.<init>()
            r0 = 100
            t.TimonTransmit.android_view_View_postDelayed(r13, r2, r0)
        L45:
            return
        L46:
            r13.g = r2
            boolean r0 = r13.d
            if (r0 == 0) goto L5c
            X.144L r1 = r13.G
            if (r1 == 0) goto L54
            r0 = 1
            r1.mute(r0)
        L54:
            r13.D = r2
            if (r14 == 0) goto L45
            r14.invoke()
            return
        L5c:
            X.144L r1 = r13.G
            if (r1 == 0) goto L54
            float r0 = r13.k
            r1.LJIIJJI(r0, r0)
            goto L54
        L66:
            boolean r3 = r13.h
            int r4 = r13.g
            boolean r2 = r13.d
            com.bytedance.android.shopping.api.video.ECPlayerOptions r1 = new com.bytedance.android.shopping.api.video.ECPlayerOptions
            r5 = 0
            r10 = 0
            r11 = 504(0x1f8, float:7.06E-43)
            r6 = r5
            r7 = r5
            r8 = r5
            r9 = r5
            r12 = r10
            r1.<init>(r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12)
            goto L25
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.commerce.sdk.hybrid.xelement.ecomvideo.SimVideoBoxForLynx.playReal(kotlin.jvm.functions.Function0):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0084  */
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
            if (r0 == 0) goto Lcc
            java.lang.String r4 = (java.lang.String) r4
            if (r4 == 0) goto Lcc
            r3 = 1
            r5.o = r3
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
            X.144L r0 = r5.G
            if (r0 == 0) goto Lad
            com.ss.android.ugc.aweme.video.IPlayerManager r3 = r0.getPlayerManager()
            if (r3 == 0) goto Lad
            java.lang.String r1 = "animationType"
            boolean r0 = r6.containsKey(r1)
            if (r0 == 0) goto L84
            java.lang.Object r1 = r6.get(r1)
            boolean r0 = r1 instanceof java.lang.String
            if (r0 == 0) goto L84
            java.lang.String r1 = (java.lang.String) r1
            if (r1 != 0) goto L86
        L84:
            java.lang.String r1 = ""
        L86:
            java.lang.String r0 = "alpha"
            boolean r0 = android.text.TextUtils.equals(r1, r0)
            java.lang.String r2 = "getContext(...)"
            if (r0 == 0) goto Lae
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
        Lad:
            return
        Lae:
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
        Lcc:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.commerce.sdk.hybrid.xelement.ecomvideo.SimVideoBoxForLynx.enterDetail(java.util.HashMap):void");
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
                    this.f9079m = true;
                    this.a = true;
                }
                Uri uri = (Uri) objLIZLLL;
                this.b = uri;
                this.p = uri.getBooleanQueryParameter("newLayout", false);
                Uri uri2 = this.b;
                if (uri2 != null) {
                    booleanQueryParameter = uri2.getBooleanQueryParameter("enableOffline", false);
                }
                this.q = booleanQueryParameter;
                Uri uri3 = this.b;
                if (uri3 != null && uri3.isHierarchical() && (queryParameter = uri3.getQueryParameter("play_url")) != null) {
                    if (this.q) {
                        this.u.loadAsync(queryParameter, new TaskConfig(""), new ALambdaS165S1100000_40(queryParameter, this, 6), new ALambdaS165S1100000_40(this, queryParameter, 7));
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
            if (this.b == null) {
                Aweme aweme2 = this.c;
                if (aweme2 != null) {
                    aid = aweme2.getAid();
                }
                if (!Intrinsics.areEqual(aid, aweme.getAid())) {
                    this.f9079m = true;
                    this.a = true;
                }
            }
            this.c = aweme;
        }
    }

    public final void LJI(String str, Map<String, ? extends Object> map) {
        Function2<? super String, ? super Map<String, ? extends Object>, Unit> function2 = this.E;
        if (function2 != null) {
            function2.invoke(str, map);
        }
    }

    @Override // com.bytedance.android.ec.host.api.ui.xelement.IECVideoBoxView
    public final void seek(int i, boolean z) {
        this.g = i;
        playReal(new ALambdaS13S0111000_40(this, z, i, 3));
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onBuffering(String str, boolean z) {
        if (LJIIJ(str)) {
            LJI("onBuffering", MapsKt__MapsKt.hashMapOf(TuplesKt.to("buffer", Integer.valueOf(z ? 1 : 0))));
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onRetryOnError(String str, MediaError obj) {
        Intrinsics.checkNotNullParameter(obj, "obj");
        LJI("onError", MapsKt__MapsKt.hashMapOf(TuplesKt.to("message", obj.toString())));
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPlayFailed(String str, MediaError error) {
        Intrinsics.checkNotNullParameter(error, "error");
        if (LJIIJ(error.sourceId)) {
            LJI("onPlayFailed", MapsKt__MapsKt.hashMapOf(TuplesKt.to("message", error.toString())));
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onRenderFirstFrame(String str, PlayerFirstFrameEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (LJIIJ(event.getId())) {
            C144L c144l = this.G;
            if (c144l != null) {
                c144l.setAlpha(1.0f);
            }
            this.F.setAlpha(0.0f);
            this.l = 0.0f;
            LJI("onFirstFrame", new HashMap());
            if (this.D) {
                pause();
            } else {
                LJI("onPlay", new HashMap());
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SimVideoBoxForLynx(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.e = "fill";
        this.i = "";
        this.k = 1.0f;
        this.n = "";
        this.u = ResourceLoader.INSTANCE.with("default_bid", "default_bid");
        this.x = -1.0f;
        this.y = -1.0f;
        this.z = -1;
        this.C = 1;
        this.D = true;
        RemoteImageView remoteImageView = new RemoteImageView(context);
        this.F = remoteImageView;
        addView(remoteImageView, -1, -1);
        addOnAttachStateChangeListener(this);
    }
}
