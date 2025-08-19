package com.bytedance.android.ug.expore.widget.guide;

import X.C0QSG;
import X.C0XNL;
import X.InterfaceC20176913qO;
import Y.ACListenerS53S0100000_16;
import Y.AConsumerS112S0100000_25;
import android.content.Context;
import android.graphics.SurfaceTexture;
import android.text.TextPaint;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.Surface;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.appcompat.widget.AppCompatButton;
import androidx.appcompat.widget.AppCompatTextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.ug.expore.widget.guide.TaskPageWidgetGuideLayout;
import com.bytedance.commerce.base.view.ViewKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener;
import com.ss.android.ugc.aweme.player.sdk.model.IResolution;
import com.ss.android.ugc.aweme.player.sdk.model.ManualResolution;
import com.ss.android.ugc.aweme.video.simplayer.ISimPlayer;
import com.ss.android.ugc.aweme.video.simplayer.ISimPlayerService;
import com.ss.android.ugc.playerkit.model.BarrageMaskData;
import com.ss.android.ugc.playerkit.model.MediaError;
import com.ss.android.ugc.playerkit.model.PlayerEvent;
import com.ss.android.ugc.playerkit.model.PlayerFirstFrameEvent;
import com.ss.android.ugc.playerkit.videoview.VideoSurfaceHolderImpl;
import defpackage.v2;
import io.reactivex.Observable;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS900S0100000_16;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes19.dex */
public final class TaskPageWidgetGuideLayout extends FrameLayout {
    public int a;
    public final int b;
    public View c;
    public FrameLayout d;
    public AppCompatButton e;
    public AppCompatTextView f;
    public AppCompatTextView g;
    public C0QSG h;
    public boolean i;
    public boolean j;
    public VideoSurfaceHolderImpl k;
    public ISimPlayer l;

