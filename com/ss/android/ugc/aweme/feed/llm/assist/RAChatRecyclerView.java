package com.ss.android.ugc.aweme.feed.llm.assist;

import X.C0XNL;
import X.C1225470ht0;
import X.C1919850zwy;
import X.C1ETB;
import X.C1ETT;
import Y.ASListenerS35S0100000_49;
import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes46.dex */
public final class RAChatRecyclerView extends RecyclerView implements C1ETT {
    public final RAChatRecyclerAdapter a;
    public int b;
    public final C1ETB c;

    public final RAChatRecyclerAdapter getRaChatRecyclerAdapter() {
        return this.a;
    }

    public final C1ETB getScrollToEndController() {
        return this.c;
    }

    @Override // X.C1ETT
    public final void LIZ(boolean z) {
        if (z) {
            C1225470ht0.LIZ("RAChatRecyclerView", "onKeyBord showing,construct ScrollToEndRunnable and wait for onLayoutComplete");
            this.c.LIZIZ = new C1919850zwy(true, true, 4);
            requestLayout();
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.llm.ass36.RAChatRecyclerView", "com_ss_android_ugc_aweme_feed_llm_assist_RAChatRecyclerView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RAChatRecyclerView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.c = new C1ETB(this);
        RecyclerView.LayoutManager layoutManager = new LinearLayoutManager(context) { // from class: com.ss.android.ugc.aweme.feed.llm.assist.RAChatRecyclerView.1
            @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
            public final void onLayoutCompleted(RecyclerView.State state) {
                Intrinsics.checkNotNullParameter(state, "state");
                super.onLayoutCompleted(state);
                final C1ETB scrollToEndController = this.getScrollToEndController();
                scrollToEndController.getClass();
                C1919850zwy c1919850zwy = scrollToEndController.LIZIZ;
                if (c1919850zwy != null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("onLayoutComplete scrollToEndToken=");
                    sb.append(c1919850zwy);
                    sb.append(',');
                    sb.append(state);
                    sb.append(",scrollState=");
                    sb.append(scrollToEndController.LIZ.getScrollState());
                    C1225470ht0.LIZ("ScrollToEndController", StringBuilderCache.release(sb));
                    if (c1919850zwy.LIZ) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("consumePendingLayoutWithScrollToEnd,currentScrollState=");
                        sb2.append(scrollToEndController.LIZ.getScrollState());
                        sb2.append(' ');
                        C1225470ht0.LIZ("ScrollToEndController", StringBuilderCache.release(sb2));
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("consumePendingLayoutWithScrollToEnd,isScrollToEnd()=");
                        sb3.append(!scrollToEndController.LIZ.canScrollVertically(1));
                        sb3.append(' ');
                        C1225470ht0.LIZ("ScrollToEndController", StringBuilderCache.release(sb3));
                        Runnable runnable = new Runnable() { // from class: X.1ETA
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                StringBuilder sb4 = StringBuilderCache.get();
                                sb4.append("execute scroll to end,isScrollToEnd=");
                                sb4.append(!scrollToEndController.LIZ.canScrollVertically(1));
                                sb4.append(",targetPosition=");
                                sb4.append(scrollToEndController.LIZ());
                                C1225470ht0.LIZ("ScrollToEndRunnable", StringBuilderCache.release(sb4));
                                if (!(!scrollToEndController.LIZ.canScrollVertically(1)) && scrollToEndController.LIZ() != -1) {
                                    C1ETB c1etb = scrollToEndController;
                                    c1etb.LIZ.smoothScrollToPosition(c1etb.LIZ());
                                }
                            }
                        };
                        if (!(!scrollToEndController.LIZ.canScrollVertically(1))) {
                            if (scrollToEndController.LIZ.getScrollState() == 0) {
                                scrollToEndController.LIZJ.post(runnable);
                            } else if (scrollToEndController.LIZ.getScrollState() == 2) {
                                scrollToEndController.LIZJ.postDelayed(runnable, 40L);
                            }
                        }
                        c1919850zwy.LIZ = false;
                    }
                    if (c1919850zwy.LIZIZ) {
                        scrollToEndController.LIZIZ = null;
                    }
                }
            }
        };
        setItemAnimator(null);
        setLayoutManager(layoutManager);
        RAChatRecyclerAdapter rAChatRecyclerAdapter = new RAChatRecyclerAdapter();
        this.a = rAChatRecyclerAdapter;
        setAdapter(rAChatRecyclerAdapter);
        addItemDecoration(new RecyclerView.ItemDecoration() { // from class: X.05Rk
            @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
            public final void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.State state) {
                Intrinsics.checkNotNullParameter(outRect, "outRect");
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(parent, "parent");
                Intrinsics.checkNotNullParameter(state, "state");
                if (parent.getChildAdapterPosition(view) == 0) {
                    outRect.top = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 8, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                } else {
                    outRect.top = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 0, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                }
                outRect.bottom = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 8, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            }
        });
        addOnScrollListener(new ASListenerS35S0100000_49(this, 8));
    }
}
