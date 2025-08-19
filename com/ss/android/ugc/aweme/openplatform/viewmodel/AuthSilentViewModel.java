package com.ss.android.ugc.aweme.openplatform.viewmodel;

import X.C0LIM;
import X.C0LJ9;
import X.C0VSS;
import X.C19928612rR;
import X.C1GL1;
import X.C1GL6;
import X.C2334611GKa;
import X.C2334621GKb;
import X.C2334631GKc;
import X.C2334661GKf;
import X.C2334671GKg;
import X.C2334831GKw;
import X.C535900KtF;
import Y.AFunctionS461S0100000_28;
import Y.AObjectS185S0100000_50;
import Y.AObjectS186S0100000_51;
import android.content.Context;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.statisticlogger.DeviceidManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.account.common.model.SendAuth$Response;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventJsonBuilder;
import com.ss.android.ugc.aweme.base.TerminalMonitor;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.compliance.protection.serviceimpl.TeenModeServiceImpl;
import com.ss.android.ugc.aweme.openplatform.api.model.AuthJsbType;
import com.ss.android.ugc.aweme.openplatform.auth.AuthInfoRequester;
import com.ss.android.ugc.aweme.openplatform.entity.PageInfo;
import com.ss.android.ugc.aweme.openplatform.entity.RiskLevel;
import com.ss.android.ugc.aweme.openplatform.entity.UserData;
import com.ss.android.ugc.aweme.openplatform.entity.auth.AuthInfoV4Response;
import com.ss.android.ugc.aweme.openplatform.manager.MetricManager;
import com.ss.android.ugc.aweme.openplatform.manager.StageType;
import com.ss.android.ugc.aweme.openplatform.model.AuthorizationRequest;
import com.ss.android.ugc.aweme.openplatform.network.AuthApi;
import com.xiaomi.mipush.sdk.Constants;
import io.reactivex.SingleObserver;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.TreeSet;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS513S0200000_40;
import kotlin.jvm.internal.ALambdaS522S0200000_50;
import kotlin.jvm.internal.ALambdaS924S0100000_40;
import kotlin.jvm.internal.ALambdaS934S0100000_50;
import kotlin.jvm.internal.ALambdaS937S0100000_53;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes47.dex */
public final class AuthSilentViewModel extends BaseAuthViewModel {
    public int v;
    public boolean w;
    public C1GL6 x;
    public boolean y;

    @Override // com.ss.android.ugc.aweme.openplatform.viewmodel.BaseAuthViewModel
    public final String Yk1() {
        return ProfileManager.VERSION;
    }

    @Override // com.ss.android.ugc.aweme.openplatform.viewmodel.BaseAuthViewModel
    public final boolean gl1() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.openplatform.viewmodel.BaseAuthViewModel
    public final int getPageType() {
        if (this.y) {
            return 2;
        }
        return 1;
    }

    public final void vl1() {
        String string;
        C1GL6 c1gl6 = this.x;
        if (c1gl6 != null) {
            SendAuth$Response sendAuth$Response = new SendAuth$Response();
            sendAuth$Response.errorCode = -2;
            FragmentActivity fragmentActivity = this.e.get();
            if (fragmentActivity == null || (string = fragmentActivity.getString(R.string.__res_0x7f11651f)) == null) {
                string = "";
            }
            sendAuth$Response.errorMsg = string;
            c1gl6.onAuthFailed(sendAuth$Response);
        }
    }

    public final void ul1() {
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
        tl1(this, "aweme_auth_refuse", new ALambdaS934S0100000_50(this, 185), 2);
        bl1().clear();
    }

