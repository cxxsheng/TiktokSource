package ms.bd.c;

import com.bytedance.frameworks.baselib.network.http.BaseHttpRequestInfo;
import com.bytedance.retrofit2.Call;
import com.bytedance.retrofit2.IMetricsCollect;
import com.bytedance.retrofit2.SsResponse;
import com.bytedance.retrofit2.client.Header;
import com.bytedance.retrofit2.client.Response;
import com.bytedance.ttnet.http.HttpRequestInfo;
import java.util.Iterator;
import java.util.List;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public final class z1 extends s0 {
    public static int a(Call call, SsResponse ssResponse) {
        if (call == null || ssResponse == null) {
            return 80004;
        }
        if (!(call instanceof IMetricsCollect)) {
            return 80005;
        }
        ((IMetricsCollect) call).doCollect();
        Response responseRaw = ssResponse.raw();
        if (responseRaw == null) {
            return 80006;
        }
        Object extraInfo = responseRaw.getExtraInfo();
        if (!(extraInfo instanceof HttpRequestInfo)) {
            return 80007;
        }
        BaseHttpRequestInfo baseHttpRequestInfo = (BaseHttpRequestInfo) extraInfo;
        if (baseHttpRequestInfo != null) {
            return a(baseHttpRequestInfo.requestLog);
        }
        return 80008;
    }

    public static int a(String str) {
        if (str == null || "" == str) {
            return 80000;
        }
        try {
            JSONObject jSONObject = new JSONObject(str).getJSONObject((String) com.bytedance.mobsec.matrix.a.a(16777217, 0, 0L, "506498", new byte[]{38, 51, 86, 69}));
            if (jSONObject == null) {
                return 80001;
            }
            String string = jSONObject.getString((String) com.bytedance.mobsec.matrix.a.a(16777217, 0, 0L, "ee89d8", new byte[]{103, 115, 74, 89, 78, 60}));
            if (string == null || ((String) com.bytedance.mobsec.matrix.a.a(16777217, 0, 0L, "ad33a0", new byte[]{67, 83, 99, 100, 123, 20, 81})) == string) {
                return 80002;
            }
            return jSONObject.getInt((String) com.bytedance.mobsec.matrix.a.a(16777217, 0, 0L, "2a3fd6", new byte[]{45, 102, 84, 45, 94, 51, 35, 79, 112}));
        } catch (Throwable unused) {
            return 80003;
        }
    }

    public static String a(List list) {
        if (list != null && list.size() > 0) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                Header header = (Header) it.next();
                if (header != null && ((String) com.bytedance.mobsec.matrix.a.a(16777217, 0, 0L, "edc181", new byte[]{108, 43, 4, 81, 74, 42, 105, 66, 59, 101})).equalsIgnoreCase(header.getName())) {
                    return header.getValue();
                }
            }
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:53:0x039a  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x03a1  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x03a8  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x03af  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x03b6  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x03bd  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x03c4  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x03cb  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x03d2 A[Catch: all -> 0x045b, TryCatch #6 {all -> 0x045b, blocks: (B:51:0x0396, B:54:0x039d, B:57:0x03a4, B:60:0x03ab, B:63:0x03b2, B:66:0x03b9, B:69:0x03c0, B:72:0x03c7, B:75:0x03ce, B:77:0x03d2, B:82:0x03ea, B:83:0x03f2, B:85:0x041f, B:86:0x0427), top: B:123:0x0396 }] */
    /* JADX WARN: Removed duplicated region for block: B:85:0x041f A[Catch: all -> 0x045b, TryCatch #6 {all -> 0x045b, blocks: (B:51:0x0396, B:54:0x039d, B:57:0x03a4, B:60:0x03ab, B:63:0x03b2, B:66:0x03b9, B:69:0x03c0, B:72:0x03c7, B:75:0x03ce, B:77:0x03d2, B:82:0x03ea, B:83:0x03f2, B:85:0x041f, B:86:0x0427), top: B:123:0x0396 }] */
    /* JADX WARN: Removed duplicated region for block: B:87:0x042b  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0431 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:94:0x043a  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0446  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.Object[] a(java.lang.String r30, byte[] r31, java.lang.String r32, java.lang.String r33, java.lang.String r34, boolean r35) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 1143
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ms.bd.c.z1.a(java.lang.String, byte[], java.lang.String, java.lang.String, java.lang.String, boolean):java.lang.Object[]");
    }

    public static int b(Call call, SsResponse ssResponse) {
        BaseHttpRequestInfo baseHttpRequestInfo;
        if (call == null || ssResponse == null || !(call instanceof IMetricsCollect)) {
            return -1;
        }
        ((IMetricsCollect) call).doCollect();
        Response responseRaw = ssResponse.raw();
        if (responseRaw == null) {
            return -1;
        }
        Object extraInfo = responseRaw.getExtraInfo();
        if (!(extraInfo instanceof HttpRequestInfo) || (baseHttpRequestInfo = (BaseHttpRequestInfo) extraInfo) == null) {
            return -1;
        }
        return b(baseHttpRequestInfo.requestLog);
    }

    public static int b(String str) {
        if (str == null || "" == str) {
            return -1;
        }
        try {
            return new JSONObject(str).getJSONObject((String) com.bytedance.mobsec.matrix.a.a(16777217, 0, 0L, "93917e", new byte[]{58, 52, 89, 85, 7, 124, 41, 23})).getInt((String) com.bytedance.mobsec.matrix.a.a(16777217, 0, 0L, "d0626e", new byte[]{118, 61, 65, 67}));
        } catch (Throwable unused) {
            return -1;
        }
    }

    @Override // ms.bd.c.s0
    public final Object[] a(String str, String str2, String str3) {
        return a(str, null, null, str3, str2, false);
    }

    @Override // ms.bd.c.s0
    public final Object[] a(String str, byte[] bArr, String str2, String str3) {
        return a(str, bArr, str2, str3, null, true);
    }

    @Override // ms.bd.c.s0
    public final Object[] b(String str, String str2, String str3) {
        return a(str, null, str2, str3, null, false);
    }
}
