package com.ss.android.socialbase.downloader.impls;

import android.net.Uri;
import android.text.TextUtils;
import android.util.Pair;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.socialbase.downloader.constants.DownloadInnerConstants;
import com.ss.android.socialbase.downloader.downloader.DownloadComponentManager;
import com.ss.android.socialbase.downloader.logger.Logger;
import com.ss.android.socialbase.downloader.model.HttpHeader;
import com.ss.android.socialbase.downloader.network.IDefaultDownloadHttpConnection;
import com.ss.android.socialbase.downloader.network.IDownloadHttpConnection;
import com.ss.android.socialbase.downloader.network.IDownloadHttpService;
import com.ss.android.socialbase.downloader.utils.DownloadUtils;
import com.ss.android.socialbase.downloader.utils.LruCache;
import java.io.IOException;
import java.io.InputStream;
import java.net.InetAddress;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.zip.GZIPInputStream;
import okhttp3.Call;
import okhttp3.Dns;
import okhttp3.Headers;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.ResponseBody;

/* loaded from: classes35.dex */
public class DefaultDownloadHttpService implements IDownloadHttpService {
    public final LruCache<String, OkHttpClient> hostIpClientCache = new LruCache<>(4, 8);

    private OkHttpClient createSpecialHostIpClient(String str, final String str2) {
        try {
            final String host = Uri.parse(str).getHost();
            if (!TextUtils.isEmpty(host) && !TextUtils.isEmpty(str2)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(host);
                sb.append("_");
                sb.append(str2);
                String strRelease = StringBuilderCache.release(sb);
                synchronized (this.hostIpClientCache) {
                    OkHttpClient okHttpClient = this.hostIpClientCache.get(strRelease);
                    if (okHttpClient != null) {
                        return okHttpClient;
                    }
                    OkHttpClient.Builder builderCreateDownloadClientBuilder = DownloadComponentManager.createDownloadClientBuilder();
                    builderCreateDownloadClientBuilder.dns(new Dns() { // from class: com.ss.android.socialbase.downloader.impls.DefaultDownloadHttpService.2
                        @Override // okhttp3.Dns
                        public List<InetAddress> lookup(String str3) {
                            if (TextUtils.equals(host, str3)) {
                                return Collections.singletonList(InetAddress.getByName(str2));
                            }
                            return Dns.SYSTEM.lookup(str3);
                        }
                    });
                    OkHttpClient okHttpClientCom_bytedance_oscar_channel_OscarOkhttpLancet_build = GlobalProxyLancet.com_bytedance_oscar_channel_OscarOkhttpLancet_build(builderCreateDownloadClientBuilder);
                    synchronized (this.hostIpClientCache) {
                        this.hostIpClientCache.put(strRelease, okHttpClientCom_bytedance_oscar_channel_OscarOkhttpLancet_build);
                    }
                    return okHttpClientCom_bytedance_oscar_channel_OscarOkhttpLancet_build;
                }
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.soc26.dow.imp3.DefaultDownloadHttpService", "createSpecialHostIpClient", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
        return DownloadComponentManager.getDownloadClient();
    }

    @Override // com.ss.android.socialbase.downloader.network.IDownloadHttpService
    public IDownloadHttpConnection downloadWithConnection(int i, String str, List<HttpHeader> list) throws IOException {
        String value;
        OkHttpClient downloadClient;
        final InputStream gZIPInputStream;
        Headers headers;
        Request.Builder builder = new Request.Builder();
        builder.url(str);
        int i2 = -1;
        if (list != null && list.size() > 0) {
            value = null;
            for (HttpHeader httpHeader : list) {
                String name = httpHeader.getName();
                if (!DownloadInnerConstants.TTNET_BIZ_ID_HEADER_NAME.equals(name) && !DownloadInnerConstants.TTNET_BIZ_VERSION_HEADER_NAME.equals(name)) {
                    if ("extra_download_id".equalsIgnoreCase(httpHeader.getName())) {
                        try {
                            i2 = Integer.parseInt(httpHeader.getValue());
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.s.a.soc26.dow.imp3.DefaultDownloadHttpService", "dowwcon12", "java/lang/Throwable", ProfileManager.VERSION);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                        }
                    } else if (value == null && "ss_d_request_host_ip_114".equals(name)) {
                        value = httpHeader.getValue();
                    } else {
                        builder.addHeader(name, DownloadUtils.getEncodedStr(httpHeader.getValue()));
                    }
                }
            }
        } else {
            value = null;
        }
        if (!TextUtils.isEmpty(value)) {
            downloadClient = createSpecialHostIpClient(str, value);
        } else {
            downloadClient = DownloadComponentManager.getDownloadClient();
        }
        if (downloadClient != null) {
            Request requestBuild = builder.build();
            if (Logger.alog()) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(i2);
                sb.append("|Request Url:");
                sb.append(str);
                Logger.globalDebug("DefaultDownloadHttpService", "downloadWithConnection", StringBuilderCache.release(sb));
                Headers headers2 = requestBuild.headers();
                if (headers2 != null) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(i2);
                    sb2.append("|Request Headers: ");
                    sb2.append(headers2.toString());
                    Logger.globalDebug("DefaultDownloadHttpService", "downloadWithConnection", StringBuilderCache.release(sb2));
                }
            }
            final Call callNewCall = downloadClient.newCall(requestBuild);
            final Response responseExecute = callNewCall.execute();
            if (responseExecute != null) {
                if (Logger.alog() && (headers = responseExecute.headers()) != null) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append(i2);
                    sb3.append("|Response Header");
                    Logger.globalDebug("DefaultDownloadHttpService", "downloadWithConnection", StringBuilderCache.release(sb3));
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append(i2);
                    sb4.append("|Response Headers: ");
                    sb4.append(headers.toString());
                    Logger.globalDebug("DefaultDownloadHttpService", "downloadWithConnection", StringBuilderCache.release(sb4));
                }
                final ResponseBody responseBodyBody = responseExecute.body();
                if (responseBodyBody == null) {
                    return null;
                }
                InputStream inputStreamByteStream = responseBodyBody.byteStream();
                String strHeader = responseExecute.header("Content-Encoding");
                if (strHeader != null && "gzip".equalsIgnoreCase(strHeader) && !(inputStreamByteStream instanceof GZIPInputStream)) {
                    gZIPInputStream = new GZIPInputStream(inputStreamByteStream);
                } else {
                    gZIPInputStream = inputStreamByteStream;
                }
                return new IDefaultDownloadHttpConnection() { // from class: com.ss.android.socialbase.downloader.impls.DefaultDownloadHttpService.1
                    @Override // com.ss.android.socialbase.downloader.network.AbsDownloadHttpConnection
                    public String getHostIp() {
                        return "";
                    }

                    @Override // com.ss.android.socialbase.downloader.network.AbsDownloadHttpConnection
                    public boolean isOkhttp() {
                        return true;
                    }

                    @Override // com.ss.android.socialbase.downloader.network.IDownloadHttpConnection
                    public InputStream getInputStream() {
                        return gZIPInputStream;
                    }

                    @Override // com.ss.android.socialbase.downloader.network.IDownloadHeadHttpConnection
                    public int getResponseCode() {
                        return responseExecute.code();
                    }

                    @Override // com.ss.android.socialbase.downloader.network.IDownloadHeadHttpConnection
                    public void cancel() {
                        Call call = callNewCall;
                        if (call != null && !call.isCanceled()) {
                            callNewCall.cancel();
                        }
                    }

                    @Override // com.ss.android.socialbase.downloader.network.IDownloadHttpConnection
                    public void end() {
                        try {
                            ResponseBody responseBody = responseBodyBody;
                            if (responseBody != null) {
                                responseBody.close();
                            }
                            Call call = callNewCall;
                            if (call != null && !call.isCanceled()) {
                                callNewCall.cancel();
                            }
                        } catch (Throwable th2) {
                            CatcherTrace.reportThrowable(th2, "c.s.a.soc26.dow.imp3.DefaultDownloadHttpService$1", "end", "java/lang/Throwable", ProfileManager.VERSION);
                        }
                    }

                    @Override // com.ss.android.socialbase.downloader.network.AbsDownloadHttpConnection
                    public List<Pair<String, String>> getResponseHeaders() {
                        Headers headers3 = responseExecute.headers();
                        if (headers3 == null) {
                            return null;
                        }
                        ArrayList arrayList = new ArrayList();
                        int size = headers3.size();
                        for (int i3 = 0; i3 < size; i3++) {
                            arrayList.add(new Pair(headers3.name(i3), headers3.value(i3)));
                        }
                        return arrayList;
                    }

                    @Override // com.ss.android.socialbase.downloader.network.IDownloadHeadHttpConnection
                    public String getResponseHeaderField(String str2) {
                        return responseExecute.header(str2);
                    }
                };
            }
            throw new IOException("can't get response");
        }
        throw new IOException("can't get httpClient");
    }
}
