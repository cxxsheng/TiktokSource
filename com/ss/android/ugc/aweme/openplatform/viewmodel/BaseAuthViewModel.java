package com.ss.android.ugc.aweme.openplatform.viewmodel;

import X.C0LHO;
import X.C0LI6;
import X.C0LI7;
import X.C0LI8;
import X.C2334741GKn;
import X.C473740IbB;
import X.C535900KtF;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.account.common.model.SendAuth$Response;
import com.ss.android.ugc.aweme.app.event.EventJsonBuilder;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.TerminalMonitor;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.openplatform.api.model.AuthJsbType;
import com.ss.android.ugc.aweme.openplatform.auth.AuthMetric;
import com.ss.android.ugc.aweme.openplatform.auth.AuthParams;
import com.ss.android.ugc.aweme.openplatform.entity.CheckUserTicket;
import com.ss.android.ugc.aweme.openplatform.entity.PageInfo;
import com.ss.android.ugc.aweme.openplatform.entity.auth.AuthInfoV4Response;
import com.ss.android.ugc.aweme.openplatform.manager.MetricManager;
import com.ss.android.ugc.aweme.openplatform.model.AuthorizationRequest;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.TreeSet;
import java.util.UUID;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.AFLambdaS337S0000000_39;
import kotlin.jvm.internal.AFLambdaS342S0000000_44;
import kotlin.jvm.internal.AFLambdaS348S0000000_50;
import kotlin.jvm.internal.ALambdaS575S0200000_50;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.ALambdaS872S0100000_41;
import kotlin.jvm.internal.ALambdaS881S0100000_50;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes47.dex */
public abstract class BaseAuthViewModel extends ViewModel {
    public final Bundle a;
    public final AuthJsbType b;
    public final int c;
    public final String d;
    public final WeakReference<FragmentActivity> e;
    public final Lazy f;
    public final C2334741GKn g;
    public final Set<String> h;
    public final MutableLiveData<AuthInfoV4Response> i;
    public final MutableLiveData<CheckUserTicket> j;
    public final MutableLiveData<String> k;
    public final MutableLiveData<PageInfo> l;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f11480m;
    public final Lazy n;
    public final Lazy o;
    public final Lazy p;
    public final Lazy q;
    public final Lazy r;
    public final Lazy s;

    /* renamed from: t, reason: collision with root package name */
    public final Lazy f11481t;
    public final Lazy u;

    public abstract String Yk1();

    public abstract int getPageType();

    public abstract boolean gl1();

    public final TreeSet<String> Zk1() {
        return (TreeSet) this.n.getValue();
    }

    public final AuthMetric al1() {
        return (AuthMetric) this.p.getValue();
    }

    public final List<PageInfo> bl1() {
        return (List) this.s.getValue();
    }

    public final AuthParams cl1() {
        return (AuthParams) this.f.getValue();
    }

    public final MetricManager dl1() {
        return (MetricManager) this.o.getValue();
    }

    public final List<String> el1() {
        return (List) this.f11481t.getValue();
    }

