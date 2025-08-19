package com.ss.android.ugc.aweme.account.business.twostep.fragments;

import X.C0QTH;
import X.C0VNF;
import X.C0VNG;
import X.C0VNJ;
import X.C0VNK;
import X.C0VNL;
import X.C793650Uy0;
import X.C800970VNk;
import X.InterfaceC800920VNf;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS56S0100000_19;
import Y.ACallableS406S0100000_19;
import Y.AContinuationS305S0200000_19;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewStub;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentActivity;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.titlebar.NormalTitleBar;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment;
import com.ss.android.ugc.aweme.base.activity.AmeSSActivity;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.tt.miniapphost.AppbrandHostConstants;
import java.util.Arrays;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS850S0100000_19;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes13.dex */
public final class TwoStepAuthFragment extends BaseAccountFlowFragment {
    public NormalTitleBar L;
    public ViewStub M;
    public TextView N;

    /* renamed from: O, reason: collision with root package name */
    public ImageView f8446O;
    public InterfaceC800920VNf P;
    public C0VNG Q;
    public int R = -1;
    public String S = "";
    public String T = "";
    public final Lazy U = LazyKt__LazyJVMKt.lazy(new ALambdaS850S0100000_19(this, 354));
    public final Lazy V = LazyKt__LazyJVMKt.lazy(new ALambdaS850S0100000_19(this, 355));

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final String getFragmentName() {
        return "TwoStepAuthFragment";
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final int getLayout() {
        return R.layout.__res_0x7f0d03f7;
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/account/business/twostep/fragments/TwoStepAuthFragment";
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "TwoStepAuthFragment";
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final boolean onBackPressed() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final void showErrorToast(String message) {
        Intrinsics.checkNotNullParameter(message, "message");
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final String VV() {
        String name = TwoStepAuthFragment.class.getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        return name;
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        C0VNG c0vng = this.Q;
        if (c0vng != null) {
            c0vng.LIZLLL();
        }
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment, androidx.fragment.app.Fragment
    public final void onPause() throws NoSuchMethodException, SecurityException {
        super.onPause();
        C0VNG c0vng = this.Q;
        if (c0vng != null) {
            c0vng.LJ();
        }
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        boolean z;
        boolean z2;
        String string;
        String str;
        String string2;
        int i;
        Bundle arguments;
        String string3;
        String string4;
        String string5;
        Bundle arguments2;
        String string6;
        int i2;
        String string7;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._3ng_res_0x7f0ac07b);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.L = (NormalTitleBar) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._3mu_res_0x7f0ac061);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.M = (ViewStub) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._3mw_res_0x7f0ac063);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.N = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._3m__res_0x7f0ac074);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.f8446O = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        NormalTitleBar normalTitleBar = this.L;
        if (normalTitleBar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("titleBar");
            normalTitleBar = null;
        }
        ImageView startBtn = normalTitleBar.getStartBtn();
        if (startBtn != null) {
            startBtn.setImageResource(R.drawable.__res_0x7f080795);
        }
        NormalTitleBar normalTitleBar2 = this.L;
        if (normalTitleBar2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("titleBar");
            normalTitleBar2 = null;
        }
        ImageView startBtn2 = normalTitleBar2.getStartBtn();
        if (startBtn2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(startBtn2, new ACListenerS40S0100000_2(this, 1328));
        }
        Bundle arguments3 = getArguments();
        if (arguments3 != null && arguments3.containsKey("auth_data")) {
            z = true;
        } else {
            z = false;
        }
        String str2 = "";
        if (z) {
            Bundle arguments4 = getArguments();
            if (arguments4 == null || (string7 = arguments4.getString("auth_data")) == null) {
                string7 = "";
            }
            this.S = string7;
        }
        Bundle arguments5 = getArguments();
        if (arguments5 != null && arguments5.containsKey("auth_type")) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2) {
            Bundle arguments6 = getArguments();
            if (arguments6 != null) {
                i2 = arguments6.getInt("auth_type");
            } else {
                i2 = -1;
            }
            this.R = i2;
        }
        Bundle arguments7 = getArguments();
        if (arguments7 != null && arguments7.containsKey("source_url_path")) {
            Bundle arguments8 = getArguments();
            if (arguments8 == null || (string6 = arguments8.getString("source_url_path")) == null) {
                string6 = "";
            }
            this.T = string6;
        }
        C793650Uy0 c793650Uy0 = new C793650Uy0();
        Bundle arguments9 = getArguments();
        if (arguments9 == null || (string = arguments9.getString("auth_way")) == null) {
            string = "";
        }
        c793650Uy0.LJFF("verify_method", string);
        c793650Uy0.LJFF(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, this.T);
        c793650Uy0.LJFF("params_for_special", "uc_login");
        c793650Uy0.LJFF("platform", (String) this.V.getValue());
        if (((Boolean) this.U.getValue()).booleanValue()) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        c793650Uy0.LJFF("is_optional_verify", str);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("verify_account_click", c793650Uy0.LIZ, "com.ss.android.ugc.aweme.account.business.twostep.fragments.TwoStepAuthFragment", "com.ss.android.ugc.aweme.account.business.twostep.fragments.TwoStepAuthFragment", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "0");
        if (getActivity() != null && (getActivity() instanceof AppCompatActivity)) {
            FragmentActivity activity = getActivity();
            Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type androidx.appcompat.app.AppCompatActivity");
            AppCompatActivity appCompatActivity = (AppCompatActivity) activity;
            if (this.R == -1) {
                FragmentActivity activity2 = getActivity();
                if (activity2 != null) {
                    activity2.onBackPressed();
                    return;
                }
                return;
            }
            if (TextUtils.isEmpty(this.S)) {
                FragmentActivity activity3 = getActivity();
                if (activity3 == null) {
                    return;
                }
                activity3.onBackPressed();
                return;
            }
            Ref.ObjectRef objectRef = new Ref.ObjectRef();
            int i3 = this.R;
            if (i3 != 1) {
                if (i3 != 2) {
                    if (i3 != 3) {
                        if (i3 != 4) {
                            if (i3 != 5) {
                                if (i3 == 7) {
                                    objectRef.element = "qa_verify";
                                    ViewStub viewStub = this.M;
                                    if (viewStub == null) {
                                        Intrinsics.throwUninitializedPropertyAccessException("contentStub");
                                        viewStub = null;
                                    }
                                    InterfaceC800920VNf interfaceC800920VNf = this.P;
                                    Intrinsics.checkNotNull(interfaceC800920VNf);
                                    this.Q = new C800970VNk(appCompatActivity, viewStub, interfaceC800920VNf);
                                }
                            } else {
                                objectRef.element = "sms_verify";
                                Bundle arguments10 = getArguments();
                                if (arguments10 == null || !arguments10.containsKey("mobile") || (arguments2 = getArguments()) == null || (string4 = arguments2.getString("mobile")) == null) {
                                    string4 = "";
                                }
                                Context context = getContext();
                                if (context != null && (string5 = context.getString(R.string.__res_0x7f11b459, string4)) != null) {
                                    str2 = string5;
                                }
                                TextView textView = this.N;
                                if (textView == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("instructionText");
                                    textView = null;
                                }
                                int iIndexOf$default = StringsKt__StringsKt.indexOf$default((CharSequence) str2, string4, 0, false, 6, (Object) null);
                                int length = string4.length();
                                FragmentActivity activity4 = getActivity();
                                Intrinsics.checkNotNull(activity4, "null cannot be cast to non-null type androidx.appcompat.app.AppCompatActivity");
                                textView.setText(C0QTH.LIZ(iIndexOf$default, length, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(activity4, R.color.TextSecondary), str2));
                                ViewStub viewStub2 = this.M;
                                if (viewStub2 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("contentStub");
                                    viewStub2 = null;
                                }
                                InterfaceC800920VNf interfaceC800920VNf2 = this.P;
                                Intrinsics.checkNotNull(interfaceC800920VNf2);
                                String string8 = appCompatActivity.getString(R.string.__res_0x7f11b458);
                                Intrinsics.checkNotNullExpressionValue(string8, "getString(...)");
                                this.Q = new C0VNK(appCompatActivity, viewStub2, interfaceC800920VNf2, string8);
                                ImageView imageView = this.f8446O;
                                if (imageView == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("authSmsHelpBtn");
                                    imageView = null;
                                }
                                imageView.setVisibility(0);
                                imageView.setEnabled(true);
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, new ACListenerS56S0100000_19(this, 33));
                            }
                        } else {
                            objectRef.element = "sms_code_verify";
                            NormalTitleBar normalTitleBar3 = this.L;
                            if (normalTitleBar3 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("titleBar");
                                normalTitleBar3 = null;
                            }
                            normalTitleBar3.setTitle(R.string.__res_0x7f11b446);
                            Bundle arguments11 = getArguments();
                            if (arguments11 != null && arguments11.containsKey("mobile") && (arguments = getArguments()) != null && (string3 = arguments.getString("mobile")) != null) {
                                str2 = string3;
                            }
                            if (Intrinsics.areEqual(this.T, "/passport/auth/lark_login/")) {
                                i = R.string.__res_0x7f11501c;
                            } else {
                                i = R.string.__res_0x7f11b453;
                            }
                            String string9 = getString(i);
                            Intrinsics.checkNotNullExpressionValue(string9, "getString(...)");
                            String str3 = String.format(string9, Arrays.copyOf(new Object[]{str2}, 1));
                            Intrinsics.checkNotNullExpressionValue(str3, "format(...)");
                            TextView textView2 = this.N;
                            if (textView2 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("instructionText");
                                textView2 = null;
                            }
                            String str4 = str2;
                            int iIndexOf$default2 = StringsKt__StringsKt.indexOf$default((CharSequence) str3, str4, 0, false, 6, (Object) null);
                            int length2 = str4.length();
                            FragmentActivity activity5 = getActivity();
                            Intrinsics.checkNotNull(activity5, "null cannot be cast to non-null type androidx.appcompat.app.AppCompatActivity");
                            textView2.setText(C0QTH.LIZ(iIndexOf$default2, length2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(activity5, R.color.TextSecondary), str3));
                            ViewStub viewStub3 = this.M;
                            if (viewStub3 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("contentStub");
                                viewStub3 = null;
                            }
                            InterfaceC800920VNf interfaceC800920VNf3 = this.P;
                            Intrinsics.checkNotNull(interfaceC800920VNf3);
                            this.Q = new C0VNL(appCompatActivity, viewStub3, interfaceC800920VNf3, false);
                        }
                    } else {
                        objectRef.element = "third_party_verify";
                        TextView textView3 = this.N;
                        if (textView3 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("instructionText");
                            textView3 = null;
                        }
                        textView3.setText(R.string.__res_0x7f11b445);
                        ViewStub viewStub4 = this.M;
                        if (viewStub4 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("contentStub");
                            viewStub4 = null;
                        }
                        InterfaceC800920VNf interfaceC800920VNf4 = this.P;
                        Intrinsics.checkNotNull(interfaceC800920VNf4);
                        this.Q = new C0VNF(appCompatActivity, viewStub4, interfaceC800920VNf4);
                    }
                } else {
                    objectRef.element = "code_verify";
                    NormalTitleBar normalTitleBar4 = this.L;
                    if (normalTitleBar4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("titleBar");
                        normalTitleBar4 = null;
                    }
                    normalTitleBar4.setTitle(R.string.__res_0x7f11b452);
                    TextView textView4 = this.N;
                    if (textView4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("instructionText");
                        textView4 = null;
                    }
                    textView4.setText(R.string.__res_0x7f11b443);
                    ViewStub viewStub5 = this.M;
                    if (viewStub5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("contentStub");
                        viewStub5 = null;
                    }
                    InterfaceC800920VNf interfaceC800920VNf5 = this.P;
                    Intrinsics.checkNotNull(interfaceC800920VNf5);
                    Context context2 = getContext();
                    if (context2 != null && (string2 = context2.getString(R.string.__res_0x7f1130a6)) != null) {
                        str2 = string2;
                    }
                    this.Q = new C0VNJ(appCompatActivity, viewStub5, interfaceC800920VNf5, str2);
                }
            } else {
                objectRef.element = "sms_verify";
                TextView textView5 = this.N;
                if (textView5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("instructionText");
                    textView5 = null;
                }
                textView5.setText(R.string.__res_0x7f11b444);
                ViewStub viewStub6 = this.M;
                if (viewStub6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("contentStub");
                    viewStub6 = null;
                }
                InterfaceC800920VNf interfaceC800920VNf6 = this.P;
                Intrinsics.checkNotNull(interfaceC800920VNf6);
                this.Q = new C0VNK(appCompatActivity, viewStub6, interfaceC800920VNf6);
            }
            Task.callInBackground(new ACallableS406S0100000_19(this, 8)).continueWith(new AContinuationS305S0200000_19(objectRef, this, 2), Task.UI_THREAD_EXECUTOR);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onActivityResult(int i, int i2, Intent intent) {
        boolean zPush = SceneContextTracker.push(this, "onActivityResult", "fragment");
        super.onActivityResult(i, i2, intent);
        if (!(getActivity() instanceof AmeSSActivity)) {
            Object obj = this.Q;
            if (obj instanceof AmeSSActivity.IOnActivityResultListener) {
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.base.activity.AmeSSActivity.IOnActivityResultListener");
                ((AmeSSActivity.IOnActivityResultListener) obj).onActivityResult(i, i2, intent);
            }
        }
        SceneContextTracker.pop(zPush);
    }
}
