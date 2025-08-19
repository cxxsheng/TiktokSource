package com.bytedance.android.livesdk.livecommerce.view.ectag;

import X.C0OPE;
import X.C0XNL;
import X.C623150OPm;
import android.content.Context;
import android.graphics.Canvas;
import android.text.StaticLayout;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class ECTagLiveOptTextWidget extends ViewGroup {
    public final C0OPE a;
    public List<C623150OPm> b;

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
    }

    public final C0OPE getTextLayoutBuilder() {
        return this.a;
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (!isLayoutRequested()) {
            super.requestLayout();
        }
        invalidate();
    }

    public final void setMaxLines(int i) {
        C0OPE c0ope = this.a;
        if (c0ope.LJ != i) {
            c0ope.LJIIL = true;
            c0ope.LJ = i;
        }
    }

    public final void setText(CharSequence charSequence) {
        C0OPE c0ope = this.a;
        if (!Intrinsics.areEqual(c0ope.LIZLLL, charSequence)) {
            c0ope.LJIIL = true;
            c0ope.LIZLLL = charSequence;
        }
        requestLayout();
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
                CatcherTrace.reportThrowable(e, "c.b.a.li.liv.v.ect4.ECTagLiveOptTextWidget", "com_bytedance_android_livesdk_livecommerce_view_ectag_ECTagLiveOptTextWidget_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        canvas.save();
        canvas.clipRect(getPaddingLeft(), getPaddingTop(), getWidth() - getPaddingRight(), getHeight() - getPaddingBottom());
        canvas.translate(getPaddingLeft(), getPaddingTop());
        StaticLayout staticLayoutLIZ = this.a.LIZ();
        if (staticLayoutLIZ != null) {
            staticLayoutLIZ.draw(canvas);
        }
        canvas.restore();
    }

    public final void setViewWrappers(List<C623150OPm> viewWrappers) {
        View viewLIZ;
        Intrinsics.checkNotNullParameter(viewWrappers, "viewWrappers");
        if (getChildCount() > 0) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this);
        }
        this.b = viewWrappers;
        ArrayList arrayList = new ArrayList();
        for (C623150OPm c623150OPm : viewWrappers) {
            if (c623150OPm != null && (viewLIZ = c623150OPm.LIZ()) != null) {
                arrayList.add(viewLIZ);
            }
        }
        C0OPE c0ope = this.a;
        c0ope.getClass();
        if (!Intrinsics.areEqual(c0ope.LJFF, arrayList)) {
            c0ope.LJIIL = true;
            c0ope.LJFF = arrayList;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            View view = (View) it.next();
            if (view != null) {
                addView(view);
            }
        }
        requestLayout();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ECTagLiveOptTextWidget(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = new C0OPE(context);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        int width;
        int width2;
        int mode = View.MeasureSpec.getMode(i);
        int size = View.MeasureSpec.getSize(i);
        int mode2 = View.MeasureSpec.getMode(i2);
        int size2 = View.MeasureSpec.getSize(i2);
        C0OPE c0ope = this.a;
        int paddingLeft = (size - getPaddingLeft()) - getPaddingRight();
        if (c0ope.LJI != paddingLeft) {
            c0ope.LJIIL = true;
            c0ope.LJI = paddingLeft;
        }
        int height = 0;
        if (mode != Integer.MIN_VALUE) {
            if (mode != 1073741824) {
                StaticLayout staticLayoutLIZ = this.a.LIZ();
                if (staticLayoutLIZ != null) {
                    width2 = staticLayoutLIZ.getWidth();
                } else {
                    width2 = 0;
                }
                size = width2 + getPaddingLeft() + getPaddingRight();
            }
        } else {
            StaticLayout staticLayoutLIZ2 = this.a.LIZ();
            if (staticLayoutLIZ2 != null) {
                width = staticLayoutLIZ2.getWidth();
            } else {
                width = 0;
            }
            size = Math.min(width + getPaddingLeft() + getPaddingRight(), size);
        }
        StaticLayout staticLayoutLIZ3 = this.a.LIZ();
        if (staticLayoutLIZ3 != null) {
            height = staticLayoutLIZ3.getHeight();
        }
        if (mode2 != Integer.MIN_VALUE) {
            if (mode2 != 1073741824) {
                size2 = getPaddingBottom() + height + getPaddingTop();
            }
        } else {
            size2 = Math.min(height + getPaddingTop() + getPaddingBottom(), size2);
        }
        setMeasuredDimension(size, size2);
    }
}
