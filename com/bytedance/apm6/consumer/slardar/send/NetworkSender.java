package com.bytedance.apm6.consumer.slardar.send;

import O.O;
import X.C1267400iyd;
import X.C1283360jON;
import X.C1284290jPs;
import X.C1284320jPv;
import X.C1284350jPy;
import X.C1284380jQ1;
import X.InterfaceC1283640jOp;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Pair;
import com.GlobalProxyLancet;
import com.bytedance.apm.doctor.DoctorManager;
import com.bytedance.apm6.consumer.slardar.Constants;
import com.bytedance.apm6.consumer.slardar.SlardarResponseService;
import com.bytedance.apm6.consumer.slardar.send.UploadLogInfo;
import com.bytedance.apm6.consumer.slardar.send.downgrade.DowngradeController;
import com.bytedance.apm6.consumer.slardar.send.downgrade.DowngradeInfo;
import com.bytedance.apm6.foundation.context.ApmContext;
import com.bytedance.apm6.util.IOUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.news.common.service.manager.ServiceManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.bytedance.services.apm.api.HttpResponse;
import com.bytedance.services.apm.api.IApmAgent;
import com.bytedance.services.apm.api.IEncrypt;
import com.bytedance.services.apm.api.IZstdCompress;
import com.bytedance.services.apm.api.IZstdDict;
import com.bytedance.services.apm.api.QuotaHelper;
import com.bytedance.services.slardar.config.IConfigManager;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import com.ss.android.ugc.aweme.lancet.MonitorLancet;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.zip.GZIPOutputStream;
import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes21.dex */
public class NetworkSender {
    public static volatile int compressType;
    public static HashMap<UploadLogInfo, NetworkSender> map = new HashMap<>();
    public int callstackDepth;
    public int channelPosition;
    public String lastChannelUrl;
    public volatile boolean moreChannelSwitch;
    public String redirectHost;
    public UploadLogInfo type;
    public List<String> urls;
    public IZstdDict zstdDict;
    public IZstdCompress zstdService;

    public boolean sendLog(byte[] bArr) {
        return com_bytedance_apm6_consumer_slardar_send_NetworkSender_com_ss_android_ugc_aweme_lancet_MonitorLancet_sendLog(this, bArr);
    }

    private String getReportUrl() {
        List<String> list = this.urls;
        if (!TextUtils.isEmpty(this.redirectHost)) {
            if (list != null && list.size() > 0) {
                try {
                    return O.C("https://", this.redirectHost, new URL(list.get(0)).getPath());
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.apm6.con37.slardar.sen4.NetworkSender", "getReportUrl", "java/lang/Throwable", ProfileManager.VERSION);
                }
            }
            return null;
        }
        if (!TextUtils.isEmpty(this.lastChannelUrl)) {
            return this.lastChannelUrl;
        }
        if (this.moreChannelSwitch) {
            this.channelPosition++;
        }
        int size = list.size();
        int i = this.channelPosition;
        if (size > i && i >= 0) {
            return list.get(i);
        }
        this.channelPosition = 0;
        return list.get(0);
    }

    public NetworkSender(UploadLogInfo uploadLogInfo) {
        this.type = uploadLogInfo;
        this.urls = uploadLogInfo.getUrls();
    }

    private byte[] encrypt(byte[] bArr) {
        IEncrypt iEncrypt = (IEncrypt) C1283360jON.LIZ(IEncrypt.class);
        if (iEncrypt != null) {
            return iEncrypt.encrypt(bArr);
        }
        return null;
    }

    private byte[] compress(byte[] bArr) throws Throwable {
        GZIPOutputStream gZIPOutputStream;
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(8192);
        GZIPOutputStream gZIPOutputStream2 = null;
        try {
            gZIPOutputStream = new GZIPOutputStream(byteArrayOutputStream);
            try {
                try {
                    gZIPOutputStream.write(bArr);
                    IOUtils.closeQuietly(gZIPOutputStream);
                    return byteArrayOutputStream.toByteArray();
                } catch (IOException e) {
                    e = e;
                    CatcherTrace.reportThrowable(e, "c.b.apm6.con37.slardar.sen4.NetworkSender", "com3", "java/io/IOException", ProfileManager.VERSION);
                    IOUtils.closeQuietly(gZIPOutputStream);
                    return null;
                }
            } catch (Throwable th) {
                th = th;
                gZIPOutputStream2 = gZIPOutputStream;
                IOUtils.closeQuietly(gZIPOutputStream2);
                throw th;
            }
        } catch (IOException e2) {
            e = e2;
            gZIPOutputStream = null;
        } catch (Throwable th2) {
            th = th2;
            IOUtils.closeQuietly(gZIPOutputStream2);
            throw th;
        }
    }

