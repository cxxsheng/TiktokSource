package com.ss.android.ugc.aweme.recuser.core.item.view.vertical.widget.recpost;

import X.C0XNL;
import X.C19323010bx;
import X.C19325510cM;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.recuser.config.RelationPostAwemeConfig;
import com.ss.android.ugc.aweme.recuser.core.item.view.vertical.widget.RelationPostAwemeRecyclerView;
import com.ss.android.ugc.aweme.utils.ViewExKt;
import com.ss.android.ugc.aweme.utils.ViewExtensionFunctionsKt;
import com.ss.android.ugc.aweme.views.WrapLinearLayoutManager;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class RelationPostAwemeLayout extends LinearLayout {
    public C19325510cM a;
    public RelationPostAwemeConfig b;
    public final RelationPostAwemeRecyclerView c;
    public final View d;
    public final View e;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public RelationPostAwemeLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 4);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        C19325510cM c19325510cM = this.a;
        if (c19325510cM != null) {
            c19325510cM.notifyDataSetChanged();
        }
    }

    private final void setDividerColor(RelationPostAwemeConfig relationPostAwemeConfig) {
        int i;
        int i2 = relationPostAwemeConfig.LIZIZ;
        if (i2 != 1) {
            if (i2 != 2) {
                i = R.color.__res_0x7f0600f2;
            } else {
                i = R.color.__res_0x7f060080;
            }
        } else {
            i = R.color.LineReverse2;
        }
        View view = this.e;
        if (view != null) {
            view.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), i));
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.rec7.co.it.v.ver5.w.recpost.RelationPostAwemeLayout", "com_ss_android_ugc_aweme_recuser_core_item_view_vertical_widget_recpost_RelationPostAwemeLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LIZ(final RelationPostAwemeConfig config) {
        View view;
        Intrinsics.checkNotNullParameter(config, "config");
        this.b = config;
        this.a = new C19325510cM(config);
        View view2 = this.d;
        if (view2 != null) {
            C19323010bx c19323010bx = config.LJ;
            ViewExtensionFunctionsKt.setMargin(view2, c19323010bx.LIZ, -1, c19323010bx.LIZIZ, -1);
        }
        RelationPostAwemeRecyclerView relationPostAwemeRecyclerView = this.c;
        if (relationPostAwemeRecyclerView != null) {
            relationPostAwemeRecyclerView.setAdapter(this.a);
            relationPostAwemeRecyclerView.setLayoutManager(new WrapLinearLayoutManager(getContext(), 0));
            relationPostAwemeRecyclerView.addItemDecoration(new RecyclerView.ItemDecoration() { // from class: X.10c0
                @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
                public final void onDraw(Canvas c, RecyclerView parent, RecyclerView.State state) {
                    Intrinsics.checkNotNullParameter(c, "c");
                    Intrinsics.checkNotNullParameter(parent, "parent");
                    Intrinsics.checkNotNullParameter(state, "state");
                }

                @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
                public final void getItemOffsets(Rect outRect, View view3, RecyclerView parent, RecyclerView.State state) {
                    Intrinsics.checkNotNullParameter(outRect, "outRect");
                    Intrinsics.checkNotNullParameter(view3, "view");
                    Intrinsics.checkNotNullParameter(parent, "parent");
                    Intrinsics.checkNotNullParameter(state, "state");
                    outRect.set(0, 0, config.LJ.LJ, 0);
                }
            });
            setNestedScrollingEnabled(false);
        }
        setDividerColor(config);
        setFocusable(false);
        setFocusableInTouchMode(false);
        int i = config.LJ.LJI;
        if (i >= 0 && (view = this.d) != null) {
            ViewExKt.LIZ(i, view);
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public RelationPostAwemeLayout(Context context, AttributeSet attributeSet, int i) throws Throwable {
        attributeSet = (i & 2) != 0 ? null : attributeSet;
        Intrinsics.checkNotNullParameter(context, "context");
        super(context, attributeSet, 0);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d2cc5, this, true);
        setOrientation(1);
        setVisibility(8);
        this.c = (RelationPostAwemeRecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.fcd);
        this.d = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.fcf);
        this.e = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.divider);
    }
}
