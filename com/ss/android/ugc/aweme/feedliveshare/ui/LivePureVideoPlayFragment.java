package com.ss.android.ugc.aweme.feedliveshare.ui;

import X.C0XNL;
import X.C1085510eFG;
import X.C1323140kQX;
import X.C1323180kQb;
import X.C1323190kQc;
import X.C1690690tzM;
import X.C20279914Gs;
import X.C207520162h;
import X.C21621719cq;
import X.C21629519e6;
import X.C895903Vi;
import X.InterfaceC20093313cu;
import X.InterfaceC20176913qO;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.SurfaceTexture;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.Surface;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.DialogFragment;
import com.GlobalProxyLancet;
import com.bytedance.android.livehostapi.business.IMiddlewareHostBusiness;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRiskModel;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener;
import com.ss.android.ugc.aweme.player.sdk.model.IResolution;
import com.ss.android.ugc.aweme.player.sdk.model.ManualResolution;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.share.ShareProxyService;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.aweme.userservice.api.UserNameUtils;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.video.IPlayerManager;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.playerkit.model.BarrageMaskData;
import com.ss.android.ugc.playerkit.model.MediaError;
import com.ss.android.ugc.playerkit.model.PlayerEvent;
import com.ss.android.ugc.playerkit.model.PlayerFirstFrameEvent;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.Map;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes22.dex */
public final class LivePureVideoPlayFragment extends DialogFragment implements InterfaceC20176913qO, OnUIPlayListener, View.OnClickListener, IMiddlewareHostBusiness.AwemeVideoPlayFragment, SceneInterface {
    public static final C1323140kQX Companion = new C1323140kQX();
    public Aweme aweme;
    public IMiddlewareHostBusiness.AwemeVideoPlayFragmentCallback callback;
    public final Handler handler;
    public long lastStartPlayTime;
    public boolean needRestartPlayDuringResume;
    public View playIcon;
    public C1323190kQc playView;
    public ViewGroup playerContainView;
    public Integer userType;
    public final IPlayerManager playManager = C1690690tzM.LIZ(SettingsManager.getInstance().getBooleanValue("feed_live_share_single_thread_mode_v3", false), false);
    public C1323180kQb playHostImpl = new C1323180kQb();
    public final C20279914Gs mFeedAllScreenHelper = new C20279914Gs();

    @JvmStatic
    public static final IMiddlewareHostBusiness.AwemeVideoPlayFragment newInstance(Aweme aweme, long j, int i) {
        Companion.getClass();
        return C1323140kQX.LIZ(aweme, j, i);
    }

