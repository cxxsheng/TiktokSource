package com.ss.android.ugc.aweme.search.common.list.inner;

import X.C0O4E;
import X.C0XNL;
import X.C0Z67;
import X.C1183010gmW;
import X.C590250Myi;
import X.InterfaceC2295461EmL;
import android.content.Context;
import android.graphics.Canvas;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.view.MotionEvent;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class ECSearchRecyclerView extends RecyclerView implements C0Z67, InterfaceC2295461EmL {
    public final Map<Long, C1183010gmW> a;
    public C590250Myi b;

    @Override // X.InterfaceC2295461EmL
    public final void LJIIIZ(long j) {
        Iterator it = ((LinkedHashMap) this.a).values().iterator();
        while (it.hasNext()) {
            ((C1183010gmW) it.next()).LJIILL += j;
        }
    }

    @Override // X.C0Z67
    public final void LJIILLIIL(long j) {
        C1183010gmW c1183010gmW = new C1183010gmW();
        this.a.put(Long.valueOf(j), c1183010gmW);
        Object layoutManager = getLayoutManager();
        if (layoutManager instanceof C0O4E) {
            ((C0O4E) layoutManager).LJIIJJI(c1183010gmW);
        }
    }

    @Override // X.C0Z67
    public final C1183010gmW LJI(long j) {
        C1183010gmW c1183010gmW = (C1183010gmW) ((LinkedHashMap) this.a).get(Long.valueOf(j));
        if (c1183010gmW != null) {
            this.a.remove(Long.valueOf(j));
            Object layoutManager = getLayoutManager();
            if (layoutManager instanceof C0O4E) {
                ((C0O4E) layoutManager).LJIIJJI(null);
            }
        }
        return c1183010gmW;
    }

    @Override // X.InterfaceC2295461EmL
    public final void LJII(long j) {
        for (C1183010gmW c1183010gmW : ((LinkedHashMap) this.a).values()) {
            c1183010gmW.LJIILLIIL += j;
            if (j > c1183010gmW.LJIIZILJ) {
                c1183010gmW.LJIIZILJ = j;
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void draw(Canvas c) {
        Intrinsics.checkNotNullParameter(c, "c");
        long jCurrentTimeMillis = System.currentTimeMillis();
        super.draw(c);
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        for (C1183010gmW c1183010gmW : ((LinkedHashMap) this.a).values()) {
            c1183010gmW.LJIIIZ = jCurrentTimeMillis2;
            c1183010gmW.LJIIIIZZ += jCurrentTimeMillis2 - jCurrentTimeMillis;
        }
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.com.lis.inn1.ECSearchRecyclerView", "com_ss_android_ugc_aweme_search_common_list_inner_ECSearchRecyclerView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ECSearchRecyclerView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = new LinkedHashMap();
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public final boolean fling(int i, int i2) {
        Integer numLJFF;
        Float fLIZLLL;
        Integer numLIZ;
        Float fLIZIZ;
        Integer numLIZJ;
        C590250Myi c590250Myi = this.b;
        if (c590250Myi == null) {
            return super.fling(i, i2);
        }
        if (i2 < 0 && (numLIZJ = c590250Myi.LIZJ()) != null && numLIZJ.intValue() == 1) {
            return super.fling(i, i2);
        }
        C590250Myi c590250Myi2 = this.b;
        float fFloatValue = 1.0f;
        if (c590250Myi2 != null && (numLIZ = c590250Myi2.LIZ()) != null && i2 < numLIZ.intValue()) {
            float f = i2;
            C590250Myi c590250Myi3 = this.b;
            if (c590250Myi3 != null && (fLIZIZ = c590250Myi3.LIZIZ()) != null) {
                fFloatValue = fLIZIZ.floatValue();
            }
            return super.fling(i, Math.max(i2, (int) (f * fFloatValue)));
        }
        C590250Myi c590250Myi4 = this.b;
        Integer numLJ = null;
        if (c590250Myi4 != null) {
            numLJFF = c590250Myi4.LJFF();
        } else {
            numLJFF = null;
        }
        C590250Myi c590250Myi5 = this.b;
        if (c590250Myi5 != null) {
            numLJ = c590250Myi5.LJ();
        }
        if (numLJFF != null && numLJ != null) {
            int iIntValue = numLJ.intValue();
            if (i2 > numLJFF.intValue()) {
                if (iIntValue <= 0) {
                    iIntValue = getMaxFlingVelocity();
                }
                float f2 = i2;
                C590250Myi c590250Myi6 = this.b;
                if (c590250Myi6 != null && (fLIZLLL = c590250Myi6.LIZLLL()) != null) {
                    fFloatValue = fLIZLLL.floatValue();
                }
                return super.fling(i, Math.max(-iIntValue, Math.min((int) (f2 * fFloatValue), iIntValue)));
            }
        }
        return super.fling(i, i2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        long jUptimeMillis = SystemClock.uptimeMillis();
        super.onLayout(z, i, i2, i3, i4);
        long jUptimeMillis2 = SystemClock.uptimeMillis() - jUptimeMillis;
        Iterator it = ((LinkedHashMap) this.a).values().iterator();
        while (it.hasNext()) {
            ((C1183010gmW) it.next()).LJIIJJI += jUptimeMillis2;
        }
    }
}
