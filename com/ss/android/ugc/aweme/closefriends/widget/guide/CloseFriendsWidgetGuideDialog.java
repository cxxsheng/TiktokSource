package com.ss.android.ugc.aweme.closefriends.widget.guide;

import X.C0I3S;
import X.C1117140f4H;
import X.C1117410f4i;
import X.C1120000f8t;
import X.C1120160f99;
import X.C1121080fAd;
import X.C1254790ieI;
import X.C1669160tQd;
import X.C1865307Ce;
import X.C2165608Tr;
import X.C2252511CzG;
import X.C2252541CzJ;
import X.InterfaceC550620Lbt;
import Y.ACListenerS42S0100000_4;
import android.app.Dialog;
import android.content.Context;
import android.media.AudioAttributes;
import android.media.AudioFocusRequest;
import android.media.AudioManager;
import android.os.Build;
import android.os.Bundle;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.uikit.dialog.AlertDialog;
import com.bytedance.scalpel.scenemanager.lancet.common.DialogLancet;
import com.example.ug.explore.api.widget.AppWidgetKey;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.closefriends.widget.CloseFriendsWidgetManager;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.familiar.ui.BaseBottomShareDialog;
import com.ss.android.ugc.aweme.floatwindow.FloatWinMgr;
import com.ss.android.ugc.aweme.globalgray.GlobalGrayManager;
import com.ss.android.ugc.aweme.globalgray.GlobalGrayManagerOp;
import com.ss.android.ugc.aweme.homepage.dialog.ab.DialogTraceMonitorExp;
import com.ss.android.ugc.aweme.homepage.dialog.ab.GlobalDialogMonitorOpt;
import com.ss.android.ugc.aweme.homepage.experiment.HomeGrayConfigMigrateExp;
import com.ss.android.ugc.aweme.juggle.log.ModalEventMonitor;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.EnableUIActionAddFeMsgSetting;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.UIActionUtil;
import com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener;
import com.ss.android.ugc.aweme.player.sdk.model.IResolution;
import com.ss.android.ugc.aweme.player.sdk.model.ManualResolution;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.teen.api.constant.DialogType;
import com.ss.android.ugc.aweme.teen.host.utils.TeenDialogMonitor;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.video.simplayer.ISimPlayer;
import com.ss.android.ugc.aweme.video.simplayer.ISimPlayerService;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.playerkit.model.BarrageMaskData;
import com.ss.android.ugc.playerkit.model.MediaError;
import com.ss.android.ugc.playerkit.model.PlayerEvent;
import com.ss.android.ugc.playerkit.model.PlayerFirstFrameEvent;
import com.ss.ttvideoengine.TTVideoEngine;
import java.util.Map;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS856S0100000_25;
import kotlin.jvm.internal.ALambdaS909S0100000_25;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes19.dex */
public final class CloseFriendsWidgetGuideDialog extends BaseBottomShareDialog {
    public final Context activity;
    public final Bundle bundle;
    public final boolean fromAutoInstallFailed;
    public CloseFriendsWidgetGuideLayout guideLayout;
    public boolean hasRequestPermission;
    public final boolean isAutoPop;
    public int peekHeight;

    @Override // com.ss.android.ugc.aweme.familiar.ui.BaseBottomShareDialog
    public int getContentResId() {
        return R.layout.__res_0x7f0d1022;
    }

