package com.lynx.animax.loader;

import X.C1787050wUm;
import com.bytedance.memoryx.StringBuilderCache;
import com.lynx.animax.util.AnimaXLog;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;

/* loaded from: classes30.dex */
public class AnimaXUnzipLoader {

    public static class UnzipResult {
        public String error;
        public String path;

        public String getError() {
            return this.error;
        }

        public String getPath() {
            return this.path;
        }

        public void setError(String str) {
            this.error = str;
        }

        public void setPath(String str) {
            this.path = str;
        }

        public UnzipResult(String str, String str2) {
            this.error = str;
            this.path = str2;
        }
    }

    public static String getError(UnzipResult unzipResult) {
        return unzipResult.getError();
    }

    public static String getPath(UnzipResult unzipResult) {
        return unzipResult.getPath();
    }

    public static UnzipResult unzip(String str, String str2) throws IOException {
        C1787050wUm c1787050wUm;
        if (str != null && !str.isEmpty()) {
            if (str2 != null && !str2.isEmpty()) {
                try {
                    ZipInputStream zipInputStream = new ZipInputStream(new FileInputStream(new File(str)));
                    File file = new File(str2);
                    if (!file.exists() && !file.mkdirs()) {
                        c1787050wUm = new C1787050wUm("make dst directory error");
                    } else {
                        while (true) {
                            try {
                                ZipEntry nextEntry = zipInputStream.getNextEntry();
                                if (nextEntry != null) {
                                    String name = nextEntry.getName();
                                    if (name != null && !name.contains("__MACOSX") && !name.contains(".DS_Store") && !name.contains("../")) {
                                        if (nextEntry.isDirectory()) {
                                            StringBuilder sb = StringBuilderCache.get();
                                            sb.append(str2);
                                            sb.append(File.separator);
                                            sb.append(name);
                                            new File(StringBuilderCache.release(sb)).mkdirs();
                                        } else {
                                            StringBuilder sb2 = StringBuilderCache.get();
                                            sb2.append(str2);
                                            sb2.append(File.separator);
                                            sb2.append(name);
                                            try {
                                                BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(new FileOutputStream(StringBuilderCache.release(sb2)));
                                                byte[] bArr = new byte[4096];
                                                while (true) {
                                                    try {
                                                        int i = zipInputStream.read(bArr);
                                                        if (-1 != i) {
                                                            try {
                                                                bufferedOutputStream.write(bArr, 0, i);
                                                            } catch (IOException e) {
                                                                StringBuilder sb3 = StringBuilderCache.get();
                                                                sb3.append("writeToStream error: ");
                                                                sb3.append(e.getMessage());
                                                                AnimaXLog.LIZ("UnzipUtil", StringBuilderCache.release(sb3));
                                                            }
                                                        }
                                                    } catch (IOException e2) {
                                                        StringBuilder sb4 = StringBuilderCache.get();
                                                        sb4.append("readZipFile error: ");
                                                        sb4.append(e2.getMessage());
                                                        AnimaXLog.LIZ("UnzipUtil", StringBuilderCache.release(sb4));
                                                    }
                                                    try {
                                                        break;
                                                    } catch (IOException e3) {
                                                        StringBuilder sb5 = StringBuilderCache.get();
                                                        sb5.append("close bufferedOutputStream error: ");
                                                        sb5.append(e3.getMessage());
                                                        AnimaXLog.LIZ("UnzipUtil", StringBuilderCache.release(sb5));
                                                    }
                                                }
                                                bufferedOutputStream.close();
                                            } catch (FileNotFoundException e4) {
                                                StringBuilder sb6 = StringBuilderCache.get();
                                                sb6.append("extractFile, create FileOutputStream error: ");
                                                sb6.append(e4.getMessage());
                                                AnimaXLog.LIZ("UnzipUtil", StringBuilderCache.release(sb6));
                                            }
                                        }
                                    }
                                    try {
                                        zipInputStream.closeEntry();
                                    } catch (IOException e5) {
                                        StringBuilder sb7 = StringBuilderCache.get();
                                        sb7.append("closeEntry error: ");
                                        sb7.append(e5.getMessage());
                                        AnimaXLog.LIZ("UnzipUtil", StringBuilderCache.release(sb7));
                                    }
                                }
                            } catch (IOException e6) {
                                StringBuilder sb8 = StringBuilderCache.get();
                                sb8.append("getNextEntry error: ");
                                sb8.append(e6.getMessage());
                                AnimaXLog.LIZ("UnzipUtil", StringBuilderCache.release(sb8));
                            }
                            try {
                                break;
                            } catch (IOException e7) {
                                StringBuilder sb9 = StringBuilderCache.get();
                                sb9.append("zipInputStream close error: ");
                                sb9.append(e7.getMessage());
                                AnimaXLog.LIZ("UnzipUtil", StringBuilderCache.release(sb9));
                            }
                        }
                        zipInputStream.close();
                        c1787050wUm = new C1787050wUm();
                    }
                } catch (FileNotFoundException e8) {
                    StringBuilder sb10 = StringBuilderCache.get();
                    sb10.append("new FileInputStream error: ");
                    sb10.append(e8.getMessage());
                    AnimaXLog.LIZ("UnzipUtil", StringBuilderCache.release(sb10));
                    c1787050wUm = new C1787050wUm("open zip file error");
                }
                if (!c1787050wUm.LIZ) {
                    return new UnzipResult(c1787050wUm.LIZIZ, null);
                }
                return new UnzipResult(null, str2);
            }
            return new UnzipResult("UnzippedFilePath is null.", null);
        }
        return new UnzipResult("ZippedFilePath is null.", null);
    }
}
