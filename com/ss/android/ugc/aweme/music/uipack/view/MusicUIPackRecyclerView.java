package com.ss.android.ugc.aweme.music.uipack.view;

import X.C0XNL;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import androidx.core.view.ViewCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class MusicUIPackRecyclerView extends RecyclerView {
    public int a;
    public int b;
    public int c;
    public int d;
    public final int e;

    public final int getBORDER_WIDTH() {
        return this.e;
    }

    public final boolean LJIJJLI() {
        if (ViewCompat.getLayoutDirection(this) == 1) {
            return true;
        }
        return false;
    }

    public final void setItemMargin(int i) {
        if (i > 0) {
            i -= this.d * 2;
        }
        this.a = i;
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mu.uip.v.MusicUIPackRecyclerView", "com_ss_android_ugc_aweme_music_uipack_view_MusicUIPackRecyclerView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MusicUIPackRecyclerView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MusicUIPackRecyclerView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.e = 2;
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.__res_0x7f04019f, R.attr.__res_0x7f0401f0, R.attr.__res_0x7f0402ac, R.attr.__res_0x7f0403ab, R.attr.__res_0x7f04057c, R.attr.__res_0x7f0405cf, R.attr.__res_0x7f040615, R.attr.__res_0x7f040759, R.attr.__res_0x7f04075a, R.attr.__res_0x7f04075b, R.attr.__res_0x7f04075c, R.attr.__res_0x7f04076a, R.attr.__res_0x7f04076b, R.attr.__res_0x7f04076c, R.attr.__res_0x7f04076d, R.attr.__res_0x7f04076e, R.attr.__res_0x7f040770, R.attr.__res_0x7f040771, R.attr.__res_0x7f040772, R.attr.__res_0x7f040783, R.attr.__res_0x7f040784, R.attr.__res_0x7f040785, R.attr.__res_0x7f040787, R.attr.__res_0x7f0407c5, R.attr.__res_0x7f040865, R.attr.__res_0x7f04088e, R.attr.__res_0x7f040926, R.attr.__res_0x7f04094c, R.attr.__res_0x7f040970, R.attr.__res_0x7f040984, R.attr.__res_0x7f0409ad, R.attr.__res_0x7f0409ae, R.attr.__res_0x7f040b36, R.attr.__res_0x7f040bf7, R.attr.__res_0x7f040bfe, R.attr.__res_0x7f040c34, R.attr.__res_0x7f040c35, R.attr.__res_0x7f040d21, R.attr.__res_0x7f040d98, R.attr.__res_0x7f040d9f, R.attr.__res_0x7f040da6, R.attr.__res_0x7f040dbb, R.attr.__res_0x7f040dbc, R.attr.__res_0x7f040dc0, R.attr.__res_0x7f040dc1, R.attr.__res_0x7f040dda, R.attr.__res_0x7f040e09, R.attr.__res_0x7f040eca, R.attr.__res_0x7f040ed9, R.attr.__res_0x7f040eda});
            Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
            this.a = (int) typedArrayObtainStyledAttributes.getDimension(21, 0.0f);
            this.b = (int) typedArrayObtainStyledAttributes.getDimension(5, 0.0f);
            this.c = (int) typedArrayObtainStyledAttributes.getDimension(23, 0.0f);
            boolean z = typedArrayObtainStyledAttributes.getBoolean(22, true);
            this.d = (int) UIUtils.dip2Px(context, 2);
            typedArrayObtainStyledAttributes.recycle();
            if (z) {
                int i2 = this.a;
                if (i2 > 0) {
                    this.a = i2 - (this.d * 2);
                }
                int i3 = this.b;
                if (i3 > 0) {
                    this.b = i3 - this.d;
                }
                int i4 = this.c;
                if (i4 > 0) {
                    this.c = i4 - this.d;
                }
            }
            addItemDecoration(new RecyclerView.ItemDecoration() { // from class: X.08kY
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
                        if (this.a.LJIJJLI()) {
                            outRect.right = this.a.b;
                        } else {
                            outRect.left = this.a.b;
                        }
                    }
                    Intrinsics.checkNotNull(parent.getAdapter());
                    if (childAdapterPosition == r0.getItemCount() - 1) {
                        if (this.a.LJIJJLI()) {
                            outRect.left = this.a.c;
                            return;
                        } else {
                            outRect.right = this.a.c;
                            return;
                        }
                    }
                    if (this.a.LJIJJLI()) {
                        outRect.left = this.a.a;
                    } else {
                        outRect.right = this.a.a;
                    }
                }
            });
        }
    }
}
