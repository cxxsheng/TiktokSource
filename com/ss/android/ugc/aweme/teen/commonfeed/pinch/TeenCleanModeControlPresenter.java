package com.ss.android.ugc.aweme.teen.commonfeed.pinch;

import X.AbstractC1306010jyu;
import X.C03B7;
import X.C0XNL;
import X.C1305840jyd;
import X.C2202608dJ;
import X.C2203208dP;
import X.C2273908oo;
import X.C2377609Df;
import X.C870350XyQ;
import X.InterfaceC1308480k2t;
import Y.ACListenerS42S0100000_4;
import android.view.View;
import android.widget.ImageView;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenterKt;
import com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener;
import com.ss.android.ugc.aweme.player.sdk.model.IResolution;
import com.ss.android.ugc.aweme.player.sdk.model.ManualResolution;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.teen.TeenAlbumInfo;
import com.ss.android.ugc.aweme.teen.base.quick.ext.TeenQuickExtKt;
import com.ss.android.ugc.aweme.teen.commonfeed.api.action.TeenFeedActionVM;
import com.ss.android.ugc.aweme.teen.commonfeed.api.action.TeenFeedInteraction;
import com.ss.android.ugc.aweme.teen.commonfeed.api.action.TeenFeedStatusVM;
import com.ss.android.ugc.aweme.teen.commonfeed.api.action.TeenFeedStatusVMKt;
import com.ss.android.ugc.aweme.teen.commonfeed.api.mob.MobParams;
import com.ss.android.ugc.aweme.teen.commonfeed.core.TeenBaseFeedPanel;
import com.ss.android.ugc.aweme.video.simplayer.ISimPlayer;
import com.ss.android.ugc.playerkit.model.BarrageMaskData;
import com.ss.android.ugc.playerkit.model.MediaError;
import com.ss.android.ugc.playerkit.model.PlayerEvent;
import com.ss.android.ugc.playerkit.model.PlayerFirstFrameEvent;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes45.dex */
public final class TeenCleanModeControlPresenter extends C2377609Df {
    public final Lazy a = TeenQuickExtKt.LIZIZ(this, TeenFeedActionVM.class);
    public final Lazy b = TeenQuickExtKt.LIZ(this, TeenFeedStatusVM.class);
    public float c = 1.0f;
    public final Lazy d = TeenQuickExtKt.LIZIZ(this, C1305840jyd.class);
    public final C870350XyQ e = new OnUIPlayListener() { // from class: X.0XyQ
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
        public final /* synthetic */ void onSeekStart(String str, int i, float f) {
            OnUIPlayListener.CC.$default$onSeekStart(this, str, i, f);
        }

        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
        public final /* synthetic */ void onVideoBitrateChanged(String str, IResolution iResolution, int i) {
            OnUIPlayListener.CC.$default$onVideoBitrateChanged(this, str, iResolution, i);
        }

        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
        public final /* synthetic */ void onVideoSizeChanged(String str, int i, int i2) {
            OnUIPlayListener.CC.$default$onVideoSizeChanged(this, str, i, i2);
        }

        public final boolean LIZ(String str) {
            String sourceId;
            Aweme awemeU = this.a.U();
            if (awemeU != null && (sourceId = awemeU.getSourceId()) != null) {
                return Intrinsics.areEqual(sourceId, str);
            }
            return false;
        }

        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
        public final void onPausePlay(String str) {
            ImageView imageViewV;
            if (LIZ(str) && (imageViewV = this.a.V()) != null) {
                imageViewV.setImageResource(R.drawable.__res_0x7f085da3);
            }
        }

        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
        public final void onPlaying(String str) {
            ImageView imageViewV;
            if (LIZ(str) && (imageViewV = this.a.V()) != null) {
                imageViewV.setImageResource(R.drawable.__res_0x7f085da2);
            }
        }

        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
        public final void onPlayCompleted(String str) {
            InterfaceC1308480k2t interfaceC1308480k2tX;
            ISimPlayer iSimPlayerLLIIJLIL;
            ImageView imageViewV;
            if (LIZ(str) && (interfaceC1308480k2tX = this.a.X()) != null && (iSimPlayerLLIIJLIL = interfaceC1308480k2tX.LLIIJLIL()) != null && Intrinsics.areEqual(iSimPlayerLLIIJLIL.execCommand(C13QB.e), Boolean.FALSE) && (imageViewV = this.a.V()) != null) {
                imageViewV.setImageResource(R.drawable.__res_0x7f085da3);
            }
        }

        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
        public final void onSpeedChanged(String str, float f) {
            OnUIPlayListener.CC.$default$onSpeedChanged(this, str, f);
            this.a.Y(Float.valueOf(f));
        }
    };

    public final ImageView V() {
        return (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.z6y);
    }

    public final ImageView W() {
        return (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.z6z);
    }

    public final InterfaceC1308480k2t X() {
        C1305840jyd c1305840jyd = (C1305840jyd) this.d.getValue();
        if (c1305840jyd != null) {
            return c1305840jyd.a;
        }
        return null;
    }

