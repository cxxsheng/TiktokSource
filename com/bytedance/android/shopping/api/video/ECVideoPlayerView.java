package com.bytedance.android.shopping.api.video;

import X.C0XNL;
import X.C20180513qy;
import android.content.Context;
import android.content.res.TypedArray;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.Surface;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.bytedance.android.ec.base.log.ECBaseExceptionMonitor;
import com.bytedance.android.ec.base.service.ECServiceManager;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.shopping.api.host.IECABHostService;
import com.bytedance.android.shopping.api.host.IECVideoHostService;
import com.bytedance.android.shopping.api.host.IEShoppingHostService;
import com.bytedance.android.shopping.api.video.ECVideoPlayerView;
import com.bytedance.android.shopping.api.video.IECPlayListener;
import com.bytedance.android.shopping.api.video.IECVideoPlayer;
import com.bytedance.android.shopping.api.video.IECVideoViewHelper;
import com.bytedance.android.shopping.api.video.PlayerActionFactory$ACTION;
import com.bytedance.android.shopping.api.video.SimPlayerStrategyConfig;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import java.lang.ref.WeakReference;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* loaded from: classes36.dex */
public class ECVideoPlayerView extends FrameLayout implements IECVideoView, IECVideoPlayer {
    public final IECVideoHostService a;
    public IECVideoPlayer b;
    public ScaleType c;
    public int d;
    public int e;
    public int f;
    public int g;
    public int h;
    public C20180513qy i;
    public ECVideoModel j;
    public final SimPlayerStrategyConfig k;
    public final Lazy l;

    /* renamed from: m, reason: collision with root package name */
    public final IECPlayListener f7078m;

    @Override // com.bytedance.android.shopping.api.video.IECVideoPlayer
    public final void LJIILL(IECVideoViewHelper iECVideoViewHelper) {
    }

    public final void detachPlayer() {
        this.b = null;
    }

    public final C20180513qy getPlayHost() {
        return this.i;
    }

    public final IECVideoPlayer getPlayer() {
        return this.b;
    }

    public final ECVideoModel getVideoModel() {
        return this.j;
    }

    public IECVideoPlayer obtainPlayer() {
        return this.b;
    }

    @Override // com.bytedance.android.shopping.api.video.IECVideoPlayer
    public final void LJIILIIL() {
        IECVideoPlayer iECVideoPlayer = this.b;
        if (iECVideoPlayer != null) {
            iECVideoPlayer.LJIILIIL();
        }
    }

    @Override // com.bytedance.android.shopping.api.video.IECVideoPlayer
    public void pause() {
        IECVideoPlayer iECVideoPlayer = this.b;
        if (iECVideoPlayer != null) {
            iECVideoPlayer.pause();
        }
    }

    @Override // com.bytedance.android.shopping.api.video.IECVideoPlayer
    public void preRender() {
        IECVideoPlayer iECVideoPlayer = this.b;
        if (iECVideoPlayer != null) {
            iECVideoPlayer.preRender();
        }
    }

    @Override // com.bytedance.android.shopping.api.video.IECVideoPlayer
    public void resume() {
        IECVideoPlayer iECVideoPlayer = this.b;
        if (iECVideoPlayer != null) {
            iECVideoPlayer.resume();
        }
    }

    @Override // com.bytedance.android.shopping.api.video.IECVideoPlayer
    public void stop() {
        IECVideoPlayer iECVideoPlayer = this.b;
        if (iECVideoPlayer != null) {
            iECVideoPlayer.stop();
        }
    }

    @Override // com.bytedance.android.shopping.api.video.IECVideoPlayer
    public long getCurPosition() {
        IECVideoPlayer iECVideoPlayer = this.b;
        if (iECVideoPlayer != null) {
            return iECVideoPlayer.getCurPosition();
        }
        return 0L;
    }

    @Override // com.bytedance.android.shopping.api.video.IECVideoPlayer
    public String getCurrentSimInfo() {
        IECVideoPlayer iECVideoPlayer = this.b;
        if (iECVideoPlayer != null) {
            return iECVideoPlayer.getCurrentSimInfo();
        }
        return null;
    }

    @Override // com.bytedance.android.shopping.api.video.IECVideoPlayer
    public long getDuration() {
        IECVideoPlayer iECVideoPlayer = this.b;
        if (iECVideoPlayer != null) {
            return iECVideoPlayer.getDuration();
        }
        return 0L;
    }

    public Surface getSurface() {
        IECVideoViewHelper videoViewHelper = getVideoViewHelper();
        if (videoViewHelper != null) {
            return videoViewHelper.getSurface();
        }
        return null;
    }

    public TextureView getTextureView() {
        IECVideoViewHelper videoViewHelper = getVideoViewHelper();
        if (videoViewHelper != null) {
            return videoViewHelper.getTextureView();
        }
        return null;
    }

    @Override // com.bytedance.android.shopping.api.video.IECVideoPlayer
    public int getVideoHeight() {
        IECVideoPlayer iECVideoPlayer = this.b;
        if (iECVideoPlayer != null) {
            return iECVideoPlayer.getVideoHeight();
        }
        return -1;
    }

    public final IECVideoViewHelper getVideoViewHelper() {
        return (IECVideoViewHelper) this.l.getValue();
    }

    @Override // com.bytedance.android.shopping.api.video.IECVideoPlayer
    public int getVideoWidth() {
        IECVideoPlayer iECVideoPlayer = this.b;
        if (iECVideoPlayer != null) {
            return iECVideoPlayer.getVideoWidth();
        }
        return -1;
    }

