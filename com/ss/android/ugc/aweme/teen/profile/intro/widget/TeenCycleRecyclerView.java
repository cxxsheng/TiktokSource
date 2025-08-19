package com.ss.android.ugc.aweme.teen.profile.intro.widget;

import X.AbstractC1308270k2Y;
import X.C0XNL;
import X.C1308250k2W;
import X.RunnableC1308220k2T;
import Y.ASListenerS18S0100000_28;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.teen.profile.intro.widget.TeenCycleRecyclerView;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes22.dex */
public final class TeenCycleRecyclerView extends RecyclerView {
    public final LinearLayoutManager a;
    public final TransmitHandler b;
    public final RunnableC1308220k2T c;
    public boolean d;
    public boolean e;
    public final ASListenerS18S0100000_28 f;
    public final C1308250k2W g;

    public final void LJIJJLI() {
        AbstractC1308270k2Y abstractC1308270k2Y;
        RecyclerView.Adapter adapter = getAdapter();
        if ((adapter instanceof AbstractC1308270k2Y) && (abstractC1308270k2Y = (AbstractC1308270k2Y) adapter) != null && abstractC1308270k2Y.a && !this.d) {
            TimonTransmit.android_view_View_postOnAnimationDelayed(this, this.c, 8L);
            this.d = true;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (this.d) {
            TimonTransmit.android_view_View_removeCallbacks(this, this.c);
            this.d = false;
        }
        RecyclerView.Adapter adapter = getAdapter();
        if (adapter != null) {
            adapter.unregisterAdapterDataObserver(this.g);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public final void scrollToPosition(int i) {
        AbstractC1308270k2Y abstractC1308270k2Y;
        int size;
        RecyclerView.Adapter adapter = getAdapter();
        if ((adapter instanceof AbstractC1308270k2Y) && (abstractC1308270k2Y = (AbstractC1308270k2Y) adapter) != null) {
            List<? extends DATA> list = abstractC1308270k2Y.b;
            if (list != 0 && (size = list.size()) > 0) {
                i = (i % size) + size;
            } else {
                i = 0;
            }
        }
        super.scrollToPosition(i);
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public void setAdapter(RecyclerView.Adapter<?> adapter) {
        RecyclerView.Adapter adapter2 = getAdapter();
        if (adapter2 != null) {
            adapter2.unregisterAdapterDataObserver(this.g);
        }
        super.setAdapter(adapter);
        if (adapter != null) {
            adapter.registerAdapterDataObserver(this.g);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        boolean z;
        if (!this.d && !super.onInterceptTouchEvent(motionEvent)) {
            z = false;
        } else {
            z = true;
        }
        Boolean boolValueOf = Boolean.valueOf(z);
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZIZ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.te.pr.int14.w.TeenCycleRecyclerView", "com_ss_android_ugc_aweme_teen_profile_intro_widget_TeenCycleRecyclerView_com_bytedance_android_replay_business_touch_TouchEventLancet_onInterceptTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setCycleScrollEnabled(boolean z) {
        AbstractC1308270k2Y abstractC1308270k2Y;
        RecyclerView.Adapter adapter = getAdapter();
        if ((adapter instanceof AbstractC1308270k2Y) && (abstractC1308270k2Y = (AbstractC1308270k2Y) adapter) != null) {
            abstractC1308270k2Y.a = z;
            abstractC1308270k2Y.notifyDataSetChanged();
            if (z) {
                this.a.scrollToPositionWithOffset(abstractC1308270k2Y.getItemCount() / 3, 0);
                addOnScrollListener(this.f);
            } else {
                this.a.scrollToPositionWithOffset(0, 0);
                removeOnScrollListener(this.f);
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.d) {
            TimonTransmit.android_view_View_removeCallbacks(this, this.c);
            this.d = false;
            this.e = true;
        }
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.te.pr.int14.w.TeenCycleRecyclerView", "com_ss_android_ugc_aweme_teen_profile_intro_widget_TeenCycleRecyclerView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v4, types: [X.0k2T] */
    /* JADX WARN: Type inference failed for: r0v6, types: [X.0k2W] */
    public TeenCycleRecyclerView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(context, 0, false);
        this.a = linearLayoutManager;
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "TeenCycleRecyclerView_<init>_autoScrollHandler");
        this.b = transmitHandler;
        this.c = new Runnable() { // from class: X.0k2T
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                TeenCycleRecyclerView teenCycleRecyclerView = this.a;
                if (teenCycleRecyclerView.d) {
                    teenCycleRecyclerView.scrollBy(1, 0);
                    TimonTransmit.android_view_View_postOnAnimationDelayed(this.a, this, 8L);
                }
            }
        };
        this.f = new ASListenerS18S0100000_28(this, 13);
        this.g = new RecyclerView.AdapterDataObserver() { // from class: X.0k2W
            @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
            public final void onChanged() {
                super.onChanged();
                final TeenCycleRecyclerView teenCycleRecyclerView = this.LIZ;
                teenCycleRecyclerView.b.post(new Runnable() { // from class: X.0k2V
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        AbstractC1308270k2Y abstractC1308270k2Y;
                        RecyclerView.Adapter adapter = teenCycleRecyclerView.getAdapter();
                        if ((adapter instanceof AbstractC1308270k2Y) && (abstractC1308270k2Y = (AbstractC1308270k2Y) adapter) != null && !abstractC1308270k2Y.a) {
                            TeenCycleRecyclerView teenCycleRecyclerView2 = teenCycleRecyclerView;
                            teenCycleRecyclerView2.setCycleScrollEnabled(teenCycleRecyclerView2.canScrollHorizontally(1));
                        }
                    }
                });
            }
        };
        setLayoutManager(linearLayoutManager);
    }
}
