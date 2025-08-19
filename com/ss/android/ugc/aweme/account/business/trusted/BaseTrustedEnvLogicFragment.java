package com.ss.android.ugc.aweme.account.business.trusted;

import X.C05CM;
import X.C0VC7;
import X.C0VDR;
import X.C1362860lSb;
import X.C564520LyJ;
import X.InterfaceC798150VCo;
import Y.ACListenerS43S0100000_6;
import Y.AObjectS146S0100000_6;
import Y.AObjectS157S0100000_19;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.drawable.Animatable;
import android.net.Uri;
import android.os.Bundle;
import android.text.Spannable;
import android.text.TextPaint;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.util.TypedValue;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.lighten.core.CircleOptions;
import com.bytedance.lighten.core.ISmartImageView;
import com.bytedance.lighten.core.ImageInfo;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.listener.DummyImageDisplayListener;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.business.common.AccountSpannableFactory;
import com.ss.android.ugc.aweme.account.business.common.BaseAccountLoginFragment;
import com.ss.android.ugc.aweme.account.business.common.Step;
import com.ss.android.ugc.aweme.account.business.trusted.TrustedEnvFragmentConfig;
import com.ss.android.ugc.aweme.account.business.ui.AccountActionState;
import com.ss.android.ugc.aweme.account.business.ui.AccountPrivacyView;
import com.ss.android.ugc.aweme.account.business.ui.DuxAccountActionButton;
import com.ss.android.ugc.aweme.account.log.AccountLog;
import com.ss.android.ugc.aweme.im.extension.ViewExtensionKt;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS544S0200000_19;
import kotlin.jvm.internal.ALambdaS850S0100000_19;
import kotlin.jvm.internal.ALambdaS903S0100000_19;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* loaded from: classes13.dex */
public abstract class BaseTrustedEnvLogicFragment extends BaseAccountLoginFragment implements View.OnClickListener, InterfaceC798150VCo {
    public TrustedEnvViewModel T;
    public boolean U;
    public Map<Integer, View> R = new LinkedHashMap();
    public final Step S = Step.TRUSTED_ENV_LOGIN;
    public final Lazy V = LazyKt__LazyJVMKt.lazy(new ALambdaS850S0100000_19(this, 342));
    public final Lazy W = LazyKt__LazyJVMKt.lazy(new ALambdaS850S0100000_19(this, 343));

