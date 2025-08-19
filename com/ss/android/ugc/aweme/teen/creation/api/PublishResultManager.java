package com.ss.android.ugc.aweme.teen.creation.api;

import Y.ACListenerS40S0100000_2;
import android.app.Activity;
import android.graphics.Bitmap;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import android.widget.ImageView;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.common.widget.PullUpLayout;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.teen.base.utils.UiExtKt;
import com.ss.android.ugc.aweme.teen.creation.api.TeenCreationPublishSuccessEvent;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes14.dex */
public final class PublishResultManager {
    public static final PublishResultManager INSTANCE = new PublishResultManager();

    public final void showSuccessInAppPush(final TeenCreationPublishSuccessEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        ThreadUtils.LIZJ(500L, new Runnable() { // from class: X.0WpA
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Object objEmptyList;
                View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
                Activity inAppPushActivity = event.getInAppPushActivity();
                if (inAppPushActivity != null) {
                    TeenCreationPublishSuccessEvent teenCreationPublishSuccessEvent = event;
                    C839120Wp9 c839120Wp9 = new C839120Wp9(inAppPushActivity);
                    c839120Wp9.b = 5000;
                    String string = UiExtKt.LJI().getString(R.string.__res_0x7f118825);
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    Bitmap bitmap = teenCreationPublishSuccessEvent.LIZIZ;
                    C839150WpC c839150WpC = c839120Wp9.h;
                    c839150WpC.getClass();
                    TextView textView = c839150WpC.LIZJ;
                    if (textView != null) {
                        textView.setText(string);
                    }
                    TextView textView2 = c839150WpC.LIZLLL;
                    if (textView2 != null) {
                        UiExtKt.LJIILL(textView2);
                    }
                    ImageView imageView = c839150WpC.LIZIZ;
                    if (imageView != null) {
                        imageView.setImageBitmap(bitmap);
                    }
                    Aweme aweme = teenCreationPublishSuccessEvent.getAweme();
                    if (aweme == null || (objEmptyList = CollectionsKt__CollectionsKt.arrayListOf(aweme)) == null) {
                        objEmptyList = CollectionsKt__CollectionsKt.emptyList();
                    }
                    c839120Wp9.j = new ACListenerS40S0100000_2(objEmptyList, 4121);
                    PullUpLayout pullUpLayout = c839120Wp9.c;
                    if (pullUpLayout != null) {
                        pullUpLayout.LIZIZ();
                    }
                    Activity activity = c839120Wp9.a;
                    if (activity != null && !activity.isFinishing() && !activity.isDestroyed() && !c839120Wp9.isShowing()) {
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        long j = c839120Wp9.b;
                        c839120Wp9.f = jCurrentTimeMillis + j;
                        PullUpLayout pullUpLayout2 = c839120Wp9.c;
                        if (pullUpLayout2 != null) {
                            TimonTransmit.android_view_View_postDelayed(pullUpLayout2, c839120Wp9.e, j);
                        }
                        try {
                            if (c839120Wp9.g.getParent() != null) {
                                ViewParent parent = c839120Wp9.g.getParent();
                                Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.view.ViewGroup");
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView((ViewGroup) parent, c839120Wp9.g);
                            }
                            Window window = c839120Wp9.a.getWindow();
                            if (window != null) {
                                viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window);
                            } else {
                                viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = null;
                            }
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_showAtLocation_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_showAtLocation_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$PopupWindowLancet_showAtLocation(c839120Wp9, viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, 48, 0, -UIUtils.getStatusBarHeight(AppContextManager.INSTANCE.getApplicationContext()));
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.te.ba.ina.ina1", "s", "java/lang/Exception", ProfileManager.VERSION);
                            CrashlyticsWrapper.log(6, "InAppPushPopupWindow", e.getMessage());
                        }
                    }
                }
            }
        });
        if (event.LIZJ) {
            Activity[] activityStack = ActivityStack.getActivityStack();
            for (int length = activityStack.length - 2; length >= 0; length--) {
                Activity activity = activityStack[length];
                if (activity != null) {
                    activity.finish();
                }
            }
        }
    }
}
