package com.bytedance.android.ug.expore.widget.guide;

import X.C0QSG;
import X.C1115890f2G;
import X.C1117400f4h;
import X.C1117710f5C;
import X.C1120020f8v;
import X.C1120160f99;
import X.C1120280f9L;
import X.C1254790ieI;
import X.C1669160tQd;
import X.C1865307Ce;
import X.C2165608Tr;
import X.C2252511CzG;
import X.C2252541CzJ;
import Y.ACListenerS42S0100000_4;
import android.app.Dialog;
import android.content.Context;
import android.media.AudioAttributes;
import android.media.AudioFocusRequest;
import android.media.AudioManager;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.widget.FrameLayout;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.ug.expore.widget.experiment.TaskPageWidgetSettings;
import com.bytedance.android.ug.expore.widget.guide.TaskPageWidgetGuideDialog;
import com.bytedance.common.utility.DeviceUtils;
import com.bytedance.geckox.GeckoClient;
import com.bytedance.geckox.GeckoClientManager;
import com.bytedance.geckox.OptionCheckUpdateParams;
import com.bytedance.geckox.model.CheckRequestBodyModel;
import com.bytedance.ies.bullet.base.BulletSdk;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.uikit.dialog.AlertDialog;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scalpel.scenemanager.lancet.common.DialogLancet;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.example.ug.explore.api.widget.guide.UGBaseBottomShareDialog;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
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
import com.ss.android.ugc.aweme.utils.GeckoUtils;
import com.ss.android.ugc.aweme.video.simplayer.ISimPlayer;
import com.ss.android.ugc.aweme.video.simplayer.ISimPlayerService;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.playerkit.model.BarrageMaskData;
import com.ss.android.ugc.playerkit.model.MediaError;
import com.ss.android.ugc.playerkit.model.PlayerEvent;
import com.ss.android.ugc.playerkit.model.PlayerFirstFrameEvent;
import com.ss.ttvideoengine.TTVideoEngine;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS856S0100000_25;
import kotlin.jvm.internal.ALambdaS909S0100000_25;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

@Deprecated(message = "功能已迁移，线上实验开启后无问题即可下掉实现")
/* loaded from: classes19.dex */
public final class TaskPageWidgetGuideDialog extends UGBaseBottomShareDialog {
    public static final C1120280f9L Companion = new Object() { // from class: X.0f9L
    };
    public final String BRAND_HONOR;
    public final Context activity;
    public TaskPageWidgetGuideLayout guideLayout;
    public boolean hasRequestPermission;
    public final boolean isEnableUserTips;
    public int mCurrentStep;
    public String mEnterFrom;
    public int peekHeight;

    public static void com_bytedance_android_ug_expore_widget_guide_TaskPageWidgetGuideLayout_fork_by_sceneContext_setId(TaskPageWidgetGuideLayout taskPageWidgetGuideLayout, int i) {
        taskPageWidgetGuideLayout.setId(i);
        SceneContextHookUtil.setViewInvokePoint(taskPageWidgetGuideLayout, "com.bytedance.android.ug.expore.widget.guide.TaskPageWidgetGuideDialog.getContentView()");
    }

