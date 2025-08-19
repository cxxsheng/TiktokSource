package com.ss.android.ugc.aweme.im.business.mediaselectpage.fastscroll;

import X.C0QZC;
import X.C0QZD;
import X.C0QZK;
import X.C0XNL;
import Y.ARunnableS352S0100000_16;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS844S0100000_13;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes9.dex */
public final class ImFastScrollRecyclerView extends RecyclerView {
    public C0QZD a;
    public int b;
    public final Lazy c;
    public boolean d;

    public final int getVelocityY() {
        return this.b;
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
    }

    private final int getScreenHeight() {
        return ((Number) this.c.getValue()).intValue();
    }

    public final void setVelocityY(int i) {
        this.b = i;
    }

    public final void setFastScrollListener(C0QZC c0qzc) {
        C0QZD c0qzd = this.a;
        if (c0qzd != null) {
            c0qzd.setFastScrollListener(c0qzc);
        }
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        super.setVisibility(i);
        C0QZD c0qzd = this.a;
        if (c0qzd != null) {
            c0qzd.setVisibility(i);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.recyclerview.widget.RecyclerView
    public void setAdapter(RecyclerView.Adapter<?> adapter) {
        C0QZD c0qzd;
        super.setAdapter(adapter);
        if ((adapter instanceof C0QZK) && (c0qzd = this.a) != null) {
            c0qzd.setSectionIndexer((C0QZK) adapter);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.mediaselectpage.fastscroll.ImFastScrollRecyclerView", "com_ss_android_ugc_aweme_im_business_mediaselectpage_fastscroll_ImFastScrollRecyclerView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setFastScrollEnabled(boolean z) {
        C0QZD c0qzd;
        C0QZD c0qzd2 = this.a;
        if (c0qzd2 != null) {
            c0qzd2.setEnabled(z);
        }
        this.d = z;
        if (z && (c0qzd = this.a) != null) {
            c0qzd.f = this;
            if (c0qzd.getParent() instanceof ViewGroup) {
                c0qzd.setLayoutParams((ViewGroup) c0qzd.getParent());
            } else if (getParent() instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) getParent();
                viewGroup.addView(c0qzd);
                c0qzd.setLayoutParams(viewGroup);
            }
            addOnScrollListener(c0qzd.f2033t);
            TimonTransmit.android_view_View_post(c0qzd, new ARunnableS352S0100000_16(c0qzd, 9));
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public final boolean fling(int i, int i2) {
        this.b = i2;
        return super.fling(i, i2);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ImFastScrollRecyclerView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ImFastScrollRecyclerView(Context context, AttributeSet attributeSet, int i) {
        C0QZD c0qzd;
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 470));
        C0QZD c0qzd2 = new C0QZD(context);
        this.a = c0qzd2;
        c0qzd2.n = 150;
        c0qzd2.setId(R.id.iba);
        SceneContextHookUtil.setViewInvokePoint(c0qzd2, "com.ss.android.ugc.aweme.im.business.mediaselectpage.fastscroll.ImFastScrollRecyclerView.initFastScroller()");
        C0QZD c0qzd3 = this.a;
        if (c0qzd3 != null) {
            c0qzd3.setEnabled(false);
        }
        if ((getAdapter() instanceof C0QZK) && (c0qzd = this.a) != null) {
            c0qzd.setSectionIndexer((C0QZK) getAdapter());
        }
        boolean z = this.d;
        C0QZD c0qzd4 = this.a;
        if (c0qzd4 != null) {
            c0qzd4.setEnabled(z);
        }
    }
}
