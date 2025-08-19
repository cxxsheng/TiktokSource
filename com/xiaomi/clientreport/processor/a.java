package com.xiaomi.clientreport.processor;

import android.content.Context;
import android.text.TextUtils;
import android.util.Base64;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.xiaomi.clientreport.data.EventClientReport;
import com.xiaomi.mipush.sdk.Constants;
import com.xiaomi.push.ba;
import com.xiaomi.push.bk;
import com.xiaomi.push.h;
import com.xiaomi.push.v;
import com.xiaomi.push.x;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.channels.FileLock;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import javax.crypto.BadPaddingException;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;

/* loaded from: classes3.dex */
public class a implements IEventProcessor {
    public Context a;

    /* renamed from: a, reason: collision with other field name */
    public HashMap<String, ArrayList<com.xiaomi.clientreport.data.a>> f122a;

    @Override // com.xiaomi.clientreport.processor.d
    public void b() throws Throwable {
        HashMap<String, ArrayList<com.xiaomi.clientreport.data.a>> map = this.f122a;
        if (map == null) {
            return;
        }
        if (map.size() > 0) {
            Iterator<String> it = this.f122a.keySet().iterator();
            while (it.hasNext()) {
                ArrayList<com.xiaomi.clientreport.data.a> arrayList = this.f122a.get(it.next());
                if (arrayList != null && arrayList.size() > 0) {
                    com.xiaomi.clientreport.data.a[] aVarArr = new com.xiaomi.clientreport.data.a[arrayList.size()];
                    arrayList.toArray(aVarArr);
                    m1132a(aVarArr);
                }
            }
        }
        this.f122a.clear();
    }

    /* JADX WARN: Removed duplicated region for block: B:56:0x00fc A[PHI: r10 r11 r12
      0x00fc: PHI (r10v8 java.io.File) = (r10v3 java.io.File), (r10v1 java.io.File), (r10v1 java.io.File) binds: [B:50:0x00f0, B:24:0x0081, B:55:0x00fa] A[DONT_GENERATE, DONT_INLINE]
      0x00fc: PHI (r11v10 java.nio.channels.FileLock) = (r11v3 java.nio.channels.FileLock), (r11v1 java.nio.channels.FileLock), (r11v1 java.nio.channels.FileLock) binds: [B:50:0x00f0, B:24:0x0081, B:55:0x00fa] A[DONT_GENERATE, DONT_INLINE]
      0x00fc: PHI (r12v10 java.io.RandomAccessFile) = (r12v3 java.io.RandomAccessFile), (r12v1 java.io.RandomAccessFile), (r12v1 java.io.RandomAccessFile) binds: [B:50:0x00f0, B:24:0x0081, B:55:0x00fa] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.xiaomi.clientreport.processor.c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void a() throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 292
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xiaomi.clientreport.processor.a.a():void");
    }

    public void a(Context context) {
        this.a = context;
    }

    @Override // com.xiaomi.clientreport.processor.IEventProcessor
    public void setEventMap(HashMap<String, ArrayList<com.xiaomi.clientreport.data.a>> map) {
        this.f122a = map;
    }

    public a(Context context) {
        a(context);
    }

    public static String a(com.xiaomi.clientreport.data.a aVar) {
        return String.valueOf(aVar.production);
    }

    public void a(List<String> list) {
        bk.a(this.a, list);
    }

    /* renamed from: a, reason: collision with other method in class */
    public void m1132a(com.xiaomi.clientreport.data.a[] aVarArr) throws Throwable {
        if (aVarArr == null || aVarArr.length == 0 || aVarArr[0] == null) {
            com.xiaomi.channel.commonutils.logger.b.m1119a("event data write to cache file failed because data null");
            return;
        }
        do {
            aVarArr = a(aVarArr);
            if (aVarArr == null || aVarArr.length <= 0) {
                return;
            }
        } while (aVarArr[0] != null);
    }

