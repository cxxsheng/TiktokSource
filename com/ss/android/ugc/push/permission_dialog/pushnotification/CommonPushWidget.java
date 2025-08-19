package com.ss.android.ugc.push.permission_dialog.pushnotification;

import X.C0X1P;
import X.C0XNL;
import android.content.Context;
import android.view.MotionEvent;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.innerpush.api.banner.BannerInfo;
import com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerView;
import defpackage.v2;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS909S0100000_25;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public class CommonPushWidget extends BaseBannerView {
    public Function0<Unit> actionCallback;
    public Function1<? super String, Unit> dismissCallback;
    public boolean isClicked;
    public Function0<Unit> showCallback;

    public boolean com_ss_android_ugc_push_permission_dialog_pushnotification_CommonPushWidget__onTouchEvent$___twin___(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerView
    public int getBannerViewStyleLayoutRes() {
        return R.layout.__res_0x7f0d2c20;
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerView
    public boolean isUsingDuxPush() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return com_ss_android_ugc_push_permission_dialog_pushnotification_CommonPushWidget_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(this, motionEvent);
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerView
    public void setActionListener(Function1<? super Integer, Unit> function1) {
    }

    private final void reset() {
        this.isClicked = false;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViewsInLayout(this);
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerView
    public void onWindowShow() {
        Function0<Unit> function0 = this.showCallback;
        if (function0 != null) {
            function0.invoke();
        }
    }

    public CommonPushWidget(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerView
    public void showBannerContent(BannerInfo content) {
        Intrinsics.checkNotNullParameter(content, "content");
        showBanner(content);
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerView
    public void onWindowDismiss(boolean z) {
        Function1<? super String, Unit> function1;
        if (z) {
            Function1<? super String, Unit> function12 = this.dismissCallback;
            if (function12 != null) {
                function12.invoke("close");
                return;
            }
            return;
        }
        if (this.isClicked || (function1 = this.dismissCallback) == null) {
            return;
        }
        function1.invoke("close");
    }

    public void showBanner(BannerInfo content) {
        CommonPushContent commonPushContent;
        Intrinsics.checkNotNullParameter(content, "content");
        if ((content instanceof CommonPushContent) && (commonPushContent = (CommonPushContent) content) != null) {
            reset();
            this.dismissCallback = commonPushContent.getDismissCallback();
            this.showCallback = commonPushContent.getShowCallback();
            this.actionCallback = commonPushContent.getActionCallback();
            if (commonPushContent.getBuilder() != null) {
                C0X1P builder = commonPushContent.getBuilder();
                if (commonPushContent.getActionCallback() != null) {
                    builder.LIZJ(new ALambdaS909S0100000_25(this, 336));
                }
                addView(builder.LIZIZ(true));
            }
        }
    }

    public static boolean com_ss_android_ugc_push_permission_dialog_pushnotification_CommonPushWidget_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(CommonPushWidget commonPushWidget, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(commonPushWidget.com_ss_android_ugc_push_permission_dialog_pushnotification_CommonPushWidget__onTouchEvent$___twin___(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, commonPushWidget);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.pus.per3.pushnotification.CommonPushWidget", "com_ss_android_ugc_push_permission_dialog_pushnotification_CommonPushWidget_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }
}
