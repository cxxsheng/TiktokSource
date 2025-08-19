package com.ss.android.ugc.aweme.views;

import X.C0XNL;
import X.C1BIP;
import X.C1CS6;
import X.C1CSD;
import X.C21314118Mm;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RenderNode;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public class CheckHiddenConstraintLayout extends ConstraintLayout implements C1BIP {
    public boolean a;

    public RenderNode updateDisplayListIfDirty() {
        return com_ss_android_ugc_aweme_views_CheckHiddenConstraintLayout_com_ss_android_ugc_aweme_lancet_ViewPagerLancet_updateDisplayListIfDirtyChildren3(this);
    }

    @Override // X.C1BIP
    public void setEnableDrawChild(boolean z) {
        this.a = z;
    }

    public CheckHiddenConstraintLayout(Context context) {
        super(context);
        this.a = true;
    }

    public static RenderNode com_ss_android_ugc_aweme_views_CheckHiddenConstraintLayout_com_ss_android_ugc_aweme_lancet_ViewPagerLancet_updateDisplayListIfDirtyChildren3(CheckHiddenConstraintLayout checkHiddenConstraintLayout) {
        Intrinsics.checkNotNull(checkHiddenConstraintLayout, "null cannot be cast to non-null type android.view.ViewGroup");
        if (C21314118Mm.LIZIZ && !C21314118Mm.LIZLLL && (checkHiddenConstraintLayout.getParent() instanceof C1CS6)) {
            ViewParent parent = checkHiddenConstraintLayout.getParent();
            Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type com.ss.android.ugc.aweme.viewopt.ISyncFrameOptViewPager");
            C1CSD viewPagerSyncStrategy = ((C1CS6) parent).getViewPagerSyncStrategy();
            if (viewPagerSyncStrategy.LJ(checkHiddenConstraintLayout)) {
                return super.updateDisplayListIfDirty();
            }
            return (RenderNode) viewPagerSyncStrategy.LJIILIIL();
        }
        return super.updateDisplayListIfDirty();
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.vie3.CheckHiddenConstraintLayout", "com_ss_android_ugc_aweme_views_CheckHiddenConstraintLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public CheckHiddenConstraintLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.a = true;
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (this.a && super.drawChild(canvas, view, j)) {
            return true;
        }
        return false;
    }
}
