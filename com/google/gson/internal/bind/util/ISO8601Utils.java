package com.google.gson.internal.bind.util;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.Locale;
import java.util.TimeZone;

/* loaded from: classes21.dex */
public class ISO8601Utils {
    public static final TimeZone TIMEZONE_UTC = TimeZone.getTimeZone("UTC");

    public static String format(Date date) {
        return format(date, false, TIMEZONE_UTC);
    }

    public static String format(Date date, boolean z) {
        return format(date, z, TIMEZONE_UTC);
    }

    public static int indexOfNonDigit(String str, int i) {
        while (i < str.length()) {
            char cCharAt = str.charAt(i);
            if (cCharAt >= '0' && cCharAt <= '9') {
                i++;
            } else {
                return i;
            }
        }
        return str.length();
    }

    /* JADX WARN: Not initialized variable reg: 3, insn: 0x01b2: IF  (r3 I:??[int, boolean, OBJECT, ARRAY, byte, short, char]) != (0 ??[int, boolean, OBJECT, ARRAY, byte, short, char])  -> B:86:0x0203 (LINE:34079154), block:B:77:0x01b2 */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00c5 A[Catch: IndexOutOfBoundsException | NumberFormatException | IllegalArgumentException -> 0x01ad, IndexOutOfBoundsException -> 0x01af, NumberFormatException -> 0x01b1, TryCatch #2 {IndexOutOfBoundsException | NumberFormatException | IllegalArgumentException -> 0x01ad, blocks: (B:2:0x0000, B:4:0x0015, B:5:0x0017, B:7:0x0023, B:8:0x0025, B:10:0x0034, B:12:0x003a, B:16:0x0051, B:18:0x0061, B:19:0x0063, B:21:0x006f, B:22:0x0071, B:24:0x0077, B:28:0x0081, B:33:0x0091, B:35:0x0099, B:38:0x00b0, B:44:0x00bf, B:46:0x00c5, B:48:0x00cc, B:49:0x00d0, B:68:0x018a, B:69:0x01a4, B:54:0x0109, B:56:0x0113, B:57:0x0123, B:59:0x0130, B:61:0x0138, B:63:0x0156, B:65:0x0164, B:66:0x0185, B:67:0x0186, B:70:0x01a5, B:71:0x01ac, B:39:0x00b3), top: B:87:0x0000 }] */
    /* JADX WARN: Removed duplicated region for block: B:70:0x01a5 A[Catch: IndexOutOfBoundsException | NumberFormatException | IllegalArgumentException -> 0x01ad, IndexOutOfBoundsException -> 0x01af, NumberFormatException -> 0x01b1, TryCatch #2 {IndexOutOfBoundsException | NumberFormatException | IllegalArgumentException -> 0x01ad, blocks: (B:2:0x0000, B:4:0x0015, B:5:0x0017, B:7:0x0023, B:8:0x0025, B:10:0x0034, B:12:0x003a, B:16:0x0051, B:18:0x0061, B:19:0x0063, B:21:0x006f, B:22:0x0071, B:24:0x0077, B:28:0x0081, B:33:0x0091, B:35:0x0099, B:38:0x00b0, B:44:0x00bf, B:46:0x00c5, B:48:0x00cc, B:49:0x00d0, B:68:0x018a, B:69:0x01a4, B:54:0x0109, B:56:0x0113, B:57:0x0123, B:59:0x0130, B:61:0x0138, B:63:0x0156, B:65:0x0164, B:66:0x0185, B:67:0x0186, B:70:0x01a5, B:71:0x01ac, B:39:0x00b3), top: B:87:0x0000 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.util.Date parse(java.lang.String r15, java.text.ParsePosition r16) throws java.text.ParseException {
        /*
            Method dump skipped, instructions count: 535
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.gson.internal.bind.util.ISO8601Utils.parse(java.lang.String, java.text.ParsePosition):java.util.Date");
    }

    public static boolean checkOffset(String str, int i, char c) {
        if (i < str.length() && str.charAt(i) == c) {
            return true;
        }
        return false;
    }

    public static void padInt(StringBuilder sb, int i, int i2) {
        String string = Integer.toString(i);
        for (int length = i2 - string.length(); length > 0; length--) {
            sb.append('0');
        }
        sb.append(string);
    }

    public static int parseInt(String str, int i, int i2) {
        int i3;
        int i4;
        if (i >= 0 && i2 <= str.length() && i <= i2) {
            if (i < i2) {
                i4 = i + 1;
                int iDigit = Character.digit(str.charAt(i), 10);
                if (iDigit >= 0) {
                    i3 = -iDigit;
                } else {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("Invalid number: ");
                    sb.append(str.substring(i, i2));
                    throw new NumberFormatException(StringBuilderCache.release(sb));
                }
            } else {
                i3 = 0;
                i4 = i;
            }
            while (i4 < i2) {
                int i5 = i4 + 1;
                int iDigit2 = Character.digit(str.charAt(i4), 10);
                if (iDigit2 >= 0) {
                    i3 = (i3 * 10) - iDigit2;
                    i4 = i5;
                } else {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("Invalid number: ");
                    sb2.append(str.substring(i, i2));
                    throw new NumberFormatException(StringBuilderCache.release(sb2));
                }
            }
            return -i3;
        }
        throw new NumberFormatException(str);
    }

    public static String format(Date date, boolean z, TimeZone timeZone) {
        int i;
        int i2;
        GregorianCalendar gregorianCalendar = new GregorianCalendar(timeZone, Locale.US);
        gregorianCalendar.setTime(date);
        if (z) {
            i = 4;
        } else {
            i = 0;
        }
        int i3 = 19 + i;
        if (timeZone.getRawOffset() == 0) {
            i2 = 1;
        } else {
            i2 = 6;
        }
        StringBuilder sb = new StringBuilder(i3 + i2);
        padInt(sb, gregorianCalendar.get(1), 4);
        char c = '-';
        sb.append('-');
        padInt(sb, gregorianCalendar.get(2) + 1, 2);
        sb.append('-');
        padInt(sb, gregorianCalendar.get(5), 2);
        sb.append('T');
        padInt(sb, gregorianCalendar.get(11), 2);
        sb.append(':');
        padInt(sb, gregorianCalendar.get(12), 2);
        sb.append(':');
        padInt(sb, gregorianCalendar.get(13), 2);
        if (z) {
            sb.append('.');
            padInt(sb, gregorianCalendar.get(14), 3);
        }
        int offset = timeZone.getOffset(gregorianCalendar.getTimeInMillis());
        if (offset != 0) {
            int i4 = offset / 60000;
            int iAbs = Math.abs(i4 / 60);
            int iAbs2 = Math.abs(i4 % 60);
            if (offset >= 0) {
                c = '+';
            }
            sb.append(c);
            padInt(sb, iAbs, 2);
            sb.append(':');
            padInt(sb, iAbs2, 2);
        } else {
            sb.append('Z');
        }
        return sb.toString();
    }
}
