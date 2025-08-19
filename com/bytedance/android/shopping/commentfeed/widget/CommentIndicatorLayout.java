package com.bytedance.android.shopping.commentfeed.widget;

import X.C08KR;
import X.C08KS;
import X.C08KU;
import X.C0XNL;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.LinearLayout;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class CommentIndicatorLayout extends LinearLayout implements C08KU, C08KR {
    public final List<C08KS> a;
    public int b;
    public int c;

    @Override // X.C08KU
    public final void onItemSelected(int i) {
        Iterator it = ((ArrayList) this.a).iterator();
        int i2 = 0;
        while (it.hasNext()) {
            Object next = it.next();
            int i3 = i2 + 1;
            if (i2 < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            C08KS c08ks = (C08KS) next;
            if (i2 == i) {
                int i4 = this.c;
                if (i4 > 0 && i < i4) {
                    c08ks.setIndicatorSelected(false);
                } else {
                    c08ks.setIndicatorSelected(true);
                }
            } else if (i2 < i) {
                c08ks.setIndicatorSelected(true);
            } else {
                c08ks.setIndicatorSelected(false);
            }
            i2 = i3;
        }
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
                CatcherTrace.reportThrowable(e, "c.b.a.sh.com49.w.CommentIndicatorLayout", "com_bytedance_android_shopping_commentfeed_widget_CommentIndicatorLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CommentIndicatorLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = new ArrayList();
        setOrientation(0);
    }

    @Override // X.C08KR
    public final void LIZ(float f, int i) {
        if (i < ((ArrayList) this.a).size() && i >= 0) {
            ((C08KS) ((ArrayList) this.a).get(i)).a.setProgress((int) (f * 100));
        }
    }
}
