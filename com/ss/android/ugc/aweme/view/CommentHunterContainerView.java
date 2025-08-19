package com.ss.android.ugc.aweme.view;

import X.C0XNL;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.android.anniex.ui.AnnieXLynxView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.ui.common.BulletContainerView;
import com.bytedance.ies.hunter.base.HunterContainerView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class CommentHunterContainerView extends HunterContainerView {
    public ViewGroup v;

    private final ViewGroup getLynxViewGroup() {
        ViewGroup viewGroup = this.v;
        if (viewGroup != null) {
            return viewGroup;
        }
        ViewGroup viewGroupLJIL = LJIL(this);
        this.v = viewGroupLJIL;
        return viewGroupLJIL;
    }

    public static ViewGroup LJIL(View view) {
        if (view instanceof ViewGroup) {
            if (!(view instanceof AnnieXLynxView) && !(view instanceof BulletContainerView)) {
                ViewGroup viewGroup = (ViewGroup) view;
                int childCount = viewGroup.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(viewGroup, i);
                    Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt);
                    ViewGroup viewGroupLJIL = LJIL(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt);
                    if (viewGroupLJIL != null) {
                        return viewGroupLJIL;
                    }
                }
                return null;
            }
            return (ViewGroup) view;
        }
        return null;
    }

    @Override // com.bytedance.ies.hunter.base.HunterContainerView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.v.CommentHunterContainerView", "com_ss_android_ugc_aweme_view_CommentHunterContainerView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent ev) {
        Intrinsics.checkNotNullParameter(ev, "ev");
        ViewGroup lynxViewGroup = getLynxViewGroup();
        if (lynxViewGroup == null) {
            return super.dispatchTouchEvent(ev);
        }
        float x = ev.getX();
        float y = ev.getY();
        int childCount = lynxViewGroup.getChildCount();
        for (int i = 0; i < childCount; i++) {
            if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(lynxViewGroup, i).getVisibility() == 0 && x >= r4.getLeft() && x <= r4.getRight() && y >= r4.getTop() && y <= r4.getBottom()) {
                return super.dispatchTouchEvent(ev);
            }
        }
        return false;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CommentHunterContainerView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
