package com.bytedance.pangle.util;

import android.text.TextUtils;
import java.io.File;

/* loaded from: classes3.dex */
public final class c {
    public static String[] a(File file) throws Exception {
        String[] strArrA = com.bytedance.pangle.util.a.b.a(file);
        if (TextUtils.isEmpty(strArrA[0])) {
            return com.bytedance.pangle.util.a.a.a(file);
        }
        return strArrA;
    }
}
