package com.ss.android.ugc.aweme.longervideo.landscape.common;

import X.C02HO;
import X.C09FA;
import X.C1261570ipE;
import X.C2297808sf;
import X.C2298008sh;
import X.C2330508xw;
import X.C818860VxZ;
import X.C974250bLo;
import android.app.Dialog;
import android.graphics.SurfaceTexture;
import android.os.Build;
import android.os.Bundle;
import android.view.Surface;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.view.Window;
import android.widget.FrameLayout;
import androidx.lifecycle.ViewModelProvider;
import com.GlobalProxyLancet;
import com.bytedance.ies.abmock.SettingsManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.EnableUIActionAddFeMsgSetting;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.UIActionUtil;
import com.ss.android.ugc.aweme.longervideo.landscape.common.LandscapeTransitionDialog;
import com.ss.android.ugc.aweme.longervideo.landscape.home.activity.LandscapeFeedActivity;
import com.ss.android.ugc.aweme.longervideo.landscape.home.experiment.TransitionDeviceConfig;
import com.ss.android.ugc.aweme.longervideo.landscape.viewmodel.LandscapeActivityVM;
import com.ss.android.ugc.aweme.longervideo.model.LandscapeEnterPlayerParams;
import com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener;
import com.ss.android.ugc.aweme.player.sdk.model.IResolution;
import com.ss.android.ugc.aweme.player.sdk.model.ManualResolution;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.playerkit.model.BarrageMaskData;
import com.ss.android.ugc.playerkit.model.MediaError;
import com.ss.android.ugc.playerkit.model.PlayerEvent;
import com.ss.android.ugc.playerkit.model.PlayerFirstFrameEvent;
import com.ss.android.ugc.playerkit.videoview.KeepSurfaceTextureView;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;
import kotlin.jvm.internal.ALambdaS866S0100000_35;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONObject;

/* loaded from: classes38.dex */
public final class LandscapeTransitionDialog extends Dialog {
    public final LandscapeFeedActivity activity;
    public final C2330508xw activityStatusModel;
    public final LandscapeActivityVM activityViewModel;
    public ViewPropertyAnimator animator;
    public final Aweme aweme;
    public final LandscapeEnterPlayerParams enterPlayParams;
    public final boolean isEnter;
    public final boolean isPause;
    public final View.OnSystemUiVisibilityChangeListener observer;
    public Pair<Float, Float> scale;
    public View videoView;

    public void com_ss_android_ugc_aweme_longervideo_landscape_common_LandscapeTransitionDialog__hide$___twin___() {
        super.hide();
    }

    public void com_ss_android_ugc_aweme_longervideo_landscape_common_LandscapeTransitionDialog__onStart$___twin___() {
        INVOKESPECIAL_com_ss_android_ugc_aweme_longervideo_landscape_common_LandscapeTransitionDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(this);
    }

    @Override // android.app.Dialog
    public void hide() {
        com_ss_android_ugc_aweme_longervideo_landscape_common_LandscapeTransitionDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(this);
    }

    @Override // android.app.Dialog
    public void onStart() {
        com_ss_android_ugc_aweme_longervideo_landscape_common_LandscapeTransitionDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(this);
    }

    @Override // android.app.Dialog
    public void onStop() {
        com_ss_android_ugc_aweme_longervideo_landscape_common_LandscapeTransitionDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(this);
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        super.dismiss();
    }

