package com.ss.android.ugc.aweme.compliance.common.presenter;

import X.C020P;
import X.C0UX6;
import X.C0V36;
import X.C1315910kEs;
import X.C1318810kJY;
import X.C2126908Eu;
import X.InterfaceC1315830kEk;
import android.os.SystemClock;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.utils.NetworkStateManager;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.compliance.api.config.TokenEnum;
import com.ss.android.ugc.aweme.compliance.api.services.teenmode.TeenModeServiceProxy;
import com.ss.android.ugc.aweme.compliance.common.ComplianceManager;
import com.ss.android.ugc.aweme.compliance.common.api.ComplianceApi;
import com.ss.android.ugc.aweme.compliance.common.presenter.CompliancePresenter;
import com.ss.android.ugc.aweme.compliance.common.presenter.CompliancePresenter$getComplianceSetting$1$onNext$1;
import com.ss.android.ugc.aweme.compliance_protection_common_api.common.ComplianceSetting;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.teen.api.quality.TeenQualityServiceProxy;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.quota.BDNetworkTagManager;
import com.ss.android.ugc.quota.IBDNetworkTagContextProvider;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import io.reactivex.Observer;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.net.UnknownHostException;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS326S0000000_28;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;

/* loaded from: classes22.dex */
public final class CompliancePresenter {
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS326S0000000_28.get$arr$(119));
    public final String LIZIZ = "CompliancePresenter";
    public final long LIZJ = 5000;
    public final int LIZLLL = 3022045;
    public final int LJ = 1;
    public volatile int LJFF = 1;

    public final void LIZ(final C1315910kEs c1315910kEs, final IBDNetworkTagContextProvider iBDNetworkTagContextProvider, final InterfaceC1315830kEk interfaceC1315830kEk, final boolean z) {
        if (z && this.LJFF > 0) {
            this.LJFF--;
            ThreadPoolHelper.getScheduledExecutor().schedule(new Runnable() { // from class: X.0kEh
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C0V36.LIZ(this.a.LIZIZ, "complianceSettingsFailedRetry");
                    this.a.LIZIZ(c1315910kEs, iBDNetworkTagContextProvider, interfaceC1315830kEk, z, true);
                }
            }, this.LIZJ, TimeUnit.MILLISECONDS);
        }
    }

    public final void LIZIZ(final C1315910kEs token, final IBDNetworkTagContextProvider provider, final InterfaceC1315830kEk interfaceC1315830kEk, final boolean z, boolean z2) {
        int userMode;
        String string;
        Intrinsics.checkNotNullParameter(token, "token");
        Intrinsics.checkNotNullParameter(provider, "provider");
        final long jElapsedRealtime = SystemClock.elapsedRealtime();
        String str = this.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getComplianceSetting, token:");
        sb.append(token.LIZ);
        C0V36.LIZ(str, StringBuilderCache.release(sb));
        C020P.LIZ("CompliancePresenter getComplianceSetting");
        String str2 = (String) BDNetworkTagManager.getInstance().buildBDNetworkTag(provider).second;
        C2126908Eu.LIZ(token.LIZ);
        ComplianceApi complianceApi = (ComplianceApi) this.LIZ.getValue();
        Intrinsics.checkNotNull(str2);
        String strRelease = token.LIZ;
        if (StringsKt__StringsKt.isBlank(token.LIZ) && SettingsManager.getInstance().getBooleanValue("enable_generate_compliance_settings_stacktrace", true)) {
            Throwable th = new Throwable("ComplianceProtectionWithoutTokenException");
            Throwable cause = th;
            while (true) {
                if (cause instanceof UnknownHostException) {
                    string = "ALOG:UnknownHostException";
                    break;
                }
                cause = cause.getCause();
                if (cause == null) {
                    StringWriter stringWriter = new StringWriter();
                    PrintWriter printWriter = new PrintWriter(stringWriter);
                    try {
                        th.printStackTrace(printWriter);
                    } catch (Throwable th2) {
                        CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.com6.com.ut.StackTraceUtils", "gsta4tra1str", "java/lang/Throwable", ProfileManager.VERSION);
                    }
                    printWriter.flush();
                    string = stringWriter.toString();
                    break;
                }
            }
            token.LIZJ.put("stack_trace", string);
        }
        if ((!StringsKt__StringsKt.isBlank(strRelease)) && (!token.LIZIZ.isEmpty())) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(strRelease);
            sb2.append(" extra=");
            sb2.append(GsonUtil.toJson(token.LIZIZ));
            strRelease = StringBuilderCache.release(sb2);
        }
        if (!token.LIZJ.isEmpty()) {
            String strValueOf = String.valueOf(System.currentTimeMillis());
            C0UX6.LIZ.put(strValueOf, GsonUtil.toJson(token.LIZJ));
            Intrinsics.checkNotNullParameter(strValueOf, "<set-?>");
            token.LIZLLL = strValueOf;
        }
        String str3 = token.LIZLLL;
        int teenageModeStatus = ComplianceServiceProvider.teenModeService().getTeenageModeStatus();
        User curUser = AccountProxyService.userService().getCurUser();
        if (curUser != null) {
            userMode = curUser.getUserMode();
        } else {
            userMode = 0;
        }
        complianceApi.getComplianceSetting(str2, strRelease, str3, teenageModeStatus, userMode, C1318810kJY.LIZIZ.isElderModeEnable() ? 1 : 0, z2 ? 1 : 0).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new Observer<ComplianceSetting>() { // from class: X.0kEb
            @Override // io.reactivex.Observer
            public final void onComplete() {
            }

            @Override // io.reactivex.Observer
            public final void onSubscribe(Disposable d) {
                Intrinsics.checkNotNullParameter(d, "d");
            }

            /* JADX WARN: Removed duplicated region for block: B:14:0x0094  */
            /* JADX WARN: Removed duplicated region for block: B:17:0x00b8  */
            @Override // io.reactivex.Observer
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void onError(java.lang.Throwable r13) {
                /*
                    r12 = this;
                    java.lang.String r0 = "e"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r13, r0)
                    com.ss.android.ugc.aweme.compliance.common.presenter.CompliancePresenter r0 = r12.a
                    java.lang.String r2 = r0.LIZIZ
                    java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                    java.lang.String r0 = "getComplianceSetting failed, msg:"
                    r1.append(r0)
                    java.lang.String r0 = r13.getMessage()
                    r1.append(r0)
                    java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
                    X.C0V36.LIZ(r2, r0)
                    X.0kEk r0 = r3
                    if (r0 == 0) goto L27
                    r0.onError()
                L27:
                    boolean r0 = r13 instanceof com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException
                    if (r0 == 0) goto Lb6
                    r0 = r13
                    com.ss.android.ugc.aweme.base.api.exceptions.ApiException r0 = (com.ss.android.ugc.aweme.base.api.exceptions.ApiException) r0
                    int r3 = r0.getErrorCode()
                    r0 = r13
                    com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException r0 = (com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException) r0
                    java.lang.Object r1 = r0.getRawResponse()
                    java.lang.String r0 = "null cannot be cast to non-null type com.ss.android.ugc.aweme.compliance_protection_common_api.common.ComplianceSetting"
                    kotlin.jvm.internal.Intrinsics.checkNotNull(r1, r0)
                    com.ss.android.ugc.aweme.compliance_protection_common_api.common.ComplianceSetting r1 = (com.ss.android.ugc.aweme.compliance_protection_common_api.common.ComplianceSetting) r1
                    com.ss.android.ugc.aweme.feed.model.LogPbBean r0 = r1.getLogPb()
                    if (r0 == 0) goto L4c
                    java.lang.String r7 = r0.getImprId()
                    if (r7 != 0) goto L4e
                L4c:
                    java.lang.String r7 = ""
                L4e:
                    java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                    java.lang.String r0 = "CompliancePresenter getComplianceSetting error02 message="
                    r1.append(r0)
                    java.lang.String r0 = r13.getMessage()
                    r1.append(r0)
                    java.lang.String r0 = " logId="
                    r1.append(r0)
                    r1.append(r7)
                    java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
                    X.C020P.LIZ(r0)
                    com.ss.android.ugc.aweme.compliance.common.presenter.CompliancePresenter r1 = r12.a
                    r0 = -1
                    java.lang.Integer r4 = java.lang.Integer.valueOf(r0)
                    X.0kEs r0 = r2
                    java.lang.String r5 = r0.LIZ
                    java.lang.String r6 = r13.getMessage()
                    com.ss.android.ugc.aweme.compliance.common.presenter.CompliancePresenter r0 = r12.a
                    int r0 = r0.LJFF
                    java.lang.Integer r8 = java.lang.Integer.valueOf(r0)
                    X.0kEs r9 = r2
                    long r10 = r6
                    r1.getClass()
                    com.ss.android.ugc.aweme.compliance.common.presenter.CompliancePresenter.LIZJ(r3, r4, r5, r6, r7, r8, r9, r10)
                    com.ss.android.ugc.aweme.compliance.common.presenter.CompliancePresenter r4 = r12.a
                    int r0 = r4.LIZLLL
                    if (r3 != r0) goto Lb8
                    java.lang.String r2 = r4.LIZIZ
                    java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                    java.lang.String r0 = "getComplianceSetting failed not retry, token:"
                    r1.append(r0)
                    X.0kEs r0 = r2
                    java.lang.String r0 = r0.LIZ
                    r1.append(r0)
                    java.lang.String r0 = ", statusCode:"
                    r1.append(r0)
                    r1.append(r3)
                    java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
                    X.C0V36.LIZ(r2, r0)
                    return
                Lb6:
                    r3 = 1
                    goto L4c
                Lb8:
                    X.0XfZ r2 = new X.0XfZ
                    com.ss.android.ugc.aweme.compliance.api.config.TokenEnum r0 = com.ss.android.ugc.aweme.compliance.api.config.TokenEnum.COMPLIANCE_PRESENTER_RETRY_V2
                    r2.<init>(r0)
                    java.lang.String r0 = "log_id"
                    r2.LIZIZ(r0, r7)
                    java.lang.String r1 = "error_code"
                    java.lang.String r0 = java.lang.String.valueOf(r3)
                    r2.LIZIZ(r1, r0)
                    com.ss.android.ugc.aweme.compliance.common.presenter.CompliancePresenter r0 = r12.a
                    int r0 = r0.LJFF
                    java.lang.String r1 = java.lang.String.valueOf(r0)
                    java.lang.String r0 = "retry_count"
                    r2.LIZIZ(r0, r1)
                    X.0kEs r3 = r2.LIZJ()
                    com.ss.android.ugc.quota.IBDNetworkTagContextProvider r2 = r4
                    X.0kEk r1 = r3
                    boolean r0 = r5
                    r4.LIZ(r3, r2, r1, r0)
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1315740kEb.onError(java.lang.Throwable):void");
            }

            @Override // io.reactivex.Observer
            public final void onNext(ComplianceSetting complianceSetting) {
                String imprId;
                String imprId2;
                ComplianceSetting setting = complianceSetting;
                Intrinsics.checkNotNullParameter(setting, "setting");
                String imprId3 = null;
                if (setting.status_code == 0) {
                    String str4 = this.a.LIZIZ;
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("getComplianceSetting success, token:");
                    sb3.append(token.LIZ);
                    C0V36.LIZ(str4, StringBuilderCache.release(sb3));
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("CompliancePresenter getComplianceSetting success logId=");
                    LogPbBean logPb = setting.getLogPb();
                    if (logPb != null) {
                        imprId2 = logPb.getImprId();
                    } else {
                        imprId2 = null;
                    }
                    sb4.append(imprId2);
                    C020P.LIZ(StringBuilderCache.release(sb4));
                    if (TeenModeServiceProxy.INSTANCE.isTeenModeON() && TeenQualityServiceProxy.INSTANCE.LIZJ("CompliancePresenter_getComplianceSetting")) {
                        imprId3 = null;
                        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()), null, null, new CompliancePresenter$getComplianceSetting$1$onNext$1(setting, null), 3, null);
                    } else {
                        ComplianceManager complianceManager = ComplianceManager.LIZ;
                        ComplianceManager.LJIILJJIL(setting);
                        ComplianceManager.LIZJ.getClass();
                        C819790Vz4.LIZLLL(setting);
                    }
                    InterfaceC1315830kEk interfaceC1315830kEk2 = interfaceC1315830kEk;
                    if (interfaceC1315830kEk2 != null) {
                        interfaceC1315830kEk2.LIZ(setting);
                    }
                    CompliancePresenter compliancePresenter = this.a;
                    compliancePresenter.LJFF = compliancePresenter.LJ;
                } else {
                    String str5 = this.a.LIZIZ;
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append("getComplianceSetting failed, token:");
                    sb5.append(token.LIZ);
                    sb5.append(", statusCode:");
                    sb5.append(setting.status_code);
                    C0V36.LIZ(str5, StringBuilderCache.release(sb5));
                    InterfaceC1315830kEk interfaceC1315830kEk3 = interfaceC1315830kEk;
                    if (interfaceC1315830kEk3 != null) {
                        interfaceC1315830kEk3.onError();
                    }
                    LogPbBean logPb2 = setting.getLogPb();
                    if (logPb2 == null || (imprId = logPb2.getImprId()) == null) {
                        imprId = "";
                    }
                    StringBuilder sb6 = StringBuilderCache.get();
                    sb6.append("CompliancePresenter getComplianceSetting error01 logId=");
                    sb6.append(imprId);
                    C020P.LIZ(StringBuilderCache.release(sb6));
                    CompliancePresenter compliancePresenter2 = this.a;
                    C858660XfZ c858660XfZ = new C858660XfZ(TokenEnum.COMPLIANCE_PRESENTER_RETRY_V1);
                    c858660XfZ.LIZIZ("log_id", imprId);
                    c858660XfZ.LIZIZ("error_code", String.valueOf(setting.status_code));
                    c858660XfZ.LIZIZ("retry_count", String.valueOf(this.a.LJFF));
                    compliancePresenter2.LIZ(c858660XfZ.LIZJ(), provider, interfaceC1315830kEk, z);
                }
                CompliancePresenter compliancePresenter3 = this.a;
                int i = setting.status_code;
                Integer businessErrorCode = setting.getBusinessErrorCode();
                String str6 = token.LIZ;
                String str7 = setting.message;
                LogPbBean logPb3 = setting.getLogPb();
                if (logPb3 != null) {
                    imprId3 = logPb3.getImprId();
                }
                Integer numValueOf = Integer.valueOf(this.a.LJFF);
                C1315910kEs c1315910kEs = token;
                long j = jElapsedRealtime;
                compliancePresenter3.getClass();
                CompliancePresenter.LIZJ(i, businessErrorCode, str6, str7, imprId3, numValueOf, c1315910kEs, j);
            }
        });
    }

    public static void LIZJ(int i, Integer num, String str, String str2, String str3, Integer num2, C1315910kEs c1315910kEs, long j) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("model", c1315910kEs.LIZ);
        eventMapBuilderNewBuilder.appendParam("business_error_code", num);
        eventMapBuilderNewBuilder.appendParam("is_first_launch", num2);
        eventMapBuilderNewBuilder.appendParam("enter_from", str);
        eventMapBuilderNewBuilder.appendParam("error_code", i);
        eventMapBuilderNewBuilder.appendParam(PushMessageHelper.ERROR_MESSAGE, str2);
        eventMapBuilderNewBuilder.appendParam("is_teen_mode", Boolean.valueOf(TeenModeServiceProxy.INSTANCE.isTeenModeON()));
        eventMapBuilderNewBuilder.appendParam("connect_type", NetworkStateManager.getInstance().getNetworkType().toString());
        eventMapBuilderNewBuilder.appendParam("is_background", 1);
        eventMapBuilderNewBuilder.appendParam("log_id", str3);
        eventMapBuilderNewBuilder.appendParam("duration", SystemClock.elapsedRealtime() - j);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("compliance_api_result", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.compliance.common.presenter.CompliancePresenter", "com.ss.android.ugc.aweme.compliance.common.presenter.CompliancePresenter", "monitorCmplSettings", "(ILjava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Lcom/ss/android/ugc/aweme/compliance/api/config/ComplianceProtectionToken;J)V", "0");
    }
}
