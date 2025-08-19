package com.bytedance.pangle.util;

import O.O;
import android.content.Context;
import android.text.TextUtils;
import com.bytedance.pangle.Zeus;
import com.bytedance.pangle.log.ZeusLogger;
import java.io.File;

/* loaded from: classes3.dex */
public final class b {
    public static String a;

    public static boolean a() {
        try {
            if ((Zeus.getAppApplication().getApplicationInfo().flags & 2) == 0) {
                return false;
            }
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    public static String a(Context context) {
        if (a == null) {
            String[] strArrA = c.a(new File(context.getApplicationInfo().sourceDir));
            String str = strArrA[0];
            a = str;
            if (TextUtils.isEmpty(str)) {
                ZeusLogger.w("Zeus/init_pangle", O.C("getHostIdentity failed. Reason: ", strArrA[2]));
            }
        }
        return a;
    }
}