    @Override // com.bytedance.android.livehostapi.business.IMiddlewareHostBusiness.AwemeVideoPlayFragment
    public DialogFragment asDialogFragment() {
        return this;
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/feedliveshare/ui/LivePureVideoPlayFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "LivePureVideoPlayFragment";
    }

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
    public void onBuffering(String str, boolean z) {
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public void onBuffering(String str, boolean z, PlayerEvent playerEvent) {
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onBuffering(boolean z) {
        OnUIPlayListener.CC.$default$onBuffering(this, z);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        com_ss_android_ugc_aweme_feedliveshare_ui_LivePureVideoPlayFragment_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(this, view);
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
    public final /* synthetic */ void onPausePlay(String str, PlayerEvent playerEvent) {
        OnUIPlayListener.CC.$default$onPausePlay(this, str, playerEvent);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public void onPlayCompleted(String str) {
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
    public void onPlayProgressChange(float f) {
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
    public void onPlayStop(String str) {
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
    public final /* synthetic */ void onSeekStart(String str, int i, float f) {
        OnUIPlayListener.CC.$default$onSeekStart(this, str, i, f);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onSpeedChanged(String str, float f) {
        OnUIPlayListener.CC.$default$onSpeedChanged(this, str, f);
    }

    @Override // X.InterfaceC20176913qO
    public void onSurfaceDestroyed() {
    }

    @Override // X.InterfaceC20176913qO
    public /* bridge */ /* synthetic */ void onSurfaceTextureSizeChanged(int i, int i2) {
    }

    @Override // X.InterfaceC20176913qO
    public /* bridge */ /* synthetic */ void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onVideoBitrateChanged(String str, IResolution iResolution, int i) {
        OnUIPlayListener.CC.$default$onVideoBitrateChanged(this, str, iResolution, i);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onVideoSizeChanged(String str, int i, int i2) {
        OnUIPlayListener.CC.$default$onVideoSizeChanged(this, str, i, i2);
    }

    private final void handlePlayIconClick() {
        hidePlayIcon();
        this.playManager.resumePlay();
    }

    private final void hidePlayIcon() {
        View view = this.playIcon;
        if (view != null) {
            view.setVisibility(8);
        }
    }

    private final void showPlayIcon() {
        View view = this.playIcon;
        if (view != null) {
            view.setVisibility(0);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        QmiHandler.removeCallbacksAndMessages2(this.handler, null);
        EventBusWrapper.unregister(this);
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() throws NoSuchMethodException, SecurityException {
        super.onPause();
        showPlayIcon();
        this.playManager.LJIIIZ();
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        adapterStatusBar();
        showLivingTips();
    }

    private final void handlePlayContainerClick() {
        if (this.playManager.isPlaying()) {
            showPlayIcon();
            this.playManager.LJIIIZ();
        } else {
            hidePlayIcon();
            this.playManager.resumePlay();
        }
    }

    public LivePureVideoPlayFragment() {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "LivePureVideoPlayFragment_<init>_handler");
        this.handler = transmitHandler;
        this.needRestartPlayDuringResume = true;
    }

    private final void handleReportClick() {
        Context context;
        Aweme aweme = this.aweme;
        if (aweme != null && (context = getContext()) != null) {
            SharePackage aweme2 = ShareProxyService.shareService().parseAweme(context, aweme, 1, "", "");
            C1085510eFG c1085510eFGLJIJI = ShareProxyService.extService().LJIJI(aweme);
            if (c1085510eFGLJIJI != null) {
                c1085510eFGLJIJI.execute(context, aweme2);
            }
        }
    }

    private final boolean needAdaptStatusBar() {
        try {
            Object objLIZ = LiveOuterService.LLLLLLIL().LLJJJJ().LIZ("live_anchor_broadcast_adapt_status_bar", Boolean.TRUE);
            Intrinsics.checkNotNullExpressionValue(objLIZ, "getLiveSettingValue(...)");
            return ((Boolean) objLIZ).booleanValue();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fee4.ui.liv147", "neeada1stabar", "java/lang/Exception", ProfileManager.VERSION);
            return false;
        }
    }

    private final void showLivingTips() {
        Integer num = this.userType;
        if (num != null && num.intValue() != 3) {
            if (num.intValue() == 1) {
                DmtToast.makeNeutralToast(getContext(), R.string.__res_0x7f113406).show();
            } else {
                if (num.intValue() != 2) {
                    return;
                }
                DmtToast.makeNeutralToast(getContext(), R.string.__res_0x7f113408).show();
            }
        }
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        String aid;
        super.onDestroyView();
        this.playManager.stopPlay();
        if (this.lastStartPlayTime > 0) {
            long jCurrentTimeMillis = System.currentTimeMillis() - this.lastStartPlayTime;
            IMiddlewareHostBusiness.AwemeVideoPlayFragmentCallback awemeVideoPlayFragmentCallback = this.callback;
            if (awemeVideoPlayFragmentCallback != null) {
                Aweme aweme = this.aweme;
                if (aweme != null) {
                    aid = aweme.getAid();
                } else {
                    aid = null;
                }
                awemeVideoPlayFragmentCallback.onPausePlay(aid, jCurrentTimeMillis, "");
            }
            this.lastStartPlayTime = 0L;
        }
        this.callback = null;
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() throws NoSuchMethodException, SecurityException {
        super.onResume();
        if (!this.playManager.isPlaying() && this.needRestartPlayDuringResume) {
            hidePlayIcon();
            this.playManager.resumePlay();
        }
        this.needRestartPlayDuringResume = true;
        this.handler.postDelayed(new Runnable() { // from class: X.08GQ
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Dialog dialog;
                Dialog dialog2;
                Window window;
                try {
                    if (this.a.getDialog() != null && (dialog = this.a.getDialog()) != null && dialog.getWindow() != null && (dialog2 = this.a.getDialog()) != null && (window = dialog2.getWindow()) != null) {
                        window.setWindowAnimations(R.style.__res_0x7f1207b4);
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fee4.ui.LivePureVideoPlayFragment$onResume$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
            }
        }, 500L);
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStop() {
        Dialog dialog;
        Dialog dialog2;
        Window window;
        super.onStop();
        if (getDialog() != null && (dialog = getDialog()) != null && dialog.getWindow() != null && (dialog2 = getDialog()) != null && (window = dialog2.getWindow()) != null) {
            window.setWindowAnimations(0);
        }
    }

    private final void adapterStatusBar() {
        Dialog dialog;
        Window window;
        Resources resources;
        Window window2;
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
        Window window3;
        if (needAdaptStatusBar() && (dialog = getDialog()) != null && (window = dialog.getWindow()) != null && GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window) != null) {
            try {
                Context context = getContext();
                if (context != null && (resources = context.getResources()) != null) {
                    int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(resources, R.color.ConstBGInverse);
                    Dialog dialog2 = getDialog();
                    if (dialog2 != null && (window3 = dialog2.getWindow()) != null) {
                        window3.setStatusBarColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor);
                    }
                    Dialog dialog3 = getDialog();
                    if (dialog3 != null && (window2 = dialog3.getWindow()) != null && (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window2)) != null) {
                        viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView.setBackgroundColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor);
                    }
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fee4.ui.liv147", "adastabar", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
    }

    private final void initData() {
        Object obj;
        Aweme aweme;
        Object obj2;
        Long l;
        Bundle arguments = getArguments();
        Integer numValueOf = null;
        if (arguments != null) {
            obj = arguments.get("live_pure_video_play_aweme_data");
        } else {
            obj = null;
        }
        if (obj instanceof Aweme) {
            aweme = (Aweme) obj;
        } else {
            aweme = null;
        }
        this.aweme = aweme;
        Bundle arguments2 = getArguments();
        if (arguments2 != null) {
            obj2 = arguments2.get("audio_addr_wrapper");
        } else {
            obj2 = null;
        }
        if (obj2 instanceof Long) {
            l = (Long) obj2;
        } else {
            l = null;
        }
        if (l != null && l.longValue() > 0) {
            this.playHostImpl.a = l.longValue();
        } else {
            this.playHostImpl.a = 0L;
        }
        Bundle arguments3 = getArguments();
        if (arguments3 != null) {
            numValueOf = Integer.valueOf(arguments3.getInt("video_play_user_type"));
        }
        this.userType = numValueOf;
    }

    @Override // com.bytedance.android.livehostapi.business.IMiddlewareHostBusiness.AwemeVideoPlayFragment
    public void setCallback(IMiddlewareHostBusiness.AwemeVideoPlayFragmentCallback awemeVideoPlayFragmentCallback) {
        this.callback = awemeVideoPlayFragmentCallback;
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public void onPlaying(String str) {
        this.lastStartPlayTime = System.currentTimeMillis();
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        super.onCancel(dialog);
        IMiddlewareHostBusiness.AwemeVideoPlayFragmentCallback awemeVideoPlayFragmentCallback = this.callback;
        if (awemeVideoPlayFragmentCallback != null) {
            awemeVideoPlayFragmentCallback.onDismiss();
        }
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(1, R.style.__res_0x7f1207b3);
        EventBusWrapper.register(this);
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        super.onDismiss(dialog);
        IMiddlewareHostBusiness.AwemeVideoPlayFragmentCallback awemeVideoPlayFragmentCallback = this.callback;
        if (awemeVideoPlayFragmentCallback != null) {
            awemeVideoPlayFragmentCallback.onDismiss();
        }
    }

    @Override // androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration newConfig) {
        Video video;
        ViewGroup viewGroup;
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        super.onConfigurationChanged(newConfig);
        Aweme aweme = this.aweme;
        if (aweme != null && (video = aweme.getVideo()) != null && (viewGroup = this.playerContainView) != null) {
            reSizeVideoContainerView(viewGroup, video);
        }
    }

    @Override // androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        Intrinsics.checkNotNullExpressionValue(dialogOnCreateDialog, "onCreateDialog(...)");
        dialogOnCreateDialog.setOnShowListener(new DialogInterface.OnShowListener() { // from class: X.0kQY
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                IMiddlewareHostBusiness.AwemeVideoPlayFragmentCallback awemeVideoPlayFragmentCallback = this.a.callback;
                if (awemeVideoPlayFragmentCallback != null) {
                    awemeVideoPlayFragmentCallback.onShow();
                }
            }
        });
        Window window = dialogOnCreateDialog.getWindow();
        if (window != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(window, 128);
        }
        return dialogOnCreateDialog;
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public void onPlayCompletedFirstTime(String str) {
        String aid;
        IMiddlewareHostBusiness.AwemeVideoPlayFragmentCallback awemeVideoPlayFragmentCallback = this.callback;
        if (awemeVideoPlayFragmentCallback != null) {
            Aweme aweme = this.aweme;
            if (aweme != null) {
                aid = aweme.getAid();
            } else {
                aid = null;
            }
            awemeVideoPlayFragmentCallback.onPlayCompletedFirstTime(aid);
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public void onPausePlay(String str) {
        String aid;
        if (this.lastStartPlayTime > 0) {
            long jCurrentTimeMillis = System.currentTimeMillis() - this.lastStartPlayTime;
            IMiddlewareHostBusiness.AwemeVideoPlayFragmentCallback awemeVideoPlayFragmentCallback = this.callback;
            if (awemeVideoPlayFragmentCallback != null) {
                Aweme aweme = this.aweme;
                if (aweme != null) {
                    aid = aweme.getAid();
                } else {
                    aid = null;
                }
                awemeVideoPlayFragmentCallback.onPausePlay(aid, jCurrentTimeMillis, "");
            }
            this.lastStartPlayTime = 0L;
        }
    }

    public void com_ss_android_ugc_aweme_feedliveshare_ui_LivePureVideoPlayFragment__onClick$___twin___(View view) {
        Integer numValueOf;
        if (view != null && (numValueOf = Integer.valueOf(view.getId())) != null) {
            if (numValueOf.intValue() == R.id.o_e) {
                dismissAllowingStateLoss();
                return;
            }
            if (numValueOf.intValue() == R.id.o_j) {
                handleReportClick();
                return;
            }
            if (numValueOf.intValue() != R.id.pr2 && numValueOf.intValue() != R.id.tkp) {
                if (numValueOf.intValue() != R.id.kx__res_0x7f0a4a38) {
                    return;
                }
                handlePlayIconClick();
                return;
            }
            handlePlayContainerClick();
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onJsBroadCastEvent(C895903Vi event) {
        String aid;
        Intrinsics.checkNotNullParameter(event, "event");
        try {
            if (TextUtils.equals("videoReportSuccess", JSONObjectProtectorUtils.getString(event.LIZIZ, "eventName"))) {
                String string = JSONObjectProtectorUtils.getString(JSONObjectProtectorUtils.getJSONObject(event.LIZIZ, "data"), "object_id");
                Aweme aweme = this.aweme;
                if (aweme != null) {
                    aid = aweme.getAid();
                } else {
                    aid = null;
                }
                if (TextUtils.equals(aid, string)) {
                    this.needRestartPlayDuringResume = false;
                }
            }
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fee4.ui.liv147", "ojsbrocase", "org/json/JSONException", ProfileManager.VERSION);
        }
    }

    private final void initView(View view) {
        Video video;
        ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.o_j);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.o_e);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, this);
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.tkp);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, this);
        }
        if (imageView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, this);
        }
        if (C21629519e6.LJJJJLL(this.aweme)) {
            if (imageView != null) {
                imageView.setVisibility(8);
            }
        } else if (imageView != null) {
            imageView.setVisibility(0);
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.kx__res_0x7f0a4a38);
        this.playIcon = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, this);
        }
        ViewGroup viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.pr2);
        this.playerContainView = viewGroup;
        if (viewGroup != null) {
            viewGroup.setClickable(true);
        }
        ViewGroup viewGroup2 = this.playerContainView;
        if (viewGroup2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewGroup2, this);
        }
        ViewGroup viewGroup3 = this.playerContainView;
        if (viewGroup3 != null) {
            Aweme aweme = this.aweme;
            if (aweme != null) {
                video = aweme.getVideo();
            } else {
                video = null;
            }
            reSizeVideoContainerView(viewGroup3, video);
            this.playView = new C1323190kQc(viewGroup3, this);
            this.playManager.LJLJL(this.playHostImpl);
            this.playManager.setOnUIPlayListener(this);
        }
        initAwemeInfoView(view);
    }

    private final void initAwemeInfoView(View view) {
        AwemeRiskModel awemeRiskModel;
        String string;
        String string2;
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.o_f);
        TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.o_i);
        TextView textView3 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.o_h);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.jac);
        TextView textView4 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.jad);
        Aweme aweme = this.aweme;
        String content = null;
        if (aweme != null) {
            if (!TextUtils.isEmpty(aweme.getDesc())) {
                if (textView2 != null) {
                    textView2.setVisibility(0);
                }
                if (textView != null) {
                    textView.setText(aweme.getDesc());
                }
            } else if (textView != null) {
                textView.setVisibility(8);
            }
            User author = aweme.getAuthor();
            if (author != null) {
                if (textView3 != null) {
                    Context context = getContext();
                    if (context != null) {
                        string2 = context.getString(R.string.__res_0x7f1130b7, UserNameUtils.LIZIZ(author, ""));
                    } else {
                        string2 = null;
                    }
                    textView3.setText(string2);
                }
            } else if (textView3 != null) {
                textView3.setText("");
            }
            String strLIZLLL = C207520162h.LIZLLL(aweme.getCreateTime() * 1000, getContext());
            if (!TextUtils.isEmpty(strLIZLLL)) {
                if (textView2 != null) {
                    textView2.setVisibility(0);
                    Context context2 = getContext();
                    if (context2 != null) {
                        string = context2.getString(R.string.__res_0x7f1130b8, strLIZLLL);
                    } else {
                        string = null;
                    }
                    textView2.setText(string);
                }
            } else if (textView2 != null) {
                textView2.setVisibility(8);
            }
        }
        final View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.jab);
        final View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.o_g);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
            TimonTransmit.android_view_View_post(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, new Runnable() { // from class: X.03c4
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    int bottom;
                    View view2;
                    int top = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.getTop();
                    View view3 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
                    if (view3 != null) {
                        bottom = view3.getBottom();
                    } else {
                        bottom = 0;
                    }
                    if (top > 0 && bottom > 0 && bottom > top && (view2 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3) != null) {
                        ViewGroup.LayoutParams layoutParams = view2.getLayoutParams();
                        if (layoutParams != null) {
                            layoutParams.height = bottom - top;
                        } else {
                            layoutParams = null;
                        }
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view2, layoutParams);
                    }
                }
            });
        }
        if (C21629519e6.LJJLL(this.aweme) && !C21629519e6.LJJLJLI(this.aweme) && !C21621719cq.LJJI(this.aweme)) {
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(0);
            }
            if (textView4 != null) {
                Aweme aweme2 = this.aweme;
                if (aweme2 != null && (awemeRiskModel = aweme2.getAwemeRiskModel()) != null) {
                    content = awemeRiskModel.getContent();
                }
                textView4.setText(content);
                return;
            }
            return;
        }
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            return;
        }
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(8);
    }

    @Override // X.InterfaceC20176913qO
    public void onSurfaceDestroyed(InterfaceC20093313cu interfaceC20093313cu, Surface surface) {
        onSurfaceDestroyed();
    }

    @Override // X.InterfaceC20176913qO
    public void onSurfaceTextureUpdated(InterfaceC20093313cu interfaceC20093313cu, SurfaceTexture surfaceTexture) {
        onSurfaceTextureUpdated(surfaceTexture);
    }

    public static void com_ss_android_ugc_aweme_feedliveshare_ui_LivePureVideoPlayFragment_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(LivePureVideoPlayFragment livePureVideoPlayFragment, View view) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            com_ss_android_ugc_aweme_feedliveshare_ui_LivePureVideoPlayFragment_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(livePureVideoPlayFragment, view);
        } else {
            OperateMonitor.onClick(view, livePureVideoPlayFragment.getClass().getName());
            com_ss_android_ugc_aweme_feedliveshare_ui_LivePureVideoPlayFragment_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(livePureVideoPlayFragment, view);
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public void onPlayFailed(String str, MediaError mediaError) {
        String aid;
        String string;
        IMiddlewareHostBusiness.AwemeVideoPlayFragmentCallback awemeVideoPlayFragmentCallback = this.callback;
        if (awemeVideoPlayFragmentCallback != null) {
            Aweme aweme = this.aweme;
            String str2 = "null";
            if (aweme == null || (aid = aweme.getAid()) == null) {
                aid = "null";
            }
            if (mediaError != null && (string = mediaError.toString()) != null) {
                str2 = string;
            }
            awemeVideoPlayFragmentCallback.onPlayFailed(aid, str2);
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public void onRenderFirstFrame(String str, PlayerFirstFrameEvent playerFirstFrameEvent) {
        String aid;
        IMiddlewareHostBusiness.AwemeVideoPlayFragmentCallback awemeVideoPlayFragmentCallback = this.callback;
        if (awemeVideoPlayFragmentCallback != null) {
            Aweme aweme = this.aweme;
            if (aweme != null) {
                aid = aweme.getAid();
            } else {
                aid = null;
            }
            awemeVideoPlayFragmentCallback.onRenderFirstFrame(aid);
        }
    }

    @Override // X.InterfaceC20176913qO
    public void onSurfaceAvailable(int i, int i2) {
        Surface surface;
        IPlayerManager iPlayerManager = this.playManager;
        C1323190kQc c1323190kQc = this.playView;
        Video video = null;
        if (c1323190kQc != null) {
            surface = c1323190kQc.getSurface();
        } else {
            surface = null;
        }
        iPlayerManager.setSurface(surface);
        IPlayerManager iPlayerManager2 = this.playManager;
        Aweme aweme = this.aweme;
        if (aweme != null) {
            video = aweme.getVideo();
        }
        iPlayerManager2.LLII(video, true);
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        view.setFitsSystemWindows(false);
        initData();
        initView(view);
    }

    public static void com_ss_android_ugc_aweme_feedliveshare_ui_LivePureVideoPlayFragment_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(LivePureVideoPlayFragment livePureVideoPlayFragment, View view) {
        String simpleName;
        livePureVideoPlayFragment.com_ss_android_ugc_aweme_feedliveshare_ui_LivePureVideoPlayFragment__onClick$___twin___(view);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(livePureVideoPlayFragment.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fee4.ui.liv147", "com_ss_android_ugc_aweme_feedliveshare_ui_LivePureVideoPlayFragment_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x005f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void reSizeVideoContainerView(android.view.View r11, com.ss.android.ugc.aweme.feed.model.Video r12) {
        /*
            r10 = this;
            if (r12 != 0) goto L3
            return
        L3:
            android.content.Context r0 = r10.getContext()
            X.C20279914Gs.LJII(r0)
            X.14Gs r0 = r10.mFeedAllScreenHelper
            r0.getClass()
            int r7 = X.C20279914Gs.LIZLLL
            X.14Gs r0 = r10.mFeedAllScreenHelper
            r0.getClass()
            int r1 = android.os.Build.VERSION.SDK_INT
            r0 = 28
            if (r1 < r0) goto L5f
            int r0 = X.C14HE.LJIIL
            X.14HE r0 = X.C920003bv.LIZ
            boolean r0 = r0.LJIIIZ
            if (r0 == 0) goto L5f
            int r6 = X.C20279914Gs.LJ
        L26:
            int r9 = r12.getWidth()
            int r8 = r12.getHeight()
            double r4 = (double) r8
            double r0 = (double) r9
            double r4 = r4 / r0
            double r2 = (double) r6
            double r0 = (double) r7
            double r2 = r2 / r0
            int r0 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r0 < 0) goto L55
            if (r9 <= 0) goto L53
            if (r8 <= 0) goto L53
            int r8 = r8 * r7
            int r8 = r8 / r9
            r6 = r8
        L3f:
            android.view.ViewGroup$LayoutParams r1 = r11.getLayoutParams()
            java.lang.String r0 = "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1, r0)
            android.view.ViewGroup$MarginLayoutParams r1 = (android.view.ViewGroup.MarginLayoutParams) r1
            int r0 = r1.width
            if (r0 != r7) goto L62
            int r0 = r1.height
            if (r0 != r6) goto L62
            return
        L53:
            r6 = r7
            goto L3f
        L55:
            if (r9 <= 0) goto L5d
            if (r8 <= 0) goto L5d
            int r9 = r9 * r6
            int r7 = r9 / r8
            goto L3f
        L5d:
            r7 = r6
            goto L3f
        L5f:
            int r6 = X.C20279914Gs.LJI
            goto L26
        L62:
            r1.width = r7
            r1.height = r6
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(r11, r1)
            r0 = 0
            r11.setRotation(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feedliveshare.ui.LivePureVideoPlayFragment.reSizeVideoContainerView(android.view.View, com.ss.android.ugc.aweme.feed.model.Video):void");
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Window window;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Dialog dialog = getDialog();
        if (dialog != null && (window = dialog.getWindow()) != null) {
            window.setWindowAnimations(R.style.__res_0x7f1207b4);
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d2270, viewGroup, false);
    }

    @Override // X.InterfaceC20176913qO
    public void onSurfaceAvailable(InterfaceC20093313cu interfaceC20093313cu, Surface surface, int i, int i2) {
        onSurfaceAvailable(i, i2);
    }

    @Override // X.InterfaceC20176913qO
    public void onSurfaceTextureSizeChanged(InterfaceC20093313cu interfaceC20093313cu, Surface surface, int i, int i2) {
        onSurfaceTextureSizeChanged(i, i2);
    }
}
