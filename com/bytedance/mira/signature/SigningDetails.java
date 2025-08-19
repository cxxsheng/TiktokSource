package com.bytedance.mira.signature;

import X.C459130Hsi;
import android.content.pm.Signature;
import android.util.ArraySet;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mira.compat.p.HackHelper;
import java.io.ByteArrayInputStream;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.security.PublicKey;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;
import java.util.Arrays;

/* loaded from: classes3.dex */
public final class SigningDetails {
    public final Signature[] LIZ;
    public final int LIZIZ;
    public final ArraySet<PublicKey> LIZJ;
    public final Signature[] LIZLLL;
    public final int[] LJ;

    public final int hashCode() {
        int iHashCode;
        int iHashCode2 = ((Arrays.hashCode(this.LIZ) * 31) + this.LIZIZ) * 31;
        ArraySet<PublicKey> arraySet = this.LIZJ;
        if (arraySet != null) {
            iHashCode = arraySet.hashCode();
        } else {
            iHashCode = 0;
        }
        return ((((iHashCode2 + iHashCode) * 31) + Arrays.hashCode(this.LIZLLL)) * 31) + Arrays.hashCode(this.LJ);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SigningDetails)) {
            return false;
        }
        SigningDetails signingDetails = (SigningDetails) obj;
        if (this.LIZIZ != signingDetails.LIZIZ || !LIZIZ(this.LIZ, signingDetails.LIZ)) {
            return false;
        }
        ArraySet<PublicKey> arraySet = this.LIZJ;
        if (arraySet != null) {
            if (!arraySet.equals(signingDetails.LIZJ)) {
                return false;
            }
        } else if (signingDetails.LIZJ != null) {
            return false;
        }
        if (Arrays.equals(this.LIZLLL, signingDetails.LIZLLL) && Arrays.equals(this.LJ, signingDetails.LJ)) {
            return true;
        }
        return false;
    }

    public static boolean LIZIZ(Signature[] signatureArr, Signature[] signatureArr2) {
        if (signatureArr.length == signatureArr2.length && C459130Hsi.LIZ(signatureArr, signatureArr2) && C459130Hsi.LIZ(signatureArr2, signatureArr)) {
            return true;
        }
        return false;
    }

    public static boolean LIZ(Signature[] signatureArr, Signature[] signatureArr2) throws CertificateException {
        CertificateFactory certificateFactory = CertificateFactory.getInstance("X.509");
        Signature[] signatureArr3 = new Signature[signatureArr.length];
        for (int i = 0; i < signatureArr.length; i++) {
            signatureArr3[i] = LIZJ(certificateFactory, signatureArr[i]);
        }
        Signature[] signatureArr4 = new Signature[signatureArr2.length];
        for (int i2 = 0; i2 < signatureArr2.length; i2++) {
            signatureArr4[i2] = LIZJ(certificateFactory, signatureArr2[i2]);
        }
        return LIZIZ(signatureArr3, signatureArr4);
    }

    public static Signature LIZJ(CertificateFactory certificateFactory, Signature signature) throws CertificateException {
        Signature signature2 = new Signature(certificateFactory.generateCertificate(new ByteArrayInputStream(signature.toByteArray())).getEncoded());
        int length = signature2.toByteArray().length;
        int length2 = signature.toByteArray().length;
        if (Math.abs(length - length2) <= 2) {
            return signature2;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Bounced cert length looks fishy; before ");
        sb.append(length2);
        sb.append(", after ");
        sb.append(length);
        throw new CertificateException(StringBuilderCache.release(sb));
    }

    public SigningDetails(Signature[] signatureArr, int i, Signature[] signatureArr2, int[] iArr) throws SecurityException {
        ArraySet arraySet = new ArraySet(signatureArr.length);
        for (Signature signature : signatureArr) {
            Method method = HackHelper.getMethod(Signature.class, "getPublicKey", new Class[0]);
            if (method != null && method.isAccessible()) {
                try {
                    arraySet.add((PublicKey) method.invoke(signature, new Object[0]));
                } catch (IllegalAccessException e) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                } catch (InvocationTargetException e2) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                } catch (Exception e3) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e3);
                }
            }
        }
        this(signatureArr, i, arraySet, signatureArr2, iArr);
    }

    public SigningDetails(Signature[] signatureArr, int i, ArraySet<PublicKey> arraySet, Signature[] signatureArr2, int[] iArr) {
        this.LIZ = signatureArr;
        this.LIZIZ = i;
        this.LIZJ = arraySet;
        this.LIZLLL = signatureArr2;
        this.LJ = iArr;
    }
}
