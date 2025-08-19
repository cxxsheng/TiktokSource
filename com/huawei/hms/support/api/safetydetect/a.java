package com.huawei.hms.support.api.safetydetect;

import android.app.Activity;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.huawei.hmf.tasks.Task;
import com.huawei.hmf.tasks.TaskCompletionSource;
import com.huawei.hms.api.Api;
import com.huawei.hms.common.ApiException;
import com.huawei.hms.common.HuaweiApi;
import com.huawei.hms.common.internal.AbstractClientBuilder;
import com.huawei.hms.support.api.client.Status;
import com.huawei.hms.support.api.entity.safetydetect.MaliciousAppsListResp;
import com.huawei.hms.support.api.entity.safetydetect.RiskTokenResponse;
import com.huawei.hms.support.api.entity.safetydetect.SysIntegrityRequest;
import com.huawei.hms.support.api.entity.safetydetect.SysIntegrityResp;
import com.huawei.hms.support.api.entity.safetydetect.UrlCheckResponse;
import com.huawei.hms.support.api.entity.safetydetect.UserDetectResponse;
import com.huawei.hms.support.api.entity.safetydetect.VerifyAppsCheckEnabledResp;
import com.huawei.hms.support.api.entity.safetydetect.WifiDetectResponse;
import com.huawei.hms.support.api.safetydetect.p017default.a0;
import com.huawei.hms.support.api.safetydetect.p017default.b;
import com.huawei.hms.support.api.safetydetect.p017default.b0;
import com.huawei.hms.support.api.safetydetect.p017default.c;
import com.huawei.hms.support.api.safetydetect.p017default.c0;
import com.huawei.hms.support.api.safetydetect.p017default.d0;
import com.huawei.hms.support.api.safetydetect.p017default.e0;
import com.huawei.hms.support.api.safetydetect.p017default.f;
import com.huawei.hms.support.api.safetydetect.p017default.f0;
import com.huawei.hms.support.api.safetydetect.p017default.g;
import com.huawei.hms.support.api.safetydetect.p017default.h;
import com.huawei.hms.support.api.safetydetect.p017default.i;
import com.huawei.hms.support.api.safetydetect.p017default.j;
import com.huawei.hms.support.api.safetydetect.p017default.k;
import com.huawei.hms.support.api.safetydetect.p017default.l;
import com.huawei.hms.support.api.safetydetect.p017default.n;
import com.huawei.hms.support.api.safetydetect.p017default.p;
import com.huawei.hms.support.api.safetydetect.p017default.q;
import com.huawei.hms.support.api.safetydetect.p017default.r;
import com.huawei.hms.support.api.safetydetect.p017default.u;
import com.huawei.hms.support.api.safetydetect.p017default.v;
import com.huawei.hms.support.api.safetydetect.p017default.w;
import com.huawei.hms.support.api.safetydetect.p017default.x;
import com.huawei.hms.support.api.safetydetect.p017default.y;
import com.huawei.hms.support.log.common.Base64;
import com.huawei.hms.utils.Checker;
import com.huawei.hms.utils.SHA256;
import java.io.FileInputStream;
import java.io.IOException;
import java.security.DigestInputStream;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import org.json.JSONException;

/* loaded from: classes3.dex */
public class a extends HuaweiApi<u> implements SafetyDetectClient {
    public static final String b = "a";
    public static final r c = new r();
    public static final Api<u> d = new Api<>("HuaweiSafetyDetect.API");
    public Context a;

    public a(Activity activity, u uVar) {
        super(activity, d, uVar, (AbstractClientBuilder) c, 60700304);
        this.a = activity;
    }

    public a(Context context, u uVar) {
        super(context, d, uVar, c, 60700304);
        this.a = context;
    }

