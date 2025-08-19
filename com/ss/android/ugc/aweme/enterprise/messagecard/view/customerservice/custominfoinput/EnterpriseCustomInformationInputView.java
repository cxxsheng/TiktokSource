package com.ss.android.ugc.aweme.enterprise.messagecard.view.customerservice.custominfoinput;

import X.AbstractC575740MbJ;
import X.C01Z8;
import X.C0XNL;
import X.C1748680vUt;
import X.C931360aEd;
import X.InterfaceC1028630clW;
import Y.ACListenerS74S0100000_37;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtButton;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.enterprise.messagecard.model.customerserivce.Module;
import com.ss.android.ugc.aweme.enterprise.messagecard.view.customerservice.base.EnterpriseCustomerServiceCardBaseView;
import defpackage.v2;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS868S0100000_37;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class EnterpriseCustomInformationInputView extends EnterpriseCustomerServiceCardBaseView {
    public final Lazy l;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f9713m;
    public final Lazy n;
    public final Lazy o;
    public final Lazy p;
    public final Lazy q;
    public final HashMap<Integer, View> r;

    @Override // com.ss.android.ugc.aweme.enterprise.messagecard.view.customerservice.base.EnterpriseCustomerServiceCardBaseView
    public int getLayoutRes() {
        return R.layout.__res_0x7f0d0fa8;
    }

    private final LinearLayout getAfterInputLayout() {
        return (LinearLayout) this.p.getValue();
    }

    private final LinearLayout getBeforeInputLayout() {
        return (LinearLayout) this.o.getValue();
    }

    private final DmtButton getConfirmButton() {
        return (DmtButton) this.n.getValue();
    }

    private final TextView getDescription() {
        return (TextView) this.f9713m.getValue();
    }

    private final TextView getTitle() {
        return (TextView) this.l.getValue();
    }

    public final String getJumpUrl() {
        return (String) this.q.getValue();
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.en.mes2.v.cus4.custominfoinput.EnterpriseCustomInformationInputView", "com_ss_android_ugc_aweme_enterprise_messagecard_view_customerservice_custominfoinput_EnterpriseCustomInformationInputView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EnterpriseCustomInformationInputView(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.l = LazyKt__LazyJVMKt.lazy(new ALambdaS868S0100000_37(this, 309));
        this.f9713m = LazyKt__LazyJVMKt.lazy(new ALambdaS868S0100000_37(this, 308));
        this.n = LazyKt__LazyJVMKt.lazy(new ALambdaS868S0100000_37(this, 307));
        this.o = LazyKt__LazyJVMKt.lazy(new ALambdaS868S0100000_37(this, 306));
        this.p = LazyKt__LazyJVMKt.lazy(new ALambdaS868S0100000_37(this, 305));
        this.q = LazyKt__LazyJVMKt.lazy((EnterpriseCustomInformationInputView$jumpUrl$2) new Function0<String>() { // from class: com.ss.android.ugc.aweme.enterprise.messagecard.view.customerservice.custominfoinput.EnterpriseCustomInformationInputView$jumpUrl$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ String invoke() {
                try {
                    return C01Z8.LIZIZ.LIZ.getAwemeFeElite().getImLynxTemplatePageUrl();
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.en.mes2.v.cus4.custominfoinput.EnterpriseCustomInformationInputView$jumpUrl$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                    return null;
                }
            }
        });
        this.r = new HashMap<>();
    }

    @Override // com.ss.android.ugc.aweme.enterprise.messagecard.view.customerservice.base.EnterpriseCustomerServiceCardBaseView, X.AbstractC1707290uQ8
    public final void E1(Message message, int i, AbstractC575740MbJ abstractC575740MbJ, Bundle bundle, InterfaceC1028630clW enterpriseMessageCardAction) {
        Module moduleLIZ;
        Map<String, Module> innerModuleMap;
        String text;
        int i2;
        Module moduleLIZ2;
        Module moduleLIZ3;
        String text2;
        String text3;
        Module moduleLIZ4;
        Intrinsics.checkNotNullParameter(enterpriseMessageCardAction, "enterpriseMessageCardAction");
        super.E1(message, i, abstractC575740MbJ, bundle, enterpriseMessageCardAction);
        TextView title = getTitle();
        String text4 = null;
        if (title != null) {
            C1748680vUt content = getContent();
            if (content != null && (moduleLIZ4 = content.LIZ("text_title")) != null) {
                text3 = moduleLIZ4.getText();
            } else {
                text3 = null;
            }
            title.setText(text3);
        }
        if (getTemplateValues().isEmpty()) {
            C931360aEd.LJ(getBeforeInputLayout());
            C931360aEd.LIZJ(getAfterInputLayout());
            C1748680vUt content2 = getContent();
            if (content2 != null && (moduleLIZ3 = content2.LIZ("text_desc")) != null && (text2 = moduleLIZ3.getText()) != null) {
                TextView description = getDescription();
                if (description != null) {
                    description.setText(text2);
                }
            } else {
                C931360aEd.LIZJ(getDescription());
            }
            DmtButton confirmButton = getConfirmButton();
            if (confirmButton != null) {
                C1748680vUt content3 = getContent();
                if (content3 != null && (moduleLIZ2 = content3.LIZ("btn_register")) != null) {
                    text4 = moduleLIZ2.getText();
                }
                confirmButton.setText(text4);
            }
            DmtButton confirmButton2 = getConfirmButton();
            if (confirmButton2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(confirmButton2, new ACListenerS74S0100000_37(this, 14));
                return;
            }
            return;
        }
        C931360aEd.LIZJ(getBeforeInputLayout());
        C931360aEd.LJ(getAfterInputLayout());
        C1748680vUt content4 = getContent();
        if (content4 != null && (moduleLIZ = content4.LIZ("container_detail")) != null && (innerModuleMap = moduleLIZ.getInnerModuleMap()) != null) {
            Iterator<Map.Entry<Integer, View>> it = this.r.entrySet().iterator();
            while (it.hasNext()) {
                View value = it.next().getValue();
                LinearLayout afterInputLayout = getAfterInputLayout();
                if (afterInputLayout != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(afterInputLayout, value);
                }
            }
            int i3 = 0;
            for (Map.Entry<String, String> entry : getTemplateValues().entrySet()) {
                String key = entry.getKey();
                String value2 = entry.getValue();
                Module module = innerModuleMap.get(key);
                if (module != null && (text = module.getText()) != null && text.length() != 0) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(text);
                    sb.append(": ");
                    sb.append(value2);
                    String strRelease = StringBuilderCache.release(sb);
                    int i4 = i3 + 1;
                    TextView textView = new TextView(getContext());
                    textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#80161823"));
                    textView.setTextSize(1, 12.0f);
                    textView.setMaxLines(UnitUtils.dp2px(16.8d));
                    textView.setEllipsize(TextUtils.TruncateAt.END);
                    if (strRelease == null) {
                        strRelease = "";
                    }
                    textView.setText(strRelease);
                    LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
                    if (i3 == 0) {
                        i2 = 8;
                    } else {
                        i2 = 4;
                    }
                    layoutParams.setMargins(0, i2, 0, 0);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView, layoutParams);
                    this.r.put(Integer.valueOf(i3), textView);
                    LinearLayout afterInputLayout2 = getAfterInputLayout();
                    if (afterInputLayout2 != null) {
                        afterInputLayout2.addView(textView, i3);
                    }
                    i3 = i4;
                }
            }
        }
        InterfaceC1028630clW enterpriseMessageCardAction2 = getEnterpriseMessageCardAction();
        if (enterpriseMessageCardAction2 == null) {
            return;
        }
        enterpriseMessageCardAction2.LIZIZ();
    }
}
