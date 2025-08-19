package com.bytedance.pangle.g;

import O.O;
import android.content.pm.Signature;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.IOException;
import java.security.GeneralSecurityException;
import java.security.cert.Certificate;
import java.util.ArrayList;
import java.util.Enumeration;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicReference;
import java.util.jar.JarEntry;
import java.util.jar.JarFile;

/* loaded from: classes3.dex */
public final class a {
    public static final AtomicReference<byte[]> a = new AtomicReference<>();

    public static o a(String str) throws Throwable {
        JarFile jarFile;
        JarFile jarFile2 = null;
        try {
            try {
                jarFile = new JarFile(str);
            } catch (Throwable th) {
                th = th;
                if (0 == 0) {
                    throw th;
                }
            }
        } catch (IOException e) {
            e = e;
        } catch (RuntimeException e2) {
            e = e2;
        } catch (GeneralSecurityException e3) {
            e = e3;
        }
        try {
            ArrayList arrayList = new ArrayList();
            JarEntry jarEntry = jarFile.getJarEntry("AndroidManifest.xml");
            if (jarEntry != null) {
                Certificate[][] certificateArrA = a(jarFile, jarEntry);
                if (!com.bytedance.pangle.util.d.a(certificateArrA)) {
                    Signature[] signatureArrA = d.a(certificateArrA);
                    Enumeration<JarEntry> enumerationEntries = jarFile.entries();
                    while (enumerationEntries.hasMoreElements()) {
                        JarEntry jarEntryNextElement = enumerationEntries.nextElement();
                        if (!jarEntryNextElement.isDirectory()) {
                            String name = jarEntryNextElement.getName();
                            if (!name.startsWith("META-INF/") && !name.equals("AndroidManifest.xml")) {
                                arrayList.add(jarEntryNextElement);
                            }
                        }
                    }
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        JarEntry jarEntry2 = (JarEntry) it.next();
                        Certificate[][] certificateArrA2 = a(jarFile, jarEntry2);
                        if (!com.bytedance.pangle.util.d.a(certificateArrA2)) {
                            if (!o.a(signatureArrA, d.a(certificateArrA2))) {
                                throw new q(3, O.C("Package ", str, " has mismatched certificates at entry ", jarEntry2.getName()));
                            }
                        } else {
                            throw new q(4, O.C("Package ", str, " has no certificates at entry ", jarEntry2.getName()));
                        }
                    }
                    o oVar = new o(signatureArrA, 1, null, null, null);
                    try {
                        jarFile.close();
                    } catch (Exception unused) {
                    }
                    return oVar;
                }
                throw new q(4, O.C("Package ", str, " has no certificates at entry AndroidManifest.xml"));
            }
            throw new q(1, O.C("Package ", str, " has no manifest"));
        } catch (IOException e4) {
            e = e4;
            CatcherTrace.reportThrowable(e, "c.b.pan24.g.a", "a", "java/io/IOException", ProfileManager.VERSION);
            throw new q(4, "Failed to collect certificates from ".concat(String.valueOf(str)), e);
        } catch (RuntimeException e5) {
            e = e5;
            CatcherTrace.reportThrowable(e, "c.b.pan24.g.a", "a", "java/io/IOException", ProfileManager.VERSION);
            throw new q(4, "Failed to collect certificates from ".concat(String.valueOf(str)), e);
        } catch (GeneralSecurityException e6) {
            e = e6;
            CatcherTrace.reportThrowable(e, "c.b.pan24.g.a", "a", "java/security/GeneralSecurityException", ProfileManager.VERSION);
            throw new q(2, "Failed to collect certificates from ".concat(String.valueOf(str)), e);
        } catch (Throwable th2) {
            th = th2;
            jarFile2 = jarFile;
            try {
                jarFile2.close();
                throw th;
            } catch (Exception unused2) {
                throw th;
            }
        }
    }

    /* JADX WARN: Not initialized variable reg: 5, insn: 0x0065: MOVE (r1 I:??[OBJECT, ARRAY]) = (r5 I:??[OBJECT, ARRAY]) (LINE:33882213), block:B:25:0x0065 */
    /* JADX WARN: Removed duplicated region for block: B:36:0x006a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.security.cert.Certificate[][] a(java.util.jar.JarFile r6, java.util.jar.JarEntry r7) throws java.lang.Throwable {
        /*
            r1 = 0
            java.io.InputStream r5 = r6.getInputStream(r7)     // Catch: java.lang.RuntimeException -> L34 java.io.IOException -> L36 java.lang.Throwable -> L67
            java.util.concurrent.atomic.AtomicReference<byte[]> r0 = com.bytedance.pangle.g.a.a     // Catch: java.lang.RuntimeException -> L30 java.io.IOException -> L32 java.lang.Throwable -> L64
            java.lang.Object r3 = r0.getAndSet(r1)     // Catch: java.lang.RuntimeException -> L30 java.io.IOException -> L32 java.lang.Throwable -> L64
            byte[] r3 = (byte[]) r3     // Catch: java.lang.RuntimeException -> L30 java.io.IOException -> L32 java.lang.Throwable -> L64
            if (r3 != 0) goto L13
            r0 = 4096(0x1000, float:5.74E-42)
            byte[] r3 = new byte[r0]     // Catch: java.lang.RuntimeException -> L30 java.io.IOException -> L32 java.lang.Throwable -> L64
        L13:
            int r0 = r3.length     // Catch: java.lang.RuntimeException -> L30 java.io.IOException -> L32 java.lang.Throwable -> L64
            r2 = 0
            int r1 = r5.read(r3, r2, r0)     // Catch: java.lang.RuntimeException -> L30 java.io.IOException -> L32 java.lang.Throwable -> L64
            r0 = -1
            if (r1 != r0) goto L13
            java.util.concurrent.atomic.AtomicReference<byte[]> r0 = com.bytedance.pangle.g.a.a     // Catch: java.lang.RuntimeException -> L30 java.io.IOException -> L32 java.lang.Throwable -> L64
            r0.set(r3)     // Catch: java.lang.RuntimeException -> L30 java.io.IOException -> L32 java.lang.Throwable -> L64
            r0 = 1
            java.security.cert.Certificate[][] r1 = new java.security.cert.Certificate[r0][]     // Catch: java.lang.RuntimeException -> L30 java.io.IOException -> L32 java.lang.Throwable -> L64
            java.security.cert.Certificate[] r0 = r7.getCertificates()     // Catch: java.lang.RuntimeException -> L30 java.io.IOException -> L32 java.lang.Throwable -> L64
            r1[r2] = r0     // Catch: java.lang.RuntimeException -> L30 java.io.IOException -> L32 java.lang.Throwable -> L64
            r5.close()     // Catch: java.lang.Exception -> L2d java.lang.RuntimeException -> L2e
        L2d:
            return r1
        L2e:
            r0 = move-exception
            throw r0
        L30:
            r4 = move-exception
            goto L38
        L32:
            r4 = move-exception
            goto L38
        L34:
            r4 = move-exception
            goto L37
        L36:
            r4 = move-exception
        L37:
            r5 = r1
        L38:
            java.lang.String r3 = "c.b.pan24.g.a"
            java.lang.String r2 = "a"
            java.lang.String r1 = "java/io/IOException"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)     // Catch: java.lang.Throwable -> L64
            com.bytedance.pangle.g.q r2 = new com.bytedance.pangle.g.q     // Catch: java.lang.Throwable -> L64
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L64
            java.lang.String r0 = "Failed reading "
            r1.<init>(r0)     // Catch: java.lang.Throwable -> L64
            java.lang.String r0 = r7.getName()     // Catch: java.lang.Throwable -> L64
            r1.append(r0)     // Catch: java.lang.Throwable -> L64
            java.lang.String r0 = " in "
            r1.append(r0)     // Catch: java.lang.Throwable -> L64
            r1.append(r6)     // Catch: java.lang.Throwable -> L64
            java.lang.String r1 = r1.toString()     // Catch: java.lang.Throwable -> L64
            r0 = 5
            r2.<init>(r0, r1, r4)     // Catch: java.lang.Throwable -> L64
            throw r2     // Catch: java.lang.Throwable -> L64
        L64:
            r0 = move-exception
            r1 = r5
            goto L68
        L67:
            r0 = move-exception
        L68:
            if (r1 == 0) goto L70
            r1.close()     // Catch: java.lang.RuntimeException -> L6e java.lang.Exception -> L70
            throw r0
        L6e:
            r0 = move-exception
            throw r0
        L70:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.pangle.g.a.a(java.util.jar.JarFile, java.util.jar.JarEntry):java.security.cert.Certificate[][]");
    }
}
