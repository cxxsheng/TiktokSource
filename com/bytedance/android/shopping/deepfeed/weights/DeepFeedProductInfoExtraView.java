package com.bytedance.android.shopping.deepfeed.weights;

import X.C0XNL;
import X.C1107504Es;
import X.C1107604Et;
import X.C357840Dtj;
import X.C596260NKb;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.ViewCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.shopping.deepfeed.weights.common.ProductTextView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class DeepFeedProductInfoExtraView extends ConstraintLayout {
    public final C1107604Et a;
    public final ProductTextView b;
    public final C1107504Es c;
    public final C596260NKb d;
    public final C596260NKb e;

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
                CatcherTrace.reportThrowable(e, "c.b.a.sh.deepfeed.wei.DeepFeedProductInfoExtraView", "com_bytedance_android_shopping_deepfeed_weights_DeepFeedProductInfoExtraView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public DeepFeedProductInfoExtraView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0068 A[PHI: r1
      0x0068: PHI (r1v4 int) = (r1v3 int), (r1v9 int) binds: [B:28:0x0061, B:16:0x0042] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onMeasure(int r10, int r11) throws android.content.res.Resources.NotFoundException, java.lang.NumberFormatException {
        /*
            r9 = this;
            super.onMeasure(r10, r11)
            int r7 = android.view.View.MeasureSpec.getSize(r10)
            java.util.List r0 = com.bytedance.commerce.base.view.ViewKt.getChildren(r9)
            java.util.Iterator r8 = r0.iterator()
            r6 = 0
            r2 = 0
            r1 = 0
            r5 = 0
        L13:
            boolean r0 = r8.hasNext()
            if (r0 == 0) goto L6c
            java.lang.Object r4 = r8.next()
            int r3 = r1 + 1
            if (r1 >= 0) goto L24
            kotlin.collections.CollectionsKt.throwIndexOverflow()
        L24:
            android.view.View r4 = (android.view.View) r4
            int r0 = android.view.View.MeasureSpec.makeMeasureSpec(r7, r6)
            r4.measure(r0, r11)
            android.view.ViewGroup$LayoutParams r2 = r4.getLayoutParams()
            boolean r0 = r2 instanceof android.view.ViewGroup.MarginLayoutParams
            if (r0 == 0) goto L6a
            android.view.ViewGroup$MarginLayoutParams r2 = (android.view.ViewGroup.MarginLayoutParams) r2
        L37:
            if (r1 != 0) goto L58
            int r1 = r4.getMeasuredWidth()
            if (r2 == 0) goto L56
            int r0 = r2.leftMargin
        L41:
            int r1 = r1 + r0
            if (r2 == 0) goto L68
            int r0 = r2.rightMargin
        L46:
            int r1 = r1 + r0
            int r5 = r5 + r1
            if (r5 <= r7) goto L53
            r0 = 8
            r4.setVisibility(r0)
            r9.requestLayout()
            return
        L53:
            r2 = r5
            r1 = r3
            goto L13
        L56:
            r0 = 0
            goto L41
        L58:
            int r1 = r4.getMeasuredWidth()
            if (r2 == 0) goto L66
            int r0 = r2.leftMargin
        L60:
            int r1 = r1 + r0
            if (r2 == 0) goto L68
            int r0 = r2.rightMargin
            goto L46
        L66:
            r0 = 0
            goto L60
        L68:
            r0 = 0
            goto L46
        L6a:
            r2 = 0
            goto L37
        L6c:
            int r0 = r9.getMeasuredHeight()
            r9.setMeasuredDimension(r2, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.shopping.deepfeed.weights.DeepFeedProductInfoExtraView.onMeasure(int, int):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DeepFeedProductInfoExtraView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        C1107604Et c1107604Et = new C1107604Et(context);
        c1107604Et.setId(ViewCompat.generateViewId());
        SceneContextHookUtil.setViewInvokePoint(c1107604Et, "com.bytedance.android.shopping.deepfeed.weights.DeepFeedProductInfoExtraView.<init>()");
        c1107604Et.setGravity(80);
        this.a = c1107604Et;
        ProductTextView productTextView = new ProductTextView(context, null, 6, 0);
        productTextView.setId(ViewCompat.generateViewId());
        SceneContextHookUtil.setViewInvokePoint(productTextView, "com.bytedance.android.shopping.deepfeed.weights.DeepFeedProductInfoExtraView.<init>()");
        productTextView.setIncludeFontPadding(false);
        productTextView.setMaxLines(1);
        productTextView.setTextSize(1, 12.0f);
        productTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FFFF3344"));
        this.b = productTextView;
        C1107504Es c1107504Es = new C1107504Es(context);
        this.c = c1107504Es;
        C596260NKb c596260NKb = new C596260NKb(context);
        c596260NKb.setId(ViewCompat.generateViewId());
        SceneContextHookUtil.setViewInvokePoint(c596260NKb, "com.bytedance.android.shopping.deepfeed.weights.DeepFeedProductInfoExtraView.<init>()");
        c596260NKb.setGravity(17);
        this.d = c596260NKb;
        C596260NKb c596260NKb2 = new C596260NKb(context);
        c596260NKb2.setId(ViewCompat.generateViewId());
        SceneContextHookUtil.setViewInvokePoint(c596260NKb2, "com.bytedance.android.shopping.deepfeed.weights.DeepFeedProductInfoExtraView.<init>()");
        c596260NKb2.setGravity(17);
        this.e = c596260NKb2;
        ConstraintLayout.LayoutParams layoutParams = new ConstraintLayout.LayoutParams(-2, -2);
        layoutParams.leftToLeft = 0;
        layoutParams.bottomToBottom = 0;
        layoutParams.rightToLeft = productTextView.getId();
        addView(c1107604Et, layoutParams);
        ConstraintLayout.LayoutParams layoutParams2 = new ConstraintLayout.LayoutParams(-2, C357840Dtj.LIZIZ(16));
        layoutParams2.bottomToBottom = 0;
        layoutParams2.leftToRight = productTextView.getId();
        ((ViewGroup.MarginLayoutParams) layoutParams2).leftMargin = C357840Dtj.LIZIZ(4);
        addView(c1107504Es, layoutParams2);
        ConstraintLayout.LayoutParams layoutParams3 = new ConstraintLayout.LayoutParams(-2, C357840Dtj.LIZIZ(16));
        layoutParams3.bottomToBottom = 0;
        layoutParams3.rightToLeft = c596260NKb.getId();
        ((ViewGroup.MarginLayoutParams) layoutParams3).rightMargin = C357840Dtj.LIZIZ(8);
        ((ViewGroup.MarginLayoutParams) layoutParams3).leftMargin = C357840Dtj.LIZIZ(12);
        addView(c596260NKb2, layoutParams3);
        ConstraintLayout.LayoutParams layoutParams4 = new ConstraintLayout.LayoutParams(-2, C357840Dtj.LIZIZ(16));
        layoutParams4.bottomToBottom = 0;
        layoutParams4.rightToRight = 0;
        addView(c596260NKb, layoutParams4);
        ConstraintLayout.LayoutParams layoutParams5 = new ConstraintLayout.LayoutParams(-2, C357840Dtj.LIZIZ(16));
        layoutParams5.bottomToBottom = 0;
        layoutParams5.leftToRight = c1107604Et.getId();
        layoutParams5.rightToLeft = c1107504Es.getId();
        ((ViewGroup.MarginLayoutParams) layoutParams5).leftMargin = C357840Dtj.LIZIZ(2);
        ((ViewGroup.MarginLayoutParams) layoutParams5).bottomMargin = C357840Dtj.LIZIZ(Double.valueOf(0.5d));
        addView(productTextView, layoutParams5);
    }
}
