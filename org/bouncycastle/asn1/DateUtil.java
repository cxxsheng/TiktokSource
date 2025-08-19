package org.bouncycastle.asn1;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

/* loaded from: classes21.dex */
public class DateUtil {
    public static Long ZERO = longValueOf(0);
    public static final Map localeCache = new HashMap();
    public static Locale EN_Locale = forEN();

    public static Date epochAdjust(Date date) {
        Locale locale = Locale.getDefault();
        if (locale == null) {
            return date;
        }
        Map map = localeCache;
        synchronized (map) {
            Long lLongValueOf = (Long) map.get(locale);
            if (lLongValueOf == null) {
                long time = new SimpleDateFormat("yyyyMMddHHmmssz").parse("19700101000000GMT+00:00").getTime();
                lLongValueOf = time == 0 ? ZERO : longValueOf(time);
                map.put(locale, lLongValueOf);
            }
            if (lLongValueOf != ZERO) {
                return new Date(date.getTime() - lLongValueOf.longValue());
            }
            return date;
        }
    }

    public static Locale forEN() {
        if ("en".equalsIgnoreCase(Locale.getDefault().getLanguage())) {
            return Locale.getDefault();
        }
        Locale[] availableLocales = Locale.getAvailableLocales();
        for (int i = 0; i != availableLocales.length; i++) {
            if ("en".equalsIgnoreCase(availableLocales[i].getLanguage())) {
                return availableLocales[i];
            }
        }
        return Locale.getDefault();
    }

    public static Long longValueOf(long j) {
        return Long.valueOf(j);
    }
}
