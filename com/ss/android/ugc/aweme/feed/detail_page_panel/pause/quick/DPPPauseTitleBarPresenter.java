package com.ss.android.ugc.aweme.feed.detail_page_panel.pause.quick;

import X.C1111104Gc;
import X.C1225190hsY;
import X.C1IUN;
import X.C2369521HiV;
import Y.ACListenerS18S0200000_4;
import Y.ATListenerS67S0110000_26;
import android.app.Activity;
import android.view.View;
import android.view.Window;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.ies.ugc.aha.util.component.ActivityUtil;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.ViewUtils;
import com.ss.android.ugc.aweme.feed.detail_page_panel.model.DetailPagePanelParams;
import com.ss.android.ugc.aweme.feed.detail_page_panel.theme.DetailPagePanelTheme;
import com.ss.android.ugc.aweme.feed.visual_speech.utils.VisualSpeechMiscHelper;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.search.helper.ISearchGuessTouchPrefetchHelper;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import kotlin.jvm.internal.AFLambdaS384S0000000_26;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class DPPPauseTitleBarPresenter extends C1225190hsY {
    public int s = -1;

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter, com.ss.android.ugc.aweme.kiwi.presenter.QIMust
    public final void mustUnbind() {
        Activity activityLIZIZ;
        Window window;
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
        if (this.s != -1 && (activityLIZIZ = ActivityUtil.INSTANCE.LIZIZ()) != null && (window = activityLIZIZ.getWindow()) != null && (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window)) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setSystemUiVisibility(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, this.s);
        }
    }

    public final void LJJJLL() {
        DetailPagePanelParams detailPagePanelParams = this.q;
        if (detailPagePanelParams == null) {
            return;
        }
        C1IUN c1iun = C1IUN.LIZJ;
        ISearchGuessTouchPrefetchHelper iSearchGuessTouchPrefetchHelperLJZI = c1iun.LJZI();
        if (iSearchGuessTouchPrefetchHelperLJZI != null) {
            String eventType = detailPagePanelParams.getEventType();
            Intrinsics.checkNotNullExpressionValue(eventType, "getEventType(...)");
            iSearchGuessTouchPrefetchHelperLJZI.guessSearchFetchCancel(eventType, "recommend_page");
        }
        c1iun.LLJILJILJ().cancel();
    }

    @Override // X.C1225190hsY, com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
    public final void LJJJJJL(QModel qModel) {
        int iCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_getSystemUiVisibility;
        FragmentActivity activity;
        Window window;
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
        super.LJJJJJL(qModel);
        View view = getView();
        if (view != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new View.OnClickListener() { // from class: X.04iz
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    ViewEventTracker.onViewClick(view2);
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        LIZ(this, view2);
                    } else {
                        OperateMonitor.onClick(view2, ViewOnClickListenerC1218604iz.class.getName());
                        LIZ(this, view2);
                    }
                }

                public static void LIZ(ViewOnClickListenerC1218604iz viewOnClickListenerC1218604iz, View view2) {
                    String simpleName;
                    viewOnClickListenerC1218604iz.getClass();
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",2,");
                            sb.append(viewOnClickListenerC1218604iz.toString());
                            sb.append(',');
                            if (view2 == null) {
                                simpleName = null;
                            } else {
                                simpleName = view2.getClass().getSimpleName();
                            }
                            sb.append(simpleName);
                            sb.append(',');
                            sb.append(strLIZ);
                            C0XNL.LIZJ.LIZ(sb.toString());
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.det4.pau1.q.DPPPauseTitleBarPresenter$onSyncBind$1", "com_ss_android_ugc_aweme_feed_detail_page_panel_pause_quick_DPPPauseTitleBarPresenter$onSyncBind$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
            DuxImageView duxImageView = (DuxImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.gg0);
            if (duxImageView != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxImageView, new ACListenerS18S0200000_4(duxImageView, this, 138));
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.gg2);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ATListenerS67S0110000_26(this, 0));
            }
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = null;
        String str = null;
        if (view != null) {
            TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.gg4);
            if (textView != null) {
                DetailPagePanelParams detailPagePanelParams = this.q;
                if (detailPagePanelParams != null) {
                    str = detailPagePanelParams.s;
                }
                textView.setText(str);
                C1111104Gc.LIZJ(textView, 17.0f);
            }
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.gg3);
        }
        VisualSpeechMiscHelper.LIZJ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, AFLambdaS384S0000000_26.get$arr$(40));
        if (C2369521HiV.LIZIZ() == DetailPagePanelTheme.DEFAULT) {
            Fragment fragment = getQContext().getFragment();
            if (fragment != null && (activity = fragment.getActivity()) != null && (window = activity.getWindow()) != null && (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window)) != null) {
                iCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_getSystemUiVisibility = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_getSystemUiVisibility(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView);
            } else {
                iCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_getSystemUiVisibility = -1;
            }
            this.s = iCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_getSystemUiVisibility;
            Activity activityLIZIZ = ActivityUtil.INSTANCE.LIZIZ();
            if (activityLIZIZ != null) {
                ViewUtils.LJIIIZ(activityLIZIZ);
            }
        }
        if (view != null) {
            view.setVisibility(0);
            view.setAlpha(1.0f);
        }
    }
}
