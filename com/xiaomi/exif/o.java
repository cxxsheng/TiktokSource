package com.xiaomi.exif;

import X.C1A32;
import X.C21742819wN;
import X.C2376001Hsx;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.adobe.xmp.XMPException;
import com.xiaomi.livephoto.MiLivePhotoInfo;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes41.dex */
public abstract class o {
    public static final /* synthetic */ int a = 0;

    public static MiLivePhotoInfo b(InputStream inputStream) throws IOException {
        try {
            C1A32 c1a32A = a(inputStream);
            if (c1a32A == null) {
                return null;
            }
            return a(c1a32A);
        } catch (Exception e) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return null;
        } finally {
            a((Closeable) inputStream);
        }
    }

    public static List a(ArrayList arrayList, C1A32 c1a32) {
        boolean zEquals;
        ArrayList arrayList2 = null;
        if (arrayList != null) {
            if (arrayList.size() > 1) {
                try {
                    C2376001Hsx c2376001Hsx = new C2376001Hsx();
                    c2376001Hsx.LJI(64, true);
                    c2376001Hsx.LJI(16, true);
                    byte[] bArrLIZ = C21742819wN.LIZ(c1a32, c2376001Hsx);
                    if (bArrLIZ.length > 65502) {
                        return null;
                    }
                    int length = bArrLIZ.length;
                    byte[] bArr = new byte[length + 29];
                    System.arraycopy("http://ns.adobe.com/xap/1.0/\u0000".getBytes(), 0, bArr, 0, 29);
                    System.arraycopy(bArrLIZ, 0, bArr, 29, bArrLIZ.length);
                    n nVar = new n();
                    nVar.a = 225;
                    nVar.b = length + 31;
                    nVar.c = bArr;
                    for (int i = 0; i < arrayList.size(); i++) {
                        if (((n) arrayList.get(i)).a == 225) {
                            byte[] bArr2 = ((n) arrayList.get(i)).c;
                            if (bArr2.length < 29) {
                                zEquals = false;
                            } else {
                                byte[] bArr3 = new byte[29];
                                System.arraycopy(bArr2, 0, bArr3, 0, 29);
                                zEquals = new String(bArr3, StandardCharsets.UTF_8).equals("http://ns.adobe.com/xap/1.0/\u0000");
                            }
                            if (zEquals) {
                                arrayList.set(i, nVar);
                                return arrayList;
                            }
                        }
                    }
                    arrayList2 = new ArrayList();
                    int i2 = ((n) arrayList.get(0)).a != 225 ? 0 : 1;
                    arrayList2.addAll(arrayList.subList(0, i2));
                    arrayList2.add(nVar);
                    arrayList2.addAll(arrayList.subList(i2, arrayList.size()));
                } catch (XMPException unused) {
                }
            }
        }
        return arrayList2;
    }

    public static void a(Closeable closeable) throws IOException {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (IOException e) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0024, code lost:
    
        r3 = r6.c;
        r2 = r3.length - 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0028, code lost:
    
        if (r2 < 1) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x002e, code lost:
    
        if (r3[r2] != 62) goto L36;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0036, code lost:
    
        if (r3[r2 - 1] == 63) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0038, code lost:
    
        r2 = r2 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x003a, code lost:
    
        r2 = r2 - 29;
        r1 = new byte[r2];
        java.lang.System.arraycopy(r6.c, 29, r1, 0, r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0043, code lost:
    
        r2 = r2 - 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0046, code lost:
    
        r2 = r3.length;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x005b, code lost:
    
        r0 = X.C21742819wN.LIZ;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0061, code lost:
    
        return X.C2375891Hsm.LIZIZ(r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0062, code lost:
    
        return null;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static X.C1A32 a(java.io.InputStream r8) throws java.io.IOException {
        /*
            r7 = 1
            java.util.ArrayList r0 = a(r8, r7)
            r8 = 0
            if (r0 != 0) goto L9
            return r8
        L9:
            java.util.Iterator r3 = r0.iterator()
        Ld:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L62
            java.lang.Object r6 = r3.next()
            com.xiaomi.exif.n r6 = (com.xiaomi.exif.n) r6
            byte[] r1 = r6.c
            int r0 = r1.length
            r5 = 0
            r4 = 29
            if (r0 >= r4) goto L48
            r0 = 0
        L22:
            if (r0 == 0) goto Ld
            byte[] r3 = r6.c
            int r2 = r3.length
            int r2 = r2 - r7
        L28:
            if (r2 < r7) goto L46
            r1 = r3[r2]
            r0 = 62
            if (r1 != r0) goto L43
            int r0 = r2 + (-1)
            r1 = r3[r0]
            r0 = 63
            if (r1 == r0) goto L43
            int r2 = r2 + 1
        L3a:
            int r2 = r2 - r4
            byte[] r1 = new byte[r2]
            byte[] r0 = r6.c
            java.lang.System.arraycopy(r0, r4, r1, r5, r2)
            goto L5b
        L43:
            int r2 = r2 + (-1)
            goto L28
        L46:
            int r2 = r3.length
            goto L3a
        L48:
            byte[] r2 = new byte[r4]
            java.lang.System.arraycopy(r1, r5, r2, r5, r4)
            java.lang.String r1 = new java.lang.String
            java.nio.charset.Charset r0 = java.nio.charset.StandardCharsets.UTF_8
            r1.<init>(r2, r0)
            java.lang.String r0 = "http://ns.adobe.com/xap/1.0/\u0000"
            boolean r0 = r1.equals(r0)
            goto L22
        L5b:
            X.1Hsq r0 = X.C21742819wN.LIZ     // Catch: com.adobe.xmp.XMPException -> L62
            X.1Hse r0 = X.C2375891Hsm.LIZIZ(r1)     // Catch: com.adobe.xmp.XMPException -> L62
            return r0
        L62:
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xiaomi.exif.o.a(java.io.InputStream):X.1A32");
    }

    public static MiLivePhotoInfo a(String str) throws Throwable {
        FileInputStream fileInputStream;
        FileInputStream fileInputStream2 = null;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            fileInputStream = new FileInputStream(new File(str));
            try {
                C1A32 c1a32A = a((InputStream) fileInputStream);
                if (c1a32A == null) {
                    a((Closeable) fileInputStream);
                    return null;
                }
                MiLivePhotoInfo miLivePhotoInfoA = a(c1a32A);
                a((Closeable) fileInputStream);
                return miLivePhotoInfoA;
            } catch (Exception e) {
                e = e;
                try {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    a((Closeable) fileInputStream);
                    return null;
                } catch (Throwable th) {
                    th = th;
                    fileInputStream2 = fileInputStream;
                    fileInputStream = fileInputStream2;
                    a((Closeable) fileInputStream);
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
                a((Closeable) fileInputStream);
                throw th;
            }
        } catch (Exception e2) {
            e = e2;
            fileInputStream = null;
        } catch (Throwable th3) {
            th = th3;
            fileInputStream = fileInputStream2;
            a((Closeable) fileInputStream);
            throw th;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0075 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x003c A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.xiaomi.livephoto.MiLivePhotoInfo a(X.C1A32 r12) throws java.lang.NumberFormatException {
        /*
            com.xiaomi.livephoto.MiLivePhotoInfo r2 = new com.xiaomi.livephoto.MiLivePhotoInfo
            r2.<init>()
            java.lang.String r0 = "MicroVideo"
            java.lang.Integer r10 = r12.LJJLIIIJJIZ(r0)
            java.lang.String r0 = "MicroVideoOffset"
            java.lang.Integer r11 = r12.LJJLIIIJJIZ(r0)
            java.lang.String r0 = "MicroVideoVersion"
            java.lang.Integer r9 = r12.LJJLIIIJJIZ(r0)
            java.lang.String r0 = "MicroVideoPresentationTimestampUs"
            java.lang.Long r8 = r12.LJIILJJIL(r0)
            if (r11 == 0) goto L25
            int r0 = r11.intValue()
            if (r0 != 0) goto L89
        L25:
            java.lang.String r6 = "MotionPhoto"
            java.lang.Integer r10 = r12.LJJLIIIJJIZ(r6)
            java.lang.String r0 = "MotionPhotoVersion"
            java.lang.Integer r9 = r12.LJJLIIIJJIZ(r0)
            java.lang.String r0 = "MotionPhotoPresentationTimestampUs"
            java.lang.Long r8 = r12.LJIILJJIL(r0)
            X.1Hsh r7 = r12.iterator()
            r5 = 0
        L3c:
            boolean r0 = r7.hasNext()
            if (r0 == 0) goto L89
            java.lang.Object r4 = r7.next()
            X.19wM r4 = (X.InterfaceC21742719wM) r4
            java.lang.String r0 = r4.getValue()
            r3 = 1
            if (r0 == 0) goto Lac
            java.lang.String r1 = r4.getPath()
            java.lang.String r0 = "Item:Semantic"
            boolean r0 = r1.contains(r0)
            if (r0 == 0) goto Lac
            java.lang.String r0 = r4.getValue()
            r0.toString()
            boolean r0 = r0.contains(r6)
            if (r0 == 0) goto Lac
            r5 = 1
        L69:
            java.lang.String r1 = r4.getPath()
            java.lang.String r0 = "Item:Length"
            boolean r0 = r1.contains(r0)
            if (r0 == 0) goto L3c
            java.lang.String r0 = r4.getValue()
            r0.toString()
            int r0 = java.lang.Integer.parseInt(r0)
            r2.setMotionPhotoVersion(r3)
            if (r0 <= 0) goto L89
            java.lang.Integer r11 = java.lang.Integer.valueOf(r0)
        L89:
            int r0 = r11.intValue()
            if (r0 <= 0) goto Laf
            int r0 = r10.intValue()
            r2.setType(r0)
            int r0 = r9.intValue()
            r2.setVersion(r0)
            int r0 = r11.intValue()
            r2.setVideoOffset(r0)
            long r0 = r8.longValue()
            r2.setVideoPresentationTimestampUs(r0)
            return r2
        Lac:
            if (r5 == 0) goto L3c
            goto L69
        Laf:
            r0 = 0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xiaomi.exif.o.a(X.1A32):com.xiaomi.livephoto.MiLivePhotoInfo");
    }

    public static void a(FileOutputStream fileOutputStream, List list) throws IOException {
        fileOutputStream.write(255);
        fileOutputStream.write(216);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            n nVar = (n) it.next();
            fileOutputStream.write(255);
            fileOutputStream.write(nVar.a);
            int i = nVar.b;
            if (i > 0) {
                fileOutputStream.write(i >> 8);
                fileOutputStream.write(i & 255);
            }
            fileOutputStream.write(nVar.c);
        }
    }

    public static void a(String str, C1A32 c1a32) throws Throwable {
        FileOutputStream fileOutputStream;
        new ArrayList();
        try {
            List listA = a(a((InputStream) new FileInputStream(str), false), c1a32);
            if (listA == null) {
                return;
            }
            FileOutputStream fileOutputStream2 = null;
            try {
                try {
                    fileOutputStream = new FileOutputStream(str);
                } catch (IOException e) {
                    e = e;
                }
            } catch (Throwable th) {
                th = th;
                fileOutputStream = fileOutputStream2;
            }
            try {
                a(fileOutputStream, listA);
                a(fileOutputStream);
            } catch (IOException e2) {
                e = e2;
                fileOutputStream2 = fileOutputStream;
                e.toString();
                a(fileOutputStream2);
            } catch (Throwable th2) {
                th = th2;
                a(fileOutputStream);
                throw th;
            }
        } catch (FileNotFoundException unused) {
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0034, code lost:
    
        if (r10 != false) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0069, code lost:
    
        r2 = new com.xiaomi.exif.n();
        r2.a = r6;
        r2.b = -1;
        r1 = r9.available();
        r0 = new byte[r1];
        r2.c = r0;
        r9.read(r0, 0, r1);
        r3.add(r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0083, code lost:
    
        return r3;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.util.ArrayList a(java.io.InputStream r9, boolean r10) throws java.io.IOException {
        /*
            r8 = 0
            int r0 = r9.read()     // Catch: java.io.IOException -> L90 java.lang.Throwable -> La4
            r5 = 255(0xff, float:3.57E-43)
            if (r0 != r5) goto L8c
            int r1 = r9.read()     // Catch: java.io.IOException -> L90 java.lang.Throwable -> La4
            r0 = 216(0xd8, float:3.03E-43)
            if (r1 != r0) goto L8c
            java.util.ArrayList r3 = new java.util.ArrayList     // Catch: java.io.IOException -> L90 java.lang.Throwable -> La4
            r3.<init>()     // Catch: java.io.IOException -> L90 java.lang.Throwable -> La4
        L16:
            int r0 = r9.read()     // Catch: java.io.IOException -> L90 java.lang.Throwable -> La4
            r7 = -1
            if (r0 == r7) goto L88
            if (r0 == r5) goto L23
            a(r9)
            return r8
        L23:
            int r6 = r9.read()     // Catch: java.io.IOException -> L90 java.lang.Throwable -> La4
            if (r6 == r5) goto L23
            if (r6 != r7) goto L2f
            a(r9)
            return r8
        L2f:
            r0 = 218(0xda, float:3.05E-43)
            r4 = 0
            if (r6 != r0) goto L37
            if (r10 != 0) goto L80
            goto L69
        L37:
            int r1 = r9.read()     // Catch: java.io.IOException -> L90 java.lang.Throwable -> La4
            int r0 = r9.read()     // Catch: java.io.IOException -> L90 java.lang.Throwable -> La4
            if (r1 == r7) goto L84
            if (r0 == r7) goto L84
            int r1 = r1 << 8
            r1 = r1 | r0
            if (r10 == 0) goto L53
            r0 = 225(0xe1, float:3.15E-43)
            if (r6 == r0) goto L53
            int r0 = r1 + (-2)
            long r0 = (long) r0     // Catch: java.io.IOException -> L90 java.lang.Throwable -> La4
            r9.skip(r0)     // Catch: java.io.IOException -> L90 java.lang.Throwable -> La4
            goto L16
        L53:
            com.xiaomi.exif.n r2 = new com.xiaomi.exif.n     // Catch: java.io.IOException -> L90 java.lang.Throwable -> La4
            r2.<init>()     // Catch: java.io.IOException -> L90 java.lang.Throwable -> La4
            r2.a = r6     // Catch: java.io.IOException -> L90 java.lang.Throwable -> La4
            r2.b = r1     // Catch: java.io.IOException -> L90 java.lang.Throwable -> La4
            int r1 = r1 + (-2)
            byte[] r0 = new byte[r1]     // Catch: java.io.IOException -> L90 java.lang.Throwable -> La4
            r2.c = r0     // Catch: java.io.IOException -> L90 java.lang.Throwable -> La4
            r9.read(r0, r4, r1)     // Catch: java.io.IOException -> L90 java.lang.Throwable -> La4
            r3.add(r2)     // Catch: java.io.IOException -> L90 java.lang.Throwable -> La4
            goto L16
        L69:
            com.xiaomi.exif.n r2 = new com.xiaomi.exif.n     // Catch: java.io.IOException -> L90 java.lang.Throwable -> La4
            r2.<init>()     // Catch: java.io.IOException -> L90 java.lang.Throwable -> La4
            r2.a = r6     // Catch: java.io.IOException -> L90 java.lang.Throwable -> La4
            r2.b = r7     // Catch: java.io.IOException -> L90 java.lang.Throwable -> La4
            int r1 = r9.available()     // Catch: java.io.IOException -> L90 java.lang.Throwable -> La4
            byte[] r0 = new byte[r1]     // Catch: java.io.IOException -> L90 java.lang.Throwable -> La4
            r2.c = r0     // Catch: java.io.IOException -> L90 java.lang.Throwable -> La4
            r9.read(r0, r4, r1)     // Catch: java.io.IOException -> L90 java.lang.Throwable -> La4
            r3.add(r2)     // Catch: java.io.IOException -> L90 java.lang.Throwable -> La4
        L80:
            a(r9)
            return r3
        L84:
            a(r9)
            return r8
        L88:
            a(r9)
            return r3
        L8c:
            a(r9)
            return r8
        L90:
            r2 = move-exception
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()     // Catch: java.lang.Throwable -> La4
            java.lang.String r0 = "Could not parse file: "
            r1.append(r0)     // Catch: java.lang.Throwable -> La4
            r1.append(r2)     // Catch: java.lang.Throwable -> La4
            com.bytedance.memoryx.StringBuilderCache.release(r1)     // Catch: java.lang.Throwable -> La4
            a(r9)
            return r8
        La4:
            r0 = move-exception
            a(r9)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xiaomi.exif.o.a(java.io.InputStream, boolean):java.util.ArrayList");
    }
}
