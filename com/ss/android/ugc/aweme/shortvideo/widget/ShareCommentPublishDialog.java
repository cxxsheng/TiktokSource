package com.ss.android.ugc.aweme.shortvideo.widget;

import X.C0TYB;
import X.C1093580eSH;
import X.C1261570ipE;
import X.C818860VxZ;
import Y.ACListenerS40S0100000_2;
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
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.comment.CommentServiceImpl;
import com.ss.android.ugc.aweme.comment.services.CommentService;
import com.ss.android.ugc.aweme.familiar.service.FamiliarTabService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.EnableUIActionAddFeMsgSetting;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.UIActionUtil;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.VideoPublishEditModelExtKt;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModel;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.tools.external.api.forward.ShareFromType;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.aweme.creative.ShareToStoryModel;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.ALambdaS908S0100000_24;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes18.dex */
public final class ShareCommentPublishDialog extends Dialog implements ByteXGenericLifecycleObserver {
    public static final C0TYB Companion = new Object() { // from class: X.0TYB
    };
    public final Activity activity;
    public final Object args;
    public final Aweme aweme;
    public final Runnable dismissAction;
    public final GestureDetector mGestureDetector;
    public View mRootView;

    public void com_ss_android_ugc_aweme_shortvideo_widget_ShareCommentPublishDialog__hide$___twin___() {
        super.hide();
    }

    public void com_ss_android_ugc_aweme_shortvideo_widget_ShareCommentPublishDialog__onStart$___twin___() {
        INVOKESPECIAL_com_ss_android_ugc_aweme_shortvideo_widget_ShareCommentPublishDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(this);
    }

    public void com_ss_android_ugc_aweme_shortvideo_widget_ShareCommentPublishDialog__onStop$___twin___() {
        super.onStop();
    }

    @Override // android.app.Dialog
    public void hide() {
        com_ss_android_ugc_aweme_shortvideo_widget_ShareCommentPublishDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(this);
    }