    @Override // com.ss.android.ugc.aweme.familiar.ui.BaseBottomShareDialog, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    public final Context getActivity() {
        return this.activity;
    }

    public final Bundle getBundle() {
        return this.bundle;
    }

    public final boolean getFromAutoInstallFailed() {
        return this.fromAutoInstallFailed;
    }

    public final boolean isAutoPop() {
        return this.isAutoPop;
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void onStart() {
        INVOKESPECIAL_com_ss_android_ugc_aweme_closefriends_widget_guide_CloseFriendsWidgetGuideDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(this);
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        EventBusWrapper.post(new C1121080fAd(false, 2));
        super.dismiss();
    }

    @Override // com.ss.android.ugc.aweme.familiar.ui.BaseBottomShareDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void onStop() {
        ISimPlayer iSimPlayer;
        super.onStop();
        CloseFriendsWidgetGuideLayout closeFriendsWidgetGuideLayout = this.guideLayout;
        if (closeFriendsWidgetGuideLayout != null && (iSimPlayer = closeFriendsWidgetGuideLayout.l) != null) {
            iSimPlayer.release();
        }
    }

    @Override // com.ss.android.ugc.aweme.familiar.ui.BaseBottomShareDialog
    public void onHostResume() {
        super.onHostResume();
        if (this.hasRequestPermission) {
            this.hasRequestPermission = false;
            if (C1669160tQd.LIZIZ()) {
                dismiss();
                playFloatGuideVideo();
            } else {
                dismiss();
                Context context = getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                C1117140f4H.LIZ(context);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.familiar.ui.BaseBottomShareDialog
    public void initView() {
        String string;
        Bundle bundle;
        super.initView();
        CloseFriendsWidgetGuideLayout closeFriendsWidgetGuideLayout = (CloseFriendsWidgetGuideLayout) findViewById(R.id.dws);
        this.guideLayout = closeFriendsWidgetGuideLayout;
        if (closeFriendsWidgetGuideLayout != null) {
            closeFriendsWidgetGuideLayout.setWidgetGuideLayoutListener(new InterfaceC550620Lbt() { // from class: X.0f8V
                @Override // X.InterfaceC550620Lbt
                public final void onClose() {
                    String string2;
                    this.LIZ.dismiss();
                    Bundle bundle2 = this.LIZ.getBundle();
                    String string3 = null;
                    if (bundle2 != null) {
                        string2 = bundle2.getString("enter_from");
                    } else {
                        string2 = null;
                    }
                    Bundle bundle3 = this.LIZ.getBundle();
                    if (bundle3 != null) {
                        string3 = bundle3.getString("enter_method");
                    }
                    C1119770f8W.LIZ(string2, string3, "close");
                }

                @Override // X.InterfaceC550620Lbt
                public final void onNext() {
                    String string2;
                    Bundle bundle2 = this.LIZ.getBundle();
                    String string3 = null;
                    if (bundle2 != null) {
                        string2 = bundle2.getString("enter_from");
                    } else {
                        string2 = null;
                    }
                    Bundle bundle3 = this.LIZ.getBundle();
                    if (bundle3 != null) {
                        string3 = bundle3.getString("enter_method");
                    }
                    C1119770f8W.LIZ(string2, string3, "next");
                }

                /* JADX WARN: Removed duplicated region for block: B:26:0x00ee  */
                /* JADX WARN: Type inference failed for: r7v0, types: [X.0HJs, X.0f8S] */
                @Override // X.InterfaceC550620Lbt
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void onFinish() {
                    /*
                        Method dump skipped, instructions count: 339
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C1119760f8V.onFinish():void");
                }

                @Override // X.InterfaceC550620Lbt
                public final void LIZ(int i) {
                    String string2;
                    String string3;
                    String string4 = null;
                    if (i != 1) {
                        if (i == 4) {
                            Bundle bundle2 = this.LIZ.getBundle();
                            if (bundle2 != null) {
                                string3 = bundle2.getString("enter_from");
                            } else {
                                string3 = null;
                            }
                            Bundle bundle3 = this.LIZ.getBundle();
                            if (bundle3 != null) {
                                string4 = bundle3.getString("enter_method");
                            }
                            C1119770f8W.LIZLLL(string3, string4);
                            return;
                        }
                        return;
                    }
                    Bundle bundle4 = this.LIZ.getBundle();
                    if (bundle4 != null) {
                        string2 = bundle4.getString("enter_from");
                    } else {
                        string2 = null;
                    }
                    Bundle bundle5 = this.LIZ.getBundle();
                    if (bundle5 != null) {
                        string4 = bundle5.getString("enter_method");
                    }
                    C1119770f8W.LIZIZ(string2, string4);
                }
            });
        }
        CloseFriendsWidgetManager closeFriendsWidgetManager = CloseFriendsWidgetManager.LIZ;
        Bundle bundle2 = this.bundle;
        if (bundle2 != null) {
            string = bundle2.getString("widget_install_aid");
        } else {
            string = null;
        }
        closeFriendsWidgetManager.getClass();
        CloseFriendsWidgetManager.LJIIIZ = string;
        CloseFriendsWidgetGuideResManager.LIZLLL();
        if ((!this.fromAutoInstallFailed && this.isAutoPop) || ((bundle = this.bundle) != null && bundle.getBoolean("begin_from_final_step", false))) {
            CloseFriendsWidgetGuideLayout closeFriendsWidgetGuideLayout2 = this.guideLayout;
            if (closeFriendsWidgetGuideLayout2 != null) {
                closeFriendsWidgetGuideLayout2.setStep(4);
            }
        } else {
            CloseFriendsWidgetGuideLayout closeFriendsWidgetGuideLayout3 = this.guideLayout;
            if (closeFriendsWidgetGuideLayout3 != null) {
                closeFriendsWidgetGuideLayout3.setStep(1);
            }
        }
        Bundle bundle3 = this.bundle;
        if (bundle3 != null) {
            bundle3.remove("begin_from_final_step");
        }
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialog, android.app.Dialog
    public void show() {
        INVOKESPECIAL_com_ss_android_ugc_aweme_closefriends_widget_guide_CloseFriendsWidgetGuideDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(this);
        if (this.peekHeight == 0) {
            CloseFriendsWidgetGuideLayout closeFriendsWidgetGuideLayout = this.guideLayout;
            int measuredHeight = 0;
            if (closeFriendsWidgetGuideLayout != null) {
                closeFriendsWidgetGuideLayout.measure(0, 0);
            }
            CloseFriendsWidgetGuideLayout closeFriendsWidgetGuideLayout2 = this.guideLayout;
            if (closeFriendsWidgetGuideLayout2 != null) {
                measuredHeight = closeFriendsWidgetGuideLayout2.getMeasuredHeight();
            }
            this.peekHeight = measuredHeight;
            BottomSheetBehavior bottomSheetBehaviorFrom = BottomSheetBehavior.from(findViewById(R.id.ehu));
            int peekHeight = this.peekHeight;
            if (peekHeight == 0) {
                peekHeight = bottomSheetBehaviorFrom.getPeekHeight();
            }
            bottomSheetBehaviorFrom.setPeekHeight(peekHeight);
        }
        EventBusWrapper.post(new C1121080fAd(true, 2));
        C0I3S.LJIJ(AppWidgetKey.CLOSE_FRIEND_WIDGET, "picture", -1, new Bundle());
    }

    public final void playFloatGuideVideo() {
        Object systemService;
        AudioManager audioManager;
        Integer numValueOf;
        if (FloatGuideVideoPlayerManager.LJJII == null) {
            FloatGuideVideoPlayerManager.LJJII = new FloatGuideVideoPlayerManager(this.activity);
        }
        final FloatGuideVideoPlayerManager floatGuideVideoPlayerManager = FloatGuideVideoPlayerManager.LJJII;
        if (floatGuideVideoPlayerManager != null) {
            if (floatGuideVideoPlayerManager.LJI()) {
                Context context = getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                C1117140f4H.LIZ(context);
                return;
            }
            Context context2 = floatGuideVideoPlayerManager.LIZ;
            if (context2 != null) {
                systemService = context2.getSystemService("audio");
            } else {
                systemService = null;
            }
            if (systemService instanceof AudioManager) {
                audioManager = (AudioManager) systemService;
            } else {
                audioManager = null;
            }
            floatGuideVideoPlayerManager.LJIIJ = audioManager;
            if (Build.VERSION.SDK_INT >= 26) {
                AudioFocusRequest.Builder acceptsDelayedFocusGain = new AudioFocusRequest.Builder(1).setAudioAttributes(new AudioAttributes.Builder().setUsage(14).setContentType(2).build()).setAcceptsDelayedFocusGain(true);
                C1117410f4i c1117410f4i = floatGuideVideoPlayerManager.LJIIL;
                if (c1117410f4i != null) {
                    CallbackContextCarrier.captureAndSet(c1117410f4i);
                }
                AudioFocusRequest audioFocusRequestBuild = acceptsDelayedFocusGain.setOnAudioFocusChangeListener(c1117410f4i).build();
                floatGuideVideoPlayerManager.LJIIJJI = audioFocusRequestBuild;
                AudioManager audioManager2 = floatGuideVideoPlayerManager.LJIIJ;
                if (audioManager2 == null || GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_player_AudioFocusLancet_requestAudioFocus_com_ss_android_ugc_aweme_lancet_LowMemoryOptLancet_requestAudioFocus(audioManager2, audioFocusRequestBuild) != 1) {
                    return;
                }
            } else if (audioManager == null || (numValueOf = Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_player_AudioFocusLancet_requestAudioFocus_com_ss_android_ugc_aweme_lancet_LowMemoryOptLancet_requestAudioFocus(audioManager, floatGuideVideoPlayerManager.LJIIL, 3, 1))) == null || numValueOf.intValue() != 1) {
                return;
            }
            if (!floatGuideVideoPlayerManager.LJI()) {
                int iLIZ = C1120160f99.LIZ();
                floatGuideVideoPlayerManager.LJIIZILJ = iLIZ;
                if (iLIZ == 1) {
                    TTVideoEngine.setIntValue(961, 0);
                }
                ISimPlayer iSimPlayerCreatePlayer = ISimPlayerService.Companion.get().createPlayer();
                floatGuideVideoPlayerManager.LJII = iSimPlayerCreatePlayer;
                if (iSimPlayerCreatePlayer != null) {
                    iSimPlayerCreatePlayer.setLoop(true);
                }
                ISimPlayer iSimPlayer = floatGuideVideoPlayerManager.LJII;
                if (iSimPlayer != null) {
                    iSimPlayer.setOnUIPlayListener(new OnUIPlayListener() { // from class: X.0XyJ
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
                        public final void onPlayCompleted(String str) {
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
                        public final /* synthetic */ void onPlayFailed(String str, MediaError mediaError, PlayerEvent playerEvent) {
                            OnUIPlayListener.CC.$default$onPlayFailed(this, str, mediaError, playerEvent);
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
                        public final void onPlayPause(String str) {
                            floatGuideVideoPlayerManager.LIZJ(true);
                        }

                        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                        public final void onPlayPrepare(String str) {
                            floatGuideVideoPlayerManager.LIZJ(true);
                        }

                        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                        public final void onResumePlay(String str) {
                            floatGuideVideoPlayerManager.LIZJ(true);
                        }

                        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                        public final void onPlayFailed(String str, MediaError mediaError) {
                            floatGuideVideoPlayerManager.LJ(null);
                        }

                        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                        public final void onRenderFirstFrame(String str, PlayerFirstFrameEvent playerFirstFrameEvent) {
                            OnUIPlayListener.CC.$default$onRenderFirstFrame(this, str, playerFirstFrameEvent);
                            floatGuideVideoPlayerManager.LIZJ(true);
                            TrackerAttributionWrapper.LIZLLL("close_friends_widget_guide_video_play", "com.ss.android.ugc.aweme.closefriends.widget.guide.FloatGuideVideoPlayerManager", "com.ss.android.ugc.aweme.closefriends.widget.guide.FloatGuideVideoPlayerManager$playFloatGuideVideo$1", "onRenderFirstFrame", "(Ljava/lang/String;Lcom/ss/android/ugc/playerkit/model/PlayerFirstFrameEvent;)V", "0");
                        }
                    });
                }
                C2165608Tr c2165608Tr = new C2165608Tr();
                c2165608Tr.LJIIJJI = true;
                c2165608Tr.LJIIL = 2000L;
                C1120000f8t c1120000f8tLJFF = floatGuideVideoPlayerManager.LJFF();
                int iLJI = c1120000f8tLJFF.LJI();
                int iLIZJ = c1120000f8tLJFF.LIZJ();
                float f = 1.0f;
                float f2 = (iLJI * 1.0f) / iLIZJ;
                if (iLIZJ > iLJI) {
                    f = 0.45f;
                }
                int iMin = Math.min((int) (f * ((Number) floatGuideVideoPlayerManager.LJ.getValue()).intValue()), ((Number) floatGuideVideoPlayerManager.LJ.getValue()).intValue() - (((Number) floatGuideVideoPlayerManager.LJI.getValue()).intValue() * 2));
                Pair pair = new Pair(Integer.valueOf(iMin), Integer.valueOf((int) (iMin / f2)));
                c2165608Tr.LJI = new Triple<>(pair.getFirst(), pair.getSecond(), null);
                c2165608Tr.LIZ = new ALambdaS856S0100000_25(floatGuideVideoPlayerManager, 132);
                c2165608Tr.LJIILIIL = new ALambdaS909S0100000_25(floatGuideVideoPlayerManager, 59);
                c2165608Tr.LIZLLL = new ACListenerS42S0100000_4(floatGuideVideoPlayerManager, 172);
                c2165608Tr.LIZIZ = new ALambdaS856S0100000_25(floatGuideVideoPlayerManager, 133);
                c2165608Tr.LIZJ = new Function1<Bundle, Unit>() { // from class: com.ss.android.ugc.aweme.closefriends.widget.guide.FloatGuideVideoPlayerManager$playFloatGuideVideo$config$1$5
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(Bundle bundle) {
                        AudioManager audioManager3;
                        if (floatGuideVideoPlayerManager.LJIIZILJ == 1) {
                            TTVideoEngine.setIntValue(961, 1);
                        }
                        FloatGuideVideoPlayerManager.LJIIIZ(floatGuideVideoPlayerManager, false, 2);
                        ISimPlayer iSimPlayer2 = floatGuideVideoPlayerManager.LJII;
                        if (iSimPlayer2 != null) {
                            iSimPlayer2.release();
                        }
                        FloatGuideVideoPlayerManager floatGuideVideoPlayerManager2 = floatGuideVideoPlayerManager;
                        if (Build.VERSION.SDK_INT >= 26) {
                            AudioFocusRequest audioFocusRequest = floatGuideVideoPlayerManager2.LJIIJJI;
                            if (audioFocusRequest != null && (audioManager3 = floatGuideVideoPlayerManager2.LJIIJ) != null) {
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_player_AudioFocusLancet_abandonAudioFocusRequest(audioManager3, audioFocusRequest);
                            }
                        } else {
                            C1117410f4i c1117410f4i2 = floatGuideVideoPlayerManager2.LJIIL;
                            AudioManager audioManager4 = floatGuideVideoPlayerManager2.LJIIJ;
                            if (audioManager4 != null) {
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_player_AudioFocusLancet_abandonAudioFocus(audioManager4, c1117410f4i2);
                            }
                        }
                        return Unit.INSTANCE;
                    }
                };
                floatGuideVideoPlayerManager.LJIIIZ = new FloatWinMgr(c2165608Tr);
                C1117140f4H.LIZ(floatGuideVideoPlayerManager.LIZ);
                FloatWinMgr floatWinMgr = floatGuideVideoPlayerManager.LJIIIZ;
                if (floatWinMgr != null) {
                    floatWinMgr.LJIIIIZZ();
                }
            }
        }
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_closefriends_widget_guide_CloseFriendsWidgetGuideDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(BaseBottomShareDialog baseBottomShareDialog) {
        super.show();
        DialogLancet.injectIfEnable(baseBottomShareDialog);
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_closefriends_widget_guide_CloseFriendsWidgetGuideDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(BaseBottomShareDialog baseBottomShareDialog) {
        INVOKESPECIAL_com_ss_android_ugc_aweme_closefriends_widget_guide_CloseFriendsWidgetGuideDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(baseBottomShareDialog);
        C1254790ieI.LIZ(baseBottomShareDialog);
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_closefriends_widget_guide_CloseFriendsWidgetGuideDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(BaseBottomShareDialog baseBottomShareDialog) {
        if (EnableUIActionAddFeMsgSetting.enable) {
            UIActionUtil.INSTANCE.callStartDialog(baseBottomShareDialog);
        }
        super.onStart();
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_closefriends_widget_guide_CloseFriendsWidgetGuideDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(BaseBottomShareDialog baseBottomShareDialog) {
        Intrinsics.checkNotNull(baseBottomShareDialog, "null cannot be cast to non-null type android.app.Dialog");
        if (HomeGrayConfigMigrateExp.INSTANCE.getEnable()) {
            GlobalGrayManagerOp.INSTANCE.tryApplyToDialog(baseBottomShareDialog);
        } else {
            GlobalGrayManager.INSTANCE.tryApplyToDialog(baseBottomShareDialog);
        }
        INVOKESPECIAL_com_ss_android_ugc_aweme_closefriends_widget_guide_CloseFriendsWidgetGuideDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(baseBottomShareDialog);
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_closefriends_widget_guide_CloseFriendsWidgetGuideDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(BaseBottomShareDialog baseBottomShareDialog) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            INVOKESPECIAL_com_ss_android_ugc_aweme_closefriends_widget_guide_CloseFriendsWidgetGuideDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(baseBottomShareDialog);
        } else {
            ModalEventMonitor.record(3, baseBottomShareDialog.getClass().getName());
            INVOKESPECIAL_com_ss_android_ugc_aweme_closefriends_widget_guide_CloseFriendsWidgetGuideDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(baseBottomShareDialog);
        }
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_closefriends_widget_guide_CloseFriendsWidgetGuideDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(BaseBottomShareDialog baseBottomShareDialog) {
        DialogType dialogType;
        INVOKESPECIAL_com_ss_android_ugc_aweme_closefriends_widget_guide_CloseFriendsWidgetGuideDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(baseBottomShareDialog);
        if (baseBottomShareDialog instanceof AlertDialog) {
            dialogType = DialogType.INTERNAL_ALERT;
        } else if ((baseBottomShareDialog instanceof BottomSheetDialog) || (baseBottomShareDialog instanceof com.bytedance.dux.panel.BottomSheetDialog)) {
            dialogType = DialogType.BOTTOM_SHEET;
        } else if (baseBottomShareDialog.getClass().getSimpleName().equals("AwemeCancelableProgressDialog")) {
            dialogType = DialogType.CANCELABLE_PROGRESS_DIALOG;
        } else {
            dialogType = null;
        }
        com.ss.android.ugc.aweme.teen.host.lancet.DialogLancet.addEyeProtectionMaskView(baseBottomShareDialog, dialogType);
        TeenDialogMonitor.INSTANCE.monitorDialogShow(baseBottomShareDialog);
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_closefriends_widget_guide_CloseFriendsWidgetGuideDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(BaseBottomShareDialog baseBottomShareDialog) {
        INVOKESPECIAL_com_ss_android_ugc_aweme_closefriends_widget_guide_CloseFriendsWidgetGuideDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(baseBottomShareDialog);
        if (GlobalDialogMonitorOpt.LIZ()) {
            if ((baseBottomShareDialog instanceof Dialog) && baseBottomShareDialog != null) {
                C2252541CzJ.LIZIZ.LIZJ(baseBottomShareDialog);
            }
        } else {
            C2252541CzJ c2252541CzJ = C2252541CzJ.LIZIZ;
            if (c2252541CzJ.LIZIZ() && (baseBottomShareDialog instanceof Dialog) && baseBottomShareDialog != null) {
                c2252541CzJ.LJIIIIZZ(baseBottomShareDialog);
            }
        }
        if (DialogTraceMonitorExp.LIZ() && (baseBottomShareDialog instanceof Dialog) && baseBottomShareDialog != null) {
            C2252541CzJ.LIZIZ.LJIIJJI(baseBottomShareDialog);
        }
        C2252511CzG c2252511CzG = C2252511CzG.LIZIZ;
        if (c2252511CzG.enable() && (baseBottomShareDialog instanceof Dialog) && baseBottomShareDialog != null) {
            c2252511CzG.LIZIZ(new C1865307Ce(baseBottomShareDialog));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CloseFriendsWidgetGuideDialog(Context activity, boolean z, boolean z2, Bundle bundle) {
        super(activity);
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.activity = activity;
        this.fromAutoInstallFailed = z;
        this.isAutoPop = z2;
        this.bundle = bundle;
    }
}