    @Override // com.bytedance.android.shopping.api.video.IECVideoPlayer
    public long getWatchedDuration() {
        IECVideoPlayer iECVideoPlayer = this.b;
        if (iECVideoPlayer != null) {
            return iECVideoPlayer.getWatchedDuration();
        }
        return 0L;
    }

    @Override // com.bytedance.android.shopping.api.video.IECVideoPlayer
    public boolean isIdle() {
        IECVideoPlayer iECVideoPlayer = this.b;
        if (iECVideoPlayer != null) {
            return iECVideoPlayer.isIdle();
        }
        return false;
    }

    @Override // com.bytedance.android.shopping.api.video.IECVideoPlayer
    public boolean isLoading() {
        IECVideoPlayer iECVideoPlayer = this.b;
        if (iECVideoPlayer != null) {
            return iECVideoPlayer.isLoading();
        }
        return false;
    }

    @Override // com.bytedance.android.shopping.api.video.IECVideoPlayer
    public final boolean isMute() {
        IECVideoPlayer iECVideoPlayer = this.b;
        if (iECVideoPlayer != null) {
            return iECVideoPlayer.isMute();
        }
        return true;
    }

    @Override // com.bytedance.android.shopping.api.video.IECVideoPlayer
    public boolean isPaused() {
        IECVideoPlayer iECVideoPlayer = this.b;
        if (iECVideoPlayer != null) {
            return iECVideoPlayer.isPaused();
        }
        return false;
    }

    @Override // com.bytedance.android.shopping.api.video.IECVideoPlayer
    public boolean isPlaying() {
        IECVideoPlayer iECVideoPlayer = this.b;
        if (iECVideoPlayer != null) {
            return iECVideoPlayer.isPlaying();
        }
        return false;
    }

    @Override // com.bytedance.android.shopping.api.video.IECVideoPlayer
    public boolean isPreparing() {
        IECVideoPlayer iECVideoPlayer = this.b;
        if (iECVideoPlayer != null) {
            return iECVideoPlayer.isPreparing();
        }
        return false;
    }

    @Override // com.bytedance.android.shopping.api.video.IECVideoPlayer
    public boolean play() {
        ensurePlayerReady();
        IECVideoPlayer iECVideoPlayer = this.b;
        if (iECVideoPlayer != null) {
            return iECVideoPlayer.play();
        }
        return false;
    }

    @Override // com.bytedance.android.shopping.api.video.IECVideoPlayer
    public void release() {
        IECVideoPlayer iECVideoPlayer = this.b;
        if (iECVideoPlayer != null) {
            iECVideoPlayer.release();
        }
        this.b = null;
    }

    public void ensurePlayerReady() {
        IECVideoPlayer eCVideoPlayer;
        C20180513qy c20180513qy;
        if (this.b != null) {
            return;
        }
        IECVideoHostService iECVideoHostService = this.a;
        if (iECVideoHostService != null) {
            SimPlayerStrategyConfig simPlayerStrategyConfig = this.k;
            if (simPlayerStrategyConfig == null) {
                simPlayerStrategyConfig = new SimPlayerStrategyConfig(null, false, false, 0, false, null, false, false, 255, null);
            }
            eCVideoPlayer = iECVideoHostService.getECVideoPlayer(simPlayerStrategyConfig);
        } else {
            eCVideoPlayer = null;
        }
        this.b = eCVideoPlayer;
        if (eCVideoPlayer != null) {
            eCVideoPlayer.LJIILL(getVideoViewHelper());
        }
        IECVideoPlayer iECVideoPlayer = this.b;
        if (iECVideoPlayer != null && (c20180513qy = this.i) != null) {
            iECVideoPlayer.LJIIL(c20180513qy, false);
            IECVideoPlayer iECVideoPlayer2 = this.b;
            if (iECVideoPlayer2 != null) {
                iECVideoPlayer2.registerPlayerListener(this.f7078m);
            }
            IECVideoViewHelper videoViewHelper = getVideoViewHelper();
            if (videoViewHelper != null) {
                videoViewHelper.LIZIZ();
            }
        }
    }

    public final void setPlayHost(C20180513qy c20180513qy) {
        this.i = c20180513qy;
    }

    public final void setPlayer(IECVideoPlayer iECVideoPlayer) {
        this.b = iECVideoPlayer;
    }

    public final void setVideoModel(ECVideoModel eCVideoModel) {
        this.j = eCVideoModel;
    }

    @Override // com.bytedance.android.shopping.api.video.IECVideoPlayer
    public final void LJIILJJIL(PlayerActionFactory$ACTION actionType) {
        Intrinsics.checkNotNullParameter(actionType, "actionType");
    }

    @Override // com.bytedance.android.shopping.api.video.IECVideoPlayer
    public void configGaussianParams(Bundle bundle) {
        IECVideoPlayer iECVideoPlayer = this.b;
        if (iECVideoPlayer != null) {
            iECVideoPlayer.configGaussianParams(bundle);
        }
    }

    @Override // com.bytedance.android.shopping.api.video.IECVideoPlayer
    public void loop(boolean z) {
        IECVideoPlayer iECVideoPlayer = this.b;
        if (iECVideoPlayer != null) {
            iECVideoPlayer.loop(z);
        }
    }

