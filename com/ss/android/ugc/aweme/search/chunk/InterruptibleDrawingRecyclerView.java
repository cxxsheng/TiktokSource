package com.ss.android.ugc.aweme.search.chunk;

import X.C0O4E;
import X.C0XNL;
import X.C0Z67;
import X.C1183010gmW;
import X.InterfaceC1192860h2P;
import X.InterfaceC1193000h2d;
import android.app.Activity;
import android.content.Context;
import android.graphics.Canvas;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import com.bytedance.android.chunkstreamprediction.InterruptibleDrawingViewHelper;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.common.widget.NestedScrollingRecyclerView;
import com.ss.android.ugc.aweme.search.abtest.experiment.RenderUnlockExperiment;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.android.cachalot.core.util.CachalotALog;
import defpackage.v2;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes20.dex */
public class InterruptibleDrawingRecyclerView extends NestedScrollingRecyclerView implements InterfaceC1193000h2d, C0Z67 {
    public final InterruptibleDrawingViewHelper e;
    public boolean f;
    public final Map<Long, C1183010gmW> g;
    public InterfaceC1192860h2P h;
    public boolean i;

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        Context context = getContext();
        if (context instanceof Activity) {
            KeyEvent.Callback callbackFindViewById = ((Activity) context).findViewById(R.id.f_);
            if (callbackFindViewById instanceof InterfaceC1192860h2P) {
                this.h = (InterfaceC1192860h2P) callbackFindViewById;
            }
        }
    }

    @Override // com.bytedance.android.chunkstreamprediction.SignalFeedViewReactor
    public final void removeStateChangedListener(String str) {
        this.e.removeStateChangedListener(str);
    }

    @Override // X.C0Z67
    public final void LJIILLIIL(long j) {
        C1183010gmW c1183010gmW = new C1183010gmW();
        ((HashMap) this.g).put(Long.valueOf(j), c1183010gmW);
        Object layoutManager = getLayoutManager();
        if (layoutManager instanceof C0O4E) {
            ((C0O4E) layoutManager).LJIIJJI(c1183010gmW);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void draw(final Canvas canvas) {
        boolean z;
        InterruptibleDrawingViewHelper interruptibleDrawingViewHelper = this.e;
        Runnable runnable = new Runnable() { // from class: X.0h2Q
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                CachalotALog.LIZLLL("InterruptibleDrawingRecyclerView", "draw start");
                long jCurrentTimeMillis = System.currentTimeMillis();
                super/*androidx.recyclerview.widget.RecyclerView*/.draw(canvas);
                long jCurrentTimeMillis2 = System.currentTimeMillis();
                for (C1183010gmW c1183010gmW : ((HashMap) this.b.g).values()) {
                    if (c1183010gmW != null) {
                        c1183010gmW.LJIIIZ = jCurrentTimeMillis2;
                        c1183010gmW.LJIIIIZZ += jCurrentTimeMillis2 - jCurrentTimeMillis;
                        InterfaceC1192860h2P interfaceC1192860h2P = this.b.h;
                        if (interfaceC1192860h2P != null) {
                            c1183010gmW.LIZJ = interfaceC1192860h2P.getLayoutCost();
                        }
                    }
                }
                CachalotALog.LIZLLL("InterruptibleDrawingRecyclerView", "draw finish");
            }
        };
        if (this.f && !((Boolean) RenderUnlockExperiment.LIZJ.getValue()).booleanValue()) {
            z = true;
        } else {
            z = false;
        }
        interruptibleDrawingViewHelper.LIZLLL(runnable, z);
    }

    @Override // X.C0Z67
    public final C1183010gmW LJI(long j) {
        C1183010gmW c1183010gmW = (C1183010gmW) ((HashMap) this.g).get(Long.valueOf(j));
        if (c1183010gmW != null) {
            ((HashMap) this.g).remove(Long.valueOf(j));
            Object layoutManager = getLayoutManager();
            if (layoutManager instanceof C0O4E) {
                ((C0O4E) layoutManager).LJIIJJI(null);
            }
        }
        return c1183010gmW;
    }

    @Override // com.ss.android.ugc.aweme.common.widget.NestedScrollingRecyclerView, com.ss.android.ugc.aweme.base.widget.BaseRecyclerView, androidx.recyclerview.widget.RecyclerView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.chu.InterruptibleDrawingRecyclerView", "com_ss_android_ugc_aweme_search_chunk_InterruptibleDrawingRecyclerView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // X.InterfaceC1193000h2d
    public final void LJIIZILJ(View view, Runnable runnable) {
        this.e.LJIIZILJ(view, runnable);
    }

    public InterruptibleDrawingRecyclerView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.e = new InterruptibleDrawingViewHelper(this);
        this.f = !((Boolean) RenderUnlockExperiment.LIZIZ.getValue()).booleanValue();
        this.g = new HashMap();
        this.i = true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        long jUptimeMillis = SystemClock.uptimeMillis();
        long jCurrentTimeMillis = System.currentTimeMillis();
        super.onLayout(z, i, i2, i3, i4);
        long jUptimeMillis2 = SystemClock.uptimeMillis() - jUptimeMillis;
        for (C1183010gmW c1183010gmW : ((HashMap) this.g).values()) {
            if (c1183010gmW != null) {
                if (c1183010gmW.LJIIL == 0) {
                    c1183010gmW.LJIIL = jCurrentTimeMillis;
                }
                if (c1183010gmW.LJI == 0) {
                    long j = (((c1183010gmW.LIZLLL - c1183010gmW.LJIILJJIL) - c1183010gmW.LJFF) - c1183010gmW.LJ) - c1183010gmW.LJII;
                    if (j > 0) {
                        c1183010gmW.LJI = j;
                    }
                }
                c1183010gmW.LJIIJJI += jUptimeMillis2;
                c1183010gmW.LJIIJ += jUptimeMillis2 - c1183010gmW.LIZLLL;
            }
        }
    }
}
