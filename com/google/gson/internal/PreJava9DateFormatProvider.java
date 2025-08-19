package com.google.gson.internal;

import com.bytedance.memoryx.StringBuilderCache;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Locale;

/* loaded from: classes3.dex */
public class PreJava9DateFormatProvider {
    public static DateFormat getUSDateFormat(int i) {
        return new SimpleDateFormat(getDateFormatPattern(i), Locale.US);
    }

    public static String getDateFormatPattern(int i) {
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i == 3) {
                        return "M/d/yy";
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("Unknown DateFormat style: ");
                    sb.append(i);
                    throw new IllegalArgumentException(StringBuilderCache.release(sb));
                }
                return "MMM d, y";
            }
            return "MMMM d, y";
        }
        return "EEEE, MMMM d, y";
    }

    public static String getDatePartOfDateTimePattern(int i) {
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i == 3) {
                        return "M/d/yy";
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("Unknown DateFormat style: ");
                    sb.append(i);
                    throw new IllegalArgumentException(StringBuilderCache.release(sb));
                }
                return "MMM d, yyyy";
            }
            return "MMMM d, yyyy";
        }
        return "EEEE, MMMM d, yyyy";
    }

    public static String getTimePartOfDateTimePattern(int i) {
        if (i != 0 && i != 1) {
            if (i != 2) {
                if (i == 3) {
                    return "h:mm a";
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Unknown DateFormat style: ");
                sb.append(i);
                throw new IllegalArgumentException(StringBuilderCache.release(sb));
            }
            return "h:mm:ss a";
        }
        return "h:mm:ss a z";
    }

    public static DateFormat getUSDateTimeFormat(int i, int i2) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(getDatePartOfDateTimePattern(i));
        sb.append(" ");
        sb.append(getTimePartOfDateTimePattern(i2));
        return new SimpleDateFormat(StringBuilderCache.release(sb), Locale.US);
    }
}
