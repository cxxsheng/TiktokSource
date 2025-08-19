package com.ss.android.ugc.aweme.familiar.innerview.titlebar.addfriend;

import X.C0XNL;
import X.C1034730cvM;
import X.C119Z;
import X.C18NZ;
import X.C19332510dU;
import X.C19386510mC;
import X.C19427710sq;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.badge.DuxBadgeView;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.SocialLog;
import com.ss.android.ugc.aweme.utils.ViewExtensionFunctionsKt;
import defpackage.v2;
import kotlin.jvm.internal.ALambdaS922S0100000_38;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes33.dex */
public final class FamiliarFriendsIcon extends FrameLayout {
    public final DuxBadgeView a;
    public final DuxBadgeView b;
    public Integer c;
    public final C19427710sq d;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public FamiliarFriendsIcon(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 4);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final boolean LIZ() {
        DuxBadgeView duxBadgeView = this.b;
        if (duxBadgeView == null || duxBadgeView.getVisibility() != 0) {
            return false;
        }
        return true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        EventBusWrapper.register(this);
        ComplianceServiceProvider.businessService().addPersonalRecommendStatusListener(this.d);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        EventBusWrapper.unregister(this);
        ComplianceServiceProvider.businessService().removePersonalRecommendStatusListener(this.d);
    }

    @Subscribe
    public final void onDismissRecFriendBadgeEvent(C19332510dU event) {
        Intrinsics.checkNotNullParameter(event, "event");
        SocialLog.LIZ.LIZLLL("FamiliarFriendsIcon", "add friend dismiss");
        DuxBadgeView duxBadgeView = this.a;
        if (duxBadgeView != null) {
            duxBadgeView.hide();
        }
    }

    @Subscribe
    public final void onRecFriendBadgeEvent(C19386510mC event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (LIZ()) {
            return;
        }
        DuxBadgeView duxBadgeView = this.a;
        if (duxBadgeView != null) {
            duxBadgeView.hide();
        }
        this.c = Integer.valueOf(event.LIZ);
        int i = event.LIZ;
        if (i > 0) {
            DuxBadgeView duxBadgeView2 = this.a;
            if (duxBadgeView2 != null) {
                duxBadgeView2.LJJIFFI(i);
            }
            new C1034730cvM().LIZ();
            SocialLog.LIZ.LIZLLL("FamiliarFriendsIcon", "add friend show");
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fa.inn4.tit.addfriend.FamiliarFriendsIcon", "com_ss_android_ugc_aweme_familiar_innerview_titlebar_addfriend_FamiliarFriendsIcon_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public static void LIZIZ(int i, String str) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("notice_type", "number_dot");
        eventMapBuilderNewBuilder.appendParam("action_type", str);
        eventMapBuilderNewBuilder.appendParam("new_mate_cnt", i);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("mate_notice", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.familiar.innerview.titlebar.addfriend.FamiliarFriendsIcon", "com.ss.android.ugc.aweme.familiar.innerview.titlebar.addfriend.FamiliarFriendsIcon", "newFriendMob", "(Ljava/lang/String;I)V", "0");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Type inference failed for: r0v9, types: [X.10sq] */
    public FamiliarFriendsIcon(Context context, AttributeSet attributeSet, int i) throws Throwable {
        attributeSet = (i & 2) != 0 ? null : attributeSet;
        Intrinsics.checkNotNullParameter(context, "context");
        super(context, attributeSet, 0);
        setClipChildren(false);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d108d, this, true);
        DuxBadgeView duxBadgeView = (DuxBadgeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.h90);
        this.a = duxBadgeView;
        DuxBadgeView duxBadgeView2 = (DuxBadgeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.h91);
        this.b = duxBadgeView2;
        ViewExtensionFunctionsKt.onDebounceClick(500L, this, new ALambdaS922S0100000_38(this, 283));
        C119Z c119z = C119Z.LIZ;
        if (C119Z.LJFF() && ABManager.getInstance().getBooleanValue(true, "homepage_familiar_find_friends_support_new_friends_dot", 31744, false)) {
            if (C119Z.LJII() > 0) {
                if (duxBadgeView != null) {
                    duxBadgeView.hide();
                }
                if (duxBadgeView2 != null) {
                    duxBadgeView2.setVisibility(0);
                }
                SocialLog.LIZ.LIZLLL("FamiliarFriendsIcon", "new friend show");
            } else {
                if (duxBadgeView2 != null) {
                    duxBadgeView2.hide();
                }
                SocialLog.LIZ.LIZLLL("FamiliarFriendsIcon", "new friend hide");
            }
        }
        this.d = new C18NZ() { // from class: X.10sq
            @Override // X.C18NZ
            public final void LJJLL(boolean z) {
                DuxBadgeView duxBadgeView3;
                if (!z && (duxBadgeView3 = this.a.a) != null) {
                    duxBadgeView3.hide();
                }
            }
        };
    }
}
