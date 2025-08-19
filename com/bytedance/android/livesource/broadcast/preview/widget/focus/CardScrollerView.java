package com.bytedance.android.livesource.broadcast.preview.widget.focus;

import X.C0XNL;
import X.C1447350nes;
import X.C1539540q3Z;
import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.ScreenUtils;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class CardScrollerView extends ConstraintLayout {
    public final RecyclerView a;
    public int b;

    public final void setAdapter(C1447350nes adapter) {
        Intrinsics.checkNotNullParameter(adapter, "adapter");
        this.a.setAdapter(adapter);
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
                CatcherTrace.reportThrowable(e, "c.b.a.livesource.bro.pre2.w.focus.CardScrollerView", "com_bytedance_android_livesource_broadcast_preview_widget_focus_CardScrollerView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CardScrollerView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CardScrollerView(final Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.b = -1;
        int screenWidth = (ScreenUtils.getScreenWidth() - C1539540q3Z.LIZ(68.0f)) / 2;
        RecyclerView recyclerView = new RecyclerView(context);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(recyclerView, new ConstraintLayout.LayoutParams(-1, -1));
        recyclerView.setLayoutManager(new LinearLayoutManager(context) { // from class: X.0BQr
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(context, 0, false);
                Intrinsics.checkNotNullParameter(context, "context");
            }

            @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
            public final int scrollHorizontallyBy(int i2, RecyclerView.Recycler recycler, RecyclerView.State state) {
                try {
                    Intrinsics.checkNotNullParameter(recycler, "recycler");
                    Intrinsics.checkNotNullParameter(state, "state");
                    return super.scrollHorizontallyBy(i2, recycler, state);
                } catch (NullPointerException e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.livesource.bro.pre2.w.focus.CardScrollerView$NoOverScrollLinearLayoutManager", "com_bytedance_android_livesource_broadcast_preview_widget_focus_CardScrollerView$NoOverScrollLinearLayoutManager_com_ss_android_ugc_aweme_lancet_RecyclerViewLancet_scrollHorizontallyBy", "java/lang/NullPointerException", ProfileManager.VERSION);
                    return 0;
                }
            }
        });
        recyclerView.setClipToPadding(false);
        this.a = recyclerView;
        final int iLIZ = C1539540q3Z.LIZ(18.0f);
        recyclerView.addItemDecoration(new RecyclerView.ItemDecoration(iLIZ) { // from class: X.0BQs
            public final int a;

            {
                this.a = iLIZ;
            }

            @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
            public final void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.State state) {
                Intrinsics.checkNotNullParameter(outRect, "outRect");
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(parent, "parent");
                Intrinsics.checkNotNullParameter(state, "state");
                int i2 = this.a;
                outRect.left = i2;
                outRect.right = i2;
            }
        });
        recyclerView.setPadding(screenWidth, 0, screenWidth, 0);
        addView(recyclerView);
    }
}
