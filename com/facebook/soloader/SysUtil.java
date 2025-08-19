package com.facebook.soloader;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Parcel;
import android.os.Process;
import android.system.ErrnoException;
import android.system.Os;
import android.system.OsConstants;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.facebook.soloader.MinElf;
import dalvik.system.BaseDexClassLoader;
import java.io.DataOutput;
import java.io.File;
import java.io.FileDescriptor;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.io.RandomAccessFile;
import java.util.ArrayList;
import java.util.TreeSet;

/* loaded from: classes41.dex */
public final class SysUtil {

    public static final class MarshmallowSysdeps {
        public static boolean is64Bit() {
            return Process.is64Bit();
        }

        public static String[] getSupportedAbis() {
            String[] strArr = Build.SUPPORTED_ABIS;
            TreeSet treeSet = new TreeSet();
            if (is64Bit()) {
                treeSet.add(MinElf.ISA.AARCH64.toString());
                treeSet.add(MinElf.ISA.X86_64.toString());
            } else {
                treeSet.add(MinElf.ISA.ARM.toString());
                treeSet.add(MinElf.ISA.X86.toString());
            }
            ArrayList arrayList = new ArrayList();
            for (String str : strArr) {
                if (treeSet.contains(str)) {
                    arrayList.add(str);
                }
            }
            return (String[]) arrayList.toArray(new String[arrayList.size()]);
        }

        public static boolean isDisabledExtractNativeLibs(Context context) {
            if (context != null && (context.getApplicationInfo().flags & 268435456) == 0) {
                return true;
            }
            return false;
        }

        /* JADX WARN: Code restructure failed: missing block: B:13:0x003f, code lost:
        
            if (r2.getMethod() != 0) goto L15;
         */
        /* JADX WARN: Code restructure failed: missing block: B:14:0x0041, code lost:
        
            r3 = true;
         */
        /* JADX WARN: Code restructure failed: missing block: B:15:0x0042, code lost:
        
            r5.close();
         */
        /* JADX WARN: Code restructure failed: missing block: B:16:0x0045, code lost:
        
            return r3;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public static boolean isApkUncompressedDso(android.content.Context r5) throws java.io.IOException {
            /*
                java.io.File r1 = new java.io.File
                android.content.pm.ApplicationInfo r0 = r5.getApplicationInfo()
                java.lang.String r0 = r0.sourceDir
                r1.<init>(r0)
                java.util.zip.ZipFile r5 = new java.util.zip.ZipFile
                r5.<init>(r1)
                java.util.Enumeration r4 = r5.entries()     // Catch: java.lang.Throwable -> L4a
            L14:
                boolean r0 = r4.hasMoreElements()     // Catch: java.lang.Throwable -> L4a
                r3 = 0
                if (r0 == 0) goto L46
                java.lang.Object r2 = r4.nextElement()     // Catch: java.lang.Throwable -> L4a
                java.util.zip.ZipEntry r2 = (java.util.zip.ZipEntry) r2     // Catch: java.lang.Throwable -> L4a
                if (r2 == 0) goto L14
                java.lang.String r1 = r2.getName()     // Catch: java.lang.Throwable -> L4a
                java.lang.String r0 = ".so"
                boolean r0 = r1.endsWith(r0)     // Catch: java.lang.Throwable -> L4a
                if (r0 == 0) goto L14
                java.lang.String r1 = r2.getName()     // Catch: java.lang.Throwable -> L4a
                java.lang.String r0 = "/lib"
                boolean r0 = r1.contains(r0)     // Catch: java.lang.Throwable -> L4a
                if (r0 == 0) goto L14
                int r0 = r2.getMethod()     // Catch: java.lang.Throwable -> L4a
                if (r0 != 0) goto L42
                r3 = 1
            L42:
                r5.close()
                return r3
            L46:
                r5.close()
                return r3
            L4a:
                r1 = move-exception
                r5.close()     // Catch: java.lang.Throwable -> L4f
                throw r1
            L4f:
                r0 = move-exception
                r1.addSuppressed(r0)
                throw r1
            */
            throw new UnsupportedOperationException("Method not decompiled: com.facebook.soloader.SysUtil.MarshmallowSysdeps.isApkUncompressedDso(android.content.Context):boolean");
        }

