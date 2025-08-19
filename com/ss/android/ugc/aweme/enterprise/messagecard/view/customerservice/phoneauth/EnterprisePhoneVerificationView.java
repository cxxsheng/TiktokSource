package com.ss.android.ugc.aweme.enterprise.messagecard.view.customerservice.phoneauth;

import X.AbstractC575740MbJ;
import X.C0XNL;
import X.C1748680vUt;
import X.C931360aEd;
import X.InterfaceC1028630clW;
import X.InterfaceC23620097f;
import Y.ACListenerS74S0100000_37;
import android.content.Context;
import android.os.Bundle;
import android.view.MotionEvent;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtButton;
import com.bytedance.im.core.model.Message;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.enterprise.messagecard.model.customerserivce.Module;
import com.ss.android.ugc.aweme.enterprise.messagecard.view.customerservice.base.EnterpriseCustomerServiceCardBaseView;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS482S0200000_9;
import kotlin.jvm.internal.ALambdaS868S0100000_37;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class EnterprisePhoneVerificationView extends EnterpriseCustomerServiceCardBaseView implements InterfaceC23620097f {
    public final Lazy l;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f9714m;
    public final Lazy n;
    public final Lazy o;
    public final Lazy p;

    @Override // com.ss.android.ugc.aweme.enterprise.messagecard.view.customerservice.base.EnterpriseCustomerServiceCardBaseView
    public int getLayoutRes() {
        return R.layout.__res_0x7f0d0fc4;
    }

    private final TextView getDescription() {
        return (TextView) this.n.getValue();
    }

    private final TextView getPhoneNumber() {
        return (TextView) this.p.getValue();
    }

    private final DmtButton getPhoneVerificationButton() {
        return (DmtButton) this.l.getValue();
    }

    private final LinearLayout getSubmittedContainer() {
        return (LinearLayout) this.o.getValue();
    }

    private final TextView getTitle() {
        return (TextView) this.f9714m.getValue();
    }

    public final PhoneValidateProps getPhoneValidateProps() {
        String props;
        Module moduleLIZ;
        try {
            C1748680vUt content = getContent();
            if (content != null && (moduleLIZ = content.LIZ("btn_phone_validate")) != null) {
                props = moduleLIZ.getProps();
            } else {
                props = null;
            }
            return (PhoneValidateProps) GsonUtil.fromJson(props, PhoneValidateProps.class);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.en.mes2.v.cus4.pho26.ent67", "gphoval1pro7", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    public final void I1() {
        String text;
        Module moduleLIZ;
        DmtButton phoneVerificationButton = getPhoneVerificationButton();
        if (phoneVerificationButton != null) {
            phoneVerificationButton.setEnabled(true);
        }
        C931360aEd.LJ(getPhoneVerificationButton());
        C931360aEd.LIZJ(getSubmittedContainer());
        DmtButton phoneVerificationButton2 = getPhoneVerificationButton();
        if (phoneVerificationButton2 != null) {
            C1748680vUt content = getContent();
            if (content != null && (moduleLIZ = content.LIZ("btn_phone_validate")) != null) {
                text = moduleLIZ.getText();
            } else {
                text = null;
            }
            phoneVerificationButton2.setText(text);
        }
        DmtButton phoneVerificationButton3 = getPhoneVerificationButton();
        if (phoneVerificationButton3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(phoneVerificationButton3, new ACListenerS74S0100000_37(this, 15));
        }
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.en.mes2.v.cus4.pho26.ent67", "com_ss_android_ugc_aweme_enterprise_messagecard_view_customerservice_phoneauth_EnterprisePhoneVerificationView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EnterprisePhoneVerificationView(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.l = LazyKt__LazyJVMKt.lazy(new ALambdaS868S0100000_37(this, 326));
        this.f9714m = LazyKt__LazyJVMKt.lazy(new ALambdaS868S0100000_37(this, 328));
        this.n = LazyKt__LazyJVMKt.lazy(new ALambdaS868S0100000_37(this, 324));
        this.o = LazyKt__LazyJVMKt.lazy(new ALambdaS868S0100000_37(this, 327));
        this.p = LazyKt__LazyJVMKt.lazy(new ALambdaS868S0100000_37(this, 325));
    }

    @Override // X.InterfaceC23620097f
    public final void F(String phoneNumber, String code) {
        Intrinsics.checkNotNullParameter(phoneNumber, "phoneNumber");
        Intrinsics.checkNotNullParameter(code, "code");
        H1("btn_submit", MapsKt__MapsKt.mapOf(TuplesKt.to("text_phone", phoneNumber), TuplesKt.to("text_validate_code", code)), new ALambdaS893S0100000_9(this, 158), true);
    }

    @Override // X.InterfaceC23620097f
    public final void V0(String phoneNumber, Function1<? super Boolean, Unit> onGetCodeFinished) {
        Intrinsics.checkNotNullParameter(phoneNumber, "phoneNumber");
        Intrinsics.checkNotNullParameter(onGetCodeFinished, "onGetCodeFinished");
        H1("btn_get_code", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("text_phone", phoneNumber)), new ALambdaS482S0200000_9((Function1) onGetCodeFinished, (Function1<? super Boolean, Unit>) this, (EnterprisePhoneVerificationView) 26), true);
    }

    @Override // com.ss.android.ugc.aweme.enterprise.messagecard.view.customerservice.base.EnterpriseCustomerServiceCardBaseView, X.AbstractC1707290uQ8
    public final void E1(Message message, int i, AbstractC575740MbJ abstractC575740MbJ, Bundle bundle, InterfaceC1028630clW enterpriseMessageCardAction) {
        String str;
        Module moduleLIZ;
        String text;
        Module moduleLIZ2;
        String text2;
        String text3;
        Module moduleLIZ3;
        Intrinsics.checkNotNullParameter(enterpriseMessageCardAction, "enterpriseMessageCardAction");
        super.E1(message, i, abstractC575740MbJ, bundle, enterpriseMessageCardAction);
        TextView title = getTitle();
        if (title != null) {
            C1748680vUt content = getContent();
            if (content != null && (moduleLIZ3 = content.LIZ("text_title")) != null) {
                text3 = moduleLIZ3.getText();
            } else {
                text3 = null;
            }
            title.setText(text3);
        }
        C1748680vUt content2 = getContent();
        if (content2 != null && (moduleLIZ2 = content2.LIZ("text_desc")) != null && (text2 = moduleLIZ2.getText()) != null) {
            TextView description = getDescription();
            if (description != null) {
                description.setText(text2);
            }
        } else {
            C931360aEd.LIZJ(getDescription());
        }
        if (getTemplateValues().isEmpty()) {
            I1();
            return;
        }
        String str2 = getTemplateValues().get("text_phone");
        if (str2 != null && str2.length() != 0 && (str = getTemplateValues().get("text_validate_code")) != null && str.length() != 0) {
            C931360aEd.LIZJ(getPhoneVerificationButton());
            C931360aEd.LJ(getSubmittedContainer());
            C1748680vUt content3 = getContent();
            if (content3 != null && (moduleLIZ = content3.LIZ("text_desc")) != null && (text = moduleLIZ.getText()) != null) {
                TextView description2 = getDescription();
                if (description2 != null) {
                    description2.setText(text);
                }
            } else {
                C931360aEd.LIZJ(getDescription());
            }
            TextView phoneNumber = getPhoneNumber();
            if (phoneNumber == null) {
                return;
            }
            String str3 = getTemplateValues().get("text_phone");
            if (str3 != null && str3.length() != 0) {
                C931360aEd.LJ(this);
            } else {
                C931360aEd.LIZJ(this);
            }
            phoneNumber.setText(getContext().getString(R.string.__res_0x7f112be6, getTemplateValues().get("text_phone")));
            return;
        }
        I1();
    }
}
