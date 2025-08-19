package com.ss.android.ugc.aweme.poi.ui.detail.component;

import X.C0XNL;
import X.C1914530zoO;
import X.C2226408h9;
import android.content.Context;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.LinearSmoothScroller;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.commerce.base.drawable.DrawableDslKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.poi.model.PoiBundle;
import defpackage.v2;
import kotlin.jvm.internal.ALambdaS891S0100000_7;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class PoiUgcHorizontalTag extends FrameLayout {
    public final RecyclerView a;
    public final C1914530zoO b;
    public int c;
    public String d;
    public String e;
    public int f;
    public String g;
    public PoiBundle h;

    public final String getCommentMode() {
        return this.e;
    }

    public final int getCommentTileCnt() {
        return this.f;
    }

    public final PoiBundle getMPoiBundle() {
        return this.h;
    }

    public final String getModuleAfterComment() {
        return this.g;
    }

    public final String getPageName() {
        return this.d;
    }

    public final int getValidCommentCnt() {
        return this.c;
    }

    public final void setCommentTileCnt(int i) {
        this.f = i;
    }

    public final void setValidCommentCnt(int i) {
        this.c = i;
    }

    /* loaded from: classes35.dex */
    public static final class CenterLayoutManager extends LinearLayoutManager {
        public CenterLayoutManager(Context context) {
            super(context, 0, false);
        }

        @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
        public final void smoothScrollToPosition(RecyclerView recyclerView, RecyclerView.State state, int i) {
            Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
            Intrinsics.checkNotNullParameter(state, "state");
            final Context context = recyclerView.getContext();
            LinearSmoothScroller linearSmoothScroller = new LinearSmoothScroller(context) { // from class: X.120Q
                @Override // androidx.recyclerview.widget.LinearSmoothScroller
                public final int calculateDtToFit(int i2, int i3, int i4, int i5, int i6) {
                    return (i4 + ((i5 - i4) / 2)) - (i2 + ((i3 - i2) / 2));
                }
            };
            linearSmoothScroller.setTargetPosition(i);
            startSmoothScroll(linearSmoothScroller);
        }
    }

    public final void setCommentMode(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.e = value;
        C1914530zoO c1914530zoO = this.b;
    }

    public final void setMPoiBundle(PoiBundle poiBundle) {
        this.h = poiBundle;
        C1914530zoO c1914530zoO = this.b;
        if (c1914530zoO != null) {
            c1914530zoO.e = poiBundle;
        }
    }

    public final void setModuleAfterComment(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.g = value;
        C1914530zoO c1914530zoO = this.b;
    }

    public final void setPageName(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.d = value;
        C1914530zoO c1914530zoO = this.b;
    }

    public static final class UgcHorizontalTagViewHolder extends RecyclerView.ViewHolder {
        public final DmtTextView a;
        public boolean b;
        public PoiBundle c;
        public C2226408h9 d;
        public Drawable e;
        public Drawable f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public UgcHorizontalTagViewHolder(View itemView) {
            DmtTextView dmtTextView;
            super(itemView);
            Intrinsics.checkNotNullParameter(itemView, "itemView");
            if (itemView instanceof DmtTextView) {
                dmtTextView = (DmtTextView) itemView;
            } else {
                dmtTextView = null;
            }
            this.a = dmtTextView;
            this.b = true;
            this.e = DrawableDslKt.shapeDrawable(new ALambdaS891S0100000_7(itemView, 546));
            this.f = DrawableDslKt.shapeDrawable(new ALambdaS891S0100000_7(itemView, 547));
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.ui.de.com3.PoiUgcHorizontalTag", "com_ss_android_ugc_aweme_poi_ui_detail_component_PoiUgcHorizontalTag_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setSelectedPos(int i) {
        C1914530zoO c1914530zoO;
        int i2;
        RecyclerView.Adapter adapter = this.a.getAdapter();
        if ((adapter instanceof C1914530zoO) && (c1914530zoO = (C1914530zoO) adapter) != null && (i2 = c1914530zoO.c) != i) {
            c1914530zoO.c = i;
            c1914530zoO.notifyItemChanged(i2);
            c1914530zoO.notifyItemChanged(c1914530zoO.c);
            c1914530zoO.a.smoothScrollToPosition(i);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PoiUgcHorizontalTag(final Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        RecyclerView recyclerView = new RecyclerView(context);
        this.a = recyclerView;
        this.d = "";
        this.e = "";
        this.g = "";
        C1914530zoO c1914530zoO = new C1914530zoO(recyclerView);
        this.b = c1914530zoO;
        recyclerView.addItemDecoration(new RecyclerView.ItemDecoration(context) { // from class: X.0BLn
            public final int a;
            public final int b;

            {
                Intrinsics.checkNotNullParameter(context, "context");
                this.a = (int) UIUtils.dip2Px(context, 16.0f);
                this.b = (int) UIUtils.dip2Px(context, 8.0f);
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
                        outRect.set(this.a, 0, 0, 0);
                    } else if (childLayoutPosition == itemCount - 1) {
                        outRect.set(this.b, 0, this.a, 0);
                    } else {
                        outRect.set(this.b, 0, 0, 0);
                    }
                }
            }
        });
        recyclerView.setAdapter(c1914530zoO);
        recyclerView.setLayoutManager(new CenterLayoutManager(context));
        int iDip2Px = (int) UIUtils.dip2Px(context, 8.0f);
        recyclerView.setPadding(0, iDip2Px, 0, iDip2Px);
        setTag("PoiUgcHorizontalTag");
    }
}
