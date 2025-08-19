package com.facebook.soloader;

import android.content.Context;
import android.os.Build;
import android.os.StrictMode;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.facebook.soloader.SysUtil;
import com.facebook.soloader.nativeloader.NativeLoader;
import com.xiaomi.mipush.sdk.Constants;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.math.BigInteger;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* loaded from: classes41.dex */
public class SoLoader {
    public static ApplicationSoSource sApplicationSoSource;
    public static UnpackingSoSource[] sBackupSoSources;
    public static int sFlags;
    public static SoFileLoader sSoFileLoader;
    public static final ReentrantReadWriteLock sSoSourcesLock = new ReentrantReadWriteLock();
    public static volatile SoSource[] sSoSources = null;
    public static final AtomicInteger sSoSourcesVersion = new AtomicInteger(0);
    public static final HashSet<String> sLoadedLibraries = new HashSet<>();
    public static final Map<String, Object> sLoadingLibraries = new HashMap();
    public static final Set<String> sLoadedAndMergedLibraries = Collections.newSetFromMap(new ConcurrentHashMap());
    public static SystemLoadLibraryWrapper sSystemLoadLibraryWrapper = null;
    public static final String[] DEFAULT_DENY_LIST = {System.mapLibraryName("breakpad")};
    public static int sAppType = 0;
    public static final boolean SYSTRACE_LIBRARY_LOADING = true;

    public interface AppType {
    }

    public static void deinitForTest() {
        TestOnlyUtils.setSoSources(null);
    }

    public static int getLoadedLibrariesCount() {
        return sLoadedLibraries.size();
    }

    public static int getSoSourcesVersion() {
        return sSoSourcesVersion.get();
    }

    public static void assertInitialized() {
        if (isInitialized()) {
        } else {
            throw new IllegalStateException("SoLoader.init() not yet called");
        }
    }

    public static void setInTestMode() {
        TestOnlyUtils.setSoSources(new SoSource[]{new NoopSoSource()});
    }

    public static class TestOnlyUtils {
        public static void resetStatus() {
            synchronized (SoLoader.class) {
                SoLoader.sLoadedLibraries.clear();
                SoLoader.sLoadingLibraries.clear();
                SoLoader.sSoFileLoader = null;
            }
            setSoSources(null);
        }

        public static void setSoFileLoader(SoFileLoader soFileLoader) {
            SoLoader.sSoFileLoader = soFileLoader;
        }

        public static void setSoSources(SoSource[] soSourceArr) {
            ReentrantReadWriteLock reentrantReadWriteLock = SoLoader.sSoSourcesLock;
            reentrantReadWriteLock.writeLock().lock();
            try {
                SoLoader.sSoSources = soSourceArr;
                SoLoader.sSoSourcesVersion.getAndIncrement();
                reentrantReadWriteLock.writeLock().unlock();
            } catch (Throwable th) {
                SoLoader.sSoSourcesLock.writeLock().unlock();
                throw th;
            }
        }
    }

    public static int getApplicationSoSourceFlags() {
        int i = sAppType;
        if (i != 1) {
            if (i == 2 || i == 3) {
                return 1;
            }
            throw new RuntimeException("Unsupported app type, we should not reach here");
        }
        return 0;
    }

    public static Method getNativeLoadRuntimeMethod() throws NoSuchMethodException, SecurityException {
        if (Build.VERSION.SDK_INT > 27) {
            return null;
        }
        try {
            Method declaredMethod = Runtime.class.getDeclaredMethod("nativeLoad", String.class, ClassLoader.class, String.class);
            declaredMethod.setAccessible(true);
            return declaredMethod;
        } catch (NoSuchMethodException | SecurityException unused) {
            return null;
        }
    }

    public static boolean isInitialized() {
        boolean z = true;
        if (sSoSources != null) {
            return true;
        }
        ReentrantReadWriteLock reentrantReadWriteLock = sSoSourcesLock;
        reentrantReadWriteLock.readLock().lock();
        try {
            if (sSoSources == null) {
                z = false;
            }
            reentrantReadWriteLock.readLock().unlock();
            return z;
        } catch (Throwable th) {
            sSoSourcesLock.readLock().unlock();
            throw th;
        }
    }

