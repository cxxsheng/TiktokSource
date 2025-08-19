package com.bytedance.android.livesdk.livecommerce.promotionlist.base;

import X.C0XNL;
import X.C1AJ2;
import X.C1AJW;
import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.paging.PagedList;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class LivePromotionListFooterView extends ConstraintLayout {
    public RecyclerView a;

    public final RecyclerView getRecyclerView() {
        return this.a;
    }

    public final void setRecyclerView(RecyclerView recyclerView) {
        this.a = recyclerView;
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.a.li.liv.pro23.ba.LivePromotionListFooterView", "com_bytedance_android_livesdk_livecommerce_promotionlist_base_LivePromotionListFooterView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LivePromotionListFooterView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View
    public final void onMeasure(int i, int i2) throws Resources.NotFoundException, NumberFormatException {
        RecyclerView.Adapter adapter;
        RecyclerView.ViewHolder viewHolderFindViewHolderForLayoutPosition;
        View view;
        int height;
        PagedList pagedListLLLLIL;
        Integer numValueOf;
        C1AJ2 c1aj2;
        super.onMeasure(i, i2);
        RecyclerView recyclerView = this.a;
        if (recyclerView == null || (adapter = recyclerView.getAdapter()) == null) {
            return;
        }
        int size = View.MeasureSpec.getSize(getMeasuredHeight());
        if (recyclerView.getHeight() > 0 && adapter.getItemCount() >= 2) {
            Integer numValueOf2 = null;
            if (1 != 0 && (viewHolderFindViewHolderForLayoutPosition = recyclerView.findViewHolderForLayoutPosition(adapter.getItemCount() - 2)) != null && (view = viewHolderFindViewHolderForLayoutPosition.itemView) != null && size < (height = recyclerView.getHeight() - Math.max(view.getBottom(), getTop()))) {
                if ((adapter instanceof C1AJ2) && (c1aj2 = (C1AJ2) adapter) != null) {
                    pagedListLLLLIL = c1aj2.LLLLIL();
                } else {
                    pagedListLLLLIL = null;
                }
                int itemCount = adapter.getItemCount() - 2;
                if (pagedListLLLLIL != null) {
                    numValueOf = Integer.valueOf(pagedListLLLLIL.e.d);
                    C1AJW c1ajw = pagedListLLLLIL.d;
                    if (c1ajw != null) {
                        numValueOf2 = Integer.valueOf(c1ajw.LIZ);
                    }
                } else {
                    numValueOf = null;
                }
                int size2 = View.MeasureSpec.getSize(view.getMeasuredHeight());
                if (pagedListLLLLIL != null && numValueOf != null && numValueOf2 != null && itemCount + numValueOf.intValue() >= numValueOf2.intValue() && size2 * numValueOf2.intValue() >= recyclerView.getHeight()) {
                    return;
                }
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(height, 1073741824));
            }
        }
    }
}
