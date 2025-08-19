package com.ss.android.ugc.aweme.feed.quick.uimodule;

import X.AbstractC1356970lJ6;
import X.C1090650eNY;
import X.C1115400f1T;
import X.C514240JzP;
import Y.ACListenerS25S0200000_12;
import Y.AObserverS242S0100000_12;
import Y.AObserverS259S0100000_29;
import Y.AObserverS389S0200000_19;
import android.text.TextUtils;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QViewModelOwner;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS327S0000000_29;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.ALambdaS913S0100000_29;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class FeedLittleBellPresenter extends AbstractC1356970lJ6 {
    public final Lazy f = LazyKt__LazyJVMKt.lazy(AFLambdaS327S0000000_29.get$arr$(299));
    public final Lazy g = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 332));

    public final Keva U() {
        return (Keva) this.f.getValue();
    }

    @Override // X.AbstractC1356970lJ6
    public final void onShow() {
        String authorUid;
        Aweme aweme;
        super.onShow();
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        VideoItemParams videoItemParams = this.c;
        String eventType = null;
        if (videoItemParams != null && (aweme = videoItemParams.getAweme()) != null) {
            authorUid = aweme.getAuthorUid();
        } else {
            authorUid = null;
        }
        eventMapBuilderNewBuilder.appendParam("author_id", authorUid);
        VideoItemParams videoItemParams2 = this.c;
        if (videoItemParams2 != null) {
            eventType = videoItemParams2.getEventType();
        }
        eventMapBuilderNewBuilder.appendParam("enter_from", eventType);
        eventMapBuilderNewBuilder.appendParam("show_location", "inner");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("new_video_notification_bar_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.quick.uimodule.FeedLittleBellPresenter", "com.ss.android.ugc.aweme.feed.quick.uimodule.FeedLittleBellPresenter", "onShow", "()V", "0");
    }

    public final String T(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append('_');
        sb.append(AccountProxyService.userService().getCurUserId());
        return StringBuilderCache.release(sb);
    }

    @Override // X.InterfaceC816740Vu9
    public final boolean shouldShow(VideoItemParams videoItemParams) {
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        if (!C1115400f1T.LIZIZ() && C1090650eNY.LIZ && TextUtils.equals(videoItemParams.getEventType(), "others_homepage")) {
            return true;
        }
        return false;
    }

    public final void V(String str) {
        String authorUid;
        Aweme aweme;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        VideoItemParams videoItemParams = this.c;
        String eventType = null;
        if (videoItemParams != null && (aweme = videoItemParams.getAweme()) != null) {
            authorUid = aweme.getAuthorUid();
        } else {
            authorUid = null;
        }
        eventMapBuilderNewBuilder.appendParam("author_id", authorUid);
        VideoItemParams videoItemParams2 = this.c;
        if (videoItemParams2 != null) {
            eventType = videoItemParams2.getEventType();
        }
        eventMapBuilderNewBuilder.appendParam("enter_from", eventType);
        eventMapBuilderNewBuilder.appendParam("action_type", str);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("new_video_notification_bar_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.quick.uimodule.FeedLittleBellPresenter", "com.ss.android.ugc.aweme.feed.quick.uimodule.FeedLittleBellPresenter", "onClick", "(Ljava/lang/String;)V", "0");
    }

    @Override // X.AbstractC1356970lJ6
    public final void onBindSafe(QModel qModel) {
        VideoItemParams videoItemParams = this.c;
        if (videoItemParams != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.r7z), new ACListenerS25S0200000_12(videoItemParams, this, 6));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.r0c), new ACListenerS25S0200000_12(videoItemParams, this, 5));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(getView(), new View.OnClickListener() { // from class: X.04jA
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ViewEventTracker.onViewClick(view);
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        LIZ(this, view);
                    } else {
                        OperateMonitor.onClick(view, ViewOnClickListenerC1219704jA.class.getName());
                        LIZ(this, view);
                    }
                }

                public static void LIZ(ViewOnClickListenerC1219704jA viewOnClickListenerC1219704jA, View view) {
                    String simpleName;
                    viewOnClickListenerC1219704jA.getClass();
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",2,");
                            sb.append(viewOnClickListenerC1219704jA.toString());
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
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.q.uim.FeedLittleBellPresenter$initListener$2", "com_ss_android_ugc_aweme_feed_quick_uimodule_FeedLittleBellPresenter$initListener$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC1356970lJ6
    public final void observeVM(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        super.observeVM(fragment);
        VideoItemParams videoItemParams = this.c;
        if (videoItemParams == null) {
            return;
        }
        FeedItemFragmentVM feedItemFragmentVM = (FeedItemFragmentVM) new ViewModelProvider(fragment, ((QViewModelOwner) fragment).getFactory()).get(FeedItemFragmentVM.class);
        feedItemFragmentVM.b1.observe(fragment, new AObserverS389S0200000_19(videoItemParams, this, 3));
        feedItemFragmentVM.Q5.observe(fragment, new C514240JzP(new ALambdaS913S0100000_29(this, 336)));
        feedItemFragmentVM.N5.observe(fragment, new AObserverS259S0100000_29(this, 83));
        feedItemFragmentVM.b.observe(fragment, new AObserverS242S0100000_12(this, 3));
    }
}