    public static String makeLdLibraryPath() {
        sSoSourcesLock.readLock().lock();
        try {
            assertInitialized();
            ArrayList arrayList = new ArrayList();
            SoSource[] soSourceArr = sSoSources;
            if (soSourceArr != null) {
                for (SoSource soSource : soSourceArr) {
                    soSource.addToLdLibraryPath(arrayList);
                }
            }
            return TextUtils.join(Constants.COLON_SEPARATOR, arrayList);
        } finally {
            sSoSourcesLock.readLock().unlock();
        }
    }

    public static int makePrepareFlags() {
        int i;
        ReentrantReadWriteLock reentrantReadWriteLock = sSoSourcesLock;
        reentrantReadWriteLock.writeLock().lock();
        try {
            if ((sFlags & 2) == 0) {
                i = 0;
            } else {
                i = 1;
            }
            reentrantReadWriteLock.writeLock().unlock();
            return i;
        } catch (Throwable th) {
            sSoSourcesLock.writeLock().unlock();
            throw th;
        }
    }

    public static boolean areSoSourcesAbisSupported() {
        ReentrantReadWriteLock reentrantReadWriteLock = sSoSourcesLock;
        reentrantReadWriteLock.readLock().lock();
        try {
            if (sSoSources != null) {
                String[] supportedAbis = SysUtil.getSupportedAbis();
                for (SoSource soSource : sSoSources) {
                    for (String str : soSource.getSoSourceAbis()) {
                        int i = 0;
                        boolean zEquals = false;
                        while (true) {
                            if (i >= supportedAbis.length) {
                                if (!zEquals) {
                                    reentrantReadWriteLock = sSoSourcesLock;
                                }
                            } else if (!zEquals) {
                                zEquals = str.equals(supportedAbis[i]);
                                i++;
                            }
                        }
                    }
                }
                sSoSourcesLock.readLock().unlock();
                return true;
            }
            reentrantReadWriteLock.readLock().unlock();
            return false;
        } catch (Throwable th) {
            sSoSourcesLock.readLock().unlock();
            throw th;
        }
    }

    public static void setSystemLoadLibraryWrapper(SystemLoadLibraryWrapper systemLoadLibraryWrapper) {
        sSystemLoadLibraryWrapper = systemLoadLibraryWrapper;
    }

    public static boolean loadLibrary(String str) {
        return loadLibrary(str, 0);
    }

