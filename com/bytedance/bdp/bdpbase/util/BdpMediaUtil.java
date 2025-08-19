package com.bytedance.bdp.bdpbase.util;

import O.O;
import android.graphics.Bitmap;
import android.media.MediaMetadataRetriever;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;

/* loaded from: classes3.dex */
public class BdpMediaUtil {
    public static int getMediaDuration(String str) throws IllegalArgumentException {
        if (TextUtils.isEmpty(str)) {
            return 0;
        }
        try {
            MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
            mediaMetadataRetriever.setDataSource(str);
            return Integer.parseInt(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata(mediaMetadataRetriever, 9));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bd.bdp.uti.bdp19", "gmeddu", "java/lang/Exception", ProfileManager.VERSION);
            return 0;
        }
    }

    public static String compressImg(String str, int i) throws Throwable {
        FileOutputStream fileOutputStream;
        File file = new File(str);
        if (file.exists() && file.length() >= i) {
            Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile(str);
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            int length = (int) ((i * 100) / file.length());
            bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile.compress(Bitmap.CompressFormat.JPEG, length, byteArrayOutputStream);
            while (byteArrayOutputStream.toByteArray().length > i && length > 0) {
                byteArrayOutputStream.reset();
                length -= 10;
                bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile.compress(Bitmap.CompressFormat.JPEG, length, byteArrayOutputStream);
            }
            new StringBuilder();
            String strC = O.C(file.getAbsoluteFile().getParent(), "/com_", file.getName());
            FileOutputStream fileOutputStream2 = null;
            try {
                try {
                    try {
                        fileOutputStream = new FileOutputStream(new File(strC));
                    } catch (Throwable th) {
                        th = th;
                    }
                } catch (Exception e) {
                    e = e;
                }
            } catch (IOException e2) {
                CatcherTrace.reportThrowable(e2, "c.b.bd.bdp.uti.bdp19", "com3img", "java/io/IOException", ProfileManager.VERSION);
            }
            try {
                byteArrayOutputStream.writeTo(fileOutputStream);
                fileOutputStream.close();
                return strC;
            } catch (Exception e3) {
                e = e3;
                fileOutputStream2 = fileOutputStream;
                CatcherTrace.reportThrowable(e, "c.b.bd.bdp.uti.bdp19", "com3img", "java/lang/Exception", ProfileManager.VERSION);
                if (fileOutputStream2 != null) {
                    fileOutputStream2.close();
                    return strC;
                }
                return strC;
            } catch (Throwable th2) {
                th = th2;
                fileOutputStream2 = fileOutputStream;
                if (fileOutputStream2 != null) {
                    try {
                        fileOutputStream2.close();
                        throw th;
                    } catch (IOException e4) {
                        CatcherTrace.reportThrowable(e4, "c.b.bd.bdp.uti.bdp19", "com3img", "java/io/IOException", ProfileManager.VERSION);
                        throw th;
                    }
                }
                throw th;
            }
        }
        return str;
    }
}
