package com.ss.android.ugc.aweme.emoji.store.store.search.ui;

import X.C0XNL;
import X.C1366550lYY;
import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS554S0200000_29;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class SearchHotWordView extends LinearLayout {
    public static final List<String> d = new ArrayList();
    public final Lazy a;
    public final Lazy b;
    public final Lazy c;

    public final C1366550lYY getHotWordAdapter() {
        return (C1366550lYY) this.c.getValue();
    }

    public final RecyclerView getHotWordRv() {
        Object value = this.b.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (RecyclerView) value;
    }

    @Override // android.view.View, android.view.ViewParent
    public final View getParent() {
        Object value = this.a.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (View) value;
    }

    public static final class SearchHotWordVh extends RecyclerView.ViewHolder {
        public final Lazy a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SearchHotWordVh(View itemView) {
            super(itemView);
            Intrinsics.checkNotNullParameter(itemView, "itemView");
            this.a = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(itemView, 260));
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.em.sto.sto.sea.ui.SearchHotWordView", "com_ss_android_ugc_aweme_emoji_store_store_search_ui_SearchHotWordView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchHotWordView(final Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = LazyKt__LazyJVMKt.lazy(new ALambdaS554S0200000_29(context, this, 34));
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 262));
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 261));
        getHotWordRv().setLayoutManager(new GridLayoutManager(context, 2, 1, false));
        getHotWordRv().addItemDecoration(new RecyclerView.ItemDecoration() { // from class: X.05TN
            @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
            public final void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.State state) {
                Intrinsics.checkNotNullParameter(outRect, "outRect");
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(parent, "parent");
                Intrinsics.checkNotNullParameter(state, "state");
                int childAdapterPosition = parent.getChildAdapterPosition(view);
                outRect.top = (int) UIUtils.dip2Px(context, 8.0f);
                if (childAdapterPosition % 2 == 0) {
                    outRect.right = (int) UIUtils.dip2Px(context, 8.0f);
                }
            }
        });
        getHotWordRv().setAdapter(getHotWordAdapter());
    }
}
