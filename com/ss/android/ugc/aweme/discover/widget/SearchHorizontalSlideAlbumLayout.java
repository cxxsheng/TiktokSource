package com.ss.android.ugc.aweme.discover.widget;

import X.C0XNL;
import X.C871130Xzg;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class SearchHorizontalSlideAlbumLayout extends FrameLayout {
    public Aweme a;
    public RecyclerView b;
    public C871130Xzg c;

    public final C871130Xzg getAdapter() {
        return this.c;
    }

    public final Aweme getAweme() {
        return this.a;
    }

    public final RecyclerView getSlideRecyclerView() {
        return this.b;
    }

    public final void setAdapter(C871130Xzg c871130Xzg) {
        this.c = c871130Xzg;
    }

    public final void setAweme(Aweme aweme) {
        this.a = aweme;
    }

    public final void setSlideRecyclerView(RecyclerView recyclerView) {
        this.b = recyclerView;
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.w.SearchHorizontalSlideAlbumLayout", "com_ss_android_ugc_aweme_discover_widget_SearchHorizontalSlideAlbumLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchHorizontalSlideAlbumLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final void LIZ(int i, int i2) {
        int itemCount;
        LinearLayoutManager linearLayoutManager;
        if (this.c != null && r0.getItemCount() - 1 != -1) {
            if (i > itemCount) {
                i = itemCount;
            }
            RecyclerView recyclerView = this.b;
            RecyclerView.LayoutManager layoutManager = null;
            if (recyclerView != null) {
                layoutManager = recyclerView.getLayoutManager();
            }
            if ((layoutManager instanceof LinearLayoutManager) && (linearLayoutManager = (LinearLayoutManager) layoutManager) != null) {
                linearLayoutManager.scrollToPositionWithOffset(i, i2);
            }
        }
    }
}