    @Override // com.xiaomi.clientreport.processor.d
    /* renamed from: a, reason: collision with other method in class */
    public void mo1131a(com.xiaomi.clientreport.data.a aVar) {
        if (!(aVar instanceof EventClientReport) || this.f122a == null) {
            return;
        }
        String strA = a(aVar);
        ArrayList<com.xiaomi.clientreport.data.a> arrayList = this.f122a.get(strA);
        if (arrayList == null) {
            arrayList = new ArrayList<>();
        }
        arrayList.add(aVar);
        this.f122a.put(strA, arrayList);
    }

    @Override // com.xiaomi.clientreport.processor.IEventProcessor
    public String bytesToString(byte[] bArr) {
        byte[] bArrA;
        if (bArr != null && bArr.length >= 1) {
            if (!com.xiaomi.clientreport.manager.a.a(this.a).m1128a().isEventEncrypted()) {
                return ba.b(bArr);
            }
            String strA = bk.a(this.a);
            if (!TextUtils.isEmpty(strA) && (bArrA = bk.a(strA)) != null && bArrA.length > 0) {
                try {
                    return ba.b(Base64.decode(h.a(bArrA, bArr), 2));
                } catch (InvalidAlgorithmParameterException e) {
                    com.xiaomi.channel.commonutils.logger.b.a(e);
                } catch (InvalidKeyException e2) {
                    com.xiaomi.channel.commonutils.logger.b.a(e2);
                    return null;
                } catch (NoSuchAlgorithmException e3) {
                    com.xiaomi.channel.commonutils.logger.b.a(e3);
                    return null;
                } catch (BadPaddingException e4) {
                    com.xiaomi.channel.commonutils.logger.b.a(e4);
                    return null;
                } catch (IllegalBlockSizeException e5) {
                    com.xiaomi.channel.commonutils.logger.b.a(e5);
                    return null;
                } catch (NoSuchPaddingException e6) {
                    com.xiaomi.channel.commonutils.logger.b.a(e6);
                    return null;
                }
            }
        }
        return null;
    }

    @Override // com.xiaomi.clientreport.processor.IEventProcessor
    public byte[] stringToBytes(String str) {
        byte[] bArrA;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        if (!com.xiaomi.clientreport.manager.a.a(this.a).m1128a().isEventEncrypted()) {
            return ba.m1252a(str);
        }
        String strA = bk.a(this.a);
        byte[] bArrM1252a = ba.m1252a(str);
        if (!TextUtils.isEmpty(strA) && bArrM1252a != null && bArrM1252a.length > 1 && (bArrA = bk.a(strA)) != null) {
            try {
                if (bArrA.length > 1) {
                    return h.b(bArrA, Base64.encode(bArrM1252a, 2));
                }
            } catch (Exception e) {
                com.xiaomi.channel.commonutils.logger.b.a(e);
            }
        }
        return null;
    }

