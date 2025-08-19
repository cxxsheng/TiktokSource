package com.ss.android.ugc.aweme.tools.infini.thumb.widget.ui;

import X.C0XNL;
import android.content.Context;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.MotionEvent;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.tools.utils.UIUtils;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class InfiniThumbnailRecyclerView extends RecyclerView {
    public final RectF a;
    public boolean b;
    public boolean c;
    public final float d;
    public final float e;

    @Override // android.view.View
    public float getLeftFadingEdgeStrength() {
        return 0.0f;
    }

    public final float getBottomGap() {
        return this.e;
    }

    public final boolean getCanTouch() {
        return this.c;
    }

    public final float getTopGap() {
        return this.d;
    }

    public final void setCanTouch(boolean z) {
        this.c = z;
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent e) {
        boolean zOnInterceptTouchEvent;
        Intrinsics.checkNotNullParameter(e, "e");
        if (e.getActionMasked() == 0 && (!this.c || e.getY() < this.d || e.getY() > getHeight() - this.e)) {
            zOnInterceptTouchEvent = false;
        } else {
            zOnInterceptTouchEvent = super.onInterceptTouchEvent(e);
        }
        Boolean boolValueOf = Boolean.valueOf(zOnInterceptTouchEvent);
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZIZ(zBooleanValue, e, this);
                    return zBooleanValue;
                }
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.t.inf.thu.w.ui.InfiniThumbnailRecyclerView", "com_ss_android_ugc_aweme_tools_infini_thumb_widget_ui_InfiniThumbnailRecyclerView_com_bytedance_android_replay_business_touch_TouchEventLancet_onInterceptTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
    public final boolean onTouchEvent(MotionEvent e) {
        boolean zOnTouchEvent;
        Intrinsics.checkNotNullParameter(e, "e");
        if (e.getActionMasked() == 0 && (!this.c || e.getY() < this.d || e.getY() > getHeight() - this.e)) {
            zOnTouchEvent = false;
        } else {
            zOnTouchEvent = super.onTouchEvent(e);
        }
        Boolean boolValueOf = Boolean.valueOf(zOnTouchEvent);
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, e, this);
                    return zBooleanValue;
                }
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.t.inf.thu.w.ui.InfiniThumbnailRecyclerView", "com_ss_android_ugc_aweme_tools_infini_thumb_widget_ui_InfiniThumbnailRecyclerView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public InfiniThumbnailRecyclerView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InfiniThumbnailRecyclerView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = new RectF();
        this.c = true;
        this.d = UIUtils.dip2Px(96.0f);
        this.e = UIUtils.dip2Px(62.0f);
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        if (!this.b) {
            this.a.set(0.0f, i2, UIUtils.getScreenWidth(getContext()), getMeasuredHeight() + UIUtils.dip2Px(96.0f));
            this.b = true;
        }
        super.onLayout(z, i, i2, i3, i4);
    }
}
