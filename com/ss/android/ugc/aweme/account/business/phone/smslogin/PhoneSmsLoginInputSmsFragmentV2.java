package com.ss.android.ugc.aweme.account.business.phone.smslogin;

import X.C0V8G;
import X.C0VD0;
import X.C0VGM;
import X.C0VLE;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.business.qrcode.paddialog.QrCodeLoginPadFragment;
import com.ss.android.ugc.aweme.account.business.ui.AccountCountDownView;
import com.ss.android.ugc.aweme.account.business.ui.AccountPhoneSmsView;
import com.ss.android.ugc.aweme.account.business.ui.AccountPhoneSmsViewV2;
import com.ss.android.ugc.aweme.account.utils.PhoneNumberUtil;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.AFLambdaS377S0000000_19;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes13.dex */
public class PhoneSmsLoginInputSmsFragmentV2 extends BaseSmsLoginInputSmsLogic {
    public Map<Integer, View> b1 = new LinkedHashMap();
    public final boolean g1 = true;

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final String getFragmentName() {
        return "PhoneSmsLoginInputSmsFragment";
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final int getLayout() {
        return R.layout.__res_0x7f0d03a9;
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/account/business/phone/smslogin/PhoneSmsLoginInputSmsFragmentV2";
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "PhoneSmsLoginInputSmsFragmentV2";
    }

    @Override // com.ss.android.ugc.aweme.account.business.phone.smslogin.BaseSmsLoginInputSmsLogic
    public final boolean cW() {
        return this.g1;
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final View AV() {
        return _$_findCachedViewById(R.id.l5z);
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final Integer HV() {
        return Integer.valueOf(R.string.__res_0x7f1154a1);
    }

    @Override // com.ss.android.ugc.aweme.account.business.phone.smslogin.BaseSmsLoginInputSmsLogic, com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final void _$_clearFindViewByIdCache() {
        this.b1.clear();
    }

    @Override // com.ss.android.ugc.aweme.account.business.phone.smslogin.BaseSmsLoginInputSmsLogic, com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment, X.C0VDD
    public final void HF() {
        super.HF();
        _$_findCachedViewById(R.id.root_view).setImportantForAccessibility(1);
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment, X.C0VDD
    public final void Rz() {
        super.Rz();
        _$_findCachedViewById(R.id.root_view).setImportantForAccessibility(2);
    }

    @Override // X.InterfaceC798150VCo
    public final C0VD0 AC() {
        return new C0VD0(R.id.theme_background_image, R.id._0f5_res_0x7f0aac5a, 0, 0, 0, 124);
    }

    @Override // com.ss.android.ugc.aweme.account.business.phone.smslogin.BaseSmsLoginInputSmsLogic, com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final View _$_findCachedViewById(int i) {
        if (this.b1 == null) {
            this.b1 = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.b1.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            View view = getView();
            if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, i)) != null) {
                this.b1.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    @Override // com.ss.android.ugc.aweme.account.business.phone.smslogin.BaseSmsLoginInputSmsLogic
    public final void initView(View root) {
        Intrinsics.checkNotNullParameter(root, "root");
        super.initView(root);
        AccountPhoneSmsView accountPhoneSmsView = this.N;
        Intrinsics.checkNotNull(accountPhoneSmsView, "null cannot be cast to non-null type com.ss.android.ugc.aweme.account.business.ui.AccountPhoneSmsViewV2");
        AccountPhoneSmsViewV2 accountPhoneSmsViewV2 = (AccountPhoneSmsViewV2) accountPhoneSmsView;
        accountPhoneSmsViewV2.setCountdownViewDelegate((AccountCountDownView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(root, R.id.e9w));
        accountPhoneSmsViewV2.T1(this, new C0VGM(0), AFLambdaS377S0000000_19.get$arr$(214));
    }

    @Override // com.ss.android.ugc.aweme.account.business.phone.smslogin.BaseSmsLoginInputSmsLogic, com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        ViewGroup.LayoutParams layoutParams;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        ViewGroup.LayoutParams layoutParams2;
        ViewGroup.MarginLayoutParams marginLayoutParams2;
        ViewGroup.LayoutParams layoutParams3;
        Integer numValueOf;
        ViewGroup.MarginLayoutParams marginLayoutParams3;
        ViewGroup.LayoutParams layoutParams4;
        ViewGroup.MarginLayoutParams marginLayoutParams4;
        AccountCountDownView countDownView;
        DmtTextView actionView;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        AccountPhoneSmsView accountPhoneSmsView = this.N;
        if (accountPhoneSmsView != null && (countDownView = accountPhoneSmsView.getCountDownView()) != null && (actionView = countDownView.getActionView()) != null) {
            actionView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(requireContext(), R.color.__res_0x7f0601f4));
        }
        if (BV().LIZ()) {
            if (this instanceof QrCodeLoginPadFragment) {
                View view_$_findCachedViewById = _$_findCachedViewById(R.id.title);
                if (view_$_findCachedViewById != null) {
                    layoutParams4 = view_$_findCachedViewById.getLayoutParams();
                } else {
                    layoutParams4 = null;
                }
                if ((layoutParams4 instanceof ConstraintLayout.LayoutParams) && (marginLayoutParams4 = (ViewGroup.MarginLayoutParams) layoutParams4) != null) {
                    marginLayoutParams4.topMargin = BV().LIZLLL(getActivity()) + MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 32, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                }
            } else if (C0V8G.LIZJ(this)) {
                View view_$_findCachedViewById2 = _$_findCachedViewById(R.id.title);
                if (view_$_findCachedViewById2 != null) {
                    layoutParams2 = view_$_findCachedViewById2.getLayoutParams();
                } else {
                    layoutParams2 = null;
                }
                if ((layoutParams2 instanceof ConstraintLayout.LayoutParams) && (marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams2) != null) {
                    marginLayoutParams2.topMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 104, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                }
            } else {
                View view_$_findCachedViewById3 = _$_findCachedViewById(R.id.title);
                if (view_$_findCachedViewById3 != null) {
                    layoutParams = view_$_findCachedViewById3.getLayoutParams();
                } else {
                    layoutParams = null;
                }
                if ((layoutParams instanceof ConstraintLayout.LayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                    marginLayoutParams.topMargin = BV().LIZLLL(getActivity()) + MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 16, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                }
            }
            C0VLE c0vle = this.G;
            if (c0vle != null) {
                View view_$_findCachedViewById4 = _$_findCachedViewById(R.id.title);
                if (view_$_findCachedViewById4 != null) {
                    layoutParams3 = view_$_findCachedViewById4.getLayoutParams();
                } else {
                    layoutParams3 = null;
                }
                if ((layoutParams3 instanceof ConstraintLayout.LayoutParams) && (marginLayoutParams3 = (ViewGroup.MarginLayoutParams) layoutParams3) != null) {
                    numValueOf = Integer.valueOf(marginLayoutParams3.topMargin);
                } else {
                    numValueOf = null;
                }
                c0vle.LIZJ(numValueOf, null);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.account.business.phone.smslogin.BaseSmsLoginInputSmsLogic
    public final void kW(DmtTextView textView, FragmentActivity activity, PhoneNumberUtil.PhoneNumber phone) {
        Intrinsics.checkNotNullParameter(textView, "textView");
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(phone, "phone");
        textView.setText(aW("短信已发送至", activity, phone, true));
    }
}