    public final boolean pl1() throws JSONException {
        String str;
        String string = null;
        if (!ComplianceServiceProvider.teenModeService().isTeenModeON() && !AccountProxyService.userService().getCurUser().isTeenUser) {
            if (ComplianceServiceProvider.businessService().isGuestMode()) {
                C535900KtF.LIZJ("AuthSilentViewModel", "GuestMode now, can't auth", null);
                SendAuth$Response sendAuth$Response = new SendAuth$Response();
                sendAuth$Response.errorCode = 2190017;
                FragmentActivity fragmentActivity = this.e.get();
                if (fragmentActivity != null) {
                    string = fragmentActivity.getString(R.string.__res_0x7f116532);
                }
                sendAuth$Response.errorMsg = string;
                C1GL6 c1gl6 = this.x;
                if (c1gl6 != null) {
                    c1gl6.onAuthFailed(sendAuth$Response);
                }
                return false;
            }
            return true;
        }
        C535900KtF.LIZJ("AuthSilentViewModel", "TeenMode on, can't auth", null);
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
        C1GL6 c1gl62 = this.x;
        if (c1gl62 != null) {
            c1gl62.onAuthFailed(sendAuth$Response2);
        }
        return false;
    }

    public final void ql1() {
        C2334661GKf c2334661GKfLJJLIIIJLJLI;
        UserData userDataLJIIL;
        ArrayList<String> authorizeBannedPlatform;
        C535900KtF.LJ("AuthSilentViewModel", "doLogin");
        FragmentActivity fragmentActivity = this.e.get();
        if (fragmentActivity == null) {
            return;
        }
        if (this.w) {
            C535900KtF.LJ("AuthSilentViewModel", "repeatLogin error");
            SendAuth$Response sendAuth$Response = new SendAuth$Response();
            sendAuth$Response.errorCode = 10008;
            sendAuth$Response.errorMsg = "用户过期";
            C1GL6 c1gl6 = this.x;
            if (c1gl6 != null) {
                c1gl6.onAuthFailed(sendAuth$Response);
                return;
            }
            return;
        }
        this.w = true;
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
        C535900KtF.LJ("AuthSilentViewModel", "AccountProxyService.showLogin");
        MetricManager metricManagerDl1 = dl1();
        Lazy<Keva> lazy = MetricManager.LJIJ;
        metricManagerDl1.LJIILIIL("login", StageType.Normal);
        String str2 = (String) cl1().LJJI.getValue();
        if (str2 == null) {
            str2 = "authorize";
        }
        if (!Intrinsics.areEqual(str2, "")) {
            str = str2;
        }
        AccountProxyService.showLogin(fragmentActivity, str, "", bundle, new AccountProxyService.OnLoginCallback() { // from class: X.1GKu
            @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
            public final void onResultOK() {
                C535900KtF.LJ("AuthSilentViewModel", "login success");
                this.a.dl1().LJ("login");
                this.a.wl1(false);
            }

            @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
            public final void onResultCancelled(Bundle bundle2) {
                C535900KtF.LJ("AuthSilentViewModel", "login fail");
                this.a.dl1().LJ("login");
                this.a.vl1();
            }
        });
    }

