package com.ss.android.ugc.aweme.commercialize.search;

import X.C0XNL;
import X.C879300YUr;
import android.app.Activity;
import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.base.utils.ViewUtils;
import com.ss.android.ugc.aweme.discover.model.Challenge;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.views.WrapLinearLayoutManager;
import defpackage.v2;
import java.util.List;
import kotlin.jvm.internal.ALambdaS494S0200000_21;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class SearchAdChallengeView extends FrameLayout {
    public final RecyclerView a;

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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com1.sea.SearchAdChallengeView", "com_ss_android_ugc_aweme_commercialize_search_SearchAdChallengeView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchAdChallengeView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        RecyclerView recyclerView = new RecyclerView(context);
        this.a = recyclerView;
        recyclerView.setLayoutManager(new WrapLinearLayoutManager(getContext(), 0));
        recyclerView.addItemDecoration(new RecyclerView.ItemDecoration() { // from class: X.08ug
            @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
            public final void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.State state) {
                Intrinsics.checkNotNullParameter(outRect, "outRect");
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(parent, "parent");
                Intrinsics.checkNotNullParameter(state, "state");
                if (parent.getAdapter() == null) {
                    return;
                }
                int childAdapterPosition = parent.getChildAdapterPosition(view);
                if (childAdapterPosition == 0) {
                    C1214150hak.LJI(view, (int) UIUtils.dip2Px(parent.getContext(), 16.0f));
                } else if (childAdapterPosition == r3.getItemCount() - 1) {
                    C1214150hak.LJII(view, (int) UIUtils.dip2Px(parent.getContext(), 16.0f));
                }
                if (parent.getChildAdapterPosition(view) < r3.getItemCount() - 1) {
                    outRect.right = (int) UIUtils.dip2Px(parent.getContext(), 4.0f);
                }
            }
        });
        addView(recyclerView, new FrameLayout.LayoutParams(-1, -2));
    }

    public final void LIZ(AwemeRawAd rawAd, List list) {
        Intrinsics.checkNotNullParameter(list, "list");
        Intrinsics.checkNotNullParameter(rawAd, "rawAd");
        Activity activity = ViewUtils.getActivity(getContext());
        RecyclerView recyclerView = this.a;
        C879300YUr c879300YUr = C879300YUr.LIZIZ;
        Intrinsics.checkNotNull(activity);
        recyclerView.setAdapter(c879300YUr.LJIJI(activity, list, new ALambdaS494S0200000_21(rawAd, (AwemeRawAd) list, (List<? extends Challenge>) 3), new ALambdaS494S0200000_21(rawAd, (AwemeRawAd) list, (List<? extends Challenge>) 4)));
    }
}
