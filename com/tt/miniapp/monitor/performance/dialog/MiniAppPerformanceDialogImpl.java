package com.tt.miniapp.monitor.performance.dialog;

import X.C1261570ipE;
import X.C818860VxZ;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.MotionEvent;
import android.view.Window;
import android.view.WindowManager;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.entity.PerformanceEntity;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.EnableUIActionAddFeMsgSetting;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.UIActionUtil;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class MiniAppPerformanceDialogImpl extends Dialog {
    public static final Companion Companion = new Companion();
    public final Activity activity;
    public final String appId;
    public PerfDebugView mPerfDebugView;
    public FrameLayout mRootView;

    @JvmStatic
    public static final PerfUIEntity createFpsUIEntity(PerformanceEntity.FpsInfo fpsInfo) {
        return Companion.createFpsUIEntity(fpsInfo);
    }

    @JvmStatic
    public static final PerfUIEntity createUIEntity(PerformanceEntity performanceEntity) {
        return Companion.createUIEntity(performanceEntity);
    }

    public void com_tt_miniapp_monitor_performance_dialog_MiniAppPerformanceDialogImpl__hide$___twin___() {
        super.hide();
    }

    public void com_tt_miniapp_monitor_performance_dialog_MiniAppPerformanceDialogImpl__onStart$___twin___() {
        INVOKESPECIAL_com_tt_miniapp_monitor_performance_dialog_MiniAppPerformanceDialogImpl_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(this);
    }

    public void com_tt_miniapp_monitor_performance_dialog_MiniAppPerformanceDialogImpl__onStop$___twin___() {
        super.onStop();
    }

    @Override // android.app.Dialog
    public void hide() {
        com_tt_miniapp_monitor_performance_dialog_MiniAppPerformanceDialogImpl_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(this);
    }

    @Override // android.app.Dialog
    public void onStart() {
        com_tt_miniapp_monitor_performance_dialog_MiniAppPerformanceDialogImpl_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(this);
    }

    @Override // android.app.Dialog
    public void onStop() {
        com_tt_miniapp_monitor_performance_dialog_MiniAppPerformanceDialogImpl_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(this);
    }

    public final Activity getActivity() {
        return this.activity;
    }

    public final String getAppId() {
        return this.appId;
    }

    public static final class PerfUIEntity {
        public final Long downloadDuration;
        public final Long launchDuration;
        public final PerformanceEntity perfEntity;
        public final Long reRenderDuration;
        public final Long renderDuration;

        public PerfUIEntity() {
            this(null, null, null, null, null);
        }

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("PerfUIEntity(launchDuration=");
            sb.append(this.launchDuration);
            sb.append(", downloadDuration=");
            sb.append(this.downloadDuration);
            sb.append(", renderDuration=");
            sb.append(this.renderDuration);
            sb.append(", reRenderDuration=");
            sb.append(this.reRenderDuration);
            sb.append(", perfEntity=");
            sb.append(this.perfEntity);
            sb.append(')');
            return StringBuilderCache.release(sb);
        }

        public PerfUIEntity(Long l, Long l2, Long l3, Long l4, PerformanceEntity performanceEntity) {
            this.launchDuration = l;
            this.downloadDuration = l2;
            this.renderDuration = l3;
            this.reRenderDuration = l4;
            this.perfEntity = performanceEntity;
        }
    }

    private final void configWindow() {
        Window window = getWindow();
        if (window != null) {
            WindowManager.LayoutParams attributes = window.getAttributes();
            Intrinsics.checkNotNullExpressionValue(attributes, "it.attributes");
            attributes.flags = 8;
            window.setAttributes(attributes);
            window.setLayout(-1, -1);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setSystemUiVisibility(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window), 2304);
        }
    }

    public static final class Companion {
        @JvmStatic
        public final PerfUIEntity createUIEntity(PerformanceEntity perfEntity) {
            Intrinsics.checkNotNullParameter(perfEntity, "perfEntity");
            return new PerfUIEntity(null, null, null, null, perfEntity);
        }

        @JvmStatic
        public final PerfUIEntity createFpsUIEntity(PerformanceEntity.FpsInfo fpsInfo) {
            Intrinsics.checkNotNullParameter(fpsInfo, "fpsInfo");
            PerformanceEntity performanceEntity = new PerformanceEntity();
            performanceEntity.fpsInfo = fpsInfo;
            return new PerfUIEntity(null, null, null, null, performanceEntity);
        }
    }

    public static void INVOKESPECIAL_com_tt_miniapp_monitor_performance_dialog_MiniAppPerformanceDialogImpl_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(Dialog dialog) {
        if (EnableUIActionAddFeMsgSetting.enable) {
            UIActionUtil.INSTANCE.callStartDialog(dialog);
        }
        super.onStart();
    }

    public static void com_tt_miniapp_monitor_performance_dialog_MiniAppPerformanceDialogImpl_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(MiniAppPerformanceDialogImpl miniAppPerformanceDialogImpl) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(miniAppPerformanceDialogImpl, false);
        }
        miniAppPerformanceDialogImpl.com_tt_miniapp_monitor_performance_dialog_MiniAppPerformanceDialogImpl__hide$___twin___();
    }

    public static void com_tt_miniapp_monitor_performance_dialog_MiniAppPerformanceDialogImpl_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(MiniAppPerformanceDialogImpl miniAppPerformanceDialogImpl) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(miniAppPerformanceDialogImpl, true);
        }
        miniAppPerformanceDialogImpl.com_tt_miniapp_monitor_performance_dialog_MiniAppPerformanceDialogImpl__onStart$___twin___();
    }

    public static void com_tt_miniapp_monitor_performance_dialog_MiniAppPerformanceDialogImpl_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(MiniAppPerformanceDialogImpl miniAppPerformanceDialogImpl) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(miniAppPerformanceDialogImpl, false);
        }
        miniAppPerformanceDialogImpl.com_tt_miniapp_monitor_performance_dialog_MiniAppPerformanceDialogImpl__onStop$___twin___();
    }

    @Override // android.app.Dialog
    public boolean onTouchEvent(MotionEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        return passEvent(event) | super.onTouchEvent(event);
    }

    private final boolean passEvent(MotionEvent motionEvent) {
        return this.activity.dispatchTouchEvent(MotionEvent.obtain(motionEvent.getDownTime(), motionEvent.getEventTime(), motionEvent.getAction(), motionEvent.getRawX(), motionEvent.getRawY(), motionEvent.getPressure(), motionEvent.getSize(), motionEvent.getMetaState(), motionEvent.getXPrecision(), motionEvent.getYPrecision(), motionEvent.getDeviceId(), motionEvent.getEdgeFlags()));
    }

    public final void updatePerformanceInfo(PerfUIEntity UIEntity) {
        Intrinsics.checkNotNullParameter(UIEntity, "UIEntity");
        if (!this.activity.isFinishing() && isShowing()) {
            PerfDebugView perfDebugView = this.mPerfDebugView;
            if (perfDebugView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mPerfDebugView");
                perfDebugView = null;
            }
            perfDebugView.updatePerformanceInfo(UIEntity);
        }
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        configWindow();
        FrameLayout frameLayout = new FrameLayout(getContext());
        this.mRootView = frameLayout;
        frameLayout.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getContext().getResources(), R.color.__res_0x7f061367));
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "context");
        this.mPerfDebugView = new PerfDebugView(context, this.appId);
        FrameLayout frameLayout2 = this.mRootView;
        FrameLayout frameLayout3 = null;
        if (frameLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRootView");
            frameLayout2 = null;
        }
        PerfDebugView perfDebugView = this.mPerfDebugView;
        if (perfDebugView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mPerfDebugView");
            perfDebugView = null;
        }
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2);
        layoutParams.gravity = 8388691;
        frameLayout2.addView(perfDebugView, layoutParams);
        FrameLayout frameLayout4 = this.mRootView;
        if (frameLayout4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRootView");
        } else {
            frameLayout3 = frameLayout4;
        }
        setContentView(frameLayout3);
        setCancelable(false);
        setCanceledOnTouchOutside(false);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MiniAppPerformanceDialogImpl(Activity activity, int i, String appId) {
        super(activity, i);
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(appId, "appId");
        this.activity = activity;
        this.appId = appId;
    }
}