    public final boolean fl1() {
        return ((Boolean) this.u.getValue()).booleanValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x003c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void kl1() {
        /*
            r4 = this;
            com.ss.android.ugc.aweme.app.event.EventJsonBuilder r3 = com.ss.android.ugc.aweme.app.event.EventJsonBuilder.newBuilder()
            com.ss.android.ugc.aweme.openplatform.auth.AuthParams r0 = r4.cl1()
            java.lang.String r1 = r0.LIZJ()
            java.lang.String r0 = "client_key"
            r3.addValuePair(r0, r1)
            androidx.lifecycle.MutableLiveData<com.ss.android.ugc.aweme.openplatform.entity.auth.AuthInfoV4Response> r0 = r4.i
            java.lang.Object r0 = r0.getValue()
            com.ss.android.ugc.aweme.base.api.BaseResponse r0 = (com.ss.android.ugc.aweme.base.api.BaseResponse) r0
            r2 = 0
            if (r0 == 0) goto La9
            int r0 = r0.status_code
            java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
        L22:
            java.lang.String r0 = "error_code"
            r3.addValuePair(r0, r1)
            com.ss.android.ugc.aweme.openplatform.auth.AuthParams r0 = r4.cl1()
            com.ss.android.ugc.aweme.openplatform.model.AuthorizationRequest r1 = r0.LJIIJ()
            if (r1 == 0) goto L3c
            X.1GKc r0 = X.C2334631GKc.LIZ
            r0.getClass()
            java.lang.String r1 = X.C2334631GKc.LIZIZ(r1)
            if (r1 != 0) goto L3e
        L3c:
            java.lang.String r1 = ""
        L3e:
            java.lang.String r0 = "auth_scope"
            r3.addValuePair(r0, r1)
            int r0 = r4.getPageType()
            java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
            java.lang.String r0 = "page_type"
            r3.addValuePair(r0, r1)
            androidx.lifecycle.MutableLiveData<com.ss.android.ugc.aweme.openplatform.entity.auth.AuthInfoV4Response> r0 = r4.i
            java.lang.Object r0 = r0.getValue()
            com.ss.android.ugc.aweme.openplatform.entity.auth.AuthInfoV4Response r0 = (com.ss.android.ugc.aweme.openplatform.entity.auth.AuthInfoV4Response) r0
            if (r0 == 0) goto La0
            X.1GKf r0 = r0.LJJLIIIJLJLI()
            if (r0 == 0) goto La0
            com.ss.android.ugc.aweme.openplatform.entity.UserData r0 = r0.LJIIL()
            if (r0 == 0) goto La0
            boolean r0 = r0.isLogin()
        L6a:
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r0)
            java.lang.String r0 = "login_state"
            r3.addValuePair(r0, r1)
            com.ss.android.ugc.aweme.openplatform.auth.AuthParams r0 = r4.cl1()
            java.lang.String r1 = r0.LJ()
            java.lang.String r0 = "enter_method"
            r3.addValuePair(r0, r1)
            androidx.lifecycle.MutableLiveData<com.ss.android.ugc.aweme.openplatform.entity.auth.AuthInfoV4Response> r0 = r4.i
            java.lang.Object r0 = r0.getValue()
            com.ss.android.ugc.aweme.base.api.BaseResponse r0 = (com.ss.android.ugc.aweme.base.api.BaseResponse) r0
            if (r0 == 0) goto L90
            com.ss.android.ugc.aweme.base.api.BaseResponse$ServerTimeExtra r0 = r0.extra
            if (r0 == 0) goto L90
            java.lang.String r2 = r0.logid
        L90:
            java.lang.String r0 = "logid"
            r3.addValuePair(r0, r2)
            org.json.JSONObject r2 = r3.build()
            java.lang.String r1 = "open_auth_success_new"
            r0 = 0
            com.ss.android.ugc.aweme.base.TerminalMonitor.monitorStatusRate(r1, r0, r2)
            return
        La0:
            com.ss.android.ugc.aweme.account.service.IAccountUserService r0 = com.ss.android.ugc.aweme.account.AccountProxyService.userService()
            boolean r0 = r0.isLogin()
            goto L6a
        La9:
            r1 = r2
            goto L22
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.openplatform.viewmodel.BaseAuthViewModel.kl1():void");
    }

    public final void ml1() {
        String str;
        AuthMetric authMetricAl1 = al1();
        authMetricAl1.getClass();
        authMetricAl1.LIZJ = System.currentTimeMillis();
        authMetricAl1.LIZIZ().LJIIL();
        MetricManager metricManagerLIZIZ = authMetricAl1.LIZIZ();
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("local_auth_id", authMetricAl1.LIZ.d);
            jSONObject.put("auth_id", authMetricAl1.LIZ.d);
            jSONObject.put("params_for_special", "uc_login");
            jSONObject.put("client_key", authMetricAl1.LIZ.cl1().LIZJ());
            jSONObject.put("launch_method", (String) authMetricAl1.LIZ.cl1().LJIIIIZZ.getValue());
            jSONObject.put("sdk_version", authMetricAl1.LIZ.cl1().LJII());
            long jLJIILIIL = 0;
            if (authMetricAl1.LIZ.cl1().LJIILIIL() != 0) {
                jLJIILIIL = authMetricAl1.LIZJ - authMetricAl1.LIZ.cl1().LJIILIIL();
            }
            jSONObject.put("open_sdk_launch_duration", jLJIILIIL);
            jSONObject.put("is_normal_end", 0);
            if (C0LHO.LIZ()) {
                str = ProfileManager.VERSION;
            } else {
                str = "0";
            }
            jSONObject.put("is_cold_start", str);
            Lazy<Keva> lazy = MetricManager.LJIJ;
            jSONObject.put("auth_date", C473740IbB.LIZ(authMetricAl1.LIZJ));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.o.aut.AuthMetric", "st", "java/lang/Exception", ProfileManager.VERSION);
            C535900KtF.LIZLLL("TAG", e);
        }
        metricManagerLIZIZ.LJIILL(jSONObject);
    }

    public final void hl1() {
        String str;
        String str2;
        String str3;
        String string;
        String string2;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("launch_method", (String) cl1().LJIIIIZZ.getValue());
        eventMapBuilderNewBuilder.appendParam("params_for_special", "uc_login");
        eventMapBuilderNewBuilder.appendParam("enter_method", cl1().LJ());
        eventMapBuilderNewBuilder.appendParam("auth_source", cl1().LIZIZ());
        eventMapBuilderNewBuilder.appendParam("client_key", cl1().LIZJ());
        eventMapBuilderNewBuilder.appendParam("sdk_version", cl1().LJII());
        long jCurrentTimeMillis = 0;
        if (cl1().LJIILIIL() != 0) {
            jCurrentTimeMillis = System.currentTimeMillis() - cl1().LJIILIIL();
        }
        eventMapBuilderNewBuilder.appendParam("open_sdk_launch_duration", jCurrentTimeMillis);
        String str4 = "0";
        if (!C0LHO.LIZ()) {
            str = "0";
        } else {
            str = ProfileManager.VERSION;
        }
        eventMapBuilderNewBuilder.appendParam("is_cold_start", str);
        if (this.c == 1) {
            str2 = "half";
        } else {
            str2 = "full";
        }
        eventMapBuilderNewBuilder.appendParam("panel_type", str2);
        Bundle bundleLJFF = cl1().LJFF();
        if (bundleLJFF != null && (string2 = bundleLJFF.getString("is_micro_game", "0")) != null) {
            str4 = string2;
        }
        eventMapBuilderNewBuilder.appendParam("is_micro_game", str4);
        if (((Boolean) cl1().LJJIIJ.getValue()).booleanValue()) {
            str3 = ProfileManager.VERSION;
        } else {
            str3 = "2";
        }
        eventMapBuilderNewBuilder.appendParam("is_other_account_auth", str3);
        Bundle bundleLJFF2 = cl1().LJFF();
        if (bundleLJFF2 != null && (string = bundleLJFF2.getString("mob_extra_params")) != null && string.length() > 0) {
            try {
                JSONObject jSONObject = new JSONObject(string);
                Iterator<String> itKeys = jSONObject.keys();
                Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    eventMapBuilderNewBuilder.appendParam(next, jSONObject.optString(next));
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.o.vie1.bas59", "maut1pre1tri", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("aweme_auth_pre_trigger", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.openplatform.viewmodel.BaseAuthViewModel", "com.ss.android.ugc.aweme.openplatform.viewmodel.BaseAuthViewModel", "mobAuthPreTrigger", "()V", "0");
    }

    public final void il1() {
        String str;
        String str2;
        String str3;
        String string;
        String string2;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("launch_method", (String) cl1().LJIIIIZZ.getValue());
        eventMapBuilderNewBuilder.appendParam("params_for_special", "uc_login");
        eventMapBuilderNewBuilder.appendParam("enter_method", cl1().LJ());
        eventMapBuilderNewBuilder.appendParam("auth_source", cl1().LIZIZ());
        eventMapBuilderNewBuilder.appendParam("client_key", cl1().LIZJ());
        eventMapBuilderNewBuilder.appendParam("sdk_version", cl1().LJII());
        long jCurrentTimeMillis = 0;
        if (cl1().LJIILIIL() != 0) {
            jCurrentTimeMillis = System.currentTimeMillis() - cl1().LJIILIIL();
        }
        eventMapBuilderNewBuilder.appendParam("open_sdk_launch_duration", jCurrentTimeMillis);
        String str4 = "0";
        if (!C0LHO.LIZ()) {
            str = "0";
        } else {
            str = ProfileManager.VERSION;
        }
        eventMapBuilderNewBuilder.appendParam("is_cold_start", str);
        if (this.c == 1) {
            str2 = "half";
        } else {
            str2 = "full";
        }
        eventMapBuilderNewBuilder.appendParam("panel_type", str2);
        Bundle bundleLJFF = cl1().LJFF();
        if (bundleLJFF != null && (string2 = bundleLJFF.getString("is_micro_game", "0")) != null) {
            str4 = string2;
        }
        eventMapBuilderNewBuilder.appendParam("is_micro_game", str4);
        if (((Boolean) cl1().LJJIIJ.getValue()).booleanValue()) {
            str3 = ProfileManager.VERSION;
        } else {
            str3 = "2";
        }
        eventMapBuilderNewBuilder.appendParam("is_other_account_auth", str3);
        eventMapBuilderNewBuilder.appendParam("auth_method", "start_douyin");
        eventMapBuilderNewBuilder.appendParam("is_bdp_union_op_auth", fl1() ? 1 : 0);
        Bundle bundleLJFF2 = cl1().LJFF();
        if (bundleLJFF2 != null && (string = bundleLJFF2.getString("mob_extra_params")) != null && string.length() > 0) {
            try {
                JSONObject jSONObject = new JSONObject(string);
                Iterator<String> itKeys = jSONObject.keys();
                Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    eventMapBuilderNewBuilder.appendParam(next, jSONObject.optString(next));
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.o.vie1.bas59", "maut1tri", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("aweme_auth_trigger", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.openplatform.viewmodel.BaseAuthViewModel", "com.ss.android.ugc.aweme.openplatform.viewmodel.BaseAuthViewModel", "mobAuthTrigger", "()V", "0");
    }

    public final void jl1(int i) {
        EventJsonBuilder eventJsonBuilderNewBuilder = EventJsonBuilder.newBuilder();
        eventJsonBuilderNewBuilder.addValuePair("client_key", cl1().LIZJ());
        eventJsonBuilderNewBuilder.addValuePair("error_code", Integer.valueOf(i));
        eventJsonBuilderNewBuilder.addValuePair("page_type", Integer.valueOf(getPageType()));
        eventJsonBuilderNewBuilder.addValuePair("login_state", ProfileManager.VERSION);
        eventJsonBuilderNewBuilder.addValuePair("auth_jsb_type", this.b.name());
        eventJsonBuilderNewBuilder.addValuePair("enter_method", cl1().LJ());
        TerminalMonitor.monitorStatusRate("open_info_certification_success_new", 0, eventJsonBuilderNewBuilder.build());
    }

    public final void ll1(SendAuth$Response sendAuth$Response) throws JSONException {
        int i;
        Integer numValueOf;
        String str;
        AuthMetric authMetricAl1 = al1();
        authMetricAl1.getClass();
        authMetricAl1.LJFF = System.currentTimeMillis();
        long j = authMetricAl1.LJ;
        long j2 = authMetricAl1.LIZLLL;
        if (j > j2) {
            authMetricAl1.LJI = j - j2;
        }
        if (sendAuth$Response != null) {
            MetricManager metricManagerLIZIZ = authMetricAl1.LIZIZ();
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("error_code", sendAuth$Response.errorCode);
            jSONObject.put("error_msg", sendAuth$Response.errorMsg);
            jSONObject.put("status", sendAuth$Response.isSuccess() ? 1 : 0);
            metricManagerLIZIZ.LJIILL(jSONObject);
        }
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("auth_from", authMetricAl1.LIZ.cl1().LJIIIIZZ.getValue());
        if (sendAuth$Response != null && !sendAuth$Response.isSuccess()) {
            i = 1;
        } else {
            i = 0;
        }
        jSONObject2.put("auth_result", 1 ^ i);
        MetricManager metricManagerLIZIZ2 = authMetricAl1.LIZIZ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("errCode=");
        C0LI7 c0li7 = null;
        if (sendAuth$Response != null) {
            numValueOf = Integer.valueOf(sendAuth$Response.errorCode);
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        sb.append(" errMsg=");
        if (sendAuth$Response != null) {
            str = sendAuth$Response.errorMsg;
        } else {
            str = null;
        }
        sb.append(str);
        metricManagerLIZIZ2.LIZLLL(StringBuilderCache.release(sb), jSONObject2);
        if (sendAuth$Response != null) {
            ArrayList<C0LI8> arrayList = C0LI6.LIZ;
            AuthorizationRequest authorizationRequestLJIIJ = cl1().LJIIJ();
            if (authorizationRequestLJIIJ != null) {
                c0li7 = authorizationRequestLJIIJ.LJ;
            }
            C0LI6.LIZ(c0li7, sendAuth$Response.errorCode, sendAuth$Response.errorMsg);
        }
    }

    public BaseAuthViewModel(FragmentActivity activity, Bundle intentExtras, AuthJsbType authJsbType, int i) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(intentExtras, "intentExtras");
        Intrinsics.checkNotNullParameter(authJsbType, "authJsbType");
        this.a = intentExtras;
        this.b = authJsbType;
        this.c = i;
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        this.d = string;
        this.e = new WeakReference<>(activity);
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.f = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS881S0100000_50(this, 242));
        this.g = new C2334741GKn();
        this.h = new LinkedHashSet();
        this.i = new MutableLiveData<>();
        this.j = new MutableLiveData<>();
        this.k = new MutableLiveData<>();
        this.l = new MutableLiveData<>();
        this.f11480m = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) AFLambdaS348S0000000_50.get$arr$(406));
        this.n = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) AFLambdaS342S0000000_44.get$arr$(767));
        this.o = LazyKt__LazyJVMKt.lazy(new ALambdaS881S0100000_50(this, 243));
        this.p = LazyKt__LazyJVMKt.lazy(new ALambdaS881S0100000_50(this, 241));
        this.q = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS857S0100000_26(this, 437));
        this.r = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS575S0200000_50(activity, this, 43));
        this.s = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) AFLambdaS337S0000000_39.get$arr$(669));
        this.f11481t = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(783));
        this.u = LazyKt__LazyJVMKt.lazy(new ALambdaS872S0100000_41(this, 199));
    }
}
