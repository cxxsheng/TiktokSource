package com.ss.android.ugc.aweme.im.sdk.notification.bean.guide;

import X.C0HDD;
import X.C0W5I;
import X.C15JY;
import X.C1740710vI2;
import X.RunnableC971280bH1;
import android.content.Context;
import android.view.View;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import androidx.lifecycle.ViewTreeLifecycleOwner;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.im.notification.IMPushSettingRepo;
import com.ss.android.ugc.aweme.im.sdk.notification.bean.guide.MessageTabPushBannerHandler;
import com.ss.android.ugc.aweme.im.service.experiment.PushGuideMigrateExperiment;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import java.util.HashMap;
import kotlin.jvm.internal.AFLambdaS457S0000000_42;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public class MessageTabPushBannerNotification implements C15JY {
    public void LIZLLL() {
        MessageTabPushBannerHandler.Companion.LIZJ(AFLambdaS457S0000000_42.get$arr$(20));
    }

    @Override // X.C15JY
    public final boolean shouldShow() {
        if (C0HDD.LIZJ(C1740710vI2.LIZJ())) {
            return false;
        }
        return true;
    }

    public static String LIZJ() {
        Integer numLIZIZ;
        C0W5I c0w5iLIZIZ = IMPushSettingRepo.LIZIZ();
        if (c0w5iLIZIZ != null && (numLIZIZ = c0w5iLIZIZ.LIZIZ()) != null && numLIZIZ.intValue() == 0) {
            return "in_and_out_nofity";
        }
        return "out_app_notify";
    }

    @Override // X.C15JY
    public final void show() {
        String showReason = LIZJ();
        Intrinsics.checkNotNullParameter(showReason, "showReason");
        ThreadPoolHelper.getScheduledExecutor().submit(new RunnableC971280bH1(showReason));
        MessageTabPushBannerHandler.Companion.LIZIZ("show");
    }

    @Override // X.C15JY
    public final void LIZIZ(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        MessageTabPushBannerHandler.Companion.LIZ(LIZJ(), "close");
        MessageTabPushBannerHandler.Companion.LIZIZ("close");
    }

    @Override // X.C15JY
    public final void LIZ(final View view) {
        Lifecycle lifecycle;
        Intrinsics.checkNotNullParameter(view, "view");
        if (PushGuideMigrateExperiment.LIZ()) {
            HashMap<String, Object> map = new HashMap<>();
            map.put("selection_type", "only_message");
            map.put("enter_from", "message");
            PlatformAbility.LIZIZ.getAwemePush().LIZJ(null, "enter_message_tab_banner", "banner", "default", map);
            MessageTabPushBannerHandler.Companion.LIZ(LIZJ(), "click");
            return;
        }
        PushGuideManager pushGuideManager = PushGuideManager.LIZ;
        Context context = view.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        pushGuideManager.getClass();
        PushGuideManager.LJIILL(null, context, null);
        final boolean zLIZJ = C0HDD.LIZJ(C1740710vI2.LIZJ());
        MessageTabPushBannerHandler.Companion.LIZ(LIZJ(), "click");
        MessageTabPushBannerHandler.Companion.LIZIZ("click");
        LifecycleOwner lifecycleOwner = ViewTreeLifecycleOwner.get(view);
        if (lifecycleOwner != null && (lifecycle = lifecycleOwner.getLifecycle()) != null) {
            lifecycle.addObserver(new ByteXGenericLifecycleObserver() { // from class: X.15Ja
                public boolean a = true;

                @Override // androidx.lifecycle.LifecycleEventObserver
                public final void onStateChanged(LifecycleOwner lifecycleOwner2, Lifecycle.Event event) {
                    if (event == Lifecycle.Event.ON_RESUME) {
                        onResume();
                    }
                }

                @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
                public final void onResume() {
                    Lifecycle lifecycle2;
                    if (this.a) {
                        this.a = false;
                        return;
                    }
                    boolean z = zLIZJ;
                    if (!z && z != C0HDD.LIZJ(C1740710vI2.LIZJ())) {
                        MessageTabPushBannerHandler.Companion.LIZIZ("open");
                    }
                    if (!zLIZJ && C0HDD.LIZJ(C1740710vI2.LIZJ())) {
                        this.LIZLLL();
                    }
                    LifecycleOwner lifecycleOwner2 = ViewTreeLifecycleOwner.get(view);
                    if (lifecycleOwner2 != null && (lifecycle2 = lifecycleOwner2.getLifecycle()) != null) {
                        lifecycle2.removeObserver(this);
                    }
                }
            });
        }
    }
}
