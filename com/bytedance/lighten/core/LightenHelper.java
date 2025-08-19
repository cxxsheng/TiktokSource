package com.bytedance.lighten.core;

import X.InterfaceC1214770hbk;
import android.net.Uri;
import android.text.TextUtils;
import java.io.File;

/* loaded from: classes54.dex */
public class LightenHelper {
    public static String getImageFilePath(String str) {
        InterfaceC1214770hbk interfaceC1214770hbkLIZ;
        File fileLJII;
        if (TextUtils.isEmpty(str) || (interfaceC1214770hbkLIZ = Lighten.LIZ()) == null || (fileLJII = interfaceC1214770hbkLIZ.LJII(Uri.parse(str))) == null) {
            return "";
        }
        return fileLJII.getAbsolutePath();
    }

    public static boolean isImageDownloaded(String str) {
        InterfaceC1214770hbk interfaceC1214770hbkLIZ;
        if (TextUtils.isEmpty(str) || (interfaceC1214770hbkLIZ = Lighten.LIZ()) == null) {
            return false;
        }
        return interfaceC1214770hbkLIZ.LJIIIIZZ(Uri.parse(str));
    }
}
