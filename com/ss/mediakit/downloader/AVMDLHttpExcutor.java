package com.ss.mediakit.downloader;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.mediakit.downloader.AVMDLHttpExcutor;
import com.ss.mediakit.medialoader.AVMDLDataLoader;
import com.ss.mediakit.medialoader.AVMDLDataLoaderConfigure;
import com.ss.mediakit.medialoader.AVMDLLog;
import com.xiaomi.mipush.sdk.Constants;
import java.util.Collections;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import okhttp3.Call;
import okhttp3.Headers;
import okhttp3.OkHttpClient;
import okhttp3.Protocol;
import okhttp3.Request;
import okhttp3.Response;

/* loaded from: classes43.dex */
public class AVMDLHttpExcutor {
    public static OkHttpClient okHttpClient;

    public static synchronized OkHttpClient getOkHttpClient() {
        long j;
        long j2;
        if (okHttpClient == null) {
            AVMDLDataLoaderConfigure config = AVMDLDataLoader.getInstance().getConfig();
            long j3 = ImSdkSlowDbOpCostLimitSettings.DEFAULT;
            if (config != null) {
                int i = config.mOpenTimeOut;
                if (i > 0) {
                    j2 = i * 1000;
                } else {
                    j2 = ImSdkSlowDbOpCostLimitSettings.DEFAULT;
                }
                int i2 = config.mRWTimeOut;
                if (i2 > 0) {
                    j3 = i2 * 1000;
                }
                j = j3;
                j3 = j2;
            } else {
                j = ImSdkSlowDbOpCostLimitSettings.DEFAULT;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("connect timeout:");
            sb.append(j3);
            sb.append(" rwtimeout:");
            sb.append(j);
            AVMDLLog.d("AVMDLHttpExcutor", StringBuilderCache.release(sb));
            OkHttpClient.Builder builder = new OkHttpClient.Builder();
            builder.protocols(Collections.singletonList(Protocol.HTTP_1_1));
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            builder.connectTimeout(j3, timeUnit);
            builder.readTimeout(j, timeUnit);
            builder.writeTimeout(j, timeUnit);
            okHttpClient = GlobalProxyLancet.com_bytedance_oscar_channel_OscarOkhttpLancet_build(builder);
        }
        return okHttpClient;
    }

    public static synchronized void setOkHttpClient(OkHttpClient okHttpClient2) {
        if (okHttpClient == null) {
            okHttpClient = okHttpClient2;
            AVMDLLog.d("AVMDLHttpExcutor", "cur client null allow set");
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("set custom client:");
        sb.append(okHttpClient2);
        AVMDLLog.d("AVMDLHttpExcutor", StringBuilderCache.release(sb));
    }

    public static Headers toOkHttpHeaders(AVMDLRequest aVMDLRequest) {
        Headers.Builder builder = new Headers.Builder();
        HashMap<String, String> map = aVMDLRequest.headers;
        if (map != null) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("custom header key:");
                sb.append(entry.getKey());
                sb.append("  value:");
                sb.append(entry.getValue());
                AVMDLLog.d("AVMDLHttpExcutor", StringBuilderCache.release(sb));
                builder.add(entry.getKey(), entry.getValue());
            }
        }
        String strBuildRangeHeader = buildRangeHeader(aVMDLRequest.reqOff, aVMDLRequest.size);
        if (!TextUtils.isEmpty(strBuildRangeHeader)) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("range str: ");
            sb2.append(strBuildRangeHeader);
            AVMDLLog.d("AVMDLHttpExcutor", StringBuilderCache.release(sb2));
            builder.add("Range", strBuildRangeHeader);
        }
        builder.add("Accept-Encoding", "identity");
        return builder.build();
    }

    public static String buildRangeHeader(long j, long j2) {
        String strFormRangeStrBySize = formRangeStrBySize(j, j2);
        if (TextUtils.isEmpty(strFormRangeStrBySize)) {
            return "";
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("bytes=");
        sb.append(strFormRangeStrBySize);
        return StringBuilderCache.release(sb);
    }

    public static String formRangeStrBySize(long j, long j2) {
        long j3;
        if (j2 > 0) {
            j3 = (j2 + j) - 1;
        } else {
            j3 = -1;
        }
        return formRangeStrByPos(j, j3);
    }

    public static AVMDLResponse excute(final AVMDLRequest aVMDLRequest, final int i) throws Exception {
        Request.Builder builder = new Request.Builder();
        builder.url(aVMDLRequest.urls[i]);
        builder.method("GET", null);
        builder.headers(toOkHttpHeaders(aVMDLRequest));
        Call callNewCall = getOkHttpClient().newCall(builder.build());
        try {
            final long jCurrentTimeMillis = System.currentTimeMillis();
            Response responseExecute = callNewCall.execute();
            final long jCurrentTimeMillis2 = System.currentTimeMillis();
            aVMDLRequest.mCurlUrlIndex = i;
            AVMDLLog.d("AVMDLHttpExcutor", new AVMDLLog.LogMessageSupplier() { // from class: X.1C6z
                @Override // com.ss.mediakit.medialoader.AVMDLLog.LogMessageSupplier
                public final String get() {
                    return AVMDLHttpExcutor.lambda$excute$0(jCurrentTimeMillis2, jCurrentTimeMillis, aVMDLRequest, i);
                }
            });
            return new AVMDLResponse(aVMDLRequest, responseExecute, callNewCall);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.mediakit.dow.AVMDLHttpExcutor", "exc2", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("request exception is ");
            sb.append(e.getLocalizedMessage());
            AVMDLLog.e("AVMDLHttpExcutor", StringBuilderCache.release(sb));
            throw e;
        }
    }

    public static String formRangeStrByPos(long j, long j2) {
        if (j >= 0) {
            if (j2 > 0) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(j);
                sb.append(Constants.ACCEPT_TIME_SEPARATOR_SERVER);
                sb.append(j2);
                return StringBuilderCache.release(sb);
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(j);
            sb2.append(Constants.ACCEPT_TIME_SEPARATOR_SERVER);
            return StringBuilderCache.release(sb2);
        }
        if (j2 > 0) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(Constants.ACCEPT_TIME_SEPARATOR_SERVER);
            sb3.append(j2);
            return StringBuilderCache.release(sb3);
        }
        return "";
    }

    public static /* synthetic */ String lambda$excute$0(long j, long j2, AVMDLRequest aVMDLRequest, int i) {
        return String.format(Locale.US, "http open cost time:%d url:%s", Long.valueOf(j - j2), aVMDLRequest.urls[i]);
    }
}