    private com.xiaomi.clientreport.data.a[] a(com.xiaomi.clientreport.data.a[] aVarArr) throws Throwable {
        FileLock fileLockLock;
        RandomAccessFile randomAccessFile;
        BufferedOutputStream bufferedOutputStream;
        String strB = b(aVarArr[0]);
        BufferedOutputStream bufferedOutputStream2 = null;
        if (TextUtils.isEmpty(strB)) {
            return null;
        }
        try {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(strB);
            sb.append(".lock");
            File file = new File(StringBuilderCache.release(sb));
            v.m1844a(file);
            randomAccessFile = new RandomAccessFile(file, "rw");
            try {
                fileLockLock = randomAccessFile.getChannel().lock();
            } catch (Exception e) {
                e = e;
                fileLockLock = null;
                bufferedOutputStream = null;
            } catch (Throwable th) {
                th = th;
                fileLockLock = null;
            }
        } catch (Exception e2) {
            e = e2;
            fileLockLock = null;
            randomAccessFile = null;
            bufferedOutputStream = null;
        } catch (Throwable th2) {
            th = th2;
            fileLockLock = null;
            randomAccessFile = null;
        }
        try {
            bufferedOutputStream = new BufferedOutputStream(new FileOutputStream(new File(strB), true));
            try {
                try {
                    int i = 0;
                    for (com.xiaomi.clientreport.data.a aVar : aVarArr) {
                        if (aVar != null) {
                            byte[] bArrStringToBytes = stringToBytes(aVar.toJsonString());
                            if (bArrStringToBytes != null && bArrStringToBytes.length >= 1 && bArrStringToBytes.length <= 4096) {
                                if (!bk.m1259a(this.a, strB)) {
                                    int length = aVarArr.length - i;
                                    com.xiaomi.clientreport.data.a[] aVarArr2 = new com.xiaomi.clientreport.data.a[length];
                                    System.arraycopy(aVarArr, i, aVarArr2, 0, length);
                                    v.a(bufferedOutputStream);
                                    a(randomAccessFile, fileLockLock);
                                    return aVarArr2;
                                }
                                bufferedOutputStream.write(x.a(-573785174));
                                bufferedOutputStream.write(x.a(bArrStringToBytes.length));
                                bufferedOutputStream.write(bArrStringToBytes);
                                bufferedOutputStream.flush();
                                i++;
                            } else {
                                com.xiaomi.channel.commonutils.logger.b.d("event data throw a invalid item ");
                            }
                        }
                    }
                } catch (Exception e3) {
                    e = e3;
                    com.xiaomi.channel.commonutils.logger.b.a("event data write to cache file failed cause exception", e);
                    v.a(bufferedOutputStream);
                    a(randomAccessFile, fileLockLock);
                    return null;
                }
            } catch (Throwable th3) {
                th = th3;
                bufferedOutputStream2 = bufferedOutputStream;
                v.a(bufferedOutputStream2);
                a(randomAccessFile, fileLockLock);
                throw th;
            }
        } catch (Exception e4) {
            e = e4;
            bufferedOutputStream = null;
        } catch (Throwable th4) {
            th = th4;
            v.a(bufferedOutputStream2);
            a(randomAccessFile, fileLockLock);
            throw th;
        }
        v.a(bufferedOutputStream);
        a(randomAccessFile, fileLockLock);
        return null;
    }

