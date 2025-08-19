package org.android.spdy;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.os.Build;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.googlecode.mp4parser.boxes.apple.TrackLoadSettingsAtom;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;
import java.util.Enumeration;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;

/* loaded from: classes3.dex */
public class SoInstallMgrSdk {
    public static Context mContext;

    public static String _cpuType() {
        String str_getFieldReflectively = _getFieldReflectively(new Build(), "CPU_ABI");
        if (str_getFieldReflectively == null || str_getFieldReflectively.length() == 0 || str_getFieldReflectively.equals("Unknown")) {
            str_getFieldReflectively = "armeabi";
        }
        return str_getFieldReflectively.toLowerCase();
    }

    public static void init(Context context) {
        mContext = context;
    }

    public static boolean initSo(String str, int i) {
        return initSo(str, i, null);
    }

    public static boolean isExist(String str, int i) {
        return new File(_targetSoFile(str, i)).exists();
    }

    public static String _getFieldReflectively(Build build, String str) {
        try {
            return Build.class.getField(str).get(build).toString();
        } catch (Exception unused) {
            return "Unknown";
        }
    }

    public static void removeSoIfExit(String str, int i) {
        File file = new File(_targetSoFile(str, i));
        if (file.exists()) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
        }
    }

    public static String _targetSoFile(String str, int i) {
        Context context = mContext;
        if (context == null) {
            return "";
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("/data/data/");
        sb.append(context.getPackageName());
        sb.append("/files");
        String strRelease = StringBuilderCache.release(sb);
        File fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(context);
        if (fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir != null) {
            strRelease = fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir.getPath();
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(strRelease);
        sb2.append("/lib");
        sb2.append(str);
        sb2.append("bk");
        sb2.append(i);
        sb2.append(".so");
        return StringBuilderCache.release(sb2);
    }

    public static boolean _loadUnzipSo(String str, int i, ClassLoader classLoader) throws NoSuchMethodException, SecurityException {
        try {
            if (isExist(str, i)) {
                if (classLoader == null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_LoadSoLancet_load_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_load(_targetSoFile(str, i));
                    return true;
                }
                Runtime runtime = Runtime.getRuntime();
                Method declaredMethod = Runtime.class.getDeclaredMethod(TrackLoadSettingsAtom.TYPE, String.class, ClassLoader.class);
                declaredMethod.setAccessible(true);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(declaredMethod, runtime, new Object[]{_targetSoFile(str, i), classLoader});
                return true;
            }
            return true;
        } catch (Exception e) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return false;
        } catch (UnsatisfiedLinkError e2) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
            return false;
        } catch (Error e3) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e3);
            return false;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0041 A[Catch: Error -> 0x006f, UnsatisfiedLinkError -> 0x0074, Exception -> 0x0079, TryCatch #5 {UnsatisfiedLinkError -> 0x0074, Error -> 0x006f, Exception -> 0x0079, blocks: (B:15:0x003b, B:17:0x0041, B:20:0x0048, B:21:0x004b, B:23:0x0057, B:25:0x0060, B:28:0x0066, B:31:0x006b), top: B:44:0x003b }] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0057 A[Catch: Error -> 0x006f, UnsatisfiedLinkError -> 0x0074, Exception -> 0x0079, TryCatch #5 {UnsatisfiedLinkError -> 0x0074, Error -> 0x006f, Exception -> 0x0079, blocks: (B:15:0x003b, B:17:0x0041, B:20:0x0048, B:21:0x004b, B:23:0x0057, B:25:0x0060, B:28:0x0066, B:31:0x006b), top: B:44:0x003b }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean initSo(java.lang.String r7, int r8, java.lang.ClassLoader r9) throws java.lang.NoSuchMethodException, java.lang.SecurityException {
        /*
            r3 = 1
            r1 = 0
            if (r9 != 0) goto L8
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_LoadSoLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_ExcludeSoLoadLancet_loadLibrary(r7)     // Catch: java.lang.Error -> L2c java.lang.Exception -> L31 java.lang.UnsatisfiedLinkError -> L36
            return r3
        L8:
            java.lang.Runtime r6 = java.lang.Runtime.getRuntime()     // Catch: java.lang.Error -> L2c java.lang.Exception -> L31 java.lang.UnsatisfiedLinkError -> L36
            r5 = 2
            java.lang.Class[] r4 = new java.lang.Class[r5]     // Catch: java.lang.Error -> L2c java.lang.Exception -> L31 java.lang.UnsatisfiedLinkError -> L36
            java.lang.Class<java.lang.String> r0 = java.lang.String.class
            r4[r1] = r0     // Catch: java.lang.Error -> L2c java.lang.Exception -> L31 java.lang.UnsatisfiedLinkError -> L36
            java.lang.Class<java.lang.ClassLoader> r0 = java.lang.ClassLoader.class
            r4[r3] = r0     // Catch: java.lang.Error -> L2c java.lang.Exception -> L31 java.lang.UnsatisfiedLinkError -> L36
            java.lang.Class<java.lang.Runtime> r2 = java.lang.Runtime.class
            java.lang.String r0 = "loadLibrary"
            java.lang.reflect.Method r2 = r2.getDeclaredMethod(r0, r4)     // Catch: java.lang.Error -> L2c java.lang.Exception -> L31 java.lang.UnsatisfiedLinkError -> L36
            r2.setAccessible(r3)     // Catch: java.lang.Error -> L2c java.lang.Exception -> L31 java.lang.UnsatisfiedLinkError -> L36
            java.lang.Object[] r0 = new java.lang.Object[r5]     // Catch: java.lang.Error -> L2c java.lang.Exception -> L31 java.lang.UnsatisfiedLinkError -> L36
            r0[r1] = r7     // Catch: java.lang.Error -> L2c java.lang.Exception -> L31 java.lang.UnsatisfiedLinkError -> L36
            r0[r3] = r9     // Catch: java.lang.Error -> L2c java.lang.Exception -> L31 java.lang.UnsatisfiedLinkError -> L36
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(r2, r6, r0)     // Catch: java.lang.Error -> L2c java.lang.Exception -> L31 java.lang.UnsatisfiedLinkError -> L36
            return r3
        L2c:
            r0 = move-exception
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r0)
            goto L3a
        L31:
            r0 = move-exception
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r0)
            goto L3a
        L36:
            r0 = move-exception
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r0)
        L3a:
            r3 = 0
            boolean r0 = isExist(r7, r8)     // Catch: java.lang.Error -> L6f java.lang.UnsatisfiedLinkError -> L74 java.lang.Exception -> L79
            if (r0 == 0) goto L4b
            boolean r0 = _loadUnzipSo(r7, r8, r9)     // Catch: java.lang.Error -> L6f java.lang.UnsatisfiedLinkError -> L74 java.lang.Exception -> L79
            if (r0 == 0) goto L48
            return r0
        L48:
            removeSoIfExit(r7, r8)     // Catch: java.lang.Error -> L6f java.lang.UnsatisfiedLinkError -> L74 java.lang.Exception -> L79
        L4b:
            java.lang.String r2 = _cpuType()     // Catch: java.lang.Error -> L6f java.lang.UnsatisfiedLinkError -> L74 java.lang.Exception -> L79
            java.lang.String r0 = "mips"
            boolean r0 = r2.equalsIgnoreCase(r0)     // Catch: java.lang.Error -> L6f java.lang.UnsatisfiedLinkError -> L74 java.lang.Exception -> L79
            if (r0 != 0) goto L6e
            java.lang.String r0 = "x86"
            boolean r0 = r2.equalsIgnoreCase(r0)     // Catch: java.lang.Error -> L6f java.lang.UnsatisfiedLinkError -> L74 java.lang.Exception -> L79
            if (r0 != 0) goto L6e
            boolean r1 = unZipSelectedFiles(r7, r8, r9)     // Catch: java.io.IOException -> L65 java.util.zip.ZipException -> L6a java.lang.Error -> L6f java.lang.UnsatisfiedLinkError -> L74 java.lang.Exception -> L79
            return r1
        L65:
            r0 = move-exception
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r0)     // Catch: java.lang.Error -> L6f java.lang.UnsatisfiedLinkError -> L74 java.lang.Exception -> L79
            return r3
        L6a:
            r0 = move-exception
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r0)     // Catch: java.lang.Error -> L6f java.lang.UnsatisfiedLinkError -> L74 java.lang.Exception -> L79
        L6e:
            return r3
        L6f:
            r0 = move-exception
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r0)
            return r1
        L74:
            r0 = move-exception
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r0)
            return r1
        L79:
            r0 = move-exception
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r0)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: org.android.spdy.SoInstallMgrSdk.initSo(java.lang.String, int, java.lang.ClassLoader):boolean");
    }

    public static boolean unZipSelectedFiles(String str, int i, ClassLoader classLoader) throws Throwable {
        String str2;
        Context context;
        FileOutputStream fileOutputStreamOpenFileOutput;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("lib/armeabi/lib");
        sb.append(str);
        sb.append(".so");
        String strRelease = StringBuilderCache.release(sb);
        try {
            str2 = "";
            context = mContext;
        } catch (IOException e) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        if (context == null) {
            return false;
        }
        ApplicationInfo applicationInfo = context.getApplicationInfo();
        if (applicationInfo != null) {
            str2 = applicationInfo.sourceDir;
        }
        ZipFile zipFile = new ZipFile(str2);
        Enumeration<? extends ZipEntry> enumerationEntries = zipFile.entries();
        while (enumerationEntries.hasMoreElements()) {
            ZipEntry zipEntryNextElement = enumerationEntries.nextElement();
            String name = zipEntryNextElement.getName();
            if (name.contains("..") || name.contains("\\") || name.contains("%")) {
                return false;
            }
            if (zipEntryNextElement.getName().startsWith(strRelease)) {
                FileChannel fileChannelCom_ss_android_ugc_aweme_lancet_FileLancet_getChannel = null;
                try {
                    removeSoIfExit(str, i);
                    InputStream inputStream = zipFile.getInputStream(zipEntryNextElement);
                    try {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("lib");
                        sb2.append(str);
                        sb2.append("bk");
                        sb2.append(i);
                        sb2.append(".so");
                        fileOutputStreamOpenFileOutput = context.openFileOutput(StringBuilderCache.release(sb2), 0);
                        try {
                            fileChannelCom_ss_android_ugc_aweme_lancet_FileLancet_getChannel = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_getChannel(fileOutputStreamOpenFileOutput);
                            byte[] bArr = new byte[1024];
                            int i2 = 0;
                            while (true) {
                                int i3 = inputStream.read(bArr);
                                if (i3 > 0) {
                                    fileChannelCom_ss_android_ugc_aweme_lancet_FileLancet_getChannel.write(ByteBuffer.wrap(bArr, 0, i3));
                                    i2 += i3;
                                } else {
                                    try {
                                        break;
                                    } catch (Exception e2) {
                                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                                    }
                                }
                            }
                            inputStream.close();
                            if (fileChannelCom_ss_android_ugc_aweme_lancet_FileLancet_getChannel != null) {
                                try {
                                    fileChannelCom_ss_android_ugc_aweme_lancet_FileLancet_getChannel.close();
                                } catch (Exception e3) {
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e3);
                                }
                            }
                            if (fileOutputStreamOpenFileOutput != null) {
                                try {
                                    fileOutputStreamOpenFileOutput.close();
                                } catch (Exception e4) {
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e4);
                                }
                            }
                            zipFile.close();
                            if (i2 <= 0) {
                                return false;
                            }
                            return _loadUnzipSo(str, i, classLoader);
                        } catch (Throwable th) {
                            th = th;
                            if (inputStream != null) {
                                try {
                                    inputStream.close();
                                } catch (Exception e5) {
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e5);
                                }
                            }
                            if (fileChannelCom_ss_android_ugc_aweme_lancet_FileLancet_getChannel != null) {
                                try {
                                    fileChannelCom_ss_android_ugc_aweme_lancet_FileLancet_getChannel.close();
                                } catch (Exception e6) {
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e6);
                                }
                            }
                            if (fileOutputStreamOpenFileOutput != null) {
                                try {
                                    fileOutputStreamOpenFileOutput.close();
                                } catch (Exception e7) {
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e7);
                                }
                            }
                            zipFile.close();
                            throw th;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        fileOutputStreamOpenFileOutput = null;
                    }
                } catch (Throwable th3) {
                    th = th3;
                }
            }
        }
        return false;
    }
}
