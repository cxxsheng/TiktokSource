package com.ss.android.ugc.aweme.account.business.trusted;

import X.C05CM;
import X.C0VC7;
import X.C0VDR;
import X.C0VJ6;
import X.C0XNL;
import X.C1362860lSb;
import Y.AObjectS157S0100000_19;
import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.text.Spannable;
import android.text.TextPaint;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.util.TypedValue;
import android.view.View;
import android.widget.LinearLayout;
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
import com.ss.android.ugc.aweme.account.business.common.AccountSpannableFactory;
import com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowActivity;
import com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment;
import com.ss.android.ugc.aweme.account.business.trusted.TrustedEnvFragmentConfig;
import com.ss.android.ugc.aweme.account.business.trusted.TrustedEnvLoginDialogFragment;
import com.ss.android.ugc.aweme.account.business.trusted.TrustedEnvViewModel;
import com.ss.android.ugc.aweme.account.business.ui.AccountActionState;
import com.ss.android.ugc.aweme.account.business.ui.AccountHeaderView;
import com.ss.android.ugc.aweme.account.business.ui.AccountPrivacyView;
import com.ss.android.ugc.aweme.account.business.ui.LeftAreaType;
import com.ss.android.ugc.aweme.account.business.ui.RightAreaType;
import com.ss.android.ugc.aweme.account.log.AccountLog;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.im.extension.ViewExtensionKt;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.HashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS544S0200000_19;
import kotlin.jvm.internal.ALambdaS850S0100000_19;
import kotlin.jvm.internal.ALambdaS903S0100000_19;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes13.dex */
public final class BaseTrustedEnvDialog implements View.OnClickListener {
    public final Bundle a;
    public final Fragment b;
    public View c;
    public AccountHeaderView d;
    public TrustedEnvViewModel e;
    public TrustedEnvLoginDialogFragment f;
    public Dialog g;
    public boolean h;
    public final Lazy i;
    public final Lazy j;
    public final Lazy k;

