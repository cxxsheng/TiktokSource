package com.ss.android.ugc.aweme.account.business.trusted.dialog;

import X.C0VCE;
import X.C0XNL;
import X.C1362860lSb;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS43S0100000_6;
import Y.AObjectS146S0100000_6;
import Y.AObjectS157S0100000_19;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.Spannable;
import android.text.TextPaint;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.view.View;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.business.common.AccountSpannableFactory;
import com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment;
import com.ss.android.ugc.aweme.account.business.login.BaseAccountFlowDialog;
import com.ss.android.ugc.aweme.account.business.trusted.TrustedEnvFragmentConfig;
import com.ss.android.ugc.aweme.account.business.trusted.TrustedEnvViewModel;
import com.ss.android.ugc.aweme.account.business.ui.AccountActionState;
import com.ss.android.ugc.aweme.account.business.ui.AccountPrivacyView;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS850S0100000_19;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* loaded from: classes13.dex */
public final class TrustedEnvLoginPadDialog extends BaseAccountFlowDialog<TrustedEnvViewModel> {
    public Map<Integer, View> _$_findViewCache = new LinkedHashMap();
    public final TrustedEnvFragmentConfig pageConfig;

    @Override // com.ss.android.ugc.aweme.account.business.login.BaseAccountFlowDialog
    public int getLayoutId() {
        return R.layout.__res_0x7f0d0377;
    }

    public final TrustedEnvFragmentConfig getPageConfig() {
        return this.pageConfig;
    }

    public void _$_clearFindViewByIdCache() {
        this._$_findViewCache.clear();
    }

    @Override // com.ss.android.ugc.aweme.account.business.login.BaseAccountFlowDialog, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    @Override // com.ss.android.ugc.aweme.account.business.login.BaseAccountFlowDialog
    public TrustedEnvViewModel createViewModel() {
        return (TrustedEnvViewModel) ViewModelProviders.of(this).get(TrustedEnvViewModel.class);
    }

    @Override // com.ss.android.ugc.aweme.account.business.login.BaseAccountFlowDialog
    public void init() {
        Intent intent;
        TrustedEnvViewModel viewModel = getViewModel();
        if (viewModel != null) {
            BaseAccountFlowFragment parentAccountFlowFragment = getParentAccountFlowFragment();
            FragmentActivity activity = getActivity();
            if (activity != null) {
                intent = activity.getIntent();
            } else {
                intent = null;
            }
            viewModel.al1(parentAccountFlowFragment, intent, getArguments());
        }
    }

    public TrustedEnvLoginPadDialog() {
        TrustedEnvFragmentConfig trustedEnvFragmentConfig;
        Bundle arguments = getArguments();
        this.pageConfig = (arguments == null || (trustedEnvFragmentConfig = (TrustedEnvFragmentConfig) arguments.getParcelable("trusted_env_page_config")) == null) ? C0VCE.LIZ() : trustedEnvFragmentConfig;
    }

    private final void initViewModel() {
        TrustedEnvViewModel viewModel = getViewModel();
        if (viewModel != null) {
            MutableLiveData<AccountActionState> mutableLiveData = viewModel.c;
            if (mutableLiveData != null) {
                mutableLiveData.observe(this, new AObjectS157S0100000_19(this, 14));
            }
            MutableLiveData<String> mutableLiveData2 = viewModel.d;
            if (mutableLiveData2 != null) {
                mutableLiveData2.observe(this, new AObjectS146S0100000_6(this, 109));
            }
            MutableLiveData<Pair<Integer, String>> mutableLiveData3 = viewModel.e;
            if (mutableLiveData3 != null) {
                mutableLiveData3.observe(this, new AObjectS146S0100000_6(this, 110));
            }
        }
    }