    private x a(byte[] bArr, String str, String str2, Context context) {
        x xVar = new x();
        String str3 = context.getApplicationInfo().sourceDir;
        xVar.d(Base64.encode(bArr));
        xVar.c(str);
        xVar.e(m711x5f51f0b4(context.getApplicationInfo()));
        xVar.a(str2);
        xVar.b(a(str3));
        try {
            PackageInfo packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo(context.getPackageManager(), context.getPackageName(), 64);
            String[] strArr = new String[packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo.signatures.length];
            int i = 0;
            while (true) {
                Signature[] signatureArr = packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo.signatures;
                if (i >= signatureArr.length) {
                    xVar.a(strArr);
                    return xVar;
                }
                strArr[i] = Base64.encode(SHA256.digest(signatureArr[i].toByteArray()));
                i++;
            }
        } catch (PackageManager.NameNotFoundException unused) {
            xVar.a((String[]) null);
            return xVar;
        }
    }

    public static String a(String str) throws NoSuchAlgorithmException, IOException {
        try {
            DigestInputStream digestInputStream = new DigestInputStream(new FileInputStream(str), MessageDigest.getInstance("SHA-256"));
            try {
                while (digestInputStream.read(new byte[131072]) > 0) {
                }
                String strEncode = Base64.encode(digestInputStream.getMessageDigest().digest());
                digestInputStream.close();
                return strEncode;
            } finally {
            }
        } catch (IOException | NoSuchAlgorithmException unused) {
            return "";
        }
    }

    private void a(byte[] bArr) throws ApiException {
        if (bArr == null || bArr.length < 16 || bArr.length > 66) {
            throw new ApiException(new Status(19151, SafetyDetectStatusCodes.getStatusCodeString(19151)));
        }
    }

