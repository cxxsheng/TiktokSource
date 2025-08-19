package com.facebook.soloader;

import android.content.Context;
import android.os.StrictMode;
import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.facebook.soloader.SysUtil;
import com.xiaomi.mipush.sdk.Constants;
import java.io.File;
import java.io.IOException;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;

/* loaded from: classes41.dex */
public class DirectApkSoSource extends SoSource {
    public final File mApkFile;
    public final Set<String> mDirectApkLdPaths;
    public final Map<String, Set<String>> mLibsInApkMap;

    private String LdPathsToString() {
        StringBuilder sb = new StringBuilder("(");
        Iterator<String> it = this.mDirectApkLdPaths.iterator();
        while (it.hasNext()) {
            sb.append(it.next());
            sb.append(", ");
        }
        sb.append(')');
        return sb.toString();
    }

    @Override // com.facebook.soloader.SoSource
    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(getClass().getName());
        sb.append("[root = ");
        sb.append(LdPathsToString());
        sb.append(']');
        return StringBuilderCache.release(sb);
    }

    @Override // com.facebook.soloader.SoSource
    public File unpackLibrary(String str) {
        throw new UnsupportedOperationException("DirectAPKSoSource doesn't support unpackLibrary");
    }

    public DirectApkSoSource(File file) {
        this.mLibsInApkMap = new HashMap();
        this.mDirectApkLdPaths = getDirectApkLdPaths(SysUtil.getBaseName(file.getName()));
        this.mApkFile = file;
    }

    public DirectApkSoSource(Context context) {
        this.mLibsInApkMap = new HashMap();
        this.mDirectApkLdPaths = getDirectApkLdPaths("");
        this.mApkFile = new File(context.getApplicationInfo().sourceDir);
    }

    private synchronized boolean contains(String str) {
        Iterator<Set<String>> it = this.mLibsInApkMap.values().iterator();
        while (it.hasNext()) {
            if (it.next().contains(str)) {
                return true;
            }
        }
        return false;
    }

    public static Set<String> getDirectApkLdPaths(String str) throws NoSuchMethodException, SecurityException {
        HashSet hashSet = new HashSet();
        String classLoaderLdLoadLibrary = SysUtil.Api14Utils.getClassLoaderLdLoadLibrary();
        if (classLoaderLdLoadLibrary != null) {
            for (String str2 : classLoaderLdLoadLibrary.split(Constants.COLON_SEPARATOR)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(str);
                sb.append(".apk!/");
                if (str2.contains(StringBuilderCache.release(sb))) {
                    hashSet.add(str2);
                }
            }
        }
        return hashSet;
    }

    @Override // com.facebook.soloader.SoSource
    public void prepare(int i) throws IOException {
        int iIndexOf;
        int i2;
        String strSubstring = null;
        for (String str : this.mDirectApkLdPaths) {
            if (!TextUtils.isEmpty(str) && (iIndexOf = str.indexOf(33)) >= 0 && (i2 = iIndexOf + 2) < str.length()) {
                strSubstring = str.substring(i2);
            }
            if (!TextUtils.isEmpty(strSubstring)) {
                ZipFile zipFile = new ZipFile(this.mApkFile);
                try {
                    Enumeration<? extends ZipEntry> enumerationEntries = zipFile.entries();
                    while (enumerationEntries.hasMoreElements()) {
                        ZipEntry zipEntryNextElement = enumerationEntries.nextElement();
                        if (zipEntryNextElement != null && zipEntryNextElement.getName().startsWith(strSubstring) && zipEntryNextElement.getName().endsWith(".so") && zipEntryNextElement.getMethod() == 0) {
                            append(str, zipEntryNextElement.getName().substring(strSubstring.length() + 1));
                        }
                    }
                    zipFile.close();
                } catch (Throwable th) {
                    try {
                        zipFile.close();
                        throw th;
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                        throw th;
                    }
                }
            }
        }
    }

    public static String[] getDependencies(String str, ElfByteChannel elfByteChannel) {
        boolean z = SoLoader.SYSTRACE_LIBRARY_LOADING;
        if (z) {
            Api18TraceUtils.beginTraceSection("SoLoader.getElfDependencies[", str, "]");
        }
        try {
            String[] dependencies = NativeDeps.getDependencies(str, elfByteChannel);
            if (z) {
                Api18TraceUtils.endSection();
            }
            return dependencies;
        } catch (Throwable th) {
            if (SoLoader.SYSTRACE_LIBRARY_LOADING) {
                Api18TraceUtils.endSection();
            }
            throw th;
        }
    }

    private synchronized void append(String str, String str2) {
        if (!this.mLibsInApkMap.containsKey(str)) {
            this.mLibsInApkMap.put(str, new HashSet());
        }
        this.mLibsInApkMap.get(str).add(str2);
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0033, code lost:
    
        r5 = new com.facebook.soloader.ElfZipFileChannel(r6, r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0038, code lost:
    
        r4 = getDependencies(r9, r5);
        r3 = r4.length;
        r2 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x003e, code lost:
    
        if (r2 >= r3) goto L46;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0040, code lost:
    
        r1 = r4[r2];
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0046, code lost:
    
        if (contains(r1) != false) goto L48;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x004c, code lost:
    
        if (r1.startsWith("/") != false) goto L49;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x004e, code lost:
    
        com.facebook.soloader.SoLoader.loadLibraryBySoName(r1, r10 | 1, r11);
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0053, code lost:
    
        r2 = r2 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0056, code lost:
    
        r5.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x005a, code lost:
    
        r1 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0063, code lost:
    
        throw r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0064, code lost:
    
        r6.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0067, code lost:
    
        return;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void loadDependencies(java.lang.String r9, int r10, android.os.StrictMode.ThreadPolicy r11) throws java.io.IOException {
        /*
            r8 = this;
            java.lang.String r7 = "/"
            java.util.zip.ZipFile r6 = new java.util.zip.ZipFile
            java.io.File r0 = r8.mApkFile
            r6.<init>(r0)
            java.util.Enumeration r3 = r6.entries()     // Catch: java.lang.Throwable -> L68
        Ld:
            boolean r0 = r3.hasMoreElements()     // Catch: java.lang.Throwable -> L68
            if (r0 == 0) goto L64
            java.lang.Object r2 = r3.nextElement()     // Catch: java.lang.Throwable -> L68
            java.util.zip.ZipEntry r2 = (java.util.zip.ZipEntry) r2     // Catch: java.lang.Throwable -> L68
            if (r2 == 0) goto Ld
            java.lang.String r1 = r2.getName()     // Catch: java.lang.Throwable -> L68
            java.lang.StringBuilder r0 = com.bytedance.memoryx.StringBuilderCache.get()     // Catch: java.lang.Throwable -> L68
            r0.append(r7)     // Catch: java.lang.Throwable -> L68
            r0.append(r9)     // Catch: java.lang.Throwable -> L68
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r0)     // Catch: java.lang.Throwable -> L68
            boolean r0 = r1.endsWith(r0)     // Catch: java.lang.Throwable -> L68
            if (r0 == 0) goto Ld
            com.facebook.soloader.ElfZipFileChannel r5 = new com.facebook.soloader.ElfZipFileChannel     // Catch: java.lang.Throwable -> L68
            r5.<init>(r6, r2)     // Catch: java.lang.Throwable -> L68
            java.lang.String[] r4 = getDependencies(r9, r5)     // Catch: java.lang.Throwable -> L5a
            int r3 = r4.length     // Catch: java.lang.Throwable -> L5a
            r2 = 0
        L3e:
            if (r2 >= r3) goto L56
            r1 = r4[r2]     // Catch: java.lang.Throwable -> L5a
            boolean r0 = r8.contains(r1)     // Catch: java.lang.Throwable -> L5a
            if (r0 != 0) goto L53
            boolean r0 = r1.startsWith(r7)     // Catch: java.lang.Throwable -> L5a
            if (r0 != 0) goto L53
            r0 = r10 | 1
            com.facebook.soloader.SoLoader.loadLibraryBySoName(r1, r0, r11)     // Catch: java.lang.Throwable -> L5a
        L53:
            int r2 = r2 + 1
            goto L3e
        L56:
            r5.close()     // Catch: java.lang.Throwable -> L68
            goto L64
        L5a:
            r1 = move-exception
            r5.close()     // Catch: java.lang.Throwable -> L5f
            goto L63
        L5f:
            r0 = move-exception
            r1.addSuppressed(r0)     // Catch: java.lang.Throwable -> L68
        L63:
            throw r1     // Catch: java.lang.Throwable -> L68
        L64:
            r6.close()
            return
        L68:
            r1 = move-exception
            r6.close()     // Catch: java.lang.Throwable -> L6d
            throw r1
        L6d:
            r0 = move-exception
            r1.addSuppressed(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.soloader.DirectApkSoSource.loadDependencies(java.lang.String, int, android.os.StrictMode$ThreadPolicy):void");
    }

    @Override // com.facebook.soloader.SoSource
    public int loadLibrary(String str, int i, StrictMode.ThreadPolicy threadPolicy) throws IOException {
        if (SoLoader.sSoFileLoader != null) {
            for (String str2 : this.mDirectApkLdPaths) {
                Set<String> set = this.mLibsInApkMap.get(str2);
                if (!TextUtils.isEmpty(str2) && set != null && set.contains(str)) {
                    loadDependencies(str, i, threadPolicy);
                    try {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(str2);
                        sb.append(File.separator);
                        sb.append(str);
                        i |= 4;
                        SoLoader.sSoFileLoader.load(StringBuilderCache.release(sb), i);
                        return 1;
                    } catch (UnsatisfiedLinkError unused) {
                        continue;
                    }
                }
            }
            return 0;
        }
        throw new IllegalStateException("SoLoader.init() not yet called");
    }
}
