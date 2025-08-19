package com.ss.android.ugc.aweme.familiar.innerview.titlebar.addfriend;

import X.C03CC;
import X.C0XNL;
import X.C119Z;
import android.content.Context;
import android.graphics.PorterDuff;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.badge.DuxBadgeView;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.familiar.friends_story.exp.StoryExpManager;
import com.ss.android.ugc.aweme.utils.ViewExtensionFunctionsKt;
import defpackage.v2;
import kotlin.jvm.internal.ALambdaS511S0200000_38;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class FamiliarNewFriendsIcon extends FrameLayout {
    public DuxImageView a;
    public final DuxBadgeView b;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public FamiliarNewFriendsIcon(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 4);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final DuxImageView getIcon() {
        return this.a;
    }

    public final void setIcon(DuxImageView duxImageView) {
        this.a = duxImageView;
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fa.inn4.tit.addfriend.FamiliarNewFriendsIcon", "com_ss_android_ugc_aweme_familiar_innerview_titlebar_addfriend_FamiliarNewFriendsIcon_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public static void LIZ(int i, String str) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("notice_type", "number_dot");
        eventMapBuilderNewBuilder.appendParam("action_type", str);
        eventMapBuilderNewBuilder.appendParam("new_mate_cnt", i);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("mate_notice", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.familiar.innerview.titlebar.addfriend.FamiliarNewFriendsIcon", "com.ss.android.ugc.aweme.familiar.innerview.titlebar.addfriend.FamiliarNewFriendsIcon", "mob", "(Ljava/lang/String;I)V", "0");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public FamiliarNewFriendsIcon(Context context, AttributeSet attributeSet, int i) throws Throwable {
        DuxImageView duxImageView = null;
        attributeSet = (i & 2) != 0 ? null : attributeSet;
        Intrinsics.checkNotNullParameter(context, "context");
        super(context, attributeSet, 0);
        setClipChildren(false);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d1092, this, true);
        DuxImageView duxImageView2 = (DuxImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.h_7_res_0x7f0a391d);
        if (duxImageView2 != null) {
            if (StoryExpManager.LIZ()) {
                duxImageView2.setColorFilter(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.TextPrimary), PorterDuff.Mode.SRC_IN);
            } else {
                duxImageView2.setImageResource(R.drawable.__res_0x7f081dff);
            }
            duxImageView = duxImageView2;
        }
        this.a = duxImageView;
        DuxBadgeView duxBadgeView = (DuxBadgeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.h_6_res_0x7f0a391c);
        this.b = duxBadgeView;
        C03CC.LIZIZ.LIZ(duxBadgeView);
        if (C119Z.LJFF()) {
            int iLJII = C119Z.LJII();
            if (duxBadgeView != null) {
                duxBadgeView.LJJIFFI(iLJII);
            }
        } else if (duxBadgeView != null) {
            duxBadgeView.hide();
        }
        ViewExtensionFunctionsKt.onDebounceClick(500L, this, new ALambdaS511S0200000_38(context, this, 30));
    }
}
