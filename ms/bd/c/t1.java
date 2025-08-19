package ms.bd.c;

import android.hardware.Sensor;
import android.hardware.SensorManager;
import com.GlobalProxyLancet;

/* loaded from: classes3.dex */
public final class t1 {
    public static String a;
    public static String b = (String) com.bytedance.mobsec.matrix.a.a(16777217, 0, 0, "11d03d", new byte[]{97, 54, 26, 84, 24, 106, 115});

    public static String a() {
        String str = a;
        if (str != null) {
            return str;
        }
        SensorManager sensorManager = (SensorManager) q0.a().b().getSystemService((String) com.bytedance.mobsec.matrix.a.a(16777217, 0, 0L, "4eb291", new byte[]{54, 98, 31, 85, 9, 52}));
        if (sensorManager != null) {
            StringBuilder sb = new StringBuilder();
            Sensor sensorCom_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getDefaultSensor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getDefaultSensor(sensorManager, 1);
            if (sensorCom_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getDefaultSensor != null) {
                sb.append(1);
                sb.append((String) com.bytedance.mobsec.matrix.a.a(16777217, 0, 0L, "4d74c1", new byte[]{26}));
                sb.append(sensorCom_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getDefaultSensor.getName());
                sb.append((String) com.bytedance.mobsec.matrix.a.a(16777217, 0, 0L, "7dba3c", new byte[]{25}));
                sb.append(sensorCom_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getDefaultSensor.getVendor());
                sb.append((String) com.bytedance.mobsec.matrix.a.a(16777217, 0, 0L, "1774c0", new byte[]{60}));
            }
            Sensor sensorCom_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getDefaultSensor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getDefaultSensor(sensorManager, 5);
            if (sensorCom_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getDefaultSensor2 != null) {
                sb.append(5);
                sb.append((String) com.bytedance.mobsec.matrix.a.a(16777217, 0, 0L, "dea9c4", new byte[]{74}));
                sb.append(sensorCom_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getDefaultSensor2.getName());
                sb.append((String) com.bytedance.mobsec.matrix.a.a(16777217, 0, 0L, "a49b7d", new byte[]{79}));
                sb.append(sensorCom_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getDefaultSensor2.getVendor());
                sb.append((String) com.bytedance.mobsec.matrix.a.a(16777217, 0, 0L, "85057c", new byte[]{53}));
            }
            Sensor sensorCom_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getDefaultSensor3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getDefaultSensor(sensorManager, 9);
            if (sensorCom_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getDefaultSensor3 != null) {
                sb.append(9);
                sb.append((String) com.bytedance.mobsec.matrix.a.a(16777217, 0, 0L, "deb795", new byte[]{74}));
                sb.append(sensorCom_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getDefaultSensor3.getName());
                sb.append((String) com.bytedance.mobsec.matrix.a.a(16777217, 0, 0L, "cac2f8", new byte[]{77}));
                sb.append(sensorCom_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getDefaultSensor3.getVendor());
            }
            a = sb.toString();
        }
        if (a == null) {
            a = b;
        }
        return a;
    }
}
