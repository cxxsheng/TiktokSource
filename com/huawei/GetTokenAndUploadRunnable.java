package com.huawei;

import X.C0HD8;
import X.C0HTK;
import X.C0HZ3;
import X.C0HZA;
import X.C447270HZa;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.push.settings.PushOnlineSettings;
import com.huawei.hms.aaid.HmsInstanceId;
import com.huawei.hms.common.ApiException;
import com.huawei.hms.utils.Util;
import com.hw.HWPushAdapter;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.Constants;
import java.util.regex.Matcher;

/* loaded from: classes3.dex */
public final class GetTokenAndUploadRunnable implements Runnable {
    public CallbackRunnable _d_p;
    public final Context mContext;
    public final int mPushType;
    public String mToken;

    private int getAppIdFromManifest() {
        int i;
        try {
        } catch (Throwable th) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
        if (!((PushOnlineSettings) C0HTK.LIZ(this.mContext, PushOnlineSettings.class)).LJJLIIIIJ()) {
            C0HZA.LJIIIZ("HWPush", "useHwManifestAppId is false, not read hw appid from manifest");
            return -1;
        }
        Bundle bundle = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getApplicationInfo(this.mContext.getPackageManager(), this.mContext.getPackageName(), 128).metaData;
        int i2 = bundle.getInt("APPKEY");
        Matcher matcher = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("=([0-9]+)").matcher(bundle.getString(Constants.HUAWEI_HMS_CLIENT_APPID));
        if (!matcher.find() || (i = Integer.parseInt(matcher.group(1))) != i2) {
            return -1;
        }
        return i;
    }

    private String tryGetTokenOrMonitor() {
        String appId;
        int iIsHuaweiMobileServicesAvailable = HMSUtils.isHuaweiMobileServicesAvailable(this.mContext);
        if (iIsHuaweiMobileServicesAvailable != 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("hms not available:");
            sb.append(iIsHuaweiMobileServicesAvailable);
            C0HZA.LJIIIZ("HWPush", StringBuilderCache.release(sb));
            C0HZ3.LJIIZILJ().LJIJ(this.mPushType, 109, String.valueOf(iIsHuaweiMobileServicesAvailable), "hms not available");
            return null;
        }
        int appIdFromManifest = getAppIdFromManifest();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("AppIdFromManifest:");
        sb2.append(appIdFromManifest);
        C0HZA.LJI("HWPush", StringBuilderCache.release(sb2));
        if (appIdFromManifest > 0) {
            appId = String.valueOf(appIdFromManifest);
        } else {
            C0HZA.LJI("HWPush", "read app id by huawei utils");
            appId = Util.getAppId(this.mContext);
        }
        String token = HmsInstanceId.getInstance(this.mContext).getToken(appId, "HCM");
        if (TextUtils.isEmpty(token) && C0HD8.LIZIZ().LJI()) {
            getTokenError("");
            return null;
        }
        return token;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            String strTryGetTokenOrMonitor = this.mToken;
            if (TextUtils.isEmpty(strTryGetTokenOrMonitor)) {
                strTryGetTokenOrMonitor = tryGetTokenOrMonitor();
            }
            if (TextUtils.isEmpty(strTryGetTokenOrMonitor)) {
                C0HZA.LJ("HWPush", "get huawei token error!!");
                return;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("get token success : ");
            sb.append(strTryGetTokenOrMonitor);
            C0HZA.LJI("HWPush", StringBuilderCache.release(sb));
            doUploadToken(strTryGetTokenOrMonitor);
        } catch (ApiException e) {
            int statusCode = e.getStatusCode();
            C447270HZa c447270HZa = C0HZ3.LJIJJLI.LIZ;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("getToken error，errCode = ");
            sb2.append(statusCode);
            sb2.append(" please visit : https://developer.huawei.com/consumer/cn/doc/development/HMS-References/status");
            String strRelease = StringBuilderCache.release(sb2);
            c447270HZa.getClass();
            C0HZA.LJ("HWPush", strRelease);
            getTokenError(String.valueOf(statusCode));
        } catch (Exception e2) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
            getTokenError("");
        }
    }

    public GetTokenAndUploadRunnable(Context context) {
        this.mContext = context;
        this.mPushType = HWPushAdapter.getHwPush();
    }

    private void doUploadToken(String str) {
        C0HZ3.LJIJJ().LJ(this.mPushType, this.mContext, str);
    }

    private void getTokenError(String str) {
        C0HZ3.LJIIZILJ().LJIJ(this.mPushType, 102, str, "get token error");
    }

    public GetTokenAndUploadRunnable(Context context, String str) {
        this(context);
        this.mToken = str;
    }
}
