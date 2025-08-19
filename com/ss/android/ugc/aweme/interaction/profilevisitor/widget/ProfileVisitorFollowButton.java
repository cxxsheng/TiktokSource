package com.ss.android.ugc.aweme.interaction.profilevisitor.widget;

import X.C0XNL;
import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.view.MotionEvent;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.relation.view.FollowUserButton;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class ProfileVisitorFollowButton extends FollowUserButton {
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public int f10954m;

    @Override // com.ss.android.ugc.aweme.relation.view.FollowUserButton
    public int getMFollowedBackgroundResId() {
        return this.f10954m;
    }

    public final boolean getOnlyShowWhenDoubleFollow() {
        return this.l;
    }

    @Override // com.ss.android.ugc.aweme.relation.view.FollowUserButton
    public void setMFollowedBackgroundResId(int i) {
        this.f10954m = i;
    }

    public final void setOnlyShowWhenDoubleFollow(boolean z) {
        this.l = z;
    }

    @Override // com.ss.android.ugc.aweme.relation.view.FollowUserButton, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.int1.pro26.w.ProfileVisitorFollowButton", "com_ss_android_ugc_aweme_interaction_profilevisitor_widget_ProfileVisitorFollowButton_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // com.ss.android.ugc.aweme.relation.view.FollowUserButton, X.InterfaceC1382030lxW
    public final void LJIIIZ(int i, int i2) throws Resources.NotFoundException {
        super.LJIIIZ(i, i2);
        if (this.l && i != 2) {
            setVisibility(8);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ProfileVisitorFollowButton(Context context, AttributeSet attrs) {
        int i;
        super(context, attrs, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attrs, "attrs");
        int theme = getTheme();
        if (theme != 1) {
            if (theme != 2) {
                i = R.drawable.__res_0x7f085284;
            } else {
                i = R.drawable.__res_0x7f085282;
            }
        } else {
            i = R.drawable.__res_0x7f085286;
        }
        this.f10954m = i;
    }
}