    @Override // com.bytedance.android.shopping.api.video.IECVideoPlayer
    public void preLoad(int i) {
        IECVideoPlayer iECVideoPlayer = this.b;
        if (iECVideoPlayer != null) {
            iECVideoPlayer.preLoad(i);
        }
    }

    @Override // com.bytedance.android.shopping.api.video.IECVideoPlayer
    public void seekTo(float f) {
        IECVideoPlayer iECVideoPlayer = this.b;
        if (iECVideoPlayer != null) {
            iECVideoPlayer.seekTo(f);
        }
    }

    @Override // com.bytedance.android.shopping.api.video.IECVideoPlayer
    public void setSpeed(float f) {
        IECVideoPlayer iECVideoPlayer = this.b;
        if (iECVideoPlayer != null) {
            iECVideoPlayer.setSpeed(f);
        }
    }

    public void setTextureVGravity(int i) {
        if (i > 0) {
            this.f = i;
            requestLayout();
        }
    }

    public final void LJ(boolean z) {
        SimPlayerStrategyConfig simPlayerStrategyConfig = this.k;
        if (simPlayerStrategyConfig != null && simPlayerStrategyConfig.LJI) {
            setKeepScreenOn(z);
        }
    }

    public void getBitmap(CopyBitmapFromSurfaceListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        IECVideoViewHelper videoViewHelper = getVideoViewHelper();
        if (videoViewHelper != null) {
            videoViewHelper.LIZJ(listener);
        }
    }

    @Override // com.bytedance.android.shopping.api.video.IECVideoPlayer
    public void mergeVideoPlayOptions(ECPlayerOptions options) {
        Intrinsics.checkNotNullParameter(options, "options");
        ensurePlayerReady();
        IECVideoPlayer iECVideoPlayer = this.b;
        if (iECVideoPlayer != null) {
            iECVideoPlayer.mergeVideoPlayOptions(options);
        }
    }

    @Override // com.bytedance.android.shopping.api.video.IECVideoPlayer
    public void registerPlayerListener(IECPlayListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        ensurePlayerReady();
        IECVideoPlayer iECVideoPlayer = this.b;
        if (iECVideoPlayer != null) {
            iECVideoPlayer.registerPlayerListener(listener);
        }
    }

    @Override // com.bytedance.android.shopping.api.video.IECVideoPlayer
    public void removePlayerListener(IECPlayListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        IECVideoPlayer iECVideoPlayer = this.b;
        if (iECVideoPlayer != null) {
            iECVideoPlayer.removePlayerListener(listener);
        }
    }

    public void bindExternalPlayer(IECVideoPlayer player) {
        Intrinsics.checkNotNullParameter(player, "player");
        this.b = player;
        C20180513qy c20180513qy = this.i;
        if (c20180513qy != null) {
            player.LJIIL(c20180513qy, true);
            LJFF(player.getVideoHeight(), player.getVideoWidth());
        }
    }

    @Override // com.bytedance.android.shopping.api.video.IECVideoPlayer
    public void bindVideoModel(ECVideoModel model) {
        Intrinsics.checkNotNullParameter(model, "model");
        ensurePlayerReady();
        IECVideoPlayer iECVideoPlayer = this.b;
        if (iECVideoPlayer != null) {
            iECVideoPlayer.bindVideoModel(model);
        }
        LJFF(model.LJIIIZ, model.LJIIJ);
        this.j = model;
    }