    public final void ol1() {
        boolean z;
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
        C2334661GKf c2334661GKfLJJLIIIJLJLI7;
        List<C2334831GKw> listLJII;
        C2334661GKf c2334661GKfLJJLIIIJLJLI8;
        C2334661GKf c2334661GKfLJJLIIIJLJLI9;
        C2334611GKa c2334611GKaLJIIIZ;
        AuthorizationRequest authorizationRequestLJIIJ = cl1().LJIIJ();
        if (authorizationRequestLJIIJ == null) {
            return;
        }
        AuthInfoV4Response value6 = this.i.getValue();
        if (value6 != null && (c2334661GKfLJJLIIIJLJLI9 = value6.LJJLIIIJLJLI()) != null && (c2334611GKaLJIIIZ = c2334661GKfLJJLIIIJLJLI9.LJIIIZ()) != null && c2334611GKaLJIIIZ.LIZJ()) {
            z = true;
        } else {
            z = false;
        }
        String strLJIIJJI = null;
        if (z) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("has invalid scope, all_scopes = ");
            C2334631GKc.LIZ.getClass();
            sb.append(C2334631GKc.LIZIZ(authorizationRequestLJIIJ));
            C535900KtF.LJ("AuthSilentViewModel", StringBuilderCache.release(sb));
            FragmentActivity fragmentActivity = this.e.get();
            if (fragmentActivity != null) {
                Context applicationContext = fragmentActivity.getApplicationContext();
                AuthInfoV4Response value7 = this.i.getValue();
                if (value7 != null && (c2334661GKfLJJLIIIJLJLI8 = value7.LJJLIIIJLJLI()) != null) {
                    strLJIIJJI = c2334661GKfLJJLIIIJLJLI8.LJIIJJI();
                }
                DmtToast.makeNeutralToast(applicationContext, strLJIIJJI).show();
            }
        }
        if (this.g.LIZIZ() == RiskLevel.HIGH) {
            SendAuth$Response sendAuth$Response = new SendAuth$Response();
            sendAuth$Response.errorCode = -6;
            sendAuth$Response.errorMsg = "";
            C1GL6 c1gl6 = this.x;
            if (c1gl6 != null) {
                c1gl6.onAuthFailed(sendAuth$Response);
                return;
            }
            return;
        }
        AuthInfoV4Response value8 = this.i.getValue();
        if (value8 != null && (c2334661GKfLJJLIIIJLJLI7 = value8.LJJLIIIJLJLI()) != null && (listLJII = c2334661GKfLJJLIIIJLJLI7.LJII()) != null && !listLJII.isEmpty()) {
            SendAuth$Response sendAuth$Response2 = new SendAuth$Response();
            sendAuth$Response2.errorCode = -7;
            sendAuth$Response2.errorMsg = "";
            C1GL6 c1gl62 = this.x;
            if (c1gl62 != null) {
                c1gl62.onAuthFailed(sendAuth$Response2);
                return;
            }
            return;
        }
        C535900KtF.LJ("AuthSilentViewModel", "handlePageInfo");
        if (C0LIM.LIZ().getOpenRandomIdentity() == 1 && ((((value = this.i.getValue()) != null && (c2334661GKfLJJLIIIJLJLI5 = value.LJJLIIIJLJLI()) != null && (c2334621GKbLIZJ2 = c2334661GKfLJJLIIIJLJLI5.LIZJ()) != null && (numLIZJ = c2334621GKbLIZJ2.LIZJ()) != null && numLIZJ.intValue() == 2 && ((value5 = this.i.getValue()) == null || (c2334661GKfLJJLIIIJLJLI6 = value5.LJJLIIIJLJLI()) == null || (c2334621GKbLIZJ3 = c2334661GKfLJJLIIIJLJLI6.LIZJ()) == null || c2334621GKbLIZJ3.LIZ() != 2)) || ((value2 = this.i.getValue()) != null && (c2334661GKfLJJLIIIJLJLI2 = value2.LJJLIIIJLJLI()) != null && (c2334621GKbLIZJ = c2334661GKfLJJLIIIJLJLI2.LIZJ()) != null && c2334621GKbLIZJ.LIZ() == 2 && (value3 = this.i.getValue()) != null && (c2334661GKfLJJLIIIJLJLI3 = value3.LJJLIIIJLJLI()) != null && (numLJFF = c2334661GKfLJJLIIIJLJLI3.LJFF()) != null && numLJFF.intValue() == 0)) && (value4 = this.i.getValue()) != null && (c2334661GKfLJJLIIIJLJLI4 = value4.LJJLIIIJLJLI()) != null && (c2334671GKgLJIIJ2 = c2334661GKfLJJLIIIJLJLI4.LJIIJ()) != null && (pageInfoLIZ = c2334671GKgLJIIJ2.LIZ()) != null && (scopes = pageInfoLIZ.getScopes()) != null && scopes.contains("user_info"))) {
            dl1().LJIILIIL("requestRandomIdentity", StageType.Net);
            AuthApi.LIZ.getClass();
            C0LJ9.LIZ().getRandomIdentity(cl1().LIZJ(), true).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new SingleObserver<C19928612rR>() { // from class: X.12rP
                @Override // io.reactivex.SingleObserver
                public final void onSubscribe(Disposable d) {
                    Intrinsics.checkNotNullParameter(d, "d");
                }

                @Override // io.reactivex.SingleObserver
                public final void onError(Throwable e) {
                    Intrinsics.checkNotNullParameter(e, "e");
                    this.a.dl1().LJ("requestRandomIdentity");
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("getRandomIdentity error:");
                    sb2.append(e);
                    C535900KtF.LJ("AuthSilentViewModel", StringBuilderCache.release(sb2));
                }

                @Override // io.reactivex.SingleObserver
                public final void onSuccess(C19928612rR c19928612rR) {
                    C19928612rR t2 = c19928612rR;
                    Intrinsics.checkNotNullParameter(t2, "t");
                    this.a.dl1().LJ("requestRandomIdentity");
                    Integer numLIZIZ = t2.LIZIZ();
                    if (numLIZIZ == null || numLIZIZ.intValue() != 0 || t2.LIZ() == null) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("getRandomIdentity fail:");
                        sb2.append(t2.LIZJ());
                        C535900KtF.LJ("AuthSilentViewModel", StringBuilderCache.release(sb2));
                    }
                }
            });
        }
        AuthInfoV4Response value9 = this.i.getValue();
        if (value9 != null && (c2334661GKfLJJLIIIJLJLI = value9.LJJLIIIJLJLI()) != null && (c2334671GKgLJIIJ = c2334661GKfLJJLIIIJLJLI.LJIIJ()) != null) {
            nl1(this, c2334671GKgLJIIJ.LIZ());
            nl1(this, c2334671GKgLJIIJ.LIZJ());
            nl1(this, c2334671GKgLJIIJ.LIZIZ());
        }
        Iterator<T> it = bl1().iterator();
        while (it.hasNext()) {
            if (!((PageInfo) it.next()).getCanSkipConfirm()) {
                this.y = false;
            }
        }
        rl1();
    }

    public final void rl1() {
        Collection<? extends String> collectionSubtract;
        C2334661GKf c2334661GKfLJJLIIIJLJLI;
        List<C1GL1> listLIZIZ;
        if (this.v >= bl1().size()) {
            al1().LJ = System.currentTimeMillis();
            ArrayList arrayList = new ArrayList();
            AuthInfoV4Response value = this.i.getValue();
            if (value != null && (c2334661GKfLJJLIIIJLJLI = value.LJJLIIIJLJLI()) != null && (listLIZIZ = c2334661GKfLJJLIIIJLJLI.LIZIZ()) != null) {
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
            SendAuth$Response sendAuth$Response = new SendAuth$Response();
            sendAuth$Response.errorCode = -5;
            sendAuth$Response.errorMsg = "";
            C1GL6 c1gl6 = this.x;
            if (c1gl6 != null) {
                c1gl6.onAuthFailed(sendAuth$Response);
                return;
            }
            return;
        }
        PageInfo pageInfo = bl1().get(this.v);
        this.v++;
        el1().addAll(pageInfo.getNoAuthScopes().keySet());
        if (pageInfo.getCanSkipConfirm()) {
            if (pageInfo.getHideScopeDesc()) {
                collectionSubtract = pageInfo.getScopes();
            } else {
                collectionSubtract = CollectionsKt___CollectionsKt.subtract(pageInfo.getScopes(), CollectionsKt__CollectionsKt.emptyList());
            }
            this.h.addAll(collectionSubtract);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("page can Skip Confirm, pageInfo's scopes=");
            sb.append(CollectionsKt___CollectionsKt.joinToString$default(pageInfo.getScopes(), Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null));
            C535900KtF.LJ("AuthSilentViewModel", StringBuilderCache.release(sb));
            rl1();
            return;
        }
        if (pageInfo.getScopes().isEmpty() && pageInfo.getNoAuthScopes().keySet().isEmpty()) {
            rl1();
            return;
        }
        this.l.postValue(pageInfo);
        SendAuth$Response sendAuth$Response2 = new SendAuth$Response();
        sendAuth$Response2.errorCode = -4;
        sendAuth$Response2.errorMsg = "";
        C1GL6 c1gl62 = this.x;
        if (c1gl62 == null) {
            return;
        }
        c1gl62.onAuthFailed(sendAuth$Response2);
    }

    public final void sl1(SendAuth$Response sendAuth$Response) {
        tl1(this, "aweme_auth_result", new ALambdaS522S0200000_50(this, sendAuth$Response, 41), 2);
    }

    public final void wl1(boolean z) {
        ALambdaS924S0100000_40 aLambdaS924S0100000_40 = new ALambdaS924S0100000_40(this, 191);
        dl1().LJIILIIL("requestAuthInfo", StageType.Net);
        AuthorizationRequest authorizationRequestLJIIJ = cl1().LJIIJ();
        if (authorizationRequestLJIIJ != null) {
            new AuthInfoRequester(authorizationRequestLJIIJ, cl1()).LIZ(false, z, true, new ALambdaS513S0200000_40(this, (AuthSilentViewModel) aLambdaS924S0100000_40, (Function1<? super AuthInfoV4Response, Unit>) 42));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AuthSilentViewModel(FragmentActivity activity, Bundle intentExtras) {
        super(activity, intentExtras, AuthJsbType.AUTH_NORMAL, 0);
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(intentExtras, "intentExtras");
        this.y = true;
    }

    public static void nl1(AuthSilentViewModel authSilentViewModel, PageInfo pageInfo) {
        if (pageInfo == null) {
            authSilentViewModel.getClass();
        } else {
            authSilentViewModel.Zk1().addAll(pageInfo.getScopes());
            authSilentViewModel.bl1().add(pageInfo);
        }
    }

    public final void xl1(LifecycleOwner lifecycleOwner, C1GL6 c1gl6) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        il1();
        ml1();
        this.x = c1gl6;
        if (!pl1()) {
            return;
        }
        this.i.observe(lifecycleOwner, new AObjectS185S0100000_50(this, 22));
        this.k.observe(lifecycleOwner, new AObjectS185S0100000_50(this, 23));
        ((LiveData) this.f11480m.getValue()).observe(lifecycleOwner, new AObjectS185S0100000_50(this, 24));
        this.j.observe(lifecycleOwner, new AObjectS186S0100000_51(this, 19));
        if (AccountProxyService.userService().isLogin()) {
            wl1(false);
        } else if (TeenModeServiceImpl.LIZ().isTeenModeStatusAvailable()) {
            C535900KtF.LJ("AuthSilentViewModel", "isTeenModeStatusAvailable=true");
            ql1();
        } else {
            C535900KtF.LJ("AuthSilentViewModel", "isTeenModeStatusAvailable=false");
            DeviceidManager.INSTANCE.getValidDeviceIdAsync().observeOn(Schedulers.io()).map(new AFunctionS461S0100000_28(new ALambdaS937S0100000_53(this, 85), 11)).subscribe();
        }
    }

    public static void tl1(AuthSilentViewModel authSilentViewModel, String event, Function1 function1, int i) {
        boolean z;
        String strLJ;
        int iLIZLLL;
        int iLIZ;
        String string;
        String level;
        String string2;
        C2334661GKf c2334661GKfLJJLIIIJLJLI;
        C2334621GKb c2334621GKbLIZJ;
        C2334661GKf c2334661GKfLJJLIIIJLJLI2;
        C2334621GKb c2334621GKbLIZJ2;
        C2334661GKf c2334661GKfLJJLIIIJLJLI3;
        C2334621GKb c2334621GKbLIZJ3;
        Function1 function12 = function1;
        if ((i & 2) != 0) {
            z = true;
        } else {
            z = false;
        }
        if ((i & 4) != 0) {
            function12 = null;
        }
        authSilentViewModel.getClass();
        Intrinsics.checkNotNullParameter(event, "event");
        EventJsonBuilder eventJsonBuilderNewBuilder = EventJsonBuilder.newBuilder();
        eventJsonBuilderNewBuilder.addValuePair("params_for_special", "uc_login");
        eventJsonBuilderNewBuilder.addValuePair("client_key", authSilentViewModel.cl1().LIZJ());
        AuthInfoV4Response value = authSilentViewModel.i.getValue();
        if (value == null || (c2334661GKfLJJLIIIJLJLI3 = value.LJJLIIIJLJLI()) == null || (c2334621GKbLIZJ3 = c2334661GKfLJJLIIIJLJLI3.LIZJ()) == null || (strLJ = c2334621GKbLIZJ3.LJ()) == null) {
            strLJ = "";
        }
        eventJsonBuilderNewBuilder.addValuePair("client_name", strLJ);
        AuthInfoV4Response value2 = authSilentViewModel.i.getValue();
        if (value2 != null && (c2334661GKfLJJLIIIJLJLI2 = value2.LJJLIIIJLJLI()) != null && (c2334621GKbLIZJ2 = c2334661GKfLJJLIIIJLJLI2.LIZJ()) != null) {
            iLIZLLL = c2334621GKbLIZJ2.LIZLLL();
        } else {
            iLIZLLL = 0;
        }
        eventJsonBuilderNewBuilder.addValuePair("client_type", Integer.valueOf(iLIZLLL));
        AuthInfoV4Response value3 = authSilentViewModel.i.getValue();
        if (value3 != null && (c2334661GKfLJJLIIIJLJLI = value3.LJJLIIIJLJLI()) != null && (c2334621GKbLIZJ = c2334661GKfLJJLIIIJLJLI.LIZJ()) != null) {
            iLIZ = c2334621GKbLIZJ.LIZ();
        } else {
            iLIZ = 0;
        }
        eventJsonBuilderNewBuilder.addValuePair("client_app_type", Integer.valueOf(iLIZ));
        eventJsonBuilderNewBuilder.addValuePair("is_login", (Integer) 1);
        eventJsonBuilderNewBuilder.addValuePair("panel_type", "full");
        eventJsonBuilderNewBuilder.addValuePair("enter_method", authSilentViewModel.cl1().LJ());
        eventJsonBuilderNewBuilder.addValuePair("is_new_process", (Integer) 1);
        eventJsonBuilderNewBuilder.addValuePair("enter_from", authSilentViewModel.cl1().LIZLLL());
        eventJsonBuilderNewBuilder.addValuePair("auth_source", authSilentViewModel.cl1().LIZIZ());
        eventJsonBuilderNewBuilder.addValuePair("sdk_version", authSilentViewModel.cl1().LJII());
        Bundle bundleLJFF = authSilentViewModel.cl1().LJFF();
        if (bundleLJFF != null) {
            string = bundleLJFF.getString("is_micro_game", "0");
        } else {
            string = null;
        }
        eventJsonBuilderNewBuilder.addValuePair("is_micro_game", string);
        if (function12 != null) {
            Intrinsics.checkNotNull(eventJsonBuilderNewBuilder);
            function12.invoke(eventJsonBuilderNewBuilder);
        }
        if (z) {
            if (!eventJsonBuilderNewBuilder.getHasMap().containsKey("auth_info_all")) {
                eventJsonBuilderNewBuilder.addValuePair("auth_info_all", CollectionsKt___CollectionsKt.joinToString$default(authSilentViewModel.Zk1(), Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null));
            }
            if (!eventJsonBuilderNewBuilder.getHasMap().containsKey("auth_info_select")) {
                TreeSet treeSet = new TreeSet();
                treeSet.addAll(authSilentViewModel.h);
                eventJsonBuilderNewBuilder.addValuePair("auth_info_select", CollectionsKt___CollectionsKt.joinToString$default(treeSet, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null));
            }
        }
        Bundle bundleLJFF2 = authSilentViewModel.cl1().LJFF();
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.o.vie1.aut65", "me", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        eventJsonBuilderNewBuilder.addValuePair("is_skip_all", ProfileManager.VERSION);
        RiskLevel riskLevelLIZIZ = authSilentViewModel.g.LIZIZ();
        if (riskLevelLIZIZ == null || (level = riskLevelLIZIZ.getLevel()) == null) {
            level = RiskLevel.NONE.getLevel();
        }
        eventJsonBuilderNewBuilder.addValuePair("risk_type", level);
        TrackerAttributionWrapper.mobClickHelperOnEventV3(event, eventJsonBuilderNewBuilder.build(), "com.ss.android.ugc.aweme.openplatform.viewmodel.AuthSilentViewModel", "com.ss.android.ugc.aweme.openplatform.viewmodel.AuthSilentViewModel", "mobEvent", "(Ljava/lang/String;ZLkotlin/jvm/functions/Function1;)V", "0");
    }
}
