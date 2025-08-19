package com.ss.android.ugc.aweme.interaction.comment.mutual.widget;

import X.C0XNL;
import X.C23522093l;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes45.dex */
public final class FoldableLayout extends FrameLayout {
    public final GridLayoutManager a;
    public final C23522093l b;
    public final FoldableAdapterWrapper c;

    public final void setHasMore(boolean z) {
        this.c.d = z;
    }

    public final void setSpanCount(int i) {
        this.a.setSpanCount(i);
    }

    public final void setAdapter(RecyclerView.Adapter<RecyclerView.ViewHolder> adapter) {
        Intrinsics.checkNotNullParameter(adapter, "adapter");
        FoldableAdapterWrapper foldableAdapterWrapper = this.c;
        foldableAdapterWrapper.getClass();
        foldableAdapterWrapper.b = adapter;
        this.c.notifyDataSetChanged();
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.int1.com4.mutual.w.FoldableLayout", "com_ss_android_ugc_aweme_interaction_comment_mutual_widget_FoldableLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LIZ(Integer num, Integer num2) {
        if (num != null) {
            int iIntValue = num.intValue();
            this.b.a = RangesKt___RangesKt.coerceAtLeast(0, iIntValue);
        }
        if (num2 != null) {
            int iIntValue2 = num2.intValue();
            this.b.b = RangesKt___RangesKt.coerceAtLeast(0, iIntValue2);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FoldableLayout(Context ctx, AttributeSet attrs) {
        super(ctx, attrs, 0);
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(attrs, "attrs");
        GridLayoutManager gridLayoutManager = new GridLayoutManager(ctx, 7);
        this.a = gridLayoutManager;
        C23522093l c23522093l = new C23522093l();
        this.b = c23522093l;
        FoldableAdapterWrapper foldableAdapterWrapper = new FoldableAdapterWrapper();
        this.c = foldableAdapterWrapper;
        RecyclerView recyclerView = new RecyclerView(ctx);
        recyclerView.addItemDecoration(c23522093l);
        recyclerView.setLayoutManager(gridLayoutManager);
        recyclerView.setAdapter(foldableAdapterWrapper);
        addView(recyclerView);
    }
}
