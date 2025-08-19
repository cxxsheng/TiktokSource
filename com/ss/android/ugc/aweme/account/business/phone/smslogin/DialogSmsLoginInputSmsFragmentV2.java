package com.ss.android.ugc.aweme.account.business.phone.smslogin;

import X.C0V8P;
import X.C0VB8;
import X.C0VD0;
import X.C0VGM;
import X.C0XDY;
import X.C19839812d7;
import X.InterfaceC19840012d9;
import Y.ACListenerS43S0100000_6;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.view.Window;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.business.ui.AccountCountDownView;
import com.ss.android.ugc.aweme.account.business.ui.AccountHeaderView;
import com.ss.android.ugc.aweme.account.business.ui.AccountPhoneSmsView;
import com.ss.android.ugc.aweme.account.business.ui.AccountPhoneSmsViewV2;
import com.ss.android.ugc.aweme.account.ui.dialog.LoginGuideThemeUiManager;
import com.ss.android.ugc.aweme.account.utils.PhoneNumberUtil;
import com.ss.android.ugc.aweme.base.utils.KeyboardUtils;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.AFLambdaS377S0000000_19;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes13.dex */
public final class DialogSmsLoginInputSmsFragmentV2 extends BaseSmsLoginInputSmsLogic {
    public View g1;
    public boolean p1;
    public Map<Integer, View> b1 = new LinkedHashMap();
    public final C0V8P u1 = new InterfaceC19840012d9() { // from class: X.0V8P
        @Override // X.InterfaceC19840012d9
        public final void LIZ(int i) {
            View view;
            if (this.LIZ.getView() == null) {
                return;
            }
            int screenHeight = UIUtils.getScreenHeight(this.LIZ.getContext());
            Intrinsics.checkNotNull(this.LIZ.getView());
            float f = -RangesKt___RangesKt.coerceAtMost(i, (screenHeight - r0.getHeight()) - DuxUnitExtensionKt.dp2px(100));
            if (f <= 0.0f && (view = this.LIZ.getView()) != null) {
                view.setTranslationY(f);
            }
        }
    };
    public final boolean v1 = true;

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final String getFragmentName() {
        return "DialogSmsLoginInputSmsFragment";
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final int getLayout() {
        return R.layout.__res_0x7f0d0395;
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final String getPanelType() {
        return "halfscreen";
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/account/business/phone/smslogin/DialogSmsLoginInputSmsFragmentV2";
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "DialogSmsLoginInputSmsFragmentV2";
    }

    @Override // com.ss.android.ugc.aweme.account.business.phone.smslogin.BaseSmsLoginInputSmsLogic
    public final boolean cW() {
        return this.v1;
    }

    @Override // com.ss.android.ugc.aweme.account.business.phone.smslogin.BaseSmsLoginInputSmsLogic, com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final void _$_clearFindViewByIdCache() {
        this.b1.clear();
    }

    @Override // X.InterfaceC798150VCo
    public final C0VD0 AC() {
        return new C0VD0(R.id.theme_background_image, R.id._0f5_res_0x7f0aac5a, R.id.login, R.id.title, R.id.e88, 96);
    }

    @Override // com.ss.android.ugc.aweme.account.business.phone.smslogin.BaseSmsLoginInputSmsLogic, com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
        Window window;
        super.onDestroyView();
        FragmentActivity activity = getActivity();
        if (activity != null && (window = activity.getWindow()) != null) {
            viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = null;
        }
        ViewGroup viewGroup = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
        if (viewGroup != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, this.g1);
        }
        C19839812d7.LIZLLL(null, this.u1);
        _$_clearFindViewByIdCache();
    }

    @Override // com.ss.android.ugc.aweme.account.business.phone.smslogin.BaseSmsLoginInputSmsLogic, com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        Window window;
        super.onCreate(bundle);
        FragmentActivity activity = getActivity();
        if (activity != null && (window = activity.getWindow()) != null) {
            window.setSoftInputMode(18);
        }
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
        accountPhoneSmsViewV2.T1(this, new C0VGM(0), AFLambdaS377S0000000_19.get$arr$(212));
    }

    @Override // com.ss.android.ugc.aweme.account.business.phone.smslogin.BaseSmsLoginInputSmsLogic, com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
        ViewGroup viewGroup;
        Window window;
        AccountCountDownView countDownView;
        DmtTextView actionView;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        AccountPhoneSmsView accountPhoneSmsView = this.N;
        if (accountPhoneSmsView != null && (countDownView = accountPhoneSmsView.getCountDownView()) != null && (actionView = countDownView.getActionView()) != null) {
            actionView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(requireContext(), R.color.__res_0x7f0601f4));
        }
        KeyboardUtils.LIZ(this, view, new C0XDY() { // from class: X.0V8M
            @Override // X.C0XDY
            public final void onHide() {
                this.LIZ.p1 = false;
            }

            @Override // X.C0XDY
            public final void onShow() {
                this.LIZ.p1 = true;
            }
        });
        FragmentActivity activity = getActivity();
        Window window2 = null;
        if (activity != null && (window = activity.getWindow()) != null) {
            viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = null;
        }
        if ((viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView instanceof ViewGroup) && (viewGroup = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView) != null) {
            View view2 = new View(getContext());
            view2.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#56000000"));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view2, new ACListenerS43S0100000_6(this, 393));
            this.g1 = view2;
            viewGroup.addView(view2, 0, new ViewGroup.MarginLayoutParams(-1, -1));
        }
        FragmentActivity activity2 = getActivity();
        if (activity2 != null) {
            window2 = activity2.getWindow();
        }
        C19839812d7.LIZJ(window2, this.u1, view);
        LoginGuideThemeUiManager loginGuideThemeUiManager = LoginGuideThemeUiManager.LIZ;
        View view_$_findCachedViewById = _$_findCachedViewById(R.id.d0e);
        View viewInflate = ((ViewStub) _$_findCachedViewById(R.id._0f5_res_0x7f0aac5a)).inflate();
        Intrinsics.checkNotNull(viewInflate, "null cannot be cast to non-null type com.bytedance.lighten.loader.SmartImageView");
        SmartImageView smartImageView = (SmartImageView) viewInflate;
        SmartImageView smartImageView2 = (SmartImageView) _$_findCachedViewById(R.id.theme_background_image);
        AccountHeaderView accountHeaderView = this.A;
        TextView textView = (TextView) _$_findCachedViewById(R.id.title);
        Bundle arguments = getArguments();
        if (arguments == null) {
            arguments = new Bundle();
        }
        loginGuideThemeUiManager.LIZLLL(view_$_findCachedViewById, smartImageView, smartImageView2, accountHeaderView, textView, null, null, arguments);
    }

    @Override // com.ss.android.ugc.aweme.account.business.phone.smslogin.BaseSmsLoginInputSmsLogic
    public final void kW(DmtTextView textView, FragmentActivity activity, PhoneNumberUtil.PhoneNumber phone) {
        boolean z;
        String strRelease;
        Intrinsics.checkNotNullParameter(textView, "textView");
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(phone, "phone");
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(activity, R.color.__res_0x7f06174f);
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor22 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(activity, R.color.TextReverse);
        String str = this.f8431Y;
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (z && !dW()) {
            String strValueOf = String.valueOf(phone.getNationalNumber());
            if (phone.getCountryCode() == 86 && strValueOf.length() == 11) {
                C0VB8 c0vb8 = this.R;
                if (c0vb8 != null && c0vb8.c) {
                    strValueOf = PhoneNumberUtil.LJFF(phone);
                }
                StringBuilder sb = new StringBuilder(strValueOf);
                sb.insert(3, " ");
                sb.insert(8, " ");
                strValueOf = sb.toString();
                Intrinsics.checkNotNullExpressionValue(strValueOf, "toString(...)");
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(" +");
            sb2.append(phone.getCountryCode());
            sb2.append(' ');
            sb2.append(strValueOf);
            strRelease = StringBuilderCache.release(sb2);
        } else {
            String str2 = this.f8431Y;
            if (str2 != null && StringsKt__StringsJVMKt.startsWith$default(str2, "+", false, 2, null)) {
                strRelease = this.f8431Y;
            } else {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append(" +86 ");
                sb3.append(this.f8431Y);
                strRelease = StringBuilderCache.release(sb3);
            }
        }
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("短信已发送至");
        sb4.append(strRelease);
        String strRelease2 = StringBuilderCache.release(sb4);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(strRelease2);
        spannableStringBuilder.setSpan(new ForegroundColorSpan(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2), 0, 6, 33);
        spannableStringBuilder.setSpan(new ForegroundColorSpan(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor22), 6, strRelease2.length(), 33);
        spannableStringBuilder.setSpan(new StyleSpan(1), 6, strRelease2.length(), 33);
        spannableStringBuilder.setSpan(new AbsoluteSizeSpan(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(2, 17, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), 6, strRelease2.length(), 33);
        textView.setText(spannableStringBuilder);
    }
}