    private final void initDefaultLoginView() {
        String string = getString(R.string.__res_0x7f118535);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        CharSequence text = ((DmtTextView) _$_findCachedViewById(R.id._08c_res_0x7f0ab0e0)).getText();
        Intrinsics.checkNotNull(text);
        int iIndexOf$default = StringsKt__StringsKt.indexOf$default(text, string, 0, false, 6, (Object) null);
        FragmentActivity activity = getActivity();
        Intrinsics.checkNotNull(activity);
        final int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(activity, R.color.__res_0x7f06093c);
        Spannable spannableNewSpannable = Spannable.Factory.getInstance().newSpannable(text);
        spannableNewSpannable.setSpan(new ClickableSpan() { // from class: X.0VCA
            @Override // android.text.style.ClickableSpan
            public final void onClick(View widget) {
                Intrinsics.checkNotNullParameter(widget, "widget");
                if (widget instanceof TextView) {
                    TextView textView = (TextView) widget;
                    if (textView.getHighlightColor() != 0) {
                        textView.setHighlightColor(0);
                    }
                }
            }

            @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
            public final void updateDrawState(TextPaint ds) {
                Intrinsics.checkNotNullParameter(ds, "ds");
                super.updateDrawState(ds);
                ds.setColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2);
                ds.setUnderlineText(false);
            }
        }, iIndexOf$default, string.length() + iIndexOf$default, 33);
        View view_$_findCachedViewById = _$_findCachedViewById(R.id._08c_res_0x7f0ab0e0);
        if (view_$_findCachedViewById != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view_$_findCachedViewById, new ACListenerS43S0100000_6(this, 403));
        }
        TextView textView = (TextView) _$_findCachedViewById(R.id._08c_res_0x7f0ab0e0);
        if (textView != null) {
            textView.setText(spannableNewSpannable);
        }
        TextView textView2 = (TextView) _$_findCachedViewById(R.id._08c_res_0x7f0ab0e0);
        if (textView2 != null) {
            textView2.setHighlightColor(0);
        }
        TextView textView3 = (TextView) _$_findCachedViewById(R.id._08c_res_0x7f0ab0e0);
        if (textView3 != null) {
            textView3.setMovementMethod(LinkMovementMethod.getInstance());
        }
    }

    private final void initViews() {
        ((TextView) _$_findCachedViewById(R.id.user_name)).setText(this.pageConfig.b);
        FrescoHelper.bindImage((RemoteImageView) _$_findCachedViewById(R.id.avatar), this.pageConfig.c);
        Context context = getContext();
        if (context != null) {
            AccountPrivacyView.LJIIIIZZ((AccountPrivacyView) _$_findCachedViewById(R.id._08e_res_0x7f0ab0e2), MapsKt__MapsKt.hashMapOf(TuplesKt.to("enter_from", getEnterFrom()), TuplesKt.to("enter_method", getEnterMethod()), TuplesKt.to("login_suggest_method", getSuggestMethod()), TuplesKt.to("login_panel_type", getPanelType())), AccountSpannableFactory.LIZIZ(context), null, 12);
            ((AccountPrivacyView) _$_findCachedViewById(R.id._08e_res_0x7f0ab0e2)).setPrivacySpannable(AccountSpannableFactory.LIZLLL(context, false, 6));
        }
        initDefaultLoginView();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.close), new ACListenerS40S0100000_2(this, 1327));
        BaseAccountFlowDialog.resetHelpButton$default(this, (TextView) _$_findCachedViewById(R.id.p1i), false, 2, null);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.p1i), new ACListenerS43S0100000_6(this, 404));
        C1362860lSb.LIZJ(_$_findCachedViewById(R.id._08b_res_0x7f0ab0df));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id._08b_res_0x7f0ab0df), new View.OnClickListener() { // from class: com.ss.android.ugc.aweme.account.business.trusted.dialog.TrustedEnvLoginPadDialog.initViews.4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewEventTracker.onViewClick(view);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view);
                } else {
                    OperateMonitor.onClick(view, AnonymousClass4.class.getName());
                    LIZ(this, view);
                }
            }

            public static void LIZ(AnonymousClass4 anonymousClass4, View view) {
                String simpleName;
                AccountPrivacyView accountPrivacyView = (AccountPrivacyView) TrustedEnvLoginPadDialog.this._$_findCachedViewById(R.id._08e_res_0x7f0ab0e2);
                if (accountPrivacyView != null) {
                    TrustedEnvLoginPadDialog trustedEnvLoginPadDialog = TrustedEnvLoginPadDialog.this;
                    AccountPrivacyView.LJI(accountPrivacyView, trustedEnvLoginPadDialog, new ALambdaS850S0100000_19(trustedEnvLoginPadDialog, 349), 2);
                }
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(anonymousClass4.toString());
                        sb.append(',');
                        if (view == null) {
                            simpleName = null;
                        } else {
                            simpleName = view.getClass().getSimpleName();
                        }
                        sb.append(simpleName);
                        sb.append(',');
                        sb.append(strLIZ);
                        C0XNL.LIZJ.LIZ(sb.toString());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ac.bu.tru1.di.TrustedEnvLoginPadDialog$initViews$4", "com_ss_android_ugc_aweme_account_business_trusted_dialog_TrustedEnvLoginPadDialog$initViews$4_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        getParentAccountFlowFragment().NV((TextView) _$_findCachedViewById(R.id.vz6), null);
        AccountPrivacyView accountPrivacyView = (AccountPrivacyView) _$_findCachedViewById(R.id._08e_res_0x7f0ab0e2);
        if (accountPrivacyView != null) {
            accountPrivacyView.LIZJ(getParentAccountFlowFragment());
        }
    }

    @Override // com.ss.android.ugc.aweme.account.business.login.BaseAccountFlowDialog
    public boolean onInterceptError(JSONObject extra) {
        Intrinsics.checkNotNullParameter(extra, "extra");
        TrustedEnvViewModel viewModel = getViewModel();
        if (viewModel != null) {
            viewModel.el1(this.pageConfig, extra);
            return true;
        }
        return false;
    }

    public View _$_findCachedViewById(int i) {
        if (this._$_findViewCache == null) {
            this._$_findViewCache = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this._$_findViewCache.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            View view = getView();
            if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, i)) != null) {
                this._$_findViewCache.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    @Override // com.ss.android.ugc.aweme.account.business.login.BaseAccountFlowDialog, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        initViews();
        initViewModel();
        TrustedEnvViewModel viewModel = getViewModel();
        if (viewModel != null) {
            viewModel.dl1(this.pageConfig);
        }
    }
}
