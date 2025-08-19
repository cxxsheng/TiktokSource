package com.ss.android.ugc.aweme.account.business.integration.ui;

import X.AnonymousClass0181;
import X.C010R;
import X.C010S;
import X.C0V5I;
import X.C0V5V;
import X.C0VCM;
import X.C0VCN;
import X.C0VCO;
import X.C0VCX;
import X.C0VD0;
import X.C0VD6;
import X.C0VDR;
import X.C0VIR;
import X.C0VJ6;
import X.C13365054u;
import X.C1EHZ;
import X.C564520LyJ;
import X.C793650Uy0;
import X.C797370V9o;
import X.C797380V9p;
import X.C797390V9q;
import X.C797400V9r;
import X.C797410V9s;
import X.C797420V9t;
import X.C797620VAn;
import X.C799900VJh;
import X.InterfaceC798150VCo;
import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.text.Spannable;
import android.text.TextPaint;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.avatar.DuxAvatar;
import com.bytedance.dux.toast.DuxToastV2;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.listener.DummyImageLoadListener;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.im.infra.utils.IMExtKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.business.common.AccountSpannableFactory;
import com.ss.android.ugc.aweme.account.business.common.BaseAccountLoginFragment;
import com.ss.android.ugc.aweme.account.business.common.Scene;
import com.ss.android.ugc.aweme.account.business.common.Step;
import com.ss.android.ugc.aweme.account.business.integration.IntegratedLoginViewModel;
import com.ss.android.ugc.aweme.account.business.integration.bean.IntegratedUser;
import com.ss.android.ugc.aweme.account.business.integration.bean.ShareInfo;
import com.ss.android.ugc.aweme.account.business.integration.ui.AccountIntegratedLoginContainerFragment;
import com.ss.android.ugc.aweme.account.business.login.open.DouyinOpenViewModel;
import com.ss.android.ugc.aweme.account.business.trusted.experiments.TrustedEnvStrategyExperiment;
import com.ss.android.ugc.aweme.account.business.ui.AccountActionState;
import com.ss.android.ugc.aweme.account.business.ui.AccountHeaderView;
import com.ss.android.ugc.aweme.account.business.ui.AccountMultiUserComponent;
import com.ss.android.ugc.aweme.account.business.ui.AccountPrivacyProtocolComponent;
import com.ss.android.ugc.aweme.account.business.ui.AccountRootComponent;
import com.ss.android.ugc.aweme.account.business.ui.DuxAccountActionButton;
import com.ss.android.ugc.aweme.account.experiment.AccountLoginPanelAccessPanelManagerExperiment;
import com.ss.android.ugc.aweme.account.log.AccountLog;
import com.ss.android.ugc.aweme.account.model.LoginPageInteractionTiming;
import com.ss.android.ugc.aweme.account.ui.button.CloseButton;
import com.ss.android.ugc.aweme.account.ui.dialog.LoginGuideThemeUiManager;
import com.ss.android.ugc.aweme.account.ui.theme.legou.LegouLoginNewStyleExp;
import com.ss.android.ugc.aweme.account.utils.AccountIntegratedMobUtils;
import com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.legou.biz.api.ILegouBizService;
import com.ss.android.ugc.aweme.legou.biz.api.LegouBizServiceDefault;
import com.ss.android.ugc.aweme.utils.NetworkUtils;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.aweme.utils.ViewExKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS377S0000000_19;
import kotlin.jvm.internal.ALambdaS850S0100000_19;
import kotlin.jvm.internal.ALambdaS903S0100000_19;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.reflect.KProperty;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes13.dex */
public final class AccountIntegratedLoginContainerFragment extends BaseAccountLoginFragment implements InterfaceC798150VCo {
    public static final /* synthetic */ KProperty<Object>[] v1;
    public IntegratedLoginViewModel S;
    public boolean V0;
    public IntegratedUser W;
    public final Step R = Step.INTEGRATED_LOGIN;
    public final Lazy T = LazyKt__LazyJVMKt.lazy(new ALambdaS850S0100000_19(this, 119));
    public final Lazy U = LazyKt__LazyJVMKt.lazy(new ALambdaS850S0100000_19(this, 120));
    public final Lazy V = LazyKt__LazyJVMKt.lazy(new ALambdaS850S0100000_19(this, 118));

    /* renamed from: X, reason: collision with root package name */
    public final C797370V9o f8387X = new C797370V9o(this);

