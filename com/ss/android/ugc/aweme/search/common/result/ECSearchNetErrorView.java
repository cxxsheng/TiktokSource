package com.ss.android.ugc.aweme.search.common.result;

import X.C0XNL;
import X.C938603ev;
import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.GradientDrawable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import com.ss.android.ugc.aweme.search.ecommerce.api.srp.ECSearchBizScene;
import defpackage.v2;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class ECSearchNetErrorView extends ConstraintLayout {
    public static final int j = (int) C938603ev.LIZ(120);
    public static final int k = (int) C938603ev.LIZ(BalanceExecutionNormalLow.ID);
    public DuxTextView a;
    public Function0<Unit> b;
    public final ConstraintLayout c;
    public final View d;
    public final View e;
    public final DuxImageView f;
    public final DuxTextView g;
    public final DuxTextView h;
    public int i;

    public final Function0<Unit> getListener() {
        return this.b;
    }

    public final int getTheme() {
        return this.i;
    }

    public final void setListener(Function0<Unit> function0) {
        this.b = function0;
    }

    public final void setTheme(int i) {
        this.i = i;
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.com.res.ECSearchNetErrorView", "com_ss_android_ugc_aweme_search_common_result_ECSearchNetErrorView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ECSearchNetErrorView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.i = 1;
        ViewGroup.inflate(context, R.layout.__res_0x7f0d0e2d, this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.w7v);
        this.c = (ConstraintLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.w7s);
        this.d = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.w7k);
        this.e = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.w7j);
        this.f = (DuxImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.w7u);
        this.g = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.w7w);
        this.h = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.w7t);
        DuxTextView duxTextView = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.w71);
        this.a = duxTextView;
        if (duxTextView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxTextView, new ACListenerS40S0100000_2(this, 3686));
        }
    }

    public final void D1(int i, ECSearchBizScene searchBizScene) {
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2;
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor22;
        Object layoutParams;
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor23;
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor24;
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor25;
        Object layoutParams2;
        Intrinsics.checkNotNullParameter(searchBizScene, "searchBizScene");
        ECSearchBizScene eCSearchBizScene = ECSearchBizScene.EC_AI_SEARCH;
        if (searchBizScene == eCSearchBizScene) {
            iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.transparent);
        } else if (i == 1) {
            iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f061a71);
        } else {
            iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f061a70);
        }
        if (searchBizScene == eCSearchBizScene) {
            iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor22 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.transparent);
        } else if (i == 1) {
            iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor22 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f061a6f);
        } else {
            iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor22 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f061a6e);
        }
        float fLIZ = C938603ev.LIZ(20);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setColor(ColorStateList.valueOf(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor22));
        gradientDrawable.setCornerRadii(new float[]{fLIZ, fLIZ, fLIZ, fLIZ, 0.0f, 0.0f, 0.0f, 0.0f});
        ConstraintLayout constraintLayout = this.c;
        if (constraintLayout != null) {
            constraintLayout.setBackground(gradientDrawable);
        }
        GradientDrawable gradientDrawable2 = new GradientDrawable();
        gradientDrawable2.setShape(0);
        gradientDrawable2.setColor(ColorStateList.valueOf(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2));
        gradientDrawable2.setCornerRadii(new float[]{fLIZ, fLIZ, fLIZ, fLIZ, 0.0f, 0.0f, 0.0f, 0.0f});
        View view = this.d;
        if (view != null) {
            view.setBackground(gradientDrawable2);
        }
        GradientDrawable gradientDrawable3 = new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2, iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor22});
        gradientDrawable3.setShape(0);
        gradientDrawable3.setGradientType(0);
        View view2 = this.e;
        if (view2 != null) {
            view2.setBackground(gradientDrawable3);
        }
        LinearLayout.LayoutParams layoutParams3 = null;
        if (searchBizScene != ECSearchBizScene.EC_SEARCH && searchBizScene != eCSearchBizScene) {
            DuxImageView duxImageView = this.f;
            if (duxImageView != null) {
                layoutParams2 = duxImageView.getLayoutParams();
            } else {
                layoutParams2 = null;
            }
            if ((layoutParams2 instanceof LinearLayout.LayoutParams) && (layoutParams3 = (LinearLayout.LayoutParams) layoutParams2) != null) {
                layoutParams3.width = (int) C938603ev.LIZ(ReportExperiment.MASK_REPORT);
                layoutParams3.height = k;
            }
            DuxImageView duxImageView2 = this.f;
            if (duxImageView2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(duxImageView2, layoutParams3);
            }
            DuxImageView duxImageView3 = this.f;
            if (duxImageView3 != null) {
                duxImageView3.setImageResource(R.drawable.__res_0x7f0816fe);
            }
        } else {
            DuxImageView duxImageView4 = this.f;
            if (duxImageView4 != null) {
                layoutParams = duxImageView4.getLayoutParams();
            } else {
                layoutParams = null;
            }
            if ((layoutParams instanceof LinearLayout.LayoutParams) && (layoutParams3 = (LinearLayout.LayoutParams) layoutParams) != null) {
                layoutParams3.width = (int) C938603ev.LIZ(120);
                layoutParams3.height = j;
            }
            DuxImageView duxImageView5 = this.f;
            if (duxImageView5 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(duxImageView5, layoutParams3);
            }
            DuxImageView duxImageView6 = this.f;
            if (duxImageView6 != null) {
                duxImageView6.setImageResource(R.drawable.__res_0x7f0854dc);
            }
        }
        if (i == 1) {
            iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor23 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f060b21);
        } else {
            iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor23 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f060b20);
        }
        DuxTextView duxTextView = this.g;
        if (duxTextView != null) {
            duxTextView.setTextColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor23);
        }
        if (i == 1) {
            iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor24 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f060b1d);
        } else {
            iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor24 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f060b1c);
        }
        DuxTextView duxTextView2 = this.h;
        if (duxTextView2 != null) {
            duxTextView2.setTextColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor24);
        }
        if (i == 1) {
            iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor25 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f060b1f);
        } else {
            iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor25 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f060b1e);
        }
        DuxTextView duxTextView3 = this.a;
        if (duxTextView3 != null) {
            duxTextView3.setTextColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor23);
        }
        GradientDrawable gradientDrawable4 = new GradientDrawable();
        gradientDrawable4.setShape(0);
        gradientDrawable4.setColor(ColorStateList.valueOf(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor25));
        gradientDrawable4.setCornerRadius(C938603ev.LIZ(100));
        DuxTextView duxTextView4 = this.a;
        if (duxTextView4 != null) {
            duxTextView4.setBackground(gradientDrawable4);
        }
    }
}
