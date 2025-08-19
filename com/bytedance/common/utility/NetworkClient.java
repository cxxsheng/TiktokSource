package com.bytedance.common.utility;

import android.util.Pair;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.ByteArrayOutputStream;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.zip.GZIPOutputStream;

/* loaded from: classes3.dex */
public abstract class NetworkClient {
    public static NetworkClient sDefault = new DummyNetworkClient();

    public static class ReqContext {
        public boolean addCommonParams;
        public boolean fetchResponseHeaders;
        public Map<String, String> responseHeaders;
    }

    public abstract String get(String str, Map<String, String> map, ReqContext reqContext);

    public abstract String post(String str, List<Pair<String, String>> list, Map<String, String> map, ReqContext reqContext);

    public abstract String post(String str, byte[] bArr, Map<String, String> map, ReqContext reqContext);

    public byte[] postDataStream(String str, byte[] bArr, Map<String, String> map, ReqContext reqContext) {
        return null;
    }

    public static NetworkClient getDefault() {
        return sDefault;
    }

    public static void setDefault(NetworkClient networkClient) {
        if (networkClient != null && networkClient != sDefault) {
            sDefault = networkClient;
        }
    }

    public String get(String str) {
        ReqContext reqContext = new ReqContext();
        reqContext.addCommonParams = true;
        return get(str, null, reqContext);
    }

    public static byte[] compressWithgzip(byte[] bArr) throws Throwable {
        GZIPOutputStream gZIPOutputStream = null;
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(8192);
            GZIPOutputStream gZIPOutputStream2 = new GZIPOutputStream(byteArrayOutputStream);
            try {
                gZIPOutputStream2.write(bArr);
                gZIPOutputStream2.close();
                return byteArrayOutputStream.toByteArray();
            } catch (Throwable th) {
                th = th;
                gZIPOutputStream = gZIPOutputStream2;
                if (gZIPOutputStream != null) {
                    gZIPOutputStream.close();
                }
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public String post(String str, List<Pair<String, String>> list) {
        ReqContext reqContext = new ReqContext();
        reqContext.addCommonParams = true;
        return post(str, list, (Map<String, String>) null, reqContext);
    }

    public String post(String str, byte[] bArr, boolean z, String str2, boolean z2) throws Throwable {
        HashMap map = new HashMap();
        if (z) {
            try {
                bArr = compressWithgzip(bArr);
                map.put("Content-Encoding", "gzip");
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.com.uti1.NetworkClient", "po", "java/lang/Exception", ProfileManager.VERSION);
                throw new CommonHttpException(0, e.getMessage());
            }
        }
        if (!StringUtils.isEmpty(str2)) {
            map.put("Content-Type", str2);
        }
        ReqContext reqContext = new ReqContext();
        reqContext.addCommonParams = z2;
        return post(str, bArr, map, reqContext);
    }
}
