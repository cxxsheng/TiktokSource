package com.sina.weibo.sdk.statistic;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.sina.weibo.sdk.net.NetStateManager;
import com.sina.weibo.sdk.utils.LogUtil;
import com.sina.weibo.sdk.utils.MD5;
import com.sina.weibo.sdk.utils.Utility;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.ProtocolException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.zip.GZIPOutputStream;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class LogReport {
    public static String UPLOADTIME = "uploadtime";
    public static String mAid = null;
    public static String mAppkey = null;
    public static String mBaseUrl = "https://api.weibo.com/2/proxy/sdk/statistic.json";
    public static String mChannel;
    public static String mKeyHash;
    public static LogReport mLogReport;
    public static String mPackageName;
    public static JSONObject mParams;
    public static String mVersionName;

    public static String getPackageName() {
        return mPackageName;
    }

    public static JSONObject initCommonParams() throws JSONException {
        if (mParams == null) {
            mParams = new JSONObject();
        }
        try {
            mParams.put("appkey", mAppkey);
            mParams.put("platform", "Android");
            mParams.put("packagename", mPackageName);
            mParams.put("key_hash", mKeyHash);
            mParams.put("version", mVersionName);
            mParams.put("channel", mChannel);
        } catch (JSONException e) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        return mParams;
    }

    public static void setPackageName(String str) {
        mPackageName = str;
    }

    public static long getTime(Context context) {
        return KevaSpAopHook.getSharedPreferences(context, UPLOADTIME, 0).getLong("lasttime", 0L);
    }

    public LogReport(Context context) throws JSONException {
        try {
            if (mPackageName == null) {
                mPackageName = context.getPackageName();
            }
            mAppkey = StatisticConfig.getAppkey(context);
            checkAid(context);
            mKeyHash = Utility.getSign(context, mPackageName);
            mVersionName = LogBuilder.getVersion(context);
            mChannel = StatisticConfig.getChannel(context);
        } catch (Exception e) {
            LogUtil.e("WBAgent", e.toString());
        }
        initCommonParams();
    }

    public static boolean checkAid(Context context) throws JSONException {
        if (TextUtils.isEmpty(mAid)) {
            mAid = Utility.getAid(context, mAppkey);
        }
        if (mParams == null) {
            mParams = new JSONObject();
        }
        try {
            mParams.put("aid", mAid);
        } catch (JSONException e) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        if (TextUtils.isEmpty(mAid)) {
            return false;
        }
        return true;
    }

    public static byte[] gzipLogs(String str) throws IOException {
        if (str != null && str.length() != 0) {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                byte[] bytes = str.getBytes("utf-8");
                GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(byteArrayOutputStream);
                gZIPOutputStream.write(bytes);
                gZIPOutputStream.close();
            } catch (IOException e) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
            return byteArrayOutputStream.toByteArray();
        }
        return null;
    }

    public static void setPost(HttpURLConnection httpURLConnection) throws ProtocolException {
        try {
            httpURLConnection.setDoOutput(true);
            httpURLConnection.setDoInput(true);
            httpURLConnection.setUseCaches(false);
            httpURLConnection.setRequestMethod("POST");
            GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_setRequestProperty(httpURLConnection, "Content-Type", "application/x-www-form-urlencoded");
            GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_setRequestProperty(httpURLConnection, "Connection", "Keep-Alive");
            GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_setRequestProperty(httpURLConnection, "Charset", "UTF-8");
        } catch (Exception unused) {
        }
    }

    public static void updateTime(Context context, Long l) {
        SharedPreferences.Editor editorEdit = KevaSpAopHook.getSharedPreferences(context, UPLOADTIME, 0).edit();
        editorEdit.putLong("lasttime", l.longValue());
        editorEdit.commit();
    }

    public static synchronized void uploadAppLogs(Context context, String str) {
        if (mLogReport == null) {
            mLogReport = new LogReport(context);
        }
        if (!NetStateManager.isNetworkConnected(context)) {
            LogUtil.i("WBAgent", "network is not connected");
            LogFileUtil.writeToFile(LogFileUtil.getAppLogPath("app_logs"), str, true);
            return;
        }
        List<JSONArray> validUploadLogs = LogBuilder.getValidUploadLogs(str);
        if (validUploadLogs == null) {
            LogUtil.i("WBAgent", "applogs is null");
            return;
        }
        ArrayList arrayList = new ArrayList();
        boolean zCheckAid = checkAid(context);
        for (JSONArray jSONArray : validUploadLogs) {
            if (zCheckAid && requestHttpExecute(mBaseUrl, "POST", mParams, jSONArray, context)) {
                updateTime(context, Long.valueOf(System.currentTimeMillis()));
            } else {
                arrayList.add(jSONArray);
                LogUtil.e("WBAgent", "upload applogs error");
            }
        }
        LogFileUtil.delete(LogFileUtil.getAppLogPath("app_logs"));
        if (arrayList.size() > 0) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                LogFileUtil.writeToFile(LogFileUtil.getAppLogPath("app_logs"), ((JSONArray) it.next()).toString(), true);
                LogUtil.d("WBAgent", "save failed_log");
            }
        }
    }

    public static String getSign(String str, String str2, long j) {
        StringBuilder sb = new StringBuilder();
        if (!TextUtils.isEmpty(str)) {
            sb.append(str);
        }
        sb.append(str2);
        sb.append("dqwef1864il4c9m6");
        sb.append(j);
        String strSubstring = MD5.hexdigest(sb.toString()).substring(r1.length() - 6);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(strSubstring);
        sb2.append(strSubstring.substring(0, 4));
        String strHexdigest = MD5.hexdigest(StringBuilderCache.release(sb2));
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append(strSubstring);
        sb3.append(strHexdigest.substring(strHexdigest.length() - 1));
        return StringBuilderCache.release(sb3);
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x010e A[Catch: IOException -> 0x0111, PHI: r8
      0x010e: PHI (r8v3 java.io.ByteArrayOutputStream) = (r8v2 java.io.ByteArrayOutputStream), (r8v4 java.io.ByteArrayOutputStream) binds: [B:35:0x00ff, B:42:0x010c] A[DONT_GENERATE, DONT_INLINE], TRY_ENTER, TRY_LEAVE, TryCatch #6 {IOException -> 0x0111, blocks: (B:24:0x00ec, B:43:0x010e), top: B:50:0x0018 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean requestHttpExecute(java.lang.String r10, java.lang.String r11, org.json.JSONObject r12, org.json.JSONArray r13, android.content.Context r14) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 274
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.sina.weibo.sdk.statistic.LogReport.requestHttpExecute(java.lang.String, java.lang.String, org.json.JSONObject, org.json.JSONArray, android.content.Context):boolean");
    }
}
