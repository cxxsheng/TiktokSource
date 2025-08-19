package com.bytedance.android.shopping.store.tabkit.view;

import X.C0XNL;
import X.C357840Dtj;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatTextView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class RedDotView extends AppCompatTextView {
    public final AttributeSet a;

    public final AttributeSet getAttrs() {
        return this.a;
    }

    @Override // androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.a.sh.sto.tab1.v.RedDotView", "com_bytedance_android_shopping_store_tabkit_view_RedDotView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setTextStyle(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        setText(text);
        setTextSize(1, 9.0f);
        setBackgroundResource(R.drawable.__res_0x7f081b21);
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        layoutParams.height = C357840Dtj.LIZIZ(14);
        layoutParams.width = -2;
        setPadding(C357840Dtj.LIZIZ(4), 0, C357840Dtj.LIZIZ(4), 0);
    }

    public final void setNumberStyle(int i) {
        String strValueOf;
        if (i <= 0) {
            return;
        }
        setBackgroundResource(R.drawable.__res_0x7f081b21);
        boolean z = true;
        setTextSize(1, 10.0f);
        setPadding(0, 0, 0, 0);
        if (i >= 10) {
            z = false;
        }
        if (z) {
            ViewGroup.LayoutParams layoutParams = getLayoutParams();
            layoutParams.height = C357840Dtj.LIZIZ(14);
            layoutParams.width = C357840Dtj.LIZIZ(14);
            strValueOf = String.valueOf(i);
        } else {
            ViewGroup.LayoutParams layoutParams2 = getLayoutParams();
            layoutParams2.height = C357840Dtj.LIZIZ(14);
            layoutParams2.width = -2;
            setPadding(C357840Dtj.LIZIZ(4), 0, C357840Dtj.LIZIZ(4), 0);
            if (i > 99) {
                strValueOf = "99+";
            } else {
                strValueOf = String.valueOf(i);
            }
        }
        setText(strValueOf);
        requestLayout();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public RedDotView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RedDotView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = attributeSet;
        setIncludeFontPadding(false);
        setTextColor(-1);
        setGravity(17);
    }
}