    private String b(com.xiaomi.clientreport.data.a aVar) {
        File file = new File(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(this.a), "event");
        String strA = a(aVar);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(file.getAbsolutePath());
        sb.append(File.separator);
        sb.append(strA);
        String strRelease = StringBuilderCache.release(sb);
        int i = 0;
        do {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(strRelease);
            sb2.append(i);
            String strRelease2 = StringBuilderCache.release(sb2);
            if (!bk.m1259a(this.a, strRelease2)) {
                i++;
            } else {
                return strRelease2;
            }
        } while (i < 100);
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x0068, code lost:
    
        com.xiaomi.channel.commonutils.logger.b.d("eventData read from cache file failed cause lengthBuffer < 1 || lengthBuffer > 4K");
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private java.util.List<java.lang.String> a(java.lang.String r10) throws java.lang.Throwable {
        /*
            r9 = this;
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
            r7 = 4
            byte[] r6 = new byte[r7]
            byte[] r5 = new byte[r7]
            r1 = 0
            java.io.FileInputStream r3 = new java.io.FileInputStream     // Catch: java.lang.Exception -> L77 java.lang.Throwable -> L7f
            java.io.File r0 = new java.io.File     // Catch: java.lang.Exception -> L77 java.lang.Throwable -> L7f
            r0.<init>(r10)     // Catch: java.lang.Exception -> L77 java.lang.Throwable -> L7f
            r3.<init>(r0)     // Catch: java.lang.Exception -> L77 java.lang.Throwable -> L7f
            goto L23
        L16:
            java.lang.String r1 = r9.bytesToString(r1)     // Catch: java.lang.Throwable -> L71 java.lang.Exception -> L74
            boolean r0 = android.text.TextUtils.isEmpty(r1)     // Catch: java.lang.Throwable -> L71 java.lang.Exception -> L74
            if (r0 != 0) goto L23
            r4.add(r1)     // Catch: java.lang.Throwable -> L71 java.lang.Exception -> L74
        L23:
            int r0 = r3.read(r6)     // Catch: java.lang.Throwable -> L71 java.lang.Exception -> L74
            r8 = -1
            if (r0 == r8) goto L6d
            java.lang.String r2 = "eventData read from cache file failed because magicNumber error"
            if (r0 == r7) goto L2f
            goto L5e
        L2f:
            int r1 = com.xiaomi.push.x.a(r6)     // Catch: java.lang.Throwable -> L71 java.lang.Exception -> L74
            r0 = -573785174(0xffffffffddccbbaa, float:-1.84407149E18)
            if (r1 == r0) goto L3c
            com.xiaomi.channel.commonutils.logger.b.d(r2)     // Catch: java.lang.Throwable -> L71 java.lang.Exception -> L74
            goto L6d
        L3c:
            int r0 = r3.read(r5)     // Catch: java.lang.Throwable -> L71 java.lang.Exception -> L74
            if (r0 == r8) goto L6d
            if (r0 == r7) goto L45
            goto L62
        L45:
            int r2 = com.xiaomi.push.x.a(r5)     // Catch: java.lang.Throwable -> L71 java.lang.Exception -> L74
            r0 = 1
            if (r2 < r0) goto L68
            r0 = 4096(0x1000, float:5.74E-42)
            if (r2 > r0) goto L68
            byte[] r1 = new byte[r2]     // Catch: java.lang.Throwable -> L71 java.lang.Exception -> L74
            int r0 = r3.read(r1)     // Catch: java.lang.Throwable -> L71 java.lang.Exception -> L74
            if (r0 == r2) goto L16
            java.lang.String r0 = "eventData read from cache file failed cause buffer size not equal length"
            com.xiaomi.channel.commonutils.logger.b.d(r0)     // Catch: java.lang.Throwable -> L71 java.lang.Exception -> L74
            goto L6d
        L5e:
            com.xiaomi.channel.commonutils.logger.b.d(r2)     // Catch: java.lang.Throwable -> L71 java.lang.Exception -> L74
            goto L6d
        L62:
            java.lang.String r0 = "eventData read from cache file failed cause lengthBuffer error"
            com.xiaomi.channel.commonutils.logger.b.d(r0)     // Catch: java.lang.Throwable -> L71 java.lang.Exception -> L74
            goto L6d
        L68:
            java.lang.String r0 = "eventData read from cache file failed cause lengthBuffer < 1 || lengthBuffer > 4K"
            com.xiaomi.channel.commonutils.logger.b.d(r0)     // Catch: java.lang.Throwable -> L71 java.lang.Exception -> L74
        L6d:
            com.xiaomi.push.v.a(r3)
            return r4
        L71:
            r0 = move-exception
            r1 = r3
            goto L80
        L74:
            r0 = move-exception
            r1 = r3
            goto L78
        L77:
            r0 = move-exception
        L78:
            com.xiaomi.channel.commonutils.logger.b.a(r0)     // Catch: java.lang.Throwable -> L7f
            com.xiaomi.push.v.a(r1)
            return r4
        L7f:
            r0 = move-exception
        L80:
            com.xiaomi.push.v.a(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xiaomi.clientreport.processor.a.a(java.lang.String):java.util.List");
    }

    private void a(String str, String str2) {
        com.xiaomi.clientreport.manager.a aVarA = com.xiaomi.clientreport.manager.a.a(this.a);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("24:");
        sb.append(str);
        sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
        sb.append(str2);
        EventClientReport eventClientReportA = aVarA.a(5001, StringBuilderCache.release(sb));
        ArrayList arrayList = new ArrayList();
        arrayList.add(eventClientReportA.toJsonString());
        a(arrayList);
    }

    private void a(RandomAccessFile randomAccessFile, FileLock fileLock) throws IOException {
        if (fileLock != null && fileLock.isValid()) {
            try {
                fileLock.release();
            } catch (IOException e) {
                com.xiaomi.channel.commonutils.logger.b.a(e);
            }
        }
        v.a(randomAccessFile);
    }
}
