package com.facebook.soloader;

import android.os.StrictMode;
import java.io.File;
import java.io.IOException;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;

/* loaded from: classes41.dex */
public class DirectorySoSource extends SoSource {
    public final List<String> denyList;
    public final int flags;
    public final File soDirectory;

    @Override // com.facebook.soloader.SoSource
    public String toString() {
        String name;
        try {
            name = String.valueOf(this.soDirectory.getCanonicalPath());
        } catch (IOException unused) {
            name = this.soDirectory.getName();
        }
        return getClass().getName() + "[root = " + name + " flags = " + this.flags + ']';
    }

    public ElfByteChannel getChannel(File file) {
        return new ElfFileChannel(file);
    }

    @Override // com.facebook.soloader.SoSource
    public File unpackLibrary(String str) {
        return getSoFileByName(str);
    }

    @Override // com.facebook.soloader.SoSource
    public void addToLdLibraryPath(Collection<String> collection) {
        collection.add(this.soDirectory.getAbsolutePath());
    }

    @Override // com.facebook.soloader.SoSource
    public String getLibraryPath(String str) {
        File soFileByName = getSoFileByName(str);
        if (soFileByName == null) {
            return null;
        }
        return soFileByName.getCanonicalPath();
    }

    @Override // com.facebook.soloader.SoSource
    public File getSoFileByName(String str) {
        File file = new File(this.soDirectory, str);
        if (file.exists()) {
            return file;
        }
        return null;
    }

    @Override // com.facebook.soloader.SoSource
    public String[] getLibraryDependencies(String str) {
        File soFileByName = getSoFileByName(str);
        if (soFileByName == null) {
            return null;
        }
        ElfByteChannel channel = getChannel(soFileByName);
        try {
            String[] dependencies = getDependencies(str, channel);
            if (channel != null) {
                channel.close();
            }
            return dependencies;
        } catch (Throwable th) {
            if (channel != null) {
                try {
                    channel.close();
                    throw th;
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                    throw th;
                }
            }
            throw th;
        }
    }

    public DirectorySoSource(File file, int i) {
        this(file, i, new String[0]);
    }

    public String[] getDependencies(String str, ElfByteChannel elfByteChannel) {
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

    @Override // com.facebook.soloader.SoSource
    public int loadLibrary(String str, int i, StrictMode.ThreadPolicy threadPolicy) {
        return loadLibraryFrom(str, i, this.soDirectory, threadPolicy);
    }

    public DirectorySoSource(File file, int i, String[] strArr) {
        this.soDirectory = file;
        this.flags = i;
        this.denyList = Arrays.asList(strArr);
    }

    private void loadDependencies(String str, ElfByteChannel elfByteChannel, int i, StrictMode.ThreadPolicy threadPolicy) {
        for (String str2 : getDependencies(str, elfByteChannel)) {
            if (!str2.startsWith("/")) {
                SoLoader.loadLibraryBySoName(str2, i | 1, threadPolicy);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x004b A[Catch: UnsatisfiedLinkError -> 0x005a, all -> 0x006f, PHI: r3
      0x004b: PHI (r3v5 com.facebook.soloader.ElfByteChannel) = (r3v3 com.facebook.soloader.ElfByteChannel), (r3v0 com.facebook.soloader.ElfByteChannel) binds: [B:24:0x003f, B:20:0x0034] A[DONT_GENERATE, DONT_INLINE], TryCatch #0 {UnsatisfiedLinkError -> 0x005a, blocks: (B:26:0x004b, B:25:0x0041), top: B:44:0x0032, outer: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public int loadLibraryFrom(java.lang.String r7, int r8, java.io.File r9, android.os.StrictMode.ThreadPolicy r10) {
        /*
            r6 = this;
            com.facebook.soloader.SoFileLoader r0 = com.facebook.soloader.SoLoader.sSoFileLoader
            if (r0 == 0) goto L76
            java.util.List<java.lang.String> r0 = r6.denyList
            boolean r0 = r0.contains(r7)
            r5 = 0
            if (r0 == 0) goto Le
            return r5
        Le:
            java.io.File r4 = r6.getSoFileByName(r7)
            if (r4 != 0) goto L15
            return r5
        L15:
            r0 = r8 & 1
            if (r0 == 0) goto L21
            int r0 = r6.flags
            r1 = 2
            r0 = r0 & 2
            if (r0 == 0) goto L21
            return r1
        L21:
            int r0 = r6.flags
            r2 = 1
            r0 = r0 & 1
            if (r0 == 0) goto L29
            r5 = 1
        L29:
            java.lang.String r0 = r4.getName()
            boolean r0 = r0.equals(r7)
            r3 = 0
            if (r5 != 0) goto L36
            if (r0 != 0) goto L4b
        L36:
            com.facebook.soloader.ElfByteChannel r3 = r6.getChannel(r4)     // Catch: java.lang.Throwable -> L6f
            if (r5 == 0) goto L3f
            r6.loadDependencies(r7, r3, r8, r10)     // Catch: java.lang.Throwable -> L6f
        L3f:
            if (r0 != 0) goto L4b
            com.facebook.soloader.SoFileLoader r1 = com.facebook.soloader.SoLoader.sSoFileLoader     // Catch: java.lang.UnsatisfiedLinkError -> L5a java.lang.Throwable -> L6f
            java.lang.String r0 = r4.getAbsolutePath()     // Catch: java.lang.UnsatisfiedLinkError -> L5a java.lang.Throwable -> L6f
            r1.loadBytes(r0, r3, r8)     // Catch: java.lang.UnsatisfiedLinkError -> L5a java.lang.Throwable -> L6f
            goto L54
        L4b:
            com.facebook.soloader.SoFileLoader r1 = com.facebook.soloader.SoLoader.sSoFileLoader     // Catch: java.lang.UnsatisfiedLinkError -> L5a java.lang.Throwable -> L6f
            java.lang.String r0 = r4.getAbsolutePath()     // Catch: java.lang.UnsatisfiedLinkError -> L5a java.lang.Throwable -> L6f
            r1.load(r0, r8)     // Catch: java.lang.UnsatisfiedLinkError -> L5a java.lang.Throwable -> L6f
        L54:
            if (r3 == 0) goto L59
            r3.close()
        L59:
            return r2
        L5a:
            r2 = move-exception
            java.lang.String r1 = r2.getMessage()     // Catch: java.lang.Throwable -> L6f
            java.lang.String r0 = "bad ELF magic"
            boolean r0 = r1.contains(r0)     // Catch: java.lang.Throwable -> L6f
            if (r0 == 0) goto L6e
            if (r3 == 0) goto L6c
            r3.close()
        L6c:
            r0 = 3
            return r0
        L6e:
            throw r2     // Catch: java.lang.Throwable -> L6f
        L6f:
            r0 = move-exception
            if (r3 == 0) goto L75
            r3.close()
        L75:
            throw r0
        L76:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "SoLoader.init() not yet called"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.soloader.DirectorySoSource.loadLibraryFrom(java.lang.String, int, java.io.File, android.os.StrictMode$ThreadPolicy):int");
    }
}
