package com.coremedia.iso;

import O.O;
import com.GlobalProxyLancet;
import com.coremedia.iso.boxes.Box;
import com.coremedia.iso.boxes.UserBox;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.xiaomi.mipush.sdk.Constants;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.InvocationTargetException;
import java.net.URL;
import java.util.Enumeration;
import java.util.Properties;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* loaded from: classes3.dex */
public class PropertyBoxParserImpl extends AbstractBoxParser {
    public static String[] EMPTY_STRING_ARRAY = new String[0];
    public Properties mapping;
    public Pattern constuctorPattern = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("(.*)\\((.*?)\\)");
    public StringBuilder buildLookupStrings = new StringBuilder();
    public ThreadLocal<String> clazzName = new ThreadLocal<>();
    public ThreadLocal<String[]> param = new ThreadLocal<>();

    public PropertyBoxParserImpl(Properties properties) {
        this.mapping = properties;
    }

    public PropertyBoxParserImpl(String... strArr) throws IOException {
        InputStream resourceAsStream = getClass().getResourceAsStream("/isoparser-default.properties");
        try {
            Properties properties = new Properties();
            this.mapping = properties;
            try {
                properties.load(resourceAsStream);
                ClassLoader contextClassLoader = ThreadMethodProxy.currentThread().getContextClassLoader();
                Enumeration<URL> resources = (contextClassLoader == null ? ClassLoader.getSystemClassLoader() : contextClassLoader).getResources("isoparser-custom.properties");
                while (resources.hasMoreElements()) {
                    InputStream inputStreamOpenStream = resources.nextElement().openStream();
                    try {
                        this.mapping.load(inputStreamOpenStream);
                        inputStreamOpenStream.close();
                    } catch (Throwable th) {
                        inputStreamOpenStream.close();
                        throw th;
                    }
                }
                for (String str : strArr) {
                    this.mapping.load(getClass().getResourceAsStream(str));
                }
                try {
                    resourceAsStream.close();
                } catch (IOException e) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
            } catch (IOException e2) {
                throw new RuntimeException(e2);
            }
        } catch (Throwable th2) {
            try {
                resourceAsStream.close();
                throw th2;
            } catch (IOException e3) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e3);
                throw th2;
            }
        }
    }

    @Override // com.coremedia.iso.AbstractBoxParser
    public Box createBox(String str, byte[] bArr, String str2) {
        invoke(str, bArr, str2);
        String[] strArr = this.param.get();
        try {
            Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(this.clazzName.get());
            if (strArr.length > 0) {
                Class<?>[] clsArr = new Class[strArr.length];
                Object[] objArr = new Object[strArr.length];
                for (int i = 0; i < strArr.length; i++) {
                    if ("userType".equals(strArr[i])) {
                        objArr[i] = bArr;
                        clsArr[i] = byte[].class;
                    } else if ("type".equals(strArr[i])) {
                        objArr[i] = str;
                        clsArr[i] = String.class;
                    } else if ("parent".equals(strArr[i])) {
                        objArr[i] = str2;
                        clsArr[i] = String.class;
                    } else {
                        throw new InternalError(O.C("No such param: ", strArr[i]));
                    }
                }
                return (Box) clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getConstructor(clsArr).newInstance(objArr);
            }
            return (Box) clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.newInstance();
        } catch (ClassNotFoundException e) {
            throw new RuntimeException(e);
        } catch (IllegalAccessException e2) {
            throw new RuntimeException(e2);
        } catch (InstantiationException e3) {
            throw new RuntimeException(e3);
        } catch (NoSuchMethodException e4) {
            throw new RuntimeException(e4);
        } catch (InvocationTargetException e5) {
            throw new RuntimeException(e5);
        }
    }

    public void invoke(String str, byte[] bArr, String str2) {
        String property;
        String[] strArrSplit;
        if (bArr != null) {
            if (UserBox.TYPE.equals(str)) {
                property = this.mapping.getProperty("uuid[" + Hex.encodeHex(bArr).toUpperCase() + "]");
                if (property == null) {
                    property = this.mapping.getProperty(String.valueOf(str2) + "-uuid[" + Hex.encodeHex(bArr).toUpperCase() + "]");
                    if (property == null) {
                        property = this.mapping.getProperty(UserBox.TYPE);
                        if (property == null && (property = this.mapping.getProperty("default")) == null) {
                            throw new RuntimeException("No box object found for " + str);
                        }
                    }
                }
            } else {
                throw new RuntimeException("we have a userType but no uuid box type. Something's wrong");
            }
        } else {
            property = this.mapping.getProperty(str);
            if (property == null) {
                StringBuilder sb = this.buildLookupStrings;
                sb.append(str2);
                sb.append('-');
                sb.append(str);
                String string = sb.toString();
                this.buildLookupStrings.setLength(0);
                property = this.mapping.getProperty(string);
                if (property == null) {
                    throw new RuntimeException("No box object found for " + str);
                }
            }
        }
        if (!property.endsWith(")")) {
            this.param.set(EMPTY_STRING_ARRAY);
            this.clazzName.set(property);
            return;
        }
        Matcher matcher = this.constuctorPattern.matcher(property);
        if (matcher.matches()) {
            this.clazzName.set(matcher.group(1));
            if (matcher.group(2).length() == 0) {
                this.param.set(EMPTY_STRING_ARRAY);
                return;
            }
            ThreadLocal<String[]> threadLocal = this.param;
            if (matcher.group(2).length() > 0) {
                strArrSplit = matcher.group(2).split(Constants.ACCEPT_TIME_SEPARATOR_SP);
            } else {
                strArrSplit = new String[0];
            }
            threadLocal.set(strArrSplit);
            return;
        }
        throw new RuntimeException("Cannot work with that constructor: ".concat(property));
    }
}
