package com.ss.android.ugc.aweme.following.fans.notice;

import X.C1261570ipE;
import X.C409390Fug;
import X.C815380Vrx;
import X.C818860VxZ;
import Y.ACListenerS50S0100000_13;
import android.app.Activity;
import android.app.Dialog;
import android.os.Bundle;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ComponentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.following.settings.FansToolPublishedDialogContentSettings;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.EnableUIActionAddFeMsgSetting;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.UIActionUtil;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes13.dex */
public final class FansToolsPublishedDialog extends Dialog implements ByteXGenericLifecycleObserver {
    public static final C815380Vrx Companion = new Object() { // from class: X.0Vrx
    };
    public final Activity activity;
    public final Aweme aweme;
    public final Runnable dismissAction;
    public final GestureDetector mGestureDetector;
    public View mRootView;

    public void com_ss_android_ugc_aweme_following_fans_notice_FansToolsPublishedDialog__hide$___twin___() {
        super.hide();
    }

    public void com_ss_android_ugc_aweme_following_fans_notice_FansToolsPublishedDialog__onStart$___twin___() {
        INVOKESPECIAL_com_ss_android_ugc_aweme_following_fans_notice_FansToolsPublishedDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(this);
    }

    public void com_ss_android_ugc_aweme_following_fans_notice_FansToolsPublishedDialog__onStop$___twin___() {
        super.onStop();
    }

    @Override // android.app.Dialog
    public void hide() {
        com_ss_android_ugc_aweme_following_fans_notice_FansToolsPublishedDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(this);
    }

