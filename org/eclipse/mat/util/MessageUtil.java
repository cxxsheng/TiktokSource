package org.eclipse.mat.util;

import com.GlobalProxyLancet;
import java.io.IOException;
import java.text.MessageFormat;
import java.util.Properties;

/* loaded from: classes41.dex */
public final class MessageUtil {
    public static final MessageUtil instance = new MessageUtil();
    public final Properties props;

    public MessageUtil() throws IOException {
        Properties properties = new Properties();
        this.props = properties;
        try {
            properties.load(MessageUtil.class.getClassLoader().getResourceAsStream("messages.properties"));
        } catch (IOException e) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            throw new RuntimeException("MessageUtil initialization failed.", e);
        }
    }

    public static String format(String str, Object... objArr) {
        String str2 = (String) instance.props.get(str);
        if (str2 != null) {
            return MessageFormat.format(str2, objArr);
        }
        return str;
    }
}
