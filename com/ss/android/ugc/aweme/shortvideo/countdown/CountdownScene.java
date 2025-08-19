package com.ss.android.ugc.aweme.shortvideo.countdown;

import X.AbstractC2274651Dts;
import X.C05U6;
import X.C0R63;
import X.C0RKJ;
import X.C0XNL;
import X.C1362905Ey;
import X.C1473905j4;
import X.C1DSH;
import X.C1FT3;
import X.C2235811CWa;
import X.C2274461DtZ;
import X.C2311451FSy;
import X.C690760QwR;
import X.C692310Qyw;
import X.C694390R5m;
import X.C841800WtT;
import X.HandlerC285110Azi;
import X.InterfaceC1362805Ex;
import X.InterfaceC2250071CvK;
import X.InterfaceC2311401FSt;
import X.InterfaceC2311421FSv;
import X.InterfaceC683340QkT;
import X.InterpolatorC1392700mEj;
import Y.ACListenerS40S0100000_2;
import android.animation.ObjectAnimator;
import android.app.Activity;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.accessibility.AccessibilityEvent;
import android.widget.RadioGroup;
import android.widget.SeekBar;
import android.widget.TextView;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.als.ui.UIScene;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.radio.DuxRadio;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.mute.api.IVoiceSceneService;
import com.ss.android.ugc.aweme.mute.api.MuteModeService;
import com.ss.android.ugc.aweme.port.internal.VideoRecordPreferences;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import com.ss.android.ugc.aweme.shortvideo.AVMusicWaveBean;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.countdown.CountdownScene;
import com.ss.android.ugc.aweme.shortvideo.countdown.CountdownState;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.permission.CreativePermissionManager;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.aweme.shortvideo.widget.VolumeTapsView;
import com.ss.android.ugc.aweme.tools.countdown.CountdownShootMode;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.Arrays;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS314S0000000_16;
import kotlin.jvm.internal.AFLambdaS346S0000000_48;
import kotlin.jvm.internal.ALambdaS20S0100001_16;
import kotlin.jvm.internal.ALambdaS272S0300000_50;
import kotlin.jvm.internal.ALambdaS489S0200000_16;
import kotlin.jvm.internal.ALambdaS881S0100000_50;
import kotlin.jvm.internal.ALambdaS900S0100000_16;
import kotlin.jvm.internal.ALambdaS921S0100000_37;
import kotlin.jvm.internal.ALambdaS934S0100000_50;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.math.MathKt__MathJVMKt;
import t.TimonTransmit;

/* loaded from: classes47.dex */
public final class CountdownScene extends UIScene<CountdownState, Unit> {
    public static final C2311451FSy Companion = new C2311451FSy();
    public final C2235811CWa accessibilityDelegate;
    public TextView anchorTextView;
    public DuxRadio countDownLongView;
    public int countDownMode;
    public DuxRadio countDownShortView;
    public RadioGroup countDownSwitchView;
    public TextView countDownTitleTextView;
    public ViewGroup countDownTitleView;
    public View countdownPanel;
    public ViewGroup countdownSelectStopTimeView;
    public CountdownShootMode countdownShootMode;
    public RadioGroup countdownShootModeSwitchView;
    public final Lazy enableCountdownOpt$delegate;
    public final Lazy enableCountdownSupportMusicLoop$delegate;
    public TextView endTextView;
    public String endTime;
    public final boolean isMuteSwitchOpen;
    public C1FT3 onClickRecordListener;
    public final CountdownScene$onProgressListener$1 onProgressListener;
    public InterfaceC2311421FSv onSwitchCountdownListener;
    public InterfaceC2311401FSt onSwitchCountdownShootModeListener;
    public InterfaceC1362805Ex onVisibilityListener;
    public TextView record;
    public HandlerC285110Azi safeHandler;
    public ShortVideoContext shortVideoContext;
    public boolean startRecord;
    public TextView startTextView;
    public String startTime;
    public InterfaceC683340QkT tenToast;
    public InterfaceC683340QkT threeToast;
    public final PrivateCountdownComponent viewModel;
    public InterfaceC2250071CvK voiceScene;
    public final Lazy voiceSceneService$delegate;
    public VolumeTapsView volumeTapsView;

    @JvmStatic
    public static final CountdownScene create(String str, AVMusicWaveBean aVMusicWaveBean, UrlModel urlModel, long j, long j2, long j3, long j4, boolean z, CountdownShootMode countdownShootMode) {
        Companion.getClass();
        return C2311451FSy.LIZ(str, aVMusicWaveBean, urlModel, j, j2, j3, j4, z, countdownShootMode);
    }

    private final void mobSwitchCountDown() {
        CreativeMonitorExperiment.LJII("select_countdown_type", new ALambdaS900S0100000_16(this, 427));
    }

    private final void mobSwitchCountdownShootMode() {
        CreativeMonitorExperiment.LJII("select_countdown_mode", new ALambdaS900S0100000_16(this, 428));
    }

    private final boolean shouldProcessMuteMode() {
        if (getEnableCountdownOpt() && this.isMuteSwitchOpen) {
            return true;
        }
        return false;
    }

    public final String getCurrentCountDownMob() {
        if (this.countDownMode == 3) {
            return "3s";
        }
        return "10s";
    }

    public final boolean getEnableCountdownOpt() {
        return ((Boolean) this.enableCountdownOpt$delegate.getValue()).booleanValue();
    }

    public final boolean getEnableCountdownSupportMusicLoop() {
        return ((Boolean) this.enableCountdownSupportMusicLoop$delegate.getValue()).booleanValue();
    }

    public final IVoiceSceneService getVoiceSceneService() {
        return (IVoiceSceneService) this.voiceSceneService$delegate.getValue();
    }