    @Override // com.example.ug.explore.api.widget.guide.UGBaseBottomShareDialog, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    public final Context getActivity() {
        return this.activity;
    }

    public final String getBRAND_HONOR() {
        return this.BRAND_HONOR;
    }

    public final boolean isEnableUserTips() {
        return this.isEnableUserTips;
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void onStart() {
        INVOKESPECIAL_com_bytedance_android_ug_expore_widget_guide_TaskPageWidgetGuideDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(this);
    }

    @Override // com.example.ug.explore.api.widget.guide.UGBaseBottomShareDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void onStop() {
        ISimPlayer iSimPlayer;
        super.onStop();
        TaskPageWidgetGuideLayout taskPageWidgetGuideLayout = this.guideLayout;
        if (taskPageWidgetGuideLayout != null && (iSimPlayer = taskPageWidgetGuideLayout.l) != null) {
            iSimPlayer.release();
        }
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        super.dismiss();
        if (this.mEnterFrom.length() == 0) {
            C1117710f5C.LIZJ(String.valueOf(this.mCurrentStep), "blank_area");
        }
        this.mEnterFrom = "";
    }

    @Override // com.example.ug.explore.api.widget.guide.UGBaseBottomShareDialog
    public View getContentView() {
        TaskPageWidgetGuideLayout taskPageWidgetGuideLayout = new TaskPageWidgetGuideLayout(this.activity, null);
        com_bytedance_android_ug_expore_widget_guide_TaskPageWidgetGuideLayout_fork_by_sceneContext_setId(taskPageWidgetGuideLayout, R.id.z1x);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(taskPageWidgetGuideLayout, new FrameLayout.LayoutParams(-1, -1));
        taskPageWidgetGuideLayout.onFinishInflate();
        return taskPageWidgetGuideLayout;
    }

    @Override // com.example.ug.explore.api.widget.guide.UGBaseBottomShareDialog
    public void onHostResume() {
        super.onHostResume();
        if (this.hasRequestPermission) {
            this.hasRequestPermission = false;
            if (C1669160tQd.LIZIZ()) {
                dismiss("onHostResume");
                playFloatGuideVideo();
            } else {
                dismiss("onHostResume");
                Context context = getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                C1115890f2G.LIZ(context);
            }
        }
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialog, android.app.Dialog
    public void show() {
        INVOKESPECIAL_com_bytedance_android_ug_expore_widget_guide_TaskPageWidgetGuideDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(this);
        if (this.peekHeight == 0) {
            TaskPageWidgetGuideLayout taskPageWidgetGuideLayout = this.guideLayout;
            int measuredHeight = 0;
            if (taskPageWidgetGuideLayout != null) {
                taskPageWidgetGuideLayout.measure(0, 0);
            }
            TaskPageWidgetGuideLayout taskPageWidgetGuideLayout2 = this.guideLayout;
            if (taskPageWidgetGuideLayout2 != null) {
                measuredHeight = taskPageWidgetGuideLayout2.getMeasuredHeight();
            }
            this.peekHeight = measuredHeight;
            BottomSheetBehavior bottomSheetBehaviorFrom = BottomSheetBehavior.from(findViewById(R.id.ehu));
            int peekHeight = this.peekHeight;
            if (peekHeight == 0) {
                peekHeight = bottomSheetBehaviorFrom.getPeekHeight();
            }
            bottomSheetBehaviorFrom.setPeekHeight(peekHeight);
        }
    }

    @Override // com.example.ug.explore.api.widget.guide.UGBaseBottomShareDialog
    public void initView() {
        super.initView();
        TaskPageWidgetGuideLayout taskPageWidgetGuideLayout = (TaskPageWidgetGuideLayout) findViewById(R.id.z1x);
        this.guideLayout = taskPageWidgetGuideLayout;
        if (taskPageWidgetGuideLayout != null) {
            taskPageWidgetGuideLayout.setUserTipsVisibility(this.isEnableUserTips);
        }
        TaskPageWidgetGuideLayout taskPageWidgetGuideLayout2 = this.guideLayout;
        if (taskPageWidgetGuideLayout2 != null) {
            taskPageWidgetGuideLayout2.setWidgetGuideLayoutListener(new C0QSG() { // from class: X.0f5Q
                @Override // X.C0QSG
                public final void onClose() {
                    this.LIZ.dismiss("onClose");
                }

                @Override // X.C0QSG
                public final void LIZIZ() {
                    String str;
                    String userTipsUrl = TaskPageWidgetSettings.LIZ().getUserTipsUrl();
                    BulletSdk bulletSdk = BulletSdk.INSTANCE;
                    Context activity = this.LIZ.getActivity();
                    Uri uri = Uri.parse(userTipsUrl);
                    Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
                    boolean zOpen = bulletSdk.open(activity, uri, null, "default_bid");
                    EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                    if (zOpen) {
                        str = "success";
                    } else {
                        str = "failed";
                    }
                    eventMapBuilderNewBuilder.appendParam("status", str);
                    eventMapBuilderNewBuilder.appendParam("enter_from", "task_page_widget");
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("dylite_app_widget_user_tips_click", eventMapBuilderNewBuilder.builder(), "com.bytedance.android.ug.expore.widget.mob.AppWidgetMonitorUtils", "com.bytedance.android.ug.expore.widget.mob.AppWidgetMonitorUtils", "mobAppWidgetUerTipsClick", "(ZLjava/lang/String;)V", "0");
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("onUserTipsClicked is called, BulletSdk open userTipsUrl =");
                    sb.append(userTipsUrl);
                    sb.append(", the result = ");
                    sb.append(zOpen);
                    ALog.i("TaskPageWidgetGuideDialog", StringBuilderCache.release(sb));
                    C1117650f56.LIZ(this.LIZ.mCurrentStep, "problem");
                }

                @Override // X.C0QSG
                public final void onFinish() {
                    boolean zLIZ;
                    if (TaskPageWidgetSettings.LIZ().isEnableVideoGuide()) {
                        if (C1669160tQd.LIZIZ()) {
                            this.LIZ.dismiss("onFinish");
                            this.LIZ.playFloatGuideVideo();
                        } else {
                            TaskPageWidgetGuideDialog taskPageWidgetGuideDialog = this.LIZ;
                            if (DeviceUtils.isEmui() && TaskPageWidgetSettings.LIZ().isEnableFloatPremission()) {
                                Context context = this.LIZ.getContext();
                                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                                zLIZ = C1669160tQd.LIZ(context);
                            } else {
                                zLIZ = false;
                            }
                            taskPageWidgetGuideDialog.hasRequestPermission = zLIZ;
                            TaskPageWidgetGuideDialog taskPageWidgetGuideDialog2 = this.LIZ;
                            if (!taskPageWidgetGuideDialog2.hasRequestPermission) {
                                taskPageWidgetGuideDialog2.dismiss("onFinish");
                                Context context2 = this.LIZ.getContext();
                                Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                                C1115890f2G.LIZ(context2);
                            }
                        }
                    } else {
                        this.LIZ.dismiss("onFinish");
                        Context context3 = this.LIZ.getContext();
                        Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
                        C1115890f2G.LIZ(context3);
                    }
                    C1117650f56.LIZ(this.LIZ.mCurrentStep, "add");
                }

                @Override // X.C0QSG
                public final void LIZ(int i) {
                    if (i != 1) {
                        if (i == 4) {
                            ALog.i("TaskPageWidgetGuideDialog", "onTaskPageWidgetGuideLastPageShow");
                        }
                    } else {
                        ALog.i("TaskPageWidgetGuideDialog", "onTaskPageWidgetGuideFirstPageShow");
                    }
                    this.LIZ.mCurrentStep = i;
                    EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                    eventMapBuilderNewBuilder.appendParam("type", i);
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("dynamic_add_guide_show", eventMapBuilderNewBuilder.builder(), "com.bytedance.android.ug.expore.widget.mob.TaskPageWidgetMobUtils", "com.bytedance.android.ug.expore.widget.mob.TaskPageWidgetMobUtils", "mobDynamicAddGuideShowEvent", "(I)V", "0");
                }
            });
        }
        Lazy lazy = TaskPageWidgetGuideResManager.LIZ;
        if (!GeckoUtils.checkIsExists("task_page_widget_guide_video")) {
            OptionCheckUpdateParams optionCheckUpdateParams = new OptionCheckUpdateParams();
            optionCheckUpdateParams.setLazyUpdate(true);
            GeckoClientManager geckoClientManager = GeckoClientManager.INSTANCE;
            Lazy lazy2 = TaskPageWidgetGuideResManager.LIZ;
            GeckoClient geckoClientFromRegister = geckoClientManager.getGeckoClientFromRegister((String) lazy2.getValue());
            if (geckoClientFromRegister != null) {
                HashMap map = new HashMap();
                ArrayList arrayList = new ArrayList();
                arrayList.add(new CheckRequestBodyModel.TargetChannel("task_page_widget_guide_video"));
                map.put(lazy2.getValue(), arrayList);
                geckoClientFromRegister.checkUpdateMulti((String) null, map, optionCheckUpdateParams);
            }
        }
        TaskPageWidgetGuideLayout taskPageWidgetGuideLayout3 = this.guideLayout;
        if (taskPageWidgetGuideLayout3 != null) {
            taskPageWidgetGuideLayout3.setStep(1);
        }
    }

    public final void playFloatGuideVideo() {
        Object systemService;
        AudioManager audioManager;
        Integer numValueOf;
        float f;
        if (FloatGuideVideoPlayerManager.LJJII == null) {
            FloatGuideVideoPlayerManager.LJJII = new FloatGuideVideoPlayerManager(this.activity);
        }
        final FloatGuideVideoPlayerManager floatGuideVideoPlayerManager = FloatGuideVideoPlayerManager.LJJII;
        if (floatGuideVideoPlayerManager != null) {
            if (floatGuideVideoPlayerManager.LJI()) {
                Context context = getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                C1115890f2G.LIZ(context);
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
                C1117400f4h c1117400f4h = floatGuideVideoPlayerManager.LJIIL;
                if (c1117400f4h != null) {
                    CallbackContextCarrier.captureAndSet(c1117400f4h);
                }
                AudioFocusRequest audioFocusRequestBuild = acceptsDelayedFocusGain.setOnAudioFocusChangeListener(c1117400f4h).build();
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
                    iSimPlayer.setOnUIPlayListener(new OnUIPlayListener() { // from class: X.0XyI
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
                            TrackerAttributionWrapper.LIZLLL("task_page_widget_guide_video_play", "com.bytedance.android.ug.expore.widget.guide.FloatGuideVideoPlayerManager", "com.bytedance.android.ug.expore.widget.guide.FloatGuideVideoPlayerManager$playFloatGuideVideo$1", "onRenderFirstFrame", "(Ljava/lang/String;Lcom/ss/android/ugc/playerkit/model/PlayerFirstFrameEvent;)V", "0");
                        }
                    });
                }
                C2165608Tr c2165608Tr = new C2165608Tr();
                c2165608Tr.LJIIJJI = true;
                c2165608Tr.LJIIL = 2000L;
                C1120020f8v c1120020f8vLJFF = floatGuideVideoPlayerManager.LJFF();
                int iLJI = c1120020f8vLJFF.LJI();
                int iLIZJ = c1120020f8vLJFF.LIZJ();
                float f2 = (iLJI * 1.0f) / iLIZJ;
                if (iLIZJ > iLJI) {
                    f = 0.45f;
                } else {
                    f = 0.67f;
                }
                int iMin = Math.min((int) (f * ((Number) floatGuideVideoPlayerManager.LJ.getValue()).intValue()), ((Number) floatGuideVideoPlayerManager.LJ.getValue()).intValue() - (((Number) floatGuideVideoPlayerManager.LJI.getValue()).intValue() * 2));
                Pair pair = new Pair(Integer.valueOf(iMin), Integer.valueOf((int) (iMin / f2)));
                c2165608Tr.LJI = new Triple<>(pair.getFirst(), pair.getSecond(), null);
                c2165608Tr.LIZ = new ALambdaS856S0100000_25(floatGuideVideoPlayerManager, 11);
                c2165608Tr.LJIILIIL = new ALambdaS909S0100000_25(floatGuideVideoPlayerManager, 14);
                c2165608Tr.LIZLLL = new ACListenerS42S0100000_4(floatGuideVideoPlayerManager, 52);
                c2165608Tr.LIZIZ = new ALambdaS856S0100000_25(floatGuideVideoPlayerManager, 12);
                c2165608Tr.LIZJ = new Function1<Bundle, Unit>() { // from class: com.bytedance.android.ug.expore.widget.guide.FloatGuideVideoPlayerManager$playFloatGuideVideo$config$1$5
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
                            C1117400f4h c1117400f4h2 = floatGuideVideoPlayerManager2.LJIIL;
                            AudioManager audioManager4 = floatGuideVideoPlayerManager2.LJIIJ;
                            if (audioManager4 != null) {
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_player_AudioFocusLancet_abandonAudioFocus(audioManager4, c1117400f4h2);
                            }
                        }
                        return Unit.INSTANCE;
                    }
                };
                floatGuideVideoPlayerManager.LJIIIZ = new FloatWinMgr(c2165608Tr);
                C1115890f2G.LIZ(floatGuideVideoPlayerManager.LIZ);
                FloatWinMgr floatWinMgr = floatGuideVideoPlayerManager.LJIIIZ;
                if (floatWinMgr != null) {
                    floatWinMgr.LJIIIIZZ();
                }
            }
        }
    }

    public static void INVOKESPECIAL_com_bytedance_android_ug_expore_widget_guide_TaskPageWidgetGuideDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(UGBaseBottomShareDialog uGBaseBottomShareDialog) {
        super.show();
        DialogLancet.injectIfEnable(uGBaseBottomShareDialog);
    }

    public static void INVOKESPECIAL_com_bytedance_android_ug_expore_widget_guide_TaskPageWidgetGuideDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(UGBaseBottomShareDialog uGBaseBottomShareDialog) {
        INVOKESPECIAL_com_bytedance_android_ug_expore_widget_guide_TaskPageWidgetGuideDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(uGBaseBottomShareDialog);
        C1254790ieI.LIZ(uGBaseBottomShareDialog);
    }

    public static void INVOKESPECIAL_com_bytedance_android_ug_expore_widget_guide_TaskPageWidgetGuideDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(UGBaseBottomShareDialog uGBaseBottomShareDialog) {
        if (EnableUIActionAddFeMsgSetting.enable) {
            UIActionUtil.INSTANCE.callStartDialog(uGBaseBottomShareDialog);
        }
        super.onStart();
    }

    public final void dismiss(String enterFrom) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        this.mEnterFrom = enterFrom;
        dismiss();
    }

    public static void INVOKESPECIAL_com_bytedance_android_ug_expore_widget_guide_TaskPageWidgetGuideDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(UGBaseBottomShareDialog uGBaseBottomShareDialog) {
        Intrinsics.checkNotNull(uGBaseBottomShareDialog, "null cannot be cast to non-null type android.app.Dialog");
        if (HomeGrayConfigMigrateExp.INSTANCE.getEnable()) {
            GlobalGrayManagerOp.INSTANCE.tryApplyToDialog(uGBaseBottomShareDialog);
        } else {
            GlobalGrayManager.INSTANCE.tryApplyToDialog(uGBaseBottomShareDialog);
        }
        INVOKESPECIAL_com_bytedance_android_ug_expore_widget_guide_TaskPageWidgetGuideDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(uGBaseBottomShareDialog);
    }

    public static void INVOKESPECIAL_com_bytedance_android_ug_expore_widget_guide_TaskPageWidgetGuideDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(UGBaseBottomShareDialog uGBaseBottomShareDialog) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            INVOKESPECIAL_com_bytedance_android_ug_expore_widget_guide_TaskPageWidgetGuideDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(uGBaseBottomShareDialog);
        } else {
            ModalEventMonitor.record(3, uGBaseBottomShareDialog.getClass().getName());
            INVOKESPECIAL_com_bytedance_android_ug_expore_widget_guide_TaskPageWidgetGuideDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(uGBaseBottomShareDialog);
        }
    }

    public static void INVOKESPECIAL_com_bytedance_android_ug_expore_widget_guide_TaskPageWidgetGuideDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(UGBaseBottomShareDialog uGBaseBottomShareDialog) {
        DialogType dialogType;
        INVOKESPECIAL_com_bytedance_android_ug_expore_widget_guide_TaskPageWidgetGuideDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(uGBaseBottomShareDialog);
        if (uGBaseBottomShareDialog instanceof AlertDialog) {
            dialogType = DialogType.INTERNAL_ALERT;
        } else if ((uGBaseBottomShareDialog instanceof BottomSheetDialog) || (uGBaseBottomShareDialog instanceof com.bytedance.dux.panel.BottomSheetDialog)) {
            dialogType = DialogType.BOTTOM_SHEET;
        } else if (uGBaseBottomShareDialog.getClass().getSimpleName().equals("AwemeCancelableProgressDialog")) {
            dialogType = DialogType.CANCELABLE_PROGRESS_DIALOG;
        } else {
            dialogType = null;
        }
        com.ss.android.ugc.aweme.teen.host.lancet.DialogLancet.addEyeProtectionMaskView(uGBaseBottomShareDialog, dialogType);
        TeenDialogMonitor.INSTANCE.monitorDialogShow(uGBaseBottomShareDialog);
    }

    public static void INVOKESPECIAL_com_bytedance_android_ug_expore_widget_guide_TaskPageWidgetGuideDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(UGBaseBottomShareDialog uGBaseBottomShareDialog) {
        INVOKESPECIAL_com_bytedance_android_ug_expore_widget_guide_TaskPageWidgetGuideDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(uGBaseBottomShareDialog);
        if (GlobalDialogMonitorOpt.LIZ()) {
            if ((uGBaseBottomShareDialog instanceof Dialog) && uGBaseBottomShareDialog != null) {
                C2252541CzJ.LIZIZ.LIZJ(uGBaseBottomShareDialog);
            }
        } else {
            C2252541CzJ c2252541CzJ = C2252541CzJ.LIZIZ;
            if (c2252541CzJ.LIZIZ() && (uGBaseBottomShareDialog instanceof Dialog) && uGBaseBottomShareDialog != null) {
                c2252541CzJ.LJIIIIZZ(uGBaseBottomShareDialog);
            }
        }
        if (DialogTraceMonitorExp.LIZ() && (uGBaseBottomShareDialog instanceof Dialog) && uGBaseBottomShareDialog != null) {
            C2252541CzJ.LIZIZ.LJIIJJI(uGBaseBottomShareDialog);
        }
        C2252511CzG c2252511CzG = C2252511CzG.LIZIZ;
        if (c2252511CzG.enable() && (uGBaseBottomShareDialog instanceof Dialog) && uGBaseBottomShareDialog != null) {
            c2252511CzG.LIZIZ(new C1865307Ce(uGBaseBottomShareDialog));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TaskPageWidgetGuideDialog(Context activity, boolean z) {
        super(activity, false, R.style.__res_0x7f120ce4);
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.activity = activity;
        this.isEnableUserTips = z;
        this.mCurrentStep = -1;
        this.BRAND_HONOR = "honor";
        this.mEnterFrom = "";
    }
}
