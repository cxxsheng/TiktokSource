package com.ss.android.ugc.gamora.editor.cover.title.widget;

import X.C0XNL;
import X.C1260904po;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.tools.utils.UIUtils;
import com.ss.android.ugc.tools.view.widget.AbstractLoadingLayout;
import defpackage.v2;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS833S0100000_2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class RecTitleView extends AbstractLoadingLayout {
    public RecyclerView f;
    public Function0<Unit> g;

    public final RecyclerView getRecyclerView() {
        return this.f;
    }

    public final Function0<Unit> getRetryAction() {
        return this.g;
    }

    public final void setRetryAction(Function0<Unit> function0) {
        this.g = function0;
    }

    public final void setRecyclerView(RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(recyclerView, "<set-?>");
        this.f = recyclerView;
    }

    @Override // com.ss.android.ugc.tools.view.widget.AbstractLoadingLayout
    public final View LIZIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        C1260904po c1260904po = new C1260904po(context, 2);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c1260904po, new FrameLayout.LayoutParams(-1, -1));
        c1260904po.setRetryAction(new ALambdaS833S0100000_2(this, 491));
        return c1260904po;
    }

    @Override // com.ss.android.ugc.tools.view.widget.AbstractLoadingLayout
    public final void LIZLLL(int i) {
        int i2;
        int i3;
        View view = this.a;
        int i4 = 0;
        if (view != null) {
            if (i == 0) {
                i3 = 0;
            } else {
                i3 = 8;
            }
            view.setVisibility(i3);
        }
        View view2 = this.b;
        if (view2 != null) {
            if (i == 1) {
                i2 = 0;
            } else {
                i2 = 8;
            }
            view2.setVisibility(i2);
        }
        View view3 = this.d;
        if (view3 != null) {
            if (i != 2) {
                i4 = 8;
            }
            view3.setVisibility(i4);
        }
    }

    @Override // com.ss.android.ugc.tools.view.widget.AbstractLoadingLayout, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.ga.ed.cov.tit1.w.RecTitleView", "com_ss_android_ugc_gamora_editor_cover_title_widget_RecTitleView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RecTitleView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        RecyclerView recyclerView = new RecyclerView(context, attributeSet);
        this.f = recyclerView;
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        layoutParams.topMargin = (int) UIUtils.dip2Px(context, 4.0f);
        addView(recyclerView, layoutParams);
        RecyclerView recyclerView2 = this.f;
        recyclerView2.setId(R.id.bb3);
        SceneContextHookUtil.setViewInvokePoint(recyclerView2, "com.ss.android.ugc.gamora.editor.cover.title.widget.RecTitleView.<init>()");
    }

    @Override // com.ss.android.ugc.tools.view.widget.AbstractLoadingLayout
    public final View LIZJ(Context context, int i, AttributeSet attributeSet) {
        Intrinsics.checkNotNullParameter(context, "context");
        C1260904po c1260904po = new C1260904po(context, 1);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c1260904po, new FrameLayout.LayoutParams(-1, -1));
        String string = context.getString(R.string.__res_0x7f11737b);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        c1260904po.setText(string);
        return c1260904po;
    }
}
