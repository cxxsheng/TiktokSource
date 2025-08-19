package ms.bd.c;

import X.InterfaceC442310HFy;
import android.text.TextUtils;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public final class z0 {
    public static final z0 b = new z0();
    public static boolean c;
    public InterfaceC442310HFy a;

    public static z0 a() {
        return b;
    }

    public final void a(InterfaceC442310HFy interfaceC442310HFy) {
        this.a = interfaceC442310HFy;
    }

    public final String b() {
        InterfaceC442310HFy interfaceC442310HFy = this.a;
        if (interfaceC442310HFy == null || c) {
            return null;
        }
        try {
            c = true;
            String strLIZ = interfaceC442310HFy.LIZ();
            if (TextUtils.isEmpty(strLIZ) || strLIZ.trim().length() <= 3) {
                return null;
            }
            return strLIZ.contains((String) com.bytedance.mobsec.matrix.a.a(16777217, 0, 0L, "ea9265", new byte[]{119, 108, 68, 82, 12, 44, 114})) ? JSONObjectProtectorUtils.getString(new JSONObject(strLIZ), (String) com.bytedance.mobsec.matrix.a.a(16777217, 0, 0L, "865898", new byte[]{42, 59, 72, 88, 3, 33, 47})) : strLIZ.trim();
        } catch (Exception unused) {
            return null;
        }
    }
}