    public static NetworkSender getInstance(UploadLogInfo uploadLogInfo) {
        if (map.containsKey(uploadLogInfo)) {
            return map.get(uploadLogInfo);
        }
        map.put(uploadLogInfo, new NetworkSender(uploadLogInfo));
        return map.get(uploadLogInfo);
    }

    private void handleResponse(JSONObject jSONObject) {
        SlardarResponseService slardarResponseService;
        if (C1267400iyd.LIZJ(jSONObject)) {
            return;
        }
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("configs");
        if (!C1267400iyd.LIZJ(jSONObjectOptJSONObject) && (slardarResponseService = (SlardarResponseService) C1283360jON.LIZ(SlardarResponseService.class)) != null) {
            slardarResponseService.onResponse(jSONObjectOptJSONObject);
        }
    }

    public static void setCompressType(int i) {
        if (i == 2) {
            if (System.currentTimeMillis() - KevaSpAopHook.getSharedPreferences(C1284350jPy.LIZIZ, "dict_interval", 0).getLong("force_zstd_timestamp", 0L) <= 3600000) {
                compressType = 1;
                return;
            }
        }
        compressType = i;
    }

    private void updateZstdHost(String str) {
        if (this.zstdDict == null) {
            this.zstdDict = (IZstdDict) C1283360jON.LIZ(IZstdDict.class);
        }
        if (this.zstdDict != null) {
            try {
                this.zstdDict.setDomain(new URL(str).getHost());
            } catch (MalformedURLException e) {
                CatcherTrace.reportThrowable(e, "c.b.apm6.con37.slardar.sen4.NetworkSender", "updateZstdHost", "java/net/MalformedURLException", ProfileManager.VERSION);
            }
        }
    }

    private JSONObject getData(HttpResponse httpResponse) throws JSONException {
        String str;
        IApmAgent iApmAgent;
        JSONObject jSONObject;
        try {
            JSONObject jSONObject2 = new JSONObject(new String(httpResponse.getResponseBytes()));
            Map<String, String> headers = httpResponse.getHeaders();
            if (headers != null && !headers.isEmpty()) {
                str = headers.get("ran");
                if (TextUtils.isEmpty(str)) {
                    str = headers.get("Ran");
                }
            } else {
                str = null;
            }
            try {
                String strOptString = jSONObject2.optString("data");
                boolean zIsEmpty = true;
                if (!strOptString.isEmpty()) {
                    if (!TextUtils.isEmpty(str)) {
                        String strDecodeData = decodeData(strOptString.getBytes(), str);
                        jSONObject = new JSONObject(strDecodeData);
                        try {
                            zIsEmpty = true ^ TextUtils.isEmpty(strDecodeData);
                        } catch (Throwable th) {
                            th = th;
                            jSONObject2 = jSONObject;
                            CatcherTrace.reportThrowable(th, "c.b.apm6.con37.slardar.sen4.NetworkSender", "gd", "java/lang/Throwable", ProfileManager.VERSION);
                            EnsureManager.ensureNotReachHere(th, "NetworkSender->getData");
                            JSONObject jSONObject3 = new JSONObject();
                            jSONObject3.put("message", "success");
                            if ((th instanceof JSONException) && (iApmAgent = (IApmAgent) C1283360jON.LIZ(IApmAgent.class)) != null) {
                                JSONObject jSONObject4 = new JSONObject();
                                jSONObject4.put("resp", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2));
                                iApmAgent.monitorEvent("apm_resp_err", null, null, jSONObject4);
                            }
                            return jSONObject3;
                        }
                    } else {
                        jSONObject = new JSONObject(new String(strOptString.getBytes()));
                    }
                    jSONObject2 = jSONObject;
                }
                handleResponse(jSONObject2);
                if (!zIsEmpty) {
                    JSONObject jSONObject5 = new JSONObject();
                    jSONObject5.put("message", "success");
                    return jSONObject5;
                }
                return jSONObject2;
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.apm6.con37.slardar.sen4.NetworkSender", "gd", "java/lang/Exception", ProfileManager.VERSION);
            EnsureManager.ensureNotReachHere(e, "NetworkSender->getData 2");
            return null;
        }
    }

