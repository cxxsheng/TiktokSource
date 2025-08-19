package com.ss.android.ugc.aweme.feed.ui.masklayer2.layout;

import X.C0XNL;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.OverScroller;
import androidx.core.widget.NestedScrollView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import java.lang.reflect.Field;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class FixGentleFlingNestedScrollView extends NestedScrollView {
    public final OverScroller a;
    public boolean b;

    private final OverScroller getOverScroller() {
        Field declaredField;
        Object obj;
        try {
            Class superclass = FixGentleFlingNestedScrollView.class.getSuperclass();
            if (superclass != null) {
                declaredField = superclass.getDeclaredField("mScroller");
            } else {
                declaredField = null;
            }
            if (declaredField != null) {
                declaredField.setAccessible(true);
            }
            if (declaredField == null) {
                obj = null;
            } else {
                obj = declaredField.get(this);
            }
            if (obj instanceof OverScroller) {
                return (OverScroller) obj;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.ui.mas1.lay.fix9", "govescr7", "java/lang/Throwable", ProfileManager.VERSION);
        }
        return null;
    }

    @Override // androidx.core.widget.NestedScrollView
    public final void fling(int i) {
        super.fling(i);
        if (getChildCount() > 0) {
            this.b = true;
        }
    }

    @Override // androidx.core.widget.NestedScrollView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.ui.mas1.lay.fix9", "com_ss_android_ugc_aweme_feed_ui_masklayer2_layout_FixGentleFlingNestedScrollView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public FixGentleFlingNestedScrollView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FixGentleFlingNestedScrollView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = getOverScroller();
    }

    @Override // androidx.core.widget.NestedScrollView, android.view.View
    public final void onScrollChanged(int i, int i2, int i3, int i4) {
        int measuredHeight;
        super.onScrollChanged(i, i2, i3, i4);
        if (this.b) {
            if (Math.abs(i2 - i4) > 3 && i2 != 0) {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this, 0);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt != null) {
                    measuredHeight = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getMeasuredHeight();
                } else {
                    measuredHeight = 0;
                }
                if (i2 != measuredHeight - getMeasuredHeight()) {
                    return;
                }
            }
            this.b = false;
            OverScroller overScroller = this.a;
            if (overScroller != null) {
                overScroller.abortAnimation();
            }
        }
    }
}
