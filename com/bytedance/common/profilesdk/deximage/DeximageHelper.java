package com.bytedance.common.profilesdk.deximage;

import android.os.Build;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.profilesdk.util.FileUtils;
import com.bytedance.common.profilesdk.util.Logger;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import dalvik.system.DexFile;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;

/* loaded from: classes3.dex */
public class DeximageHelper {
    public static Constructor<?> sDexFileConstructor;

    public static DexFile createDexFile(byte[] bArr) {
        if (sDexFileConstructor == null) {
            sDexFileConstructor = findConstructor(DexFile.class, ByteBuffer.class);
        }
        return (DexFile) sDexFileConstructor.newInstance(ByteBuffer.wrap(bArr));
    }

    public static List<DexFile> loadDexFileInMemory(String str) {
        if (FileUtils.isArchiveFile(new File(str))) {
            return loadDexFileFromZip(str);
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(createDexFile(FileUtils.readAllBytes(new File(str))));
        return arrayList;
    }

    public static List<DexFile> loadDexFileFromZip(String str) throws Throwable {
        ArrayList arrayList = new ArrayList();
        ZipInputStream zipInputStream = new ZipInputStream(new FileInputStream(str));
        try {
            byte[] bArr = new byte[1024];
            for (ZipEntry nextEntry = zipInputStream.getNextEntry(); nextEntry != null; nextEntry = zipInputStream.getNextEntry()) {
                if (!nextEntry.isDirectory() && nextEntry.getName().startsWith("classes") && nextEntry.getName().endsWith("dex")) {
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(4096);
                    while (true) {
                        int i = zipInputStream.read(bArr, 0, 1024);
                        if (i <= 0) {
                            break;
                        }
                        byteArrayOutputStream.write(bArr, 0, i);
                    }
                    DexFile dexFileCreateDexFile = createDexFile(byteArrayOutputStream.toByteArray());
                    if (dexFileCreateDexFile != null) {
                        arrayList.add(dexFileCreateDexFile);
                    }
                }
            }
            zipInputStream.close();
            return arrayList;
        } catch (Throwable th) {
            th = th;
            try {
                CatcherTrace.reportThrowable(th, "c.b.com.pro41.dex.DeximageHelper", "loadDexFileFromZip", "java/lang/Throwable", ProfileManager.VERSION);
                try {
                    throw th;
                } catch (Throwable th2) {
                    th = th2;
                    if (th != null) {
                        try {
                            zipInputStream.close();
                            throw th;
                        } catch (Throwable th3) {
                            CatcherTrace.reportThrowable(th3, "c.b.com.pro41.dex.DeximageHelper", "loadDexFileFromZip", "java/lang/Throwable", ProfileManager.VERSION);
                            th.addSuppressed(th3);
                            throw th;
                        }
                    }
                    zipInputStream.close();
                    throw th;
                }
            } catch (Throwable th4) {
                th = th4;
                th = null;
            }
        }
    }

    public static Constructor<?> findConstructor(Class<?> cls, Class<?> cls2) throws NoSuchMethodException, SecurityException {
        Method declaredMethod = Class.class.getDeclaredMethod("getDeclaredConstructor", Class[].class);
        declaredMethod.setAccessible(true);
        Constructor<?> constructor = (Constructor) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(declaredMethod, cls, new Object[]{new Class[]{cls2}});
        if (constructor != null && !constructor.isAccessible()) {
            constructor.setAccessible(true);
        }
        return constructor;
    }

    public static DexFile createDexFile(String str, String str2) throws IOException {
        if (!DexFile.isDexOptNeeded(str)) {
            Logger.d("Don't need dexOpt, loadDex");
            return DexFile.loadDex(new File(str).getCanonicalPath(), str2, 0);
        }
        if (Build.VERSION.SDK_INT >= 26) {
            Logger.d("isDexOptNeeded true, inmemory DexFile");
            try {
                if (sDexFileConstructor == null) {
                    sDexFileConstructor = findConstructor(DexFile.class, ByteBuffer.class);
                }
                DexFile dexFile = (DexFile) sDexFileConstructor.newInstance(ByteBuffer.wrap(Files.readAllBytes(Paths.get(str, new String[0]))));
                StringBuilder sb = StringBuilderCache.get();
                sb.append("isDexOptNeeded true, inmemory DexFile get! ");
                sb.append(dexFile);
                Logger.d(StringBuilderCache.release(sb));
                return dexFile;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.com.pro41.dex.DeximageHelper", "createDexFile", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("createDexFile with Buffer failed: ");
                sb2.append(e.toString());
                Logger.d(StringBuilderCache.release(sb2));
            }
        }
        Logger.d("isDexOptNeeded true, inmemory failed, still loadDex");
        return DexFile.loadDex(new File(str).getCanonicalPath(), str2, 0);
    }
}
