package com.ss.android.ugc.aweme.account.business.phone.maillogin;

import X.C0V5M;
import X.C0V8G;
import X.C0VA9;
import X.C564520LyJ;
import X.C793650Uy0;
import X.C796060V4n;
import X.C798560VEd;
import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.os.Bundle;
import android.text.Spannable;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.business.common.AccountSpannableFactory;
import com.ss.android.ugc.aweme.account.business.common.BaseAccountLoginFragment;
import com.ss.android.ugc.aweme.account.business.common.Step;
import com.ss.android.ugc.aweme.account.business.ui.AccountActionState;
import com.ss.android.ugc.aweme.account.business.ui.AccountHeaderView;
import com.ss.android.ugc.aweme.account.business.ui.AccountPrivacyView;
import com.ss.android.ugc.aweme.account.business.ui.DuxAccountActionButton;
import com.ss.android.ugc.aweme.base.utils.KeyboardUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxH;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS850S0100000_19;
import kotlin.jvm.internal.ALambdaS903S0100000_19;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes13.dex */
public abstract class BaseEmailPasswordLogic extends BaseAccountLoginFragment {
    public C0V5M T;
    public boolean U;
    public AccountPrivacyView V;
    public Map<Integer, View> R = new LinkedHashMap();
    public final Step S = Step.EMAIL_PASSWORD_LOGIN;
    public final Lazy W = LazyKt__LazyJVMKt.lazy(new ALambdaS850S0100000_19(this, 230));

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final String getSuggestMethod() {
        return "email_password";
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final boolean onBackPressed() {
        return false;
    }

    public boolean sW() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountLoginFragment
    public final Step aW() {
        return this.S;
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public void _$_clearFindViewByIdCache() {
        this.R.clear();
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountLoginFragment, com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountLoginFragment, com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment, androidx.fragment.app.Fragment
    public final void onPause() {
        super.onPause();
        oW();
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final String VV() {
        return String.valueOf(Step.EMAIL_PASSWORD_LOGIN.getValue());
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountLoginFragment
    public final DuxAccountActionButton gW() {
        return (DuxAccountActionButton) _$_findCachedViewById(R.id.login);
    }

    public EditText pW() {
        return (EditText) _$_findCachedViewById(R.id.s4w);
    }

    public Spannable rW() {
        Lazy lazy = AccountSpannableFactory.LIZ;
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        return AccountSpannableFactory.LIZIZ(contextRequireContext);
    }

    public final void oW() {
        KeyboardUtils.dismissKeyboard(_$_findCachedViewById(R.id.hlc));
        KeyboardUtils.dismissKeyboard(pW());
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountLoginFragment, com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment, androidx.fragment.app.Fragment
    public final void onResume() {
        View view_$_findCachedViewById;
        super.onResume();
        if (C0V8G.LIZIZ(this) && (view_$_findCachedViewById = _$_findCachedViewById(R.id.root_view)) != null) {
            TimonTransmit.android_view_View_postDelayed(view_$_findCachedViewById, new Runnable() { // from class: X.0V5J
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    MediatorLiveData<String> mediatorLiveData;
                    String value;
                    if (this.a.MV()) {
                        C0V5M c0v5m = this.a.T;
                        if (c0v5m != null && (mediatorLiveData = c0v5m.e) != null && (value = mediatorLiveData.getValue()) != null && value.length() != 0 && C0V5I.LJ(this.a)) {
                            EditText editTextPW = this.a.pW();
                            if (editTextPW != null) {
                                editTextPW.requestFocus();
                                KeyboardUtils.openKeyboardImplicit(editTextPW);
                                return;
                            }
                            return;
                        }
                        View view_$_findCachedViewById2 = this.a._$_findCachedViewById(R.id.hlc);
                        if (view_$_findCachedViewById2 == null) {
                            return;
                        }
                        view_$_findCachedViewById2.requestFocus();
                        KeyboardUtils.openKeyboardImplicit(view_$_findCachedViewById2);
                    }
                }
            }, 500L);
        }
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public View _$_findCachedViewById(int i) {
        if (this.R == null) {
            this.R = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.R.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            View view = getView();
            if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, i)) != null) {
                this.R.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final void showErrorToast(String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        this.U = false;
        DuxAccountActionButton duxAccountActionButton = (DuxAccountActionButton) _$_findCachedViewById(R.id.login);
        if (duxAccountActionButton != null) {
            duxAccountActionButton.setState(AccountActionState.NORMAL);
        }
        View view_$_findCachedViewById = _$_findCachedViewById(R.id.hv7);
        if (view_$_findCachedViewById != null) {
            view_$_findCachedViewById.setVisibility(0);
        }
        TextView textView = (TextView) _$_findCachedViewById(R.id.hv7);
        if (textView != null) {
            textView.setText(message);
        }
        TextView textView2 = (TextView) _$_findCachedViewById(R.id.hv7);
        if (textView2 != null) {
            C0VA9.LIZ(textView2, message);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void tW(boolean r4) {
        /*
            r3 = this;
            r0 = 2131393974(0x7f0a7db6, float:1.840862E38)
            android.view.View r2 = r3._$_findCachedViewById(r0)
            if (r2 == 0) goto L21
            if (r4 == 0) goto L22
            android.widget.EditText r0 = r3.pW()
            r1 = 0
            if (r0 == 0) goto L22
            android.text.Editable r0 = r0.getText()
            if (r0 == 0) goto L22
            int r0 = r0.length()
            if (r0 <= 0) goto L22
        L1e:
            r2.setVisibility(r1)
        L21:
            return
        L22:
            r1 = 8
            goto L1e
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.account.business.phone.maillogin.BaseEmailPasswordLogic.tW(boolean):void");
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final void UV(int i, String message) {
        boolean z;
        Intrinsics.checkNotNullParameter(message, "message");
        showErrorToast(message);
        if (i == 1467) {
            z = true;
        } else {
            z = false;
        }
        this.U = z;
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountLoginFragment, com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        String str;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        ((AccountPrivacyView) _$_findCachedViewById(R.id.uom)).LIZJ(this);
        _$_findCachedViewById(R.id.uom).setVisibility(0);
        this.V = (AccountPrivacyView) _$_findCachedViewById(R.id.uom);
        FragmentActivity activity = getActivity();
        if (activity != null) {
            this.T = (C0V5M) ViewModelProviders.of(activity).get(C0V5M.class);
            AccountPrivacyView accountPrivacyView = this.V;
            if (accountPrivacyView != null) {
                Lazy lazy = AccountSpannableFactory.LIZ;
                Context contextRequireContext = requireContext();
                Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
                accountPrivacyView.setPrivacySpannable(AccountSpannableFactory.LJ(contextRequireContext));
            }
            AccountPrivacyView accountPrivacyView2 = this.V;
            if (accountPrivacyView2 != null) {
                AccountPrivacyView.LJIIIIZZ(accountPrivacyView2, MapsKt__MapsKt.hashMapOf(TuplesKt.to("enter_from", getEnterFrom()), TuplesKt.to("enter_method", getEnterMethod()), TuplesKt.to("login_suggest_method", "email_password"), TuplesKt.to("login_panel_type", getPanelType())), rW(), null, 12);
            }
        }
        AccountHeaderView accountHeaderView = this.A;
        if (accountHeaderView != null) {
            accountHeaderView.setInterceptLeftClick(new ALambdaS850S0100000_19(this, 231));
        }
        View view_$_findCachedViewById = _$_findCachedViewById(R.id.p1b);
        if (view_$_findCachedViewById != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view_$_findCachedViewById, new ACListenerS40S0100000_2(this, 1279));
            C564520LyJ.LIZ(view_$_findCachedViewById);
        }
        DuxAccountActionButton duxAccountActionButton = (DuxAccountActionButton) _$_findCachedViewById(R.id.login);
        if (duxAccountActionButton != null) {
            duxAccountActionButton.setEnabled(false);
        }
        EditText editTextPW = pW();
        if (editTextPW != null) {
            C796060V4n c796060V4n = new C796060V4n();
            c796060V4n.a = new ALambdaS903S0100000_19(this, 214);
            editTextPW.addTextChangedListener(c796060V4n);
        }
        View view_$_findCachedViewById2 = _$_findCachedViewById(R.id.s4m);
        if (view_$_findCachedViewById2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view_$_findCachedViewById2, new ACListenerS40S0100000_2(this, 1285));
        }
        EditText editTextPW2 = pW();
        if (editTextPW2 != null) {
            editTextPW2.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: X.0V5U
                @Override // android.view.View.OnFocusChangeListener
                public final void onFocusChange(View view2, boolean z) {
                    this.a.tW(z);
                }
            });
        }
        TextView textView = (TextView) _$_findCachedViewById(R.id.hlc);
        if (textView != null) {
            C796060V4n c796060V4n2 = new C796060V4n();
            c796060V4n2.a = new ALambdaS903S0100000_19(this, 213);
            textView.addTextChangedListener(c796060V4n2);
        }
        View view_$_findCachedViewById3 = _$_findCachedViewById(R.id.hk__res_0x7f0a3506);
        if (view_$_findCachedViewById3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view_$_findCachedViewById3, new ACListenerS40S0100000_2(this, 1284));
        }
        View view_$_findCachedViewById4 = _$_findCachedViewById(R.id.hlc);
        if (view_$_findCachedViewById4 != null) {
            view_$_findCachedViewById4.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: X.0V5T
                /* JADX WARN: Removed duplicated region for block: B:13:0x002b  */
                @Override // android.view.View.OnFocusChangeListener
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void onFocusChange(android.view.View r4, boolean r5) {
                    /*
                        r3 = this;
                        com.ss.android.ugc.aweme.account.business.phone.maillogin.BaseEmailPasswordLogic r1 = r3.a
                        r0 = 2131375366(0x7f0a3506, float:1.8370878E38)
                        android.view.View r2 = r1._$_findCachedViewById(r0)
                        if (r2 == 0) goto L2a
                        if (r5 == 0) goto L2b
                        com.ss.android.ugc.aweme.account.business.phone.maillogin.BaseEmailPasswordLogic r1 = r3.a
                        r0 = 2131375370(0x7f0a350a, float:1.8370886E38)
                        android.view.View r0 = r1._$_findCachedViewById(r0)
                        androidx.appcompat.widget.AppCompatEditText r0 = (androidx.appcompat.widget.AppCompatEditText) r0
                        r1 = 0
                        if (r0 == 0) goto L2b
                        android.text.Editable r0 = r0.getText()
                        if (r0 == 0) goto L2b
                        int r0 = r0.length()
                        if (r0 <= 0) goto L2b
                    L27:
                        r2.setVisibility(r1)
                    L2a:
                        return
                    L2b:
                        r1 = 8
                        goto L27
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C0V5T.onFocusChange(android.view.View, boolean):void");
                }
            });
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.login), new ACListenerS40S0100000_2(this, OpenOptimizeTakePhotoMaxH.OPTION_H));
        C798560VEd.LIZ((AppCompatTextView) _$_findCachedViewById(R.id.title));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.root_view), new ACListenerS40S0100000_2(this, 1281));
        _$_findCachedViewById(R.id.root_view).setContentDescription(getString(R.string.__res_0x7f11085c));
        C564520LyJ.LIZ(_$_findCachedViewById(R.id.root_view));
        C793650Uy0 c793650Uy0 = new C793650Uy0();
        Pair[] pairArr = new Pair[2];
        pairArr[0] = TuplesKt.to("login_suggest_method", "email_password");
        if (sW()) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        pairArr[1] = TuplesKt.to("google_is_show", str);
        appendCommonParams(c793650Uy0, MapsKt__MapsKt.hashMapOf(pairArr));
        TrackerAttributionWrapper.mobClickHelperOnEventV3("login_notify", c793650Uy0.LIZ, "com.ss.android.ugc.aweme.account.business.phone.maillogin.BaseEmailPasswordLogic", "com.ss.android.ugc.aweme.account.business.phone.maillogin.BaseEmailPasswordLogic", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "0");
    }
}
