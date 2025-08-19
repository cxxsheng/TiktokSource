package com.ss.android.ugc.aweme.closefriends.widget.guide;

import X.C0XNL;
import X.C1120260f9J;
import X.InterfaceC20176913qO;
import X.InterfaceC550620Lbt;
import Y.ACListenerS50S0100000_13;
import Y.AConsumerS112S0100000_25;
import android.content.Context;
import android.graphics.SurfaceTexture;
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
import com.bytedance.commerce.base.view.ViewKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.common.wschannel.utils.Utils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.closefriends.experiment.CFWidgetGuideTextSettings;
import com.ss.android.ugc.aweme.closefriends.widget.guide.CloseFriendsWidgetGuideLayout;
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
import com.xiaomi.mipush.sdk.MiPushMessage;
import defpackage.v2;
import io.reactivex.Observable;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS897S0100000_13;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes19.dex */
public final class CloseFriendsWidgetGuideLayout extends FrameLayout {
    public int a;
    public final int b;
    public View c;
    public FrameLayout d;
    public AppCompatButton e;
    public AppCompatTextView f;
    public AppCompatTextView g;
    public AppCompatTextView h;
    public InterfaceC550620Lbt i;
    public boolean j;
    public VideoSurfaceHolderImpl k;
    public ISimPlayer l;

    public final InterfaceC550620Lbt getWidgetGuideLayoutListener() {
        return this.i;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
    }

