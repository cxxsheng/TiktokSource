package com.ss.android.ugc.aweme.account.business.password;

import X.C0VA9;
import X.C793650Uy0;
import X.C795650V2y;
import X.C796060V4n;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS56S0100000_19;
import android.os.Bundle;
import android.text.Editable;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatEditText;
import com.GlobalProxyLancet;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment;
import com.ss.android.ugc.aweme.account.business.common.Step;
import com.ss.android.ugc.aweme.account.business.ui.AccountHeaderView;
import com.ss.android.ugc.aweme.account.business.ui.DuxAccountActionButton;
import com.ss.android.ugc.aweme.account.business.ui.LeftAreaType;
import com.ss.android.ugc.aweme.account.business.ui.RightAreaType;
import com.ss.android.ugc.aweme.base.utils.KeyboardUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.jvm.internal.ALambdaS850S0100000_19;
import kotlin.jvm.internal.ALambdaS903S0100000_19;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class SetPasswordFragment extends BaseAccountFlowFragment {
    public static final /* synthetic */ int P = 0;
    public boolean M;
    public boolean N;
    public Map<Integer, View> L = new LinkedHashMap();

    /* renamed from: O, reason: collision with root package name */
    public final Lazy f8405O = LazyKt__LazyJVMKt.lazy(new ALambdaS850S0100000_19(this, 222));

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final String getFragmentName() {
        return "SetPasswordFragment";
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final int getLayout() {
        return R.layout.__res_0x7f0d03c0;
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/account/business/password/SetPasswordFragment";
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "SetPasswordFragment";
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
        return new Pair<>(LeftAreaType.NONE, RightAreaType.SKIP);
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final String VV() {
        return String.valueOf(Step.SET_PASSWORD.getValue());
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment, androidx.fragment.app.Fragment
    public final void onPause() throws NoSuchMethodException, SecurityException {
        super.onPause();
        KeyboardUtils.dismissKeyboard(_$_findCachedViewById(R.id.s4x));
    }

    public final String YV() {
        if (((Boolean) this.f8405O.getValue()).booleanValue()) {
            return "biz_account_register";
        }
        return "sub_account_register";
    }

    public final void ZV() {
        View view_$_findCachedViewById = _$_findCachedViewById(R.id.hv8);
        if (view_$_findCachedViewById != null) {
            ViewExtensionsKt.makeGone(view_$_findCachedViewById);
        }
        View view_$_findCachedViewById2 = _$_findCachedViewById(R.id.hv9);
        if (view_$_findCachedViewById2 != null) {
            ViewExtensionsKt.makeGone(view_$_findCachedViewById2);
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

    public final void aW(String str) {
        C793650Uy0 c793650Uy0 = new C793650Uy0();
        c793650Uy0.LJFF("enter_from", getEnterFrom());
        c793650Uy0.LJFF("enter_method", getEnterMethod());
        c793650Uy0.LJFF("click_type", str);
        c793650Uy0.LJFF("params_for_special", "uc_login");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("passport_sub_password_setting_click", c793650Uy0.LIZ, "com.ss.android.ugc.aweme.account.business.password.SetPasswordFragment", "com.ss.android.ugc.aweme.account.business.password.SetPasswordFragment", "mobClickBtn", "(Ljava/lang/String;)V", "0");
    }

    public final void dW(String str) {
        TextView textView = (TextView) _$_findCachedViewById(R.id.hv9);
        if (textView != null) {
            textView.setText(str);
        }
        View view_$_findCachedViewById = _$_findCachedViewById(R.id.hv9);
        if (view_$_findCachedViewById != null) {
            ViewExtensionsKt.LJIIIIZZ(view_$_findCachedViewById);
        }
        TextView textView2 = (TextView) _$_findCachedViewById(R.id.hv9);
        if (textView2 != null) {
            C0VA9.LIZ(textView2, str);
        }
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final void showErrorToast(String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        TextView textView = (TextView) _$_findCachedViewById(R.id.hv8);
        if (textView != null) {
            textView.setText(message);
        }
        View view_$_findCachedViewById = _$_findCachedViewById(R.id.hv8);
        if (view_$_findCachedViewById != null) {
            ViewExtensionsKt.LJIIIIZZ(view_$_findCachedViewById);
        }
        TextView textView2 = (TextView) _$_findCachedViewById(R.id.hv8);
        if (textView2 != null) {
            C0VA9.LIZ(textView2, message);
        }
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        _$_findCachedViewById(R.id.sza).setVisibility(8);
        if (((Boolean) this.f8405O.getValue()).booleanValue()) {
            ((TextView) _$_findCachedViewById(R.id.title)).setText(getString(R.string.__res_0x7f117afa));
            ((TextView) _$_findCachedViewById(R.id.zd9)).setText(getString(R.string.__res_0x7f1108e2));
        } else {
            ((TextView) _$_findCachedViewById(R.id.zd9)).setText(getString(R.string.__res_0x7f1108e1));
        }
        DuxAccountActionButton duxAccountActionButton = (DuxAccountActionButton) _$_findCachedViewById(R.id.iqu);
        if (duxAccountActionButton != null) {
            duxAccountActionButton.setEnabled(false);
        }
        AccountHeaderView accountHeaderView = this.A;
        if (accountHeaderView != null) {
            accountHeaderView.setInterceptRightClick(new ALambdaS850S0100000_19(this, 223));
        }
        TextView textView = (TextView) _$_findCachedViewById(R.id.s4x);
        C796060V4n c796060V4n = new C796060V4n();
        c796060V4n.a = new ALambdaS903S0100000_19(this, 185);
        textView.addTextChangedListener(c796060V4n);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.s4n), new ACListenerS40S0100000_2(this, 1276));
        _$_findCachedViewById(R.id.s4x).setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: X.0V3N
            /* JADX WARN: Removed duplicated region for block: B:24:0x0071  */
            @Override // android.view.View.OnFocusChangeListener
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void onFocusChange(android.view.View r5, boolean r6) {
                /*
                    r4 = this;
                    com.ss.android.ugc.aweme.account.business.password.SetPasswordFragment r1 = r4.a
                    r0 = 2131393975(0x7f0a7db7, float:1.8408621E38)
                    android.view.View r3 = r1._$_findCachedViewById(r0)
                    r2 = 2131393985(0x7f0a7dc1, float:1.8408642E38)
                    if (r3 == 0) goto L28
                    if (r6 == 0) goto L71
                    com.ss.android.ugc.aweme.account.business.password.SetPasswordFragment r0 = r4.a
                    android.view.View r0 = r0._$_findCachedViewById(r2)
                    androidx.appcompat.widget.AppCompatEditText r0 = (androidx.appcompat.widget.AppCompatEditText) r0
                    android.text.Editable r0 = r0.getText()
                    r1 = 0
                    if (r0 == 0) goto L71
                    int r0 = r0.length()
                    if (r0 <= 0) goto L71
                L25:
                    r3.setVisibility(r1)
                L28:
                    com.ss.android.ugc.aweme.account.business.password.SetPasswordFragment r0 = r4.a
                    android.view.View r0 = r0._$_findCachedViewById(r2)
                    androidx.appcompat.widget.AppCompatEditText r0 = (androidx.appcompat.widget.AppCompatEditText) r0
                    if (r0 == 0) goto L3e
                    android.text.Editable r0 = r0.getText()
                    if (r0 == 0) goto L3e
                    java.lang.String r2 = r0.toString()
                    if (r2 != 0) goto L40
                L3e:
                    java.lang.String r2 = ""
                L40:
                    if (r6 != 0) goto L87
                    boolean r0 = com.ss.android.ugc.aweme.utils.StringUtilsKt.isNonNullOrEmpty(r2)
                    if (r0 == 0) goto L87
                    com.ss.android.ugc.aweme.account.business.password.SetPasswordFragment r0 = r4.a
                    android.content.Context r0 = r0.getContext()
                    boolean r0 = com.bytedance.common.utility.NetworkUtils.isNetworkAvailable(r0)
                    if (r0 != 0) goto L74
                    java.lang.String r2 = "NetworkUnavailable"
                    X.C793990UyY.LIZ = r2
                    com.ss.android.ugc.aweme.account.log.AccountLoginAlogHelper$ALogLoginPart r1 = com.ss.android.ugc.aweme.account.log.AccountLoginAlogHelper.ALogLoginPart.PHONE_NUMBER_INVALID
                    com.ss.android.ugc.aweme.account.log.AccountLoginAlogHelper$ALogLoginMethod r0 = com.ss.android.ugc.aweme.account.log.AccountLoginAlogHelper.ALogLoginMethod.DEFAULT
                    com.ss.android.ugc.aweme.account.log.AccountLoginAlogHelper.LIZLLL(r2, r1)
                    com.ss.android.ugc.aweme.account.business.password.SetPasswordFragment r2 = r4.a
                    r0 = 2131845674(0x7f11622a, float:1.9324776E38)
                    java.lang.String r1 = r2.getString(r0)
                    java.lang.String r0 = "getString(...)"
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
                    r2.showErrorToast(r1)
                    return
                L71:
                    r1 = 8
                    goto L25
                L74:
                    com.ss.android.ugc.aweme.account.business.password.SetPasswordFragment r1 = r4.a
                    java.lang.String r0 = "fragment"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
                    X.0UzX r0 = new X.0UzX
                    r0.<init>(r1, r2)
                    X.0sOm r0 = com.ss.android.ugc.aweme.account.business.network.NetworkHelper.LJJIII(r1, r0)
                    r0.LJIIL()
                L87:
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C0V3N.onFocusChange(android.view.View, boolean):void");
            }
        });
        TextView textView2 = (TextView) _$_findCachedViewById(R.id.s4y);
        C796060V4n c796060V4n2 = new C796060V4n();
        c796060V4n2.a = new ALambdaS903S0100000_19(this, 186);
        textView2.addTextChangedListener(c796060V4n2);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.s4o), new ACListenerS40S0100000_2(this, 1277));
        _$_findCachedViewById(R.id.s4y).setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: X.05h1
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view2, boolean z) {
                Editable text;
                String string;
                int i;
                Editable text2;
                View view_$_findCachedViewById = this.a._$_findCachedViewById(R.id.s4o);
                if (view_$_findCachedViewById != null) {
                    if (z && (text2 = ((AppCompatEditText) this.a._$_findCachedViewById(R.id.s4y)).getText()) != null && text2.length() > 0) {
                        i = 0;
                    } else {
                        i = 8;
                    }
                    view_$_findCachedViewById.setVisibility(i);
                }
                if (z) {
                    AppCompatEditText appCompatEditText = (AppCompatEditText) this.a._$_findCachedViewById(R.id.s4x);
                    if (appCompatEditText == null || (text = appCompatEditText.getText()) == null || (string = text.toString()) == null || string.length() == 0) {
                        this.a._$_findCachedViewById(R.id.s4x).requestFocus();
                        this.a.showErrorToast("请先完成新密码输入");
                        KeyboardUtils.openKeyboardImplicit(this.a._$_findCachedViewById(R.id.s4x));
                    }
                }
            }
        });
        View view_$_findCachedViewById = _$_findCachedViewById(R.id.iqu);
        if (view_$_findCachedViewById != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view_$_findCachedViewById, new ACListenerS56S0100000_19(this, 11));
        }
        C793650Uy0 c793650Uy0 = new C793650Uy0();
        c793650Uy0.LJFF("enter_from", getEnterFrom());
        c793650Uy0.LJFF("enter_method", getEnterMethod());
        c793650Uy0.LJFF("params_for_special", "uc_login");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("passport_sub_password_setting_show", c793650Uy0.LIZ, "com.ss.android.ugc.aweme.account.business.password.SetPasswordFragment", "com.ss.android.ugc.aweme.account.business.password.SetPasswordFragment", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "0");
        C795650V2y.LIZ(getEnterFrom(), getEnterMethod(), YV(), "initial");
    }

    public final void cW(Integer num, String str, boolean z) {
        String str2;
        C793650Uy0 c793650Uy0 = new C793650Uy0();
        c793650Uy0.LJFF("enter_from", getEnterFrom());
        c793650Uy0.LJFF("enter_method", getEnterMethod());
        if (z) {
            str2 = "success";
        } else {
            str2 = "failure";
        }
        c793650Uy0.LJFF("result", str2);
        if (!z) {
            c793650Uy0.LIZJ(num, "error_code");
            c793650Uy0.LIZLLL("error_msg", str);
        }
        c793650Uy0.LJFF("params_for_special", "uc_login");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("passport_sub_password_setting_result", c793650Uy0.LIZ, "com.ss.android.ugc.aweme.account.business.password.SetPasswordFragment", "com.ss.android.ugc.aweme.account.business.password.SetPasswordFragment", "mobSubmitResult", "(ZLjava/lang/Integer;Ljava/lang/String;)V", "0");
    }
}
