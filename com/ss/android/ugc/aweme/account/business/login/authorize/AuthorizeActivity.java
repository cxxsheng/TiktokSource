package com.ss.android.ugc.aweme.account.business.login.authorize;

import X.C0IGY;
import X.C0V2A;
import X.C0V2B;
import X.C0V2E;
import X.C0VA4;
import X.C0VF9;
import X.C0VHK;
import X.C0VHQ;
import X.C0VLV;
import X.C0VO5;
import X.C0XE4;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C793650Uy0;
import X.C793990UyY;
import X.C800370VLc;
import X.C800460VLl;
import X.C802260VSj;
import X.C810030VjK;
import X.InterfaceC795310V1q;
import X.InterfaceC795370V1w;
import X.InterfaceC799330VHc;
import X.InterfaceC799370VHg;
import Y.AContinuationS668S0100000_19;
import Y.AObjectS310S0100000_19;
import Y.AObjectS499S0100000_19;
import Y.ARunnableS355S0100000_19;
import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.os.Looper;
import android.text.TextUtils;
import android.view.KeyEvent;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import bolts.Task;
import com.GlobalProxyLancet;
import com.aweme.account.thirdauthapi.bean.ThirdPartyAuthInfo;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.business.authorize.authtype.interfaces.IBindType;
import com.ss.android.ugc.aweme.account.business.authorize.authtype.interfaces.ILoginType;
import com.ss.android.ugc.aweme.account.business.authorize.authtype.interfaces.IOnlyAuth;
import com.ss.android.ugc.aweme.account.business.experiment.AccountCertIdReportSettings;
import com.ss.android.ugc.aweme.account.business.login.authorize.AuthorizeActivity;
import com.ss.android.ugc.aweme.account.business.login.authorize.platforms.ReportTokenResponseUtil;
import com.ss.android.ugc.aweme.account.log.AccountLoginAlogHelper;
import com.ss.android.ugc.aweme.app.event.EventJsonBuilder;
import com.ss.android.ugc.aweme.base.TerminalMonitor;
import com.ss.android.ugc.aweme.common.MobClickHelper;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.route_monitor.impl.route_out.control.RouteOutCertDataHelper;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes13.dex */
public class AuthorizeActivity extends C0XE4 implements C0IGY, InterfaceC795310V1q, InterfaceC799370VHg, InterfaceC799330VHc {
    public static final /* synthetic */ int q = 0;
    public DmtStatusView a;
    public InterfaceC795370V1w b;
    public String c;
    public boolean d;
    public boolean e;
    public String f;
    public String g;
    public ThirdPartyAuthInfo h;
    public boolean i;
    public C0V2B j;
    public C0VA4 k;
    public String l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f8392m = true;
    public final AObjectS310S0100000_19 n = new AObjectS310S0100000_19(this, 3);
    public final AObjectS310S0100000_19 o = new AObjectS310S0100000_19(this, 4);
    public final AObjectS499S0100000_19 p = new AObjectS499S0100000_19(this, 2);

    @Override // X.C0XE4
    public final int getLayout() {
        return R.layout.__res_0x7f0d0357;
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        C0VA4 c0va4 = this.k;
        if (c0va4 != null) {
            c0va4.onDestroy();
        }
        if (AccountCertIdReportSettings.LIZ() && !TextUtils.isEmpty(this.l)) {
            RouteOutCertDataHelper.INSTANCE.removeNotifiedRouteOutCertId(this.l);
        }
    }

