package ms.bd.c;

import android.content.Context;
import com.GlobalProxyLancet;
import java.lang.reflect.Method;

/* loaded from: classes3.dex */
public final class e2 {
    public final Context a;
    public Class b;
    public Object c;
    public Method d;

    public e2(Context context) {
        int i;
        this.a = context;
        try {
            i = 1;
            try {
                Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName((String) com.bytedance.mobsec.matrix.a.a(16777217, 0, 0L, "2b9cee", new byte[]{32, 111, 71, 89, 91, 124, 53, 81, 103, 58, 39, 46, 67, 19, 20, 123, 60, 83, 100, 125, 10, 100, 122, 5, 85, 100, 56, 71, 109, 33, 10, 109, 90, 27}));
                this.b = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName;
                this.c = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.newInstance();
            } catch (Exception unused) {
            }
        } catch (Exception unused2) {
            i = 1;
        }
        try {
            Class cls = this.b;
            byte[] bArr = new byte[7];
            bArr[0] = 33;
            bArr[i] = 54;
            bArr[2] = 6;
            bArr[3] = 58;
            bArr[4] = 46;
            bArr[5] = 92;
            bArr[6] = 16;
            String str = (String) com.bytedance.mobsec.matrix.a.a(16777217, 0, 0L, "71aa0b", bArr);
            Class<?>[] clsArr = new Class[i];
            clsArr[0] = Context.class;
            this.d = cls.getMethod(str, clsArr);
        } catch (Exception unused3) {
        }
    }

    public final String a() {
        boolean z;
        if (this.b != null && this.c != null && this.d != null) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            return null;
        }
        Context context = this.a;
        Method method = this.d;
        Object obj = this.c;
        if (obj != null && method != null) {
            try {
                return (String) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, obj, new Object[]{context});
            } catch (Exception unused) {
            }
        }
        return null;
    }
}
