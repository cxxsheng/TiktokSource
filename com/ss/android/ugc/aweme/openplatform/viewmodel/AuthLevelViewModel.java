package com.ss.android.ugc.aweme.openplatform.viewmodel;

import X.AbstractC2334861GKz;
import X.C05GI;
import X.C0LIM;
import X.C0LJ6;
import X.C0LJ9;
import X.C0VSS;
import X.C1299340jo9;
import X.C1314010kBo;
import X.C1558520qYB;
import X.C19927012rB;
import X.C19928612rR;
import X.C1GKT;
import X.C1GL1;
import X.C1HKN;
import X.C20847416bF;
import X.C2334611GKa;
import X.C2334621GKb;
import X.C2334631GKc;
import X.C2334661GKf;
import X.C2334671GKg;
import X.C2334741GKn;
import X.C2334831GKw;
import X.C535900KtF;
import X.InterfaceC20610815eB;
import X.InterfaceC2334821GKv;
import Y.AFunctionS461S0100000_28;
import Y.AObjectS185S0100000_50;
import Y.AObjectS186S0100000_51;
import Y.AObjectS99S0200000_50;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.statisticlogger.DeviceidManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.account.api.call.AbsApiCall;
import com.bytedance.sdk.account.api.call.BaseApiResponse;
import com.bytedance.sdk.account.api.response.CommonRequestResponse;
import com.bytedance.sdk.account.common.model.SendAuth$Response;
import com.bytedance.sdk.account.impl.BDAccountDelegate;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventJsonBuilder;
import com.ss.android.ugc.aweme.base.TerminalMonitor;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.compliance.protection.serviceimpl.TeenModeServiceImpl;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import com.ss.android.ugc.aweme.openplatform.api.model.AuthJsbType;
import com.ss.android.ugc.aweme.openplatform.auth.AuthInfoRequester;
import com.ss.android.ugc.aweme.openplatform.auth.AuthUIHelper;
import com.ss.android.ugc.aweme.openplatform.auth.RelationAuthManager;
import com.ss.android.ugc.aweme.openplatform.entity.PageInfo;
import com.ss.android.ugc.aweme.openplatform.entity.RiskLevel;
import com.ss.android.ugc.aweme.openplatform.entity.ScopeInfo;
import com.ss.android.ugc.aweme.openplatform.entity.UserData;
import com.ss.android.ugc.aweme.openplatform.entity.auth.AuthInfoV4Response;
import com.ss.android.ugc.aweme.openplatform.manager.MetricManager;
import com.ss.android.ugc.aweme.openplatform.manager.StageType;
import com.ss.android.ugc.aweme.openplatform.model.AuthorizationRequest;
import com.ss.android.ugc.aweme.openplatform.model.CustomUserModel;
import com.ss.android.ugc.aweme.openplatform.network.AuthApi;
import com.ss.android.ugc.aweme.openplatform.viewmodel.AuthLevelViewModel;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.aweme.views.DmtLoadingDialog;
import com.xiaomi.mipush.sdk.Constants;
import io.reactivex.Single;
import io.reactivex.SingleEmitter;
import io.reactivex.SingleObserver;
import io.reactivex.SingleOnSubscribe;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeSet;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS338S0000000_40;
import kotlin.jvm.internal.ALambdaS513S0200000_40;
import kotlin.jvm.internal.ALambdaS522S0200000_50;
import kotlin.jvm.internal.ALambdaS525S0200000_53;
import kotlin.jvm.internal.ALambdaS871S0100000_40;
import kotlin.jvm.internal.ALambdaS881S0100000_50;
import kotlin.jvm.internal.ALambdaS934S0100000_50;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes47.dex */
public final class AuthLevelViewModel extends BaseAuthViewModel {
    public static final /* synthetic */ int T = 0;
    public WeakReference<DmtLoadingDialog> A;
    public boolean B;
    public final Lazy C;
    public final MutableLiveData<C19927012rB> D;
    public final MutableLiveData<C1GKT> E;
    public final Lazy F;
    public final Lazy G;
    public String H;
    public C1HKN I;

    /* renamed from: J, reason: collision with root package name */
    public boolean f11478J;
    public AbstractC2334861GKz K;
    public final Map<String, Object> L;
    public int M;
    public final List<C2334831GKw> N;

    /* renamed from: O, reason: collision with root package name */
    public InterfaceC2334821GKv f11479O;
    public boolean P;
    public final List<String> Q;
    public List<String> R;
    public boolean S;
    public boolean v;
    public int w;
    public int x;
    public AuthInfoV4Response y;
    public String z;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* loaded from: classes22.dex */
    public static final class AUTHFROM {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ AUTHFROM[] $VALUES;
        public static final AUTHFROM JSB;
        public static final AUTHFROM NATIVE;
        public static final AUTHFROM QR_CODE;
        public static final AUTHFROM SCHEMA;
        public static final AUTHFROM SCHEMA_DOUYIN;
        public static final AUTHFROM SDK;
        public final String key;

        public static EnumEntries<AUTHFROM> getEntries() {
            return $ENTRIES;
        }

        public final String getKey() {
            return this.key;
        }

        public static AUTHFROM[] values() {
            return (AUTHFROM[]) $VALUES.clone();
        }

        static {
            AUTHFROM authfrom = new AUTHFROM("SDK", 0, "sdk");
            SDK = authfrom;
            AUTHFROM authfrom2 = new AUTHFROM("JSB", 1, "jsb");
            JSB = authfrom2;
            AUTHFROM authfrom3 = new AUTHFROM("QR_CODE", 2, "qrCode");
            QR_CODE = authfrom3;
            AUTHFROM authfrom4 = new AUTHFROM("SCHEMA", 3, "schema");
            SCHEMA = authfrom4;
            AUTHFROM authfrom5 = new AUTHFROM("SCHEMA_DOUYIN", 4, "schema_douyin");
            SCHEMA_DOUYIN = authfrom5;
            AUTHFROM authfrom6 = new AUTHFROM("NATIVE", 5, "native");
            NATIVE = authfrom6;
            AUTHFROM[] authfromArr = {authfrom, authfrom2, authfrom3, authfrom4, authfrom5, authfrom6};
            $VALUES = authfromArr;
            $ENTRIES = EnumEntriesKt.enumEntries(authfromArr);
        }

        public static AUTHFROM valueOf(String str) {
            return (AUTHFROM) Enum.valueOf(AUTHFROM.class, str);
        }

        public AUTHFROM(String str, int i, String str2) {
            this.key = str2;
        }
    }

    @Override // com.ss.android.ugc.aweme.openplatform.viewmodel.BaseAuthViewModel
    public final String Yk1() {
        if (this.P) {
            return ProfileManager.VERSION;
        }
        return "0";
    }

