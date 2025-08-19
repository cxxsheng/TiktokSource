package ms.bd.c;

import X.C2299081EsB;
import android.app.KeyguardManager;
import android.content.Context;
import android.os.PowerManager;
import com.GlobalProxyLancet;
import java.lang.reflect.Method;
import java.util.HashSet;

/* loaded from: classes3.dex */
public final class n {
    public static int a(Context context) {
        PowerManager powerManager = (PowerManager) context.getSystemService((String) com.bytedance.mobsec.matrix.a.a(16777217, 0, 0L, "ccaec9", new byte[]{98, 110, 5, 20, 78}));
        if (powerManager == null) {
            return 0;
        }
        if (!powerManager.isInteractive()) {
            return 1;
        }
        KeyguardManager keyguardManager = (KeyguardManager) context.getSystemService((String) com.bytedance.mobsec.matrix.a.a(16777217, 0, 0L, "f3e549", new byte[]{124, 52, 15, 70, 30, 47, 119, 22}));
        if (keyguardManager == null) {
            return 0;
        }
        return keyguardManager.inKeyguardRestrictedInputMode() ? 2 : 3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static String a() throws NoSuchMethodException, SecurityException {
        String[] strArr = {com.bytedance.mobsec.matrix.a.a(16777217, 0, 0L, "286e7e", new byte[]{44, 42, 85, 30}), com.bytedance.mobsec.matrix.a.a(16777217, 0, 0L, "b3d496", new byte[]{126, 56, 2, 73}), com.bytedance.mobsec.matrix.a.a(16777217, 0, 0L, "e1a36c", new byte[]{98, 58, 4, 72}), com.bytedance.mobsec.matrix.a.a(16777217, 0, 0L, "807197", new byte[]{36, 55, 77, 95, 19}), com.bytedance.mobsec.matrix.a.a(16777217, 0, 0L, "28b728", new byte[]{49, 63, 21, 78, 4}), com.bytedance.mobsec.matrix.a.a(16777217, 0, 0L, "47866f", new byte[]{61, 60, 74, 77, 4, 120}), com.bytedance.mobsec.matrix.a.a(16777217, 0, 0L, "e1a30c", new byte[]{124, 38, 19, 80, 10, 125}), com.bytedance.mobsec.matrix.a.a(16777217, 0, 0L, "f8fb86", new byte[]{120, 52, 16, 6, 11, 52, 118}), com.bytedance.mobsec.matrix.a.a(16777217, 0, 0L, "fd7f93", new byte[]{123, 111, 74, 23, 7, 35, 96}), com.bytedance.mobsec.matrix.a.a(16777217, 0, 0L, "d03245", new byte[]{102, 51, 77, 85, 30, 44, 96}), com.bytedance.mobsec.matrix.a.a(16777217, 0, 0L, "829fd1", new byte[]{49, 32, 69, 1, 94, 34}), com.bytedance.mobsec.matrix.a.a(16777217, 0, 0L, "85f739", new byte[]{103, 59, 16, 86, 5, 96}), com.bytedance.mobsec.matrix.a.a(16777217, 0, 0L, "27db51", new byte[]{49, 48, 22, 26, 7, 35}), com.bytedance.mobsec.matrix.a.a(16777217, 0, 0L, "dfde60", new byte[]{116, 119, 2, 2}), com.bytedance.mobsec.matrix.a.a(16777217, 0, 0L, "ff0e95", new byte[]{117, 104, 66, 18, 13, 49, 109, 70, 115, 62}), com.bytedance.mobsec.matrix.a.a(16777217, 0, 0L, "773097", new byte[]{43, 48, 73, 80, 19}), com.bytedance.mobsec.matrix.a.a(16777217, 0, 0L, "8666b9", new byte[]{37, 61, 71, 81, 72}), com.bytedance.mobsec.matrix.a.a(16777217, 0, 0L, "b28a79", new byte[]{124, 32, 71, 0, 27}), com.bytedance.mobsec.matrix.a.a(16777217, 0, 0L, "7b81ec", new byte[]{46, 111, 69, 74, 72})};
        HashSet hashSet = new HashSet();
        try {
            Method declaredMethod = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName((String) com.bytedance.mobsec.matrix.a.a(16777217, 0, 0L, "40ac29", new byte[]{36, 60, 22, 5, 2, 39, 51, 95, 63, 32, 107, 1, 23, 5, 27, 39, 52, 20, 29, 50, 43, 51, 21, 18, 31})).getDeclaredMethod((String) com.bytedance.mobsec.matrix.a.a(16777217, 0, 0L, "da560b", new byte[]{121, 106, 85, 86, 60, 112, 117, 86, 109, 101, 112, 112}), new Class[0]);
            declaredMethod.setAccessible(true);
            String[] strArr2 = (String[]) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(declaredMethod, null, new Object[0]);
            if (strArr2 != null) {
                for (String str : strArr2) {
                    for (int i = 0; i < 19; i++) {
                        C2299081EsB c2299081EsB = strArr[i];
                        if (str.toLowerCase().contains(c2299081EsB)) {
                            hashSet.add(c2299081EsB);
                        }
                    }
                }
            }
        } catch (Exception unused) {
        }
        return hashSet.toString();
    }

    public static int b(Context context) {
        try {
            return a(context);
        } catch (Throwable unused) {
            return 0;
        }
    }
}