    public static File unpackLibraryAndDependencies(String str) {
        assertInitialized();
        try {
            return unpackLibraryBySoName(System.mapLibraryName(str));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public static String[] getLibraryDependencies(String str) {
        sSoSourcesLock.readLock().lock();
        try {
            String[] libraryDependencies = null;
            if (sSoSources != null) {
                int i = 0;
                while (libraryDependencies == null) {
                    if (i >= sSoSources.length) {
                        break;
                    }
                    libraryDependencies = sSoSources[i].getLibraryDependencies(str);
                    i++;
                }
            }
            return libraryDependencies;
        } finally {
            sSoSourcesLock.readLock().unlock();
        }
    }

    public static String getLibraryPath(String str) {
        sSoSourcesLock.readLock().lock();
        try {
            String libraryPath = null;
            if (sSoSources != null) {
                int i = 0;
                while (libraryPath == null) {
                    if (i >= sSoSources.length) {
                        break;
                    }
                    libraryPath = sSoSources[i].getLibraryPath(str);
                    i++;
                }
            }
            return libraryPath;
        } finally {
            sSoSourcesLock.readLock().unlock();
        }
    }

    public static synchronized void initSoLoader(SoFileLoader soFileLoader) {
        final boolean z;
        final String classLoaderLdLoadLibrary;
        if (soFileLoader == null) {
            if (sSoFileLoader != null) {
                return;
            }
            final Runtime runtime = Runtime.getRuntime();
            final Method nativeLoadRuntimeMethod = getNativeLoadRuntimeMethod();
            if (nativeLoadRuntimeMethod == null) {
                z = false;
            } else {
                z = true;
            }
            if (!z) {
                classLoaderLdLoadLibrary = null;
            } else {
                classLoaderLdLoadLibrary = SysUtil.Api14Utils.getClassLoaderLdLoadLibrary();
            }
            final String strMakeNonZipPath = makeNonZipPath(classLoaderLdLoadLibrary);
            sSoFileLoader = new SoFileLoader() { // from class: com.facebook.soloader.SoLoader.1
                private String getLibHash(String str) throws NoSuchAlgorithmException, IOException {
                    try {
                        File file = new File(str);
                        MessageDigest messageDigest = MessageDigest.getInstance("MD5");
                        FileInputStream fileInputStream = new FileInputStream(file);
                        try {
                            byte[] bArr = new byte[4096];
                            while (true) {
                                int i = fileInputStream.read(bArr);
                                if (i > 0) {
                                    messageDigest.update(bArr, 0, i);
                                } else {
                                    String str2 = String.format("%32x", new BigInteger(1, messageDigest.digest()));
                                    fileInputStream.close();
                                    return str2;
                                }
                            }
                        } catch (Throwable th) {
                            try {
                                fileInputStream.close();
                            } catch (Throwable th2) {
                                th.addSuppressed(th2);
                            }
                            throw th;
                        }
                    } catch (IOException | SecurityException | NoSuchAlgorithmException e) {
                        return e.toString();
                    }
                }

                @Override // com.facebook.soloader.SoFileLoader
                public void load(String str, int i) {
                    String str2;
                    if (z) {
                        if ((i & 4) == 4) {
                            str2 = classLoaderLdLoadLibrary;
                        } else {
                            str2 = strMakeNonZipPath;
                        }
                        try {
                            synchronized (runtime) {
                                String str3 = (String) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(nativeLoadRuntimeMethod, runtime, new Object[]{str, SoLoader.class.getClassLoader(), str2});
                                if (str3 != null) {
                                    throw new UnsatisfiedLinkError(str3);
                                }
                            }
                            return;
                        } catch (IllegalAccessException | IllegalArgumentException | InvocationTargetException e) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("Error: Cannot load ");
                            sb.append(str);
                            throw new RuntimeException(StringBuilderCache.release(sb), e);
                        }
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_LoadSoLancet_load_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_load(str);
                }

                @Override // com.facebook.soloader.SoFileLoader
                public void loadBytes(String str, ElfByteChannel elfByteChannel, int i) {
                    throw new UnsupportedOperationException();
                }
            };
            return;
        }
        sSoFileLoader = soFileLoader;
    }

    public static String makeNonZipPath(String str) {
        if (str == null) {
            return null;
        }
        String[] strArrSplit = str.split(Constants.COLON_SEPARATOR);
        ArrayList arrayList = new ArrayList(strArrSplit.length);
        for (String str2 : strArrSplit) {
            if (!str2.contains("!")) {
                arrayList.add(str2);
            }
        }
        return TextUtils.join(Constants.COLON_SEPARATOR, arrayList);
    }

    public static void prependSoSource(SoSource soSource) {
        ReentrantReadWriteLock reentrantReadWriteLock = sSoSourcesLock;
        reentrantReadWriteLock.writeLock().lock();
        try {
            assertInitialized();
            soSource.prepare(makePrepareFlags());
            SoSource[] soSourceArr = new SoSource[sSoSources.length + 1];
            soSourceArr[0] = soSource;
            System.arraycopy(sSoSources, 0, soSourceArr, 1, sSoSources.length);
            sSoSources = soSourceArr;
            sSoSourcesVersion.getAndIncrement();
            reentrantReadWriteLock.writeLock().unlock();
        } catch (Throwable th) {
            sSoSourcesLock.writeLock().unlock();
            throw th;
        }
    }

    public static File unpackLibraryBySoName(String str) throws FileNotFoundException {
        sSoSourcesLock.readLock().lock();
        try {
            for (SoSource soSource : sSoSources) {
                File fileUnpackLibrary = soSource.unpackLibrary(str);
                if (fileUnpackLibrary != null) {
                    return fileUnpackLibrary;
                }
            }
            sSoSourcesLock.readLock().unlock();
            throw new FileNotFoundException(str);
        } finally {
            sSoSourcesLock.readLock().unlock();
        }
    }

    public static File getSoFile(String str) {
        File soFileByName;
        String strMapLibName = MergedSoMapping.mapLibName(str);
        if (strMapLibName != null) {
            str = strMapLibName;
        }
        String strMapLibraryName = System.mapLibraryName(str);
        sSoSourcesLock.readLock().lock();
        try {
            if (sSoSources != null) {
                for (int i = 0; i < sSoSources.length; i++) {
                    try {
                        soFileByName = sSoSources[i].getSoFileByName(strMapLibraryName);
                    } catch (IOException unused) {
                    }
                    if (soFileByName != null) {
                        return soFileByName;
                    }
                }
            }
            sSoSourcesLock.readLock().unlock();
            return null;
        } finally {
            sSoSourcesLock.readLock().unlock();
        }
    }

    public static Boolean loadLibraryOnNonAndroid(String str) {
        Boolean boolValueOf;
        if (sSoSources == null) {
            ReentrantReadWriteLock reentrantReadWriteLock = sSoSourcesLock;
            reentrantReadWriteLock.readLock().lock();
            try {
                if (sSoSources == null) {
                    if ("http://www.android.com/".equals(System.getProperty("java.vendor.url"))) {
                        assertInitialized();
                    } else {
                        synchronized (SoLoader.class) {
                            boolean z = !sLoadedLibraries.contains(str);
                            if (z) {
                                SystemLoadLibraryWrapper systemLoadLibraryWrapper = sSystemLoadLibraryWrapper;
                                if (systemLoadLibraryWrapper != null) {
                                    systemLoadLibraryWrapper.loadLibrary(str);
                                } else {
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_LoadSoLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_ExcludeSoLoadLancet_loadLibrary(str);
                                }
                            }
                            boolValueOf = Boolean.valueOf(z);
                        }
                        reentrantReadWriteLock.readLock().unlock();
                        return boolValueOf;
                    }
                }
                reentrantReadWriteLock.readLock().unlock();
                return null;
            } catch (Throwable th) {
                sSoSourcesLock.readLock().unlock();
                throw th;
            }
        }
        return null;
    }

    public static void init(Context context, int i) {
        init(context, i, null, DEFAULT_DENY_LIST);
    }

    public static int getAppType(Context context, int i) {
        int i2 = sAppType;
        if (i2 != 0) {
            return i2;
        }
        if ((i & 32) != 0 || context == null) {
            return 1;
        }
        int i3 = context.getApplicationInfo().flags;
        if ((i3 & 1) == 0) {
            return 1;
        }
        if ((i3 & 128) != 0) {
            return 3;
        }
        return 2;
    }

    public static void init(Context context, boolean z) {
        int i;
        if (z) {
            i = 1;
        } else {
            i = 0;
        }
        try {
            init(context, i, null, DEFAULT_DENY_LIST);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public static final class WrongAbiError extends UnsatisfiedLinkError {
        /* JADX WARN: Illegal instructions before constructor call */
        public WrongAbiError(Throwable th, String str) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("APK was built for a different platform. Supported ABIs: ");
            sb.append(Arrays.toString(SysUtil.getSupportedAbis()));
            sb.append(" error: ");
            sb.append(str);
            super(StringBuilderCache.release(sb));
            initCause(th);
        }
    }

    public static void addDirectApkSoSource(Context context, ArrayList<SoSource> arrayList) {
        if (context.getApplicationInfo().splitSourceDirs != null) {
            for (String str : context.getApplicationInfo().splitSourceDirs) {
                arrayList.add(0, new DirectApkSoSource(new File(str)));
            }
        }
        arrayList.add(0, new DirectApkSoSource(context));
    }

    public static boolean loadLibrary(String str, int i) {
        SystemLoadLibraryWrapper systemLoadLibraryWrapper;
        String str2;
        Boolean boolLoadLibraryOnNonAndroid = loadLibraryOnNonAndroid(str);
        if (boolLoadLibraryOnNonAndroid != null) {
            return boolLoadLibraryOnNonAndroid.booleanValue();
        }
        int i2 = sAppType;
        if ((i2 == 2 || i2 == 3) && (systemLoadLibraryWrapper = sSystemLoadLibraryWrapper) != null) {
            systemLoadLibraryWrapper.loadLibrary(str);
            return true;
        }
        String strMapLibName = MergedSoMapping.mapLibName(str);
        if (strMapLibName != null) {
            str2 = strMapLibName;
        } else {
            str2 = str;
        }
        return loadLibraryBySoName(System.mapLibraryName(str2), str, strMapLibName, i, null);
    }

    public static void AddSystemLibSoSource(ArrayList<SoSource> arrayList, String[] strArr) {
        String strRelease;
        if (SysUtil.is64Bit()) {
            strRelease = "/system/lib64:/vendor/lib64";
        } else {
            strRelease = "/system/lib:/vendor/lib";
        }
        String str = System.getenv("LD_LIBRARY_PATH");
        if (str != null && !str.equals("")) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(strRelease);
            sb.append(Constants.COLON_SEPARATOR);
            sb.append(str);
            strRelease = StringBuilderCache.release(sb);
        }
        Iterator it = new HashSet(Arrays.asList(strRelease.split(Constants.COLON_SEPARATOR))).iterator();
        while (it.hasNext()) {
            arrayList.add(new DirectorySoSource(new File((String) it.next()), 2, strArr));
        }
    }

    public static void init(Context context, int i, SoFileLoader soFileLoader) {
        init(context, i, soFileLoader, DEFAULT_DENY_LIST);
    }

    public static void loadLibraryBySoName(String str, int i, StrictMode.ThreadPolicy threadPolicy) {
        loadLibraryBySoNameImpl(str, null, null, i, threadPolicy);
    }

    public static boolean useDepsFile(Context context, boolean z, boolean z2) {
        return NativeDeps.useDepsFile(context, z, z2);
    }

    public static void addApplicationSoSource(Context context, ArrayList<SoSource> arrayList, int i) {
        ApplicationSoSource applicationSoSource = new ApplicationSoSource(context, i);
        sApplicationSoSource = applicationSoSource;
        arrayList.add(0, applicationSoSource);
    }

    public static void addBackupSoSourceFromSplitApk(Context context, int i, ArrayList<UnpackingSoSource> arrayList) {
        if (context.getApplicationInfo().splitSourceDirs != null) {
            String[] strArr = context.getApplicationInfo().splitSourceDirs;
            int length = strArr.length;
            int i2 = 0;
            int i3 = 0;
            while (i2 < length) {
                File file = new File(strArr[i2]);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("lib-");
                sb.append(i3);
                arrayList.add(new ApkSoSource(context, file, StringBuilderCache.release(sb), i));
                i2++;
                i3++;
            }
        }
    }

    public static void AddBackupSoSource(Context context, ArrayList<SoSource> arrayList, int i) {
        if ((sFlags & 8) != 0) {
            sBackupSoSources = null;
            try {
                SysUtil.dumbDeleteRecursive(UnpackingSoSource.getSoStorePath(context, "lib-main"));
            } catch (IOException unused) {
            }
        } else {
            File file = new File(context.getApplicationInfo().sourceDir);
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(new ApkSoSource(context, file, "lib-main", i));
            addBackupSoSourceFromSplitApk(context, i, arrayList2);
            sBackupSoSources = (UnpackingSoSource[]) arrayList2.toArray(new UnpackingSoSource[arrayList2.size()]);
            arrayList.addAll(0, arrayList2);
        }
    }

    public static void initSoSources(Context context, int i, String[] strArr) {
        if (sSoSources != null) {
            return;
        }
        ReentrantReadWriteLock reentrantReadWriteLock = sSoSourcesLock;
        reentrantReadWriteLock.writeLock().lock();
        if (sSoSources != null) {
            reentrantReadWriteLock.writeLock().unlock();
            return;
        }
        try {
            sFlags = i;
            ArrayList arrayList = new ArrayList();
            AddSystemLibSoSource(arrayList, strArr);
            if (context != null) {
                if ((i & 1) == 0) {
                    if ((i & 64) != 0) {
                        addDirectApkSoSource(context, arrayList);
                    }
                    addApplicationSoSource(context, arrayList, getApplicationSoSourceFlags());
                    AddBackupSoSource(context, arrayList, 1);
                } else {
                    sBackupSoSources = null;
                    arrayList.add(0, new ExoSoSource(context, "lib-main"));
                }
            }
            SoSource[] soSourceArr = (SoSource[]) arrayList.toArray(new SoSource[arrayList.size()]);
            int iMakePrepareFlags = makePrepareFlags();
            int length = soSourceArr.length;
            while (true) {
                int i2 = length - 1;
                if (length > 0) {
                    boolean z = SYSTRACE_LIBRARY_LOADING;
                    if (z) {
                        Api18TraceUtils.beginTraceSection("SoLoader", "_", soSourceArr[i2].getClass().getSimpleName());
                    }
                    soSourceArr[i2].prepare(iMakePrepareFlags);
                    if (z) {
                        Api18TraceUtils.endSection();
                    }
                    length = i2;
                } else {
                    sSoSources = soSourceArr;
                    sSoSourcesVersion.getAndIncrement();
                    return;
                }
            }
        } finally {
            sSoSourcesLock.writeLock().unlock();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0048, code lost:
    
        r8 = com.facebook.soloader.SoLoader.sBackupSoSources;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x004a, code lost:
    
        if (r8 == null) goto L75;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x004c, code lost:
    
        r3 = r8.length;
        r1 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0054, code lost:
    
        if (r1 >= r3) goto L75;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0056, code lost:
    
        r0 = r8[r1];
        r0.prepare(r11);
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x005f, code lost:
    
        if (r0.loadLibrary(r11, r12, r13) != 1) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0062, code lost:
    
        r1 = r1 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0065, code lost:
    
        r2 = 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0071, code lost:
    
        if (com.facebook.soloader.SoLoader.SYSTRACE_LIBRARY_LOADING == false) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0073, code lost:
    
        com.facebook.soloader.Api18TraceUtils.endSection();
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0076, code lost:
    
        if (r10 == false) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0078, code lost:
    
        android.os.StrictMode.setThreadPolicy(r13);
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x007b, code lost:
    
        if (r2 == 0) goto L39;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x007d, code lost:
    
        if (r2 != 3) goto L68;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x007f, code lost:
    
        r3 = new java.lang.StringBuilder("couldn't find DSO to load: ");
        r3.append(r11);
        r1.readLock().lock();
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x0091, code lost:
    
        if (r5 >= com.facebook.soloader.SoLoader.sSoSources.length) goto L83;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x0093, code lost:
    
        r3.append("\n\tSoSource ");
        r3.append(r5);
        r3.append(": ");
        r3.append(com.facebook.soloader.SoLoader.sSoSources[r5].toString());
        r5 = r5 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x00ae, code lost:
    
        r0 = com.facebook.soloader.SoLoader.sApplicationSoSource;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x00b0, code lost:
    
        if (r0 == null) goto L46;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x00b2, code lost:
    
        r1 = com.facebook.soloader.ApplicationSoSource.getNativeLibDirFromContext(r0.getUpdatedContext());
        r3.append("\n\tNative lib dir: ");
        r3.append(r1.getAbsolutePath());
        r3.append("\n");
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x00cb, code lost:
    
        com.facebook.soloader.SoLoader.sSoSourcesLock.readLock().unlock();
        r3.append(" result: ");
        r3.append(r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x00e3, code lost:
    
        throw new java.lang.UnsatisfiedLinkError(r3.toString());
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x00f2, code lost:
    
        r3 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x00f3, code lost:
    
        r5 = r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x00f6, code lost:
    
        if (com.facebook.soloader.SoLoader.SYSTRACE_LIBRARY_LOADING != false) goto L58;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x00f8, code lost:
    
        com.facebook.soloader.Api18TraceUtils.endSection();
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x00fb, code lost:
    
        if (r10 != false) goto L60;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x00fd, code lost:
    
        android.os.StrictMode.setThreadPolicy(r13);
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x0100, code lost:
    
        if (r5 == 0) goto L63;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x0104, code lost:
    
        r2 = new java.lang.StringBuilder("couldn't find DSO to load: ");
        r2.append(r11);
        r1 = r3.getMessage();
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x0110, code lost:
    
        if (r1 == null) goto L65;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x0112, code lost:
    
        r1 = r3.toString();
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x0116, code lost:
    
        r2.append(" caused by: ");
        r2.append(r1);
        com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r3);
        r2.append(" result: ");
        r2.append(r5);
        r0 = new java.lang.UnsatisfiedLinkError(r2.toString());
        r0.initCause(r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x0133, code lost:
    
        throw r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x0134, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:?, code lost:
    
        return;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void doLoadLibraryBySoName(java.lang.String r11, int r12, android.os.StrictMode.ThreadPolicy r13) {
        /*
            Method dump skipped, instructions count: 340
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.soloader.SoLoader.doLoadLibraryBySoName(java.lang.String, int, android.os.StrictMode$ThreadPolicy):void");
    }

    public static void init(Context context, int i, SoFileLoader soFileLoader, String[] strArr) {
        if (isInitialized()) {
            return;
        }
        StrictMode.ThreadPolicy threadPolicyAllowThreadDiskWrites = StrictMode.allowThreadDiskWrites();
        try {
            int appType = getAppType(context, i);
            sAppType = appType;
            if ((i & 128) == 0 && SysUtil.isSupportedDirectLoad(context, appType)) {
                i |= 72;
            }
            initSoLoader(soFileLoader);
            initSoSources(context, i, strArr);
            NativeLoader.initIfUninitialized(new NativeLoaderToSoLoaderDelegate());
        } finally {
            StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskWrites);
        }
    }

    public static boolean loadLibraryBySoName(String str, String str2, String str3, int i, StrictMode.ThreadPolicy threadPolicy) {
        boolean z;
        boolean zLoadLibraryBySoNameImpl = false;
        do {
            try {
                zLoadLibraryBySoNameImpl = loadLibraryBySoNameImpl(str, str2, str3, i, threadPolicy);
                return zLoadLibraryBySoNameImpl;
            } catch (UnsatisfiedLinkError e) {
                int i2 = sSoSourcesVersion.get();
                sSoSourcesLock.writeLock().lock();
                try {
                    try {
                        if (sApplicationSoSource != null && sApplicationSoSource.checkAndMaybeUpdate()) {
                            sSoSourcesVersion.getAndIncrement();
                            z = true;
                        } else {
                            z = false;
                        }
                        sSoSourcesLock.writeLock().unlock();
                        if (sSoSourcesVersion.get() == i2) {
                            throw e;
                        }
                    } catch (IOException e2) {
                        throw new RuntimeException(e2);
                    }
                } catch (Throwable th) {
                    sSoSourcesLock.writeLock().unlock();
                    throw th;
                }
            }
        } while (z);
        return zLoadLibraryBySoNameImpl;
    }

    /* JADX WARN: Removed duplicated region for block: B:57:0x008f A[Catch: all -> 0x00f7, PHI: r5
      0x008f: PHI (r5v2 boolean) = (r5v1 boolean), (r5v3 boolean), (r5v3 boolean) binds: [B:24:0x0043, B:36:0x005c, B:42:0x0068] A[DONT_GENERATE, DONT_INLINE], TryCatch #2 {, blocks: (B:26:0x0047, B:31:0x0051, B:37:0x005e, B:39:0x0063, B:45:0x006b, B:47:0x006d, B:49:0x0073, B:51:0x007b, B:52:0x008a, B:53:0x008b, B:56:0x008e, B:57:0x008f, B:59:0x0093, B:61:0x0099, B:66:0x00a6, B:68:0x00aa, B:80:0x00e9, B:76:0x00e1, B:78:0x00e5, B:79:0x00e8, B:81:0x00ec, B:69:0x00b1, B:73:0x00bd, B:74:0x00df, B:40:0x0064, B:41:0x0067, B:27:0x0048, B:30:0x0050, B:35:0x005b), top: B:96:0x0047, outer: #4, inners: #0, #3, #5, #7 }] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0093 A[Catch: all -> 0x00f7, TryCatch #2 {, blocks: (B:26:0x0047, B:31:0x0051, B:37:0x005e, B:39:0x0063, B:45:0x006b, B:47:0x006d, B:49:0x0073, B:51:0x007b, B:52:0x008a, B:53:0x008b, B:56:0x008e, B:57:0x008f, B:59:0x0093, B:61:0x0099, B:66:0x00a6, B:68:0x00aa, B:80:0x00e9, B:76:0x00e1, B:78:0x00e5, B:79:0x00e8, B:81:0x00ec, B:69:0x00b1, B:73:0x00bd, B:74:0x00df, B:40:0x0064, B:41:0x0067, B:27:0x0048, B:30:0x0050, B:35:0x005b), top: B:96:0x0047, outer: #4, inners: #0, #3, #5, #7 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean loadLibraryBySoNameImpl(java.lang.String r7, java.lang.String r8, java.lang.String r9, int r10, android.os.StrictMode.ThreadPolicy r11) {
        /*
            Method dump skipped, instructions count: 264
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.soloader.SoLoader.loadLibraryBySoNameImpl(java.lang.String, java.lang.String, java.lang.String, int, android.os.StrictMode$ThreadPolicy):boolean");
    }
}