    @Override // com.ss.android.ugc.aweme.openplatform.viewmodel.BaseAuthViewModel
    public final int getPageType() {
        if (this.P) {
            return 2;
        }
        if (this.c == 1) {
            return 0;
        }
        return 1;
    }

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        super.onCleared();
        this.e.clear();
        this.A.clear();
    }

    public final AuthUIHelper rl1() {
        return (AuthUIHelper) this.C.getValue();
    }

    public final boolean Dl1() {
        C535900KtF.LJ("AUTH_AuthViewModel", "onCertification");
        if (pl1() && this.y == null) {
            this.y = this.i.getValue();
            Gl1(true);
            return true;
        }
        return false;
    }

    public final void El1() {
        String string;
        InterfaceC2334821GKv interfaceC2334821GKv = this.f11479O;
        if (interfaceC2334821GKv != null) {
            SendAuth$Response sendAuth$Response = new SendAuth$Response();
            sendAuth$Response.errorCode = -2;
            FragmentActivity fragmentActivity = this.e.get();
            if (fragmentActivity == null || (string = fragmentActivity.getString(R.string.__res_0x7f11651f)) == null) {
                string = "";
            }
            sendAuth$Response.errorMsg = string;
            interfaceC2334821GKv.onAuthFailed(sendAuth$Response);
        }
    }

    public final void Hl1() {
        this.w = 0;
        this.x = 0;
        bl1().clear();
        this.h.clear();
        this.R = null;
        Zk1().clear();
        this.S = false;
        C535900KtF.LJ("AUTH_AuthViewModel", "resetAuthPageData");
    }

    @Override // com.ss.android.ugc.aweme.openplatform.viewmodel.BaseAuthViewModel
    public final boolean gl1() {
        if (!this.f11478J && ((Boolean) cl1().LJJIFFI.getValue()).booleanValue() && !fl1() && !cl1().LJIILL()) {
            return true;
        }
        return false;
    }

    public final String sl1() {
        String strLIZLLL;
        String str = this.H;
        if (str == null) {
            C1GKT value = this.E.getValue();
            if (value == null || (strLIZLLL = value.LIZLLL()) == null || TextUtils.isEmpty(strLIZLLL)) {
                return "douyin_account_profile";
            }
            if (StringsKt__StringsJVMKt.startsWith$default(strLIZLLL, "default", false, 2, null)) {
                return "system_profile";
            }
            return "edit_profile";
        }
        return str;
    }

    public final void Al1() {
        this.h.clear();
        PageInfo value = this.l.getValue();
        if (value != null) {
            MetricManager metricManagerDl1 = dl1();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("showAuthPage_");
            sb.append(value.getLocalAuthLevel());
            metricManagerDl1.LJ(StringBuilderCache.release(sb));
        }
        this.k.postValue(CollectionsKt___CollectionsKt.joinToString$default(this.h, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null));
        yl1("aweme_auth_refuse", new ALambdaS934S0100000_50(this, 181), true);
        bl1().clear();
    }

    public final void Cl1() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onAuthPageCancel index=");
        sb.append(this.w);
        C535900KtF.LJ("AUTH_AuthViewModel", StringBuilderCache.release(sb));
        yl1("aweme_auth_refuse", new ALambdaS934S0100000_50(this, 182), true);
        PageInfo value = this.l.getValue();
        if (value != null) {
            MetricManager metricManagerDl1 = dl1();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("showAuthPage_");
            sb2.append(value.getLocalAuthLevel());
            metricManagerDl1.LJ(StringBuilderCache.release(sb2));
        }
        tl1();
    }

    public final void ol1() {
        boolean z;
        C2334661GKf c2334661GKfLJJLIIIJLJLI;
        List<C2334831GKw> listLJII;
        String strLIZIZ;
        String strLJIIJJI;
        C2334661GKf c2334661GKfLJJLIIIJLJLI2;
        C2334661GKf c2334661GKfLJJLIIIJLJLI3;
        C2334611GKa c2334611GKaLJIIIZ;
        AuthorizationRequest authorizationRequestLJIIJ = cl1().LJIIJ();
        if (authorizationRequestLJIIJ == null) {
            return;
        }
        AuthInfoV4Response value = this.i.getValue();
        if (value != null && (c2334661GKfLJJLIIIJLJLI3 = value.LJJLIIIJLJLI()) != null && (c2334611GKaLJIIIZ = c2334661GKfLJJLIIIJLJLI3.LJIIIZ()) != null && c2334611GKaLJIIIZ.LIZJ()) {
            z = true;
        } else {
            z = false;
        }
        RiskLevel riskLevelLIZIZ = null;
        if (z) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("has invalid scope, all_scopes = ");
            if (C1299340jo9.LIZ[this.b.ordinal()] == 1) {
                strLIZIZ = authorizationRequestLJIIJ.scope;
            } else {
                C2334631GKc.LIZ.getClass();
                strLIZIZ = C2334631GKc.LIZIZ(authorizationRequestLJIIJ);
            }
            sb.append(strLIZIZ);
            C535900KtF.LJ("AUTH_AuthViewModel", StringBuilderCache.release(sb));
            FragmentActivity fragmentActivity = this.e.get();
            if (fragmentActivity != null) {
                Context applicationContext = fragmentActivity.getApplicationContext();
                AuthInfoV4Response value2 = this.i.getValue();
                if (value2 != null && (c2334661GKfLJJLIIIJLJLI2 = value2.LJJLIIIJLJLI()) != null) {
                    strLJIIJJI = c2334661GKfLJJLIIIJLJLI2.LJIIJJI();
                } else {
                    strLJIIJJI = null;
                }
                DmtToast.makeNeutralToast(applicationContext, strLJIIJJI).show();
            }
        }
        if (this.c == 0) {
            C2334741GKn c2334741GKn = this.g;
            if (c2334741GKn != null) {
                riskLevelLIZIZ = c2334741GKn.LIZIZ();
            }
            if (riskLevelLIZIZ == RiskLevel.HIGH) {
                InterfaceC2334821GKv interfaceC2334821GKv = this.f11479O;
                if (interfaceC2334821GKv != null) {
                    interfaceC2334821GKv.showRiskAuthPage();
                    return;
                }
                return;
            }
        }
        AuthInfoV4Response value3 = this.i.getValue();
        if (value3 != null && (c2334661GKfLJJLIIIJLJLI = value3.LJJLIIIJLJLI()) != null && (listLJII = c2334661GKfLJJLIIIJLJLI.LJII()) != null && !listLJII.isEmpty()) {
            ((ArrayList) this.N).addAll(listLJII);
            Il1();
        } else {
            ul1();
        }
    }

    public final boolean pl1() throws JSONException {
        String str;
        String string = null;
        if (!ComplianceServiceProvider.teenModeService().isTeenModeON() && !AccountProxyService.userService().getCurUser().isTeenUser) {
            if (ComplianceServiceProvider.businessService().isGuestMode()) {
                C535900KtF.LIZJ("AUTH_AuthViewModel", "GuestMode now, can't auth", null);
                SendAuth$Response sendAuth$Response = new SendAuth$Response();
                sendAuth$Response.errorCode = 2190017;
                FragmentActivity fragmentActivity = this.e.get();
                if (fragmentActivity != null) {
                    string = fragmentActivity.getString(R.string.__res_0x7f116532);
                }
                sendAuth$Response.errorMsg = string;
                InterfaceC2334821GKv interfaceC2334821GKv = this.f11479O;
                if (interfaceC2334821GKv != null) {
                    interfaceC2334821GKv.onAuthFailed(sendAuth$Response);
                }
                return false;
            }
            return true;
        }
        C535900KtF.LIZJ("AUTH_AuthViewModel", "TeenMode on, can't auth", null);
        if (AccountProxyService.userService().getCurUser().isTeenUser) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("client_key", cl1().LIZJ());
            AuthorizationRequest authorizationRequestLJIIJ = cl1().LJIIJ();
            if (authorizationRequestLJIIJ == null || (str = authorizationRequestLJIIJ.scope) == null) {
                str = "";
            }
            jSONObject.put("auth_scope", str);
            TerminalMonitor.monitorStatusRate("auth_teenmode_block", 0, jSONObject);
        }
        SendAuth$Response sendAuth$Response2 = new SendAuth$Response();
        sendAuth$Response2.errorCode = 2190016;
        FragmentActivity fragmentActivity2 = this.e.get();
        if (fragmentActivity2 != null) {
            string = fragmentActivity2.getString(R.string.__res_0x7f11656a);
        }
        sendAuth$Response2.errorMsg = string;
        InterfaceC2334821GKv interfaceC2334821GKv2 = this.f11479O;
        if (interfaceC2334821GKv2 != null) {
            interfaceC2334821GKv2.onAuthFailed(sendAuth$Response2);
        }
        return false;
    }

    public final void ql1() {
        C2334661GKf c2334661GKfLJJLIIIJLJLI;
        UserData userDataLJIIL;
        ArrayList<String> authorizeBannedPlatform;
        C535900KtF.LJ("AUTH_AuthViewModel", "doLogin");
        FragmentActivity fragmentActivity = this.e.get();
        if (fragmentActivity == null) {
            return;
        }
        if (this.v) {
            C535900KtF.LJ("AUTH_AuthViewModel", "repeatLogin error");
            SendAuth$Response sendAuth$Response = new SendAuth$Response();
            sendAuth$Response.errorCode = 10008;
            sendAuth$Response.errorMsg = "用户过期";
            InterfaceC2334821GKv interfaceC2334821GKv = this.f11479O;
            if (interfaceC2334821GKv != null) {
                interfaceC2334821GKv.onAuthFailed(sendAuth$Response);
                return;
            }
            return;
        }
        this.v = true;
        String str = "authorize";
        AccountProxyService.userService().delete(AccountProxyService.userService().getCurUserId(), "authorize");
        C0VSS c0vss = new C0VSS();
        c0vss.LIZ.putBoolean("only_login", true);
        Bundle bundle = c0vss.LIZ;
        AuthInfoV4Response value = this.i.getValue();
        if (value != null && (c2334661GKfLJJLIIIJLJLI = value.LJJLIIIJLJLI()) != null && (userDataLJIIL = c2334661GKfLJJLIIIJLJLI.LJIIL()) != null && (authorizeBannedPlatform = userDataLJIIL.getAuthorizeBannedPlatform()) != null) {
            bundle.putStringArrayList("authorize_hide_platforms", authorizeBannedPlatform);
        }
        if (cl1().LIZJ().length() > 0) {
            bundle.putString("auth_from_app", cl1().LIZJ());
        }
        C535900KtF.LJ("AUTH_AuthViewModel", "AccountProxyService.showLogin");
        dl1().LJIILIIL("login", StageType.UI);
        String str2 = (String) cl1().LJJI.getValue();
        if (str2 == null) {
            str2 = "authorize";
        }
        if (!Intrinsics.areEqual(str2, "")) {
            str = str2;
        }
        AccountProxyService.showLogin(fragmentActivity, str, cl1().LIZJ(), bundle, new AccountProxyService.OnLoginCallback() { // from class: X.1GKt
            @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
            public final void onResultOK() throws Throwable {
                C535900KtF.LJ("AUTH_AuthViewModel", "login success");
                this.a.dl1().LJ("login");
                this.a.Kl1();
            }

            @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
            public final void onResultCancelled(Bundle bundle2) {
                C535900KtF.LJ("AUTH_AuthViewModel", "login fail");
                this.a.dl1().LJ("login");
                this.a.El1();
            }
        });
    }

    public final void Il1() throws Throwable {
        C2334661GKf c2334661GKfLJJLIIIJLJLI;
        C2334671GKg c2334671GKgLJIIJ;
        PageInfo pageInfoLIZIZ;
        ArrayList<String> scopes;
        C2334661GKf c2334661GKfLJJLIIIJLJLI2;
        C2334671GKg c2334671GKgLJIIJ2;
        PageInfo pageInfoLIZJ;
        ArrayList<String> scopes2;
        C2334661GKf c2334661GKfLJJLIIIJLJLI3;
        C2334671GKg c2334671GKgLJIIJ3;
        PageInfo pageInfoLIZ;
        ArrayList<String> scopes3;
        if (this.M >= ((ArrayList) this.N).size()) {
            ul1();
            return;
        }
        C2334831GKw c2334831GKw = (C2334831GKw) ((ArrayList) this.N).get(this.M);
        this.M++;
        if (c2334831GKw.LIZJ()) {
            Il1();
            return;
        }
        String strLIZLLL = c2334831GKw.LIZLLL();
        if (TextUtils.isEmpty(strLIZLLL)) {
            SendAuth$Response sendAuth$Response = new SendAuth$Response();
            sendAuth$Response.errorCode = 30003;
            sendAuth$Response.errorMsg = "认证页面错误";
            InterfaceC2334821GKv interfaceC2334821GKv = this.f11479O;
            if (interfaceC2334821GKv != null) {
                interfaceC2334821GKv.onAuthFailed(sendAuth$Response);
                return;
            }
            return;
        }
        HashSet hashSet = new HashSet();
        AuthInfoV4Response value = this.i.getValue();
        if (value != null && (c2334661GKfLJJLIIIJLJLI3 = value.LJJLIIIJLJLI()) != null && (c2334671GKgLJIIJ3 = c2334661GKfLJJLIIIJLJLI3.LJIIJ()) != null && (pageInfoLIZ = c2334671GKgLJIIJ3.LIZ()) != null && (scopes3 = pageInfoLIZ.getScopes()) != null) {
            hashSet.addAll(scopes3);
        }
        AuthInfoV4Response value2 = this.i.getValue();
        if (value2 != null && (c2334661GKfLJJLIIIJLJLI2 = value2.LJJLIIIJLJLI()) != null && (c2334671GKgLJIIJ2 = c2334661GKfLJJLIIIJLJLI2.LJIIJ()) != null && (pageInfoLIZJ = c2334671GKgLJIIJ2.LIZJ()) != null && (scopes2 = pageInfoLIZJ.getScopes()) != null) {
            hashSet.addAll(scopes2);
        }
        AuthInfoV4Response value3 = this.i.getValue();
        if (value3 != null && (c2334661GKfLJJLIIIJLJLI = value3.LJJLIIIJLJLI()) != null && (c2334671GKgLJIIJ = c2334661GKfLJJLIIIJLJLI.LJIIJ()) != null && (pageInfoLIZIZ = c2334671GKgLJIIJ.LIZIZ()) != null && (scopes = pageInfoLIZIZ.getScopes()) != null) {
            hashSet.addAll(scopes);
        }
        String strLIZIZ = c2334831GKw.LIZIZ();
        final int iLIZ = c2334831GKw.LIZ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("showRelationshipAuth schema=");
        sb.append(strLIZLLL);
        sb.append(" containerType=");
        sb.append(strLIZIZ);
        sb.append(" certType=");
        sb.append(iLIZ);
        sb.append(" authId=");
        sb.append(this.d);
        C535900KtF.LJ("AUTH_AuthViewModel", StringBuilderCache.release(sb));
        InterfaceC20610815eB interfaceC20610815eBLIZ = RelationAuthManager.LIZJ.getValue().LIZ(strLIZLLL, strLIZIZ);
        if (interfaceC20610815eBLIZ == null) {
            SendAuth$Response sendAuth$Response2 = new SendAuth$Response();
            sendAuth$Response2.errorCode = 30001;
            sendAuth$Response2.errorMsg = "当前版本不支持,请升级到最新版本";
            InterfaceC2334821GKv interfaceC2334821GKv2 = this.f11479O;
            if (interfaceC2334821GKv2 != null) {
                interfaceC2334821GKv2.onAuthFailed(sendAuth$Response2);
                return;
            }
            return;
        }
        C20847416bF c20847416bF = new C20847416bF(iLIZ, cl1().LIZJ(), this.d, strLIZLLL, CollectionsKt___CollectionsKt.toList(hashSet));
        String strLJIIIZ = cl1().LJIIIZ();
        if (strLJIIIZ != null) {
            HashMap<String, String> map = new HashMap<>();
            c20847416bF.LJFF = map;
            map.put("open_extra", strLJIIIZ);
        }
        C05GI c05gi = new C05GI() { // from class: X.1GKq
            @Override // X.C05GI
            public final void onCancel() {
                this.Al1();
                C535900KtF.LJ("AUTH_AuthViewModel", "showRelationshipAuth onCancel");
            }

            @Override // X.C05GI
            public final void onConfirm() throws Throwable {
                if (iLIZ == 1) {
                    this.Il1();
                    return;
                }
                SendAuth$Response sendAuth$Response3 = new SendAuth$Response();
                sendAuth$Response3.errorCode = 30002;
                sendAuth$Response3.errorMsg = "认证中，请等待";
                InterfaceC2334821GKv interfaceC2334821GKv3 = this.f11479O;
                if (interfaceC2334821GKv3 == null) {
                    return;
                }
                interfaceC2334821GKv3.onAuthFailed(sendAuth$Response3);
            }

            @Override // X.C05GI
            public final void onFail(int i, String msg) {
                Intrinsics.checkNotNullParameter(msg, "msg");
                SendAuth$Response sendAuth$Response3 = new SendAuth$Response();
                sendAuth$Response3.errorCode = i;
                sendAuth$Response3.errorMsg = msg;
                InterfaceC2334821GKv interfaceC2334821GKv3 = this.f11479O;
                if (interfaceC2334821GKv3 != null) {
                    interfaceC2334821GKv3.onAuthFailed(sendAuth$Response3);
                }
                C535900KtF.LJ("AUTH_AuthViewModel", "showRelationshipAuth onFail");
            }
        };
        InterfaceC2334821GKv interfaceC2334821GKv3 = this.f11479O;
        if (interfaceC2334821GKv3 != null) {
            interfaceC2334821GKv3.showRelationAuthView(c20847416bF, interfaceC20610815eBLIZ, c05gi);
        }
    }

    public final void Kl1() throws Throwable {
        String string;
        FragmentActivity fragmentActivity;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("startRealAuth isLynx=");
        sb.append(gl1());
        sb.append("\nauthParam=");
        sb.append(cl1());
        sb.append(" \n");
        C535900KtF.LJ("AUTH_AuthViewModel", StringBuilderCache.release(sb));
        C535900KtF.LJFF(C0LIM.LIZ(), "openplatform_auth_config");
        C535900KtF.LJFF(C1314010kBo.LIZ(), "openplatform_auth_annie_config");
        boolean z = true;
        if (gl1()) {
            MetricManager.LJIIJJI(dl1(), "show_lynx_auth_page", null, 6);
            InterfaceC2334821GKv interfaceC2334821GKv = this.f11479O;
            if (interfaceC2334821GKv != null) {
                interfaceC2334821GKv.showLynxAuthView();
            }
            if (((Boolean) cl1().LJJIJIIJI.getValue()).booleanValue() && C1314010kBo.LIZ().LJ() && (fragmentActivity = this.e.get()) != null) {
                C1558520qYB.LIZ(fragmentActivity, "startRealAuth", true);
            }
            if (C0LIM.LIZ().getCanPrefetchAuthInfo() == 1) {
                C535900KtF.LIZ("AUTH_AuthViewModel", "prefetch requestAuthInfo");
                Fl1(new ALambdaS934S0100000_50(this, 184), false);
                return;
            }
            return;
        }
        if (cl1().LJIILJJIL() == AUTHFROM.QR_CODE) {
            if (cl1().LJIIJJI().length() <= 0) {
                z = false;
            }
            String str = "";
            if (z) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("requestQrState qrCodeToken=");
                sb2.append(cl1().LJIIJJI());
                C535900KtF.LJ("AUTH_AuthViewModel", StringBuilderCache.release(sb2));
                dl1().LJIILIIL("request_scan_qrcode", StageType.Net);
                final String token = cl1().LJIIJJI();
                Intrinsics.checkNotNullParameter(token, "token");
                Single singleCreate = Single.create(new SingleOnSubscribe() { // from class: X.0VcL
                    public final /* synthetic */ String LIZ = "";

                    @Override // io.reactivex.SingleOnSubscribe
                    public final void subscribe(final SingleEmitter<C19927012rB> emitter) {
                        Intrinsics.checkNotNullParameter(emitter, "emitter");
                        HashMap map = new HashMap();
                        map.put("ticket", this.LIZ);
                        map.put("token", token);
                        BDAccountDelegate.getCommonRequestProxy().LIZIZ("/passport/open/scan_qrcode/", map, new AbsApiCall<CommonRequestResponse>() { // from class: X.0VcK
                            @Override // com.bytedance.sdk.account.api.call.AbsApiCall
                            public final void onResponse(BaseApiResponse baseApiResponse) {
                                List<C0VTE> list;
                                JSONObject jSONObject = null;
                                if (baseApiResponse != null) {
                                    try {
                                        jSONObject = baseApiResponse.result;
                                    } catch (Throwable th) {
                                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.o.n.PassportAuthApi$scanQrcode$1$1", "ores1", "java/lang/Throwable", ProfileManager.VERSION);
                                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                                    }
                                }
                                C19927012rB c19927012rB = (C19927012rB) GsonUtil.fromJson(String.valueOf(jSONObject), C19927012rB.class);
                                if (c19927012rB != null) {
                                    ArrayList arrayList = new ArrayList();
                                    if (baseApiResponse != null && (list = baseApiResponse.headers) != null) {
                                        for (C0VTE c0vte : list) {
                                            String str2 = c0vte.LIZ;
                                            if (str2 != null) {
                                                arrayList.add(new Pair(str2, c0vte.LIZIZ));
                                            }
                                        }
                                    }
                                    c19927012rB.LJ = arrayList;
                                    emitter.onSuccess(c19927012rB);
                                    return;
                                }
                                emitter.onError(new Exception("parse response error"));
                            }
                        });
                    }
                });
                Intrinsics.checkNotNullExpressionValue(singleCreate, "create(...)");
                singleCreate.observeOn(AndroidSchedulers.mainThread()).subscribeOn(Schedulers.io()).subscribe(new SingleObserver<C19927012rB>() { // from class: X.12rA
                    @Override // io.reactivex.SingleObserver
                    public final void onSubscribe(Disposable d) {
                        Intrinsics.checkNotNullParameter(d, "d");
                    }

                    @Override // io.reactivex.SingleObserver
                    public final void onError(Throwable e) {
                        String string2;
                        Intrinsics.checkNotNullParameter(e, "e");
                        C19927012rB c19927012rB = new C19927012rB();
                        AuthLevelViewModel authLevelViewModel = this.a;
                        c19927012rB.LIZJ = -3;
                        FragmentActivity fragmentActivity2 = authLevelViewModel.e.get();
                        if (fragmentActivity2 == null || (string2 = fragmentActivity2.getString(R.string.__res_0x7f11651c)) == null) {
                            string2 = "";
                        }
                        c19927012rB.LIZJ(string2);
                        authLevelViewModel.D.postValue(c19927012rB);
                        C535900KtF.LIZJ("AUTH_AuthViewModel", "requestQrState error", e);
                        this.a.dl1().LJ("request_scan_qrcode");
                    }

                    @Override // io.reactivex.SingleObserver
                    public final void onSuccess(C19927012rB c19927012rB) {
                        C19926312r4 c19926312r4LIZ;
                        String string2;
                        C19927012rB t2 = c19927012rB;
                        Intrinsics.checkNotNullParameter(t2, "t");
                        this.a.dl1().LJ("request_scan_qrcode");
                        boolean zEquals = TextUtils.equals("success", t2.LIZIZ());
                        t2.LIZIZ = zEquals;
                        if (!zEquals && (c19926312r4LIZ = t2.LIZ()) != null) {
                            AuthLevelViewModel authLevelViewModel = this.a;
                            t2.LIZJ = c19926312r4LIZ.LIZLLL();
                            FragmentActivity fragmentActivity2 = authLevelViewModel.e.get();
                            if (fragmentActivity2 == null || (string2 = fragmentActivity2.getString(R.string.__res_0x7f11651c)) == null) {
                                string2 = "";
                            }
                            t2.LIZJ(string2);
                        }
                        C535900KtF.LJ("AUTH_AuthViewModel", "requestQrState success");
                        this.a.D.postValue(t2);
                    }
                });
                return;
            }
            MutableLiveData<C19927012rB> mutableLiveData = this.D;
            C19927012rB c19927012rB = new C19927012rB();
            c19927012rB.LIZJ = 10005;
            FragmentActivity fragmentActivity2 = this.e.get();
            if (fragmentActivity2 != null && (string = fragmentActivity2.getString(R.string.__res_0x7f11651c)) != null) {
                str = string;
            }
            c19927012rB.LIZJ(str);
            mutableLiveData.postValue(c19927012rB);
            return;
        }
        Gl1(false);
    }

    public final void ul1() throws Throwable {
        C2334661GKf c2334661GKfLJJLIIIJLJLI;
        C2334671GKg c2334671GKgLJIIJ;
        AuthInfoV4Response value;
        AuthInfoV4Response value2;
        C2334661GKf c2334661GKfLJJLIIIJLJLI2;
        C2334621GKb c2334621GKbLIZJ;
        AuthInfoV4Response value3;
        C2334661GKf c2334661GKfLJJLIIIJLJLI3;
        Integer numLJFF;
        AuthInfoV4Response value4;
        C2334661GKf c2334661GKfLJJLIIIJLJLI4;
        C2334671GKg c2334671GKgLJIIJ2;
        PageInfo pageInfoLIZ;
        ArrayList<String> scopes;
        C2334661GKf c2334661GKfLJJLIIIJLJLI5;
        C2334621GKb c2334621GKbLIZJ2;
        Integer numLIZJ;
        AuthInfoV4Response value5;
        C2334661GKf c2334661GKfLJJLIIIJLJLI6;
        C2334621GKb c2334621GKbLIZJ3;
        C535900KtF.LJ("AUTH_AuthViewModel", "handlePageInfo");
        if (C0LIM.LIZ().getOpenRandomIdentity() == 1 && ((((value = this.i.getValue()) != null && (c2334661GKfLJJLIIIJLJLI5 = value.LJJLIIIJLJLI()) != null && (c2334621GKbLIZJ2 = c2334661GKfLJJLIIIJLJLI5.LIZJ()) != null && (numLIZJ = c2334621GKbLIZJ2.LIZJ()) != null && numLIZJ.intValue() == 2 && ((value5 = this.i.getValue()) == null || (c2334661GKfLJJLIIIJLJLI6 = value5.LJJLIIIJLJLI()) == null || (c2334621GKbLIZJ3 = c2334661GKfLJJLIIIJLJLI6.LIZJ()) == null || c2334621GKbLIZJ3.LIZ() != 2)) || ((value2 = this.i.getValue()) != null && (c2334661GKfLJJLIIIJLJLI2 = value2.LJJLIIIJLJLI()) != null && (c2334621GKbLIZJ = c2334661GKfLJJLIIIJLJLI2.LIZJ()) != null && c2334621GKbLIZJ.LIZ() == 2 && (value3 = this.i.getValue()) != null && (c2334661GKfLJJLIIIJLJLI3 = value3.LJJLIIIJLJLI()) != null && (numLJFF = c2334661GKfLJJLIIIJLJLI3.LJFF()) != null && numLJFF.intValue() == 0)) && (value4 = this.i.getValue()) != null && (c2334661GKfLJJLIIIJLJLI4 = value4.LJJLIIIJLJLI()) != null && (c2334671GKgLJIIJ2 = c2334661GKfLJJLIIIJLJLI4.LJIIJ()) != null && (pageInfoLIZ = c2334671GKgLJIIJ2.LIZ()) != null && (scopes = pageInfoLIZ.getScopes()) != null && scopes.contains("user_info"))) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("requestAuthRandomIdentity authMode=");
            sb.append(this.c);
            sb.append(" authJsbType=");
            sb.append(this.b);
            C535900KtF.LJ("AUTH_AuthViewModel", StringBuilderCache.release(sb));
            dl1().LJIILIIL("requestRandomIdentity", StageType.Net);
            AuthApi.LIZ.getClass();
            C0LJ9.LIZ().getRandomIdentity(cl1().LIZJ(), true).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new SingleObserver<C19928612rR>() { // from class: X.12rQ
                @Override // io.reactivex.SingleObserver
                public final void onSubscribe(Disposable d) {
                    Intrinsics.checkNotNullParameter(d, "d");
                }

                @Override // io.reactivex.SingleObserver
                public final void onError(Throwable e) {
                    Intrinsics.checkNotNullParameter(e, "e");
                    this.a.dl1().LJ("requestRandomIdentity");
                    this.a.E.postValue(new C1GKT());
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("getRandomIdentity error:");
                    sb2.append(e);
                    C535900KtF.LJ("AUTH_AuthViewModel", StringBuilderCache.release(sb2));
                }

                @Override // io.reactivex.SingleObserver
                public final void onSuccess(C19928612rR c19928612rR) {
                    C19928612rR t2 = c19928612rR;
                    Intrinsics.checkNotNullParameter(t2, "t");
                    this.a.dl1().LJ("requestRandomIdentity");
                    MutableLiveData<C1GKT> mutableLiveData = this.a.E;
                    C1GKT c1gktLIZ = t2.LIZ();
                    if (c1gktLIZ == null) {
                        c1gktLIZ = new C1GKT();
                    }
                    mutableLiveData.postValue(c1gktLIZ);
                    Integer numLIZIZ = t2.LIZIZ();
                    if (numLIZIZ == null || numLIZIZ.intValue() != 0 || t2.LIZ() == null) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("getRandomIdentity fail:");
                        sb2.append(t2.LIZJ());
                        C535900KtF.LJ("AUTH_AuthViewModel", StringBuilderCache.release(sb2));
                    }
                }
            });
        }
        AuthInfoV4Response value6 = this.i.getValue();
        if (value6 != null && (c2334661GKfLJJLIIIJLJLI = value6.LJJLIIIJLJLI()) != null && (c2334671GKgLJIIJ = c2334661GKfLJJLIIIJLJLI.LJIIJ()) != null) {
            PageInfo pageInfoLIZ2 = c2334671GKgLJIIJ.LIZ();
            if (pageInfoLIZ2 != null) {
                if (!pageInfoLIZ2.getCanSkipConfirm() && pageInfoLIZ2.getScopes().size() == 1 && pageInfoLIZ2.getScopes().contains("user_info")) {
                    pageInfoLIZ2.setShowAccount(true);
                    pageInfoLIZ2.setHideScopeDesc(true);
                }
                if (!pageInfoLIZ2.getCanSkipConfirm() && pageInfoLIZ2.getScopes().size() > 1 && pageInfoLIZ2.getScopes().contains("user_info")) {
                    PageInfo pageInfoDeepCopy = pageInfoLIZ2.deepCopy();
                    pageInfoDeepCopy.getScopes().clear();
                    pageInfoDeepCopy.getScopes().add("user_info");
                    pageInfoDeepCopy.setShowAccount(true);
                    pageInfoDeepCopy.setLocalAuthLevel(0);
                    pageInfoDeepCopy.setHideScopeDesc(true);
                    pageInfoDeepCopy.setCanSkipConfirm(false);
                    nl1(pageInfoDeepCopy, -1);
                    pageInfoLIZ2.getScopes().remove("user_info");
                    pageInfoLIZ2.setShowAccount(false);
                }
            }
            nl1(c2334671GKgLJIIJ.LIZ(), -1);
            nl1(c2334671GKgLJIIJ.LIZJ(), -1);
            nl1(c2334671GKgLJIIJ.LIZIZ(), -1);
        }
        Iterator<T> it = bl1().iterator();
        while (it.hasNext()) {
            if (!((PageInfo) it.next()).getCanSkipConfirm()) {
                this.P = false;
            }
        }
        tl1();
    }

    public final void tl1() {
        List listEmptyList;
        Collection<? extends String> collectionSubtract;
        String str;
        List<String> list;
        C2334661GKf c2334661GKfLJJLIIIJLJLI;
        C2334611GKa c2334611GKaLJIIIZ;
        Map<String, String> mapLJ;
        Set<String> setKeySet;
        String desc;
        C2334661GKf c2334661GKfLJJLIIIJLJLI2;
        C2334611GKa c2334611GKaLJIIIZ2;
        HashMap<String, ScopeInfo> mapLIZLLL;
        ScopeInfo scopeInfo;
        C2334661GKf c2334661GKfLJJLIIIJLJLI3;
        List<C1GL1> listLIZIZ;
        if (this.w >= bl1().size()) {
            al1().LJ = System.currentTimeMillis();
            ArrayList arrayList = new ArrayList();
            AuthInfoV4Response value = this.i.getValue();
            if (value != null && (c2334661GKfLJJLIIIJLJLI3 = value.LJJLIIIJLJLI()) != null && (listLIZIZ = c2334661GKfLJJLIIIJLJLI3.LIZIZ()) != null) {
                for (C1GL1 c1gl1 : listLIZIZ) {
                    if (c1gl1.LIZ() == 3 && c1gl1.LIZIZ() != null) {
                        String strLIZIZ = c1gl1.LIZIZ();
                        Intrinsics.checkNotNull(strLIZIZ);
                        arrayList.add(strLIZIZ);
                    }
                }
            }
            if (arrayList.isEmpty()) {
                this.k.postValue(CollectionsKt___CollectionsKt.joinToString$default(this.h, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null));
                return;
            }
            ArrayList arrayList2 = new ArrayList();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                Object next = it.next();
                if (this.h.contains(next)) {
                    arrayList2.add(next);
                }
            }
            if (arrayList2.isEmpty()) {
                this.k.postValue(CollectionsKt___CollectionsKt.joinToString$default(this.h, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null));
                return;
            }
            ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList2, 10));
            Iterator it2 = arrayList2.iterator();
            while (it2.hasNext()) {
                Object next2 = it2.next();
                AuthInfoV4Response value2 = this.i.getValue();
                if (value2 == null || (c2334661GKfLJJLIIIJLJLI2 = value2.LJJLIIIJLJLI()) == null || (c2334611GKaLJIIIZ2 = c2334661GKfLJJLIIIJLJLI2.LJIIIZ()) == null || (mapLIZLLL = c2334611GKaLJIIIZ2.LIZLLL()) == null || (scopeInfo = mapLIZLLL.get(next2)) == null || (desc = scopeInfo.getDesc()) == null) {
                    desc = "";
                }
                arrayList3.add(desc);
            }
            rl1().LIZJ(arrayList3, new ALambdaS871S0100000_40(this, 209), new ALambdaS881S0100000_50(this, ReportExperiment.MASK_REPORT));
            return;
        }
        PageInfo pageInfo = bl1().get(this.w);
        this.w++;
        el1().addAll(pageInfo.getNoAuthScopes().keySet());
        if (pageInfo.getCanSkipConfirm()) {
            if (pageInfo.getHideScopeDesc()) {
                collectionSubtract = pageInfo.getScopes();
            } else {
                AuthorizationRequest authorizationRequestLJIIJ = cl1().LJIIJ();
                if (authorizationRequestLJIIJ == null || (str = authorizationRequestLJIIJ.optionalScope0) == null || (listEmptyList = StringsKt__StringsKt.split$default((CharSequence) str, new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null)) == null) {
                    listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                }
                collectionSubtract = CollectionsKt___CollectionsKt.subtract(pageInfo.getScopes(), listEmptyList);
            }
            this.h.addAll(collectionSubtract);
            if (this.b == AuthJsbType.AUTH_TEMPLATE && this.R == null) {
                AuthInfoV4Response value3 = this.i.getValue();
                String strJoinToString$default = null;
                if (value3 != null && (c2334661GKfLJJLIIIJLJLI = value3.LJJLIIIJLJLI()) != null && (c2334611GKaLJIIIZ = c2334661GKfLJJLIIIJLJLI.LJIIIZ()) != null && (mapLJ = c2334611GKaLJIIIZ.LJ()) != null && (setKeySet = mapLJ.keySet()) != null) {
                    list = CollectionsKt___CollectionsKt.toList(setKeySet);
                } else {
                    list = null;
                }
                this.R = list;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("page can Skip Confirm, jsb templatesIds=");
                List<String> list2 = this.R;
                if (list2 != null) {
                    strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(list2, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null);
                }
                sb.append(strJoinToString$default);
                C535900KtF.LJ("AUTH_AuthViewModel", StringBuilderCache.release(sb));
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("page can Skip Confirm, pageInfo's scopes=");
            sb2.append(CollectionsKt___CollectionsKt.joinToString$default(pageInfo.getScopes(), Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null));
            C535900KtF.LJ("AUTH_AuthViewModel", StringBuilderCache.release(sb2));
            tl1();
            return;
        }
        if (pageInfo.getScopes().isEmpty() && pageInfo.getNoAuthScopes().keySet().isEmpty()) {
            tl1();
            return;
        }
        this.x++;
        this.S = true;
        ((ArrayList) this.Q).addAll(pageInfo.getScopes());
        this.l.postValue(pageInfo);
    }

    public final void Gl1(boolean z) {
        Fl1(new ALambdaS934S0100000_50(this, 183), z);
    }

    public final void xl1(SendAuth$Response sendAuth$Response) {
        yl1("aweme_auth_result", new ALambdaS522S0200000_50(this, sendAuth$Response, 39), true);
    }

    public final void wl1(final String toUserId, final boolean z) {
        Intrinsics.checkNotNullParameter(toUserId, "toUserId");
        final String str = "follow";
        yl1("aweme_auth_bottom_module_show", new Function1<EventJsonBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.openplatform.viewmodel.AuthLevelViewModel$mobAuthBottomModuleShow$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EventJsonBuilder eventJsonBuilder) {
                String str2;
                EventJsonBuilder it = eventJsonBuilder;
                Intrinsics.checkNotNullParameter(it, "it");
                it.addValuePair("to_user_id", toUserId);
                it.addValuePair("module_type", str);
                if (z) {
                    str2 = ProfileManager.VERSION;
                } else {
                    str2 = "0";
                }
                it.addValuePair("if_auto_select", str2);
                it.addValuePair("auth_level", Integer.valueOf(this.w));
                return Unit.INSTANCE;
            }
        }, true);
    }

    public final void nl1(PageInfo pageInfo, int i) {
        if (pageInfo == null) {
            return;
        }
        Zk1().addAll(pageInfo.getScopes());
        if (i >= 0 && i < bl1().size()) {
            bl1().add(i, pageInfo);
        } else {
            bl1().add(pageInfo);
        }
    }

    public final void Fl1(Function1 function1, boolean z) {
        boolean z2;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("requestAuthInfo authMode=");
        sb.append(this.c);
        sb.append(" authJsbType=");
        sb.append(this.b);
        C535900KtF.LJ("AUTH_AuthViewModel", StringBuilderCache.release(sb));
        dl1().LJIILIIL("request_authInfo", StageType.Net);
        AuthorizationRequest authorizationRequestLJIIJ = cl1().LJIIJ();
        if (authorizationRequestLJIIJ == null) {
            return;
        }
        AuthInfoRequester authInfoRequester = new AuthInfoRequester(authorizationRequestLJIIJ, cl1());
        if (this.y != null) {
            z2 = true;
        } else {
            z2 = false;
        }
        authInfoRequester.LIZ(z2, z, this.f11478J, new ALambdaS513S0200000_40(this, (AuthLevelViewModel) function1, (Function1<? super AuthInfoV4Response, Unit>) 41));
    }

    public final void Jl1(LifecycleOwner lifecycleOwner, InterfaceC2334821GKv authAction) throws Throwable {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(authAction, "authAction");
        C535900KtF.LJ("AUTH_AuthViewModel", "startAuth");
        ml1();
        il1();
        this.f11479O = authAction;
        if (!pl1()) {
            return;
        }
        this.i.observe(lifecycleOwner, new AObjectS185S0100000_50(this, 17));
        if (cl1().LJIILJJIL() == AUTHFROM.QR_CODE) {
            this.D.observe(lifecycleOwner, new AObjectS185S0100000_50(this, 18));
        }
        this.k.observe(lifecycleOwner, new AObjectS185S0100000_50(this, 19));
        this.l.observe(lifecycleOwner, new AObjectS99S0200000_50(this, authAction, 1));
        this.j.observe(lifecycleOwner, new AObjectS186S0100000_51(this, 18));
        ((LiveData) this.F.getValue()).observe(lifecycleOwner, new AObjectS185S0100000_50(this, 20));
        ((LiveData) this.f11480m.getValue()).observe(lifecycleOwner, new AObjectS185S0100000_50(this, 21));
        if (!AccountProxyService.userService().isLogin()) {
            if (TeenModeServiceImpl.LIZ().isTeenModeStatusAvailable()) {
                C535900KtF.LJ("AUTH_AuthViewModel", "isTeenModeStatusAvailable=true");
                ql1();
                return;
            } else {
                C535900KtF.LJ("AUTH_AuthViewModel", "isTeenModeStatusAvailable=false");
                DeviceidManager.INSTANCE.getValidDeviceIdAsync().observeOn(Schedulers.io()).map(new AFunctionS461S0100000_28(new ALambdaS525S0200000_53(this, authAction, 13), 10)).subscribe();
                return;
            }
        }
        Kl1();
    }

    public final void Bl1(List<String> grantedScopes, List<String> list) throws Throwable {
        int value;
        CustomUserModel customUserModel;
        CustomUserModel.IsOwnState isOwnState;
        CustomUserModel customUserModel2;
        Intrinsics.checkNotNullParameter(grantedScopes, "grantedScopes");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AuthConfirm grantedScopes=");
        String strJoinToString$default = null;
        sb.append(CollectionsKt___CollectionsKt.joinToString$default(grantedScopes, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null));
        sb.append(" templatesIds=");
        String str = null;
        if (list != null) {
            strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(list, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null);
        }
        sb.append(strJoinToString$default);
        C535900KtF.LJ("AUTH_AuthViewModel", StringBuilderCache.release(sb));
        MetricManager.LJIIJJI(dl1(), "submit", StageType.UI, 4);
        yl1("aweme_auth_submit", new ALambdaS522S0200000_50(this, (AuthLevelViewModel) grantedScopes, (List<String>) 40), true);
        if (this.w == 1) {
            AuthorizationRequest authorizationRequestLJIIJ = cl1().LJIIJ();
            if (authorizationRequestLJIIJ != null && (customUserModel2 = (CustomUserModel) authorizationRequestLJIIJ.LIZJ.getValue()) != null) {
                str = customUserModel2.LIZ;
            }
            AuthorizationRequest authorizationRequestLJIIJ2 = cl1().LJIIJ();
            if (authorizationRequestLJIIJ2 != null && (customUserModel = (CustomUserModel) authorizationRequestLJIIJ2.LIZJ.getValue()) != null && (isOwnState = customUserModel.LIZIZ) != null) {
                value = isOwnState.getValue();
            } else {
                value = CustomUserModel.IsOwnState.YES.getValue();
            }
            AuthApi.LIZ.getClass();
            C0LJ9.LIZ().reportIdentity(cl1().LIZJ(), str, value).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new SingleObserver<C0LJ6>() { // from class: X.0LJB
                @Override // io.reactivex.SingleObserver
                public final void onSubscribe(Disposable d) {
                    Intrinsics.checkNotNullParameter(d, "d");
                }

                @Override // io.reactivex.SingleObserver
                public final void onError(Throwable e) {
                    Intrinsics.checkNotNullParameter(e, "e");
                    C535900KtF.LIZ("AUTH_AuthViewModel", String.valueOf(e));
                }

                @Override // io.reactivex.SingleObserver
                public final void onSuccess(C0LJ6 c0lj6) {
                    C0LJ6 t2 = c0lj6;
                    Intrinsics.checkNotNullParameter(t2, "t");
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("errorCode: ");
                    sb2.append(t2.LIZIZ());
                    sb2.append(" errorTips: ");
                    sb2.append(t2.LIZJ());
                    C535900KtF.LIZ("AUTH_AuthViewModel", StringBuilderCache.release(sb2));
                }
            });
        }
        if (list != null) {
            this.R = list;
        }
        this.h.addAll(grantedScopes);
        PageInfo value2 = this.l.getValue();
        if (value2 != null) {
            MetricManager metricManagerDl1 = dl1();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("showAuthPage_");
            sb2.append(value2.getLocalAuthLevel());
            metricManagerDl1.LJ(StringBuilderCache.release(sb2));
        }
        tl1();
    }

    public final void vl1(final String toUserId, final boolean z, final boolean z2) {
        final String str = "follow";
        Intrinsics.checkNotNullParameter(toUserId, "toUserId");
        yl1("aweme_auth_bottom_module_click", new Function1<EventJsonBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.openplatform.viewmodel.AuthLevelViewModel$mobAuthBottomModuleClick$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EventJsonBuilder eventJsonBuilder) {
                String str2;
                String str3;
                EventJsonBuilder it = eventJsonBuilder;
                Intrinsics.checkNotNullParameter(it, "it");
                it.addValuePair("to_user_id", toUserId);
                it.addValuePair("module_type", str);
                if (z) {
                    str2 = ProfileManager.VERSION;
                } else {
                    str2 = "0";
                }
                it.addValuePair("if_auto_select", str2);
                if (z2) {
                    str3 = "select";
                } else {
                    str3 = "cancel";
                }
                it.addValuePair("click_type", str3);
                it.addValuePair("auth_level", Integer.valueOf(this.w));
                return Unit.INSTANCE;
            }
        }, true);
    }

    public final void yl1(String event, Function1 function1, boolean z) {
        String strLJ;
        int iLIZLLL;
        int iLIZ;
        String str;
        String string;
        String str2;
        String level;
        RiskLevel riskLevelLIZIZ;
        String string2;
        C2334661GKf c2334661GKfLJJLIIIJLJLI;
        C2334621GKb c2334621GKbLIZJ;
        C2334661GKf c2334661GKfLJJLIIIJLJLI2;
        C2334621GKb c2334621GKbLIZJ2;
        C2334661GKf c2334661GKfLJJLIIIJLJLI3;
        C2334621GKb c2334621GKbLIZJ3;
        Intrinsics.checkNotNullParameter(event, "event");
        EventJsonBuilder eventJsonBuilderNewBuilder = EventJsonBuilder.newBuilder();
        eventJsonBuilderNewBuilder.addValuePair("params_for_special", "uc_login");
        eventJsonBuilderNewBuilder.addValuePair("client_key", cl1().LIZJ());
        AuthInfoV4Response value = this.i.getValue();
        if (value == null || (c2334661GKfLJJLIIIJLJLI3 = value.LJJLIIIJLJLI()) == null || (c2334621GKbLIZJ3 = c2334661GKfLJJLIIIJLJLI3.LIZJ()) == null || (strLJ = c2334621GKbLIZJ3.LJ()) == null) {
            strLJ = "";
        }
        eventJsonBuilderNewBuilder.addValuePair("client_name", strLJ);
        AuthInfoV4Response value2 = this.i.getValue();
        if (value2 != null && (c2334661GKfLJJLIIIJLJLI2 = value2.LJJLIIIJLJLI()) != null && (c2334621GKbLIZJ2 = c2334661GKfLJJLIIIJLJLI2.LIZJ()) != null) {
            iLIZLLL = c2334621GKbLIZJ2.LIZLLL();
        } else {
            iLIZLLL = 0;
        }
        eventJsonBuilderNewBuilder.addValuePair("client_type", Integer.valueOf(iLIZLLL));
        AuthInfoV4Response value3 = this.i.getValue();
        if (value3 != null && (c2334661GKfLJJLIIIJLJLI = value3.LJJLIIIJLJLI()) != null && (c2334621GKbLIZJ = c2334661GKfLJJLIIIJLJLI.LIZJ()) != null) {
            iLIZ = c2334621GKbLIZJ.LIZ();
        } else {
            iLIZ = 0;
        }
        eventJsonBuilderNewBuilder.addValuePair("client_app_type", Integer.valueOf(iLIZ));
        eventJsonBuilderNewBuilder.addValuePair("is_login", (Integer) 1);
        if (this.c == 1) {
            str = "half";
        } else {
            str = "full";
        }
        eventJsonBuilderNewBuilder.addValuePair("panel_type", str);
        eventJsonBuilderNewBuilder.addValuePair("enter_method", cl1().LJ());
        eventJsonBuilderNewBuilder.addValuePair("is_new_process", (Integer) 1);
        eventJsonBuilderNewBuilder.addValuePair("enter_from", cl1().LIZLLL());
        eventJsonBuilderNewBuilder.addValuePair("auth_source", cl1().LIZIZ());
        eventJsonBuilderNewBuilder.addValuePair("sdk_version", cl1().LJII());
        Bundle bundleLJFF = cl1().LJFF();
        String str3 = "0";
        if (bundleLJFF != null) {
            string = bundleLJFF.getString("is_micro_game", "0");
        } else {
            string = null;
        }
        eventJsonBuilderNewBuilder.addValuePair("is_micro_game", string);
        eventJsonBuilderNewBuilder.addValuePair("auth_method", "start_douyin");
        eventJsonBuilderNewBuilder.addValuePair("source", cl1().LJIILJJIL().getKey());
        if (!gl1()) {
            str2 = "0";
        } else {
            str2 = ProfileManager.VERSION;
        }
        eventJsonBuilderNewBuilder.addValuePair("is_lynx_auth", str2);
        if (cl1().LJIILL()) {
            str3 = ProfileManager.VERSION;
        }
        eventJsonBuilderNewBuilder.addValuePair("is_force_native", str3);
        if (function1 != null) {
            Intrinsics.checkNotNull(eventJsonBuilderNewBuilder);
            function1.invoke(eventJsonBuilderNewBuilder);
        }
        if (z) {
            if (!eventJsonBuilderNewBuilder.getHasMap().containsKey("auth_info_all")) {
                eventJsonBuilderNewBuilder.addValuePair("auth_info_all", CollectionsKt___CollectionsKt.joinToString$default(Zk1(), Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null));
            }
            if (!eventJsonBuilderNewBuilder.getHasMap().containsKey("auth_info_show")) {
                TreeSet treeSet = new TreeSet();
                treeSet.addAll(this.Q);
                eventJsonBuilderNewBuilder.addValuePair("auth_info_show", CollectionsKt___CollectionsKt.joinToString$default(treeSet, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null));
            }
            if (!eventJsonBuilderNewBuilder.getHasMap().containsKey("auth_info_select")) {
                TreeSet treeSet2 = new TreeSet();
                treeSet2.addAll(this.h);
                eventJsonBuilderNewBuilder.addValuePair("auth_info_select", CollectionsKt___CollectionsKt.joinToString$default(treeSet2, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null));
            }
        }
        Bundle bundleLJFF2 = cl1().LJFF();
        if (bundleLJFF2 != null && (string2 = bundleLJFF2.getString("mob_extra_params")) != null && string2.length() > 0) {
            try {
                JSONObject jSONObject = new JSONObject(string2);
                Iterator<String> itKeys = jSONObject.keys();
                Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    eventJsonBuilderNewBuilder.addValuePair(next, jSONObject.optString(next));
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.o.vie1.aut38", "me", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        eventJsonBuilderNewBuilder.addValuePair("is_skip_all", Integer.valueOf(Integer.parseInt(Yk1())));
        C2334741GKn c2334741GKn = this.g;
        if (c2334741GKn == null || (riskLevelLIZIZ = c2334741GKn.LIZIZ()) == null || (level = riskLevelLIZIZ.getLevel()) == null) {
            level = RiskLevel.NONE.getLevel();
        }
        eventJsonBuilderNewBuilder.addValuePair("risk_type", level);
        TrackerAttributionWrapper.mobClickHelperOnEventV3(event, eventJsonBuilderNewBuilder.build(), "com.ss.android.ugc.aweme.openplatform.viewmodel.AuthLevelViewModel", "com.ss.android.ugc.aweme.openplatform.viewmodel.AuthLevelViewModel", "mobEvent", "(Ljava/lang/String;ZLkotlin/jvm/functions/Function1;)V", "0");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AuthLevelViewModel(FragmentActivity activity, Bundle intentExtras, AuthJsbType authJsbType, int i) {
        super(activity, intentExtras, authJsbType, i);
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(intentExtras, "intentExtras");
        Intrinsics.checkNotNullParameter(authJsbType, "authJsbType");
        this.A = new WeakReference<>(null);
        this.C = LazyKt__LazyJVMKt.lazy(new ALambdaS871S0100000_40(this, 208));
        this.D = new MutableLiveData<>();
        this.E = new MutableLiveData<>();
        this.F = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) AFLambdaS338S0000000_40.get$arr$(718));
        this.G = LazyKt__LazyJVMKt.lazy(new ALambdaS881S0100000_50(this, 239));
        this.L = new LinkedHashMap();
        this.N = new ArrayList();
        this.P = true;
        this.Q = new ArrayList();
    }
}