        public static boolean isSupportedDirectLoad(Context context, int i) {
            if (i == 2) {
                return isApkUncompressedDso(context);
            }
            return isDisabledExtractNativeLibs(context);
        }
    }

    public static String[] getSupportedAbis() {
        return MarshmallowSysdeps.getSupportedAbis();
    }

    public static boolean is64Bit() {
        return MarshmallowSysdeps.is64Bit();
    }

    public static final class LollipopSysdeps {
        public static boolean is64Bit() {
            return Os.readlink("/proc/self/exe").contains("64");
        }

        public static String[] getSupportedAbis() {
            String[] strArr = Build.SUPPORTED_ABIS;
            TreeSet treeSet = new TreeSet();
            try {
                if (is64Bit()) {
                    treeSet.add(MinElf.ISA.AARCH64.toString());
                    treeSet.add(MinElf.ISA.X86_64.toString());
                } else {
                    treeSet.add(MinElf.ISA.ARM.toString());
                    treeSet.add(MinElf.ISA.X86.toString());
                }
                ArrayList arrayList = new ArrayList();
                for (String str : strArr) {
                    if (treeSet.contains(str)) {
                        arrayList.add(str);
                    }
                }
                return (String[]) arrayList.toArray(new String[arrayList.size()]);
            } catch (ErrnoException unused) {
                return Build.SUPPORTED_ABIS;
            }
        }

        public static void fallocateIfSupported(FileDescriptor fileDescriptor, long j) throws IOException, ErrnoException {
            int i;
            try {
                Os.posix_fallocate(fileDescriptor, 0L, j);
            } catch (ErrnoException e) {
                if (e.errno != OsConstants.EOPNOTSUPP && (i = e.errno) != OsConstants.ENOSYS && i != OsConstants.EINVAL) {
                    throw new IOException(e.toString(), e);
                }
            }
        }
    }

    /* loaded from: classes3.dex */
    public static class Api14Utils {
        public static String getClassLoaderLdLoadLibrary() throws NoSuchMethodException, SecurityException {
            ClassLoader classLoader = SoLoader.class.getClassLoader();
            if (classLoader != null && !(classLoader instanceof BaseDexClassLoader)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("ClassLoader ");
                sb.append(classLoader.getClass().getName());
                sb.append(" should be of type BaseDexClassLoader");
                throw new IllegalStateException(StringBuilderCache.release(sb));
            }
            try {
                return (String) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(BaseDexClassLoader.class.getMethod("getLdLibraryPath", new Class[0]), (BaseDexClassLoader) classLoader, new Object[0]);
            } catch (Exception e) {
                throw new RuntimeException("Cannot call getLdLibraryPath", e);
            }
        }
    }

    public static boolean isDisabledExtractNativeLibs(Context context) {
        return MarshmallowSysdeps.isDisabledExtractNativeLibs(context);
    }

    public static String getBaseName(String str) {
        int iLastIndexOf = str.lastIndexOf(46);
        if (iLastIndexOf > 0) {
            return str.substring(0, iLastIndexOf);
        }
        return str;
    }

    public static long getParcelPadSize(long j) {
        return j + ((4 - (j % 4)) % 4);
    }

    public static void dumbDeleteRecursive(File file) throws IOException {
        if (file.isDirectory()) {
            File[] fileArrListFiles = file.listFiles();
            if (fileArrListFiles == null) {
                return;
            }
            for (File file2 : fileArrListFiles) {
                dumbDeleteRecursive(file2);
            }
        }
        deleteOrThrow(file);
    }

    public static long getApkDepBlockLength(File file) {
        return getParcelPadSize((file.getCanonicalFile().getPath().length() + 1) * 2) + 20;
    }

    public static int getAppVersionCode(Context context) {
        PackageManager packageManager = context.getPackageManager();
        if (packageManager != null) {
            try {
                return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo(packageManager, context.getPackageName(), 0).versionCode;
            } catch (PackageManager.NameNotFoundException | RuntimeException unused) {
            }
        }
        return 0;
    }

    public static void deleteOrThrow(File file) throws IOException {
        File parentFile = file.getParentFile();
        if (parentFile != null && !parentFile.canWrite()) {
            parentFile.setWritable(true);
        }
        if (!GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file) && file.exists()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Could not delete file ");
            sb.append(file);
            throw new IOException(StringBuilderCache.release(sb));
        }
    }

    public static void mkdirOrThrow(File file) throws IOException {
        if (!file.mkdirs() && !file.isDirectory()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("cannot mkdir: ");
            sb.append(file);
            throw new IOException(StringBuilderCache.release(sb));
        }
    }

    public static void fsyncRecursive(File file) throws IOException {
        if (file.isDirectory()) {
            File[] fileArrListFiles = file.listFiles();
            if (fileArrListFiles != null) {
                for (File file2 : fileArrListFiles) {
                    fsyncRecursive(file2);
                }
                return;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("cannot list directory ");
            sb.append(file);
            throw new IOException(StringBuilderCache.release(sb));
        }
        if (!file.getPath().endsWith("_lock")) {
            RandomAccessFile randomAccessFile = new RandomAccessFile(file, "r");
            try {
                randomAccessFile.getFD().sync();
                randomAccessFile.close();
            } catch (Throwable th) {
                try {
                    randomAccessFile.close();
                    throw th;
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                    throw th;
                }
            }
        }
    }

    public static void fallocateIfSupported(FileDescriptor fileDescriptor, long j) throws IOException, ErrnoException {
        LollipopSysdeps.fallocateIfSupported(fileDescriptor, j);
    }

    public static boolean isSupportedDirectLoad(Context context, int i) {
        return MarshmallowSysdeps.isSupportedDirectLoad(context, i);
    }

    public static int findAbiScore(String[] strArr, String str) {
        for (int i = 0; i < strArr.length; i++) {
            String str2 = strArr[i];
            if (str2 != null && str.equals(str2)) {
                return i;
            }
        }
        return -1;
    }

    public static byte[] makeApkDepBlock(File file, Context context) throws IOException {
        File canonicalFile = file.getCanonicalFile();
        Parcel parcelObtain = Parcel.obtain();
        try {
            parcelObtain.writeByte((byte) 1);
            parcelObtain.writeString(canonicalFile.getPath());
            parcelObtain.writeLong(canonicalFile.lastModified());
            parcelObtain.writeInt(getAppVersionCode(context));
            return parcelObtain.marshall();
        } finally {
            parcelObtain.recycle();
        }
    }

    public static FileLocker getOrCreateLockOnDir(File file, File file2, boolean z) {
        try {
            if (z) {
                return FileLocker.lock(file2);
            }
            return FileLocker.tryLock(file2);
        } catch (FileNotFoundException e) {
            try {
                if (file.setWritable(true)) {
                    if (z) {
                        return FileLocker.lock(file2);
                    }
                    return FileLocker.tryLock(file2);
                }
                throw e;
            } finally {
                file.setWritable(false);
            }
        }
    }

    public static int copyBytes(DataOutput dataOutput, InputStream inputStream, int i, byte[] bArr) throws IOException {
        int i2 = 0;
        while (i2 < i) {
            int i3 = inputStream.read(bArr, 0, Math.min(bArr.length, i - i2));
            if (i3 == -1) {
                break;
            }
            dataOutput.write(bArr, 0, i3);
            i2 += i3;
        }
        return i2;
    }
}
