package org.bouncycastle.i18n;

import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.Locale;
import java.util.TimeZone;

/* loaded from: classes41.dex */
public class MessageBundle extends TextBundle {
    public MessageBundle(String str, String str2) {
        super(str, str2);
    }

    public MessageBundle(String str, String str2, String str3) {
        super(str, str2, str3);
    }

    public MessageBundle(String str, String str2, String str3, Object[] objArr) {
        super(str, str2, str3, objArr);
    }

    public MessageBundle(String str, String str2, Object[] objArr) {
        super(str, str2, objArr);
    }

    public String getTitle(Locale locale) {
        return getEntry(MiPushMessage.KEY_TITLE, locale, TimeZone.getDefault());
    }

    public String getTitle(Locale locale, TimeZone timeZone) {
        return getEntry(MiPushMessage.KEY_TITLE, locale, timeZone);
    }
}