    @Override // android.app.Dialog
    public void onStart() {
        com_ss_android_ugc_aweme_shortvideo_widget_ShareCommentPublishDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(this);
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_DESTROY) {
            onActivityDestroy();
        }
    }

    @Override // android.app.Dialog
    public void onStop() {
        com_ss_android_ugc_aweme_shortvideo_widget_ShareCommentPublishDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(this);
    }

    private final void mobShowEvent() {
        CreativeMonitorExperiment.LJII("cmt_publish_notification", new ALambdaS908S0100000_24(this, 648));
    }

    public final void mobClickEvent() {
        CreativeMonitorExperiment.LJII("cmt_publish_notification_click", new ALambdaS908S0100000_24(this, 647));
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void onActivityDestroy() {
        try {
            if (isShowing()) {
                dismiss();
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sho.w.sha30", "oacdes", "java/lang/Throwable", ProfileManager.VERSION);
        }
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
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sho.w.sha30", "dis", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public final EventMapBuilder getEventParams() {
        String groupIdForMob;
        String authorUid;
        String enterFrom;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        Aweme aweme = this.aweme;
        String shootEnterFrom = null;
        if (aweme != null) {
            groupIdForMob = aweme.getGroupIdForMob();
        } else {
            groupIdForMob = null;
        }
        eventMapBuilderNewBuilder.appendParam("group_id", groupIdForMob);
        Aweme aweme2 = this.aweme;
        if (aweme2 != null) {
            authorUid = aweme2.getAuthorUid();
        } else {
            authorUid = null;
        }
        eventMapBuilderNewBuilder.appendParam("author_id", authorUid);
        Object obj = this.args;
        if (obj instanceof VideoPublishEditModel) {
            EditReportModel editReportModel = ((BaseShortVideoContext) obj).getEditReportModel();
            if (editReportModel != null) {
                enterFrom = editReportModel.getEnterFrom();
            } else {
                enterFrom = null;
            }
            eventMapBuilderNewBuilder.appendParam("enter_from", enterFrom);
            EditReportModel editReportModel2 = ((BaseShortVideoContext) this.args).getEditReportModel();
            if (editReportModel2 != null) {
                shootEnterFrom = editReportModel2.getShootEnterFrom();
            }
            eventMapBuilderNewBuilder.appendParam("shoot_enter_from", shootEnterFrom);
            eventMapBuilderNewBuilder.appendParam("comment_id", VideoPublishEditModelExtKt.LJJJJL((VideoPublishEditModel) this.args));
        }
        Intrinsics.checkNotNull(eventMapBuilderNewBuilder);
        return eventMapBuilderNewBuilder;
    }

    private final void initView() {
        String shareFromType;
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
        View view = this.mRootView;
        if (view != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS40S0100000_2(this, 3993));
        }
        View view2 = this.mRootView;
        if (view2 != null) {
            TimonTransmit.android_view_View_postDelayed(view2, this.dismissAction, 5000L);
        }
        TextView textView = (TextView) findViewById(R.id.tv_title);
        Object obj = this.args;
        String shareFromType2 = null;
        if (obj instanceof VideoPublishEditModel) {
            Intrinsics.areEqual(VideoPublishEditModelExtKt.LJJJJLI((VideoPublishEditModel) obj), ShareFromType.SHARE_COMMENT.getType());
        } else if (obj instanceof CreationData) {
            ShareToStoryModel shareToStoryModel = ((CreationData) obj).getShareToStoryModel();
            if (shareToStoryModel != null) {
                shareFromType = shareToStoryModel.getShareFromType();
            } else {
                shareFromType = null;
            }
            Intrinsics.areEqual(shareFromType, ShareFromType.SHARE_COMMENT.getType());
        }
        textView.setText("转发成功");
        TextView textView2 = (TextView) findViewById(R.id.yb6);
        Object obj2 = this.args;
        if (obj2 instanceof VideoPublishEditModel) {
            Intrinsics.areEqual(VideoPublishEditModelExtKt.LJJJJLI((VideoPublishEditModel) obj2), ShareFromType.SHARE_COMMENT.getType());
        } else if (obj2 instanceof CreationData) {
            ShareToStoryModel shareToStoryModel2 = ((CreationData) obj2).getShareToStoryModel();
            if (shareToStoryModel2 != null) {
                shareFromType2 = shareToStoryModel2.getShareFromType();
            }
            Intrinsics.areEqual(shareFromType2, ShareFromType.SHARE_COMMENT.getType());
        }
        textView2.setText("点击查看作品");
    }

    public final void processLanding() {
        String secUid;
        User author;
        try {
            CommentService.LIZ.getClass();
            CommentServiceImpl.LLLL().LJIIJJI(this.activity);
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sho.w.sha30", "prlan", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        try {
            if (C1093580eSH.LIZIZ.getCommonService().LJ()) {
                if (FamiliarTabService.INSTANCE.baseService().haveFamiliarTab()) {
                    SmartRouter.buildRoute(this.activity, "aweme://land_tab?tabid=homepage_familiar&enter_method=cmt_publish_notification").open();
                } else {
                    SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(this.activity, "aweme://user/profile/");
                    Aweme aweme = this.aweme;
                    String enterFrom = null;
                    if (aweme != null && (author = aweme.getAuthor()) != null) {
                        secUid = author.getSecUid();
                    } else {
                        secUid = null;
                    }
                    smartRouteBuildRoute.withParam("sec_user_id", secUid);
                    Object obj = this.args;
                    if (obj instanceof VideoPublishEditModel) {
                        EditReportModel editReportModel = ((VideoPublishEditModel) obj).getEditReportModel();
                        if (editReportModel != null) {
                            enterFrom = editReportModel.getEnterFrom();
                        }
                        smartRouteBuildRoute.withParam("enter_from", enterFrom);
                        smartRouteBuildRoute.withParam("enter_method", "cmt_publish_notification");
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(this.activity, smartRouteBuildRoute.buildIntent());
                    Activity activity = this.activity;
                    Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type android.app.Activity");
                    activity.overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left);
                }
            } else {
                SmartRouter.buildRoute(this.activity, "aweme://land_tab?tabid=homepage_follow&enter_method=cmt_publish_notification").open();
            }
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.sho.w.sha30", "prlan", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th2));
        }
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_shortvideo_widget_ShareCommentPublishDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(Dialog dialog) {
        if (EnableUIActionAddFeMsgSetting.enable) {
            UIActionUtil.INSTANCE.callStartDialog(dialog);
        }
        super.onStart();
    }

    public static void com_ss_android_ugc_aweme_shortvideo_widget_ShareCommentPublishDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(ShareCommentPublishDialog shareCommentPublishDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(shareCommentPublishDialog, false);
        }
        shareCommentPublishDialog.com_ss_android_ugc_aweme_shortvideo_widget_ShareCommentPublishDialog__hide$___twin___();
    }

    public static void com_ss_android_ugc_aweme_shortvideo_widget_ShareCommentPublishDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(ShareCommentPublishDialog shareCommentPublishDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(shareCommentPublishDialog, true);
        }
        shareCommentPublishDialog.com_ss_android_ugc_aweme_shortvideo_widget_ShareCommentPublishDialog__onStart$___twin___();
    }

    public static void com_ss_android_ugc_aweme_shortvideo_widget_ShareCommentPublishDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(ShareCommentPublishDialog shareCommentPublishDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(shareCommentPublishDialog, false);
        }
        shareCommentPublishDialog.com_ss_android_ugc_aweme_shortvideo_widget_ShareCommentPublishDialog__onStop$___twin___();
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
        setContentView(R.layout.__res_0x7f0d0bb3);
        Window window = getWindow();
        if (window != null && (attributes = window.getAttributes()) != null) {
            attributes.width = UIUtils.getScreenWidth(getContext());
            attributes.gravity = 48;
        }
        setCancelable(true);
        initView();
        mobShowEvent();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ShareCommentPublishDialog(Activity activity, Aweme aweme, Object obj) {
        super(activity, R.style.__res_0x7f120af0);
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        this.activity = activity;
        this.aweme = aweme;
        this.args = obj;
        this.dismissAction = new Runnable() { // from class: X.0eBb
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.dismiss();
            }
        };
        this.mGestureDetector = new GestureDetector(getContext(), new GestureDetector.SimpleOnGestureListener() { // from class: X.0eBa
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
