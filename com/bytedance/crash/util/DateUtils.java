package com.bytedance.crash.util;

import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Locale;

/* loaded from: classes16.dex */
public class DateUtils {
    public static DateFormat LIZ;
    public static DateFormat LIZIZ;
    public static DateFormat LIZJ;
    public static DateFormat LIZLLL;

    public static DateFormat getDateInstance() {
        if (LIZ == null) {
            LIZ = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.getDefault());
        }
        return LIZ;
    }
}