    public boolean com_bytedance_apm6_consumer_slardar_send_NetworkSender__sendLog$___twin___(byte[] bArr) {
        boolean z;
        IConfigManager iConfigManager;
        JSONObject jSONObjectOptJSONObject;
        Object objRelease;
        if (bArr == null || bArr.length == 0) {
            return true;
        }
        try {
            String reportUrl = getReportUrl();
            boolean z2 = this.type instanceof UploadLogInfo.DoubleSendLogInfo;
            if (!z2) {
                updateZstdHost(reportUrl);
            }
            C1284290jPs c1284290jPsCreateRequest = createRequest(reportUrl, bArr, z2);
            if (C1284350jPy.LIZ()) {
                DoctorManager doctorManager = DoctorManager.getInstance();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("url:");
                sb.append(c1284290jPsCreateRequest.LIZ);
                sb.append(" header:");
                sb.append(c1284290jPsCreateRequest.LIZIZ);
                doctorManager.onEvent("APM_SEND_DATA", StringBuilderCache.release(sb));
                String str = Constants.TAG;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("sendLog createRequest: origin Bytes=");
                sb2.append(bArr.length);
                sb2.append(" compressed Bytes=");
                sb2.append(c1284290jPsCreateRequest.LIZJ.length);
                sb2.append(" url=");
                sb2.append(c1284290jPsCreateRequest.LIZ);
                sb2.append(" headers=");
                sb2.append(c1284290jPsCreateRequest.LIZIZ);
                C1284320jPv.LIZ(str, StringBuilderCache.release(sb2));
            }
            HttpResponse httpResponseDoPost = ApmContext.doPost(c1284290jPsCreateRequest.LIZ, c1284290jPsCreateRequest.LIZIZ, c1284290jPsCreateRequest.LIZJ);
            if (C1284350jPy.LIZ()) {
                String str2 = Constants.TAG;
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("http result:");
                if (httpResponseDoPost == null) {
                    objRelease = -1;
                } else {
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append(httpResponseDoPost.getStatusCode());
                    sb4.append(" header:");
                    sb4.append(httpResponseDoPost.getHeaders());
                    objRelease = StringBuilderCache.release(sb4);
                }
                sb3.append(objRelease);
                C1284320jPv.LIZ(str2, StringBuilderCache.release(sb3));
            }
            if (this.type instanceof UploadLogInfo.DoubleSendLogInfo) {
                return true;
            }
            this.redirectHost = null;
            this.lastChannelUrl = null;
            if (httpResponseDoPost != null && httpResponseDoPost.getStatusCode() > 0) {
                z = false;
            } else {
                z = true;
            }
            this.moreChannelSwitch = z;
            if (QuotaHelper.getInstance(this.type.getReportPath()).checkEnterBackoff(httpResponseDoPost)) {
                if (C1284350jPy.LIZ()) {
                    String str3 = Constants.TAG;
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append(this.type.getReportPath());
                    sb5.append(" need enter backoff status");
                    C1284320jPv.LIZLLL(str3, StringBuilderCache.release(sb5));
                }
                return false;
            }
            JSONObject data = getData(httpResponseDoPost);
            if (data == null || httpResponseDoPost.getStatusCode() != 200) {
                return false;
            }
            if (data.optLong("server_code", 0L) == 10001 && compressType == 2 && this.zstdService != null && this.callstackDepth == 0) {
                compressType = 1;
                KevaSpAopHook.getSharedPreferences(C1284350jPy.LIZIZ, "dict_interval", 0).edit().putLong("dict_interval", 0L).putLong("force_zstd_timestamp", System.currentTimeMillis()).commit();
                this.callstackDepth++;
                boolean zSendLog = sendLog(bArr);
                this.callstackDepth--;
                return zSendLog;
            }
            JSONObject jSONObjectOptJSONObject2 = data.optJSONObject("settings_info");
            if (jSONObjectOptJSONObject2 != null && (iConfigManager = (IConfigManager) ServiceManager.getService(IConfigManager.class)) != null && (jSONObjectOptJSONObject = jSONObjectOptJSONObject2.optJSONObject(String.valueOf(ApmContext.getAid()))) != null) {
                iConfigManager.updateWithSpecificAidResult(jSONObjectOptJSONObject);
            }
            String strOptString = data.optString("message");
            String strOptString2 = data.optString("redirect");
            long jOptLong = data.optLong("delay");
            this.lastChannelUrl = reportUrl;
            if (C1284350jPy.LIZ()) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("RESPONSE_DATA_URL", c1284290jPsCreateRequest.LIZ);
                if (httpResponseDoPost.getHeaders() != null) {
                    jSONObject.put("RESPONSE_DATA_HEADERS", new JSONObject(httpResponseDoPost.getHeaders()));
                }
                jSONObject.put("RESPONSE_DATA_BODY_TEXT", data);
                C1284380jQ1.LIZIZ(jSONObject, bArr);
            }
            JSONObject jSONObjectOptJSONObject3 = data.optJSONObject("downgrade_rule");
            if (jSONObjectOptJSONObject3 != null) {
                DowngradeController.getInstance().setDowngradeInfo(DowngradeInfo.parse(jSONObjectOptJSONObject3), true);
            }
            this.redirectHost = strOptString2;
            if (jOptLong > 0) {
                QuotaHelper.getInstance(this.type.getReportPath()).delayReport(jOptLong);
            }
            boolean zCheckEnterQuota = QuotaHelper.getInstance(this.type.getReportPath()).checkEnterQuota(strOptString);
            if (zCheckEnterQuota) {
                if (httpResponseDoPost.getHeaders() != null) {
                    DropDataMonitor.getInstance().setServerLogId(httpResponseDoPost.getHeaders().get("x-tt-logid"));
                }
                DropDataMonitor.getInstance().setServerTimeStamp(System.currentTimeMillis());
            }
            if (C1284350jPy.LIZ()) {
                String str4 = Constants.TAG;
                StringBuilder sb6 = StringBuilderCache.get();
                sb6.append(this.type.getReportPath());
                sb6.append(" check enter quota:");
                sb6.append(zCheckEnterQuota);
                C1284320jPv.LIZLLL(str4, StringBuilderCache.release(sb6));
            }
            return true;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.apm6.con37.slardar.sen4.NetworkSender", "com_bytedance_apm6_consumer_slardar_send_NetworkSender__sendLog$___twin___", "java/lang/Throwable", ProfileManager.VERSION);
            C1284320jPv.LIZJ(Constants.TAG, "sendLog failed.", th);
            return false;
        }
    }

    public static boolean com_bytedance_apm6_consumer_slardar_send_NetworkSender_com_ss_android_ugc_aweme_lancet_MonitorLancet_sendLog(NetworkSender networkSender, byte[] bArr) {
        MonitorLancet.detectMonitor("https://mon.snssdk.com/monitor/collect/batch/", bArr, null);
        return networkSender.com_bytedance_apm6_consumer_slardar_send_NetworkSender__sendLog$___twin___(bArr);
    }

    private String tryEncryptRequest(String str, List<Pair<String, String>> list) {
        InterfaceC1283640jOp interfaceC1283640jOp = (InterfaceC1283640jOp) C1283360jON.LIZ(InterfaceC1283640jOp.class);
        if (interfaceC1283640jOp != null) {
            return interfaceC1283640jOp.LIZ(str, list);
        }
        return null;
    }

    private String decodeData(byte[] bArr, String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(str.getBytes(), "AES");
            Cipher cipher = Cipher.getInstance("AES/ECB/NoPadding");
            cipher.init(2, secretKeySpec);
            return new String(cipher.doFinal(Base64.decode(bArr, 0))).replaceAll("\\$+$", "");
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.apm6.con37.slardar.sen4.NetworkSender", "decd", "java/lang/Throwable", ProfileManager.VERSION);
            if (C1284350jPy.LIZ()) {
                C1284320jPv.LIZJ(Constants.TAG, "decodeData", th);
            }
            return "";
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0128  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private X.C1284290jPs createRequest(java.lang.String r10, byte[] r11, boolean r12) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 299
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.apm6.consumer.slardar.send.NetworkSender.createRequest(java.lang.String, byte[], boolean):X.0jPs");
    }
}
