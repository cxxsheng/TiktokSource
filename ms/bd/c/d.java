package ms.bd.c;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import com.GlobalProxyLancet;
import java.io.Closeable;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Enumeration;
import java.util.HashSet;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import ms.bd.c.g1;

/* loaded from: classes41.dex */
public final class d implements g1.a {

    public static class a {
        public ZipFile a;
        public ZipEntry b;

        public a(ZipFile zipFile, ZipEntry zipEntry) {
            this.a = zipFile;
            this.b = zipEntry;
        }
    }

    public static void a(Closeable closeable) throws IOException {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (IOException unused) {
            }
        }
    }

    public static String[] a(Context context, String str) throws IOException {
        String[] strArr;
        Pattern patternCom_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("lib" + File.separatorChar + "([^\\" + File.separatorChar + "]*)" + File.separatorChar + str);
        HashSet hashSet = new HashSet();
        ApplicationInfo applicationInfo = context.getApplicationInfo();
        String[] strArr2 = applicationInfo.splitSourceDirs;
        if (strArr2 != null && strArr2.length != 0) {
            strArr = new String[strArr2.length + 1];
            strArr[0] = applicationInfo.sourceDir;
            System.arraycopy(strArr2, 0, strArr, 1, strArr2.length);
        } else {
            strArr = new String[]{applicationInfo.sourceDir};
        }
        ZipFile zipFile = null;
        for (String str2 : strArr) {
            try {
                ZipFile zipFile2 = new ZipFile(new File(str2), 1);
                Enumeration<? extends ZipEntry> enumerationEntries = zipFile2.entries();
                while (enumerationEntries.hasMoreElements()) {
                    Matcher matcher = patternCom_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile.matcher(enumerationEntries.nextElement().getName());
                    if (matcher.matches()) {
                        hashSet.add(matcher.group(1));
                    }
                }
                zipFile = zipFile2;
            } catch (IOException unused) {
            }
        }
        if (zipFile != null) {
            try {
                zipFile.close();
            } catch (IOException unused2) {
            }
        }
        return (String[]) hashSet.toArray(new String[hashSet.size()]);
    }

    /* JADX WARN: Code restructure failed: missing block: B:33:?, code lost:
    
        continue;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static ms.bd.c.d.a a(android.content.Context r13, java.lang.String[] r14, java.lang.String r15, ms.bd.c.i1 r16) throws java.io.IOException {
        /*
            android.content.pm.ApplicationInfo r3 = r13.getApplicationInfo()
            java.lang.String[] r2 = r3.splitSourceDirs
            r1 = 0
            r10 = 1
            if (r2 == 0) goto L83
            int r0 = r2.length
            if (r0 == 0) goto L83
            int r0 = r2.length
            int r0 = r0 + 1
            java.lang.String[] r9 = new java.lang.String[r0]
            java.lang.String r0 = r3.sourceDir
            r9[r1] = r0
            int r0 = r2.length
            java.lang.System.arraycopy(r2, r1, r9, r10, r0)
        L1a:
            int r11 = r9.length
            r8 = 0
        L1c:
            r0 = 0
            if (r8 >= r11) goto L8a
            r7 = r9[r8]
            r0 = 0
        L22:
            int r2 = r0 + 1
            r6 = 5
            if (r0 >= r6) goto L80
            java.util.zip.ZipFile r5 = new java.util.zip.ZipFile     // Catch: java.io.IOException -> L7e
            java.io.File r0 = new java.io.File     // Catch: java.io.IOException -> L7e
            r0.<init>(r7)     // Catch: java.io.IOException -> L7e
            r5.<init>(r0, r10)     // Catch: java.io.IOException -> L7e
            r0 = 0
        L32:
            int r13 = r0 + 1
            if (r0 >= r6) goto L7a
            int r4 = r14.length
            r3 = 0
        L38:
            if (r3 >= r4) goto L78
            r12 = r14[r3]
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r0 = "lib"
            r2.<init>(r0)
            char r0 = java.io.File.separatorChar
            r2.append(r0)
            r2.append(r12)
            char r0 = java.io.File.separatorChar
            r2.append(r0)
            r2.append(r15)
            java.lang.String r12 = r2.toString()
            r0 = 2
            java.lang.Object[] r2 = new java.lang.Object[r0]
            r2[r1] = r12
            r2[r10] = r7
            r16.getClass()
            java.util.Locale r1 = java.util.Locale.US
            java.lang.String r0 = "Looking for %s in APK %s..."
            java.lang.String.format(r1, r0, r2)
            java.util.zip.ZipEntry r1 = r5.getEntry(r12)
            if (r1 == 0) goto L74
            ms.bd.c.d$a r0 = new ms.bd.c.d$a
            r0.<init>(r5, r1)
            return r0
        L74:
            int r3 = r3 + 1
            r1 = 0
            goto L38
        L78:
            r0 = r13
            goto L32
        L7a:
            r5.close()     // Catch: java.io.IOException -> L80
            goto L80
        L7e:
            r0 = r2
            goto L22
        L80:
            int r8 = r8 + 1
            goto L1c
        L83:
            java.lang.String[] r9 = new java.lang.String[r10]
            java.lang.String r0 = r3.sourceDir
            r9[r1] = r0
            goto L1a
        L8a:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: ms.bd.c.d.a(android.content.Context, java.lang.String[], java.lang.String, ms.bd.c.i1):ms.bd.c.d$a");
    }

    public final void a(Context context, String[] strArr, String str, File file, i1 i1Var) throws IOException {
        String[] strArrA;
        InputStream inputStream;
        FileOutputStream fileOutputStream;
        FileOutputStream fileOutputStream2 = null;
        try {
            a aVarA = a(context, strArr, str, i1Var);
            try {
                if (aVarA != null) {
                    int i = 0;
                    while (true) {
                        int i2 = i + 1;
                        if (i < 5) {
                            i1Var.getClass();
                            String.format(Locale.US, "Found %s! Extracting...", str);
                            try {
                                if (file.exists() || file.createNewFile()) {
                                    try {
                                        inputStream = aVarA.a.getInputStream(aVarA.b);
                                        try {
                                            fileOutputStream = new FileOutputStream(file);
                                            try {
                                                byte[] bArr = new byte[4096];
                                                long j = 0;
                                                while (true) {
                                                    int i3 = inputStream.read(bArr);
                                                    if (i3 == -1) {
                                                        break;
                                                    }
                                                    fileOutputStream.write(bArr, 0, i3);
                                                    j += i3;
                                                }
                                                fileOutputStream.flush();
                                                fileOutputStream.getFD().sync();
                                                if (j != file.length()) {
                                                    a(inputStream);
                                                    a(fileOutputStream);
                                                } else {
                                                    a(inputStream);
                                                    a(fileOutputStream);
                                                    file.setReadable(true, false);
                                                    file.setExecutable(true, false);
                                                    file.setWritable(true);
                                                    try {
                                                        ZipFile zipFile = aVarA.a;
                                                        if (zipFile != null) {
                                                            zipFile.close();
                                                            return;
                                                        }
                                                        return;
                                                    } catch (IOException unused) {
                                                        return;
                                                    }
                                                }
                                            } catch (FileNotFoundException | IOException unused2) {
                                                a(inputStream);
                                                a(fileOutputStream);
                                                i = i2;
                                            } catch (Throwable th) {
                                                th = th;
                                                fileOutputStream2 = fileOutputStream;
                                                a(inputStream);
                                                a(fileOutputStream2);
                                                throw th;
                                            }
                                        } catch (FileNotFoundException | IOException unused3) {
                                            fileOutputStream = null;
                                            a(inputStream);
                                            a(fileOutputStream);
                                            i = i2;
                                        } catch (Throwable th2) {
                                            th = th2;
                                        }
                                    } catch (FileNotFoundException | IOException unused4) {
                                        inputStream = null;
                                    } catch (Throwable th3) {
                                        th = th3;
                                        inputStream = null;
                                    }
                                }
                            } catch (IOException unused5) {
                            }
                            i = i2;
                        } else {
                            i1Var.getClass();
                            try {
                                ZipFile zipFile2 = aVarA.a;
                                if (zipFile2 != null) {
                                    zipFile2.close();
                                    return;
                                }
                                return;
                            } catch (IOException unused6) {
                                return;
                            }
                        }
                    }
                } else {
                    try {
                        strArrA = a(context, str);
                    } catch (Exception e) {
                        strArrA = new String[]{e.toString()};
                    }
                    throw new x0(str, strArr, strArrA);
                }
            } finally {
            }
        } catch (Throwable th4) {
            throw th4;
        }
    }
}
