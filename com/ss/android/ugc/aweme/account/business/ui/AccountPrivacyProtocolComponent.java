package com.ss.android.ugc.aweme.account.business.ui;

import X.AbstractC797650VAq;
import X.C0BJK;
import X.C0XNL;
import X.C1EHZ;
import X.C797620VAn;
import X.InterfaceC799830VJa;
import android.content.Context;
import android.text.Spannable;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment;
import defpackage.v2;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS492S0200000_19;
import kotlin.jvm.internal.ALambdaS903S0100000_19;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes13.dex */
public final class AccountPrivacyProtocolComponent extends ConstraintLayout implements InterfaceC799830VJa<C797620VAn, AbstractC797650VAq> {
    public final C1EHZ<C797620VAn> a;
    public final AccountPrivacyView b;

    public final C1EHZ<C797620VAn> getUiStateDiffer() {
        return this.a;
    }

    public final void E1() {
        LinearLayout.LayoutParams layoutParams;
        LinearLayout linearLayout = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.b, R.id.po__res_0x7f0a6874);
        linearLayout.getLayoutParams().width = -1;
        linearLayout.setGravity(17);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.b, R.id.uno);
        ViewGroup.LayoutParams layoutParams2 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams();
        if (layoutParams2 instanceof LinearLayout.LayoutParams) {
            layoutParams = (LinearLayout.LayoutParams) layoutParams2;
            if (layoutParams != null) {
                layoutParams.gravity = 48;
            }
        } else {
            layoutParams = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, layoutParams);
    }

    public final void setPrivacyViewSpannable(Spannable spannable) {
        if (spannable == null) {
            return;
        }
        this.b.setPrivacySpannable(spannable);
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ac.bu.ui.AccountPrivacyProtocolComponent", "com_ss_android_ugc_aweme_account_business_ui_AccountPrivacyProtocolComponent_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AccountPrivacyProtocolComponent(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Removed duplicated region for block: B:14:0x007a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public AccountPrivacyProtocolComponent(android.content.Context r10, android.util.AttributeSet r11, int r12) throws java.lang.Throwable {
        /*
            r9 = this;
            java.lang.String r0 = "context"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
            r9.<init>(r10, r11, r12)
            android.view.LayoutInflater r1 = android.view.LayoutInflater.from(r10)
            r0 = 2131559270(0x7f0d0366, float:1.874388E38)
            r5 = 1
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(r1, r0, r9, r5)
            android.content.res.Resources$Theme r1 = r10.getTheme()
            r0 = 5
            int[] r0 = new int[r0]
            r0 = {x007e: FILL_ARRAY_DATA , data: [2130968849, 2130971170, 2130971171, 2130971172, 2130971173} // fill-array
            r3 = 0
            android.content.res.TypedArray r2 = r1.obtainStyledAttributes(r11, r0, r12, r3)
            java.lang.String r0 = "obtainStyledAttributes(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r0)
            r1 = 4
            r0 = -1082130432(0xffffffffbf800000, float:-1.0)
            float r4 = r2.getDimension(r1, r0)
            r0 = 3
            int r3 = r2.getInt(r0, r3)
            r2 = 2131397209(0x7f0a8a59, float:1.841518E38)
            android.view.View r1 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r9, r2)
            android.widget.LinearLayout r1 = (android.widget.LinearLayout) r1
            if (r3 == 0) goto L7a
            if (r3 == r5) goto L77
            r0 = 2
            if (r3 != r0) goto L7a
            r0 = 8388613(0x800005, float:1.175495E-38)
        L46:
            r1.setGravity(r0)
            r0 = 2131396563(0x7f0a87d3, float:1.841387E38)
            android.view.View r1 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r9, r0)
            r0 = 0
            int r0 = (r4 > r0 ? 1 : (r4 == r0 ? 0 : -1))
            if (r0 <= 0) goto L5c
            android.view.ViewGroup$LayoutParams r1 = r1.getLayoutParams()
            int r0 = (int) r4
            r1.width = r0
        L5c:
            X.1EHZ r0 = new X.1EHZ
            X.0VAn r3 = new X.0VAn
            r4 = 0
            r5 = 0
            r8 = 63
            r6 = r5
            r7 = r5
            r3.<init>(r4, r5, r6, r7, r8)
            r0.<init>(r3)
            r9.a = r0
            android.view.View r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r9, r2)
            com.ss.android.ugc.aweme.account.business.ui.AccountPrivacyView r0 = (com.ss.android.ugc.aweme.account.business.ui.AccountPrivacyView) r0
            r9.b = r0
            return
        L77:
            r0 = 17
            goto L46
        L7a:
            r0 = 8388611(0x800003, float:1.1754948E-38)
            goto L46
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.account.business.ui.AccountPrivacyProtocolComponent.<init>(android.content.Context, android.util.AttributeSet, int):void");
    }

    public final void D1(Fragment fragment, C797620VAn uiState, Function1<? super AbstractC797650VAq, Unit> intentHandler) {
        BaseAccountFlowFragment baseAccountFlowFragment;
        BaseAccountFlowFragment baseAccountFlowFragment2;
        String enterFrom;
        String enterMethod;
        String suggestMethod;
        BaseAccountFlowFragment baseAccountFlowFragment3;
        String panelType;
        BaseAccountFlowFragment baseAccountFlowFragment4;
        BaseAccountFlowFragment baseAccountFlowFragment5;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(uiState, "uiState");
        Intrinsics.checkNotNullParameter(intentHandler, "intentHandler");
        AccountPrivacyView accountPrivacyView = this.b;
        boolean z = fragment instanceof BaseAccountFlowFragment;
        if (z) {
            baseAccountFlowFragment = (BaseAccountFlowFragment) fragment;
        } else {
            baseAccountFlowFragment = null;
        }
        accountPrivacyView.LIZJ(baseAccountFlowFragment);
        this.b.setVisibility(0);
        this.b.setChecked(uiState.LIZ);
        Spannable spannable = uiState.LIZIZ;
        if (spannable != null) {
            this.b.setPrivacySpannable(spannable);
        }
        AccountPrivacyView accountPrivacyView2 = this.b;
        Pair[] pairArr = new Pair[4];
        if (z) {
            baseAccountFlowFragment2 = (BaseAccountFlowFragment) fragment;
        } else {
            baseAccountFlowFragment2 = null;
        }
        String str = "";
        if (baseAccountFlowFragment2 == null || (enterFrom = baseAccountFlowFragment2.getEnterFrom()) == null) {
            enterFrom = "";
        }
        pairArr[0] = TuplesKt.to("enter_from", enterFrom);
        if (!z || (baseAccountFlowFragment5 = (BaseAccountFlowFragment) fragment) == null || (enterMethod = baseAccountFlowFragment5.getEnterMethod()) == null) {
            enterMethod = "";
        }
        pairArr[1] = TuplesKt.to("enter_method", enterMethod);
        if (!z || (baseAccountFlowFragment4 = (BaseAccountFlowFragment) fragment) == null || (suggestMethod = baseAccountFlowFragment4.getSuggestMethod()) == null) {
            suggestMethod = "";
        }
        pairArr[2] = TuplesKt.to("login_suggest_method", suggestMethod);
        if (z && (baseAccountFlowFragment3 = (BaseAccountFlowFragment) fragment) != null && (panelType = baseAccountFlowFragment3.getPanelType()) != null) {
            str = panelType;
        }
        pairArr[3] = TuplesKt.to("login_panel_type", str);
        AccountPrivacyView.LJIIIIZZ(accountPrivacyView2, MapsKt__MapsKt.hashMapOf(pairArr), uiState.LIZJ, null, 12);
        this.b.setOnCheckChangeListener(new ALambdaS903S0100000_19(intentHandler, (Function1<? super Function1<? super Boolean, Boolean>, Unit>) 360));
        this.b.setOnDialogDismissListener(new ALambdaS903S0100000_19(intentHandler, (Function1<? super Function1<? super Boolean, Boolean>, Unit>) 361));
        this.a.LIZJ(new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.account.business.ui.AccountPrivacyProtocolComponent$init$5
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C797620VAn) obj).LIZLLL;
            }
        }).observe(fragment, new C0BJK(new ALambdaS492S0200000_19(this, (AccountPrivacyProtocolComponent) intentHandler, (Function1<? super AbstractC797650VAq, Unit>) 67)));
        Boolean bool = uiState.LJFF;
        if (bool != null && bool.booleanValue()) {
            float f = 12;
            float f2 = (float) 8.5d;
            this.b.setPadding(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        }
    }
}
