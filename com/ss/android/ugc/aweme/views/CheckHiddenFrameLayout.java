package com.ss.android.ugc.aweme.views;

import X.C0XNL;
import X.C1CS6;
import X.C1CSD;
import X.C21314118Mm;
import android.content.Context;
import android.graphics.RenderNode;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.ViewParent;
import android.widget.FrameLayout;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public class CheckHiddenFrameLayout extends FrameLayout {
    public boolean a;

    public RenderNode updateDisplayListIfDirty() {
        return com_ss_android_ugc_aweme_views_CheckHiddenFrameLayout_com_ss_android_ugc_aweme_lancet_ViewPagerLancet_updateDisplayListIfDirtyChildren(this);
    }

    public void setCanDispatchEvent(boolean z) {
        this.a = z;
    }

    public CheckHiddenFrameLayout(Context context) {
        super(context);
        this.a = true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (this.a) {
            return super.dispatchTouchEvent(motionEvent);
        }
        return false;
    }

    public static RenderNode com_ss_android_ugc_aweme_views_CheckHiddenFrameLayout_com_ss_android_ugc_aweme_lancet_ViewPagerLancet_updateDisplayListIfDirtyChildren(CheckHiddenFrameLayout checkHiddenFrameLayout) {
        Intrinsics.checkNotNull(checkHiddenFrameLayout, "null cannot be cast to non-null type android.view.ViewGroup");
        if (C21314118Mm.LIZIZ && !C21314118Mm.LIZLLL && (checkHiddenFrameLayout.getParent() instanceof C1CS6)) {
            ViewParent parent = checkHiddenFrameLayout.getParent();
            Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type com.ss.android.ugc.aweme.viewopt.ISyncFrameOptViewPager");
            C1CSD viewPagerSyncStrategy = ((C1CS6) parent).getViewPagerSyncStrategy();
            if (viewPagerSyncStrategy.LJ(checkHiddenFrameLayout)) {
                return super.updateDisplayListIfDirty();
            }
            return (RenderNode) viewPagerSyncStrategy.LJIILIIL();
        }
        return super.updateDisplayListIfDirty();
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.vie3.CheckHiddenFrameLayout", "com_ss_android_ugc_aweme_views_CheckHiddenFrameLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public CheckHiddenFrameLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.a = true;
    }
}
