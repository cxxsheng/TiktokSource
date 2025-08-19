package net.jpountz.util;

import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;

/* loaded from: classes41.dex */
public enum Native {
    ;

    public static boolean loaded;

    public static String arch() {
        return System.getProperty("os.arch");
    }

    public static synchronized boolean isLoaded() {
        return loaded;
    }

    public static OS os() {
        String property = System.getProperty("os.name");
        if (property.contains("Linux")) {
            return OS.LINUX;
        }
        if (property.contains("Mac")) {
            return OS.MAC;
        }
        if (property.contains("Windows")) {
            return OS.WINDOWS;
        }
        if (!property.contains("Solaris") && !property.contains("SunOS")) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Unsupported operating system: ");
            sb.append(property);
            throw new UnsupportedOperationException(StringBuilderCache.release(sb));
        }
        return OS.SOLARIS;
    }

    public static String resourceName() {
        OS os = os();
        String strReplace = Native.class.getPackage().getName().replace('.', '/');
        StringBuilder sb = StringBuilderCache.get();
        sb.append("/");
        sb.append(strReplace);
        sb.append("/");
        sb.append(os.name);
        sb.append("/");
        sb.append(arch());
        sb.append("/liblz4-java.");
        sb.append(os.libExtension);
        return StringBuilderCache.release(sb);
    }

    public static synchronized void load() {
        if (loaded) {
            return;
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_LoadSoLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_ExcludeSoLoadLancet_loadLibrary("lz4-java");
            loaded = true;
        } catch (UnsatisfiedLinkError unused) {
            String strResourceName = resourceName();
            InputStream resourceAsStream = Native.class.getResourceAsStream(strResourceName);
            if (resourceAsStream != null) {
                try {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(".");
                    sb.append(os().libExtension);
                    File fileCreateTempFile = File.createTempFile("liblz4-java", StringBuilderCache.release(sb));
                    FileOutputStream fileOutputStream = new FileOutputStream(fileCreateTempFile);
                    try {
                        byte[] bArr = new byte[4096];
                        while (true) {
                            int i = resourceAsStream.read(bArr);
                            if (i == -1) {
                                break;
                            } else {
                                fileOutputStream.write(bArr, 0, i);
                            }
                        }
                        try {
                            fileOutputStream.close();
                            fileOutputStream = null;
                        } catch (IOException unused2) {
                        }
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_LoadSoLancet_load_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_load(fileCreateTempFile.getAbsolutePath());
                        loaded = true;
                        if (fileOutputStream != null) {
                            try {
                                fileOutputStream.close();
                            } catch (IOException unused3) {
                            }
                        }
                        if (fileCreateTempFile.exists()) {
                            if (!loaded) {
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(fileCreateTempFile);
                                return;
                            } else {
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_deleteOnExit(fileCreateTempFile);
                                return;
                            }
                        }
                        return;
                    } catch (Throwable th) {
                        if (fileOutputStream != null) {
                            try {
                                fileOutputStream.close();
                            } catch (IOException unused4) {
                            }
                        }
                        if (fileCreateTempFile != null && fileCreateTempFile.exists()) {
                            if (!loaded) {
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(fileCreateTempFile);
                                throw th;
                            }
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_deleteOnExit(fileCreateTempFile);
                            throw th;
                        }
                        throw th;
                    }
                } catch (IOException unused5) {
                    throw new ExceptionInInitializerError("Cannot unpack liblz4-java");
                }
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("Unsupported OS/arch, cannot find ");
            sb2.append(strResourceName);
            sb2.append(". Please try building from source.");
            throw new UnsupportedOperationException(StringBuilderCache.release(sb2));
        }
    }

    public enum OS {
        WINDOWS("win32", "so"),
        LINUX("linux", "so"),
        MAC("darwin", "dylib"),
        SOLARIS("solaris", "so");

        public final String libExtension;
        public final String name;

        OS(String str, String str2) {
            this.name = str;
            this.libExtension = str2;
        }
    }
}
