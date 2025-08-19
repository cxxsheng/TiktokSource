package com.ss.android.ugc.aweme.account.business.authorize;

import X.AbstractC795540V2n;
import X.C0CVH;
import X.C0IGY;
import X.C0V2A;
import X.C0V2B;
import X.C0V2D;
import X.C0V2E;
import X.C0V6E;
import X.C0VA4;
import X.C0VF9;
import X.C0VHK;
import X.C0VHP;
import X.C0VHR;
import X.C0VLV;
import X.C1306304x8;
import X.C793650Uy0;
import X.InterfaceC795370V1w;
import Y.ACListenerS40S0100000_2;
import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.aweme.account.thirdauthapi.bean.ThirdPartyAuthInfo;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.dux.toast.DuxToastCenterLocation;
import com.bytedance.dux.toast.DuxToastContent;
import com.bytedance.dux.toast.DuxToastV2;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.sdk.account.api.call.BaseApiResponse;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.business.authorize.authtype.LoginType;
import com.ss.android.ugc.aweme.account.business.authorize.authtype.interfaces.IBindType;
import com.ss.android.ugc.aweme.account.business.authorize.authtype.interfaces.ILoginType;
import com.ss.android.ugc.aweme.account.business.authorize.authtype.interfaces.IOnlyAuth;
import com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment;
import com.ss.android.ugc.aweme.account.business.common.Step;
import com.ss.android.ugc.aweme.account.business.experiment.AccountCertIdReportSettings;
import com.ss.android.ugc.aweme.account.business.login.open.DouyinOpenViewModel;
import com.ss.android.ugc.aweme.account.experiment.ThirdPartyLoginOpt;
import com.ss.android.ugc.aweme.account.log.AccountLoginAlogHelper;
import com.ss.android.ugc.aweme.account.service.VcdService;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.route_monitor.impl.route_out.control.RouteOutCertDataHelper;
import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;
import kotlin.jvm.internal.ALambdaS850S0100000_19;
import kotlin.jvm.internal.ALambdaS903S0100000_19;
import kotlin.jvm.internal.ALambdaS956S0100000_19;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class AuthorizeFragment extends BaseAccountFlowFragment implements C0IGY {
    public InterfaceC795370V1w M;
    public C0V2B P;
    public C0VA4 Q;
    public String R;
    public boolean S;
    public DouyinOpenViewModel T;
    public Map<Integer, View> L = new LinkedHashMap();
    public final Lazy N = LazyKt__LazyJVMKt.lazy(new ALambdaS850S0100000_19(this, 104));

    /* renamed from: O, reason: collision with root package name */
    public final Lazy f8381O = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(177));
    public final Function2<Integer, String, Unit> U = new ALambdaS956S0100000_19(this, 10);
    public final Function1<Bundle, Unit> V = new ALambdaS903S0100000_19(this, 80);
    public final Function0<Unit> W = new ALambdaS850S0100000_19(this, 103);

    /* renamed from: X, reason: collision with root package name */
    public final Function0<Unit> f8382X = new ALambdaS850S0100000_19(this, 101);

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final String getFragmentName() {
        return "AuthorizeFragment";
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final int getLayout() {
        return R.layout.__res_0x7f0d0393;
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/account/business/authorize/AuthorizeFragment";
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "AuthorizeFragment";
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final void _$_clearFindViewByIdCache() {
        this.L.clear();
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final boolean onBackPressed() {
        this.S = true;
        return false;
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final String VV() {
        return String.valueOf(Step.THIRD_PARTY_LOGIN.getValue());
    }

    public final String YV() {
        return (String) this.N.getValue();
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment, androidx.fragment.app.Fragment
    public final void onResume() throws NoSuchMethodException, SecurityException {
        super.onResume();
        C0VA4 c0va4 = this.Q;
        if (c0va4 != null) {
            c0va4.onResume();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroy() {
        String str;
        super.onDestroy();
        C0VA4 c0va4 = this.Q;
        if (c0va4 != null) {
            c0va4.onDestroy();
        }
        getLifecycle().removeObserver((C0V6E) this.f8381O.getValue());
        if (AccountCertIdReportSettings.LIZ() && (str = this.R) != null && str.length() != 0) {
            RouteOutCertDataHelper.INSTANCE.removeNotifiedRouteOutCertId(str);
        }
    }

    @Override // X.C0IGY
    public final void onCancel() {
        Integer numValueOf;
        if (ThirdPartyLoginOpt.LIZ()) {
            ZV("已取消授权登录");
        }
        C0V2B c0v2b = this.P;
        if (c0v2b != null && (numValueOf = Integer.valueOf(c0v2b.getType())) != null) {
            if (numValueOf.intValue() == 3) {
                C0V2B c0v2b2 = this.P;
                Intrinsics.checkNotNull(c0v2b2, "null cannot be cast to non-null type com.ss.android.ugc.aweme.account.business.authorize.authtype.interfaces.IOnlyAuth");
                IOnlyAuth iOnlyAuth = (IOnlyAuth) c0v2b2;
                Bundle arguments = getArguments();
                if (arguments == null) {
                    arguments = new Bundle();
                }
                iOnlyAuth.onCancel(1, arguments, YV(), this.V);
                return;
            }
            if (numValueOf.intValue() == 1) {
                C0V2B c0v2b3 = this.P;
                Intrinsics.checkNotNull(c0v2b3, "null cannot be cast to non-null type com.ss.android.ugc.aweme.account.business.authorize.authtype.interfaces.ILoginType");
                ((ILoginType) c0v2b3).onCancel(1, YV(), this, this.W);
                return;
            }
            if (numValueOf.intValue() == 2) {
                C0V2B c0v2b4 = this.P;
                Intrinsics.checkNotNull(c0v2b4, "null cannot be cast to non-null type com.ss.android.ugc.aweme.account.business.authorize.authtype.interfaces.IBindType");
                ((IBindType) c0v2b4).onCancel(1, YV(), this.f8382X);
            } else {
                if (numValueOf.intValue() != 4) {
                    return;
                }
                C0V2B c0v2b5 = this.P;
                if (!(c0v2b5 instanceof C0CVH) || c0v2b5 == null) {
                    return;
                }
                String mPlatformName = YV();
                Function0<Unit> function0 = this.f8382X;
                Intrinsics.checkNotNullParameter(mPlatformName, "mPlatformName");
                if (function0 == null) {
                    return;
                }
                function0.invoke();
            }
        }
    }

    public final void ZV(String str) {
        FragmentActivity activity = getActivity();
        if (activity != null) {
            DuxToastV2.INSTANCE.LJFF(activity, new DuxToastContent.DuxToastTextContent(str), null, new DuxToastCenterLocation(0, 0), 3000, true, false, false);
        }
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final void showErrorToast(String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        DmtToast.makeNegativeToast(getContext(), message).show();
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

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        FragmentActivity activity;
        super.onCreate(bundle);
        getLifecycle().addObserver((C0V6E) this.f8381O.getValue());
        C0VA4 c0va4LIZ = null;
        if (TextUtils.equals("aweme_v2", YV())) {
            DouyinOpenViewModel douyinOpenViewModel = (DouyinOpenViewModel) ViewModelProviders.of(this).get(DouyinOpenViewModel.class);
            this.T = douyinOpenViewModel;
            if (douyinOpenViewModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mDouyinOpenViewModel");
                douyinOpenViewModel = null;
            }
            FragmentActivity activity2 = getActivity();
            Intrinsics.checkNotNull(activity2);
            DouyinOpenViewModel.Yk1(douyinOpenViewModel, activity2, this);
            DouyinOpenViewModel douyinOpenViewModel2 = this.T;
            if (douyinOpenViewModel2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mDouyinOpenViewModel");
                douyinOpenViewModel2 = null;
            }
            douyinOpenViewModel2.d.observe(this, new C1306304x8(new ALambdaS903S0100000_19(this, 81)));
            DouyinOpenViewModel douyinOpenViewModel3 = this.T;
            if (douyinOpenViewModel3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mDouyinOpenViewModel");
                douyinOpenViewModel3 = null;
            }
            douyinOpenViewModel3.bl1("", false, true, null, null, null);
            return;
        }
        getContext();
        this.M = C0VF9.LJII();
        C0V2A c0v2a = C0V2B.LIZ;
        Bundle arguments = getArguments();
        if (arguments == null) {
            arguments = new Bundle();
        }
        c0v2a.getClass();
        this.P = C0V2A.LIZ(arguments);
        FragmentActivity activity3 = getActivity();
        if (activity3 != null) {
            if (this.P != null) {
                c0va4LIZ = C0VLV.LIZ(activity3, this, YV());
            }
            this.Q = c0va4LIZ;
        }
        if ((this.P == null || this.Q == null) && (activity = getActivity()) != null) {
            activity.onBackPressed();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v23, types: [X.0V2C] */
    @Override // X.C0IGY
    public final void QB(ThirdPartyAuthInfo info) {
        boolean z;
        Integer numValueOf;
        final C0CVH c0cvh;
        Intrinsics.checkNotNullParameter(info, "info");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onSuccess, isAuthorizeOnly: ");
        C0V2B c0v2b = this.P;
        if (c0v2b != null && c0v2b.getType() == 3) {
            z = true;
        } else {
            z = false;
        }
        sb.append(z);
        sb.append(", lastPage: (");
        sb.append(this.k.getValue());
        sb.append('(');
        sb.append(((Step) this.k.getValue()).getValue());
        sb.append("))");
        StringBuilderCache.release(sb);
        C0V2B c0v2b2 = this.P;
        final String string = null;
        if (c0v2b2 != null && (numValueOf = Integer.valueOf(c0v2b2.getType())) != null) {
            if (numValueOf.intValue() == 3) {
                C0V2B c0v2b3 = this.P;
                Intrinsics.checkNotNull(c0v2b3, "null cannot be cast to non-null type com.ss.android.ugc.aweme.account.business.authorize.authtype.interfaces.IOnlyAuth");
                IOnlyAuth iOnlyAuth = (IOnlyAuth) c0v2b3;
                Bundle arguments = getArguments();
                if (arguments == null) {
                    arguments = new Bundle();
                }
                iOnlyAuth.onSuccess(1, info, arguments, YV(), this.V);
                return;
            }
            if (numValueOf.intValue() == 1) {
                C0V2B c0v2b4 = this.P;
                Intrinsics.checkNotNull(c0v2b4, "null cannot be cast to non-null type com.ss.android.ugc.aweme.account.business.authorize.authtype.interfaces.ILoginType");
                C0VA4 c0va4 = this.Q;
                Intrinsics.checkNotNull(c0va4);
                ((ILoginType) c0v2b4).onSuccess(1, info, c0va4, this, null, this.W, null);
                return;
            }
            if (numValueOf.intValue() == 2) {
                C0V2B c0v2b5 = this.P;
                Intrinsics.checkNotNull(c0v2b5, "null cannot be cast to non-null type com.ss.android.ugc.aweme.account.business.authorize.authtype.interfaces.IBindType");
                C0VA4 c0va42 = this.Q;
                Intrinsics.checkNotNull(c0va42);
                ((IBindType) c0v2b5).onSuccess(1, info, c0va42, this, null, this.W, null);
                return;
            }
            if (numValueOf.intValue() != 4) {
                return;
            }
            C0V2B c0v2b6 = this.P;
            if (!(c0v2b6 instanceof C0CVH) || (c0cvh = (C0CVH) c0v2b6) == null) {
                return;
            }
            String platformName = YV();
            InterfaceC795370V1w interfaceC795370V1w = this.M;
            Bundle arguments2 = getArguments();
            if (arguments2 != null) {
                string = arguments2.getString("uid_to_verify");
            }
            new Object(string) { // from class: X.0CVF
                public final String LIZ;

                public final boolean equals(Object obj) {
                    if (this == obj) {
                        return true;
                    }
                    return (obj instanceof C0CVF) && Intrinsics.areEqual(this.LIZ, ((C0CVF) obj).LIZ);
                }

                public final int hashCode() {
                    String str = this.LIZ;
                    if (str == null) {
                        return 0;
                    }
                    return str.hashCode();
                }

                public final String toString() {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("AuthAndSwitchTypeParam(toVerifyUid=");
                    sb2.append(this.LIZ);
                    sb2.append(')');
                    return StringBuilderCache.release(sb2);
                }

                {
                    this.LIZ = string;
                }
            };
            final AuthorizeFragment$onSuccess$1 authorizeFragment$onSuccess$1 = new AuthorizeFragment$onSuccess$1(this);
            final Function0<Unit> function0 = this.f8382X;
            Intrinsics.checkNotNullParameter(platformName, "platformName");
            HashMap map = new HashMap();
            if (StringExtKt.isNotNullOrEmpty(string) && ((VcdService) AccountProxyService.vcdService()).LIZIZ()) {
                map.put("ignore_match", ProfileManager.VERSION);
                Intrinsics.checkNotNull(string);
                map.put("verify_user_id", string);
            }
            if (interfaceC795370V1w == 0) {
                return;
            }
            interfaceC795370V1w.LIZLLL(info.k, info.i, info.e, info.a, info.f, info.c, map, new AbstractC795540V2n<C0V2D>() { // from class: X.0V2C
                @Override // X.AbstractC795540V2n
                public final void LJFF(BaseApiResponse baseApiResponse) {
                    String str;
                    C0V2D c0v2d = (C0V2D) baseApiResponse;
                    if (c0v2d != null && (str = c0v2d.LIZ) != null && str.length() != 0) {
                        Function0<Unit> function02 = authorizeFragment$onSuccess$1;
                        if (function02 != null) {
                            function02.invoke();
                            return;
                        }
                        return;
                    }
                    getClass();
                    DuxToast.showText(AppContextManager.INSTANCE.getApplicationContext(), R.string.__res_0x7f110709);
                    Function0<Unit> function03 = function0;
                    if (function03 == null) {
                        return;
                    }
                    function03.invoke();
                }

                @Override // X.AbstractC795540V2n
                public final void LIZLLL(BaseApiResponse baseApiResponse, int i) {
                    getClass();
                    DuxToast.showText(AppContextManager.INSTANCE.getApplicationContext(), R.string.__res_0x7f110709);
                    Function0<Unit> function02 = function0;
                    if (function02 != null) {
                        function02.invoke();
                    }
                }
            });
        }
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        String str;
        Integer numValueOf;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        if (AccountCertIdReportSettings.LIZ()) {
            C0V2B c0v2b = this.P;
            if (c0v2b != null && (numValueOf = Integer.valueOf(c0v2b.getType())) != null && numValueOf.intValue() == 2) {
                str = "1026219010";
            } else {
                str = "1026218754";
            }
            RouteOutCertDataHelper.INSTANCE.notifyRouteOutCertId(str, (Map<String, ? extends Object>) null, (Activity) null, (Map<String, ? extends Object>) null);
            this.R = str;
        }
        if (this.P instanceof LoginType) {
            aW(1, -1, null);
            AccountLoginAlogHelper.LJFF(getEnterFrom(), getEnterMethod(), AccountLoginAlogHelper.ALogLoginMethod.THIRD_PARTY, YV());
        }
        C0VA4 c0va4 = this.Q;
        if (c0va4 != null) {
            c0va4.auth();
        }
        ((DmtStatusView) _$_findCachedViewById(R.id.uje)).setBuilder(DmtStatusView.Builder.createDefaultBuilder(getContext()));
        ((DmtStatusView) _$_findCachedViewById(R.id.uje)).showLoading();
        if (Intrinsics.areEqual(YV(), "weixin")) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.uje), new ACListenerS40S0100000_2(this, 1254));
        }
    }

    @Override // X.C0IGY
    public final void onError(int i, String str) {
        String strLIZJ;
        Integer numValueOf;
        String str2;
        String strLIZJ2;
        if (ThirdPartyLoginOpt.LIZ()) {
            if (!Intrinsics.areEqual(YV(), "weixin")) {
                String strYV = YV();
                if (!Intrinsics.areEqual(strYV, "google") && !Intrinsics.areEqual(strYV, "qzone_sns")) {
                    str2 = "";
                } else {
                    str2 = " ";
                }
                StringBuilder sb = StringBuilderCache.get();
                C0VA4 c0va4 = this.Q;
                if (c0va4 != null) {
                    strLIZJ2 = c0va4.LIZJ();
                } else {
                    strLIZJ2 = null;
                }
                sb.append(strLIZJ2);
                sb.append(str2);
                sb.append("授权登录失败,请重试或使用其他登录方式");
                ZV(StringBuilderCache.release(sb));
            }
        } else {
            StringBuilder sb2 = StringBuilderCache.get();
            C0VA4 c0va42 = this.Q;
            if (c0va42 != null) {
                strLIZJ = c0va42.LIZJ();
            } else {
                strLIZJ = null;
            }
            sb2.append(strLIZJ);
            sb2.append("授权失败,请重试");
            ZV(StringBuilderCache.release(sb2));
        }
        aW(2, i, str);
        String str3 = String.format(Locale.CHINA, "code:%d msg:%s", Arrays.copyOf(new Object[]{Integer.valueOf(i), str}, 2));
        Intrinsics.checkNotNullExpressionValue(str3, "format(...)");
        C0VHR.LJ(str3);
        C0VHP.LJIJJLI(1, i, YV(), str, getEnterFrom(), getEnterMethod(), FV());
        if (TextUtils.equals(YV(), "weixin") && i == -1) {
            this.U.invoke(2, str3);
        } else {
            this.U.invoke(1, str3);
        }
        C0V2B c0v2b = this.P;
        if (c0v2b != null && (numValueOf = Integer.valueOf(c0v2b.getType())) != null) {
            if (numValueOf.intValue() == 3) {
                C0V2B c0v2b2 = this.P;
                Intrinsics.checkNotNull(c0v2b2, "null cannot be cast to non-null type com.ss.android.ugc.aweme.account.business.authorize.authtype.interfaces.IOnlyAuth");
                IOnlyAuth iOnlyAuth = (IOnlyAuth) c0v2b2;
                Bundle arguments = getArguments();
                if (arguments == null) {
                    arguments = new Bundle();
                }
                iOnlyAuth.onError(1, arguments, YV(), this.V);
                return;
            }
            if (numValueOf.intValue() == 1) {
                C0V2B c0v2b3 = this.P;
                Intrinsics.checkNotNull(c0v2b3, "null cannot be cast to non-null type com.ss.android.ugc.aweme.account.business.authorize.authtype.interfaces.ILoginType");
                ((ILoginType) c0v2b3).onError(1, YV(), i, this, this.W, null);
                return;
            }
            if (numValueOf.intValue() == 2) {
                C0V2B c0v2b4 = this.P;
                Intrinsics.checkNotNull(c0v2b4, "null cannot be cast to non-null type com.ss.android.ugc.aweme.account.business.authorize.authtype.interfaces.IBindType");
                ((IBindType) c0v2b4).onError(1, YV(), i, null);
            } else {
                if (numValueOf.intValue() != 4) {
                    return;
                }
                C0V2B c0v2b5 = this.P;
                if (!(c0v2b5 instanceof C0CVH) || c0v2b5 == null) {
                    return;
                }
                String mPlatformName = YV();
                Function0<Unit> cancelAction = this.f8382X;
                Intrinsics.checkNotNullParameter(mPlatformName, "mPlatformName");
                Intrinsics.checkNotNullParameter(cancelAction, "cancelAction");
                DuxToast.showText(AppContextManager.INSTANCE.getApplicationContext(), R.string.__res_0x7f110709);
                cancelAction.invoke();
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onActivityResult(int i, int i2, Intent intent) {
        String platform;
        boolean zPush = SceneContextTracker.push(this, "onActivityResult", "fragment");
        super.onActivityResult(i, i2, intent);
        C0VA4 c0va4 = this.Q;
        DouyinOpenViewModel douyinOpenViewModel = null;
        if (c0va4 != null) {
            platform = c0va4.getPlatform();
        } else {
            platform = null;
        }
        if (!Intrinsics.areEqual(platform, "google") && i == 100) {
            DouyinOpenViewModel douyinOpenViewModel2 = this.T;
            if (douyinOpenViewModel2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mDouyinOpenViewModel");
            } else {
                douyinOpenViewModel = douyinOpenViewModel2;
            }
            if (!douyinOpenViewModel.c) {
                douyinOpenViewModel.d.setValue(Boolean.FALSE);
            }
        }
        C0VA4 c0va42 = this.Q;
        if (c0va42 != null) {
            c0va42.onActivityResult(i, i2, intent);
        }
        SceneContextTracker.pop(zPush);
    }

    public final void aW(int i, int i2, String str) {
        String strLIZ;
        if (i != 1) {
            if (i == 2) {
                String strLIZJ = C0VHK.LIZJ(YV());
                C793650Uy0 c793650Uy0 = new C793650Uy0();
                Intrinsics.checkNotNull(c793650Uy0);
                appendCommonParams(c793650Uy0, MapsKt__MapsKt.hashMapOf(TuplesKt.to("login_method", strLIZJ), TuplesKt.to("platform", strLIZJ), TuplesKt.to("error_code", String.valueOf(i2)), TuplesKt.to("fail_info", str)));
                Map<String, String> map = c793650Uy0.LIZ;
                Intrinsics.checkNotNullExpressionValue(map, "builder(...)");
                C0V2E.LIZJ(1, map);
                return;
            }
            return;
        }
        C793650Uy0 c793650Uy02 = new C793650Uy0();
        c793650Uy02.LJFF("enter_method", getEnterMethod());
        c793650Uy02.LJFF("enter_from", getEnterFrom());
        C0VA4 c0va4 = this.Q;
        if (c0va4 == null || (strLIZ = c0va4.LIZ()) == null) {
            strLIZ = "";
        }
        c793650Uy02.LJFF("platform", strLIZ);
        c793650Uy02.LIZ(1, "_perf_monitor");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("token_request", c793650Uy02.LIZ, "com.ss.android.ugc.aweme.account.business.authorize.AuthorizeFragment", "com.ss.android.ugc.aweme.account.business.authorize.AuthorizeFragment", "uploadEvent", "(IILjava/lang/String;)V", "0");
    }
}
