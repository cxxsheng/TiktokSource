package com.bytedance.frankie;

import X.C0HL5;
import X.C20036013Kx;
import X.C468030IGw;
import android.app.Application;
import android.content.pm.PackageInfo;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.hotfix.common.utils.DigestUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.xiaomi.mipush.sdk.Constants;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.TimeZone;
import okhttp3.MediaType;
import okhttp3.Request;
import okhttp3.RequestBody;
import org.json.JSONException;

/* loaded from: classes3.dex */
public abstract class FrankieConfigExternalAdapter implements IFrankieConfig {
    public abstract String getAppKey();

    public abstract String getAppSecretKey();

    public long getVersionCode() {
        try {
            Application application = getApplication();
            PackageInfo packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo(application.getPackageManager(), application.getPackageName(), 0);
            if (Build.VERSION.SDK_INT >= 28) {
                return packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo.getLongVersionCode();
            }
            return packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo.versionCode;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.fra4.FrankieConfigExternalAdapter", "gvecod", "java/lang/Throwable", ProfileManager.VERSION);
            return -1L;
        }
    }

    @Override // com.bytedance.frankie.IFrankieConfig
    public String getAppId() throws JSONException {
        Application application = getApplication();
        try {
            Bundle bundle = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getApplicationInfo(application.getPackageManager(), application.getPackageName(), 128).metaData;
            if (bundle != null) {
                String strValueOf = String.valueOf(bundle.get("MARS_APP_ID"));
                if (TextUtils.isEmpty(strValueOf)) {
                    throw new IllegalStateException(String.format("app id is empty, need to set %s in meta-data in AndroidManifest.xml", "MARS_APP_ID"));
                }
                return strValueOf;
            }
            throw new IllegalStateException(String.format("app id is empty, need to set %s in meta-data in AndroidManifest.xml", "MARS_APP_ID"));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.fra4.FrankieConfigExternalAdapter", "gappid", "java/lang/Throwable", ProfileManager.VERSION);
            C20036013Kx.LIZ("FrankieConfigExternalAdapter", "get app id failed. ", th);
            return "unknown";
        }
    }

    @Override // com.bytedance.frankie.IFrankieConfig
    public String getUpdateVersionCode() throws JSONException {
        Application application = getApplication();
        try {
            Bundle bundle = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getApplicationInfo(application.getPackageManager(), application.getPackageName(), 128).metaData;
            if (bundle != null) {
                String strValueOf = String.valueOf(bundle.get("UPDATE_VERSION_CODE"));
                if (TextUtils.isEmpty(strValueOf)) {
                    throw new IllegalStateException(String.format("update version code is empty, need to set %s in meta-data in AndroidManifest.xml", "UPDATE_VERSION_CODE"));
                }
                return strValueOf;
            }
            throw new IllegalStateException(String.format("update version code is empty, need to set %s in meta-data in AndroidManifest.xml", "UPDATE_VERSION_CODE"));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.fra4.FrankieConfigExternalAdapter", "guvecod", "java/lang/Throwable", ProfileManager.VERSION);
            C20036013Kx.LIZ("FrankieConfigExternalAdapter", "get update version code failed. ", th);
            return "unknown";
        }
    }

    private String buildUrlParameters(String str) throws JSONException {
        Uri.Builder builderBuildUpon = Uri.parse(str).buildUpon();
        builderBuildUpon.appendQueryParameter("device_id", getDeviceId()).appendQueryParameter("channel", getChannel()).appendQueryParameter("aid", getAppId()).appendQueryParameter("device_platform", "android").appendQueryParameter("os_api", String.valueOf(Build.VERSION.SDK_INT)).appendQueryParameter("version_code", String.valueOf(getVersionCode())).appendQueryParameter("update_version_code", getUpdateVersionCode());
        try {
            String strSubstring = Build.VERSION.RELEASE;
            if (strSubstring != null && strSubstring.length() > 10) {
                strSubstring = strSubstring.substring(0, 10);
            }
            builderBuildUpon.appendQueryParameter("os_version", strSubstring);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.fra4.FrankieConfigExternalAdapter", "buildUrlParameters", "java/lang/Exception", ProfileManager.VERSION);
            C20036013Kx.LIZ("FrankieConfigExternalAdapter", e.getMessage(), e);
        }
        return builderBuildUpon.build().toString();
    }

    @Override // com.bytedance.frankie.IFrankieConfig
    public final String executePatchRequest(int i, String str, byte[] bArr, String str2) throws IllegalStateException, JSONException, NoSuchAlgorithmException, InvalidKeyException {
        String strBuildUrlParameters = buildUrlParameters(str);
        MediaType mediaType = MediaType.parse(str2);
        String str3 = new String(bArr);
        Request.Builder builder = new Request.Builder();
        builder.url(strBuildUrlParameters);
        if (C468030IGw.LIZIZ == null) {
            synchronized (C468030IGw.class) {
                if (C468030IGw.LIZIZ == null) {
                    C468030IGw.LIZIZ = new C468030IGw();
                }
            }
        }
        C468030IGw c468030IGw = C468030IGw.LIZIZ;
        String appKey = getAppKey();
        String appSecretKey = getAppSecretKey();
        c468030IGw.getClass();
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyyMMdd'T'HHmmss'Z'");
        simpleDateFormat.setTimeZone(TimeZone.getTimeZone("UTC"));
        String str4 = simpleDateFormat.format(new Date());
        String strLIZ = C0HL5.LIZ(str4, appSecretKey);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("X-Mars-Date".toLowerCase());
        sb.append(";");
        String strRelease = StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("X-Mars-Date".toLowerCase());
        sb2.append(Constants.COLON_SEPARATOR);
        sb2.append(str4.replaceAll("\\s", ""));
        sb2.append("\n");
        String strRelease2 = StringBuilderCache.release(sb2);
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append(strRelease2);
        sb3.append(DigestUtils.md5Hex(str3));
        String strLIZ2 = C0HL5.LIZ(StringBuilderCache.release(sb3), strLIZ);
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("HMAC-SHA256 Credential=");
        sb4.append(appKey);
        sb4.append(",SignedHeaders=");
        sb4.append(strRelease);
        sb4.append(",Signature=");
        sb4.append(strLIZ2);
        builder.addHeader("Authorization", StringBuilderCache.release(sb4));
        builder.addHeader("X-mars-date", str4);
        builder.addHeader("Content-Type", str2);
        builder.post(RequestBody.create(mediaType, str3));
        return C468030IGw.LIZ().LIZ.newCall(builder.build()).execute().body().string();
    }
}
