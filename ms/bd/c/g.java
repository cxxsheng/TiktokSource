package ms.bd.c;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Build;
import android.security.keystore.KeyGenParameterSpec;
import java.security.InvalidAlgorithmParameterException;
import java.security.KeyPairGenerator;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.spec.ECGenParameterSpec;
import java.util.Date;

/* loaded from: classes3.dex */
public final class g {
    public static boolean a(String str) {
        if (a(str, true)) {
            return true;
        }
        return a(str, false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static boolean a(String str, boolean z) throws NoSuchAlgorithmException, NoSuchProviderException, InvalidAlgorithmParameterException {
        int i = Build.VERSION.SDK_INT;
        Date date = new Date();
        KeyGenParameterSpec.Builder keyValidityStart = new KeyGenParameterSpec.Builder(str, 12).setAlgorithmParameterSpec(new ECGenParameterSpec((String) com.bytedance.mobsec.matrix.a.a(16777217, 0, 0L, "07d2eb", new byte[]{50, 48, 20, 86, 8, 32, 101, 4, 100}))).setDigests(com.bytedance.mobsec.matrix.a.a(16777217, 0, 0L, "5cc023", new byte[]{23, 73, 49, 9, 95, 113, 96}), com.bytedance.mobsec.matrix.a.a(16777217, 0, 0L, "46b5d0", new byte[]{22, 28, 48, 12, 8, Byte.MAX_VALUE, 99}), com.bytedance.mobsec.matrix.a.a(16777217, 0, 0L, "b9799f", new byte[]{64, 19, 101, 0, 83, 32, 51})).setKeyValidityStart(date);
        if (i >= 24) {
            keyValidityStart.setAttestationChallenge(date.toString().getBytes());
        }
        Context contextB = q0.a().b();
        PackageManager packageManager = contextB == null ? null : contextB.getPackageManager();
        if (z && i >= 31 && packageManager != null && packageManager.hasSystemFeature((String) com.bytedance.mobsec.matrix.a.a(16777217, 0, 0L, "4f4b20", new byte[]{36, 106, 67, 4, 2, 46, 51, 9, 118, 61, 35, 112, 80, 23, 31, 34, 121, 67, 96, 36, 44, 103, 66, 41, 4, 35, 8, 70, 113, 38, 32, 119, 83, 23, 25, 46, 56, 73}))) {
            keyValidityStart.setDevicePropertiesAttestationIncluded(true);
        }
        try {
            KeyPairGenerator keyPairGenerator = KeyPairGenerator.getInstance((String) com.bytedance.mobsec.matrix.a.a(16777217, 0, 0L, "2d57d6", new byte[]{6, 69}), (String) com.bytedance.mobsec.matrix.a.a(16777217, 0, 0L, "962132", new byte[]{9, 58, 69, 87, 3, 44, 62, 60, 102, 120, 27, 32, 78, 87, 9}));
            keyPairGenerator.initialize(keyValidityStart.build());
            keyPairGenerator.generateKeyPair();
            return true;
        } catch (Exception unused) {
            return false;
        }
    }
}
