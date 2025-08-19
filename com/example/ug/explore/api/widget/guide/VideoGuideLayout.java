package com.example.ug.explore.api.widget.guide;

import X.C0XNL;
import X.C1119690f8O;
import X.C1119700f8P;
import X.InterfaceC20089313cG;
import X.InterfaceC20176913qO;
import X.InterfaceC298280Bfr;
import Y.ACListenerS43S0100000_6;
import Y.AConsumerS112S0100000_25;
import android.content.Context;
import android.graphics.Outline;
import android.graphics.Rect;
import android.graphics.SurfaceTexture;
import android.text.TextPaint;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.Surface;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewOutlineProvider;
import android.widget.FrameLayout;
import androidx.appcompat.widget.AppCompatButton;
import androidx.appcompat.widget.AppCompatTextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.commerce.base.string.StringUtilKt;
import com.bytedance.commerce.base.view.ViewKt;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.common.wschannel.utils.Utils;
import com.bytedance.memoryx.StringBuilderCache;
import com.example.ug.explore.api.widget.guide.VideoGuideLayout;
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
import com.ss.android.ugc.playerkit.model.PrepareData;
import com.ss.android.ugc.playerkit.videoview.VideoSurfaceHolderImpl;
import defpackage.v2;
import io.reactivex.Observable;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS856S0100000_25;
import kotlin.jvm.internal.ALambdaS890S0100000_6;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes19.dex */
public final class VideoGuideLayout extends FrameLayout {
    public final C1119690f8O a;
    public int b;
    public final Lazy c;
    public View d;
    public FrameLayout e;
    public AppCompatButton f;
    public AppCompatTextView g;
    public AppCompatTextView h;
    public AppCompatTextView i;
    public AppCompatTextView j;
    public final InterfaceC298280Bfr k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public VideoSurfaceHolderImpl f8161m;
    public ISimPlayer n;

    public final C1119690f8O getConfig() {
        return this.a;
    }

    public final int getCurrentStep$ug_explore_api_release() {
        return this.b;
    }

    public final int getStepCount() {
        return ((Number) this.c.getValue()).intValue();
    }

