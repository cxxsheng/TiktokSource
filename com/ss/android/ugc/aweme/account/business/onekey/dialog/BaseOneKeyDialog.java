package com.ss.android.ugc.aweme.account.business.onekey.dialog;

import X.C0VBW;
import X.C0VJ6;
import X.C0VLS;
import X.C0VMS;
import X.C0XNL;
import X.C793650Uy0;
import X.C797750VBa;
import X.C797760VBb;
import Y.ACListenerS50S0100000_13;
import Y.AObjectS157S0100000_19;
import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.text.Spannable;
import android.text.TextPaint;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.view.View;
import android.view.Window;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.bean.OneLoginPhoneBean;
import com.ss.android.ugc.aweme.account.business.common.AccountSpannableFactory;
import com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowActivity;
import com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment;
import com.ss.android.ugc.aweme.account.business.common.BaseAccountLoginFragment;
import com.ss.android.ugc.aweme.account.business.common.Step;
import com.ss.android.ugc.aweme.account.business.onekey.dialog.OneKeyLoginDialogFragment;
import com.ss.android.ugc.aweme.account.business.ui.AccountActionState;
import com.ss.android.ugc.aweme.account.business.ui.AccountHeaderView;
import com.ss.android.ugc.aweme.account.business.ui.AccountPrivacyView;
import com.ss.android.ugc.aweme.account.business.ui.DuxAccountActionButton;
import com.ss.android.ugc.aweme.account.business.ui.LeftAreaType;
import com.ss.android.ugc.aweme.account.business.ui.RightAreaType;
import com.ss.android.ugc.aweme.account.experiment.AccountLoginPanelAccessPanelManagerExperiment;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.HashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS850S0100000_19;
import kotlin.jvm.internal.ALambdaS903S0100000_19;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes13.dex */
public final class BaseOneKeyDialog implements View.OnClickListener {
    public final Bundle a;
    public final Fragment b;
    public boolean c;
    public View d;
    public AccountHeaderView e;
    public Dialog f;
    public C0VBW g;
    public OneKeyLoginDialogFragment h;

    public final void LIZIZ() {
        OneKeyLoginDialogFragment oneKeyLoginDialogFragment;
        if (this.b.getParentFragment() instanceof OneKeyLoginDialogFragment) {
            Fragment parentFragment = this.b.getParentFragment();
            if ((parentFragment instanceof OneKeyLoginDialogFragment) && (oneKeyLoginDialogFragment = (OneKeyLoginDialogFragment) parentFragment) != null) {
                this.h = oneKeyLoginDialogFragment;
                this.g = (C0VBW) ViewModelProviders.of(oneKeyLoginDialogFragment).get(C0VBW.class);
                return;
            }
            return;
        }
        FragmentActivity activity = this.b.getActivity();
        if (activity == null) {
            return;
        }
        activity.onBackPressed();
    }

    public final void LIZJ() {
        BaseAccountFlowActivity baseAccountFlowActivity;
        FragmentManager supportFragmentManager;
        List<Fragment> fragments;
        FragmentActivity activity = this.b.getActivity();
        Object objFirstOrNull = null;
        if (activity != null && (supportFragmentManager = activity.getSupportFragmentManager()) != null && (fragments = supportFragmentManager.getFragments()) != null) {
            objFirstOrNull = CollectionsKt___CollectionsKt.firstOrNull((List<? extends Object>) fragments);
        }
        if (objFirstOrNull instanceof OneKeyLoginDialogFragment) {
            FragmentActivity activity2 = this.b.getActivity();
            if ((activity2 instanceof BaseAccountFlowActivity) && (baseAccountFlowActivity = (BaseAccountFlowActivity) activity2) != null) {
                baseAccountFlowActivity.f = true;
            }
            FragmentActivity activity3 = this.b.getActivity();
            if (activity3 != null) {
                activity3.onBackPressed();
            }
        }
    }

