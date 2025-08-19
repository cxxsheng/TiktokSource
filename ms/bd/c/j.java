package ms.bd.c;

import android.os.Build;
import com.GlobalProxyLancet;
import java.util.HashMap;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public final class j {
    public static HashMap a() {
        HashMap map = new HashMap();
        map.put(com.bytedance.mobsec.matrix.a.a(16777217, 0, 0L, "58d34f", new byte[]{117}), Build.MODEL);
        map.put(com.bytedance.mobsec.matrix.a.a(16777217, 0, 0L, "ffb49f", new byte[]{37}), Build.BRAND);
        map.put(com.bytedance.mobsec.matrix.a.a(16777217, 0, 0L, "9e0f09", new byte[]{123}), Build.BOARD);
        map.put(com.bytedance.mobsec.matrix.a.a(16777217, 0, 0L, "c9536d", new byte[]{38}), Build.VERSION.RELEASE);
        map.put(com.bytedance.mobsec.matrix.a.a(16777217, 0, 0L, "1eb42e", new byte[]{117}), Build.DISPLAY);
        map.put(com.bytedance.mobsec.matrix.a.a(16777217, 0, 0L, "71b0a9", new byte[]{112}), Build.HARDWARE);
        map.put(com.bytedance.mobsec.matrix.a.a(16777217, 0, 0L, "03cf51", new byte[]{118}), Build.FINGERPRINT);
        return map;
    }

    public static String b() {
        JSONObject jSONObject = new JSONObject();
        try {
            HashMap mapA = a();
            for (String str : mapA.keySet()) {
                jSONObject.put(str, mapA.get(str));
            }
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        } catch (Throwable unused) {
            return (String) com.bytedance.mobsec.matrix.a.a(16777217, 0, 0L, "afa3b6", new byte[]{107, 121});
        }
    }
}
