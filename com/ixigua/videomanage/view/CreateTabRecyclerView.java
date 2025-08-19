package com.ixigua.videomanage.view;

import X.AbstractC851640XMh;
import X.C0XNL;
import X.C1345780l13;
import X.C1786906sS;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import com.bytedance.android.replay.ReplayContext;
import com.ixigua.commonui.view.recyclerview.ExtendLinearLayoutManager;
import defpackage.v2;

/* loaded from: classes14.dex */
public class CreateTabRecyclerView extends AbstractC851640XMh {
    @Override // X.AbstractC1902630zVC
    public final void LJJI() {
    }

    @Override // X.AbstractC1902630zVC
    public final ExtendLinearLayoutManager LJJ() {
        ExtendLinearLayoutManager extendLinearLayoutManager = new ExtendLinearLayoutManager(C1345780l13.LIZ().getApplication());
        extendLinearLayoutManager.f = true;
        extendLinearLayoutManager.b = true;
        return extendLinearLayoutManager;
    }

    @Override // X.AbstractC1902630zVC
    public final C1786906sS LJIJJLI(Context context) {
        return new C1786906sS(context);
    }

    @Override // X.AbstractC851640XMh, X.AbstractC1902630zVC, com.ixigua.commonui.view.recyclerview.ExtendRecyclerView, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                }
            } catch (Exception unused) {
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public CreateTabRecyclerView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }
}