    public final void LIZ() {
        C1119700f8P c1119700f8P = this.a.LIZJ.get(this.b - 1);
        AppCompatTextView appCompatTextView = this.g;
        if (appCompatTextView != null) {
            appCompatTextView.setText(c1119700f8P.LIZ);
        }
        AppCompatTextView appCompatTextView2 = this.h;
        if (appCompatTextView2 != null) {
            appCompatTextView2.setText(c1119700f8P.LIZIZ);
        }
        AppCompatTextView appCompatTextView3 = this.i;
        if (appCompatTextView3 != null) {
            appCompatTextView3.setText(c1119700f8P.LIZJ);
        }
        if (c1119700f8P.LIZLLL.length() > 0) {
            AppCompatTextView appCompatTextView4 = this.j;
            if (appCompatTextView4 != null) {
                appCompatTextView4.setVisibility(0);
            }
            AppCompatTextView appCompatTextView5 = this.j;
            if (appCompatTextView5 != null) {
                appCompatTextView5.setText(c1119700f8P.LIZLLL);
            }
        } else {
            AppCompatTextView appCompatTextView6 = this.j;
            if (appCompatTextView6 != null) {
                appCompatTextView6.setVisibility(8);
            }
        }
        LIZIZ(this.b);
        int i = this.b;
        AppCompatButton appCompatButton = this.f;
        if (appCompatButton != null) {
            if (i != this.a.LIZJ.size()) {
                this.a.getClass();
                appCompatButton.setBackgroundResource(R.drawable.__res_0x7f087367);
                appCompatButton.setTextColor(-119723);
                appCompatButton.setText(R.string.__res_0x7f1187da);
            } else {
                appCompatButton.setBackgroundResource(R.drawable.__res_0x7f087368);
                appCompatButton.setTextColor(-1);
                appCompatButton.setText(R.string.__res_0x7f1187db);
            }
            if (StringUtilKt.isNotNullOrEmpty(this.a.LJIIIIZZ)) {
                appCompatButton.setText(this.a.LJIIIIZZ);
            }
        }
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        final int screenWidth;
        final int iIntValue;
        Observable<Unit> observableThrottleClick;
        ViewGroup.LayoutParams layoutParams;
        ViewGroup.LayoutParams layoutParams2;
        TextPaint paint;
        TextPaint paint2;
        super.onFinishInflate();
        LayoutInflater.from(getContext()).inflate(R.layout.__res_0x7f0d43ed, this);
        AppCompatTextView appCompatTextView = (AppCompatTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._32__res_0x7f0ac2f7);
        this.j = appCompatTextView;
        if (appCompatTextView != null && (paint2 = appCompatTextView.getPaint()) != null) {
            paint2.setFlags(8);
        }
        AppCompatTextView appCompatTextView2 = this.j;
        if (appCompatTextView2 != null && (paint = appCompatTextView2.getPaint()) != null) {
            paint.setAntiAlias(true);
        }
        AppCompatTextView appCompatTextView3 = this.j;
        if (appCompatTextView3 != null) {
            appCompatTextView3.setText(R.string.__res_0x7f1187e2);
        }
        AppCompatTextView appCompatTextView4 = this.j;
        if (appCompatTextView4 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(appCompatTextView4, new ACListenerS43S0100000_6(this, 352));
        }
        this.d = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.close);
        this.e = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._4az_res_0x7f0ac4cf);
        Integer num = this.a.LJFF;
        if (num != null) {
            screenWidth = num.intValue();
        } else {
            screenWidth = UIUtils.getScreenWidth(getContext());
        }
        Integer num2 = this.a.LJI;
        if (num2 != null) {
            iIntValue = num2.intValue();
        } else {
            iIntValue = (screenWidth * 756) / 1124;
        }
        FrameLayout frameLayout = this.e;
        if (frameLayout != null && (layoutParams2 = frameLayout.getLayoutParams()) != null) {
            layoutParams2.width = screenWidth;
        }
        FrameLayout frameLayout2 = this.e;
        if (frameLayout2 != null && (layoutParams = frameLayout2.getLayoutParams()) != null) {
            layoutParams.height = iIntValue;
        }
        Float f = this.a.LJIIIZ;
        if (f != null) {
            FrameLayout frameLayout3 = this.e;
            if (frameLayout3 != null) {
                frameLayout3.setClipToOutline(true);
            }
            FrameLayout frameLayout4 = this.e;
            if (frameLayout4 != null) {
                final float fFloatValue = f.floatValue();
                frameLayout4.setOutlineProvider(new ViewOutlineProvider(fFloatValue, screenWidth, iIntValue) { // from class: X.0LsN
                    public final float LIZ;
                    public final int LIZIZ;
                    public final int LIZJ;

                    @Override // android.view.ViewOutlineProvider
                    public final void getOutline(View view, Outline outline) {
                        Intrinsics.checkNotNullParameter(view, "view");
                        Intrinsics.checkNotNullParameter(outline, "outline");
                        outline.setRoundRect(new Rect(0, 0, this.LIZIZ, this.LIZJ), this.LIZ);
                    }

                    {
                        this.LIZ = fFloatValue;
                        this.LIZIZ = screenWidth;
                        this.LIZJ = iIntValue;
                    }
                });
            }
        }
        FrameLayout frameLayout5 = this.e;
        if (frameLayout5 != null) {
            frameLayout5.requestLayout();
        }
        this.f = (AppCompatButton) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.r_g_res_0x7f0a785e);
        this.g = (AppCompatTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.title);
        this.h = (AppCompatTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.uun);
        AppCompatTextView appCompatTextView5 = (AppCompatTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.desc);
        this.i = appCompatTextView5;
        if (this.a.LJII && appCompatTextView5 != null) {
            appCompatTextView5.setVisibility(8);
        }
        AppCompatButton appCompatButton = this.f;
        if (appCompatButton != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(appCompatButton, new ACListenerS43S0100000_6(this, 353));
        }
        View view = this.d;
        if (view != null && (observableThrottleClick = ViewKt.throttleClick(view, 1024L)) != null) {
            observableThrottleClick.subscribe(new AConsumerS112S0100000_25((Function1) new ALambdaS890S0100000_6(this, 664), 21));
        }
        ISimPlayer iSimPlayerCreatePlayer = ISimPlayerService.Companion.get().createPlayer();
        this.n = iSimPlayerCreatePlayer;
        if (iSimPlayerCreatePlayer != null) {
            iSimPlayerCreatePlayer.setLoop(false);
        }
        ISimPlayer iSimPlayer = this.n;
        if (iSimPlayer != null) {
            iSimPlayer.setOnUIPlayListener(new OnUIPlayListener() { // from class: X.0Y2j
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
                public final /* synthetic */ void onPlayProgressChange(float f2) {
                    OnUIPlayListener.CC.$default$onPlayProgressChange(this, f2);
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
                public final /* synthetic */ void onSeekStart(String str, int i, float f2) {
                    OnUIPlayListener.CC.$default$onSeekStart(this, str, i, f2);
                }

                @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                public final /* synthetic */ void onSpeedChanged(String str, float f2) {
                    OnUIPlayListener.CC.$default$onSpeedChanged(this, str, f2);
                }

                @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                public final /* synthetic */ void onVideoBitrateChanged(String str, IResolution iResolution, int i) {
                    OnUIPlayListener.CC.$default$onVideoBitrateChanged(this, str, iResolution, i);
                }

                @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                public final /* synthetic */ void onVideoSizeChanged(String str, int i, int i2) {
                    OnUIPlayListener.CC.$default$onVideoSizeChanged(this, str, i, i2);
                }

                @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                public final void onPlayCompleted(String str) {
                    VideoGuideLayout videoGuideLayout = this.a;
                    InterfaceC298280Bfr interfaceC298280Bfr = videoGuideLayout.k;
                    if (interfaceC298280Bfr != null) {
                        interfaceC298280Bfr.onPlayCompleted(videoGuideLayout.b);
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("VideoGuideLayout simPlayer uiPlayListener ");
                    sb.append(str);
                    ALog.d("VideoGuideLayout", StringBuilderCache.release(sb));
                    this.a.getConfig().getClass();
                    VideoGuideLayout videoGuideLayout2 = this.a;
                    videoGuideLayout2.LIZIZ(videoGuideLayout2.b);
                }
            });
        }
        FrameLayout frameLayout6 = this.e;
        if (frameLayout6 != null) {
            VideoSurfaceHolderImpl videoSurfaceHolderImplLJIIJ = VideoSurfaceHolderImpl.LJIIJ(frameLayout6, false);
            this.f8161m = videoSurfaceHolderImplLJIIJ;
            videoSurfaceHolderImplLJIIJ.LJ(new InterfaceC20176913qO() { // from class: X.0f9B
                @Override // X.InterfaceC20176913qO
                public final void onSurfaceDestroyed() {
                    this.a.l = false;
                    ALog.d("VideoGuideLayout", "onSurfaceDestroyed is called.");
                }

                @Override // X.InterfaceC20176913qO
                public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
                    ALog.d("VideoGuideLayout", "onSurfaceTextureUpdated is called.");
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
                public final void onSurfaceTextureSizeChanged(int i, int i2) {
                    ALog.d("VideoGuideLayout", "onSurfaceTextureSizeChanged is called.");
                }

                @Override // X.InterfaceC20176913qO
                public final void onSurfaceAvailable(int i, int i2) {
                    Surface surface;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("onSurfaceAvailable is called, width=");
                    sb.append(i);
                    sb.append(", height=");
                    sb.append(i2);
                    ALog.d("VideoGuideLayout", StringBuilderCache.release(sb));
                    VideoGuideLayout videoGuideLayout = this.a;
                    videoGuideLayout.l = true;
                    ISimPlayer iSimPlayer2 = videoGuideLayout.n;
                    if (iSimPlayer2 != null) {
                        VideoSurfaceHolderImpl videoSurfaceHolderImpl = videoGuideLayout.f8161m;
                        if (videoSurfaceHolderImpl != null) {
                            surface = videoSurfaceHolderImpl.getSurface();
                        } else {
                            surface = null;
                        }
                        iSimPlayer2.setSurface(surface);
                    }
                    VideoGuideLayout videoGuideLayout2 = this.a;
                    if (videoGuideLayout2.b != -1) {
                        videoGuideLayout2.LIZ();
                    }
                }

                @Override // X.InterfaceC20176913qO
                public final void onSurfaceAvailable(InterfaceC20093313cu interfaceC20093313cu, Surface surface, int i, int i2) {
                    onSurfaceAvailable(i, i2);
                }

                @Override // X.InterfaceC20176913qO
                public final void onSurfaceTextureSizeChanged(InterfaceC20093313cu interfaceC20093313cu, Surface surface, int i, int i2) {
                    onSurfaceTextureSizeChanged(i, i2);
                }
            });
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
                }
            } catch (Exception unused) {
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setStep(int i) {
        if (this.b != i && i <= this.a.LIZJ.size() && i >= 1) {
            int i2 = this.b;
            this.b = i;
            InterfaceC298280Bfr interfaceC298280Bfr = this.k;
            if (interfaceC298280Bfr != null) {
                interfaceC298280Bfr.LIZLLL(i2, i, null);
            }
            LIZ();
        }
    }

    public final void LIZIZ(int i) {
        Surface surface;
        if (this.l) {
            String str = this.a.LIZJ.get(i - 1).LJ;
            PrepareData prepareData = new PrepareData(str);
            prepareData.LJI = Utils.md5(str);
            prepareData.LJJJLL = "task_page_widget_guide";
            prepareData.LJIIIIZZ = new InterfaceC20089313cG() { // from class: X.0f9E
                @Override // X.InterfaceC20089313cG
                public final String getFirstFrameKey() {
                    return null;
                }

                @Override // X.InterfaceC20089313cG
                public final String getPrepareKey() {
                    return null;
                }

                @Override // X.InterfaceC20089313cG
                public final /* synthetic */ boolean isConfigEquals(InterfaceC20089313cG interfaceC20089313cG) {
                    return C20084313bS.LIZ(this, interfaceC20089313cG);
                }

                @Override // X.InterfaceC20089313cG
                public final boolean isLoop() {
                    return false;
                }

                @Override // X.InterfaceC20089313cG
                public final boolean isPlayLoop() {
                    return false;
                }
            };
            ISimPlayer iSimPlayer = this.n;
            if (iSimPlayer != null) {
                iSimPlayer.prepare(prepareData);
            }
            ISimPlayer iSimPlayer2 = this.n;
            if (iSimPlayer2 != null) {
                VideoSurfaceHolderImpl videoSurfaceHolderImpl = this.f8161m;
                if (videoSurfaceHolderImpl != null) {
                    surface = videoSurfaceHolderImpl.getSurface();
                } else {
                    surface = null;
                }
                iSimPlayer2.setSurface(surface);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VideoGuideLayout(Context context, C1119690f8O config) {
        super(context, null);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(config, "config");
        this.a = config;
        this.b = -1;
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS856S0100000_25(this, 92));
        this.k = config.LJ;
        setBackgroundColor(0);
    }
}