    /* renamed from: Y, reason: collision with root package name */
    public final C0VCM f8388Y = new C0VCM(this);
    public final C797380V9p Z = new C797380V9p(this);
    public final C797390V9q H0 = new C797390V9q(this);
    public final C797400V9r L0 = new C797400V9r(this);
    public final C0VCO P0 = new C0VCO(this);
    public final C797410V9s b1 = new C797410V9s(this);
    public final C797420V9t g1 = new C797420V9t(this);
    public final C0VCN p1 = new C0VCN(this);
    public final boolean u1 = true;

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final String getFragmentName() {
        return "AccountIntegratedLoginContainerFragment";
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountLoginFragment, com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/account/business/integration/ui/AccountIntegratedLoginContainerFragment";
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountLoginFragment, com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "AccountIntegratedLoginContainerFragment";
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountLoginFragment
    public final boolean kW(JSONObject extra) {
        Intrinsics.checkNotNullParameter(extra, "extra");
        return false;
    }

    @Override // X.InterfaceC798150VCo
    public final boolean lb() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountLoginFragment
    public final Step aW() {
        return this.R;
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountLoginFragment
    public final boolean eW() {
        return this.u1;
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final Integer HV() {
        return Integer.valueOf(R.string.__res_0x7f1154a1);
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountLoginFragment
    public final DuxAccountActionButton gW() {
        return tW();
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final boolean onBackPressed() {
        return AW();
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final Function0<Unit> zV() {
        return new ALambdaS850S0100000_19(this, 115);
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final String VV() {
        return String.valueOf(Step.INTEGRATED_LOGIN.getValue());
    }

    public final DuxAvatar oW() {
        return (DuxAvatar) this.f8388Y.getValue(this, v1[1]);
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        IntegratedLoginViewModel integratedLoginViewModel = this.S;
        if (integratedLoginViewModel != null) {
            integratedLoginViewModel.Zk1();
        }
    }

    public final IntegratedUser rW() {
        return (IntegratedUser) this.V.getValue();
    }

    public final List<IntegratedUser> sW() {
        return (List) this.T.getValue();
    }

    public final DuxAccountActionButton tW() {
        return (DuxAccountActionButton) this.L0.getValue(this, v1[4]);
    }

    public final AccountMultiUserComponent vW() {
        return (AccountMultiUserComponent) this.P0.getValue(this, v1[5]);
    }

    public final AccountPrivacyProtocolComponent wW() {
        return (AccountPrivacyProtocolComponent) this.p1.getValue(this, v1[8]);
    }

    public final boolean yW() {
        return ((Boolean) this.U.getValue()).booleanValue();
    }

    public final boolean AW() {
        AccountActionState value;
        MutableLiveData<AccountActionState> mutableLiveData;
        IntegratedLoginViewModel integratedLoginViewModel = this.S;
        if (integratedLoginViewModel != null && (mutableLiveData = integratedLoginViewModel.a) != null) {
            value = mutableLiveData.getValue();
        } else {
            value = null;
        }
        if (value == AccountActionState.LOADING) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final int getLayout() {
        if (!KV() || !fW()) {
            return R.layout.__res_0x7f0d03b1;
        }
        return R.layout.__res_0x7f0d03b2;
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final String getSuggestMethod() {
        if (yW()) {
            return "notify_multi_account";
        }
        if (rW().LIZIZ()) {
            return "trustdevice_one_click";
        }
        return "normal_one_click";
    }

    @Override // X.InterfaceC798150VCo
    public final C0VD0 AC() {
        if (fW()) {
            return new C0VD0(-1, -1, -1, -1, -1, 96);
        }
        return new C0VD0(R.id.theme_background_image, R.id._0f5_res_0x7f0aac5a, R.id.login, R.id.title, R.id.e88, R.id.p0_, R.id.p0__res_0x7f0a6a55);
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final boolean TV() {
        if (KV() && UIUtils.getScreenHeight(getContext()) >= MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, AnonymousClass0181.LIZ, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))) {
            return true;
        }
        return false;
    }

    public final String uW() {
        if (yW()) {
            return "multiple_accounts";
        }
        if (rW().LIZ()) {
            return "douyin_group";
        }
        if (rW().LIZIZ()) {
            return "trust_user";
        }
        return "";
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(AccountIntegratedLoginContainerFragment.class, MiPushMessage.KEY_TITLE, "getTitle()Lcom/bytedance/dux/text/DuxTextView;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(AccountIntegratedLoginContainerFragment.class, "avatar", "getAvatar()Lcom/bytedance/dux/avatar/DuxAvatar;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(AccountIntegratedLoginContainerFragment.class, "userName", "getUserName()Lcom/bytedance/dux/text/DuxTextView;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(AccountIntegratedLoginContainerFragment.class, MiPushMessage.KEY_DESC, "getDescription()Lcom/bytedance/dux/text/DuxTextView;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(AccountIntegratedLoginContainerFragment.class, "login", "getLogin()Lcom/ss/android/ugc/aweme/account/business/ui/DuxAccountActionButton;", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(AccountIntegratedLoginContainerFragment.class, "multiUserComponent", "getMultiUserComponent()Lcom/ss/android/ugc/aweme/account/business/ui/AccountMultiUserComponent;", 0);
        Reflection.property1(propertyReference1Impl6);
        PropertyReference1Impl propertyReference1Impl7 = new PropertyReference1Impl(AccountIntegratedLoginContainerFragment.class, "defaultLoginView", "getDefaultLoginView()Lcom/bytedance/dux/text/DuxTextView;", 0);
        Reflection.property1(propertyReference1Impl7);
        PropertyReference1Impl propertyReference1Impl8 = new PropertyReference1Impl(AccountIntegratedLoginContainerFragment.class, "loginContainer", "getLoginContainer()Landroidx/constraintlayout/widget/ConstraintLayout;", 0);
        Reflection.property1(propertyReference1Impl8);
        PropertyReference1Impl propertyReference1Impl9 = new PropertyReference1Impl(AccountIntegratedLoginContainerFragment.class, "privacyProtocolComponent", "getPrivacyProtocolComponent()Lcom/ss/android/ugc/aweme/account/business/ui/AccountPrivacyProtocolComponent;", 0);
        Reflection.property1(propertyReference1Impl9);
        v1 = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6, propertyReference1Impl7, propertyReference1Impl8, propertyReference1Impl9};
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountLoginFragment
    public final void YV() {
        MutableLiveData<AccountActionState> mutableLiveData;
        ShareInfo shareInfo;
        int i;
        AccountHeaderView accountHeaderView;
        String string;
        int length;
        C0VDR c0vdr;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        MutableLiveData<Pair<Integer, String>> mutableLiveData2;
        if (yW()) {
            if (fW()) {
                float f = 8;
                c0vdr = new C0VDR(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 48, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 14, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), 0, 0);
            } else {
                int iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 64, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                float f2 = 12;
                int iRoundToInt2 = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                int iRoundToInt3 = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                int iRoundToInt4 = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                float f3 = 1;
                c0vdr = new C0VDR(iRoundToInt, iRoundToInt2, iRoundToInt3, iRoundToInt4, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f3, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f3, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            }
            AccountMultiUserComponent accountMultiUserComponentVW = vW();
            if (accountMultiUserComponentVW != null) {
                accountMultiUserComponentVW.LJIJJLI(this, new C0VD6(c0vdr, sW(), 12), new ALambdaS903S0100000_19(this, 92));
            }
            AccountMultiUserComponent accountMultiUserComponentVW2 = vW();
            if (accountMultiUserComponentVW2 != null) {
                ViewExtensionsKt.LJIIIIZZ(accountMultiUserComponentVW2);
            }
            C797380V9p c797380V9p = this.Z;
            KProperty<Object>[] kPropertyArr = v1;
            View view = (View) c797380V9p.getValue(this, kPropertyArr[2]);
            if (view != null) {
                ViewExtensionsKt.makeGone(view);
            }
            DuxAvatar duxAvatarOW = oW();
            if (duxAvatarOW != null) {
                ViewExtensionsKt.makeGone(duxAvatarOW);
            }
            DuxAccountActionButton duxAccountActionButtonTW = tW();
            if (duxAccountActionButtonTW != null) {
                ViewExtensionsKt.makeGone(duxAccountActionButtonTW);
            }
            View view2 = (View) this.H0.getValue(this, kPropertyArr[3]);
            if (view2 != null) {
                ViewExtensionsKt.makeGone(view2);
            }
            View[] viewArr = new View[3];
            View view3 = getView();
            if (view3 != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id.p0_);
            } else {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
            }
            viewArr[0] = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
            View view4 = getView();
            if (view4 != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view4, R.id.p0__res_0x7f0a6a55);
            } else {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = null;
            }
            viewArr[1] = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
            View view5 = getView();
            if (view5 != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view5, R.id.e88);
            } else {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = null;
            }
            viewArr[2] = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
            for (View view6 : CollectionsKt__CollectionsKt.listOf((Object[]) viewArr)) {
                if (view6 != null) {
                    ViewExtensionsKt.makeGone(view6);
                }
            }
            IntegratedLoginViewModel integratedLoginViewModel = this.S;
            if (integratedLoginViewModel != null && (mutableLiveData2 = integratedLoginViewModel.b) != null) {
                Object context = getContext();
                Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.lifecycle.LifecycleOwner");
                mutableLiveData2.observe((LifecycleOwner) context, new C13365054u(new ALambdaS903S0100000_19(this, 94)));
            }
            MutableLiveData<Boolean> mutableLiveData3 = ((C0VCX) this.I.getValue()).b;
            Object context2 = getContext();
            Intrinsics.checkNotNull(context2, "null cannot be cast to non-null type androidx.lifecycle.LifecycleOwner");
            mutableLiveData3.observe((LifecycleOwner) context2, new C13365054u(new ALambdaS903S0100000_19(this, 96)));
        } else {
            AccountMultiUserComponent accountMultiUserComponentVW3 = vW();
            if (accountMultiUserComponentVW3 != null) {
                ViewExtensionsKt.makeGone(accountMultiUserComponentVW3);
            }
            C797380V9p c797380V9p2 = this.Z;
            KProperty<Object>[] kPropertyArr2 = v1;
            View view7 = (View) c797380V9p2.getValue(this, kPropertyArr2[2]);
            if (view7 != null) {
                ViewExtensionsKt.LJIIIIZZ(view7);
            }
            DuxAvatar duxAvatarOW2 = oW();
            if (duxAvatarOW2 != null) {
                ViewExtensionsKt.LJIIIIZZ(duxAvatarOW2);
            }
            if (!rW().LIZIZ() && rW().LIZ() && (shareInfo = rW().e) != null) {
                View view8 = (View) this.H0.getValue(this, kPropertyArr2[3]);
                if (view8 != null) {
                    ViewExtensionsKt.LJIIIIZZ(view8);
                }
                TextView textView = (TextView) this.H0.getValue(this, kPropertyArr2[3]);
                if (textView != null) {
                    int i2 = shareInfo.a;
                    if (i2 != 1128 && i2 == 2329) {
                        i = R.string.__res_0x7f11084c;
                    } else {
                        i = R.string.__res_0x7f11084a;
                    }
                    textView.setText(i);
                }
            }
            TextView textView2 = (TextView) this.Z.getValue(this, kPropertyArr2[2]);
            if (textView2 != null) {
                textView2.setText(rW().b);
            }
            LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(rW().c);
            lightenImageRequestBuilderLoad.with(getContext());
            lightenImageRequestBuilderLoad.loadBitmap(new DummyImageLoadListener() { // from class: X.0VCV
                @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                public final void onFailed(Throwable th) {
                    DuxAvatar duxAvatarOW3 = this.a.oW();
                    if (duxAvatarOW3 != null) {
                        duxAvatarOW3.setAvatar(R.drawable.ic_img_signin_defaultavatar);
                    }
                }

                @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                public final void onCompleted(Bitmap bitmap) {
                    if (bitmap == null) {
                        DuxAvatar duxAvatarOW3 = this.a.oW();
                        if (duxAvatarOW3 != null) {
                            duxAvatarOW3.setAvatar(R.drawable.ic_img_signin_defaultavatar);
                            return;
                        }
                        return;
                    }
                    DuxAvatar duxAvatarOW4 = this.a.oW();
                    if (duxAvatarOW4 == null) {
                        return;
                    }
                    duxAvatarOW4.setAvatar(bitmap);
                }
            });
            DuxAccountActionButton duxAccountActionButtonTW2 = tW();
            if (duxAccountActionButtonTW2 != null) {
                ViewExtensionsKt.LJIIIIZZ(duxAccountActionButtonTW2);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxAccountActionButtonTW2, new ACListenerS40S0100000_2(this, 1259));
                duxAccountActionButtonTW2.setEnabled(true);
                duxAccountActionButtonTW2.addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: X.0VCa
                    @Override // android.view.View.OnAttachStateChangeListener
                    public final void onViewAttachedToWindow(View v) {
                        Intrinsics.checkNotNullParameter(v, "v");
                    }

                    @Override // android.view.View.OnAttachStateChangeListener
                    public final void onViewDetachedFromWindow(View v) {
                        Intrinsics.checkNotNullParameter(v, "v");
                        IntegratedLoginViewModel integratedLoginViewModel2 = this.a.S;
                        if (integratedLoginViewModel2 != null) {
                            integratedLoginViewModel2.Zk1();
                        }
                    }
                });
            }
            IntegratedLoginViewModel integratedLoginViewModel2 = this.S;
            if (integratedLoginViewModel2 != null && (mutableLiveData = integratedLoginViewModel2.a) != null) {
                mutableLiveData.observe(getViewLifecycleOwner(), new C13365054u(new ALambdaS903S0100000_19(this, 98)));
            }
        }
        AccountPrivacyProtocolComponent accountPrivacyProtocolComponentWW = wW();
        if (accountPrivacyProtocolComponentWW != null) {
            boolean z = this.V0;
            Lazy lazy = AccountSpannableFactory.LIZ;
            Context contextRequireContext = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
            Spannable spannableLIZLLL = AccountSpannableFactory.LIZLLL(contextRequireContext, false, 6);
            Context contextRequireContext2 = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext2, "requireContext(...)");
            accountPrivacyProtocolComponentWW.D1(this, new C797620VAn(z, spannableLIZLLL, AccountSpannableFactory.LIZLLL(contextRequireContext2, false, 6), Boolean.TRUE, 24), new ALambdaS903S0100000_19(this, 97));
        }
        TextView textView3 = (TextView) this.b1.getValue(this, v1[6]);
        if (textView3 != null) {
            Context context3 = getContext();
            if (context3 != null) {
                string = context3.getString(R.string.__res_0x7f1101a7);
            } else {
                string = null;
            }
            final int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(requireActivity(), R.color.__res_0x7f06093c);
            Spannable spannableNewSpannable = Spannable.Factory.getInstance().newSpannable(string);
            ClickableSpan clickableSpan = new ClickableSpan() { // from class: X.0VCR
                @Override // android.text.style.ClickableSpan
                public final void onClick(View widget) {
                    Intrinsics.checkNotNullParameter(widget, "widget");
                    if (widget instanceof TextView) {
                        TextView textView4 = (TextView) widget;
                        if (textView4.getHighlightColor() != 0) {
                            textView4.setHighlightColor(0);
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
            };
            if (string != null) {
                length = string.length();
            } else {
                length = 0;
            }
            spannableNewSpannable.setSpan(clickableSpan, 0, length, 33);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView3, new ACListenerS40S0100000_2(this, 1258));
            C564520LyJ.LIZ(textView3);
            textView3.setText(spannableNewSpannable);
            textView3.setHighlightColor(0);
            textView3.setMovementMethod(LinkMovementMethod.getInstance());
        }
        AccountHeaderView accountHeaderView2 = this.A;
        if (accountHeaderView2 != null) {
            accountHeaderView2.setInterceptRightClick(new ALambdaS850S0100000_19(this, 116));
        }
        if (!fW() && (accountHeaderView = this.A) != null) {
            accountHeaderView.setInterceptLeftClick(new ALambdaS850S0100000_19(this, 117));
        }
        AccountRootComponent accountRootComponentDW = dW();
        if (accountRootComponentDW != null) {
            accountRootComponentDW.LJ(this, new C799900VJh(null, 63), new ALambdaS903S0100000_19(this, 91));
        }
        AccountIntegratedMobUtils.LJIIIIZZ(this, sW());
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountLoginFragment, com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (sW().isEmpty()) {
            AccountLog.LIZJ("IntegratedLoginFragment", "onCreate, integratedUsers is empty");
            onInterceptError(new JSONObject());
        }
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final void showErrorToast(String message) {
        IntegratedUser integratedUser;
        IntegratedUser integratedUser2;
        String str;
        Intrinsics.checkNotNullParameter(message, "message");
        IntegratedLoginViewModel integratedLoginViewModel = this.S;
        if (integratedLoginViewModel != null && (integratedUser2 = integratedLoginViewModel.e) != null && (str = integratedUser2.a) != null) {
            TrustedEnvStrategyExperiment.LIZLLL(str);
        }
        IntegratedLoginViewModel integratedLoginViewModel2 = this.S;
        if (integratedLoginViewModel2 != null && integratedLoginViewModel2.e != null && integratedLoginViewModel2 != null && (integratedUser = integratedLoginViewModel2.e) != null && !integratedUser.LIZ() && !KV()) {
            IntegratedLoginViewModel integratedLoginViewModel3 = this.S;
            if (integratedLoginViewModel3 != null) {
                integratedLoginViewModel3.el1(this);
                return;
            }
            return;
        }
        if (this.S == null) {
            return;
        }
        IntegratedLoginViewModel.bl1(this);
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final void vV(C793650Uy0 builder) {
        Intrinsics.checkNotNullParameter(builder, "builder");
        uV(builder);
        builder.LJ(MapsKt__MapsKt.hashMapOf(TuplesKt.to("account_source", AccountIntegratedMobUtils.LIZIZ(sW())), TuplesKt.to("login_method", "integrated_one_click"), TuplesKt.to("is_integrated_verify_panel", ProfileManager.VERSION)));
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountLoginFragment
    public final void lW(int i) {
        View view;
        super.lW(i);
        if (i != 1) {
            if (i == 2 && (view = (View) this.g1.getValue(this, v1[7])) != null) {
                IMExtKt.LJIILL(view, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 40, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                return;
            }
            return;
        }
        View view2 = (View) this.g1.getValue(this, v1[7]);
        if (view2 == null) {
            return;
        }
        IMExtKt.LJIILL(view2, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 104, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
    }

    public final HashMap<String, String> pW(JSONObject jSONObject) {
        String str;
        IntegratedUser integratedUser;
        HashMap<String, String> mapLJIIL = AccountIntegratedMobUtils.LJIIL(jSONObject);
        mapLJIIL.put("login_method", "integrated_one_click");
        if (sW().size() > 1) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        mapLJIIL.put("is_notify_multi_account", str);
        IntegratedLoginViewModel integratedLoginViewModel = this.S;
        if (integratedLoginViewModel != null) {
            integratedUser = integratedLoginViewModel.e;
        } else {
            integratedUser = null;
        }
        mapLJIIL.put("account_source", AccountIntegratedMobUtils.LIZ(integratedUser));
        String str2 = mapLJIIL.get("login_through_method");
        if (StringExtKt.isNotNullOrEmpty(str2)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str2);
            sb.append(",normal_share_login");
            mapLJIIL.put("login_through_method", StringBuilderCache.release(sb));
            return mapLJIIL;
        }
        mapLJIIL.put("login_through_method", "normal_share_login");
        return mapLJIIL;
    }

    public final void zW(IntegratedUser user) {
        View viewLIZ;
        C1EHZ<C797620VAn> uiStateDiffer;
        FragmentActivity activity;
        Intent intent;
        MutableLiveData<AccountActionState> mutableLiveData;
        Intrinsics.checkNotNullParameter(user, "user");
        AccountRootComponent accountRootComponentDW = dW();
        AccountActionState value = null;
        if (accountRootComponentDW != null) {
            viewLIZ = accountRootComponentDW.LIZ();
        } else {
            viewLIZ = null;
        }
        if (NoDoubleClickUtils.isDoubleClick(viewLIZ)) {
            return;
        }
        AccountPrivacyProtocolComponent accountPrivacyProtocolComponentWW = wW();
        if (accountPrivacyProtocolComponentWW != null && accountPrivacyProtocolComponentWW.b.LJFF()) {
            AccountLog.LIZJ("IntegratedLoginFragment", "AccountPrivacyDialog is showing, do not jump");
            return;
        }
        IntegratedLoginViewModel integratedLoginViewModel = this.S;
        if (integratedLoginViewModel != null && (mutableLiveData = integratedLoginViewModel.a) != null) {
            value = mutableLiveData.getValue();
        }
        if (value == AccountActionState.LOADING) {
            return;
        }
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        if (!NetworkUtils.isNetworkAvailable(contextRequireContext)) {
            DuxToastV2 duxToastV2 = DuxToastV2.INSTANCE;
            Context contextRequireContext2 = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext2, "requireContext(...)");
            DuxToastV2.makeShowSystemToast$default(duxToastV2, contextRequireContext2, "请检查网络连接后重试", null, null, 0, false, null, false, 252, null);
            return;
        }
        if (AccountLoginPanelAccessPanelManagerExperiment.LIZ() && (activity = getActivity()) != null && (intent = activity.getIntent()) != null) {
            intent.putExtra("close_timing", LoginPageInteractionTiming.OTHER.getValue());
        }
        this.W = user;
        AccountPrivacyProtocolComponent accountPrivacyProtocolComponentWW2 = wW();
        if (accountPrivacyProtocolComponentWW2 != null && (uiStateDiffer = accountPrivacyProtocolComponentWW2.getUiStateDiffer()) != null) {
            uiStateDiffer.LIZLLL(AFLambdaS377S0000000_19.get$arr$(137));
        }
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountLoginFragment
    public final void ZV(Step nextStep, Bundle bundle) {
        Intrinsics.checkNotNullParameter(nextStep, "nextStep");
        super.ZV(nextStep, bundle);
        if (bundle == null && (bundle = getArguments()) == null) {
            bundle = new Bundle();
        }
        bundle.remove("from_last_page_manually");
        C0V5I.LJII(this, nextStep, Boolean.TRUE, null, bundle);
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountLoginFragment
    public final void jW(Step nextStep, Bundle bundle) {
        Intrinsics.checkNotNullParameter(nextStep, "nextStep");
        super.jW(nextStep, bundle);
        if (bundle == null && (bundle = getArguments()) == null) {
            bundle = new Bundle();
        }
        bundle.remove("from_last_page_manually");
        C0V5I.LJII(this, nextStep, Boolean.FALSE, null, bundle);
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountLoginFragment, com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(final View view, Bundle bundle) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        ViewGroup.LayoutParams layoutParams;
        Intrinsics.checkNotNullParameter(view, "view");
        this.S = (IntegratedLoginViewModel) ViewModelProviders.of(this).get(IntegratedLoginViewModel.class);
        super.onViewCreated(view, bundle);
        CloseButton closeView = null;
        if (fW()) {
            TextView textView = (TextView) this.f8387X.getValue(this, v1[0]);
            if (textView != null) {
                textView.setText(C0VJ6.LIZ(getArguments()));
            }
        } else if (!BV().LIZ()) {
            NV((TextView) this.f8387X.getValue(this, v1[0]), null);
        } else if (!KV() && LegouLoginNewStyleExp.LIZ() && yW()) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(requireView(), R.id.e88);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                ViewExtensionsKt.makeGone(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(requireView(), R.id.p0_);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
                ViewExtensionsKt.LJIIIIZZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2);
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(requireView(), R.id.p0__res_0x7f0a6a55);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 != null) {
                ViewExtensionsKt.LJIIIIZZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3);
            }
            SmartImageView smartImageViewLIZIZ = BV().LIZIZ();
            if (smartImageViewLIZIZ != null && (layoutParams = smartImageViewLIZIZ.getLayoutParams()) != null) {
                layoutParams.height = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 370, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            }
            DuxAccountActionButton duxAccountActionButtonTW = tW();
            if (duxAccountActionButtonTW != null) {
                ViewGroup.LayoutParams layoutParams2 = duxAccountActionButtonTW.getLayoutParams();
                if ((layoutParams2 instanceof ConstraintLayout.LayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams2) != null) {
                    marginLayoutParams.topMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 74, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                }
            }
            View view2 = (View) this.f8387X.getValue(this, v1[0]);
            if (view2 != null) {
                ViewExKt.LIZJ(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 173, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), view2);
            }
        }
        if (fW() && KV()) {
            LoginGuideThemeUiManager loginGuideThemeUiManager = LoginGuideThemeUiManager.LIZ;
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.d0e);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._0f5_res_0x7f0aac5a);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
            SmartImageView smartImageView = (SmartImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.theme_background_image);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "findViewById(...)");
            SmartImageView smartImageView2 = (SmartImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
            AccountHeaderView accountHeaderView = this.A;
            if (accountHeaderView != null) {
                closeView = accountHeaderView.getCloseView();
            }
            TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.title);
            TextView textView3 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.e88);
            DuxAccountActionButton duxAccountActionButton = (DuxAccountActionButton) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.login);
            Bundle arguments = getArguments();
            if (arguments == null) {
                arguments = new Bundle();
            }
            loginGuideThemeUiManager.LIZIZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, smartImageView, smartImageView2, closeView, textView2, textView3, duxAccountActionButton, arguments, false, this.A);
        }
        ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
        if (viewTreeObserver != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnDrawListener(viewTreeObserver, new ViewTreeObserver.OnDrawListener() { // from class: X.0VCe
                @Override // android.view.ViewTreeObserver.OnDrawListener
                public final void onDraw() {
                    C798060VCf c798060VCf;
                    C798320VDf c798320VDf;
                    AccountIntegratedLoginContainerFragment accountIntegratedLoginContainerFragment = this.a;
                    Iterator<T> it = accountIntegratedLoginContainerFragment.sW().iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        Object next = it.next();
                        if (((IntegratedUser) next).LIZIZ()) {
                            if (next != null) {
                                C798300VDd c798300VDd = C798360VDj.LIZ;
                                if (c798300VDd.LIZIZ && (c798320VDf = c798300VDd.LIZLLL) != null) {
                                    c798320VDf.LIZJ = ((System.currentTimeMillis() - c798300VDd.LIZ) - c798320VDf.LIZIZ) - c798320VDf.LIZ;
                                }
                            }
                        }
                    }
                    Iterator<T> it2 = accountIntegratedLoginContainerFragment.sW().iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            break;
                        }
                        Object next2 = it2.next();
                        if (((IntegratedUser) next2).LIZ()) {
                            if (next2 != null) {
                                C798300VDd c798300VDd2 = C798360VDj.LIZ;
                                if (c798300VDd2.LIZIZ && (c798060VCf = c798300VDd2.LJ) != null) {
                                    c798060VCf.LIZJ = ((System.currentTimeMillis() - c798300VDd2.LIZ) - c798060VCf.LIZIZ) - c798060VCf.LIZ;
                                }
                            }
                        }
                    }
                    C798300VDd c798300VDd3 = C798360VDj.LIZ;
                    String strUW = accountIntegratedLoginContainerFragment.uW();
                    C793650Uy0 c793650Uy0 = new C793650Uy0();
                    accountIntegratedLoginContainerFragment.appendCommonParams(c793650Uy0, MapsKt__MapsKt.hashMapOf(TuplesKt.to("login_suggest_method", accountIntegratedLoginContainerFragment.getSuggestMethod()), TuplesKt.to("account_source", AccountIntegratedMobUtils.LIZIZ(accountIntegratedLoginContainerFragment.sW())), TuplesKt.to("is_integrated_verify_panel", ProfileManager.VERSION), TuplesKt.to("trust_account_num", String.valueOf(AccountIntegratedMobUtils.LIZLLL(accountIntegratedLoginContainerFragment.sW()))), TuplesKt.to("normal_account_num", String.valueOf(AccountIntegratedMobUtils.LIZJ(accountIntegratedLoginContainerFragment.sW())))));
                    c798300VDd3.LJ(strUW, c793650Uy0);
                    final View view3 = view;
                    TimonTransmit.android_view_View_post(view3, new Runnable() { // from class: X.0VCg
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            ViewTreeObserver viewTreeObserver2 = view3.getViewTreeObserver();
                            if (viewTreeObserver2 != null) {
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnDrawListener(viewTreeObserver2, this);
                            }
                        }
                    });
                }
            });
        }
        ILegouBizService iLegouBizServiceLJJIJLIJ = LegouBizServiceDefault.LJJIJLIJ();
        fW();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(requireView(), R.id._43f_res_0x7f0ac94a);
        iLegouBizServiceLJJIJLIJ.LJIJ(new ALambdaS903S0100000_19(this, 100));
    }

    @Override // androidx.fragment.app.Fragment
    public final void onActivityResult(int i, int i2, Intent intent) {
        IntegratedLoginViewModel integratedLoginViewModel;
        DouyinOpenViewModel douyinOpenViewModel;
        boolean zPush = SceneContextTracker.push(this, "onActivityResult", "fragment");
        super.onActivityResult(i, i2, intent);
        if (i == 100 && (integratedLoginViewModel = this.S) != null && (douyinOpenViewModel = integratedLoginViewModel.d) != null && !douyinOpenViewModel.c) {
            douyinOpenViewModel.d.setValue(Boolean.FALSE);
        }
        C0VIR.LIZIZ(i, i2, intent);
        SceneContextTracker.pop(zPush);
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountLoginFragment, com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final boolean onInterceptError(int i, String str, Scene scene, Step step, JSONObject extra) {
        IntegratedUser integratedUser;
        IntegratedLoginViewModel integratedLoginViewModel;
        IntegratedLoginViewModel integratedLoginViewModel2;
        IntegratedUser integratedUser2;
        IntegratedLoginViewModel integratedLoginViewModel3;
        IntegratedUser integratedUser3;
        String errorMsg = str;
        Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(step, "step");
        Intrinsics.checkNotNullParameter(extra, "extra");
        boolean zContains = IntegratedLoginFragmentDelegate.r.contains(Integer.valueOf(i));
        String str2 = ProfileManager.VERSION;
        boolean zYk1 = false;
        if (zContains) {
            if (CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{6, 999}).contains(Integer.valueOf(i))) {
                errorMsg = "请先检查网络连接后重试";
            }
            DuxToastV2 duxToastV2 = DuxToastV2.INSTANCE;
            FragmentActivity fragmentActivityRequireActivity = requireActivity();
            Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
            DuxToastV2.makeShowSystemToast$default(duxToastV2, fragmentActivityRequireActivity, errorMsg, null, null, 0, false, null, false, 252, null);
            if (this.S != null) {
                Pair[] pairArr = new Pair[3];
                if (sW().size() <= 1) {
                    str2 = "0";
                }
                pairArr[0] = TuplesKt.to("is_notify_multi_account", str2);
                IntegratedLoginViewModel integratedLoginViewModel4 = this.S;
                if (integratedLoginViewModel4 != null) {
                    integratedUser3 = integratedLoginViewModel4.e;
                } else {
                    integratedUser3 = null;
                }
                pairArr[1] = TuplesKt.to("account_source", AccountIntegratedMobUtils.LIZ(integratedUser3));
                pairArr[2] = TuplesKt.to("login_method", "integrated_one_click");
                IntegratedLoginViewModel.dl1(this, extra, MapsKt__MapsKt.hashMapOf(pairArr));
            }
            IntegratedLoginViewModel integratedLoginViewModel5 = this.S;
            if (integratedLoginViewModel5 != null) {
                integratedLoginViewModel5.Zk1();
            }
            return true;
        }
        if (!ArraysKt___ArraysKt.contains(C010R.LIZ, i) && (integratedLoginViewModel2 = this.S) != null && (integratedUser2 = integratedLoginViewModel2.e) != null && integratedUser2.LIZ() && !extra.optBoolean("share_login_fail", false)) {
            HashMap<String, String> map = new HashMap<>();
            JSONObject jSONObjectOptJSONObject = extra.optJSONObject("monitor_info");
            if (jSONObjectOptJSONObject != null) {
                C0V5V.LIZ(jSONObjectOptJSONObject.optString("failure_stage", ""), new ALambdaS903S0100000_19((HashMap) map, (HashMap<String, String>) 99));
            }
            HashMap<String, String> mapPW = pW(extra);
            IntegratedLoginViewModel integratedLoginViewModel6 = this.S;
            if ((integratedLoginViewModel6 == null || !(zYk1 = integratedLoginViewModel6.Yk1(this, mapPW, map))) && (integratedLoginViewModel3 = this.S) != null) {
                integratedLoginViewModel3.Zk1();
            }
            return zYk1;
        }
        if (ArraysKt___ArraysKt.contains(C010S.LIZ, i) && (integratedLoginViewModel = this.S) != null) {
            integratedLoginViewModel.Zk1();
        }
        if (!extra.optBoolean("share_login_fail", false) && this.S != null) {
            Pair[] pairArr2 = new Pair[3];
            if (sW().size() <= 1) {
                str2 = "0";
            }
            pairArr2[0] = TuplesKt.to("is_notify_multi_account", str2);
            IntegratedLoginViewModel integratedLoginViewModel7 = this.S;
            if (integratedLoginViewModel7 != null) {
                integratedUser = integratedLoginViewModel7.e;
            } else {
                integratedUser = null;
            }
            pairArr2[1] = TuplesKt.to("account_source", AccountIntegratedMobUtils.LIZ(integratedUser));
            pairArr2[2] = TuplesKt.to("login_method", "integrated_one_click");
            IntegratedLoginViewModel.dl1(this, extra, MapsKt__MapsKt.hashMapOf(pairArr2));
        }
        return super.onInterceptError(i, errorMsg, scene, step, extra);
    }
}