    public final TeenBaseFeedPanel T() {
        AbstractC1306010jyu abstractC1306010jyu;
        Fragment fragment = QPresenterKt.getFragment(this);
        if (!(fragment instanceof AbstractC1306010jyu) || (abstractC1306010jyu = (AbstractC1306010jyu) fragment) == null) {
            return null;
        }
        return abstractC1306010jyu.HV();
    }

    public final Aweme U() {
        MutableLiveData<Aweme> mutableLiveData;
        C1305840jyd c1305840jyd = (C1305840jyd) this.d.getValue();
        if (c1305840jyd != null && (mutableLiveData = c1305840jyd.d) != null) {
            return mutableLiveData.getValue();
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.lifecycle.QLifecyclePresenter
    public final void onDestroy(LifecycleOwner lifecycleOwner) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        InterfaceC1308480k2t interfaceC1308480k2tX = X();
        if (interfaceC1308480k2tX != null) {
            interfaceC1308480k2tX.LJIIL(this.e);
        }
    }

    public final void Y(Float f) {
        float fFloatValue;
        InterfaceC1308480k2t interfaceC1308480k2tX;
        ISimPlayer iSimPlayerLLIIJLIL;
        ISimPlayer.IVideoInfoProvider videoInfoProvider;
        if (f != null || ((interfaceC1308480k2tX = X()) != null && (iSimPlayerLLIIJLIL = interfaceC1308480k2tX.LLIIJLIL()) != null && (videoInfoProvider = iSimPlayerLLIIJLIL.getVideoInfoProvider()) != null && (f = Float.valueOf(videoInfoProvider.getSpeed())) != null)) {
            fFloatValue = f.floatValue();
        } else {
            fFloatValue = 1.0f;
        }
        if (fFloatValue != this.c) {
            this.c = fFloatValue;
            if (fFloatValue == 0.5f) {
                ImageView imageViewW = W();
                if (imageViewW != null) {
                    imageViewW.setImageResource(R.drawable.__res_0x7f085d9d);
                    return;
                }
                return;
            }
            if (fFloatValue == 1.25f) {
                ImageView imageViewW2 = W();
                if (imageViewW2 == null) {
                    return;
                }
                imageViewW2.setImageResource(R.drawable.__res_0x7f085d9e);
                return;
            }
            if (fFloatValue == 1.5f) {
                ImageView imageViewW3 = W();
                if (imageViewW3 == null) {
                    return;
                }
                imageViewW3.setImageResource(R.drawable.__res_0x7f085d9f);
                return;
            }
            ImageView imageViewW4 = W();
            if (imageViewW4 == null) {
                return;
            }
            imageViewW4.setImageResource(R.drawable.__res_0x7f085da0);
        }
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.lifecycle.QLifecyclePresenter
    public final void onCreate(LifecycleOwner lifecycleOwner) {
        LiveData<Pair<Integer, Boolean>> cleanModeControlVis;
        LifecycleOwner lifecycleOwnerLIZLLL;
        ISimPlayer iSimPlayerLLIIJLIL;
        ISimPlayer.IPlayState playState;
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.z6x);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS42S0100000_4(this, 546));
        }
        InterfaceC1308480k2t interfaceC1308480k2tX = X();
        if (interfaceC1308480k2tX != null && (iSimPlayerLLIIJLIL = interfaceC1308480k2tX.LLIIJLIL()) != null && (playState = iSimPlayerLLIIJLIL.getPlayState()) != null && playState.isPlaying()) {
            ImageView imageViewV = V();
            if (imageViewV != null) {
                imageViewV.setImageResource(R.drawable.__res_0x7f085da2);
            }
        } else {
            ImageView imageViewV2 = V();
            if (imageViewV2 != null) {
                imageViewV2.setImageResource(R.drawable.__res_0x7f085da3);
            }
        }
        InterfaceC1308480k2t interfaceC1308480k2tX2 = X();
        if (interfaceC1308480k2tX2 != null) {
            interfaceC1308480k2tX2.LIZ(this.e);
        }
        ImageView imageViewV3 = V();
        if (imageViewV3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageViewV3, new ACListenerS42S0100000_4(this, 547));
        }
        Y(null);
        ImageView imageViewW = W();
        if (imageViewW != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageViewW, new View.OnClickListener() { // from class: com.ss.android.ugc.aweme.teen.commonfeed.pinch.TeenCleanModeControlPresenter$initView$3
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ViewEventTracker.onViewClick(view);
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        LIZ(this, view);
                    } else {
                        OperateMonitor.onClick(view, TeenCleanModeControlPresenter$initView$3.class.getName());
                        LIZ(this, view);
                    }
                }

                public static void LIZ(TeenCleanModeControlPresenter$initView$3 teenCleanModeControlPresenter$initView$3, View view) {
                    Float fValueOf;
                    String enterFrom;
                    String aid;
                    String albumId;
                    TeenAlbumInfo teenAlbumInfo;
                    MobParams mobParams;
                    ISimPlayer iSimPlayerLLIIJLIL2;
                    ISimPlayer.IVideoInfoProvider videoInfoProvider;
                    teenCleanModeControlPresenter$initView$3.getClass();
                    String simpleName = null;
                    if (!NoDoubleClickUtils.LIZ(view, 500L)) {
                        InterfaceC1308480k2t interfaceC1308480k2tX3 = teenCleanModeControlPresenter$initView$3.a.X();
                        if (interfaceC1308480k2tX3 != null && (iSimPlayerLLIIJLIL2 = interfaceC1308480k2tX3.LLIIJLIL()) != null && (videoInfoProvider = iSimPlayerLLIIJLIL2.getVideoInfoProvider()) != null) {
                            fValueOf = Float.valueOf(videoInfoProvider.getSpeed());
                        } else {
                            fValueOf = null;
                        }
                        final float f = 0.5f;
                        if (Intrinsics.areEqual(fValueOf, 0.5f)) {
                            f = 1.0f;
                        } else if (Intrinsics.areEqual(fValueOf, 1.25f)) {
                            f = 1.5f;
                        } else if (!Intrinsics.areEqual(fValueOf, 1.5f)) {
                            f = 1.25f;
                        }
                        TeenBaseFeedPanel teenBaseFeedPanelT = teenCleanModeControlPresenter$initView$3.a.T();
                        if (teenBaseFeedPanelT != null && (mobParams = teenBaseFeedPanelT.a) != null) {
                            enterFrom = mobParams.getEnterFrom();
                        } else {
                            enterFrom = null;
                        }
                        Aweme awemeU = teenCleanModeControlPresenter$initView$3.a.U();
                        if (awemeU == null || (aid = awemeU.getAid()) == null) {
                            aid = "";
                        }
                        Float fValueOf2 = Float.valueOf(f);
                        Aweme awemeU2 = teenCleanModeControlPresenter$initView$3.a.U();
                        if (awemeU2 != null && (teenAlbumInfo = awemeU2.teenAlbumInfo) != null) {
                            albumId = teenAlbumInfo.getAlbumId();
                        } else {
                            albumId = null;
                        }
                        TeenFeedInteraction.ChangeSpeedPlay changeSpeedPlay = new TeenFeedInteraction.ChangeSpeedPlay(enterFrom, aid, fValueOf2, albumId);
                        TeenFeedActionVM teenFeedActionVM = (TeenFeedActionVM) teenCleanModeControlPresenter$initView$3.a.a.getValue();
                        if (teenFeedActionVM != null) {
                            teenFeedActionVM.sendAction(changeSpeedPlay);
                        }
                        Intrinsics.checkNotNull(view);
                        final TeenCleanModeControlPresenter teenCleanModeControlPresenter = teenCleanModeControlPresenter$initView$3.a;
                        C2203208dP.LIZ(view, C2203208dP.LIZJ(new Function1<C03B7, Unit>() { // from class: com.ss.android.ugc.aweme.teen.commonfeed.pinch.TeenCleanModeControlPresenter$initView$3.1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Unit invoke(C03B7 c03b7) {
                                C03B7 trackModel = c03b7;
                                Intrinsics.checkNotNullParameter(trackModel, "$this$trackModel");
                                trackModel.LIZJ(Float.valueOf(f), "speed_mode", false, "default");
                                trackModel.LIZJ("pinch_zoom", "enter_method", false, "default");
                                trackModel.LIZJ(Integer.valueOf(TeenFeedStatusVMKt.isInCleanMode((TeenFeedStatusVM) teenCleanModeControlPresenter.b.getValue()) ? 1 : 0), "pinch_zoom", false, "default");
                                return Unit.INSTANCE;
                            }
                        }));
                        C2202608dJ.LIZ(view);
                    }
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",2,");
                            sb.append(teenCleanModeControlPresenter$initView$3.toString());
                            sb.append(',');
                            if (view != null) {
                                simpleName = view.getClass().getSimpleName();
                            }
                            sb.append(simpleName);
                            sb.append(',');
                            sb.append(strLIZ);
                            C0XNL.LIZJ.LIZ(sb.toString());
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.te.com12.pin.TeenCleanModeControlPresenter$initView$3", "com_ss_android_ugc_aweme_teen_commonfeed_pinch_TeenCleanModeControlPresenter$initView$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
        }
        TeenFeedActionVM teenFeedActionVM = (TeenFeedActionVM) this.a.getValue();
        if (teenFeedActionVM != null && (lifecycleOwnerLIZLLL = TeenQuickExtKt.LIZLLL(this)) != null) {
            teenFeedActionVM.getAction().observe(lifecycleOwnerLIZLLL, new C2273908oo(new ALambdaS888S0100000_4(this, 724)));
        }
        TeenFeedStatusVM teenFeedStatusVM = (TeenFeedStatusVM) this.b.getValue();
        if (teenFeedStatusVM != null && (cleanModeControlVis = teenFeedStatusVM.getCleanModeControlVis()) != null) {
            cleanModeControlVis.observe(lifecycleOwner, new C2273908oo(new ALambdaS888S0100000_4(this, 725)));
        }
    }
}