    public final C0QSG getWidgetGuideLayoutListener() {
        return this.h;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        Observable<Unit> observableThrottleClick;
        ViewGroup.LayoutParams layoutParams;
        ViewGroup.LayoutParams layoutParams2;
        TextPaint paint;
        TextPaint paint2;
        super.onFinishInflate();
        LayoutInflater.from(getContext()).inflate(R.layout.__res_0x7f0d35ea, this);
        AppCompatTextView appCompatTextView = (AppCompatTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._32__res_0x7f0ac2f7);
        this.g = appCompatTextView;
        if (appCompatTextView != null && (paint2 = appCompatTextView.getPaint()) != null) {
            paint2.setFlags(8);
        }
        AppCompatTextView appCompatTextView2 = this.g;
        if (appCompatTextView2 != null && (paint = appCompatTextView2.getPaint()) != null) {
            paint.setAntiAlias(true);
        }
        AppCompatTextView appCompatTextView3 = this.g;
        if (appCompatTextView3 != null) {
            appCompatTextView3.setText(R.string.__res_0x7f1187e2);
        }
        AppCompatTextView appCompatTextView4 = this.g;
        if (appCompatTextView4 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(appCompatTextView4, new ACListenerS53S0100000_16(this, 23));
        }
        this.c = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.close);
        this.d = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._4az_res_0x7f0ac4cf);
        int screenWidth = UIUtils.getScreenWidth(getContext());
        int i = (screenWidth * 756) / 1124;
        FrameLayout frameLayout = this.d;
        if (frameLayout != null && (layoutParams2 = frameLayout.getLayoutParams()) != null) {
            layoutParams2.width = screenWidth;
        }
        FrameLayout frameLayout2 = this.d;
        if (frameLayout2 != null && (layoutParams = frameLayout2.getLayoutParams()) != null) {
            layoutParams.height = i;
        }
        FrameLayout frameLayout3 = this.d;
        if (frameLayout3 != null) {
            frameLayout3.requestLayout();
        }
        this.e = (AppCompatButton) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.r_g_res_0x7f0a785e);
        this.f = (AppCompatTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.desc);
        AppCompatButton appCompatButton = this.e;
        if (appCompatButton != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(appCompatButton, new ACListenerS53S0100000_16(this, 24));
        }
        View view = this.c;
        if (view != null && (observableThrottleClick = ViewKt.throttleClick(view, 1024L)) != null) {
            observableThrottleClick.subscribe(new AConsumerS112S0100000_25((Function1) new ALambdaS900S0100000_16(this, 15), 12));
        }
        ISimPlayer iSimPlayerCreatePlayer = ISimPlayerService.Companion.get().createPlayer();
        this.l = iSimPlayerCreatePlayer;
        if (iSimPlayerCreatePlayer != null) {
            iSimPlayerCreatePlayer.setLoop(false);
        }
        ISimPlayer iSimPlayer = this.l;
        if (iSimPlayer != null) {
            iSimPlayer.setOnUIPlayListener(new OnUIPlayListener() { // from class: X.0Y2D
                @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                public final /* synthetic */ OnUIPlayListener getWrapperedListener() {
                    return OnUIPlayListener.CC.$default$getWrapperedListener(this);
                }

                @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                public final /* synthetic */ void onBufferedPercent(String str, long j, int i2) {
                    OnUIPlayListener.CC.$default$onBufferedPercent(this, str, j, i2);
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
                public final /* synthetic */ void onFrameAboutToBeRendered(int i2, long j, long j2, Map map) {
                    OnUIPlayListener.CC.$default$onFrameAboutToBeRendered(this, i2, j, j2, map);
                }

                @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                public final /* synthetic */ void onManualResolutionChanged(String str, ManualResolution manualResolution, int i2) {
                    OnUIPlayListener.CC.$default$onManualResolutionChanged(this, str, manualResolution, i2);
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
                public final /* synthetic */ void onPlayCompleted(String str, int i2) {
                    OnUIPlayListener.CC.$default$onPlayCompleted(this, str, i2);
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
                public final /* synthetic */ void onPlayerInternalEvent(String str, int i2, JSONObject jSONObject) {
                    OnUIPlayListener.CC.$default$onPlayerInternalEvent(this, str, i2, jSONObject);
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
                public final /* synthetic */ void onRenderFirstFrame(String str, PlayerFirstFrameEvent playerFirstFrameEvent) {
                    OnUIPlayListener.CC.$default$onRenderFirstFrame(this, str, playerFirstFrameEvent);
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
                public final /* synthetic */ void onSeekStart(String str, int i2, float f) {
                    OnUIPlayListener.CC.$default$onSeekStart(this, str, i2, f);
                }

                @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                public final /* synthetic */ void onSpeedChanged(String str, float f) {
                    OnUIPlayListener.CC.$default$onSpeedChanged(this, str, f);
                }

                @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                public final /* synthetic */ void onVideoBitrateChanged(String str, IResolution iResolution, int i2) {
                    OnUIPlayListener.CC.$default$onVideoBitrateChanged(this, str, iResolution, i2);
                }

                @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                public final /* synthetic */ void onVideoSizeChanged(String str, int i2, int i3) {
                    OnUIPlayListener.CC.$default$onVideoSizeChanged(this, str, i2, i3);
                }

                @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                public final void onPlayCompleted(String str) {
                    C1117650f56.LIZ(this.a.a, "");
                    TaskPageWidgetGuideLayout taskPageWidgetGuideLayout = this.a;
                    taskPageWidgetGuideLayout.setStep((taskPageWidgetGuideLayout.a % taskPageWidgetGuideLayout.b) + 1);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("TaskPageWidgetGuideLayout simPlayer uiPlayListener ");
                    sb.append(str);
                    ALog.d("TaskPageWidgetGuideLayout", StringBuilderCache.release(sb));
                }
            });
        }
        FrameLayout frameLayout4 = this.d;
        if (frameLayout4 != null) {
            VideoSurfaceHolderImpl videoSurfaceHolderImplLJIIJ = VideoSurfaceHolderImpl.LJIIJ(frameLayout4, false);
            this.k = videoSurfaceHolderImplLJIIJ;
            videoSurfaceHolderImplLJIIJ.LJ(new InterfaceC20176913qO() { // from class: X.0f9C
                @Override // X.InterfaceC20176913qO
                public final void onSurfaceDestroyed() {
                    this.a.j = false;
                    ALog.d("TaskPageWidgetGuideLayout", "onSurfaceDestroyed is called.");
                }

                @Override // X.InterfaceC20176913qO
                public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
                    ALog.d("TaskPageWidgetGuideLayout", "onSurfaceTextureUpdated is called.");
                }

                @Override // X.InterfaceC20176913qO
                public final void onSurfaceDestroyed(InterfaceC20093313cu interfaceC20093313cu, Surface surface) {
                    onSurfaceDestroyed();
                }

                @Override // X.InterfaceC20176913qO
                public final void onSurfaceTextureUpdated(InterfaceC20093313cu interfaceC20093313cu, SurfaceTexture surfaceTexture) {
                    onSurfaceTextureUpdated(surfaceTexture);
                }

                @Override // X.InterfaceC20176913qO
                public final void onSurfaceTextureSizeChanged(int i2, int i3) {
                    ALog.d("TaskPageWidgetGuideLayout", "onSurfaceTextureSizeChanged is called.");
                }

                @Override // X.InterfaceC20176913qO
                public final void onSurfaceAvailable(int i2, int i3) {
                    Surface surface;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("onSurfaceAvailable is called, width=");
                    sb.append(i2);
                    sb.append(", height=");
                    sb.append(i3);
                    ALog.d("TaskPageWidgetGuideLayout", StringBuilderCache.release(sb));
                    TaskPageWidgetGuideLayout taskPageWidgetGuideLayout = this.a;
                    taskPageWidgetGuideLayout.j = true;
                    ISimPlayer iSimPlayer2 = taskPageWidgetGuideLayout.l;
                    if (iSimPlayer2 != null) {
                        VideoSurfaceHolderImpl videoSurfaceHolderImpl = taskPageWidgetGuideLayout.k;
                        if (videoSurfaceHolderImpl != null) {
                            surface = videoSurfaceHolderImpl.getSurface();
                        } else {
                            surface = null;
                        }
                        iSimPlayer2.setSurface(surface);
                    }
                    TaskPageWidgetGuideLayout taskPageWidgetGuideLayout2 = this.a;
                    if (taskPageWidgetGuideLayout2.a != -1) {
                        taskPageWidgetGuideLayout2.LIZ();
                    }
                }

                @Override // X.InterfaceC20176913qO
                public final void onSurfaceAvailable(InterfaceC20093313cu interfaceC20093313cu, Surface surface, int i2, int i3) {
                    onSurfaceAvailable(i2, i3);
                }

                @Override // X.InterfaceC20176913qO
                public final void onSurfaceTextureSizeChanged(InterfaceC20093313cu interfaceC20093313cu, Surface surface, int i2, int i3) {
                    onSurfaceTextureSizeChanged(i2, i3);
                }
            });
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x00f3  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x018b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ() {
        /*
            Method dump skipped, instructions count: 410
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.ug.expore.widget.guide.TaskPageWidgetGuideLayout.LIZ():void");
    }

    public final void setUserTipsVisibility(boolean z) {
        this.i = z;
    }

    public final void setWidgetGuideLayoutListener(C0QSG c0qsg) {
        this.h = c0qsg;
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
                CatcherTrace.reportThrowable(e, "c.b.a.ug.exp.w.gu.TaskPageWidgetGuideLayout", "com_bytedance_android_ug_expore_widget_guide_TaskPageWidgetGuideLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x00c4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void setStep(int r13) {
        /*
            r12 = this;
            int r0 = r12.a
            if (r0 == r13) goto Lc3
            r12.a = r13
            X.0QSG r0 = r12.h
            if (r0 == 0) goto Ld
            r0.LIZ(r13)
        Ld:
            r12.LIZ()
            kotlin.Lazy r0 = com.bytedance.android.ug.expore.widget.guide.TaskPageWidgetGuideResManager.LIZ
            int r6 = r12.a
            java.lang.String r2 = "task_page_widget_guide_video"
            boolean r0 = com.ss.android.ugc.aweme.utils.GeckoUtils.checkIsExists(r2)
            java.lang.String r5 = "checkGuideVideoUriOnline = "
            java.lang.String r4 = "TaskPageWidgetGuideResManager"
            if (r0 == 0) goto Lc4
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            r1.append(r5)
            r1.append(r6)
            java.lang.String r0 = " from gecko"
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.ss.android.agilelogger.ALog.i(r4, r0)
            kotlin.Lazy r0 = com.bytedance.android.ug.expore.widget.guide.TaskPageWidgetGuideResManager.LIZ
            java.lang.Object r0 = r0.getValue()
            java.lang.String r0 = (java.lang.String) r0
            java.lang.String r7 = com.ss.android.ugc.aweme.utils.GeckoUtils.getChannelPath(r0, r2)
            java.io.File r2 = new java.io.File
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            r0 = 0
            java.lang.String r0 = com.bytedance.android.ug.expore.widget.guide.TaskPageWidgetGuideResManager.LIZ(r0)
            java.lang.String r0 = com.bytedance.android.ug.expore.widget.guide.TaskPageWidgetGuideResManager.LIZJ(r6, r0)
            r1.append(r0)
            java.lang.String r3 = ".mp4"
            r1.append(r3)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r2.<init>(r7, r0)
            boolean r0 = r2.exists()
            if (r0 != 0) goto L88
            java.io.File r2 = new java.io.File
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            r0 = 1
            java.lang.String r0 = com.bytedance.android.ug.expore.widget.guide.TaskPageWidgetGuideResManager.LIZ(r0)
            java.lang.String r0 = com.bytedance.android.ug.expore.widget.guide.TaskPageWidgetGuideResManager.LIZJ(r6, r0)
            r1.append(r0)
            r1.append(r3)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r2.<init>(r7, r0)
            boolean r0 = r2.exists()
            if (r0 == 0) goto Lc4
        L88:
            java.lang.String r4 = "offline"
        L8a:
            int r0 = r12.a
            java.lang.String r3 = java.lang.String.valueOf(r0)
            java.lang.String r0 = "currentStep"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            java.lang.String r2 = "task_page_widget"
            java.lang.String r5 = "dylite_app_widget_guide_dialog_show"
            com.ss.android.ugc.aweme.app.event.EventMapBuilder r1 = com.ss.android.ugc.aweme.app.event.EventMapBuilder.newBuilder()
            java.lang.String r0 = "load_type"
            r1.appendParam(r0, r4)
            java.lang.String r0 = "current_step"
            r1.appendParam(r0, r3)
            java.lang.String r0 = "enter_from"
            r1.appendParam(r0, r2)
            java.util.Map r6 = r1.builder()
            java.lang.String r7 = "com.bytedance.android.ug.expore.widget.mob.AppWidgetMonitorUtils"
            java.lang.String r8 = "com.bytedance.android.ug.expore.widget.mob.AppWidgetMonitorUtils"
            java.lang.String r9 = "mobAppWidgetGuideDialogShow"
            java.lang.String r10 = "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V"
            java.lang.String r11 = "0"
            com.ss.android.ugc.aweme.common.TrackerAttributionWrapper.mobClickHelperOnEventV3(r5, r6, r7, r8, r9, r10, r11)
            long r0 = android.os.SystemClock.elapsedRealtime()
            X.C1117710f5C.LIZ = r0
        Lc3:
            return
        Lc4:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            r1.append(r5)
            r1.append(r6)
            java.lang.String r0 = " no gecko"
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.ss.android.agilelogger.ALog.i(r4, r0)
            java.lang.String r4 = "online"
            goto L8a
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.ug.expore.widget.guide.TaskPageWidgetGuideLayout.setStep(int):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TaskPageWidgetGuideLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = -1;
        this.b = 4;
        setBackgroundColor(0);
    }
}