    public final void LJ() {
        View view = this.d;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootView");
            view = null;
        }
        AccountPrivacyView accountPrivacyView = (AccountPrivacyView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.p1l);
        if (accountPrivacyView != null) {
            AccountPrivacyView.LJI(accountPrivacyView, this.b, new ALambdaS850S0100000_19(this, 215), 2);
        }
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ(this, view);
        } else {
            OperateMonitor.onClick(view, BaseOneKeyDialog.class.getName());
            LIZ(this, view);
        }
    }

    public BaseOneKeyDialog(Fragment fragment, Bundle bundle) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.a = bundle;
        this.b = fragment;
    }

    public static void LIZ(BaseOneKeyDialog baseOneKeyDialog, View view) {
        Integer numValueOf;
        if (baseOneKeyDialog.d == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootView");
        }
        String simpleName = null;
        if (view != null && (numValueOf = Integer.valueOf(view.getId())) != null && numValueOf.intValue() == R.id.si_) {
            baseOneKeyDialog.LJ();
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(baseOneKeyDialog.toString());
                sb.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ac.bu.onekey.di.BaseOneKeyDialog", "com_ss_android_ugc_aweme_account_business_onekey_dialog_BaseOneKeyDialog_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public final void LIZLLL(Dialog dialog, View view) {
        boolean z;
        String string;
        String str;
        BaseAccountFlowFragment baseAccountFlowFragment;
        Window window;
        View viewCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById;
        Intrinsics.checkNotNullParameter(view, "view");
        this.f = dialog;
        this.d = view;
        C0VBW c0vbw = this.g;
        if (c0vbw == null) {
            Intrinsics.throwUninitializedPropertyAccessException("oneKeyLoginViewModel");
            c0vbw = null;
        }
        if (c0vbw.b != null) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            OneKeyLoginDialogFragment oneKeyLoginDialogFragment = this.h;
            if (oneKeyLoginDialogFragment == null) {
                Intrinsics.throwUninitializedPropertyAccessException("oneKeyLoginDialogFragment");
                oneKeyLoginDialogFragment = null;
            }
            Bundle arguments = oneKeyLoginDialogFragment.getArguments();
            if (arguments == null) {
                arguments = new Bundle();
            }
            OneKeyLoginDialogFragment oneKeyLoginDialogFragment2 = this.h;
            if (oneKeyLoginDialogFragment2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("oneKeyLoginDialogFragment");
                oneKeyLoginDialogFragment2 = null;
            }
            arguments.putInt("next_page_need_to_jump", Step.PHONE_SMS_LOGIN.getValue());
            arguments.putBoolean("can_back_to_last_page", false);
            arguments.putBoolean("before_jump_finish_current", true);
            oneKeyLoginDialogFragment2.notifyResult(arguments, 1);
            return;
        }
        if (AccountLoginPanelAccessPanelManagerExperiment.LIZ() && dialog != null && (window = dialog.getWindow()) != null && (viewCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById(window, R.id.v9__res_0x7f0a9185)) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById, new ACListenerS50S0100000_13(this, 10));
        }
        View view2 = this.d;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootView");
            view2 = null;
        }
        AccountHeaderView accountHeaderView = (AccountHeaderView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.header_view);
        this.e = accountHeaderView;
        if (accountHeaderView != null) {
            OneKeyLoginDialogFragment oneKeyLoginDialogFragment3 = this.h;
            if (oneKeyLoginDialogFragment3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("oneKeyLoginDialogFragment");
                oneKeyLoginDialogFragment3 = null;
            }
            accountHeaderView.LIZIZ(oneKeyLoginDialogFragment3, LeftAreaType.UNKNOWN, RightAreaType.UNKNOWN);
        }
        View view3 = this.d;
        if (view3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootView");
            view3 = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id.si_), this);
        View view4 = this.d;
        if (view4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootView");
            view4 = null;
        }
        ((DuxAccountActionButton) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view4, R.id.si_)).setEnabled(true);
        View view5 = this.d;
        if (view5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootView");
            view5 = null;
        }
        CharSequence text = ((DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view5, R.id.ft__res_0x7f0a29e1)).getText();
        Intrinsics.checkNotNull(text);
        String string2 = this.b.getString(R.string.__res_0x7f1101a7);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        if (StringsKt__StringsKt.indexOf$default(text, string2, 0, false, 6, (Object) null) != -1) {
            string = this.b.getString(R.string.__res_0x7f1101a7);
        } else {
            string = this.b.getString(R.string.__res_0x7f118535);
        }
        Intrinsics.checkNotNull(string);
        int iIndexOf$default = StringsKt__StringsKt.indexOf$default(text, string, 0, false, 6, (Object) null);
        final int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.b.requireContext(), R.color.__res_0x7f06093c);
        Spannable spannableNewSpannable = Spannable.Factory.getInstance().newSpannable(text);
        spannableNewSpannable.setSpan(new ClickableSpan() { // from class: X.0VC9
            @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
            public final void updateDrawState(TextPaint ds) {
                Intrinsics.checkNotNullParameter(ds, "ds");
                super.updateDrawState(ds);
                ds.setColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2);
                ds.setUnderlineText(false);
            }

            @Override // android.text.style.ClickableSpan
            public final void onClick(View widget) {
                Intrinsics.checkNotNullParameter(widget, "widget");
                if (widget instanceof TextView) {
                    TextView textView = (TextView) widget;
                    if (textView.getHighlightColor() != 0) {
                        textView.setHighlightColor(0);
                    }
                }
                C0VBW c0vbw2 = this.a.g;
                OneKeyLoginDialogFragment oneKeyLoginDialogFragment4 = null;
                if (c0vbw2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("oneKeyLoginViewModel");
                    c0vbw2 = null;
                }
                c0vbw2.Zk1();
                OneKeyLoginDialogFragment oneKeyLoginDialogFragment5 = this.a.h;
                if (oneKeyLoginDialogFragment5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("oneKeyLoginDialogFragment");
                } else {
                    oneKeyLoginDialogFragment4 = oneKeyLoginDialogFragment5;
                }
                oneKeyLoginDialogFragment4.hW();
            }
        }, iIndexOf$default, string.length() + iIndexOf$default, 33);
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view5, R.id.ft__res_0x7f0a29e1);
        if (textView != null) {
            textView.setText(spannableNewSpannable);
        }
        TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view5, R.id.ft__res_0x7f0a29e1);
        if (textView2 != null) {
            textView2.setHighlightColor(0);
        }
        TextView textView3 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view5, R.id.ft__res_0x7f0a29e1);
        if (textView3 != null) {
            textView3.setMovementMethod(LinkMovementMethod.getInstance());
        }
        C0VBW c0vbw2 = this.g;
        if (c0vbw2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("oneKeyLoginViewModel");
            c0vbw2 = null;
        }
        OneLoginPhoneBean oneLoginPhoneBeanYk1 = c0vbw2.Yk1();
        View view6 = this.d;
        if (view6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootView");
            view6 = null;
        }
        TextView textView4 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view6, R.id.vz6);
        if (textView4 != null) {
            textView4.setText(C0VJ6.LIZ(this.a));
        }
        TextView textView5 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view6, R.id.s_n_res_0x7f0a7f10);
        if (textView5 != null) {
            textView5.setText(oneLoginPhoneBeanYk1.getMobile());
        }
        TextView textView6 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view6, R.id.a_d_res_0x7f0a0c9d);
        if (textView6 != null) {
            Fragment fragment = this.b;
            String from = oneLoginPhoneBeanYk1.getFrom();
            Intrinsics.checkNotNullExpressionValue(from, "getFrom(...)");
            textView6.setText(fragment.getString(R.string.__res_0x7f11649b, C797760VBb.LIZ(from)));
        }
        AccountPrivacyView accountPrivacyView = (AccountPrivacyView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view6, R.id.p1l);
        Pair[] pairArr = new Pair[4];
        C0VBW c0vbw3 = this.g;
        if (c0vbw3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("oneKeyLoginViewModel");
            c0vbw3 = null;
        }
        BaseAccountLoginFragment baseAccountLoginFragment = c0vbw3.a;
        if (baseAccountLoginFragment == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mFragment");
            baseAccountLoginFragment = null;
        }
        pairArr[0] = TuplesKt.to("enter_from", baseAccountLoginFragment.getEnterFrom());
        C0VBW c0vbw4 = this.g;
        if (c0vbw4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("oneKeyLoginViewModel");
            c0vbw4 = null;
        }
        BaseAccountLoginFragment baseAccountLoginFragment2 = c0vbw4.a;
        if (baseAccountLoginFragment2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mFragment");
            baseAccountLoginFragment2 = null;
        }
        pairArr[1] = TuplesKt.to("enter_method", baseAccountLoginFragment2.getEnterMethod());
        pairArr[2] = TuplesKt.to("login_suggest_method", "one_click");
        C0VBW c0vbw5 = this.g;
        if (c0vbw5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("oneKeyLoginViewModel");
            c0vbw5 = null;
        }
        BaseAccountLoginFragment baseAccountLoginFragment3 = c0vbw5.a;
        if (baseAccountLoginFragment3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mFragment");
            baseAccountLoginFragment3 = null;
        }
        pairArr[3] = TuplesKt.to("login_panel_type", baseAccountLoginFragment3.getPanelType());
        HashMap mapHashMapOf = MapsKt__MapsKt.hashMapOf(pairArr);
        Lazy lazy = AccountSpannableFactory.LIZ;
        Context context = view6.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        String from2 = oneLoginPhoneBeanYk1.getFrom();
        Intrinsics.checkNotNullExpressionValue(from2, "getFrom(...)");
        String strLIZ = C797760VBb.LIZ(from2);
        C0VMS.LIZIZ();
        AccountPrivacyView.LJIIIIZZ(accountPrivacyView, mapHashMapOf, AccountSpannableFactory.LJI(context, strLIZ, 112), null, 12);
        AccountPrivacyView accountPrivacyView2 = (AccountPrivacyView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view6, R.id.p1l);
        Context context2 = view6.getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        String from3 = oneLoginPhoneBeanYk1.getFrom();
        Intrinsics.checkNotNullExpressionValue(from3, "getFrom(...)");
        String strLIZ2 = C797760VBb.LIZ(from3);
        C0VMS.LIZIZ();
        accountPrivacyView2.setPrivacySpannable(AccountSpannableFactory.LJI(context2, strLIZ2, 112));
        AccountPrivacyView accountPrivacyView3 = (AccountPrivacyView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view6, R.id.p1l);
        if (accountPrivacyView3 != null) {
            Fragment parentFragment = this.b.getParentFragment();
            if (parentFragment instanceof BaseAccountFlowFragment) {
                baseAccountFlowFragment = (BaseAccountFlowFragment) parentFragment;
            } else {
                baseAccountFlowFragment = null;
            }
            accountPrivacyView3.LIZJ(baseAccountFlowFragment);
        }
        View view7 = this.d;
        if (view7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootView");
            view7 = null;
        }
        AccountPrivacyView accountPrivacyView4 = (AccountPrivacyView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view7, R.id.p1l);
        if (accountPrivacyView4 != null) {
            accountPrivacyView4.setOnCheckChangeListener(new ALambdaS903S0100000_19(this, 174));
        }
        View view8 = this.d;
        if (view8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootView");
            view8 = null;
        }
        AccountPrivacyView accountPrivacyView5 = (AccountPrivacyView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view8, R.id.p1l);
        if (accountPrivacyView5 != null) {
            accountPrivacyView5.setChecked(this.c);
        }
        C0VBW c0vbw6 = this.g;
        if (c0vbw6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("oneKeyLoginViewModel");
            c0vbw6 = null;
        }
        MutableLiveData<AccountActionState> mutableLiveData = c0vbw6.c;
        OneKeyLoginDialogFragment oneKeyLoginDialogFragment4 = this.h;
        if (oneKeyLoginDialogFragment4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("oneKeyLoginDialogFragment");
            oneKeyLoginDialogFragment4 = null;
        }
        mutableLiveData.observe(oneKeyLoginDialogFragment4, new AObjectS157S0100000_19(this, 10));
        MutableLiveData<String> mutableLiveData2 = c0vbw6.d;
        OneKeyLoginDialogFragment oneKeyLoginDialogFragment5 = this.h;
        if (oneKeyLoginDialogFragment5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("oneKeyLoginDialogFragment");
            oneKeyLoginDialogFragment5 = null;
        }
        mutableLiveData2.observe(oneKeyLoginDialogFragment5, new AObjectS157S0100000_19(this, 11));
        C0VBW c0vbw7 = this.g;
        if (c0vbw7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("oneKeyLoginViewModel");
            c0vbw7 = null;
        }
        c0vbw7.getClass();
        C793650Uy0 c793650Uy0 = new C793650Uy0();
        BaseAccountLoginFragment baseAccountLoginFragment4 = c0vbw7.a;
        if (baseAccountLoginFragment4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mFragment");
            baseAccountLoginFragment4 = null;
        }
        C0VLS c0vls = C0VLS.LIZ;
        OneLoginPhoneBean oneLoginPhoneBeanYk12 = c0vbw7.Yk1();
        c0vls.getClass();
        HashMap<String, String> mapLIZ = C0VLS.LIZ(oneLoginPhoneBeanYk12);
        int i = C797750VBa.LIZ;
        if (C797750VBa.LIZ(c0vbw7.Yk1().getFrom())) {
            str = "mask";
        } else {
            str = LiveAudienceAvatarConfig.DEFAULT;
        }
        mapLIZ.put("carrier_verify_type", str);
        if (C797750VBa.LIZ(c0vbw7.Yk1().getFrom())) {
            mapLIZ.put("trust_one_click_is_show", ProfileManager.VERSION);
            mapLIZ.put("carrier_mask_login_is_show", ProfileManager.VERSION);
        }
        baseAccountLoginFragment4.appendCommonParams(c793650Uy0, mapLIZ);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("login_notify", c793650Uy0.LIZ, "com.ss.android.ugc.aweme.account.business.onekey.dialog.OneKeyLoginViewModel", "com.ss.android.ugc.aweme.account.business.onekey.dialog.OneKeyLoginViewModel", "mobLoginNotify", "()V", "0");
    }
}