    private final void adjustRadioGroupWidth() {
        ViewGroup viewGroup = this.countDownTitleView;
        if (viewGroup == null) {
            Intrinsics.throwUninitializedPropertyAccessException("countDownTitleView");
            viewGroup = null;
        }
        TimonTransmit.android_view_View_post(viewGroup, new Runnable() { // from class: X.1FSx
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                ViewGroup viewGroup2 = this.a.countDownTitleView;
                DuxRadio duxRadio = null;
                if (viewGroup2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("countDownTitleView");
                    viewGroup2 = null;
                }
                int measuredWidth = viewGroup2.getMeasuredWidth();
                TextView textView = this.a.countDownTitleTextView;
                if (textView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("countDownTitleTextView");
                    textView = null;
                }
                int measuredWidth2 = textView.getMeasuredWidth();
                RadioGroup radioGroup = this.a.countDownSwitchView;
                if (radioGroup == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("countDownSwitchView");
                    radioGroup = null;
                }
                if (measuredWidth < measuredWidth2 + radioGroup.getMeasuredWidth() + UIUtils.dip2Px(this.a.getActivity(), 8.0f)) {
                    CountdownScene countdownScene = this.a;
                    DuxRadio duxRadio2 = countdownScene.countDownShortView;
                    if (duxRadio2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("countDownShortView");
                        duxRadio2 = null;
                    }
                    countdownScene.adjustRadioButtonWidth(duxRadio2);
                    CountdownScene countdownScene2 = this.a;
                    DuxRadio duxRadio3 = countdownScene2.countDownLongView;
                    if (duxRadio3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("countDownLongView");
                    } else {
                        duxRadio = duxRadio3;
                    }
                    countdownScene2.adjustRadioButtonWidth(duxRadio);
                }
            }
        });
    }

    public final void dismissThis() {
        AbstractC2274651Dts abstractC2274651Dts;
        Scene parentScene = getParentScene();
        if ((parentScene instanceof AbstractC2274651Dts) && (abstractC2274651Dts = (AbstractC2274651Dts) parentScene) != null) {
            abstractC2274651Dts.remove(this);
        }
        if (shouldProcessMuteMode()) {
            getVoiceSceneService().LIZIZ(this.voiceScene);
        }
    }

    public final String getCurrentCountdownShootModeMob() {
        int i = C690760QwR.LIZ[this.countdownShootMode.ordinal()];
        if (i != 1) {
            if (i != 2) {
                return "";
            }
            return UGCMonitor.TYPE_VIDEO;
        }
        return UGCMonitor.TYPE_PHOTO;
    }

    private final void initCountDownTime() {
        C841800WtT c841800WtT = new C841800WtT(0);
        Activity activity = getActivity();
        Intrinsics.checkNotNull(activity);
        int countDownMode = ((VideoRecordPreferences) c841800WtT.LIZ(activity, VideoRecordPreferences.class)).getCountDownMode(3);
        this.countDownMode = countDownMode;
        DuxRadio duxRadio = null;
        if (countDownMode == 3) {
            DuxRadio duxRadio2 = this.countDownShortView;
            if (duxRadio2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("countDownShortView");
            } else {
                duxRadio = duxRadio2;
            }
            duxRadio.setChecked(true);
            return;
        }
        DuxRadio duxRadio3 = this.countDownLongView;
        if (duxRadio3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("countDownLongView");
        } else {
            duxRadio = duxRadio3;
        }
        duxRadio.setChecked(true);
    }

    @Override // X.AbstractC2201941Azt, com.bytedance.scene.Scene
    public void onDestroyView() {
        super.onDestroyView();
        C1FT3 c1ft3 = this.onClickRecordListener;
        if (c1ft3 != null) {
            c1ft3.stopPreview();
        }
        InterfaceC1362805Ex interfaceC1362805Ex = this.onVisibilityListener;
        if (interfaceC1362805Ex != null) {
            interfaceC1362805Ex.onDismiss();
        }
        if (getEnableCountdownOpt()) {
            InterfaceC683340QkT interfaceC683340QkT = this.threeToast;
            if (interfaceC683340QkT != null) {
                interfaceC683340QkT.hide();
            }
            InterfaceC683340QkT interfaceC683340QkT2 = this.tenToast;
            if (interfaceC683340QkT2 != null) {
                interfaceC683340QkT2.hide();
            }
            this.threeToast = null;
            this.tenToast = null;
        }
        if (shouldProcessMuteMode()) {
            getVoiceSceneService().LIZIZ(this.voiceScene);
        }
    }

    @Override // com.bytedance.als.ui.UIScene, com.bytedance.scene.Scene
    public void onResume() {
        super.onResume();
        adjustRadioGroupWidth();
        if (shouldProcessMuteMode()) {
            if (this.voiceScene == null) {
                this.voiceScene = new InterfaceC2250071CvK() { // from class: X.1FT4
                    @Override // X.InterfaceC2250071CvK
                    public final int LIZ() {
                        return 6;
                    }

                    @Override // X.InterfaceC2250071CvK
                    public final boolean LIZIZ() {
                        return false;
                    }

                    @Override // X.InterfaceC2250081CvL
                    public final void LIZJ(InterfaceC2250071CvK interfaceC2250071CvK) {
                    }

                    @Override // X.InterfaceC2250071CvK
                    public final int LIZLLL() {
                        return 2;
                    }

                    @Override // X.InterfaceC2250071CvK
                    public final String getSceneId() {
                        return "CountdownScene";
                    }
                };
            }
            Activity activityRequireActivity = requireActivity();
            Intrinsics.checkNotNullExpressionValue(activityRequireActivity, "requireActivity(...)");
            C2274461DtZ.LIZ(activityRequireActivity, new ALambdaS881S0100000_50(this, 262));
        }
    }

    public final CountdownScene setOnClickRecordListener(C1FT3 c1ft3) {
        this.onClickRecordListener = c1ft3;
        return this;
    }

    public final CountdownScene setOnSwitchCountdownListener(InterfaceC2311421FSv interfaceC2311421FSv) {
        this.onSwitchCountdownListener = interfaceC2311421FSv;
        return this;
    }

    public final CountdownScene setOnSwitchCountdownShootModeListener(InterfaceC2311401FSt interfaceC2311401FSt) {
        this.onSwitchCountdownShootModeListener = interfaceC2311401FSt;
        return this;
    }

    public final CountdownScene setOnVisibilityListener(InterfaceC1362805Ex interfaceC1362805Ex) {
        this.onVisibilityListener = interfaceC1362805Ex;
        return this;
    }

    public final void mobAdjustCountdownShootTime(float f) {
        CreativeMonitorExperiment.LJII("adjust_countdown_shoot_time", new ALambdaS20S0100001_16(this, f, 1));
    }

    public final void setProgress(int i) {
        VolumeTapsView volumeTapsView = this.volumeTapsView;
        if (volumeTapsView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("volumeTapsView");
            volumeTapsView = null;
        }
        volumeTapsView.setProgress(i);
    }

    public final void switchToCountDownShootMode(CountdownShootMode countdownShootMode) {
        this.countdownShootMode = countdownShootMode;
        mobSwitchCountdownShootMode();
        InterfaceC2311401FSt interfaceC2311401FSt = this.onSwitchCountdownShootModeListener;
        if (interfaceC2311401FSt != null) {
            interfaceC2311401FSt.LIZ(countdownShootMode);
        }
    }

    private final void showSwitchCountDownToast(final int i) {
        HandlerC285110Azi handlerC285110Azi = this.safeHandler;
        if (handlerC285110Azi == null) {
            Intrinsics.throwUninitializedPropertyAccessException("safeHandler");
            handlerC285110Azi = null;
        }
        handlerC285110Azi.post(new Runnable() { // from class: X.0yzk
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                if (this.a.getActivity() == null) {
                    return;
                }
                int i2 = 10;
                if (this.a.getEnableCountdownOpt()) {
                    if (i == 3) {
                        InterfaceC683340QkT interfaceC683340QkT = this.a.tenToast;
                        if (interfaceC683340QkT != null) {
                            interfaceC683340QkT.hide();
                        }
                        CountdownScene countdownScene = this.a;
                        InterfaceC683340QkT interfaceC683340QkT2 = countdownScene.threeToast;
                        if (interfaceC683340QkT2 == null) {
                            countdownScene.threeToast = CreativeStyleToastFactory.LIZJ(countdownScene.getActivity(), this.a.getString(R.string.__res_0x7f111f47, 3));
                            return;
                        } else {
                            interfaceC683340QkT2.show();
                            return;
                        }
                    }
                    InterfaceC683340QkT interfaceC683340QkT3 = this.a.threeToast;
                    if (interfaceC683340QkT3 != null) {
                        interfaceC683340QkT3.hide();
                    }
                    CountdownScene countdownScene2 = this.a;
                    InterfaceC683340QkT interfaceC683340QkT4 = countdownScene2.tenToast;
                    if (interfaceC683340QkT4 == null) {
                        countdownScene2.tenToast = CreativeStyleToastFactory.LIZJ(countdownScene2.getActivity(), this.a.getString(R.string.__res_0x7f111f47, 10));
                        return;
                    } else {
                        interfaceC683340QkT4.show();
                        return;
                    }
                }
                Activity activity = this.a.getActivity();
                CountdownScene countdownScene3 = this.a;
                Object[] objArr = new Object[1];
                if (i == 3) {
                    i2 = 3;
                }
                objArr[0] = Integer.valueOf(i2);
                CreativeStyleToastFactory.LIZJ(activity, countdownScene3.getString(R.string.__res_0x7f111f47, objArr));
            }
        });
    }

    public final void adjustRadioButtonWidth(DuxRadio duxRadio) {
        RadioGroup.LayoutParams layoutParams;
        ViewGroup.LayoutParams layoutParams2 = duxRadio.getLayoutParams();
        if ((layoutParams2 instanceof RadioGroup.LayoutParams) && (layoutParams = (RadioGroup.LayoutParams) layoutParams2) != null) {
            layoutParams.width = (int) UIUtils.dip2Px(getActivity(), 32.0f);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(duxRadio, layoutParams);
        }
    }

    public final String appendTimeUnitSuffix(String str) {
        String str2;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        if (getEnableCountdownOpt()) {
            str2 = "秒";
        } else {
            str2 = "s";
        }
        sb.append(str2);
        return StringBuilderCache.release(sb);
    }

    public final float calculateAlphaFromPosition(float f) {
        VolumeTapsView volumeTapsView = this.volumeTapsView;
        TextView textView = null;
        if (volumeTapsView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("volumeTapsView");
            volumeTapsView = null;
        }
        float measuredWidth = volumeTapsView.getMeasuredWidth();
        VolumeTapsView volumeTapsView2 = this.volumeTapsView;
        if (volumeTapsView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("volumeTapsView");
            volumeTapsView2 = null;
        }
        float padding = (measuredWidth - (volumeTapsView2.getPadding() * 2)) - f;
        TextView textView2 = this.endTextView;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("endTextView");
        } else {
            textView = textView2;
        }
        return Math.min(1.0f, (padding - textView.getMeasuredWidth()) / 100.0f);
    }

    public final void switchToCountDownMode(int i) {
        Activity activity = getActivity();
        if (activity == null) {
            return;
        }
        this.countDownMode = i;
        mobSwitchCountDown();
        showSwitchCountDownToast(i);
        ((VideoRecordPreferences) new C841800WtT(0).LIZ(activity, VideoRecordPreferences.class)).setCountDownMode(i);
        InterfaceC2311421FSv interfaceC2311421FSv = this.onSwitchCountdownListener;
        if (interfaceC2311421FSv != null) {
            interfaceC2311421FSv.onSwitch(i);
        }
    }

    /* JADX WARN: Type inference failed for: r0v18, types: [X.1CWa] */
    public CountdownScene(CountdownState initState) {
        Intrinsics.checkNotNullParameter(initState, "initState");
        this.viewModel = new PrivateCountdownComponent(initState);
        this.enableCountdownOpt$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS346S0000000_48.get$arr$(590));
        this.enableCountdownSupportMusicLoop$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS346S0000000_48.get$arr$(591));
        this.countdownShootMode = CountdownShootMode.INITIAL;
        this.voiceSceneService$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS346S0000000_48.get$arr$(592));
        this.isMuteSwitchOpen = MuteModeService.LIZIZ.LJII();
        this.onProgressListener = new CountdownScene$onProgressListener$1(this);
        this.accessibilityDelegate = new AccessibilityDelegateCompat() { // from class: X.1CWa
            @Override // androidx.core.view.AccessibilityDelegateCompat
            public void onPopulateAccessibilityEvent(View host, AccessibilityEvent event) {
                Intrinsics.checkNotNullParameter(host, "host");
                Intrinsics.checkNotNullParameter(event, "event");
                super.onPopulateAccessibilityEvent(host, event);
                CountdownScene countdownScene = this.a;
                Object[] objArr = new Object[1];
                VolumeTapsView volumeTapsView = countdownScene.volumeTapsView;
                if (volumeTapsView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("volumeTapsView");
                    volumeTapsView = null;
                }
                objArr[0] = Float.valueOf(volumeTapsView.getStopPosition() / 1000.0f);
                event.setContentDescription(countdownScene.getString(R.string.__res_0x7f111f43, objArr));
            }

            @Override // androidx.core.view.AccessibilityDelegateCompat
            public void onInitializeAccessibilityEvent(View host, AccessibilityEvent event) {
                Intrinsics.checkNotNullParameter(host, "host");
                Intrinsics.checkNotNullParameter(event, "event");
                super.onInitializeAccessibilityEvent(host, event);
                event.setScrollable(true);
                VolumeTapsView volumeTapsView = this.a.volumeTapsView;
                VolumeTapsView volumeTapsView2 = null;
                if (volumeTapsView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("volumeTapsView");
                    volumeTapsView = null;
                }
                int end = volumeTapsView.getEnd();
                VolumeTapsView volumeTapsView3 = this.a.volumeTapsView;
                if (volumeTapsView3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("volumeTapsView");
                    volumeTapsView3 = null;
                }
                event.setItemCount(end - volumeTapsView3.getStart());
                VolumeTapsView volumeTapsView4 = this.a.volumeTapsView;
                if (volumeTapsView4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("volumeTapsView");
                } else {
                    volumeTapsView2 = volumeTapsView4;
                }
                event.setCurrentItemIndex(volumeTapsView2.getStopPosition());
            }

            @Override // androidx.core.view.AccessibilityDelegateCompat
            public final void onInitializeAccessibilityNodeInfo(View host, AccessibilityNodeInfoCompat info) {
                Intrinsics.checkNotNullParameter(host, "host");
                Intrinsics.checkNotNullParameter(info, "info");
                super.onInitializeAccessibilityNodeInfo(host, info);
                info.setScrollable(true);
                info.setFocusable(true);
                info.setClassName(SeekBar.class.getName());
                CountdownScene countdownScene = this.a;
                Object[] objArr = new Object[1];
                VolumeTapsView volumeTapsView = countdownScene.volumeTapsView;
                VolumeTapsView volumeTapsView2 = null;
                if (volumeTapsView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("volumeTapsView");
                    volumeTapsView = null;
                }
                objArr[0] = Float.valueOf(volumeTapsView.getStopPosition() / 1000.0f);
                info.setContentDescription(countdownScene.getString(R.string.__res_0x7f111f43, objArr));
                VolumeTapsView volumeTapsView3 = this.a.volumeTapsView;
                if (volumeTapsView3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("volumeTapsView");
                    volumeTapsView3 = null;
                }
                int stopPosition = volumeTapsView3.getStopPosition();
                VolumeTapsView volumeTapsView4 = this.a.volumeTapsView;
                if (volumeTapsView4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("volumeTapsView");
                    volumeTapsView4 = null;
                }
                if (stopPosition > volumeTapsView4.getStart()) {
                    info.addAction(AccessibilityNodeInfoCompat.AccessibilityActionCompat.ACTION_SCROLL_BACKWARD);
                }
                VolumeTapsView volumeTapsView5 = this.a.volumeTapsView;
                if (volumeTapsView5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("volumeTapsView");
                } else {
                    volumeTapsView2 = volumeTapsView5;
                }
                if (stopPosition < volumeTapsView2.getEnd()) {
                    info.addAction(AccessibilityNodeInfoCompat.AccessibilityActionCompat.ACTION_SCROLL_FORWARD);
                }
                info.addAction(AccessibilityNodeInfoCompat.AccessibilityActionCompat.ACTION_SET_PROGRESS);
            }

            @Override // androidx.core.view.AccessibilityDelegateCompat
            public final boolean performAccessibilityAction(View host, int i, Bundle bundle) {
                Intrinsics.checkNotNullParameter(host, "host");
                if (super.performAccessibilityAction(host, i, bundle)) {
                    return true;
                }
                VolumeTapsView volumeTapsView = null;
                if (i == AccessibilityNodeInfoCompat.AccessibilityActionCompat.ACTION_SET_PROGRESS.getId()) {
                    if (this.a.getArguments() != null) {
                        Bundle arguments = this.a.getArguments();
                        Intrinsics.checkNotNull(arguments);
                        if (arguments.containsKey("android.view.accessibility.action.ARGUMENT_PROGRESS_VALUE")) {
                            Bundle arguments2 = this.a.getArguments();
                            Intrinsics.checkNotNull(arguments2);
                            int i2 = (int) arguments2.getFloat("android.view.accessibility.action.ARGUMENT_PROGRESS_VALUE");
                            VolumeTapsView volumeTapsView2 = this.a.volumeTapsView;
                            if (volumeTapsView2 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("volumeTapsView");
                                volumeTapsView2 = null;
                            }
                            int end = volumeTapsView2.getEnd();
                            VolumeTapsView volumeTapsView3 = this.a.volumeTapsView;
                            if (volumeTapsView3 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("volumeTapsView");
                                volumeTapsView3 = null;
                            }
                            int iMax = Math.max(volumeTapsView3.getStart(), Math.min(end, i2));
                            VolumeTapsView volumeTapsView4 = this.a.volumeTapsView;
                            if (volumeTapsView4 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("volumeTapsView");
                            } else {
                                volumeTapsView = volumeTapsView4;
                            }
                            volumeTapsView.setStopPosition(iMax);
                            this.a.onProgressListener.LIZ(iMax);
                            return true;
                        }
                    }
                    return false;
                }
                if (i != AccessibilityNodeInfoCompat.AccessibilityActionCompat.ACTION_SCROLL_FORWARD.getId() && i != AccessibilityNodeInfoCompat.AccessibilityActionCompat.ACTION_SCROLL_BACKWARD.getId()) {
                    return false;
                }
                VolumeTapsView volumeTapsView5 = this.a.volumeTapsView;
                if (volumeTapsView5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("volumeTapsView");
                    volumeTapsView5 = null;
                }
                int end2 = volumeTapsView5.getEnd();
                VolumeTapsView volumeTapsView6 = this.a.volumeTapsView;
                if (volumeTapsView6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("volumeTapsView");
                    volumeTapsView6 = null;
                }
                int iMax2 = Math.max(LivePhotoEditExperiments.DEFAULT, MathKt__MathJVMKt.roundToInt((end2 - volumeTapsView6.getStart()) / 20));
                if (i == 8192) {
                    iMax2 = -iMax2;
                }
                VolumeTapsView volumeTapsView7 = this.a.volumeTapsView;
                if (volumeTapsView7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("volumeTapsView");
                    volumeTapsView7 = null;
                }
                int stopPosition = volumeTapsView7.getStopPosition() + iMax2;
                VolumeTapsView volumeTapsView8 = this.a.volumeTapsView;
                if (volumeTapsView8 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("volumeTapsView");
                    volumeTapsView8 = null;
                }
                int end3 = volumeTapsView8.getEnd();
                VolumeTapsView volumeTapsView9 = this.a.volumeTapsView;
                if (volumeTapsView9 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("volumeTapsView");
                    volumeTapsView9 = null;
                }
                int iMax3 = Math.max(volumeTapsView9.getStart(), Math.min(end3, stopPosition));
                VolumeTapsView volumeTapsView10 = this.a.volumeTapsView;
                if (volumeTapsView10 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("volumeTapsView");
                } else {
                    volumeTapsView = volumeTapsView10;
                }
                volumeTapsView.setStopPosition(iMax3);
                this.a.onProgressListener.LIZ(iMax3);
                return true;
            }
        };
    }

    public final void show(AbstractC2274651Dts root, int i) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(root, "root");
        show(root, i, CountdownState.class.getName());
    }

    public final void withState(PrivateCountdownComponent component, Function1<? super CountdownState, Unit> block) {
        Intrinsics.checkNotNullParameter(component, "component");
        Intrinsics.checkNotNullParameter(block, "block");
        component.getClass();
        component.withState(block);
    }

    private final void setupJediView(final View view, final View view2) {
        UIScene.observe$default(this, getUiStates(), null, new ALambdaS934S0100000_50(this, 198), 1, null);
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.shortvideo.countdown.CountdownScene.setupJediView.2
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((CountdownState) obj).getTaps();
            }
        }, null, new ALambdaS921S0100000_37(this, 451), 2, null);
        getUiStates().getState().getWaveInfo().observe(this, new C1362905Ey(new ALambdaS934S0100000_50(this, 199)));
        VolumeTapsView volumeTapsView = this.volumeTapsView;
        TextView textView = null;
        if (volumeTapsView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("volumeTapsView");
            volumeTapsView = null;
        }
        volumeTapsView.setOnProgressChangeListener(this.onProgressListener);
        this.startTime = appendTimeUnitSuffix("0");
        TextView textView2 = this.startTextView;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("startTextView");
            textView2 = null;
        }
        String str = this.startTime;
        if (str == null) {
            Intrinsics.throwUninitializedPropertyAccessException("startTime");
            str = null;
        }
        textView2.setText(str);
        TextView textView3 = this.startTextView;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("startTextView");
        } else {
            textView = textView3;
        }
        String string = getString(R.string.__res_0x7f111f3c);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String str2 = String.format(string, Arrays.copyOf(new Object[]{0}, 1));
        Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
        textView.setContentDescription(str2);
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.shortvideo.countdown.CountdownScene.setupJediView.5
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Long.valueOf(((CountdownState) obj).getMaxDuration());
            }
        }, null, new ALambdaS934S0100000_50(this, CameraPositionSearchWaitTime.DEFAULT), 2, null);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(view.getViewTreeObserver(), new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.ss.android.ugc.aweme.shortvideo.countdown.CountdownScene.setupJediView.7
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public final void onGlobalLayout() {
                CountdownScene countdownScene = CountdownScene.this;
                countdownScene.withState(countdownScene.viewModel, new ALambdaS272S0300000_50(countdownScene, view, this, 15));
                ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view2, "translationY", r3.getMeasuredHeight(), 0.0f);
                objectAnimatorOfFloat.setInterpolator(new InterpolatorC1392700mEj());
                objectAnimatorOfFloat.setDuration(490L);
                objectAnimatorOfFloat.start();
            }
        });
    }

    @Override // X.AbstractC2201941Azt, X.AbstractC2274651Dts, com.bytedance.scene.Scene
    public /* bridge */ /* synthetic */ View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return onCreateView(layoutInflater, viewGroup, bundle);
    }

    public final void show(AbstractC2274651Dts root, int i, String tag) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(root, "root");
        Intrinsics.checkNotNullParameter(tag, "tag");
        root.add(i, this, tag);
    }

    public final void translateViews(final long j, final long j2, final long j3) {
        HandlerC285110Azi handlerC285110Azi = this.safeHandler;
        if (handlerC285110Azi == null) {
            Intrinsics.throwUninitializedPropertyAccessException("safeHandler");
            handlerC285110Azi = null;
        }
        handlerC285110Azi.post(new Runnable() { // from class: X.1FSw
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                String strAppendTimeUnitSuffix;
                if (this.a.getActivity() == null) {
                    return;
                }
                float fCalculateXFromPosition = this.a.calculateXFromPosition(j, j2, j3);
                TextView textView = null;
                if (this.a.getEnableCountdownOpt()) {
                    long j4 = j;
                    if (0 <= j4 && j4 < 101) {
                        strAppendTimeUnitSuffix = this.a.appendTimeUnitSuffix("0.1");
                    } else {
                        long maxDuration = this.a.getUiStates().getState().getMaxDuration();
                        long j5 = j - j2;
                        long j6 = maxDuration - j5;
                        if (0 <= j6 && j6 < 101) {
                            strAppendTimeUnitSuffix = this.a.endTime;
                            if (strAppendTimeUnitSuffix == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("endTime");
                                strAppendTimeUnitSuffix = null;
                            }
                        } else {
                            CountdownScene countdownScene = this.a;
                            CountdownScene.Companion.getClass();
                            strAppendTimeUnitSuffix = countdownScene.appendTimeUnitSuffix(C2311451FSy.LIZIZ(j5 / 1000.0f));
                        }
                    }
                    TextView textView2 = this.a.anchorTextView;
                    if (textView2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("anchorTextView");
                        textView2 = null;
                    }
                    textView2.setText(strAppendTimeUnitSuffix);
                    TextView textView3 = this.a.anchorTextView;
                    if (textView3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("anchorTextView");
                        textView3 = null;
                    }
                    textView3.setContentDescription(strAppendTimeUnitSuffix);
                } else {
                    TextView textView4 = this.a.anchorTextView;
                    if (textView4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("anchorTextView");
                        textView4 = null;
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    CountdownScene.Companion.getClass();
                    sb.append(C2311451FSy.LIZIZ((j - j2) / 1000.0f));
                    sb.append('s');
                    textView4.setText(StringBuilderCache.release(sb));
                    TextView textView5 = this.a.anchorTextView;
                    if (textView5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("anchorTextView");
                        textView5 = null;
                    }
                    String string = this.a.getString(R.string.__res_0x7f111f3d);
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    String str = String.format(string, Arrays.copyOf(new Object[]{Float.valueOf((j - j2) / 1000.0f)}, 1));
                    Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                    textView5.setContentDescription(str);
                    TextView textView6 = this.a.endTextView;
                    if (textView6 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("endTextView");
                        textView6 = null;
                    }
                    textView6.setAlpha(this.a.calculateAlphaFromPosition(fCalculateXFromPosition));
                    TextView textView7 = this.a.startTextView;
                    if (textView7 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("startTextView");
                        textView7 = null;
                    }
                    CountdownScene countdownScene2 = this.a;
                    VolumeTapsView volumeTapsView = countdownScene2.volumeTapsView;
                    if (volumeTapsView == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("volumeTapsView");
                        volumeTapsView = null;
                    }
                    int measuredWidth = volumeTapsView.getMeasuredWidth();
                    VolumeTapsView volumeTapsView2 = this.a.volumeTapsView;
                    if (volumeTapsView2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("volumeTapsView");
                        volumeTapsView2 = null;
                    }
                    textView7.setAlpha(countdownScene2.calculateAlphaFromPosition((measuredWidth - volumeTapsView2.getPadding()) - fCalculateXFromPosition));
                }
                VolumeTapsView volumeTapsView3 = this.a.volumeTapsView;
                if (volumeTapsView3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("volumeTapsView");
                    volumeTapsView3 = null;
                }
                int measuredWidth2 = volumeTapsView3.getMeasuredWidth();
                VolumeTapsView volumeTapsView4 = this.a.volumeTapsView;
                if (volumeTapsView4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("volumeTapsView");
                    volumeTapsView4 = null;
                }
                int padding = measuredWidth2 - (volumeTapsView4.getPadding() * 2);
                TextView textView8 = this.a.anchorTextView;
                if (textView8 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("anchorTextView");
                    textView8 = null;
                }
                float f = fCalculateXFromPosition / padding;
                TextView textView9 = this.a.anchorTextView;
                if (textView9 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("anchorTextView");
                } else {
                    textView = textView9;
                }
                textView8.setTranslationX(f * (padding - textView.getMeasuredWidth()));
            }
        });
    }

    public final float calculateXFromPosition(long j, long j2, long j3) {
        float f = (j - j2) * 1.0f;
        VolumeTapsView volumeTapsView = this.volumeTapsView;
        VolumeTapsView volumeTapsView2 = null;
        if (volumeTapsView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("volumeTapsView");
            volumeTapsView = null;
        }
        float measuredWidth = volumeTapsView.getMeasuredWidth();
        VolumeTapsView volumeTapsView3 = this.volumeTapsView;
        if (volumeTapsView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("volumeTapsView");
        } else {
            volumeTapsView2 = volumeTapsView3;
        }
        return Math.max(0.0f, (f * (measuredWidth - (volumeTapsView2.getPadding() * 2))) / j3);
    }

    @Override // X.AbstractC2201941Azt, X.AbstractC2274651Dts, com.bytedance.scene.Scene
    public ViewGroup onCreateView(LayoutInflater inflater, ViewGroup container, Bundle bundle) throws Throwable {
        int i;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(container, "container");
        HandlerC285110Azi handlerC285110Azi = new HandlerC285110Azi(this);
        QmiHandler.setName2(handlerC285110Azi, "CountdownScene_onCreateView_safeHandler");
        this.safeHandler = handlerC285110Azi;
        PrivateCountdownComponent privateCountdownComponent = this.viewModel;
        privateCountdownComponent.getClass();
        privateCountdownComponent.attachStateAndAction(this);
        if (getEnableCountdownOpt()) {
            i = R.layout.__res_0x7f0d12ae;
        } else {
            i = R.layout.__res_0x7f0d12ad;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, i, container, false);
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.setMinimumWidth(100000);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._41j_res_0x7f0ac8fe);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.volumeTapsView = (VolumeTapsView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._0dy_res_0x7f0aac02);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.startTextView = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._0bo_res_0x7f0aaba6);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.endTextView = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._0c2_res_0x7f0aabdd);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.anchorTextView = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.yy3);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        this.record = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._0n__res_0x7f0aada3);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "findViewById(...)");
        this.countDownTitleView = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._0a9_res_0x7f0aab93);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7, "findViewById(...)");
        this.countDownTitleTextView = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.e9n);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8, "findViewById(...)");
        this.countdownPanel = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.v86);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9, "findViewById(...)");
        this.countDownSwitchView = (RadioGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.vfh);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10, "findViewById(...)");
        DuxRadio duxRadio = (DuxRadio) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10;
        this.countDownShortView = duxRadio;
        VolumeTapsView volumeTapsView = null;
        if (duxRadio == null) {
            Intrinsics.throwUninitializedPropertyAccessException("countDownShortView");
            duxRadio = null;
        }
        C05U6.LIZ(duxRadio);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById11 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.vfg);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById11, "findViewById(...)");
        DuxRadio duxRadio2 = (DuxRadio) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById11;
        this.countDownLongView = duxRadio2;
        if (duxRadio2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("countDownLongView");
            duxRadio2 = null;
        }
        C05U6.LIZ(duxRadio2);
        DuxRadio duxRadio3 = this.countDownShortView;
        if (duxRadio3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("countDownShortView");
            duxRadio3 = null;
        }
        duxRadio3.getPaint().setFakeBoldText(true);
        DuxRadio duxRadio4 = this.countDownLongView;
        if (duxRadio4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("countDownLongView");
            duxRadio4 = null;
        }
        duxRadio4.getPaint().setFakeBoldText(true);
        if (C0RKJ.LIZ(getActivity())) {
            DuxRadio duxRadio5 = this.countDownShortView;
            if (duxRadio5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("countDownShortView");
                duxRadio5 = null;
            }
            duxRadio5.setBackgroundResource(R.drawable.__res_0x7f0805e2);
            DuxRadio duxRadio6 = this.countDownLongView;
            if (duxRadio6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("countDownLongView");
                duxRadio6 = null;
            }
            duxRadio6.setBackgroundResource(R.drawable.__res_0x7f0805de);
        }
        RadioGroup radioGroup = this.countDownSwitchView;
        if (radioGroup == null) {
            Intrinsics.throwUninitializedPropertyAccessException("countDownSwitchView");
            radioGroup = null;
        }
        radioGroup.setOnCheckedChangeListener(new RadioGroup.OnCheckedChangeListener() { // from class: X.1FT2
            @Override // android.widget.RadioGroup.OnCheckedChangeListener
            public final void onCheckedChanged(RadioGroup radioGroup2, int i2) {
                if (i2 == R.id.vfh) {
                    CountdownScene countdownScene = this.LIZ;
                    if (countdownScene.countDownMode != 3) {
                        countdownScene.switchToCountDownMode(3);
                        return;
                    }
                    return;
                }
                if (i2 != R.id.vfg) {
                    return;
                }
                CountdownScene countdownScene2 = this.LIZ;
                if (countdownScene2.countDownMode == 10) {
                    return;
                }
                countdownScene2.switchToCountDownMode(10);
            }
        });
        if (getEnableCountdownOpt()) {
            if (getActivity() != null) {
                Activity activity = getActivity();
                Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
                this.shortVideoContext = ((C694390R5m) C0R63.LIZLLL(this, (FragmentActivity) activity, null).get(C694390R5m.class)).a;
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById12 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.xph);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById12, "findViewById(...)");
            ViewGroup viewGroup = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById12;
            this.countdownSelectStopTimeView = viewGroup;
            if (viewGroup == null) {
                Intrinsics.throwUninitializedPropertyAccessException("countdownSelectStopTimeView");
                viewGroup = null;
            }
            if (ViewCompat.isLaidOut(viewGroup) && !viewGroup.isLayoutRequested()) {
                withState(this.viewModel, new ALambdaS934S0100000_50(this, 197));
            } else {
                viewGroup.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: X.1FT1
                    @Override // android.view.View.OnLayoutChangeListener
                    public final void onLayoutChange(View view, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9) {
                        view.removeOnLayoutChangeListener(this);
                        CountdownScene countdownScene = this.a;
                        countdownScene.withState(countdownScene.viewModel, new ALambdaS934S0100000_50(countdownScene, 197));
                    }
                });
            }
            ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.vfi)).getPaint().setFakeBoldText(true);
            ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.vfj)).getPaint().setFakeBoldText(true);
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById13 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.v85);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById13, "findViewById(...)");
            this.countdownShootModeSwitchView = (RadioGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById13;
            CountdownState state = getUiStates().getState();
            this.countdownShootMode = state.getDefaultShootMode();
            int i2 = C690760QwR.LIZ[state.getDefaultShootMode().ordinal()];
            if (i2 != 1) {
                if (i2 == 2) {
                    ViewGroup viewGroup2 = this.countdownSelectStopTimeView;
                    if (viewGroup2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("countdownSelectStopTimeView");
                        viewGroup2 = null;
                    }
                    viewGroup2.setVisibility(0);
                    C1FT3 c1ft3 = this.onClickRecordListener;
                    if (c1ft3 != null) {
                        c1ft3.LIZ((int) (state.getStartTime() + state.getSdkRecordTime()), (int) (state.getStartTime() + state.getMaxDuration()), state.getMusicPath());
                    }
                    RadioGroup radioGroup2 = this.countdownShootModeSwitchView;
                    if (radioGroup2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("countdownShootModeSwitchView");
                        radioGroup2 = null;
                    }
                    radioGroup2.check(R.id.vfj);
                }
            } else {
                ViewGroup viewGroup3 = this.countdownSelectStopTimeView;
                if (viewGroup3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("countdownSelectStopTimeView");
                    viewGroup3 = null;
                }
                viewGroup3.setVisibility(8);
                C1FT3 c1ft32 = this.onClickRecordListener;
                if (c1ft32 != null) {
                    c1ft32.stopPreview();
                }
                RadioGroup radioGroup3 = this.countdownShootModeSwitchView;
                if (radioGroup3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("countdownShootModeSwitchView");
                    radioGroup3 = null;
                }
                radioGroup3.check(R.id.vfi);
            }
            if (!state.getEnableSwitchShootMode()) {
                RadioGroup radioGroup4 = this.countdownShootModeSwitchView;
                if (radioGroup4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("countdownShootModeSwitchView");
                    radioGroup4 = null;
                }
                ViewExtensionsKt.setEnable(radioGroup4, false);
                RadioGroup radioGroup5 = this.countdownShootModeSwitchView;
                if (radioGroup5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("countdownShootModeSwitchView");
                    radioGroup5 = null;
                }
                radioGroup5.setAlpha(0.34f);
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById14 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.ta4);
                Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById14);
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById14.setVisibility(0);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById14, new ACListenerS40S0100000_2(this, 3890));
            }
            RadioGroup radioGroup6 = this.countdownShootModeSwitchView;
            if (radioGroup6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("countdownShootModeSwitchView");
                radioGroup6 = null;
            }
            radioGroup6.setOnCheckedChangeListener(new RadioGroup.OnCheckedChangeListener() { // from class: X.1FSz
                @Override // android.widget.RadioGroup.OnCheckedChangeListener
                public final void onCheckedChanged(RadioGroup radioGroup7, int i3) {
                    ViewGroup viewGroup4 = null;
                    if (i3 == R.id.vfi) {
                        ViewGroup viewGroup5 = this.LIZ.countdownSelectStopTimeView;
                        if (viewGroup5 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("countdownSelectStopTimeView");
                        } else {
                            viewGroup4 = viewGroup5;
                        }
                        viewGroup4.setVisibility(8);
                        C1FT3 c1ft33 = this.LIZ.onClickRecordListener;
                        if (c1ft33 != null) {
                            c1ft33.stopPreview();
                        }
                        this.LIZ.switchToCountDownShootMode(CountdownShootMode.PHOTO);
                        return;
                    }
                    if (i3 != R.id.vfj) {
                        return;
                    }
                    ViewGroup viewGroup6 = this.LIZ.countdownSelectStopTimeView;
                    if (viewGroup6 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("countdownSelectStopTimeView");
                    } else {
                        viewGroup4 = viewGroup6;
                    }
                    viewGroup4.setVisibility(0);
                    CountdownState state2 = this.LIZ.getUiStates().getState();
                    C1FT3 c1ft34 = this.LIZ.onClickRecordListener;
                    if (c1ft34 != null) {
                        c1ft34.LIZ((int) (state2.getStartTime() + state2.getSdkRecordTime()), (int) (state2.getStartTime() + state2.getMaxDuration()), state2.getMusicPath());
                    }
                    this.LIZ.switchToCountDownShootMode(CountdownShootMode.RECORD);
                }
            });
        }
        initCountDownTime();
        TextView textView = this.record;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("record");
            textView = null;
        }
        C1473905j4.LIZIZ(textView);
        TextView textView2 = this.record;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("record");
            textView2 = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView2, new View.OnClickListener() { // from class: com.ss.android.ugc.aweme.shortvideo.countdown.CountdownScene.onCreateView.5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewEventTracker.onViewClick(view);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view);
                } else {
                    OperateMonitor.onClick(view, AnonymousClass5.class.getName());
                    LIZ(this, view);
                }
            }

            public static void LIZ(AnonymousClass5 anonymousClass5, View view) {
                boolean z;
                TextView textView3 = CountdownScene.this.record;
                String simpleName = null;
                if (textView3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("record");
                    textView3 = null;
                }
                Activity activity2 = CountdownScene.this.getActivity();
                Intrinsics.checkNotNull(activity2, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
                ShortVideoContext shortVideoContext = ((C694390R5m) C0R63.LIZ(textView3, (FragmentActivity) activity2, null).get(C694390R5m.class)).a;
                if (C692310Qyw.LIZ(shortVideoContext) && CreativePermissionManager.LJ(31, CountdownScene.this.getActivity())) {
                    z = true;
                } else {
                    z = false;
                }
                if (!CreativePermissionManager.LJIILIIL(31, CountdownScene.this.getActivity()) && !z) {
                    Activity activity3 = CountdownScene.this.getActivity();
                    if (activity3 != null) {
                        C1DSH.LIZ(activity3, AFLambdaS314S0000000_16.get$arr$(636), AFLambdaS314S0000000_16.get$arr$(637));
                    }
                } else {
                    CreativeMonitorExperiment.LJII("count_down_start", new ALambdaS489S0200000_16(shortVideoContext, CountdownScene.this, 182));
                    CountdownScene countdownScene = CountdownScene.this;
                    if (countdownScene.onClickRecordListener != null) {
                        countdownScene.withState(countdownScene.viewModel, new ALambdaS900S0100000_16(countdownScene, 429));
                    }
                }
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(anonymousClass5.toString());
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
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.cou5.CountdownScene$onCreateView$5", "com_ss_android_ugc_aweme_shortvideo_countdown_CountdownScene$onCreateView$5_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        TextView textView3 = this.record;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("record");
            textView3 = null;
        }
        C05U6.LIZ(textView3);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById15 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.e9p);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById15);
        C1473905j4.LIZIZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById15);
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById15.setContentDescription(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById15.getContext().getString(R.string.__res_0x7f1108d8));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById15, new ACListenerS40S0100000_2(this, 3891));
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        View view = this.countdownPanel;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("countdownPanel");
            view = null;
        }
        setupJediView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, view);
        VolumeTapsView volumeTapsView2 = this.volumeTapsView;
        if (volumeTapsView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("volumeTapsView");
            volumeTapsView2 = null;
        }
        ViewCompat.setAccessibilityDelegate(volumeTapsView2, this.accessibilityDelegate);
        VolumeTapsView volumeTapsView3 = this.volumeTapsView;
        if (volumeTapsView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("volumeTapsView");
            volumeTapsView3 = null;
        }
        volumeTapsView3.setImportantForAccessibility(1);
        VolumeTapsView volumeTapsView4 = this.volumeTapsView;
        if (volumeTapsView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("volumeTapsView");
            volumeTapsView4 = null;
        }
        Object[] objArr = new Object[1];
        VolumeTapsView volumeTapsView5 = this.volumeTapsView;
        if (volumeTapsView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("volumeTapsView");
        } else {
            volumeTapsView = volumeTapsView5;
        }
        objArr[0] = Float.valueOf(volumeTapsView.getStopPosition() / 1000.0f);
        volumeTapsView4.setContentDescription(getString(R.string.__res_0x7f111f43, objArr));
        return (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