    @Override // android.app.Dialog
    public void onStart() {
        com_ss_android_ugc_aweme_following_fans_notice_FansToolsPublishedDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(this);
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_DESTROY) {
            onActivityDestroy();
        }
    }

    @Override // android.app.Dialog
    public void onStop() {
        com_ss_android_ugc_aweme_following_fans_notice_FansToolsPublishedDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(this);
    }

    public final Activity getActivity() {
        return this.activity;
    }

    public final Aweme getAweme() {
        return this.aweme;
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void onActivityDestroy() {
        try {
            if (isShowing()) {
                dismiss();
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.fol.fan2.not.fan3", "oacdes", "java/lang/Throwable", ProfileManager.VERSION);
            EnsureManager.ensureNotReachHere(th);
        }
    }

    private final void reportDialogShow() {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", "homepage_follow");
        eventMapBuilderNewBuilder.appendParam("action_type", "show");
        eventMapBuilderNewBuilder.appendParam("chat_type", "fanstong");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("inner_push", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.following.fans.notice.FansToolsPublishedDialog", "com.ss.android.ugc.aweme.following.fans.notice.FansToolsPublishedDialog", "reportDialogShow", "()V", "0");
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        View view = this.mRootView;
        if (view != null) {
            TimonTransmit.android_view_View_removeCallbacks(view, this.dismissAction);
        }
        try {
            super.dismiss();
            Activity activity = this.activity;
            if (activity instanceof AppCompatActivity) {
                ((AppCompatActivity) activity).getLifecycle().removeObserver(this);
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.fol.fan2.not.fan3", "dis", "java/lang/Throwable", ProfileManager.VERSION);
            EnsureManager.ensureNotReachHere(th);
        }
    }

    public final void reportDialogClick() {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", "homepage_follow");
        eventMapBuilderNewBuilder.appendParam("action_type", "click");
        eventMapBuilderNewBuilder.appendParam("chat_type", "fanstong");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("inner_push", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.following.fans.notice.FansToolsPublishedDialog", "com.ss.android.ugc.aweme.following.fans.notice.FansToolsPublishedDialog", "reportDialogClick", "()V", "0");
    }

    private final void initView() {
        Video video;
        UrlModel cover;
        this.mRootView = findViewById(R.id.root);
        Aweme aweme = this.aweme;
        if (aweme != null && (video = aweme.getVideo()) != null) {
            RemoteImageView remoteImageView = (RemoteImageView) findViewById(R.id.ki0);
            if (video.getOptimizedCover() != null) {
                cover = video.getOptimizedCover();
            } else {
                cover = video.getCover();
            }
            if (cover != null) {
                FrescoHelper.LJIIJJI(cover, remoteImageView);
            }
        }
        if (this.mRootView != null) {
            C409390Fug c409390Fug = FansToolPublishedDialogContentSettings.LIZ;
            if (FansToolPublishedDialogContentSettings.LIZLLL > 0) {
                ((TextView) findViewById(R.id.tv_title)).setText(FansToolPublishedDialogContentSettings.LIZJ);
                TextView textView = (TextView) findViewById(R.id.yb6);
                StringBuilder sb = StringBuilderCache.get();
                sb.append(FansToolPublishedDialogContentSettings.LIZLLL);
                sb.append(FansToolPublishedDialogContentSettings.LJ);
                textView.setText(StringBuilderCache.release(sb));
                ((TextView) findViewById(R.id._26z_res_0x7f0abd3c)).setText(getContext().getString(R.string.__res_0x7f113238));
            }
        }
        View view = this.mRootView;
        if (view != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS50S0100000_13(this, 97));
        }
        View view2 = this.mRootView;
        if (view2 != null) {
            TimonTransmit.android_view_View_postDelayed(view2, this.dismissAction, 5000L);
        }
        reportDialogShow();
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_following_fans_notice_FansToolsPublishedDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(Dialog dialog) {
        if (EnableUIActionAddFeMsgSetting.enable) {
            UIActionUtil.INSTANCE.callStartDialog(dialog);
        }
        super.onStart();
    }

    public static void com_ss_android_ugc_aweme_following_fans_notice_FansToolsPublishedDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(FansToolsPublishedDialog fansToolsPublishedDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(fansToolsPublishedDialog, false);
        }
        fansToolsPublishedDialog.com_ss_android_ugc_aweme_following_fans_notice_FansToolsPublishedDialog__hide$___twin___();
    }

    public static void com_ss_android_ugc_aweme_following_fans_notice_FansToolsPublishedDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(FansToolsPublishedDialog fansToolsPublishedDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(fansToolsPublishedDialog, true);
        }
        fansToolsPublishedDialog.com_ss_android_ugc_aweme_following_fans_notice_FansToolsPublishedDialog__onStart$___twin___();
    }

    public static void com_ss_android_ugc_aweme_following_fans_notice_FansToolsPublishedDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(FansToolsPublishedDialog fansToolsPublishedDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(fansToolsPublishedDialog, false);
        }
        fansToolsPublishedDialog.com_ss_android_ugc_aweme_following_fans_notice_FansToolsPublishedDialog__onStop$___twin___();
    }

    @Override // android.app.Dialog
    public boolean onTouchEvent(MotionEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.getAction() == 0) {
            dismiss();
        }
        return super.onTouchEvent(event);
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent ev) {
        View view;
        Intrinsics.checkNotNullParameter(ev, "ev");
        if (ev.getAction() == 0 && (view = this.mRootView) != null) {
            TimonTransmit.android_view_View_removeCallbacks(view, this.dismissAction);
            TimonTransmit.android_view_View_postDelayed(view, this.dismissAction, 5000L);
        }
        this.mGestureDetector.onTouchEvent(ev);
        return super.dispatchTouchEvent(ev);
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        WindowManager.LayoutParams attributes;
        Activity activity = this.activity;
        if (activity instanceof AppCompatActivity) {
            ((ComponentActivity) activity).getLifecycle().addObserver(this);
        }
        setContentView(R.layout.__res_0x7f0d11ee);
        Window window = getWindow();
        if (window != null && (attributes = window.getAttributes()) != null) {
            attributes.width = UIUtils.getScreenWidth(getContext());
            attributes.gravity = 48;
        }
        setCancelable(true);
        initView();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FansToolsPublishedDialog(Activity activity, Aweme aweme) {
        super(activity, R.style.__res_0x7f1207be);
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        this.activity = activity;
        this.aweme = aweme;
        this.dismissAction = new Runnable() { // from class: X.0Vrw
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.dismiss();
            }
        };
        this.mGestureDetector = new GestureDetector(getContext(), new GestureDetector.SimpleOnGestureListener() { // from class: X.0Vrv
            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            public final boolean onFling(MotionEvent motionEvent, MotionEvent e2, float f, float f2) {
                Intrinsics.checkNotNullParameter(e2, "e2");
                if (motionEvent == null) {
                    return super.onFling(motionEvent, e2, f, f2);
                }
                float x = motionEvent.getX() - e2.getX();
                if (motionEvent.getY() > e2.getY()) {
                    float y = motionEvent.getY() - e2.getY();
                    if (x == 0.0f) {
                        x = 1.0f;
                    }
                    if (y / Math.abs(x) > 0.65f) {
                        this.a.dismiss();
                        return true;
                    }
                }
                return super.onFling(motionEvent, e2, f, f2);
            }
        });
    }
}
