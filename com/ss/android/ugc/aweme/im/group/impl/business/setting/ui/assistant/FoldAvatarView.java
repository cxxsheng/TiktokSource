package com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.assistant;

import X.C0XNL;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.Region;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.exview.ImAvatarImageView;
import defpackage.v2;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes12.dex */
public final class FoldAvatarView extends FrameLayout {
    public final List<ImAvatarImageView> a;
    public int b;
    public int c;
    public final Path d;

    public final void setBorderWidth(float f) {
        this.c = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        invalidate();
    }

    public final void setOverlap(float f) {
        this.b = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.gr.im.bu.set.ui.ass1.FoldAvatarView", "com_ss_android_ugc_aweme_im_group_impl_business_setting_ui_assistant_FoldAvatarView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        ImAvatarImageView imAvatarImageView;
        int i;
        ImAvatarImageView imAvatarImageView2;
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        int childCount = getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            if (i2 == getChildCount() - 1) {
                drawChild(canvas, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this, i2), getDrawingTime());
            } else if (i2 >= 0 && i2 < ((ArrayList) this.a).size() && (imAvatarImageView = (ImAvatarImageView) ((ArrayList) this.a).get(i2)) != null && (i = i2 + 1) >= 0 && i < ((ArrayList) this.a).size() && (imAvatarImageView2 = (ImAvatarImageView) ((ArrayList) this.a).get(i)) != null) {
                canvas.save();
                canvas.clipPath(LIZ(imAvatarImageView, 0));
                canvas.clipPath(LIZ(imAvatarImageView2, this.c), Region.Op.DIFFERENCE);
                drawChild(canvas, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this, i2), getDrawingTime());
                canvas.restore();
            }
        }
    }

    public final Path LIZ(ImAvatarImageView imAvatarImageView, int i) {
        this.d.reset();
        this.d.addCircle(imAvatarImageView.getLeft() + (imAvatarImageView.getWidth() / 2.0f), imAvatarImageView.getTop() + (imAvatarImageView.getHeight() / 2.0f), (imAvatarImageView.getWidth() / 2.0f) + i, Path.Direction.CW);
        this.d.setFillType(Path.FillType.EVEN_ODD);
        return this.d;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FoldAvatarView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = new ArrayList();
        this.b = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 1, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        this.c = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, (float) 1.2d, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        this.d = new Path();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        if (((ArrayList) this.a).isEmpty()) {
            super.onMeasure(i, i2);
            return;
        }
        int i3 = 0;
        int iMax = 0;
        int i4 = 0;
        for (ImAvatarImageView imAvatarImageView : this.a) {
            int i5 = i4 + 1;
            if (i4 < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            ImAvatarImageView imAvatarImageView2 = imAvatarImageView;
            measureChild(imAvatarImageView2, i, i2);
            int measuredWidth = imAvatarImageView2.getMeasuredWidth();
            int measuredHeight = imAvatarImageView2.getMeasuredHeight();
            if (i4 != 0) {
                measuredWidth -= this.b;
            }
            i3 += measuredWidth;
            iMax = Math.max(iMax, measuredHeight);
            i4 = i5;
        }
        setMeasuredDimension(FrameLayout.resolveSize(i3, i), FrameLayout.resolveSize(iMax, i2));
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int measuredWidth;
        int width = getWidth();
        int i5 = 0;
        for (ImAvatarImageView imAvatarImageView : this.a) {
            int i6 = i5 + 1;
            if (i5 < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            ImAvatarImageView imAvatarImageView2 = imAvatarImageView;
            int measuredWidth2 = imAvatarImageView2.getMeasuredWidth();
            int measuredHeight = imAvatarImageView2.getMeasuredHeight();
            int height = (getHeight() - measuredHeight) / 2;
            if (i5 == 0) {
                measuredWidth = imAvatarImageView2.getMeasuredWidth();
            } else {
                measuredWidth = imAvatarImageView2.getMeasuredWidth() - this.b;
            }
            width -= measuredWidth;
            imAvatarImageView2.layout(width, height, measuredWidth2 + width, measuredHeight + height);
            i5 = i6;
        }
    }
}
