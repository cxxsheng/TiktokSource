package com.ss.bytertc.engine.utils;

import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.bytertc.base.utils.RtcContextUtils;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;

/* loaded from: classes3.dex */
public class EffectBeautyResource {
    public static String GetEffectComposeMakeupPath() throws IOException {
        Context applicationContext = RtcContextUtils.getApplicationContext();
        File file = new File(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(applicationContext), "basic_beauty");
        copyAssetFolder(applicationContext, "basic_beauty", file.getAbsolutePath());
        return file.getAbsolutePath();
    }

    public static boolean copyAssetFile(Context context, String str, String str2) throws IOException {
        try {
            File file = new File(str2);
            if (file.exists()) {
                return true;
            }
            InputStream inputStreamOpen = context.getAssets().open(str);
            if (inputStreamOpen == null) {
                return false;
            }
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            byte[] bArr = new byte[1024];
            while (true) {
                int i = inputStreamOpen.read(bArr);
                if (i != -1) {
                    fileOutputStream.write(bArr, 0, i);
                } else {
                    inputStreamOpen.close();
                    fileOutputStream.close();
                    return true;
                }
            }
        } catch (IOException e) {
            CatcherTrace.reportThrowable(e, "c.s.byt.eng.ut.EffectBeautyResource", "copass1fi", "java/io/IOException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return false;
        }
    }

    public static boolean copyAssetFolder(Context context, String str, String str2) throws IOException {
        try {
            String[] list = context.getAssets().list(str);
            if (list == null) {
                return false;
            }
            if (list.length == 0) {
                return copyAssetFile(context, str, str2);
            }
            boolean zMkdirs = new File(str2).mkdirs();
            for (String str3 : list) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(str);
                String str4 = File.separator;
                sb.append(str4);
                sb.append(str3);
                String strRelease = StringBuilderCache.release(sb);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(str2);
                sb2.append(str4);
                sb2.append(str3);
                zMkdirs &= copyAssetFolder(context, strRelease, StringBuilderCache.release(sb2));
            }
            return zMkdirs;
        } catch (IOException e) {
            CatcherTrace.reportThrowable(e, "c.s.byt.eng.ut.EffectBeautyResource", "copyAssetFolder", "java/io/IOException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return false;
        }
    }
}
