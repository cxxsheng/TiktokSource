package com.ss.android.ugc.aweme.poi.photopage.view;

import X.C0XNL;
import X.C1351405An;
import Y.ASListenerS0S0100000_2;
import android.content.Context;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.LinearSmoothScroller;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.commerce.base.drawable.DrawableDslKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS891S0100000_7;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes23.dex */
public final class PoiAlbumHorizontalTag extends FrameLayout {
    public final RecyclerView a;
    public final C1351405An b;
    public Function1<? super Integer, Unit> c;

    public final void LIZ() {
        Integer numValueOf;
        int iIntValue;
        int iIntValue2;
        LinearLayoutManager linearLayoutManager;
        LinearLayoutManager linearLayoutManager2;
        RecyclerView.LayoutManager layoutManager = this.a.getLayoutManager();
        Integer numValueOf2 = null;
        if ((layoutManager instanceof LinearLayoutManager) && (linearLayoutManager2 = (LinearLayoutManager) layoutManager) != null) {
            numValueOf = Integer.valueOf(linearLayoutManager2.findFirstVisibleItemPosition());
        } else {
            numValueOf = null;
        }
        RecyclerView.LayoutManager layoutManager2 = this.a.getLayoutManager();
        if ((layoutManager2 instanceof LinearLayoutManager) && (linearLayoutManager = (LinearLayoutManager) layoutManager2) != null) {
            numValueOf2 = Integer.valueOf(linearLayoutManager.findLastVisibleItemPosition());
        }
        if (numValueOf == null || numValueOf2 == null || (iIntValue = numValueOf.intValue()) > (iIntValue2 = numValueOf2.intValue())) {
            return;
        }
        while (true) {
            Function1<? super Integer, Unit> function1 = this.c;
            if (function1 != null) {
                function1.invoke(Integer.valueOf(iIntValue));
            }
            if (iIntValue != iIntValue2) {
                iIntValue++;
            } else {
                return;
            }
        }
    }

    /* loaded from: classes45.dex */
    public static final class CenterLayoutManager extends LinearLayoutManager {
        public CenterLayoutManager(Context context) {
            super(context, 0, false);
        }

        @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
        public final void smoothScrollToPosition(RecyclerView recyclerView, RecyclerView.State state, int i) {
            Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
            Intrinsics.checkNotNullParameter(state, "state");
            final Context context = recyclerView.getContext();
            LinearSmoothScroller linearSmoothScroller = new LinearSmoothScroller(context) { // from class: X.08kW
                @Override // androidx.recyclerview.widget.LinearSmoothScroller
                public final int calculateDtToFit(int i2, int i3, int i4, int i5, int i6) {
                    return (i4 + ((i5 - i4) / 2)) - (i2 + ((i3 - i2) / 2));
                }
            };
            linearSmoothScroller.setTargetPosition(i);
            startSmoothScroll(linearSmoothScroller);
        }
    }

    public final void setOnItemExposed(Function1<? super Integer, Unit> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.c = callback;
    }

    public static final class PoiAlbumHorizontalTagViewHolder extends RecyclerView.ViewHolder {
        public final DmtTextView a;
        public final Drawable b;
        public final Drawable c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public PoiAlbumHorizontalTagViewHolder(View itemView) {
            DmtTextView dmtTextView;
            super(itemView);
            Intrinsics.checkNotNullParameter(itemView, "itemView");
            if (itemView instanceof DmtTextView) {
                dmtTextView = (DmtTextView) itemView;
            } else {
                dmtTextView = null;
            }
            this.a = dmtTextView;
            this.b = DrawableDslKt.shapeDrawable(new ALambdaS891S0100000_7(itemView, 531));
            this.c = DrawableDslKt.shapeDrawable(new ALambdaS891S0100000_7(itemView, 532));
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.pho28.v.PoiAlbumHorizontalTag", "com_ss_android_ugc_aweme_poi_photopage_view_PoiAlbumHorizontalTag_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setSelectedPos(int i) {
        C1351405An c1351405An;
        int i2;
        RecyclerView.Adapter adapter = this.a.getAdapter();
        if ((adapter instanceof C1351405An) && (c1351405An = (C1351405An) adapter) != null && (i2 = c1351405An.c) != i) {
            c1351405An.c = i;
            c1351405An.notifyItemChanged(i2);
            c1351405An.notifyItemChanged(c1351405An.c);
            c1351405An.a.smoothScrollToPosition(i);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PoiAlbumHorizontalTag(final Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        RecyclerView recyclerView = new RecyclerView(context);
        this.a = recyclerView;
        C1351405An c1351405An = new C1351405An(recyclerView);
        this.b = c1351405An;
        recyclerView.addItemDecoration(new RecyclerView.ItemDecoration(context) { // from class: X.05RC
            {
                Intrinsics.checkNotNullParameter(context, "context");
            }

            @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
            public final void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.State state) {
                Intrinsics.checkNotNullParameter(outRect, "outRect");
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(parent, "parent");
                Intrinsics.checkNotNullParameter(state, "state");
                int itemCount = state.getItemCount();
                if (itemCount > 0) {
                    int childLayoutPosition = parent.getChildLayoutPosition(view);
                    if (childLayoutPosition == 0) {
                        outRect.set(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 16, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), 0, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 8, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), 0);
                    } else if (childLayoutPosition == itemCount - 1) {
                        outRect.set(0, 0, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 16, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), 0);
                    } else {
                        outRect.set(0, 0, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 8, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), 0);
                    }
                }
            }
        });
        recyclerView.setAdapter(c1351405An);
        recyclerView.setLayoutManager(new CenterLayoutManager(context));
        recyclerView.addOnScrollListener(new ASListenerS0S0100000_2(this, 8));
    }
}