    /* renamed from: com_huawei_hms_support_api_safetydetect_a_-1845333247_android_content_pm_ApplicationInfo_packageName, reason: not valid java name */
    public static String m711x5f51f0b4(ApplicationInfo applicationInfo) {
        if (HeliosOptimize.shouldSkip(101319, applicationInfo)) {
            return applicationInfo.packageName;
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(101319, applicationInfo, objArr)) {
            return applicationInfo.packageName;
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "Ljava/lang/String;");
        extraInfo.setHashTokenValue(-1845333247);
        extraInfo.psm = 1;
        Result resultPreInvoke = heliosApiHook.preInvoke(101319, "android/content/pm/ApplicationInfo", "packageName", applicationInfo, objArr, "java.lang.String", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(101319, "android/content/pm/ApplicationInfo", "packageName", applicationInfo, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
            return (String) resultPreInvoke.getReturnValue();
        }
        String str = applicationInfo.packageName;
        heliosApiHook.postInvoke(101319, "android/content/pm/ApplicationInfo", "packageName", applicationInfo, objArr, str, extraInfo, true);
        return str;
    }

    @Override // com.huawei.hms.support.api.safetydetect.SafetyDetectClient
    public Task<VerifyAppsCheckEnabledResp> enableAppsCheck() {
        return doWrite(new g(getContext(), "safetydetect.enableAppsCheck", new f().a(), true));
    }

    @Override // com.huawei.hms.support.api.safetydetect.SafetyDetectClient
    public Task<MaliciousAppsListResp> getMaliciousAppsList() {
        return doWrite(new h(getContext(), "safetydetect.getHarmfulAppsList", new n().a(), true));
    }

    @Override // com.huawei.hms.support.api.safetydetect.SafetyDetectClient
    public Task<RiskTokenResponse> getRiskToken() {
        String strA = q.a(this.a);
        if (!TextUtils.isEmpty(strA)) {
            try {
                TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
                taskCompletionSource.setResult(new RiskTokenResponse(strA));
                return taskCompletionSource.getTask();
            } catch (JSONException unused) {
            }
        }
        return doWrite(new i(getContext(), "safetydetect.getRiskToken", "", true));
    }

    @Override // com.huawei.hms.support.api.safetydetect.SafetyDetectClient
    public Task<WifiDetectResponse> getWifiDetectStatus() {
        return doWrite(new j(getContext(), "safetydetect.getWifiDetectStatus", "", true));
    }

    @Override // com.huawei.hms.support.api.safetydetect.SafetyDetectClient
    public Task<Void> initAntiFraud(String str) throws JSONException {
        Checker.checkNonNull(str);
        return doWrite(new k(getContext(), "safetydetect.initAntiFraud", new c(str).a(), true));
    }

    @Override // com.huawei.hms.support.api.safetydetect.SafetyDetectClient
    public Task<Void> initUrlCheck() {
        return doWrite(new b(getContext(), "safetydetect.initUrlChecker", "", true));
    }

    @Override // com.huawei.hms.support.api.safetydetect.SafetyDetectClient
    public Task<Void> initUserDetect() {
        return doWrite(new l(getContext(), "safetydetect.initUserDetect", "", true));
    }

    @Override // com.huawei.hms.support.api.safetydetect.SafetyDetectClient
    public Task<VerifyAppsCheckEnabledResp> isVerifyAppsCheck() {
        return doWrite(new f0(getContext(), "safetydetect.isVerifyAppsCheck", new e0().a(), true));
    }

    @Override // com.huawei.hms.support.api.safetydetect.SafetyDetectClient
    public Task<Void> releaseAntiFraud() {
        return doWrite(new p(getContext(), "safetydetect.releaseAntiFraud", "", true));
    }

    @Override // com.huawei.hms.support.api.safetydetect.SafetyDetectClient
    public Task<Void> shutdownUrlCheck() {
        return doWrite(new w(getContext(), "safetydetect.shutdownUrlChecker", "", true));
    }

    @Override // com.huawei.hms.support.api.safetydetect.SafetyDetectClient
    public Task<Void> shutdownUserDetect() {
        return doWrite(new v(getContext(), "safetydetect.shutdownUserDetect", "", true));
    }

    @Override // com.huawei.hms.support.api.safetydetect.SafetyDetectClient
    public Task<SysIntegrityResp> sysIntegrity(SysIntegrityRequest sysIntegrityRequest) throws ApiException {
        ApiException e;
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        if (sysIntegrityRequest != null) {
            try {
                if (!TextUtils.isEmpty(sysIntegrityRequest.getAlg()) && !TextUtils.isEmpty(sysIntegrityRequest.getAppId()) && sysIntegrityRequest.getNonce() != null) {
                    String alg = sysIntegrityRequest.getAlg();
                    byte[] nonce = sysIntegrityRequest.getNonce();
                    String appId = sysIntegrityRequest.getAppId();
                    a(nonce);
                    if (!"RS256".equals(alg) && !"PS256".equals(alg)) {
                        throw new ApiException(new Status(19151, SafetyDetectStatusCodes.getStatusCodeString(19151)));
                    }
                    return doWrite(new y(getContext(), "safetydetect.sysIntegrity", a(nonce, appId, alg, this.a).a(), true));
                }
            } catch (ApiException e2) {
                e = e2;
                taskCompletionSource.setException(e);
                return taskCompletionSource.getTask();
            } catch (Exception unused) {
                e = new ApiException(new Status(19001, SafetyDetectStatusCodes.getStatusCodeString(19001)));
                taskCompletionSource.setException(e);
                return taskCompletionSource.getTask();
            }
        }
        throw new ApiException(new Status(19150, SafetyDetectStatusCodes.getStatusCodeString(19150)));
    }

    @Override // com.huawei.hms.support.api.safetydetect.SafetyDetectClient
    public Task<SysIntegrityResp> sysIntegrity(byte[] bArr, String str) {
        SysIntegrityRequest sysIntegrityRequest = new SysIntegrityRequest();
        sysIntegrityRequest.setAlg("RS256");
        sysIntegrityRequest.setAppId(str);
        sysIntegrityRequest.setNonce(bArr);
        return sysIntegrity(sysIntegrityRequest);
    }

    @Override // com.huawei.hms.support.api.safetydetect.SafetyDetectClient
    public Task<UrlCheckResponse> urlCheck(String str, String str2, int... iArr) throws JSONException {
        Checker.checkNonNull(str);
        Checker.checkNonNull(str2);
        return doWrite(new a0(getContext(), "safetydetect.urlCheck", new b0(str, str2, iArr).a(), true));
    }

    @Override // com.huawei.hms.support.api.safetydetect.SafetyDetectClient
    public Task<UserDetectResponse> userDetection(String str) throws JSONException {
        Checker.checkNonNull(str);
        return doWrite(new c0(getContext(), "safetydetect.userDetection", new d0(str).a(), true));
    }
}
