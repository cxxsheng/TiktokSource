package com.ss.android.socialbase.appdownloader.util;

import android.text.TextUtils;

/* loaded from: classes3.dex */
public class VIVOUtils {
    public static boolean shouldInsertInstallPassword() {
        if (TextUtils.isEmpty(RomUtils.getProp("persist.vivo.install.account.verify"))) {
            return true;
        }
        return !"0".equals(r2);
    }
}