    @Override // com.bytedance.android.shopping.api.video.IECVideoPlayer
    public void mute(boolean z) {
        ECPlayerOptions eCPlayerOptions;
        IECVideoPlayer iECVideoPlayer = this.b;
        if (iECVideoPlayer != null) {
            iECVideoPlayer.mute(z);
        }
        ECVideoModel eCVideoModel = this.j;
        if (eCVideoModel != null && (eCPlayerOptions = eCVideoModel.LJFF) != null) {
            eCPlayerOptions.LIZ = z;
        }
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.sh.api.vi.ECVideoPlayerView", "com_bytedance_android_shopping_api_video_ECVideoPlayerView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // com.bytedance.android.shopping.api.video.IECVideoPlayer
    public final void LJIIJJI(float f, float f2) {
        IECVideoPlayer iECVideoPlayer = this.b;
        if (iECVideoPlayer != null) {
            iECVideoPlayer.LJIIJJI(f, f2);
        }
    }

    @Override // com.bytedance.android.shopping.api.video.IECVideoPlayer
    public final void LJIIL(C20180513qy host, boolean z) {
        Intrinsics.checkNotNullParameter(host, "host");
    }

    public void setTextureVExtraWidthHeight(int i, int i2) {
        this.d = i2;
        this.e = i;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ECVideoPlayerView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.bytedance.android.shopping.api.video.IECVideoView
    public final void LIZ(ScaleType scaleType, CropParam cropParam) {
        Intrinsics.checkNotNullParameter(scaleType, "scaleType");
        if (this.c != scaleType) {
            this.c = scaleType;
            IECVideoViewHelper videoViewHelper = getVideoViewHelper();
            if (videoViewHelper != null) {
                videoViewHelper.LIZ(scaleType, cropParam);
            }
            requestLayout();
        }
    }

    public final void LJFF(int i, int i2) {
        if (i > 0 && i2 > 0) {
            if (this.h != i2 || this.g != i) {
                this.g = i;
                this.h = i2;
                IECVideoViewHelper videoViewHelper = getVideoViewHelper();
                if (videoViewHelper != null) {
                    videoViewHelper.setVideoSize(i, i2);
                }
                requestLayout();
            }
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        Pair<Integer, Integer> pairLIZLLL;
        super.onMeasure(i, i2);
        IECVideoViewHelper videoViewHelper = getVideoViewHelper();
        if (videoViewHelper != null && (pairLIZLLL = videoViewHelper.LIZLLL(getMeasuredWidth(), getMeasuredHeight())) != null) {
            int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(pairLIZLLL.getFirst().intValue(), 1073741824);
            int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(pairLIZLLL.getSecond().intValue(), 1073741824);
            View childAt = getChildAt(0);
            if (childAt == null) {
                return;
            }
            measureChild(childAt, iMakeMeasureSpec + this.d, iMakeMeasureSpec2 + this.e);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ECVideoPlayerView(Context context, AttributeSet attributeSet, int i, SimPlayerStrategyConfig simPlayerStrategyConfig) {
        IECPlayListener iECPlayListener;
        SelectBitrateResolutionStrategy selectBitrateResolutionStrategy;
        Object orNull;
        AVScene aVScene;
        super(context, attributeSet, i);
        SimPlayerStrategyConfig simPlayerStrategyConfig2 = simPlayerStrategyConfig;
        Intrinsics.checkNotNullParameter(context, "context");
        ECServiceManager eCServiceManager = ECServiceManager.INSTANCE;
        this.a = ((IEShoppingHostService) eCServiceManager.getService(IEShoppingHostService.class)).getIECHostVideoService();
        this.c = ScaleType.CENTER_CROP;
        this.f = 17;
        this.g = -1;
        this.h = -1;
        this.l = LazyKt__LazyJVMKt.lazy(new Function0<IECVideoViewHelper>() { // from class: com.bytedance.android.shopping.api.video.ECVideoPlayerView$videoViewHelper$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ IECVideoViewHelper invoke() {
                ECVideoPlayerView eCVideoPlayerView = this.this$0;
                IECVideoHostService iECVideoHostService = eCVideoPlayerView.a;
                if (iECVideoHostService != null) {
                    return iECVideoHostService.getECVideoViewHelper(eCVideoPlayerView);
                }
                return null;
            }
        });
        IECABHostService iECHostABService = ((IEShoppingHostService) eCServiceManager.getService(IEShoppingHostService.class)).getIECHostABService();
        boolean z = false;
        z = false;
        if (iECHostABService != null && iECHostABService.getECPlayerMemLeakFixAB()) {
            final WeakReference weakReference = new WeakReference(this);
            iECPlayListener = new IECPlayListener(weakReference) { // from class: X.15VT
                public final WeakReference<ECVideoPlayerView> a;

                @Override // com.bytedance.android.shopping.api.video.IECPlayListener
                @Deprecated(message = "")
                public final void onBuffering(boolean z2) {
                    IECPlayListener.DefaultImpls.onBuffering(this, z2);
                }

                @Override // com.bytedance.android.shopping.api.video.IECPlayListener
                @Deprecated(message = "")
                public final void onDecoderBuffering(boolean z2) {
                    IECPlayListener.DefaultImpls.onDecoderBuffering(this, z2);
                }

                @Override // com.bytedance.android.shopping.api.video.IECPlayListener
                public final void onPausePlay(String str) {
                    IECPlayListener.DefaultImpls.onPausePlay(this, str);
                }

                @Override // com.bytedance.android.shopping.api.video.IECPlayListener
                public final void onPlayCompletedFirstTime(String str) {
                    IECPlayListener.DefaultImpls.onPlayCompletedFirstTime(this, str);
                }

                @Override // com.bytedance.android.shopping.api.video.IECPlayListener
                @Deprecated(message = "")
                public final void onPlayFailed(Integer num) {
                    IECPlayListener.DefaultImpls.onPlayFailed(this, num);
                }

                @Override // com.bytedance.android.shopping.api.video.IECPlayListener
                public final void onPlayPause(String str) {
                    IECPlayListener.DefaultImpls.onPlayPause(this, str);
                }

                @Override // com.bytedance.android.shopping.api.video.IECPlayListener
                public final void onPlayPrepare(String str) {
                    IECPlayListener.DefaultImpls.onPlayPrepare(this, str);
                }

                @Override // com.bytedance.android.shopping.api.video.IECPlayListener
                @Deprecated(message = "")
                public final void onPlayProgressChange(float f) {
                    IECPlayListener.DefaultImpls.onPlayProgressChange(this, f);
                }

                @Override // com.bytedance.android.shopping.api.video.IECPlayListener
                public final void onPlayRelease(String str) {
                    IECPlayListener.DefaultImpls.onPlayRelease(this, str);
                }

                @Override // com.bytedance.android.shopping.api.video.IECPlayListener
                public final void onPreparePlay(String str) {
                    IECPlayListener.DefaultImpls.onPreparePlay(this, str);
                }

                @Override // com.bytedance.android.shopping.api.video.IECPlayListener
                @Deprecated(message = "")
                public final void onRenderFirstFrameFromResume(String str) {
                    IECPlayListener.DefaultImpls.onRenderFirstFrameFromResume(this, str);
                }

                @Override // com.bytedance.android.shopping.api.video.IECPlayListener
                @Deprecated(message = "")
                public final void onRenderReady(String str) {
                    IECPlayListener.DefaultImpls.onRenderReady(this, str);
                }

                @Override // com.bytedance.android.shopping.api.video.IECPlayListener
                public final void onResumePlay(String str) {
                    IECPlayListener.DefaultImpls.onResumePlay(this, str);
                }

                @Override // com.bytedance.android.shopping.api.video.IECPlayListener
                @Deprecated(message = "")
                public final void onRetryOnError(Integer num) {
                    IECPlayListener.DefaultImpls.onRetryOnError(this, num);
                }

                {
                    Intrinsics.checkNotNullParameter(weakReference, "viewWeakRef");
                    this.a = weakReference;
                }

                @Override // com.bytedance.android.shopping.api.video.IECPlayListener
                public final void onPlayCompleted(String str) {
                    IECPlayListener.DefaultImpls.onPlayCompleted(this, str);
                    ECVideoPlayerView eCVideoPlayerView = this.a.get();
                    if (eCVideoPlayerView != null) {
                        eCVideoPlayerView.LJ(false);
                    }
                }

                @Override // com.bytedance.android.shopping.api.video.IECPlayListener
                public final void onPlayStop(String str) {
                    IECPlayListener.DefaultImpls.onPlayStop(this, str);
                    ECVideoPlayerView eCVideoPlayerView = this.a.get();
                    if (eCVideoPlayerView != null) {
                        eCVideoPlayerView.LJ(false);
                    }
                }

                @Override // com.bytedance.android.shopping.api.video.IECPlayListener
                public final void onPlaying(String str) {
                    IECPlayListener.DefaultImpls.onPlaying(this, str);
                    ECVideoPlayerView eCVideoPlayerView = this.a.get();
                    if (eCVideoPlayerView != null) {
                        eCVideoPlayerView.LJ(true);
                    }
                }

                @Override // com.bytedance.android.shopping.api.video.IECPlayListener
                public final void onRenderFirstFrame(String str) {
                    IECVideoPlayer player;
                    IECVideoViewHelper videoViewHelper;
                    String currentSimInfo;
                    C20180513qy playHost;
                    FrameLayout frameLayout;
                    ECVideoPlayerView eCVideoPlayerView = this.a.get();
                    if (eCVideoPlayerView != null && (playHost = eCVideoPlayerView.getPlayHost()) != null && (frameLayout = playHost.LIZ) != null) {
                        frameLayout.setVisibility(0);
                    }
                    ECVideoPlayerView eCVideoPlayerView2 = this.a.get();
                    if (eCVideoPlayerView2 != null && (videoViewHelper = eCVideoPlayerView2.getVideoViewHelper()) != null) {
                        ECVideoPlayerView eCVideoPlayerView3 = this.a.get();
                        if (eCVideoPlayerView3 == null || (currentSimInfo = eCVideoPlayerView3.getCurrentSimInfo()) == null) {
                            currentSimInfo = "";
                        }
                        videoViewHelper.LJII(currentSimInfo);
                    }
                    ECVideoPlayerView eCVideoPlayerView4 = this.a.get();
                    if (eCVideoPlayerView4 != null && (player = eCVideoPlayerView4.getPlayer()) != null) {
                        player.LJIILJJIL(PlayerActionFactory$ACTION.ON_RENDER_FIRST_FRAME);
                    }
                }

                @Override // com.bytedance.android.shopping.api.video.IECPlayListener
                public final void onBufferedTimeMs(String str, long j) {
                    IECPlayListener.DefaultImpls.onBufferedTimeMs(this, str, j);
                }

                @Override // com.bytedance.android.shopping.api.video.IECPlayListener
                public final void onCompleteLoaded(String str, boolean z2) {
                    IECPlayListener.DefaultImpls.onCompleteLoaded(this, str, z2);
                }

                @Override // com.bytedance.android.shopping.api.video.IECPlayListener
                public final void onPlayCompleted(String str, int i2) {
                    IECPlayListener.DefaultImpls.onPlayCompleted(this, str, i2);
                }

                @Override // com.bytedance.android.shopping.api.video.IECPlayListener
                public final void onPlayStop(String str, JSONObject jSONObject) {
                    IECPlayListener.DefaultImpls.onPlayStop(this, str, jSONObject);
                }

                @Override // com.bytedance.android.shopping.api.video.IECPlayListener
                public final void onSeekEnd(String str, boolean z2) {
                    IECPlayListener.DefaultImpls.onSeekEnd(this, str, z2);
                }

                @Override // com.bytedance.android.shopping.api.video.IECPlayListener
                public final void onBuffering(String str, boolean z2) {
                    IECPlayListener.DefaultImpls.onBuffering(this, str, z2);
                }

                @Override // com.bytedance.android.shopping.api.video.IECPlayListener
                public final void onDecoderBuffering(String str, boolean z2) {
                    IECPlayListener.DefaultImpls.onDecoderBuffering(this, str, z2);
                }

                @Override // com.bytedance.android.shopping.api.video.IECPlayListener
                public final void onRetryOnError(String str, Integer num) {
                    IECPlayListener.DefaultImpls.onRetryOnError(this, str, num);
                }

                @Override // com.bytedance.android.shopping.api.video.IECPlayListener
                public final void onPlayFailed(String str, Integer num) {
                    IECVideoPlayer player;
                    IECPlayListener.DefaultImpls.onPlayFailed(this, str, num);
                    ECVideoPlayerView eCVideoPlayerView = this.a.get();
                    if (eCVideoPlayerView != null && (player = eCVideoPlayerView.getPlayer()) != null) {
                        player.LJIILJJIL(PlayerActionFactory$ACTION.ON_FAILED);
                    }
                }

                @Override // com.bytedance.android.shopping.api.video.IECPlayListener
                public final void onBufferedPercent(String str, long j, int i2) {
                    IECPlayListener.DefaultImpls.onBufferedPercent(this, str, j, i2);
                }

                @Override // com.bytedance.android.shopping.api.video.IECPlayListener
                public void onPlayerInternalEvent(String str, int i2, JSONObject jSONObject) {
                    IECPlayListener.DefaultImpls.onPlayerInternalEvent(this, str, i2, jSONObject);
                }

                @Override // com.bytedance.android.shopping.api.video.IECPlayListener
                public final void onSeekStart(String str, int i2, float f) {
                    IECPlayListener.DefaultImpls.onSeekStart(this, str, i2, f);
                }

                @Override // com.bytedance.android.shopping.api.video.IECPlayListener
                public final void onVideoBitrateChanged(String str, String str2, int i2) {
                    IECPlayListener.DefaultImpls.onVideoBitrateChanged(this, str, str2, i2);
                }

                @Override // com.bytedance.android.shopping.api.video.IECPlayListener
                public final void onPlayProgressChange(String str, long j, long j2) {
                    IECPlayListener.DefaultImpls.onPlayProgressChange(this, str, j, j2);
                }

                @Override // com.bytedance.android.shopping.api.video.IECPlayListener
                public final void onVideoSizeChanged(String str, int i2, int i3) {
                    SimPlayerStrategyConfig simPlayerStrategyConfig3;
                    ECVideoPlayerView eCVideoPlayerView;
                    ECVideoPlayerView eCVideoPlayerView2 = this.a.get();
                    if (eCVideoPlayerView2 != null && (simPlayerStrategyConfig3 = eCVideoPlayerView2.k) != null && simPlayerStrategyConfig3.LJII && (eCVideoPlayerView = this.a.get()) != null) {
                        eCVideoPlayerView.LJFF(i3, i2);
                    }
                }
            };
        } else {
            iECPlayListener = new IECPlayListener() { // from class: X.15VU
                @Override // com.bytedance.android.shopping.api.video.IECPlayListener
                @Deprecated(message = "")
                public final void onBuffering(boolean z2) {
                    IECPlayListener.DefaultImpls.onBuffering(this, z2);
                }

                @Override // com.bytedance.android.shopping.api.video.IECPlayListener
                @Deprecated(message = "")
                public final void onDecoderBuffering(boolean z2) {
                    IECPlayListener.DefaultImpls.onDecoderBuffering(this, z2);
                }

                @Override // com.bytedance.android.shopping.api.video.IECPlayListener
                public final void onPausePlay(String str) {
                    IECPlayListener.DefaultImpls.onPausePlay(this, str);
                }

                @Override // com.bytedance.android.shopping.api.video.IECPlayListener
                public final void onPlayCompletedFirstTime(String str) {
                    IECPlayListener.DefaultImpls.onPlayCompletedFirstTime(this, str);
                }

                @Override // com.bytedance.android.shopping.api.video.IECPlayListener
                @Deprecated(message = "")
                public final void onPlayFailed(Integer num) {
                    IECPlayListener.DefaultImpls.onPlayFailed(this, num);
                }

                @Override // com.bytedance.android.shopping.api.video.IECPlayListener
                public final void onPlayPause(String str) {
                    IECPlayListener.DefaultImpls.onPlayPause(this, str);
                }

                @Override // com.bytedance.android.shopping.api.video.IECPlayListener
                public final void onPlayPrepare(String str) {
                    IECPlayListener.DefaultImpls.onPlayPrepare(this, str);
                }

                @Override // com.bytedance.android.shopping.api.video.IECPlayListener
                @Deprecated(message = "")
                public final void onPlayProgressChange(float f) {
                    IECPlayListener.DefaultImpls.onPlayProgressChange(this, f);
                }

                @Override // com.bytedance.android.shopping.api.video.IECPlayListener
                public final void onPlayRelease(String str) {
                    IECPlayListener.DefaultImpls.onPlayRelease(this, str);
                }

                @Override // com.bytedance.android.shopping.api.video.IECPlayListener
                public final void onPreparePlay(String str) {
                    IECPlayListener.DefaultImpls.onPreparePlay(this, str);
                }

                @Override // com.bytedance.android.shopping.api.video.IECPlayListener
                @Deprecated(message = "")
                public final void onRenderFirstFrameFromResume(String str) {
                    IECPlayListener.DefaultImpls.onRenderFirstFrameFromResume(this, str);
                }

                @Override // com.bytedance.android.shopping.api.video.IECPlayListener
                @Deprecated(message = "")
                public final void onRenderReady(String str) {
                    IECPlayListener.DefaultImpls.onRenderReady(this, str);
                }

                @Override // com.bytedance.android.shopping.api.video.IECPlayListener
                public final void onResumePlay(String str) {
                    IECPlayListener.DefaultImpls.onResumePlay(this, str);
                }

                @Override // com.bytedance.android.shopping.api.video.IECPlayListener
                @Deprecated(message = "")
                public final void onRetryOnError(Integer num) {
                    IECPlayListener.DefaultImpls.onRetryOnError(this, num);
                }

                @Override // com.bytedance.android.shopping.api.video.IECPlayListener
                public final void onPlayCompleted(String str) {
                    IECPlayListener.DefaultImpls.onPlayCompleted(this, str);
                    this.a.LJ(false);
                }

                @Override // com.bytedance.android.shopping.api.video.IECPlayListener
                public final void onPlayStop(String str) {
                    IECPlayListener.DefaultImpls.onPlayStop(this, str);
                    this.a.LJ(false);
                }

                @Override // com.bytedance.android.shopping.api.video.IECPlayListener
                public final void onPlaying(String str) {
                    IECPlayListener.DefaultImpls.onPlaying(this, str);
                    this.a.LJ(true);
                }

                @Override // com.bytedance.android.shopping.api.video.IECPlayListener
                public final void onRenderFirstFrame(String str) {
                    FrameLayout frameLayout;
                    C20180513qy playHost = this.a.getPlayHost();
                    if (playHost != null && (frameLayout = playHost.LIZ) != null) {
                        frameLayout.setVisibility(0);
                    }
                    IECVideoViewHelper videoViewHelper = this.a.getVideoViewHelper();
                    if (videoViewHelper != null) {
                        String currentSimInfo = this.a.getCurrentSimInfo();
                        if (currentSimInfo == null) {
                            currentSimInfo = "";
                        }
                        videoViewHelper.LJII(currentSimInfo);
                    }
                    IECVideoPlayer player = this.a.getPlayer();
                    if (player != null) {
                        player.LJIILJJIL(PlayerActionFactory$ACTION.ON_RENDER_FIRST_FRAME);
                    }
                }

                @Override // com.bytedance.android.shopping.api.video.IECPlayListener
                public final void onBufferedTimeMs(String str, long j) {
                    IECPlayListener.DefaultImpls.onBufferedTimeMs(this, str, j);
                }

                @Override // com.bytedance.android.shopping.api.video.IECPlayListener
                public final void onCompleteLoaded(String str, boolean z2) {
                    IECPlayListener.DefaultImpls.onCompleteLoaded(this, str, z2);
                }

                @Override // com.bytedance.android.shopping.api.video.IECPlayListener
                public final void onPlayCompleted(String str, int i2) {
                    IECPlayListener.DefaultImpls.onPlayCompleted(this, str, i2);
                }

                @Override // com.bytedance.android.shopping.api.video.IECPlayListener
                public final void onPlayStop(String str, JSONObject jSONObject) {
                    IECPlayListener.DefaultImpls.onPlayStop(this, str, jSONObject);
                }

                @Override // com.bytedance.android.shopping.api.video.IECPlayListener
                public final void onSeekEnd(String str, boolean z2) {
                    IECPlayListener.DefaultImpls.onSeekEnd(this, str, z2);
                }

                @Override // com.bytedance.android.shopping.api.video.IECPlayListener
                public final void onBuffering(String str, boolean z2) {
                    IECPlayListener.DefaultImpls.onBuffering(this, str, z2);
                }

                @Override // com.bytedance.android.shopping.api.video.IECPlayListener
                public final void onDecoderBuffering(String str, boolean z2) {
                    IECPlayListener.DefaultImpls.onDecoderBuffering(this, str, z2);
                }

                @Override // com.bytedance.android.shopping.api.video.IECPlayListener
                public final void onRetryOnError(String str, Integer num) {
                    IECPlayListener.DefaultImpls.onRetryOnError(this, str, num);
                }

                @Override // com.bytedance.android.shopping.api.video.IECPlayListener
                public final void onPlayFailed(String str, Integer num) {
                    IECPlayListener.DefaultImpls.onPlayFailed(this, str, num);
                    IECVideoPlayer player = this.a.getPlayer();
                    if (player != null) {
                        player.LJIILJJIL(PlayerActionFactory$ACTION.ON_FAILED);
                    }
                }

                @Override // com.bytedance.android.shopping.api.video.IECPlayListener
                public final void onBufferedPercent(String str, long j, int i2) {
                    IECPlayListener.DefaultImpls.onBufferedPercent(this, str, j, i2);
                }

                @Override // com.bytedance.android.shopping.api.video.IECPlayListener
                public void onPlayerInternalEvent(String str, int i2, JSONObject jSONObject) {
                    IECPlayListener.DefaultImpls.onPlayerInternalEvent(this, str, i2, jSONObject);
                }

                @Override // com.bytedance.android.shopping.api.video.IECPlayListener
                public final void onSeekStart(String str, int i2, float f) {
                    IECPlayListener.DefaultImpls.onSeekStart(this, str, i2, f);
                }

                @Override // com.bytedance.android.shopping.api.video.IECPlayListener
                public final void onVideoBitrateChanged(String str, String str2, int i2) {
                    IECPlayListener.DefaultImpls.onVideoBitrateChanged(this, str, str2, i2);
                }

                @Override // com.bytedance.android.shopping.api.video.IECPlayListener
                public final void onPlayProgressChange(String str, long j, long j2) {
                    IECPlayListener.DefaultImpls.onPlayProgressChange(this, str, j, j2);
                }

                @Override // com.bytedance.android.shopping.api.video.IECPlayListener
                public final void onVideoSizeChanged(String str, int i2, int i3) {
                    ECVideoPlayerView eCVideoPlayerView = this.a;
                    SimPlayerStrategyConfig simPlayerStrategyConfig3 = eCVideoPlayerView.k;
                    if (simPlayerStrategyConfig3 != null && simPlayerStrategyConfig3.LJII) {
                        eCVideoPlayerView.LJFF(i3, i2);
                    }
                }
            };
        }
        this.f7078m = iECPlayListener;
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.__res_0x7f04010d, R.attr.__res_0x7f0403e9, R.attr.__res_0x7f040481, R.attr.__res_0x7f040582, R.attr.__res_0x7f04062c, R.attr.__res_0x7f040838, R.attr.__res_0x7f040ef0});
            Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
            SimPlayerStrategyConfig.LJIIIIZZ.getClass();
            String string = typedArrayObtainStyledAttributes.getString(5);
            AVScene.Companion.getClass();
            if (string == null) {
                aVScene = AVScene.CONTENT_DEFAULT;
            } else {
                int i2 = 0;
                z = false;
                List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) string, new char[]{'#'}, false, 0, 6, (Object) null);
                Object objFirstOrNull = CollectionsKt___CollectionsKt.firstOrNull((List<? extends Object>) listSplit$default);
                if (objFirstOrNull == null || (orNull = CollectionsKt___CollectionsKt.getOrNull(listSplit$default, 1)) == null) {
                    aVScene = AVScene.CONTENT_DEFAULT;
                } else {
                    AVScene[] aVSceneArrValues = AVScene.values();
                    int length = aVSceneArrValues.length;
                    while (true) {
                        if (i2 < length) {
                            aVScene = aVSceneArrValues[i2];
                            if (Intrinsics.areEqual(aVScene.getTag(), objFirstOrNull) && Intrinsics.areEqual(aVScene.getSubTag(), orNull)) {
                                break;
                            } else {
                                i2++;
                            }
                        } else {
                            ECBaseExceptionMonitor eCBaseExceptionMonitor = ECBaseExceptionMonitor.INSTANCE;
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("AVScene#stringConvert2AVScene fail, can't parse AVScene from XML: ");
                            sb.append(string);
                            eCBaseExceptionMonitor.ensureNotReachHere(StringBuilderCache.release(sb));
                            aVScene = AVScene.CONTENT_DEFAULT;
                            break;
                        }
                    }
                }
            }
            boolean z2 = typedArrayObtainStyledAttributes.getBoolean(2, z);
            boolean z3 = typedArrayObtainStyledAttributes.getBoolean(1, z);
            boolean z4 = typedArrayObtainStyledAttributes.getBoolean(3, z);
            int integer = typedArrayObtainStyledAttributes.getInteger(6, z ? 1 : 0);
            SelectBitrateResolutionStrategy.Companion.getClass();
            SelectBitrateResolutionStrategy selectBitrateResolutionStrategy2 = SelectBitrateResolutionStrategy.map.get(Integer.valueOf(integer));
            SimPlayerStrategyConfig simPlayerStrategyConfig3 = new SimPlayerStrategyConfig(aVScene, z3, z2, z ? 1 : 0, z4, selectBitrateResolutionStrategy2 == null ? SelectBitrateResolutionStrategy.DEFAULT : selectBitrateResolutionStrategy2, typedArrayObtainStyledAttributes.getBoolean(4, z), typedArrayObtainStyledAttributes.getBoolean(z ? 1 : 0, z), 8, null);
            this.k = simPlayerStrategyConfig3;
            boolean z5 = simPlayerStrategyConfig3.LIZIZ;
            this.i = new C20180513qy(this);
            if (!z5) {
                ensurePlayerReady();
            }
            typedArrayObtainStyledAttributes.recycle();
        } else {
            if (simPlayerStrategyConfig2 == null) {
                z = false;
                simPlayerStrategyConfig2 = new SimPlayerStrategyConfig(null, false, false, 0, false, null, false, false, 255, null);
            }
            this.k = simPlayerStrategyConfig2;
            boolean z6 = simPlayerStrategyConfig2.LIZIZ;
            this.i = new C20180513qy(this);
            if (!z6) {
                ensurePlayerReady();
            }
        }
        IECVideoViewHelper videoViewHelper = getVideoViewHelper();
        if (videoViewHelper != null) {
            SimPlayerStrategyConfig simPlayerStrategyConfig4 = this.k;
            if (simPlayerStrategyConfig4 != null) {
                selectBitrateResolutionStrategy = simPlayerStrategyConfig4.LJFF;
            } else {
                selectBitrateResolutionStrategy = null;
            }
            videoViewHelper.LJI(selectBitrateResolutionStrategy == SelectBitrateResolutionStrategy.VIEW_SIZE_ADAPTION ? true : z);
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        CropParam cropParamLJ;
        FrameLayout.LayoutParams layoutParams;
        View childAt = getChildAt(0);
        if (childAt == null) {
            return;
        }
        ViewGroup.LayoutParams layoutParams2 = childAt.getLayoutParams();
        if ((layoutParams2 instanceof FrameLayout.LayoutParams) && (layoutParams = (FrameLayout.LayoutParams) layoutParams2) != null) {
            layoutParams.gravity = this.f;
        }
        super.onLayout(z, i, i2, i3, i4);
        IECVideoViewHelper videoViewHelper = getVideoViewHelper();
        if (videoViewHelper != null && (cropParamLJ = videoViewHelper.LJ()) != null) {
            childAt.layout((int) cropParamLJ.LIZLLL, (int) cropParamLJ.LIZ, (int) cropParamLJ.LIZIZ, (int) cropParamLJ.LIZJ);
        }
    }
}
