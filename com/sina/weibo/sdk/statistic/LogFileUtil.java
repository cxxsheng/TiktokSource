package com.sina.weibo.sdk.statistic;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.sina.weibo.sdk.utils.LogUtil;
import com.sina.weibo.sdk.utils.MD5;
import com.xiaomi.mipush.sdk.Constants;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

/* loaded from: classes3.dex */
public class LogFileUtil {
    public static String getSDPath() {
        File fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalStorageDirectory;
        if (!GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalStorageState().equals("mounted") || (fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalStorageDirectory = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalStorageDirectory()) == null) {
            return null;
        }
        return fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalStorageDirectory.toString();
    }

    public static String getAppLogs(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        return readStringFromFile(str);
    }

    public static boolean delete(String str) {
        File file = new File(str);
        if (!file.exists() || !file.isFile()) {
            return false;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
        return true;
    }

    public static String getAppLogPath(String str) {
        String strRelease;
        if (LogReport.getPackageName() != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(MD5.hexdigest(LogReport.getPackageName()));
            sb.append("/");
            strRelease = StringBuilderCache.release(sb);
        } else {
            strRelease = "";
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(getSDPath());
        sb2.append("/sina/weibo/.applogs/");
        sb2.append(strRelease);
        sb2.append(str);
        sb2.append(".txt");
        return StringBuilderCache.release(sb2);
    }

    public static String readStringFromFile(String str) throws Throwable {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        File file = new File(str);
        if (!file.isFile() || !file.exists()) {
            return "";
        }
        StringBuilder sb = new StringBuilder((int) file.length());
        BufferedReader bufferedReader = null;
        try {
            try {
                try {
                    BufferedReader bufferedReader2 = new BufferedReader(new FileReader(file));
                    while (true) {
                        try {
                            String line = bufferedReader2.readLine();
                            if (line == null) {
                                break;
                            }
                            sb.append(line);
                        } catch (IOException e) {
                            e = e;
                            bufferedReader = bufferedReader2;
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                            if (bufferedReader != null) {
                                bufferedReader.close();
                            }
                            return sb.toString();
                        } catch (OutOfMemoryError e2) {
                            e = e2;
                            bufferedReader = bufferedReader2;
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                            if (bufferedReader != null) {
                                bufferedReader.close();
                            }
                            return sb.toString();
                        } catch (Throwable th) {
                            th = th;
                            bufferedReader = bufferedReader2;
                            if (bufferedReader != null) {
                                try {
                                    bufferedReader.close();
                                } catch (IOException unused) {
                                }
                            }
                            throw th;
                        }
                    }
                    bufferedReader2.close();
                } catch (Throwable th2) {
                    th = th2;
                }
            } catch (IOException e3) {
                e = e3;
            } catch (OutOfMemoryError e4) {
                e = e4;
            }
        } catch (IOException unused2) {
        }
        return sb.toString();
    }

    public static synchronized void writeToFile(String str, String str2, boolean z) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("filePath:");
        sb.append(str);
        LogUtil.i("WBAgent", StringBuilderCache.release(sb));
        if (str2 != null && str2.length() != 0) {
            StringBuilder sb2 = new StringBuilder(str2);
            if (sb2.charAt(0) == '[') {
                sb2.replace(0, 1, "");
            }
            if (sb2.charAt(sb2.length() - 1) != ',') {
                sb2.replace(sb2.length() - 1, sb2.length(), Constants.ACCEPT_TIME_SEPARATOR_SP);
            }
            File file = new File(str);
            FileWriter fileWriter = null;
            try {
                File parentFile = file.getParentFile();
                if (!parentFile.exists()) {
                    parentFile.mkdirs();
                }
                if (!file.exists()) {
                    file.createNewFile();
                } else if (file.lastModified() > 0 && System.currentTimeMillis() - file.lastModified() > 86400000) {
                    z = false;
                }
                FileWriter fileWriter2 = new FileWriter(file, z);
                try {
                    fileWriter2.write(sb2.toString());
                    fileWriter2.flush();
                    try {
                        fileWriter2.close();
                    } catch (IOException e) {
                        e = e;
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    }
                } catch (IOException unused) {
                    fileWriter = fileWriter2;
                    try {
                        fileWriter.close();
                    } catch (IOException e2) {
                        e = e2;
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    }
                } catch (Throwable th) {
                    try {
                        fileWriter2.close();
                    } catch (IOException e3) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e3);
                        throw th;
                    }
                }
            } catch (IOException unused2) {
                if (0 != 0) {
                    fileWriter.close();
                }
            } catch (Throwable th2) {
            }
        }
    }
}
