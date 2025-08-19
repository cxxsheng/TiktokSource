package ms.bd.c;

import android.util.Base64;
import com.GlobalProxyLancet;
import java.nio.charset.StandardCharsets;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public final class p0 {
    public static final String e = (String) com.bytedance.mobsec.matrix.a.a(16777217, 0, 0, "70ce7b", new byte[]{50});
    public static final String f = (String) com.bytedance.mobsec.matrix.a.a(16777217, 0, 0, "ea321c", new byte[]{102});
    public static final String g = (String) com.bytedance.mobsec.matrix.a.a(16777217, 0, 0, "8d2fb2", new byte[]{58});
    public static final String h = (String) com.bytedance.mobsec.matrix.a.a(16777217, 0, 0, "7095aa", new byte[]{32});
    public static final String i = (String) com.bytedance.mobsec.matrix.a.a(16777217, 0, 0, "6d058a", new byte[]{36});
    public int a;
    public String b;
    public String c;
    public Throwable d;

    public p0(int i2, String str, String str2, Throwable th) {
        this.a = i2;
        this.b = str;
        this.c = str2;
        this.d = th;
    }

    public p0(String str, String str2, int i2) {
        this(i2, str, str2, null);
    }

    public static p0 a(int i2) {
        return new p0(i2, "", "", null);
    }

    public static p0 a(Throwable th) {
        return new p0(-100, "", "", th);
    }

    public final String[] a() {
        String strEncodeToString;
        String[] strArr = new String[2];
        int i2 = 0;
        strArr[0] = String.valueOf(this.a);
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(e, System.currentTimeMillis());
            jSONObject.put(f, this.a);
            if (this.d != null) {
                String str = g;
                StringBuilder sb = new StringBuilder();
                sb.append(this.d.getMessage());
                StackTraceElement[] stackTrace = this.d.getStackTrace();
                int length = stackTrace.length;
                int i3 = 0;
                while (i2 < length) {
                    StackTraceElement stackTraceElement = stackTrace[i2];
                    int i4 = i3 + 1;
                    if (i3 >= 3) {
                        break;
                    }
                    sb.append("\n");
                    sb.append(stackTraceElement.toString());
                    i2++;
                    i3 = i4;
                }
                jSONObject.put(str, sb.toString());
            } else {
                jSONObject.put(h, this.b);
                jSONObject.put(i, this.c);
            }
            strEncodeToString = Base64.encodeToString(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject).getBytes(StandardCharsets.UTF_8), 2);
        } catch (Throwable unused) {
            strEncodeToString = "";
        }
        strArr[1] = strEncodeToString;
        return strArr;
    }
}