    /* renamed from: X, reason: collision with root package name */
    public final Lazy f8442X = LazyKt__LazyJVMKt.lazy(new ALambdaS850S0100000_19(this, 344));

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountLoginFragment, com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/account/business/trusted/BaseTrustedEnvLogicFragment";
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountLoginFragment, com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "BaseTrustedEnvLogicFragment";
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final String getSuggestMethod() {
        return "trustdevice_one_click";
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountLoginFragment
    public final boolean kW(JSONObject extra) {
        Intrinsics.checkNotNullParameter(extra, "extra");
        return true;
    }

    @Override // X.InterfaceC798150VCo
    public boolean lb() {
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

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final String VV() {
        return String.valueOf(Step.TRUSTED_ENV_LOGIN.getValue());
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountLoginFragment
    public final DuxAccountActionButton gW() {
        return (DuxAccountActionButton) _$_findCachedViewById(R.id._08b_res_0x7f0ab0df);
    }

    public final TrustedEnvViewModel oW() {
        TrustedEnvViewModel trustedEnvViewModel = this.T;
        if (trustedEnvViewModel != null) {
            return trustedEnvViewModel;
        }
        Intrinsics.throwUninitializedPropertyAccessException("trustedViewModel");
        return null;
    }

    public void initViews() {
        CharSequence text;
        AccountPrivacyView accountPrivacyView;
        if (getContext() == null) {
            return;
        }
        if (((Boolean) this.V.getValue()).booleanValue()) {
            LinearLayout linearLayout = (LinearLayout) _$_findCachedViewById(R.id.rpd);
            if (linearLayout != null) {
                float f = 12;
                float f2 = 1;
                new C0VC7(linearLayout, new C0VDR(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 64, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), oW(), new C05CM() { // from class: X.0VC6
                    @Override // X.C05CM
                    public final void LIZ(TrustedEnvFragmentConfig config) {
                        Intrinsics.checkNotNullParameter(config, "config");
                        AccountPrivacyView accountPrivacyView2 = (AccountPrivacyView) this.LIZ._$_findCachedViewById(R.id._08e_res_0x7f0ab0e2);
                        if (accountPrivacyView2 != null && accountPrivacyView2.LJFF()) {
                            AccountLog.LIZJ("BaseTrustedEnvLogicFragment", "AccountPrivacyDialog is showing, do not jump");
                        } else {
                            if (this.LIZ.oW().c.getValue() == AccountActionState.LOADING) {
                                return;
                            }
                            this.LIZ.pW(config);
                        }
                    }
                }).LIZ((List) this.W.getValue());
                for (View view : CollectionsKt__CollectionsKt.listOf((Object[]) new View[]{_$_findCachedViewById(R.id.user_name), _$_findCachedViewById(R.id.avatar), _$_findCachedViewById(R.id._08b_res_0x7f0ab0df), _$_findCachedViewById(R.id.rp), _$_findCachedViewById(R.id.p0_), _$_findCachedViewById(R.id.p0__res_0x7f0a6a55), _$_findCachedViewById(R.id.e88)})) {
                    if (view != null) {
                        ViewExtensionKt.LJFF(view);
                    }
                }
            }
        } else {
            TextView textView = (TextView) _$_findCachedViewById(R.id.user_name);
            if (textView != null) {
                textView.setText(((TrustedEnvFragmentConfig) this.f8442X.getValue()).b);
            }
            LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(((TrustedEnvFragmentConfig) this.f8442X.getValue()).c);
            lightenImageRequestBuilderLoad.bitmapConfig(Bitmap.Config.ARGB_8888);
            lightenImageRequestBuilderLoad.into((ISmartImageView) _$_findCachedViewById(R.id.avatar));
            lightenImageRequestBuilderLoad.LJIJI = R.drawable.ic_img_signin_defaultavatar;
            lightenImageRequestBuilderLoad.placeholder(R.drawable.__res_0x7f080a52);
            CircleOptions.Builder builderNewBuilder = CircleOptions.newBuilder();
            builderNewBuilder.roundAsCircle(true);
            builderNewBuilder.LIZIZ = 1.0f;
            Context context = getContext();
            Intrinsics.checkNotNull(context);
            builderNewBuilder.LIZJ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f0603eb);
            lightenImageRequestBuilderLoad.circle(builderNewBuilder.build());
            lightenImageRequestBuilderLoad.callerId("BaseTrustedEnvLogicFragment");
            lightenImageRequestBuilderLoad.display(new DummyImageDisplayListener() { // from class: X.0VJ8
                @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
                public final void onComplete(Uri uri, View view2, ImageInfo imageInfo, Animatable animatable) {
                }

                @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
                public final void onFailed(Uri uri, View view2, Throwable th) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("load avatar failed, url: ");
                    sb.append(uri);
                    sb.append(", error: ");
                    sb.append(th);
                    AccountLog.LIZJ("BaseTrustedEnvLogicFragment", StringBuilderCache.release(sb));
                }
            });
            View view_$_findCachedViewById = _$_findCachedViewById(R.id._08b_res_0x7f0ab0df);
            if (view_$_findCachedViewById != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view_$_findCachedViewById, this);
            }
            C1362860lSb.LIZJ(_$_findCachedViewById(R.id._08b_res_0x7f0ab0df));
            TrustedEnvViewModel trustedEnvViewModelOW = oW();
            trustedEnvViewModelOW.c.observe(this, new AObjectS157S0100000_19(this, 16));
            trustedEnvViewModelOW.d.observe(this, new AObjectS146S0100000_6(this, 111));
            trustedEnvViewModelOW.e.observe(this, new AObjectS146S0100000_6(this, 112));
            View view_$_findCachedViewById2 = _$_findCachedViewById(R.id.rpd);
            if (view_$_findCachedViewById2 != null) {
                view_$_findCachedViewById2.setVisibility(8);
            }
        }
        if (getContext() != null && (accountPrivacyView = (AccountPrivacyView) _$_findCachedViewById(R.id._08e_res_0x7f0ab0e2)) != null) {
            HashMap mapHashMapOf = MapsKt__MapsKt.hashMapOf(TuplesKt.to("enter_from", getEnterFrom()), TuplesKt.to("enter_method", getEnterMethod()), TuplesKt.to("login_suggest_method", "trustdevice_one_click"), TuplesKt.to("login_panel_type", getPanelType()));
            Lazy lazy = AccountSpannableFactory.LIZ;
            Context context2 = getContext();
            Intrinsics.checkNotNull(context2);
            AccountPrivacyView.LJIIIIZZ(accountPrivacyView, mapHashMapOf, AccountSpannableFactory.LIZLLL(context2, false, 6), null, 12);
            Context context3 = getContext();
            Intrinsics.checkNotNull(context3);
            accountPrivacyView.setPrivacySpannable(AccountSpannableFactory.LIZLLL(context3, false, 6));
        }
        String string = getString(R.string.__res_0x7f118535);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        DmtTextView dmtTextView = (DmtTextView) _$_findCachedViewById(R.id._08c_res_0x7f0ab0e0);
        if (dmtTextView == null || (text = dmtTextView.getText()) == null) {
            text = "";
        }
        int iIndexOf$default = StringsKt__StringsKt.indexOf$default(text, string, 0, false, 6, (Object) null);
        FragmentActivity activity = getActivity();
        Intrinsics.checkNotNull(activity);
        final int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(activity, R.color.__res_0x7f06093c);
        Spannable spannableNewSpannable = Spannable.Factory.getInstance().newSpannable(text);
        spannableNewSpannable.setSpan(new ClickableSpan() { // from class: X.0VCB
            @Override // android.text.style.ClickableSpan
            public final void onClick(View widget) {
                Intrinsics.checkNotNullParameter(widget, "widget");
                if (widget instanceof TextView) {
                    TextView textView2 = (TextView) widget;
                    if (textView2.getHighlightColor() != 0) {
                        textView2.setHighlightColor(0);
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
        View view_$_findCachedViewById3 = _$_findCachedViewById(R.id._08c_res_0x7f0ab0e0);
        if (view_$_findCachedViewById3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view_$_findCachedViewById3, new ACListenerS43S0100000_6(this, 405));
        }
        C564520LyJ.LIZ(_$_findCachedViewById(R.id._08c_res_0x7f0ab0e0));
        TextView textView2 = (TextView) _$_findCachedViewById(R.id._08c_res_0x7f0ab0e0);
        if (textView2 != null) {
            textView2.setText(spannableNewSpannable);
        }
        TextView textView3 = (TextView) _$_findCachedViewById(R.id._08c_res_0x7f0ab0e0);
        if (textView3 != null) {
            textView3.setHighlightColor(0);
        }
        TextView textView4 = (TextView) _$_findCachedViewById(R.id._08c_res_0x7f0ab0e0);
        if (textView4 != null) {
            textView4.setMovementMethod(LinkMovementMethod.getInstance());
        }
        AccountPrivacyView accountPrivacyView2 = (AccountPrivacyView) _$_findCachedViewById(R.id._08e_res_0x7f0ab0e2);
        if (accountPrivacyView2 != null) {
            accountPrivacyView2.LIZJ(this);
        }
        AccountPrivacyView accountPrivacyView3 = (AccountPrivacyView) _$_findCachedViewById(R.id._08e_res_0x7f0ab0e2);
        if (accountPrivacyView3 != null) {
            accountPrivacyView3.setOnCheckChangeListener(new ALambdaS903S0100000_19(this, 313));
        }
        AccountPrivacyView accountPrivacyView4 = (AccountPrivacyView) _$_findCachedViewById(R.id._08e_res_0x7f0ab0e2);
        if (accountPrivacyView4 != null) {
            accountPrivacyView4.setChecked(this.U);
        }
        oW().dl1((TrustedEnvFragmentConfig) this.f8442X.getValue());
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountLoginFragment, com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final boolean onInterceptError(JSONObject extra) {
        Intrinsics.checkNotNullParameter(extra, "extra");
        return super.onInterceptError(extra);
    }

    public final void pW(TrustedEnvFragmentConfig config) {
        Intrinsics.checkNotNullParameter(config, "config");
        AccountPrivacyView accountPrivacyView = (AccountPrivacyView) _$_findCachedViewById(R.id._08e_res_0x7f0ab0e2);
        if (accountPrivacyView != null) {
            AccountPrivacyView.LJI(accountPrivacyView, this, new ALambdaS544S0200000_19(this, config, 41), 2);
        }
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final void showErrorToast(String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        DmtToast.makeNeutralToast(getContext(), message).show();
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

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        Integer numValueOf;
        ViewEventTracker.onViewClick(view);
        if (view != null && (numValueOf = Integer.valueOf(view.getId())) != null && numValueOf.intValue() == R.id._08b_res_0x7f0ab0df) {
            pW((TrustedEnvFragmentConfig) this.f8442X.getValue());
        }
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountLoginFragment, com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        Intent intent;
        super.onCreate(bundle);
        TrustedEnvViewModel trustedEnvViewModel = (TrustedEnvViewModel) ViewModelProviders.of(this).get(TrustedEnvViewModel.class);
        Intrinsics.checkNotNullParameter(trustedEnvViewModel, "<set-?>");
        this.T = trustedEnvViewModel;
        TrustedEnvViewModel trustedEnvViewModelOW = oW();
        FragmentActivity activity = getActivity();
        if (activity != null) {
            intent = activity.getIntent();
        } else {
            intent = null;
        }
        trustedEnvViewModelOW.al1(this, intent, getArguments());
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountLoginFragment
    public final void ZV(Step nextStep, Bundle bundle) {
        Intrinsics.checkNotNullParameter(nextStep, "nextStep");
        super.ZV(nextStep, bundle);
        oW().Zk1(nextStep, bundle);
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountLoginFragment
    public final void jW(Step nextStep, Bundle bundle) {
        Intrinsics.checkNotNullParameter(nextStep, "nextStep");
        super.jW(nextStep, bundle);
        oW().bl1(nextStep, bundle);
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountLoginFragment, com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        initViews();
    }
}