    public void com_ss_android_ugc_aweme_longervideo_landscape_common_LandscapeTransitionDialog__onStop$___twin___() {
        super.onStop();
        ViewPropertyAnimator viewPropertyAnimator = this.animator;
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.cancel();
        }
        this.animator = null;
    }

    private final void enter() {
        View view;
        Pair<Float, Float> pair = this.scale;
        if (pair == null || (view = this.videoView) == null) {
            return;
        }
        float fFloatValue = pair.getFirst().floatValue();
        float fFloatValue2 = pair.getSecond().floatValue();
        ViewPropertyAnimator viewPropertyAnimatorWithEndAction = view.animate().scaleX(fFloatValue).scaleY(fFloatValue2).rotation(0.0f).setDuration(300L).withStartAction(new Runnable() { // from class: X.15vq
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.activityStatusModel.n.postValue(Boolean.TRUE);
            }
        }).withEndAction(new Runnable() { // from class: X.15vr
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.activityStatusModel.n.postValue(Boolean.FALSE);
            }
        });
        Intrinsics.checkNotNullExpressionValue(viewPropertyAnimatorWithEndAction, "withEndAction(...)");
        this.animator = viewPropertyAnimatorWithEndAction;
        viewPropertyAnimatorWithEndAction.start();
    }

    private final void exit() {
        View view;
        float f;
        Pair<Float, Float> pair = this.scale;
        if (pair == null || (view = this.videoView) == null) {
            return;
        }
        pair.getFirst().floatValue();
        pair.getSecond().floatValue();
        LandscapeFeedActivity activity = this.activity;
        Runnable runnable = new Runnable() { // from class: X.15vs
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.activityStatusModel.r.postValue(Boolean.TRUE);
            }
        };
        Runnable runnable2 = new Runnable() { // from class: X.15vt
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.activityStatusModel.r.postValue(Boolean.FALSE);
            }
        };
        Intrinsics.checkNotNullParameter(activity, "activity");
        ViewPropertyAnimator viewPropertyAnimatorScaleY = view.animate().scaleX(1.0f).scaleY(1.0f);
        if (activity.getWindowManager().getDefaultDisplay().getRotation() == 3) {
            f = 90.0f;
        } else {
            f = -90.0f;
        }
        ViewPropertyAnimator duration = viewPropertyAnimatorScaleY.rotation(f).withStartAction(runnable).withEndAction(runnable2).setDuration(250L);
        this.animator = duration;
        if (duration != null) {
            duration.start();
        }
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_longervideo_landscape_common_LandscapeTransitionDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(Dialog dialog) {
        if (EnableUIActionAddFeMsgSetting.enable) {
            UIActionUtil.INSTANCE.callStartDialog(dialog);
        }
        super.onStart();
    }

    public static void com_ss_android_ugc_aweme_longervideo_landscape_common_LandscapeTransitionDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(LandscapeTransitionDialog landscapeTransitionDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(landscapeTransitionDialog, false);
        }
        landscapeTransitionDialog.com_ss_android_ugc_aweme_longervideo_landscape_common_LandscapeTransitionDialog__hide$___twin___();
    }

    public static void com_ss_android_ugc_aweme_longervideo_landscape_common_LandscapeTransitionDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(LandscapeTransitionDialog landscapeTransitionDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(landscapeTransitionDialog, true);
        }
        landscapeTransitionDialog.com_ss_android_ugc_aweme_longervideo_landscape_common_LandscapeTransitionDialog__onStart$___twin___();
    }

    public static void com_ss_android_ugc_aweme_longervideo_landscape_common_LandscapeTransitionDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(LandscapeTransitionDialog landscapeTransitionDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(landscapeTransitionDialog, false);
        }
        landscapeTransitionDialog.com_ss_android_ugc_aweme_longervideo_landscape_common_LandscapeTransitionDialog__onStop$___twin___();
    }

    public final void onSurfaceTextureAvailable(Surface surface) {
        C09FA.LIZJ();
        this.activityViewModel.LLIIJLIL().setSurface(surface);
        this.activityViewModel.LLIIJLIL().resume();
        this.activityViewModel.LLIIJLIL().setOnUIPlayListener(new OnUIPlayListener() { // from class: X.0Xxt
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
            public final /* synthetic */ void onPlayCompleted(String str) {
                OnUIPlayListener.CC.$default$onPlayCompleted(this, str);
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

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final void onResumePlay(String str) {
                OnUIPlayListener.CC.$default$onResumePlay(this, str);
                C09FA.LIZIZ(this.a.activityViewModel.g1);
                C09FA.LJIILIIL = true;
            }
        });
        if (this.isPause) {
            this.activityViewModel.LLIIJLIL().pause();
        }
        if (this.isEnter) {
            enter();
        } else {
            exit();
        }
        C09FA.LIZLLL();
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        boolean z;
        float f;
        float f2;
        float f3;
        float f4;
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
        super.onCreate(bundle);
        Window window = getWindow();
        if (window != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setFlags(window, 8, 8);
        }
        setContentView(R.layout.__res_0x7f0d233e);
        final KeepSurfaceTextureView keepSurfaceTextureView = (KeepSurfaceTextureView) findViewById(R.id._05v_res_0x7f0ab07b);
        if (keepSurfaceTextureView != null) {
            this.videoView = keepSurfaceTextureView;
            Window window2 = getWindow();
            if (window2 != null && (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window2)) != null) {
                viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView.setOnSystemUiVisibilityChangeListener(this.observer);
            }
            LandscapeEnterPlayerParams params = this.enterPlayParams;
            Aweme aweme = this.aweme;
            LandscapeFeedActivity activity = this.activity;
            boolean z2 = this.isEnter;
            Intrinsics.checkNotNullParameter(params, "params");
            Intrinsics.checkNotNullParameter(aweme, "aweme");
            Intrinsics.checkNotNullParameter(activity, "activity");
            if (activity.getWindowManager().getDefaultDisplay().getRotation() == 3) {
                z = true;
            } else {
                z = false;
            }
            ViewGroup.LayoutParams layoutParams = keepSurfaceTextureView.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
            layoutParams2.width = params.a;
            layoutParams2.height = params.b;
            C2298008sh c2298008shLIZ = C2297808sf.LIZ(activity, aweme);
            float fLIZ = C02HO.LIZ(c2298008shLIZ.LIZ / params.a, AFLambdaS317S0000000_19.get$arr$(761));
            float fLIZ2 = C02HO.LIZ(c2298008shLIZ.LIZIZ / params.b, AFLambdaS317S0000000_19.get$arr$(762));
            C2298008sh c2298008shLIZIZ = C2297808sf.LIZIZ(activity);
            float f5 = (c2298008shLIZIZ.LIZ - c2298008shLIZ.LIZ) / 2.0f;
            float f6 = (c2298008shLIZIZ.LIZIZ - c2298008shLIZ.LIZIZ) / 2.0f;
            int[] iArr = params.c;
            int i = iArr[0];
            int i2 = iArr[1];
            if (z2) {
                keepSurfaceTextureView.setScaleX(1.0f);
                keepSurfaceTextureView.setScaleY(1.0f);
                if (z) {
                    keepSurfaceTextureView.setRotation(90.0f);
                    int i3 = c2298008shLIZIZ.LIZ;
                    float f7 = i;
                    f2 = ((((i3 - i2) - f5) + (f7 * fLIZ)) - (f6 * fLIZ)) / ((fLIZ * fLIZ2) + 1);
                    f = ((f2 * fLIZ2) + f6) - f7;
                    f3 = (i3 - (i2 + f2)) - f;
                    f4 = (f7 + f) - f2;
                } else {
                    keepSurfaceTextureView.setRotation(-90.0f);
                    int i4 = c2298008shLIZIZ.LIZIZ;
                    float f8 = i2;
                    f = (((i4 - i) - ((f5 - f8) * fLIZ2)) - f6) / ((fLIZ * fLIZ2) + 1);
                    f2 = ((f * fLIZ) + f5) - f8;
                    f3 = (f8 + f2) - f;
                    f4 = (i4 - (i + f)) - f2;
                }
            } else {
                keepSurfaceTextureView.setScaleX(fLIZ);
                keepSurfaceTextureView.setScaleY(fLIZ2);
                keepSurfaceTextureView.setRotation(0.0f);
                if (z) {
                    int i32 = c2298008shLIZIZ.LIZ;
                    float f72 = i;
                    f2 = ((((i32 - i2) - f5) + (f72 * fLIZ)) - (f6 * fLIZ)) / ((fLIZ * fLIZ2) + 1);
                    f = ((f2 * fLIZ2) + f6) - f72;
                    f3 = (i32 - (i2 + f2)) - f;
                    f4 = (f72 + f) - f2;
                } else {
                    int i42 = c2298008shLIZIZ.LIZIZ;
                    float f82 = i2;
                    f = (((i42 - i) - ((f5 - f82) * fLIZ2)) - f6) / ((fLIZ * fLIZ2) + 1);
                    f2 = ((f * fLIZ) + f5) - f82;
                    f3 = (f82 + f2) - f;
                    f4 = (i42 - (i + f)) - f2;
                }
            }
            keepSurfaceTextureView.setPivotX(C02HO.LIZ(f, new ALambdaS866S0100000_35(params, 263)));
            keepSurfaceTextureView.setPivotY(C02HO.LIZ(f2, new ALambdaS866S0100000_35(params, 264)));
            if (!z) {
                TransitionDeviceConfig transitionDeviceConfig = C974250bLo.LIZ;
                String str = Build.BRAND;
                String str2 = Build.MANUFACTURER;
                String str3 = Build.MODEL;
                SettingsManager settingsManager = SettingsManager.getInstance();
                TransitionDeviceConfig transitionDeviceConfig2 = C974250bLo.LIZ;
                TransitionDeviceConfig transitionDeviceConfig3 = (TransitionDeviceConfig) settingsManager.getValueSafely("landscape_transition_device", TransitionDeviceConfig.class, transitionDeviceConfig2);
                if (transitionDeviceConfig3 != null) {
                    transitionDeviceConfig2 = transitionDeviceConfig3;
                }
                List<String> deviceList = transitionDeviceConfig2.getDeviceList();
                if (deviceList != null) {
                    for (String str4 : deviceList) {
                        if (StringsKt__StringsJVMKt.equals(str4, str, true) || StringsKt__StringsJVMKt.equals(str4, str2, true) || StringsKt__StringsJVMKt.equals(str4, str3, true)) {
                            f3 -= params.d;
                            break;
                        }
                    }
                }
            }
            keepSurfaceTextureView.setX(f3);
            keepSurfaceTextureView.setY(f4);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(keepSurfaceTextureView, layoutParams2);
            this.scale = TuplesKt.to(Float.valueOf(fLIZ), Float.valueOf(fLIZ2));
            keepSurfaceTextureView.setSurfaceTextureListener(new TextureView.SurfaceTextureListener() { // from class: X.14Jh
                @Override // android.view.TextureView.SurfaceTextureListener
                public final boolean onSurfaceTextureDestroyed(SurfaceTexture surface) {
                    Intrinsics.checkNotNullParameter(surface, "surface");
                    return true;
                }

                @Override // android.view.TextureView.SurfaceTextureListener
                public final void onSurfaceTextureSizeChanged(SurfaceTexture surface, int i5, int i6) {
                    Intrinsics.checkNotNullParameter(surface, "surface");
                }

                @Override // android.view.TextureView.SurfaceTextureListener
                public final void onSurfaceTextureUpdated(SurfaceTexture surface) {
                    Intrinsics.checkNotNullParameter(surface, "surface");
                }

                @Override // android.view.TextureView.SurfaceTextureListener
                public final void onSurfaceTextureAvailable(SurfaceTexture surface, int i5, int i6) {
                    Intrinsics.checkNotNullParameter(surface, "surface");
                    LandscapeTransitionDialog landscapeTransitionDialog = this.a;
                    Surface surface2 = keepSurfaceTextureView.getSurface();
                    Intrinsics.checkNotNullExpressionValue(surface2, "getSurface(...)");
                    landscapeTransitionDialog.onSurfaceTextureAvailable(surface2);
                }
            });
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LandscapeTransitionDialog(LandscapeFeedActivity activity, Aweme aweme, LandscapeEnterPlayerParams enterPlayParams, boolean z, boolean z2) {
        super(activity, R.style.__res_0x7f12094c);
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(enterPlayParams, "enterPlayParams");
        this.activity = activity;
        this.aweme = aweme;
        this.enterPlayParams = enterPlayParams;
        this.isEnter = z;
        this.isPause = z2;
        this.activityStatusModel = (C2330508xw) new ViewModelProvider(activity, activity.getFactory()).get(C2330508xw.class);
        this.activityViewModel = (LandscapeActivityVM) new ViewModelProvider(activity, activity.getFactory()).get(LandscapeActivityVM.class);
        this.observer = new View.OnSystemUiVisibilityChangeListener() { // from class: X.15vp
            @Override // android.view.View.OnSystemUiVisibilityChangeListener
            public final void onSystemUiVisibilityChange(int i) {
                View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
                View view;
                Window window = this.LIZ.getWindow();
                if (window != null && (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window)) != null) {
                    Object parent = null;
                    viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView.setOnSystemUiVisibilityChangeListener(null);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setSystemUiVisibility(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, 1798);
                    Window window2 = this.LIZ.getWindow();
                    if (window2 != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_clearFlags(window2, 8);
                    }
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, android.R.id.content);
                    if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setPadding(0, 0, 0, 0);
                        parent = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getParent();
                    }
                    if ((parent instanceof View) && (view = (View) parent) != null) {
                        view.setPadding(0, 0, 0, 0);
                    }
                    if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(0);
                    }
                }
            }
        };
    }
}
