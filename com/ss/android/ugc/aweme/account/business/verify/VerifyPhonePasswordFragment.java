package com.ss.android.ugc.aweme.account.business.verify;

import X.C0V8G;
import X.C0VB6;
import X.C0VB8;
import X.C796060V4n;
import X.C798560VEd;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS56S0100000_19;
import android.os.Bundle;
import android.text.Editable;
import android.view.KeyEvent;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatEditText;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment;
import com.ss.android.ugc.aweme.account.business.common.Step;
import com.ss.android.ugc.aweme.account.business.ui.AccountPhoneNumberInputView;
import com.ss.android.ugc.aweme.account.business.ui.AccountPrivacyView;
import com.ss.android.ugc.aweme.account.business.ui.DuxAccountActionButton;
import com.ss.android.ugc.aweme.account.business.ui.LeftAreaType;
import com.ss.android.ugc.aweme.account.business.ui.RightAreaType;
import com.ss.android.ugc.aweme.account.business.verify.VerifyPhonePasswordFragment;
import com.ss.android.ugc.aweme.account.utils.PhoneNumberUtil;
import com.ss.android.ugc.aweme.base.utils.KeyboardUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.internal.ALambdaS903S0100000_19;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes13.dex */
public final class VerifyPhonePasswordFragment extends BaseAccountFlowFragment implements View.OnFocusChangeListener {
    public Map<Integer, View> L = new LinkedHashMap();
    public C0VB8 M;

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final String getFragmentName() {
        return "VerifyPhonePasswordFragment";
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final int getLayout() {
        return R.layout.__res_0x7f0d03af;
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/account/business/verify/VerifyPhonePasswordFragment";
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "VerifyPhonePasswordFragment";
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final boolean onBackPressed() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final View AV() {
        return _$_findCachedViewById(R.id.s_p_res_0x7f0a7f12);
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final void _$_clearFindViewByIdCache() {
        this.L.clear();
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final Pair<LeftAreaType, RightAreaType> SV() {
        return new Pair<>(LeftAreaType.CLOSE, RightAreaType.NONE);
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final String VV() {
        return String.valueOf(Step.VERIFY_PHONE_PASSWORD.getValue());
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment, androidx.fragment.app.Fragment
    public final void onPause() throws NoSuchMethodException, SecurityException {
        super.onPause();
        _$_findCachedViewById(R.id.s4w).setOnFocusChangeListener(null);
        KeyboardUtils.dismissKeyboard(_$_findCachedViewById(R.id.s_j_res_0x7f0a7f0c));
        KeyboardUtils.dismissKeyboard(_$_findCachedViewById(R.id.s4w));
    }

    @Override // androidx.fragment.app.Fragment
    public final void onStart() {
        super.onStart();
        ((AccountPhoneNumberInputView) _$_findCachedViewById(R.id.s_p_res_0x7f0a7f12)).setPhoneNumberWatcher(new C0VB6() { // from class: X.0V59
            @Override // X.C0VB6
            public final void LIZ(PhoneNumberUtil.PhoneNumber phoneNumber, int i) {
                MediatorLiveData<PhoneNumberUtil.PhoneNumber> mediatorLiveData;
                C0VB8 c0vb8 = this.LIZ.M;
                if (c0vb8 != null && (mediatorLiveData = c0vb8.a) != null) {
                    mediatorLiveData.setValue(phoneNumber);
                }
                boolean z = false;
                if (phoneNumber.getNationalNumber() > 0 && String.valueOf(((AppCompatEditText) this.LIZ._$_findCachedViewById(R.id.s4w)).getText()).length() > 0) {
                    z = true;
                }
                ((DuxAccountActionButton) this.LIZ._$_findCachedViewById(R.id.login)).setEnabled(z);
            }
        });
    }

    @Override // androidx.fragment.app.Fragment
    public final void onStop() {
        super.onStop();
        ((AccountPhoneNumberInputView) _$_findCachedViewById(R.id.s_p_res_0x7f0a7f12)).setPhoneNumberWatcher(null);
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment, androidx.fragment.app.Fragment
    public final void onResume() throws NoSuchMethodException, SecurityException {
        super.onResume();
        if (C0V8G.LIZ(this)) {
            TimonTransmit.android_view_View_postDelayed(_$_findCachedViewById(R.id.root_view), new Runnable() { // from class: X.0V5A
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    AppCompatEditText appCompatEditText;
                    if (this.a.MV() && (appCompatEditText = (AppCompatEditText) this.a._$_findCachedViewById(R.id.s_j_res_0x7f0a7f0c)) != null) {
                        VerifyPhonePasswordFragment verifyPhonePasswordFragment = this.a;
                        if (String.valueOf(appCompatEditText.getText()).length() == 0) {
                            appCompatEditText.requestFocus();
                            KeyboardUtils.openKeyboardImplicit(appCompatEditText);
                        } else {
                            verifyPhonePasswordFragment._$_findCachedViewById(R.id.s4w).requestFocus();
                            KeyboardUtils.openKeyboardImplicit(verifyPhonePasswordFragment._$_findCachedViewById(R.id.s4w));
                        }
                    }
                }
            }, 500L);
        }
        _$_findCachedViewById(R.id.s4w).setOnFocusChangeListener(this);
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final void showErrorToast(String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        TextView textView = (TextView) _$_findCachedViewById(R.id.hv7);
        if (textView != null) {
            textView.setText(message);
        }
        View view_$_findCachedViewById = _$_findCachedViewById(R.id.hv7);
        if (view_$_findCachedViewById != null) {
            view_$_findCachedViewById.setVisibility(0);
        }
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final View _$_findCachedViewById(int i) {
        if (this.L == null) {
            this.L = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.L.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            View view = getView();
            if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, i)) != null) {
                this.L.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    @Override // android.view.View.OnFocusChangeListener
    public final void onFocusChange(View view, boolean z) {
        String string;
        View view_$_findCachedViewById = _$_findCachedViewById(R.id.s4m);
        Editable text = ((AppCompatEditText) _$_findCachedViewById(R.id.s4w)).getText();
        int i = 0;
        if (text == null || (string = text.toString()) == null || string.length() <= 0 || !z) {
            i = 8;
        }
        view_$_findCachedViewById.setVisibility(i);
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        FragmentActivity activity = getActivity();
        if (activity != null) {
            this.M = (C0VB8) ViewModelProviders.of(activity).get(C0VB8.class);
        }
        _$_findCachedViewById(R.id.ip6).setVisibility(8);
        _$_findCachedViewById(R.id.uom).setVisibility(8);
        AccountPrivacyView accountPrivacyView = (AccountPrivacyView) _$_findCachedViewById(R.id.uom);
        if (accountPrivacyView != null) {
            accountPrivacyView.LIZJ(this);
        }
        ((TextView) _$_findCachedViewById(R.id.title)).setText(getString(R.string.__res_0x7f11b671));
        C798560VEd.LIZ((AppCompatTextView) _$_findCachedViewById(R.id.title));
        ((DuxAccountActionButton) _$_findCachedViewById(R.id.login)).LJ(getString(R.string.__res_0x7f1130a6), getString(R.string.__res_0x7f11854f), null);
        TextView textView = (TextView) _$_findCachedViewById(R.id.s4w);
        C796060V4n c796060V4n = new C796060V4n();
        c796060V4n.a = new ALambdaS903S0100000_19(this, 377);
        textView.addTextChangedListener(c796060V4n);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.login), new ACListenerS56S0100000_19(this, 35));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.root_view), new ACListenerS40S0100000_2(this, 1346));
        ((DuxAccountActionButton) _$_findCachedViewById(R.id.login)).setEnabled(false);
        TextView textView2 = (TextView) _$_findCachedViewById(R.id.s4w);
        C796060V4n c796060V4n2 = new C796060V4n();
        c796060V4n2.a = new ALambdaS903S0100000_19(this, 378);
        textView2.addTextChangedListener(c796060V4n2);
        ((TextView) _$_findCachedViewById(R.id.s_j_res_0x7f0a7f0c)).setImeOptions(5);
        ((TextView) _$_findCachedViewById(R.id.s4w)).setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: X.0V5C
            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView3, int i, KeyEvent keyEvent) {
                return this.a._$_findCachedViewById(R.id.login).performClick();
            }
        });
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.s4m), new ACListenerS40S0100000_2(this, 1347));
        _$_findCachedViewById(R.id.s4w).setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: X.0V5B
            /* JADX WARN: Removed duplicated region for block: B:10:0x0027  */
            @Override // android.view.View.OnFocusChangeListener
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void onFocusChange(android.view.View r4, boolean r5) {
                /*
                    r3 = this;
                    com.ss.android.ugc.aweme.account.business.verify.VerifyPhonePasswordFragment r1 = r3.a
                    r0 = 2131393974(0x7f0a7db6, float:1.840862E38)
                    android.view.View r2 = r1._$_findCachedViewById(r0)
                    if (r5 == 0) goto L27
                    com.ss.android.ugc.aweme.account.business.verify.VerifyPhonePasswordFragment r1 = r3.a
                    r0 = 2131393984(0x7f0a7dc0, float:1.840864E38)
                    android.view.View r0 = r1._$_findCachedViewById(r0)
                    androidx.appcompat.widget.AppCompatEditText r0 = (androidx.appcompat.widget.AppCompatEditText) r0
                    android.text.Editable r0 = r0.getText()
                    r1 = 0
                    if (r0 == 0) goto L27
                    int r0 = r0.length()
                    if (r0 <= 0) goto L27
                L23:
                    r2.setVisibility(r1)
                    return
                L27:
                    r1 = 8
                    goto L23
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C0V5B.onFocusChange(android.view.View, boolean):void");
            }
        });
    }
}
