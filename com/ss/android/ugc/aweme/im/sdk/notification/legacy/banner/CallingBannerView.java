package com.ss.android.ugc.aweme.im.sdk.notification.legacy.banner;

import X.C0XNL;
import Y.AUListenerS0S0100001_1;
import android.animation.ObjectAnimator;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.innerpush.api.banner.BannerInfo;
import com.ss.android.ugc.aweme.innerpush.api.banner.BannerViewStyle;
import com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerView;
import defpackage.v2;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class CallingBannerView extends BaseBannerView {
    public Function1<? super Integer, Unit> a;

    @Override // com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerView, android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        return false;
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class CallingActionType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ CallingActionType[] $VALUES;
        public static final CallingActionType HIDE;
        public static final CallingActionType SHOW;
        public final int value;

        public static EnumEntries<CallingActionType> getEntries() {
            return $ENTRIES;
        }

        public final int getValue() {
            return this.value;
        }

        public static CallingActionType[] values() {
            return (CallingActionType[]) $VALUES.clone();
        }

        static {
            CallingActionType callingActionType = new CallingActionType("SHOW", 0, 0);
            SHOW = callingActionType;
            CallingActionType callingActionType2 = new CallingActionType("HIDE", 1, 1);
            HIDE = callingActionType2;
            CallingActionType[] callingActionTypeArr = {callingActionType, callingActionType2};
            $VALUES = callingActionTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(callingActionTypeArr);
        }

        public static CallingActionType valueOf(String str) {
            return (CallingActionType) Enum.valueOf(CallingActionType.class, str);
        }

        public CallingActionType(String str, int i, int i2) {
            this.value = i2;
        }
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerView
    public BannerViewStyle getBannerViewStyle() {
        return BannerViewStyle.CALLING_PUSH;
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerView
    public final void onWindowShow() {
        Function1<? super Integer, Unit> function1 = this.a;
        if (function1 != null) {
            function1.invoke(Integer.valueOf(CallingActionType.SHOW.getValue()));
        }
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerView
    public void setActionListener(Function1<? super Integer, Unit> function1) {
        this.a = function1;
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerView
    public final void onWindowDismiss(boolean z) {
        Function1<? super Integer, Unit> function1 = this.a;
        if (function1 != null) {
            function1.invoke(Integer.valueOf(CallingActionType.HIDE.getValue()));
        }
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (Boolean.FALSE != null) {
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    Intrinsics.checkNotNullExpressionValue(this, "This.get()");
                    v2.LIZJ(false, motionEvent, this);
                    return false;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.no.leg.ban.CallingBannerView", "com_ss_android_ugc_aweme_im_sdk_notification_legacy_banner_CallingBannerView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return false;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerView
    public final void showBannerContent(BannerInfo content) {
        Intrinsics.checkNotNullParameter(content, "content");
        if (!(content instanceof CallingBannerInfo)) {
            return;
        }
        CallingBannerInfo callingBannerInfo = (CallingBannerInfo) content;
        callingBannerInfo.getWidget().LJIIIIZZ();
        View viewLIZIZ = callingBannerInfo.getWidget().LIZIZ();
        ViewParent parent = viewLIZIZ.getParent();
        if (parent != null) {
            Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.view.ViewGroup");
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView((ViewGroup) parent, viewLIZIZ);
        }
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2);
        ViewGroup rootBannerView = getRootBannerView();
        if (rootBannerView != null) {
            rootBannerView.addView(viewLIZIZ, layoutParams);
        }
        viewLIZIZ.setVisibility(0);
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerView
    public final void showAnimation(Function0<Unit> function0, Function0<Unit> function02) {
        if (canExeAnim()) {
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(getRootBannerView(), "translationY", (-UIUtils.dip2Px(getContext(), 80.0f)) - UIUtils.getStatusBarHeight(getContext()), 0.0f);
            Intrinsics.checkNotNullExpressionValue(objectAnimatorOfFloat, "ofFloat(...)");
            objectAnimatorOfFloat.setDuration(300L);
            objectAnimatorOfFloat.start();
        }
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerView
    public final void hideAnimation(boolean z, Function0<Unit> function0) {
        if (canExeAnim() && z) {
            float statusBarHeight = (-getMeasuredHeight()) - UIUtils.getStatusBarHeight(getContext());
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(getRootBannerView(), "translationY", 0.0f, statusBarHeight);
            Intrinsics.checkNotNullExpressionValue(objectAnimatorOfFloat, "ofFloat(...)");
            objectAnimatorOfFloat.setDuration(300L);
            objectAnimatorOfFloat.addUpdateListener(new AUListenerS0S0100001_1(statusBarHeight, function0, 16));
            objectAnimatorOfFloat.start();
            return;
        }
        if (function0 == null) {
            return;
        }
        function0.invoke();
    }
}