    public final void LIZJ() {
        TrustedEnvLoginDialogFragment trustedEnvLoginDialogFragment;
        if (this.b.getParentFragment() instanceof TrustedEnvLoginDialogFragment) {
            Fragment parentFragment = this.b.getParentFragment();
            if ((parentFragment instanceof TrustedEnvLoginDialogFragment) && (trustedEnvLoginDialogFragment = (TrustedEnvLoginDialogFragment) parentFragment) != null) {
                this.f = trustedEnvLoginDialogFragment;
                this.e = (TrustedEnvViewModel) ViewModelProviders.of(trustedEnvLoginDialogFragment).get(TrustedEnvViewModel.class);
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

    public final void LIZLLL() {
        BaseAccountFlowActivity baseAccountFlowActivity;
        FragmentManager supportFragmentManager;
        List<Fragment> fragments;
        FragmentActivity activity = this.b.getActivity();
        Object objFirstOrNull = null;
        if (activity != null && (supportFragmentManager = activity.getSupportFragmentManager()) != null && (fragments = supportFragmentManager.getFragments()) != null) {
            objFirstOrNull = CollectionsKt___CollectionsKt.firstOrNull((List<? extends Object>) fragments);
        }
        if (objFirstOrNull instanceof TrustedEnvLoginDialogFragment) {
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

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ(view, this);
        } else {
            OperateMonitor.onClick(view, BaseTrustedEnvDialog.class.getName());
            LIZ(view, this);
        }
    }

    public final void LIZIZ(TrustedEnvFragmentConfig pageConfig) {
        Intrinsics.checkNotNullParameter(pageConfig, "pageConfig");
        View view = this.c;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootView");
            view = null;
        }
        AccountPrivacyView accountPrivacyView = (AccountPrivacyView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.p1l);
        if (accountPrivacyView != null) {
            AccountPrivacyView.LJI(accountPrivacyView, this.b, new ALambdaS544S0200000_19(this, pageConfig, 40), 2);
        }
    }

    public BaseTrustedEnvDialog(Fragment fragment, Bundle bundle) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.a = bundle;
        this.b = fragment;
        this.i = LazyKt__LazyJVMKt.lazy(new ALambdaS850S0100000_19(this, 339));
        this.j = LazyKt__LazyJVMKt.lazy(new ALambdaS850S0100000_19(this, 340));
        this.k = LazyKt__LazyJVMKt.lazy(new ALambdaS850S0100000_19(this, 341));
    }

    public static void LIZ(View view, BaseTrustedEnvDialog baseTrustedEnvDialog) {
        Integer numValueOf;
        if (baseTrustedEnvDialog.c == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootView");
        }
        String simpleName = null;
        if (view != null && (numValueOf = Integer.valueOf(view.getId())) != null && numValueOf.intValue() == R.id.p0__res_0x7f0a6a57) {
            baseTrustedEnvDialog.LIZIZ((TrustedEnvFragmentConfig) baseTrustedEnvDialog.k.getValue());
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(baseTrustedEnvDialog.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ac.bu.tru1.BaseTrustedEnvDialog", "com_ss_android_ugc_aweme_account_business_trusted_BaseTrustedEnvDialog_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public final void LJ(Dialog dialog, View view) {
        AccountHeaderView accountHeaderView;
        BaseAccountFlowFragment baseAccountFlowFragment;
        AccountHeaderView accountHeaderView2;
        Intrinsics.checkNotNullParameter(view, "view");
        this.g = dialog;
        this.c = view;
        if (((Boolean) this.i.getValue()).booleanValue()) {
            final View view2 = this.c;
            if (view2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rootView");
                view2 = null;
            }
            LinearLayout linearLayout = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.rpd);
            if (linearLayout != null) {
                float f = 8;
                C0VDR c0vdr = new C0VDR(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 48, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 14, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), 0, 0);
                TrustedEnvViewModel trustedEnvViewModel = this.e;
                if (trustedEnvViewModel == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("trustedViewModel");
                    trustedEnvViewModel = null;
                }
                new C0VC7(linearLayout, c0vdr, trustedEnvViewModel, new C05CM() { // from class: X.0VC1
                    @Override // X.C05CM
                    public final void LIZ(TrustedEnvFragmentConfig config) {
                        Intrinsics.checkNotNullParameter(config, "config");
                        AccountPrivacyView accountPrivacyView = (AccountPrivacyView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.p1l);
                        if (accountPrivacyView != null && accountPrivacyView.LJFF()) {
                            AccountLog.LIZJ("BaseTrustedEnvDialog", "AccountPrivacyDialog is showing, do not jump");
                            return;
                        }
                        TrustedEnvViewModel trustedEnvViewModel2 = this.e;
                        if (trustedEnvViewModel2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("trustedViewModel");
                            trustedEnvViewModel2 = null;
                        }
                        if (trustedEnvViewModel2.c.getValue() == AccountActionState.LOADING) {
                            return;
                        }
                        this.LIZIZ(config);
                    }
                }).LIZ((List) this.j.getValue());
                for (View view3 : CollectionsKt__CollectionsKt.listOf((Object[]) new View[]{GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.user_name), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.avatar_iv), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.p0__res_0x7f0a6a57), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.rp), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.e88)})) {
                    if (view3 != null) {
                        ViewExtensionKt.LJFF(view3);
                    }
                }
            }
        } else {
            View view4 = this.c;
            if (view4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rootView");
                view4 = null;
            }
            ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view4, R.id.user_name)).setText(((TrustedEnvFragmentConfig) this.k.getValue()).b);
            FrescoHelper.bindImage((RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view4, R.id.avatar_iv), ((TrustedEnvFragmentConfig) this.k.getValue()).c);
            C1362860lSb.LIZJ(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view4, R.id.p0__res_0x7f0a6a57));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view4, R.id.p0__res_0x7f0a6a57), this);
            TrustedEnvViewModel trustedEnvViewModel2 = this.e;
            if (trustedEnvViewModel2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("trustedViewModel");
                trustedEnvViewModel2 = null;
            }
            MutableLiveData<AccountActionState> mutableLiveData = trustedEnvViewModel2.c;
            TrustedEnvLoginDialogFragment trustedEnvLoginDialogFragment = this.f;
            if (trustedEnvLoginDialogFragment == null) {
                Intrinsics.throwUninitializedPropertyAccessException("trustedEnvFragment");
                trustedEnvLoginDialogFragment = null;
            }
            mutableLiveData.observe(trustedEnvLoginDialogFragment, new AObjectS157S0100000_19(this, 12));
            MutableLiveData<String> mutableLiveData2 = trustedEnvViewModel2.d;
            TrustedEnvLoginDialogFragment trustedEnvLoginDialogFragment2 = this.f;
            if (trustedEnvLoginDialogFragment2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("trustedEnvFragment");
                trustedEnvLoginDialogFragment2 = null;
            }
            mutableLiveData2.observe(trustedEnvLoginDialogFragment2, new AObjectS157S0100000_19(this, 13));
            MutableLiveData<Pair<Integer, String>> mutableLiveData3 = trustedEnvViewModel2.e;
            TrustedEnvLoginDialogFragment trustedEnvLoginDialogFragment3 = this.f;
            if (trustedEnvLoginDialogFragment3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("trustedEnvFragment");
                trustedEnvLoginDialogFragment3 = null;
            }
            mutableLiveData3.observe(trustedEnvLoginDialogFragment3, new AObjectS157S0100000_19(this, 15));
        }
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.vz6);
        if (textView != null) {
            textView.setText(C0VJ6.LIZ(this.a));
        }
        if (this.b.getActivity() == null) {
            accountHeaderView = null;
        } else {
            View view5 = this.c;
            if (view5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rootView");
                view5 = null;
            }
            AccountPrivacyView accountPrivacyView = (AccountPrivacyView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view5, R.id.p1l);
            Pair[] pairArr = new Pair[4];
            TrustedEnvViewModel trustedEnvViewModel3 = this.e;
            if (trustedEnvViewModel3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("trustedViewModel");
                trustedEnvViewModel3 = null;
            }
            BaseAccountFlowFragment baseAccountFlowFragment2 = trustedEnvViewModel3.b;
            if (baseAccountFlowFragment2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mFragment");
                baseAccountFlowFragment2 = null;
            }
            pairArr[0] = TuplesKt.to("enter_from", baseAccountFlowFragment2.getEnterFrom());
            TrustedEnvViewModel trustedEnvViewModel4 = this.e;
            if (trustedEnvViewModel4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("trustedViewModel");
                trustedEnvViewModel4 = null;
            }
            BaseAccountFlowFragment baseAccountFlowFragment3 = trustedEnvViewModel4.b;
            if (baseAccountFlowFragment3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mFragment");
                baseAccountFlowFragment3 = null;
            }
            pairArr[1] = TuplesKt.to("enter_method", baseAccountFlowFragment3.getEnterMethod());
            pairArr[2] = TuplesKt.to("login_suggest_method", "trustdevice_one_click");
            TrustedEnvViewModel trustedEnvViewModel5 = this.e;
            if (trustedEnvViewModel5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("trustedViewModel");
                trustedEnvViewModel5 = null;
            }
            BaseAccountFlowFragment baseAccountFlowFragment4 = trustedEnvViewModel5.b;
            if (baseAccountFlowFragment4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mFragment");
                baseAccountFlowFragment4 = null;
            }
            pairArr[3] = TuplesKt.to("login_panel_type", baseAccountFlowFragment4.getPanelType());
            HashMap<String, String> mapHashMapOf = MapsKt__MapsKt.hashMapOf(pairArr);
            Lazy lazy = AccountSpannableFactory.LIZ;
            FragmentActivity activity = this.b.getActivity();
            Intrinsics.checkNotNull(activity);
            Spannable spannableLIZIZ = AccountSpannableFactory.LIZIZ(activity);
            accountPrivacyView.e = true;
            accountPrivacyView.f = mapHashMapOf;
            accountHeaderView = null;
            accountPrivacyView.g = null;
            if (spannableLIZIZ != null) {
                accountPrivacyView.f8451m = spannableLIZIZ;
            }
            View view6 = this.c;
            if (view6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rootView");
                view6 = null;
            }
            AccountPrivacyView accountPrivacyView2 = (AccountPrivacyView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view6, R.id.p1l);
            FragmentActivity activity2 = this.b.getActivity();
            Intrinsics.checkNotNull(activity2);
            accountPrivacyView2.setPrivacySpannable(AccountSpannableFactory.LIZLLL(activity2, false, 6));
            View view7 = this.c;
            if (view7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rootView");
                view7 = null;
            }
            AccountPrivacyView accountPrivacyView3 = (AccountPrivacyView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view7, R.id.p1l);
            Fragment parentFragment = this.b.getParentFragment();
            if (parentFragment instanceof BaseAccountFlowFragment) {
                baseAccountFlowFragment = (BaseAccountFlowFragment) parentFragment;
            } else {
                baseAccountFlowFragment = null;
            }
            accountPrivacyView3.LIZJ(baseAccountFlowFragment);
            View view8 = this.c;
            if (view8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rootView");
                view8 = null;
            }
            AccountPrivacyView accountPrivacyView4 = (AccountPrivacyView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view8, R.id.p1l);
            if (accountPrivacyView4 != null) {
                accountPrivacyView4.setOnCheckChangeListener(new ALambdaS903S0100000_19(this, 312));
            }
            View view9 = this.c;
            if (view9 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rootView");
                view9 = null;
            }
            AccountPrivacyView accountPrivacyView5 = (AccountPrivacyView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view9, R.id.p1l);
            if (accountPrivacyView5 != null) {
                accountPrivacyView5.setChecked(this.h);
            }
        }
        final View view10 = this.c;
        if (view10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootView");
            view10 = accountHeaderView;
        }
        String string = this.b.getString(R.string.__res_0x7f118535);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        CharSequence text = ((DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view10, R.id.p1g)).getText();
        Intrinsics.checkNotNull(text);
        int iIndexOf$default = StringsKt__StringsKt.indexOf$default(text, string, 0, false, 6, (Object) accountHeaderView);
        Context context = this.b.getContext();
        Intrinsics.checkNotNull(context);
        final int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f06093c);
        Spannable spannableNewSpannable = Spannable.Factory.getInstance().newSpannable(text);
        spannableNewSpannable.setSpan(new ClickableSpan() { // from class: X.0VC8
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
                TrustedEnvViewModel trustedEnvViewModel6 = this.a.e;
                TrustedEnvLoginDialogFragment trustedEnvLoginDialogFragment4 = null;
                if (trustedEnvViewModel6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("trustedViewModel");
                    trustedEnvViewModel6 = null;
                }
                if (trustedEnvViewModel6.c.getValue() == AccountActionState.LOADING) {
                    return;
                }
                AccountPrivacyView accountPrivacyView6 = (AccountPrivacyView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view10, R.id.p1l);
                if (accountPrivacyView6 != null && accountPrivacyView6.LJFF()) {
                    AccountLog.LIZJ("BaseTrustedEnvDialog", "AccountPrivacyDialog is showing, do not jump");
                    return;
                }
                if (widget instanceof TextView) {
                    TextView textView2 = (TextView) widget;
                    if (textView2.getHighlightColor() != 0) {
                        textView2.setHighlightColor(0);
                    }
                }
                TrustedEnvViewModel trustedEnvViewModel7 = this.a.e;
                if (trustedEnvViewModel7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("trustedViewModel");
                    trustedEnvViewModel7 = null;
                }
                trustedEnvViewModel7.cl1();
                TrustedEnvLoginDialogFragment trustedEnvLoginDialogFragment5 = this.a.f;
                if (trustedEnvLoginDialogFragment5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("trustedEnvFragment");
                } else {
                    trustedEnvLoginDialogFragment4 = trustedEnvLoginDialogFragment5;
                }
                trustedEnvLoginDialogFragment4.hW();
            }
        }, iIndexOf$default, string.length() + iIndexOf$default, 33);
        TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view10, R.id.p1g);
        if (textView2 != null) {
            textView2.setText(spannableNewSpannable);
        }
        TextView textView3 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view10, R.id.p1g);
        if (textView3 != null) {
            textView3.setHighlightColor(0);
        }
        TextView textView4 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view10, R.id.p1g);
        if (textView4 != null) {
            textView4.setMovementMethod(LinkMovementMethod.getInstance());
        }
        View rootView = view.getRootView();
        if (rootView != null) {
            accountHeaderView2 = (AccountHeaderView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.header_view);
        } else {
            accountHeaderView2 = accountHeaderView;
        }
        this.d = accountHeaderView2;
        if (accountHeaderView2 != null) {
            BaseAccountFlowFragment baseAccountFlowFragment5 = this.f;
            if (baseAccountFlowFragment5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("trustedEnvFragment");
                baseAccountFlowFragment5 = accountHeaderView;
            }
            accountHeaderView2.LIZIZ(baseAccountFlowFragment5, LeftAreaType.UNKNOWN, RightAreaType.UNKNOWN);
        }
    }
}
