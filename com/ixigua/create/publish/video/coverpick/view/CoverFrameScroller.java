package com.ixigua.create.publish.video.coverpick.view;

import X.C0XNL;
import X.C548610LWu;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.utility.UIUtils;
import com.ixigua.create.publish.video.coverpick.other.EditScroller;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class CoverFrameScroller extends EditScroller {
    @Override // com.ixigua.create.publish.video.coverpick.other.EditScroller
    public final void LIZ(View child) {
        Intrinsics.checkNotNullParameter(child, "child");
    }

    @Override // com.ixigua.create.publish.video.coverpick.other.EditScroller, android.view.View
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

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CoverFrameScroller(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        int screenWidth = UIUtils.getScreenWidth(context) / 2;
        setPadding(screenWidth, getPaddingTop(), screenWidth, getPaddingBottom());
        setClipToPadding(false);
        setClipChildren(false);
        setTimelineScale(C548610LWu.LIZ());
    }
}