    @Override // X.C0XE4, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
        C0VA4 c0va4 = this.k;
        if (c0va4 != null) {
            c0va4.onResume();
        }
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
    }

    @Override // X.C0XE4, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ac.bu.log4.aut7.aut28", "com_ss_android_ugc_aweme_account_business_login_authorize_AuthorizeActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.ac.bu.log4.aut7.aut28", "com_ss_android_ugc_aweme_account_business_login_authorize_AuthorizeActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // X.C0XE4
    public final void init() {
        super.init();
        DmtStatusView dmtStatusView = (DmtStatusView) findViewById(R.id.uje);
        this.a = dmtStatusView;
        dmtStatusView.setBuilder(DmtStatusView.Builder.createDefaultBuilder(this));
        this.a.showLoading();
        this.b = C0VF9.LJII();
        Intent intent = getIntent();
        this.c = intent.getStringExtra("platform");
        this.d = intent.getBooleanExtra("is_login", true);
        this.e = intent.getBooleanExtra("IS_AUTHORIZE_ONLY", false);
        this.f = getIntent().getStringExtra("enter_from");
        this.g = getIntent().getStringExtra("enter_method");
        this.f8392m = getIntent().getBooleanExtra("show_toast_or_dialog", true);
        C0V2A c0v2a = C0V2B.LIZ;
        Bundle extras = intent.getExtras();
        c0v2a.getClass();
        this.j = C0V2A.LIZ(extras);
        C0VA4 c0va4LIZ = C0VLV.LIZ(this, this, this.c);
        this.k = c0va4LIZ;
        if (c0va4LIZ == null || this.j == null) {
            finish();
        }
    }

    @Override // X.C0IGY
    public final void onCancel() {
        C793990UyY.LIZ = "cancel";
        C0VHQ.LIZJ(2, 0, this.k.LJ(), "", this.f, this.g);
        EventJsonBuilder eventJsonBuilderNewBuilder = EventJsonBuilder.newBuilder();
        eventJsonBuilderNewBuilder.addValuePair("platform", this.k.LJ());
        eventJsonBuilderNewBuilder.addValuePair("errorDesc", "user cancel");
        TerminalMonitor.monitorStatusRate("third_platform_login_error_rate", 3, eventJsonBuilderNewBuilder.build());
        int type = this.j.getType();
        if (type != 1) {
            if (type != 2) {
                if (type == 3) {
                    ((IOnlyAuth) this.j).onCancel(2, new Bundle(), this.c, this.o);
                }
            } else {
                ((IBindType) this.j).onCancel(2, this.c, this.p);
            }
        } else {
            ReportTokenResponseUtil.LIZ(ReportTokenResponseUtil.TokenResponseStatus.CANCEL, null, this.k.LIZ());
            AccountLoginAlogHelper.LIZJ("", "user cancel", AccountLoginAlogHelper.ALogLoginPart.GET_THIRD_PARTY_AUTH_INFO, AccountLoginAlogHelper.ALogLoginMethod.THIRD_PARTY);
            ((ILoginType) this.j).onCancel(2, this.c, null, this.p);
        }
        Y3(0, new Intent());
    }

    @Override // X.InterfaceC799330VHc
    public final void LLJILJIL(C0VO5 c0vo5) {
        if (!c0vo5.LIZ) {
            TimonTransmit.android_app_Activity_runOnUiThread(this, new ARunnableS355S0100000_19(this, 4));
        }
    }

    public final void X3(Bundle bundle) {
        if (bundle == null) {
            return;
        }
        bundle.putString("login_path", "third_party_auth");
        bundle.putString("platform", this.k.LJ());
        bundle.putString("mob_platform", C0VHK.LIZ(this.k.LJ()));
        C800370VLc.LIZ(bundle).continueWith(new AContinuationS668S0100000_19(this, 3), Task.UI_THREAD_EXECUTOR).continueWith(new AContinuationS668S0100000_19(this, 4));
    }

    public final void Z3(ThirdPartyAuthInfo thirdPartyAuthInfo) {
        int type = this.j.getType();
        if (type != 1) {
            if (type != 2) {
                if (type == 3) {
                    ((IOnlyAuth) this.j).onSuccess(2, thirdPartyAuthInfo, new Bundle(), this.c, this.n);
                    return;
                }
                return;
            }
            ((IBindType) this.j).onSuccess(2, thirdPartyAuthInfo, this.k, null, this.b, null, this);
            return;
        }
        ((ILoginType) this.j).onSuccess(2, thirdPartyAuthInfo, this.k, null, this.b, null, this);
    }

    @Override // X.C0IGY
    public final void QB(ThirdPartyAuthInfo thirdPartyAuthInfo) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("thirdAuthorzeSuccess, ThirdPartyAuthInfo: ");
        sb.append(thirdPartyAuthInfo);
        StringBuilderCache.release(sb);
        this.h = thirdPartyAuthInfo;
        EventJsonBuilder eventJsonBuilderNewBuilder = EventJsonBuilder.newBuilder();
        eventJsonBuilderNewBuilder.addValuePair("platform", this.k.LJ());
        TerminalMonitor.monitorStatusRate("third_platform_login_error_rate", 0, eventJsonBuilderNewBuilder.build());
        if (this.j.getType() == 1) {
            ReportTokenResponseUtil.LIZ(ReportTokenResponseUtil.TokenResponseStatus.SUCCESS, null, this.k.LIZ());
            AccountLoginAlogHelper.LJ(AccountLoginAlogHelper.ALogLoginPart.GET_THIRD_PARTY_AUTH_INFO, AccountLoginAlogHelper.ALogLoginMethod.THIRD_PARTY, thirdPartyAuthInfo.toString());
        }
        Z3(thirdPartyAuthInfo);
    }

    @Override // X.C0XE4, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        String str;
        String name = getClass().getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        C0VHQ.LIZIZ = System.currentTimeMillis();
        if (this.j != null && AccountCertIdReportSettings.LIZ()) {
            if (this.j.getType() == 2) {
                str = "1026219010";
            } else {
                str = "1026218754";
            }
            this.l = str;
            if (!TextUtils.isEmpty(str)) {
                RouteOutCertDataHelper.INSTANCE.notifyRouteOutCertId(this.l, (Map<String, ? extends Object>) null, (Activity) null, (Map<String, ? extends Object>) null);
            }
        }
        C0VA4 c0va4 = this.k;
        if (c0va4 != null) {
            c0va4.auth();
        }
        if (this.j.getType() == 1) {
            C793650Uy0 c793650Uy0 = new C793650Uy0();
            c793650Uy0.LJFF("enter_method", this.g);
            c793650Uy0.LJFF("enter_from", this.f);
            c793650Uy0.LJFF("platform", this.k.LIZ());
            c793650Uy0.LIZ(1, "_perf_monitor");
            TrackerAttributionWrapper.mobClickHelperOnEventV3("token_request", c793650Uy0.LIZ, "com.ss.android.ugc.aweme.account.business.login.authorize.AuthorizeActivity", "com.ss.android.ugc.aweme.account.business.login.authorize.AuthorizeActivity", "com_ss_android_ugc_aweme_account_business_login_authorize_AuthorizeActivity__onCreate$___twin___", "(Landroid/os/Bundle;)V", "0");
            AccountLoginAlogHelper.LJFF(this.f, this.g, AccountLoginAlogHelper.ALogLoginMethod.THIRD_PARTY, this.c);
        }
    }

    public final void Y3(final int i, final Intent intent) {
        if (Looper.myLooper() == GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()) {
            setResult(i, intent);
            finish();
        } else {
            TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
            QmiHandler.setName2(transmitHandler, "AuthorizeActivity_onBackPressed");
            transmitHandler.post(new Runnable() { // from class: X.0VHV
                @Override // java.lang.Runnable
                public final void run() {
                    AuthorizeActivity authorizeActivity = this.a;
                    authorizeActivity.setResult(i, intent);
                    authorizeActivity.finish();
                }
            });
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), getClass().getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }

    @Override // X.InterfaceC795310V1q
    public final void LLLLLLZ(C810030VjK c810030VjK, JSONObject jSONObject) {
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = "";
        C0VHQ.LIZIZ(0, 0, this.k.LIZJ(), "");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SSO Success, JSONObject: ");
        sb.append(jSONObject);
        StringBuilderCache.release(sb);
        C800460VLl.LJIILIIL(c810030VjK);
        Bundle extras = null;
        C802260VSj.LIZJ(this.k.LIZ(), null, true, null, "success");
        if (this.d) {
            C793990UyY.LIZ = "success";
            EventJsonBuilder eventJsonBuilderNewBuilder = EventJsonBuilder.newBuilder();
            eventJsonBuilderNewBuilder.addValuePair("platform", this.k.LJ());
            eventJsonBuilderNewBuilder.addValuePair("isSuccess", "true");
            JSONObject jSONObjectBuild = eventJsonBuilderNewBuilder.build();
            TerminalMonitor.monitorStatusRate("third_platform_login_error_rate", 0, jSONObjectBuild);
            MobClickHelper.onEvent(this, "third_platform_login_error_rate", "third_login", "0", 0L, jSONObjectBuild);
            JSONObject jSONObject2 = c810030VjK.LJIILJJIL;
            AccountLoginAlogHelper.ALogLoginPart aLogLoginPart = AccountLoginAlogHelper.ALogLoginPart.SSO_WITH_THIRD_PARTY;
            AccountLoginAlogHelper.ALogLoginMethod aLogLoginMethod = AccountLoginAlogHelper.ALogLoginMethod.THIRD_PARTY;
            if (jSONObject2 != null) {
                strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2);
            }
            AccountLoginAlogHelper.LJ(aLogLoginPart, aLogLoginMethod, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
            if (!isViewValid()) {
                setResult(0);
                finish();
                return;
            } else {
                if (getIntent() != null) {
                    extras = getIntent().getExtras();
                }
                X3(extras);
                return;
            }
        }
        C800460VLl.LIZIZ().getClass();
        Y3(-1, new Intent());
    }

    @Override // X.C0IGY
    public final void onError(int i, String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("thirdAuthorzeError, errorCode: ");
        sb.append(i);
        sb.append(", errorMsg: ");
        sb.append(str);
        StringBuilderCache.release(sb);
        C793650Uy0 c793650Uy0 = new C793650Uy0();
        c793650Uy0.LJFF("enter_method", this.g);
        c793650Uy0.LJFF("enter_from", this.f);
        c793650Uy0.LJFF("login_panel_type", "fullscreen");
        c793650Uy0.LJFF("login_method", C0VHK.LIZJ(this.c));
        c793650Uy0.LIZ(i, "error_code");
        c793650Uy0.LJFF("fail_info", str);
        c793650Uy0.LJFF("params_for_special", "uc_login");
        c793650Uy0.LJFF("platform", this.c);
        c793650Uy0.LJFF("enter_type", "click_login");
        c793650Uy0.LJFF("sub_channel", AppContextManager.INSTANCE.getSubChannel());
        C0V2E.LIZJ(1, new HashMap(c793650Uy0.LIZ));
        String str2 = String.format(Locale.CHINA, "code:%d msg:%s", Integer.valueOf(i), str);
        Intrinsics.checkNotNullParameter(str2, "<set-?>");
        C793990UyY.LIZ = str2;
        C0VHQ.LIZJ(1, i, this.k.LJ(), str, this.f, this.g);
        if (TextUtils.equals(this.c, "weixin") && i == -1) {
            EventJsonBuilder eventJsonBuilderNewBuilder = EventJsonBuilder.newBuilder();
            eventJsonBuilderNewBuilder.addValuePair("platform", this.k.LJ());
            eventJsonBuilderNewBuilder.addValuePair("errorDesc", str2);
            TerminalMonitor.monitorStatusRate("third_platform_login_error_rate", 2, eventJsonBuilderNewBuilder.build());
        } else {
            EventJsonBuilder eventJsonBuilderNewBuilder2 = EventJsonBuilder.newBuilder();
            eventJsonBuilderNewBuilder2.addValuePair("platform", this.k.LJ());
            eventJsonBuilderNewBuilder2.addValuePair("errorDesc", str2);
            TerminalMonitor.monitorStatusRate("third_platform_login_error_rate", 1, eventJsonBuilderNewBuilder2.build());
        }
        Intent intent = new Intent();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(this.k.LIZJ());
        sb2.append("授权失败,请重试");
        String strRelease = StringBuilderCache.release(sb2);
        if (this.f8392m) {
            DmtToast.makeNegativeToast(this, strRelease, 0).show();
        }
        intent.putExtra("show_tip", strRelease);
        int type = this.j.getType();
        if (type != 1) {
            if (type != 2) {
                if (type == 3) {
                    ((IOnlyAuth) this.j).onError(2, new Bundle(), this.c, this.o);
                }
            } else {
                ((IBindType) this.j).onError(2, this.c, i, this.o);
            }
        } else {
            ReportTokenResponseUtil.LIZ(ReportTokenResponseUtil.TokenResponseStatus.FAILURE, String.format(Locale.CHINA, "error Code:%d, Msg:%s", Integer.valueOf(i), str), this.k.LIZ());
            AccountLoginAlogHelper.LIZJ(String.valueOf(i), str, AccountLoginAlogHelper.ALogLoginPart.GET_THIRD_PARTY_AUTH_INFO, AccountLoginAlogHelper.ALogLoginMethod.THIRD_PARTY);
            ((ILoginType) this.j).onError(2, this.c, i, null, null, this.o);
        }
        intent.putExtra("error_code", i);
        intent.putExtra(MiPushMessage.KEY_DESC, str2);
        intent.putExtra("platform", this.k.LJ());
        Y3(0, intent);
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x0143  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x020d A[PHI: r1 r10 r11
      0x020d: PHI (r1v3 android.content.Intent) = (r1v5 android.content.Intent), (r1v5 android.content.Intent), (r1v0 android.content.Intent) binds: [B:72:0x0209, B:73:0x020b, B:71:0x0207] A[DONT_GENERATE, DONT_INLINE]
      0x020d: PHI (r10v6 java.lang.String) = (r10v7 java.lang.String), (r10v7 java.lang.String), (r10v8 java.lang.String) binds: [B:72:0x0209, B:73:0x020b, B:71:0x0207] A[DONT_GENERATE, DONT_INLINE]
      0x020d: PHI (r11v9 int) = (r11v10 int), (r11v10 int), (r11v11 int) binds: [B:72:0x0209, B:73:0x020b, B:71:0x0207] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0264  */
    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onActivityResult(int r19, int r20, android.content.Intent r21) {
        /*
            Method dump skipped, instructions count: 617
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.account.business.login.authorize.AuthorizeActivity.onActivityResult(int, int, android.content.Intent):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:120:0x03b2  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x03bb  */
    /* JADX WARN: Removed duplicated region for block: B:126:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:54:0x01ac  */
    /* JADX WARN: Type inference failed for: r3v55, types: [X.0VHX] */
    @Override // X.InterfaceC795310V1q
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void W1(int r23, java.lang.String r24, java.lang.String r25, java.lang.String r26, X.C795340V1t r27) {
        /*
            Method dump skipped, instructions count: 960
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.account.business.login.authorize.AuthorizeActivity.W1(int, java.lang.String, java.lang.String, java.lang.String, X.0V1t):void");
    }
}
