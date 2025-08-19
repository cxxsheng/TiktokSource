package com.ss.android.ugc.aweme.enterprise.messagecard.view.customerservice.contentevaluation;

import X.AbstractC575740MbJ;
import X.C0XNL;
import X.C1748680vUt;
import X.InterfaceC1028630clW;
import Y.ACListenerS18S0200000_4;
import android.content.Context;
import android.os.Bundle;
import android.view.MotionEvent;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.model.Message;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.enterprise.messagecard.model.customerserivce.Module;
import com.ss.android.ugc.aweme.enterprise.messagecard.view.customerservice.base.EnterpriseCustomerServiceCardBaseView;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import defpackage.v2;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.ALambdaS868S0100000_37;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class EnterpriseContentEvaluationView extends EnterpriseCustomerServiceCardBaseView {
    public final Lazy l;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f9712m;
    public final Lazy n;
    public final Lazy o;
    public final Lazy p;
    public final Lazy q;
    public final Lazy r;

    @Override // com.ss.android.ugc.aweme.enterprise.messagecard.view.customerservice.base.EnterpriseCustomerServiceCardBaseView
    public int getLayoutRes() {
        return R.layout.__res_0x7f0d0fa7;
    }

    private final TextView getDescription() {
        return (TextView) this.l.getValue();
    }

    private final LinearLayout getSolvedContainer() {
        return (LinearLayout) this.f9712m.getValue();
    }

    private final ImageView getSolvedIcon() {
        return (ImageView) this.n.getValue();
    }

    private final TextView getSolvedText() {
        return (TextView) this.o.getValue();
    }

    private final LinearLayout getUnsolvedContainer() {
        return (LinearLayout) this.p.getValue();
    }

    private final ImageView getUnsolvedIcon() {
        return (ImageView) this.q.getValue();
    }

    private final TextView getUnsolvedText() {
        return (TextView) this.r.getValue();
    }

    public final void I1() {
        LinearLayout solvedContainer = getSolvedContainer();
        if (solvedContainer != null) {
            solvedContainer.setEnabled(true);
        }
        LinearLayout unsolvedContainer = getUnsolvedContainer();
        if (unsolvedContainer != null) {
            unsolvedContainer.setEnabled(true);
        }
        LinearLayout solvedContainer2 = getSolvedContainer();
        if (solvedContainer2 != null) {
            solvedContainer2.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#08161823"));
        }
        ImageView solvedIcon = getSolvedIcon();
        if (solvedIcon != null) {
            solvedIcon.setImageDrawable(getContext().getDrawable(R.drawable.__res_0x7f083104));
        }
        TextView solvedText = getSolvedText();
        if (solvedText != null) {
            solvedText.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#80161823"));
        }
        LinearLayout unsolvedContainer2 = getUnsolvedContainer();
        if (unsolvedContainer2 != null) {
            unsolvedContainer2.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#08161823"));
        }
        ImageView unsolvedIcon = getUnsolvedIcon();
        if (unsolvedIcon != null) {
            unsolvedIcon.setImageDrawable(getContext().getDrawable(R.drawable.__res_0x7f08303a));
        }
        TextView unsolvedText = getUnsolvedText();
        if (unsolvedText != null) {
            unsolvedText.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#80161823"));
        }
    }

    public final void P1() {
        LinearLayout solvedContainer = getSolvedContainer();
        if (solvedContainer != null) {
            solvedContainer.setEnabled(false);
        }
        LinearLayout unsolvedContainer = getUnsolvedContainer();
        if (unsolvedContainer != null) {
            unsolvedContainer.setEnabled(false);
        }
        LinearLayout solvedContainer2 = getSolvedContainer();
        if (solvedContainer2 != null) {
            solvedContainer2.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#0D161823"));
        }
        ImageView solvedIcon = getSolvedIcon();
        if (solvedIcon != null) {
            solvedIcon.setImageDrawable(getContext().getDrawable(R.drawable.__res_0x7f083103));
        }
        TextView solvedText = getSolvedText();
        if (solvedText != null) {
            solvedText.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FF161823"));
        }
    }

    public final void Q1() {
        LinearLayout solvedContainer = getSolvedContainer();
        if (solvedContainer != null) {
            solvedContainer.setEnabled(false);
        }
        LinearLayout unsolvedContainer = getUnsolvedContainer();
        if (unsolvedContainer != null) {
            unsolvedContainer.setEnabled(false);
        }
        LinearLayout unsolvedContainer2 = getUnsolvedContainer();
        if (unsolvedContainer2 != null) {
            unsolvedContainer2.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#0D161823"));
        }
        ImageView unsolvedIcon = getUnsolvedIcon();
        if (unsolvedIcon != null) {
            unsolvedIcon.setImageDrawable(getContext().getDrawable(R.drawable.__res_0x7f083039));
        }
        TextView unsolvedText = getUnsolvedText();
        if (unsolvedText != null) {
            unsolvedText.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FF161823"));
        }
    }

    public final void L1(boolean z) {
        Object obj;
        String str = "btn_solved";
        if (z) {
            obj = "btn_solved";
        } else {
            obj = "btn_unsolved";
        }
        Map mapMapOf = MapsKt__MapsJVMKt.mapOf(TuplesKt.to(obj, ProfileManager.VERSION));
        if (!z) {
            str = "btn_unsolved";
        }
        H1(str, mapMapOf, null, false);
    }

    @Override // com.ss.android.ugc.aweme.enterprise.messagecard.view.customerservice.base.EnterpriseCustomerServiceCardBaseView, X.AbstractC1707290uQ8, androidx.constraintlayout.widget.ConstraintLayout, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.en.mes2.v.cus4.contentevaluation.EnterpriseContentEvaluationView", "com_ss_android_ugc_aweme_enterprise_messagecard_view_customerservice_contentevaluation_EnterpriseContentEvaluationView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EnterpriseContentEvaluationView(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.l = LazyKt__LazyJVMKt.lazy(new ALambdaS868S0100000_37(this, 298));
        this.f9712m = LazyKt__LazyJVMKt.lazy(new ALambdaS868S0100000_37(this, 299));
        this.n = LazyKt__LazyJVMKt.lazy(new ALambdaS868S0100000_37(this, 300));
        this.o = LazyKt__LazyJVMKt.lazy(new ALambdaS868S0100000_37(this, 301));
        this.p = LazyKt__LazyJVMKt.lazy(new ALambdaS868S0100000_37(this, 302));
        this.q = LazyKt__LazyJVMKt.lazy(new ALambdaS868S0100000_37(this, 303));
        this.r = LazyKt__LazyJVMKt.lazy(new ALambdaS868S0100000_37(this, 304));
    }

    @Override // com.ss.android.ugc.aweme.enterprise.messagecard.view.customerservice.base.EnterpriseCustomerServiceCardBaseView, X.AbstractC1707290uQ8
    public final void E1(Message message, int i, AbstractC575740MbJ abstractC575740MbJ, Bundle bundle, InterfaceC1028630clW enterpriseMessageCardAction) {
        Module moduleLIZ;
        String text;
        Module moduleLIZ2;
        String text2;
        Module moduleLIZ3;
        Intrinsics.checkNotNullParameter(enterpriseMessageCardAction, "enterpriseMessageCardAction");
        super.E1(message, i, abstractC575740MbJ, bundle, enterpriseMessageCardAction);
        TextView description = getDescription();
        String text3 = null;
        if (description != null) {
            C1748680vUt content = getContent();
            if (content != null && (moduleLIZ3 = content.LIZ("text_desc")) != null) {
                text2 = moduleLIZ3.getText();
            } else {
                text2 = null;
            }
            description.setText(text2);
        }
        TextView solvedText = getSolvedText();
        if (solvedText != null) {
            C1748680vUt content2 = getContent();
            if (content2 != null && (moduleLIZ2 = content2.LIZ("btn_solved")) != null) {
                text = moduleLIZ2.getText();
            } else {
                text = null;
            }
            solvedText.setText(text);
        }
        TextView unsolvedText = getUnsolvedText();
        if (unsolvedText != null) {
            C1748680vUt content3 = getContent();
            if (content3 != null && (moduleLIZ = content3.LIZ("btn_unsolved")) != null) {
                text3 = moduleLIZ.getText();
            }
            unsolvedText.setText(text3);
        }
        if (getTemplateValues().isEmpty()) {
            I1();
        } else if (getTemplateValues().containsKey("btn_solved")) {
            P1();
            return;
        } else {
            if (getTemplateValues().containsKey("btn_unsolved")) {
                Q1();
                return;
            }
            I1();
        }
        LinearLayout solvedContainer = getSolvedContainer();
        if (solvedContainer != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(solvedContainer, new ACListenerS18S0200000_4(this, enterpriseMessageCardAction, NitaOptAB.OPEN_ALL));
        }
        LinearLayout unsolvedContainer = getUnsolvedContainer();
        if (unsolvedContainer != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(unsolvedContainer, new ACListenerS18S0200000_4(this, enterpriseMessageCardAction, 128));
        }
    }
}