    public final void LIZ() {
        Surface surface;
        AppCompatTextView appCompatTextView = this.f;
        if (appCompatTextView != null) {
            C1120260f9J[] c1120260f9JArr = CFWidgetGuideTextSettings.LIZ;
            appCompatTextView.setText(CFWidgetGuideTextSettings.LIZ(this.a, MiPushMessage.KEY_TITLE));
        }
        AppCompatTextView appCompatTextView2 = this.g;
        if (appCompatTextView2 != null) {
            C1120260f9J[] c1120260f9JArr2 = CFWidgetGuideTextSettings.LIZ;
            appCompatTextView2.setText(CFWidgetGuideTextSettings.LIZ(this.a, "subTitle"));
        }
        AppCompatTextView appCompatTextView3 = this.h;
        if (appCompatTextView3 != null) {
            C1120260f9J[] c1120260f9JArr3 = CFWidgetGuideTextSettings.LIZ;
            appCompatTextView3.setText(CFWidgetGuideTextSettings.LIZ(this.a, "desc"));
        }
        int i = this.a;
        if (this.j) {
            String strLIZJ = CloseFriendsWidgetGuideResManager.LIZJ(i);
            PrepareData prepareData = new PrepareData(strLIZJ);
            prepareData.LJI = Utils.md5(strLIZJ);
            prepareData.LJJJLL = "close_friends_guide";
            ISimPlayer iSimPlayer = this.l;
            if (iSimPlayer != null) {
                iSimPlayer.prepare(prepareData);
            }
            ISimPlayer iSimPlayer2 = this.l;
            if (iSimPlayer2 != null) {
                VideoSurfaceHolderImpl videoSurfaceHolderImpl = this.k;
                if (videoSurfaceHolderImpl != null) {
                    surface = videoSurfaceHolderImpl.getSurface();
                } else {
                    surface = null;
                }
                iSimPlayer2.setSurface(surface);
            }
        }
        int i2 = this.a;
        AppCompatButton appCompatButton = this.e;
        if (appCompatButton != null) {
            if (i2 == 4) {
                appCompatButton.setBackgroundResource(R.drawable.__res_0x7f081da7);
                appCompatButton.setTextColor(-1);
                appCompatButton.setText(R.string.__res_0x7f112d04);
            } else {
                appCompatButton.setBackgroundResource(R.drawable.__res_0x7f081da6);
                appCompatButton.setTextColor(-119723);
                appCompatButton.setText(R.string.__res_0x7f112d02);
            }
        }
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        Observable<Unit> observableThrottleClick;
        ViewGroup.LayoutParams layoutParams;
        ViewGroup.LayoutParams layoutParams2;
        super.onFinishInflate();
        LayoutInflater.from(getContext()).inflate(R.layout.__res_0x7f0d1023, this);
        this.c = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.close);
        this.d = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._4az_res_0x7f0ac4cf);
        int screenWidth = UIUtils.getScreenWidth(getContext());
        int i = (screenWidth * 816) / 1124;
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
        this.f = (AppCompatTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.title);
        this.g = (AppCompatTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.uun);
        this.h = (AppCompatTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.desc);
        AppCompatButton appCompatButton = this.e;
        if (appCompatButton != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(appCompatButton, new ACListenerS50S0100000_13(this, 50));
        }
        View view = this.c;
        if (view != null && (observableThrottleClick = ViewKt.throttleClick(view, 1024L)) != null) {
            observableThrottleClick.subscribe(new AConsumerS112S0100000_25((Function1) new ALambdaS897S0100000_13(this, 104), 36));
        }
        ISimPlayer iSimPlayerCreatePlayer = ISimPlayerService.Companion.get().createPlayer();
        this.l = iSimPlayerCreatePlayer;
        if (iSimPlayerCreatePlayer != null) {
            iSimPlayerCreatePlayer.setLoop(true);
        }
        ISimPlayer iSimPlayer = this.l;
        if (iSimPlayer != null) {
            iSimPlayer.setOnUIPlayListener(new OnUIPlayListener() { // from class: X.0Xwt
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
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("CloseFriendsWidgetGuideLayout simPlayer uiPlayListener ");
                    sb.append(str);
                    C1119880f8h.LIZIZ(StringBuilderCache.release(sb));
                }
            });
        }
        FrameLayout frameLayout4 = this.d;
        if (frameLayout4 != null) {
            VideoSurfaceHolderImpl videoSurfaceHolderImplLJIIJ = VideoSurfaceHolderImpl.LJIIJ(frameLayout4, false);
            this.k = videoSurfaceHolderImplLJIIJ;
            videoSurfaceHolderImplLJIIJ.LJ(new InterfaceC20176913qO() { // from class: X.0f9I
                @Override // X.InterfaceC20176913qO
                public final void onSurfaceTextureSizeChanged(int i2, int i3) {
                }

                @Override // X.InterfaceC20176913qO
                public final void onSurfaceTextureSizeChanged(InterfaceC20093313cu interfaceC20093313cu, Surface surface, int i2, int i3) {
                }

                @Override // X.InterfaceC20176913qO
                public final void onSurfaceTextureUpdated(InterfaceC20093313cu interfaceC20093313cu, SurfaceTexture surfaceTexture) {
                }

                @Override // X.InterfaceC20176913qO
                public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
                }

                @Override // X.InterfaceC20176913qO
                public final void onSurfaceDestroyed() {
                    this.a.j = false;
                    C1119880f8h.LIZIZ("onSurfaceDestroyed");
                }

                @Override // X.InterfaceC20176913qO
                public final void onSurfaceDestroyed(InterfaceC20093313cu interfaceC20093313cu, Surface surface) {
                    onSurfaceDestroyed();
                }

                @Override // X.InterfaceC20176913qO
                public final void onSurfaceAvailable(int i2, int i3) {
                    Surface surface;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("CloseFriendsWidgetGuideLayout onSurfaceAvailable width=");
                    sb.append(i2);
                    sb.append(",height=");
                    sb.append(i3);
                    C1119880f8h.LIZIZ(StringBuilderCache.release(sb));
                    CloseFriendsWidgetGuideLayout closeFriendsWidgetGuideLayout = this.a;
                    closeFriendsWidgetGuideLayout.j = true;
                    ISimPlayer iSimPlayer2 = closeFriendsWidgetGuideLayout.l;
                    if (iSimPlayer2 != null) {
                        VideoSurfaceHolderImpl videoSurfaceHolderImpl = closeFriendsWidgetGuideLayout.k;
                        if (videoSurfaceHolderImpl != null) {
                            surface = videoSurfaceHolderImpl.getSurface();
                        } else {
                            surface = null;
                        }
                        iSimPlayer2.setSurface(surface);
                    }
                    CloseFriendsWidgetGuideLayout closeFriendsWidgetGuideLayout2 = this.a;
                    if (closeFriendsWidgetGuideLayout2.a != -1) {
                        closeFriendsWidgetGuideLayout2.LIZ();
                    }
                }

                @Override // X.InterfaceC20176913qO
                public final void onSurfaceAvailable(InterfaceC20093313cu interfaceC20093313cu, Surface surface, int i2, int i3) {
                    onSurfaceAvailable(i2, i3);
                }
            });
        }
    }

    public final void setWidgetGuideLayoutListener(InterfaceC550620Lbt interfaceC550620Lbt) {
        this.i = interfaceC550620Lbt;
    }

    public final void setStep(int i) {
        if (this.a != i) {
            this.a = i;
            InterfaceC550620Lbt interfaceC550620Lbt = this.i;
            if (interfaceC550620Lbt != null) {
                interfaceC550620Lbt.LIZ(i);
            }
            LIZ();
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
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.clo.w.gu.CloseFriendsWidgetGuideLayout", "com_ss_android_ugc_aweme_closefriends_widget_guide_CloseFriendsWidgetGuideLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CloseFriendsWidgetGuideLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = -1;
        this.b = 4;
        setBackgroundColor(0);
    }
}
