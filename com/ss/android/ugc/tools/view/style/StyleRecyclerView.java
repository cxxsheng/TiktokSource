package com.ss.android.ugc.tools.view.style;

import X.C0OAR;
import X.C0X0R;
import X.C0XNL;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.GradientDrawable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.tools.utils.UIUtils;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class StyleRecyclerView extends RecyclerView {
    public int a;
    public int b;
    public int c;
    public int d;
    public boolean e;
    public C0OAR f;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public StyleRecyclerView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 4, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3, types: [X.0OAR, androidx.recyclerview.widget.RecyclerView$ItemDecoration] */
    public final void LJIJJLI() {
        C0OAR c0oar = this.f;
        if (c0oar != null) {
            removeItemDecoration(c0oar);
        }
        if (this.e) {
            int i = this.a;
            if (i > 0) {
                this.a = i - (this.d * 2);
            }
            int i2 = this.b;
            if (i2 > 0) {
                this.b = i2 - this.d;
            }
            int i3 = this.c;
            if (i3 > 0) {
                this.c = i3 - this.d;
            }
        }
        if (this.a != 0 || this.b != 0 || this.c != 0) {
            ?? r0 = new RecyclerView.ItemDecoration() { // from class: X.0OAR
                @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
                public final void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.State state) {
                    Intrinsics.checkNotNullParameter(outRect, "outRect");
                    Intrinsics.checkNotNullParameter(view, "view");
                    Intrinsics.checkNotNullParameter(parent, "parent");
                    Intrinsics.checkNotNullParameter(state, "state");
                    int childAdapterPosition = parent.getChildAdapterPosition(view);
                    if (childAdapterPosition == -1) {
                        return;
                    }
                    if (childAdapterPosition == 0) {
                        if (UIUtils.isRTL(this.a)) {
                            outRect.right = this.a.b;
                        } else {
                            outRect.left = this.a.b;
                        }
                    }
                    Intrinsics.checkNotNull(parent.getAdapter());
                    if (childAdapterPosition == r0.getItemCount() - 1) {
                        if (UIUtils.isRTL(this.a)) {
                            outRect.left = this.a.c;
                            return;
                        } else {
                            outRect.right = this.a.c;
                            return;
                        }
                    }
                    if (UIUtils.isRTL(this.a)) {
                        outRect.left = this.a.a;
                    } else {
                        outRect.right = this.a.a;
                    }
                }
            };
            addItemDecoration(r0);
            this.f = r0;
        }
    }

    public final void setItemMargin(int i) {
        this.a = i;
        LJIJJLI();
    }

    public final void setItemShowBorder(boolean z) {
        this.e = z;
        LJIJJLI();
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.t.v.sty.StyleRecyclerView", "com_ss_android_ugc_tools_view_style_StyleRecyclerView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StyleRecyclerView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.d = (int) UIUtils.dip2Px(context, 2.0f);
        this.e = true;
        GradientDrawable gradientDrawableLIZIZ = C0X0R.LIZIZ(context, attributeSet, false);
        if (gradientDrawableLIZIZ != null) {
            setBackground(gradientDrawableLIZIZ);
        }
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.__res_0x7f040e24, R.attr.__res_0x7f040e25, R.attr.__res_0x7f040e26, R.attr.__res_0x7f040e27, R.attr.__res_0x7f040e28, R.attr.__res_0x7f040e29, R.attr.__res_0x7f040e2a, R.attr.__res_0x7f040e2b, R.attr.__res_0x7f040e2c, R.attr.__res_0x7f040e2d, R.attr.__res_0x7f040e2e, R.attr.__res_0x7f040e2f, R.attr.__res_0x7f040e30, R.attr.__res_0x7f040e31, R.attr.__res_0x7f040e32, R.attr.__res_0x7f040e33, R.attr.__res_0x7f040e34, R.attr.__res_0x7f040e35, R.attr.__res_0x7f040e36, R.attr.__res_0x7f040e37, R.attr.__res_0x7f040e38, R.attr.__res_0x7f040e39, R.attr.__res_0x7f040e3a, R.attr.__res_0x7f040e3b, R.attr.__res_0x7f040e3c, R.attr.__res_0x7f040e3d, R.attr.__res_0x7f040e3e, R.attr.__res_0x7f040e3f});
            Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
            this.a = (int) typedArrayObtainStyledAttributes.getDimension(10, 0.0f);
            this.b = (int) typedArrayObtainStyledAttributes.getDimension(6, 0.0f);
            this.c = (int) typedArrayObtainStyledAttributes.getDimension(12, 0.0f);
            this.d = (int) typedArrayObtainStyledAttributes.getDimension(15, UIUtils.dip2Px(context, 2.0f));
            this.e = typedArrayObtainStyledAttributes.getBoolean(11, true);
            typedArrayObtainStyledAttributes.recycle();
        }
        LJIJJLI();
    }

    public /* synthetic */ StyleRecyclerView(Context context, AttributeSet attributeSet, int i, int i2) {
        this(context, (i & 2) != 0 ? null : attributeSet, 0);
    }
}
