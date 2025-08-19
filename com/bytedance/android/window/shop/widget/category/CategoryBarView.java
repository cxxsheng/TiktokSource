package com.bytedance.android.window.shop.widget.category;

import X.C0XNL;
import X.C611000Nr5;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.LinearLayout;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class CategoryBarView extends LinearLayout {
    public final List<Function4<C611000Nr5, Integer, Integer, Integer, Unit>> a;
    public int b;
    public int c;

    public final int getCurrentIndex() {
        return this.b;
    }

    public final int getIndex() {
        return this.c;
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x009a A[PHI: r0
      0x009a: PHI (r0v15 java.lang.Object) = (r0v8 java.lang.Object), (r0v17 java.lang.Object) binds: [B:51:0x00cb, B:38:0x0098] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // android.widget.LinearLayout, android.view.ViewGroup
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.widget.LinearLayout.LayoutParams generateDefaultLayoutParams() {
        /*
            Method dump skipped, instructions count: 304
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.window.shop.widget.category.CategoryBarView.generateDefaultLayoutParams():android.widget.LinearLayout$LayoutParams");
    }

    public final void setCurrentIndex(int i) {
        this.b = i;
    }

    public final void setIndex(int i) {
        this.c = i;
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
                CatcherTrace.reportThrowable(e, "c.b.a.wi.sho1.w.cat.CategoryBarView", "com_bytedance_android_window_shop_widget_category_CategoryBarView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CategoryBarView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        setOrientation(0);
        setGravity(17);
        this.a = new ArrayList();
    }
}
