package com.bytedance.pangle.g;

import O.O;
import android.content.pm.Signature;
import android.os.Build;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.pangle.g.c;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.security.cert.Certificate;

/* loaded from: classes3.dex */
public final class d {
    /* JADX WARN: Multi-variable type inference failed */
    public static Signature[] a(Certificate[][] certificateArr) throws SecurityException {
        boolean z;
        Signature[] signatureArr = new Signature[certificateArr.length];
        for (int i = 0; i < certificateArr.length; i++) {
            if (Build.VERSION.SDK_INT <= 28) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                Constructor constructorA = com.bytedance.pangle.b.b.a.a((Class<?>) Signature.class, (Class<?>[]) new Class[]{Certificate[].class});
                if (constructorA != null) {
                    constructorA.setAccessible(true);
                }
                if (constructorA != null && constructorA.isAccessible()) {
                    try {
                        signatureArr[i] = constructorA.newInstance(certificateArr[i]);
                    } catch (IllegalAccessException e) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    } catch (InstantiationException e2) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                    } catch (InvocationTargetException e3) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e3);
                    }
                }
            } else {
                signatureArr[i] = new Signature(certificateArr[i][0].getEncoded());
            }
        }
        return signatureArr;
    }

    public static o a(String str) throws IOException {
        int[] iArr;
        Signature[] signatureArr = null;
        try {
            try {
                RandomAccessFile randomAccessFile = new RandomAccessFile(str, "r");
                try {
                    try {
                        f.a(str, randomAccessFile, -262969152, 1896449818);
                        try {
                            try {
                                m mVar = f.a.get(str).get(-262969152);
                                if (mVar != null) {
                                    c.C0114c c0114cA = c.a(randomAccessFile, mVar);
                                    Signature[] signatureArrA = a(new Certificate[][]{c0114cA.a});
                                    c.b bVar = c0114cA.b;
                                    if (bVar != null) {
                                        int size = bVar.a.size();
                                        signatureArr = new Signature[size];
                                        iArr = new int[c0114cA.b.b.size()];
                                        for (int i = 0; i < size; i++) {
                                            signatureArr[i] = new Signature(c0114cA.b.a.get(i).getEncoded());
                                            iArr[i] = c0114cA.b.b.get(i).intValue();
                                        }
                                    } else {
                                        iArr = null;
                                    }
                                    o oVar = new o(signatureArrA, 3, signatureArr, iArr);
                                    try {
                                        randomAccessFile.close();
                                    } catch (Exception unused) {
                                    }
                                    return oVar;
                                }
                                throw new n("findVerifiedSigner, No APK Signature Scheme v3 signature in package");
                            } catch (n unused2) {
                                m mVar2 = f.a.get(str).get(1896449818);
                                if (mVar2 != null) {
                                    o oVar2 = new o(a(b.a(randomAccessFile, mVar2).a));
                                    try {
                                        randomAccessFile.close();
                                    } catch (Exception unused3) {
                                    }
                                    return oVar2;
                                }
                                throw new n("findVerifiedSigner, No APK Signature Scheme v2 signature in package");
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.b.pan24.g.d", "a", "java/lang/Exception", ProfileManager.VERSION);
                                throw new q(4, O.C("Failed to collect certificates from ", str, " using APK Signature Scheme v3"), e);
                            }
                        } catch (n unused4) {
                            o oVarA = a.a(str);
                            try {
                                randomAccessFile.close();
                            } catch (Exception unused5) {
                            }
                            return oVarA;
                        } catch (Exception e2) {
                            CatcherTrace.reportThrowable(e2, "c.b.pan24.g.d", "a", "java/lang/Exception", ProfileManager.VERSION);
                            throw new q(4, O.C("Failed to collect certificates from ", str, " using APK Signature Scheme v2"), e2);
                        }
                    } catch (Exception e3) {
                        CatcherTrace.reportThrowable(e3, "c.b.pan24.g.d", "a", "java/lang/Exception", ProfileManager.VERSION);
                        throw new q(4, O.C("Failed to collect certificates from ", str, " when findSignatureInfo at once"), e3);
                    }
                } finally {
                }
            } catch (Throwable th) {
                throw th;
            }
        } catch (Exception unused6) {
            throw new q(6, "failed to read apk file, minSignatureSchemeVersion : 1, apkPath : ".concat(String.valueOf(str)));
        }
    }
}
