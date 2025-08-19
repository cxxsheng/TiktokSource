package com.ss.android.ugc.aweme.account.business.password;

import X.C0VGI;
import X.C795650V2y;
import Y.ACListenerS43S0100000_6;
import Y.ACListenerS56S0100000_19;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.dux.forms.DuxFormEditText;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.toast.DuxToastV2;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment;
import com.ss.android.ugc.aweme.account.business.common.Step;
import com.ss.android.ugc.aweme.account.business.ui.AccountHeaderView;
import com.ss.android.ugc.aweme.account.business.ui.AccountPasswordInputView;
import com.ss.android.ugc.aweme.account.business.ui.DuxAccountActionButton;
import com.ss.android.ugc.aweme.account.business.ui.LeftAreaType;
import com.ss.android.ugc.aweme.account.business.ui.RightAreaType;
import com.ss.android.ugc.aweme.base.utils.KeyboardUtils;
import kotlin.Pair;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.ALambdaS850S0100000_19;
import kotlin.jvm.internal.ALambdaS903S0100000_19;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class AccountOverseasSetPasswordFragment extends BaseAccountFlowFragment {
    public boolean L;
    public boolean M;
    public DuxTextView N;

    /* renamed from: O, reason: collision with root package name */
    public DuxTextView f8404O;
    public AccountPasswordInputView P;
    public AccountPasswordInputView Q;
    public DuxTextView R;
    public DuxAccountActionButton S;
    public View T;

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final String getFragmentName() {
        return "AccountOverseasSetPasswordFragment";
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final int getLayout() {
        return R.layout.__res_0x7f0d03bc;
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/account/business/password/AccountOverseasSetPasswordFragment";
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "AccountOverseasSetPasswordFragment";
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class SetPasswordType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ SetPasswordType[] $VALUES;
        public static final SetPasswordType AFTER_LOGIN;
        public static final SetPasswordType FIND_PASSWORD;
        public final int value;

        public static EnumEntries<SetPasswordType> getEntries() {
            return $ENTRIES;
        }

        public final int getValue() {
            return this.value;
        }

        public static SetPasswordType[] values() {
            return (SetPasswordType[]) $VALUES.clone();
        }

        static {
            SetPasswordType setPasswordType = new SetPasswordType("AFTER_LOGIN", 0, 0);
            AFTER_LOGIN = setPasswordType;
            SetPasswordType setPasswordType2 = new SetPasswordType("FIND_PASSWORD", 1, 1);
            FIND_PASSWORD = setPasswordType2;
            SetPasswordType[] setPasswordTypeArr = {setPasswordType, setPasswordType2};
            $VALUES = setPasswordTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(setPasswordTypeArr);
        }

        public static SetPasswordType valueOf(String str) {
            return (SetPasswordType) Enum.valueOf(SetPasswordType.class, str);
        }

        public SetPasswordType(String str, int i, int i2) {
            this.value = i2;
        }
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final String VV() {
        return String.valueOf(Step.EMAIL_SET_PASSWORD.getValue());
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final Pair<LeftAreaType, RightAreaType> SV() {
        if (getType() == SetPasswordType.AFTER_LOGIN.getValue()) {
            return new Pair<>(LeftAreaType.NONE, RightAreaType.SKIP);
        }
        return new Pair<>(LeftAreaType.BACK, RightAreaType.NONE);
    }

    public final String YV() {
        int type = getType();
        if (type == SetPasswordType.AFTER_LOGIN.getValue()) {
            return "email_register";
        }
        if (type == SetPasswordType.FIND_PASSWORD.getValue()) {
            return "email_password_recovery";
        }
        return "";
    }

    public final String getMobType() {
        int type = getType();
        if (type == SetPasswordType.AFTER_LOGIN.getValue()) {
            return "initial";
        }
        if (type == SetPasswordType.FIND_PASSWORD.getValue()) {
            return "reset";
        }
        return "";
    }

    public final int getType() {
        Bundle arguments = getArguments();
        if (arguments != null) {
            return arguments.getInt("set_password_type", SetPasswordType.AFTER_LOGIN.getValue());
        }
        return SetPasswordType.AFTER_LOGIN.getValue();
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        Bundle arguments = getArguments();
        if (arguments != null) {
            arguments.remove("set_password_type");
        }
        Bundle arguments2 = getArguments();
        if (arguments2 != null) {
            arguments2.remove("email_find_password_ticket");
        }
        super.onDestroyView();
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment, androidx.fragment.app.Fragment
    public final void onPause() throws NoSuchMethodException, SecurityException {
        DuxFormEditText passwordEditText;
        super.onPause();
        AccountPasswordInputView accountPasswordInputView = this.P;
        if (accountPasswordInputView != null) {
            passwordEditText = accountPasswordInputView.getPasswordEditText();
        } else {
            passwordEditText = null;
        }
        KeyboardUtils.dismissKeyboard(passwordEditText);
    }

    public final void ZV() {
        String string;
        boolean z;
        DuxAccountActionButton duxAccountActionButton = this.S;
        if (duxAccountActionButton != null) {
            if (this.L && this.M) {
                z = true;
            } else {
                z = false;
            }
            duxAccountActionButton.setEnabled(z);
        }
        DuxAccountActionButton duxAccountActionButton2 = this.S;
        if (duxAccountActionButton2 != null) {
            if (!this.L) {
                string = getString(R.string.__res_0x7f116829);
            } else if (!this.M) {
                string = getString(R.string.__res_0x7f11682a);
            } else {
                string = "";
            }
            Intrinsics.checkNotNull(string);
            duxAccountActionButton2.setActionDisableToastText(string);
        }
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final void showErrorToast(String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        DuxTextView duxTextView = this.R;
        if (duxTextView != null) {
            duxTextView.setText(message);
            ViewExtensionsKt.LJIIIIZZ(duxTextView);
            duxTextView.announceForAccessibility(message);
        }
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        String string;
        DuxFormEditText passwordEditText;
        DuxFormEditText passwordEditText2;
        DuxTextView duxTextView;
        DuxTextView duxTextView2;
        DuxTextView skipView;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        this.N = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.title);
        this.f8404O = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.uvg);
        this.P = (AccountPasswordInputView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.s4x);
        this.Q = (AccountPasswordInputView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.s4y);
        this.R = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.hv9);
        this.S = (DuxAccountActionButton) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.iqu);
        this.T = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.root_view);
        if (getType() == SetPasswordType.AFTER_LOGIN.getValue()) {
            AccountHeaderView accountHeaderView = this.A;
            if (accountHeaderView != null) {
                accountHeaderView.setInterceptRightClick(new ALambdaS850S0100000_19(this, 221));
            }
            AccountHeaderView accountHeaderView2 = this.A;
            if (accountHeaderView2 != null && (skipView = accountHeaderView2.getSkipView()) != null) {
                skipView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(view.getContext(), R.color.__res_0x7f06174e));
            }
        }
        View view2 = this.T;
        if (view2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view2, new ACListenerS43S0100000_6(this, 386));
        }
        Bundle arguments = getArguments();
        String string2 = null;
        if (arguments != null) {
            string = arguments.getString("set_password_title");
        } else {
            string = null;
        }
        Bundle arguments2 = getArguments();
        if (arguments2 != null) {
            string2 = arguments2.getString("set_password_sub_title");
        }
        if (string != null && string.length() != 0 && (duxTextView2 = this.N) != null) {
            duxTextView2.setText(string);
        }
        if (string2 != null && string2.length() != 0 && (duxTextView = this.f8404O) != null) {
            duxTextView.setText(string2);
        }
        AccountPasswordInputView accountPasswordInputView = this.P;
        if (accountPasswordInputView != null) {
            String string3 = getString(R.string.__res_0x7f116825);
            Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
            accountPasswordInputView.D1(this, new C0VGI(string3, 23), new ALambdaS903S0100000_19(this, 180));
        }
        AccountPasswordInputView accountPasswordInputView2 = this.P;
        if (accountPasswordInputView2 != null && (passwordEditText2 = accountPasswordInputView2.getPasswordEditText()) != null) {
            passwordEditText2.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: X.0V4p
                @Override // android.view.View.OnFocusChangeListener
                public final void onFocusChange(View view3, boolean z) {
                    AccountPasswordInputView accountPasswordInputView3 = this.a.P;
                    if (accountPasswordInputView3 != null) {
                        accountPasswordInputView3.H1(z);
                    }
                }
            });
        }
        AccountPasswordInputView accountPasswordInputView3 = this.Q;
        if (accountPasswordInputView3 != null) {
            String string4 = getString(R.string.__res_0x7f116826);
            Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
            accountPasswordInputView3.D1(this, new C0VGI(string4, 23), new ALambdaS903S0100000_19(this, 179));
        }
        AccountPasswordInputView accountPasswordInputView4 = this.Q;
        if (accountPasswordInputView4 != null && (passwordEditText = accountPasswordInputView4.getPasswordEditText()) != null) {
            passwordEditText.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: X.0V4K
                @Override // android.view.View.OnFocusChangeListener
                public final void onFocusChange(View view3, boolean z) {
                    String str;
                    DuxFormEditText passwordEditText3;
                    C1EHZ<C0VGI> uiStateDiffer;
                    C0VGI c0vgi;
                    AccountPasswordInputView accountPasswordInputView5 = this.a.P;
                    if (accountPasswordInputView5 != null && (uiStateDiffer = accountPasswordInputView5.getUiStateDiffer()) != null && (c0vgi = (C0VGI) uiStateDiffer.LIZ()) != null) {
                        str = c0vgi.LIZIZ;
                    } else {
                        str = null;
                    }
                    if (z && (str == null || str.length() == 0)) {
                        DuxToastV2 duxToastV2 = DuxToastV2.INSTANCE;
                        Context contextRequireContext = this.a.requireContext();
                        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
                        DuxToastV2.makeShowSystemToast$default(duxToastV2, contextRequireContext, "请先完成新密码输入", null, null, 0, false, null, false, 252, null);
                        AccountPasswordInputView accountPasswordInputView6 = this.a.P;
                        if (accountPasswordInputView6 != null && (passwordEditText3 = accountPasswordInputView6.getPasswordEditText()) != null) {
                            passwordEditText3.requestFocus();
                            KeyboardUtils.openKeyboardImplicit(passwordEditText3);
                        }
                        AccountPasswordInputView accountPasswordInputView7 = this.a.Q;
                        if (accountPasswordInputView7 != null) {
                            accountPasswordInputView7.H1(false);
                            return;
                        }
                        return;
                    }
                    AccountPasswordInputView accountPasswordInputView8 = this.a.Q;
                    if (accountPasswordInputView8 == null) {
                        return;
                    }
                    accountPasswordInputView8.H1(z);
                }
            });
        }
        DuxAccountActionButton duxAccountActionButton = this.S;
        if (duxAccountActionButton != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxAccountActionButton, new ACListenerS56S0100000_19(this, 13));
        }
        C795650V2y.LIZ(getEnterFrom(), getEnterMethod(), YV(), getMobType());
    }
}
