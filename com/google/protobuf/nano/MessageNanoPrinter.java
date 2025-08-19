package com.google.protobuf.nano;

import com.GlobalProxyLancet;
import com.bytedance.android.live.browser.jsbridge.newmethods.FetchV3Method;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import java.lang.reflect.Array;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;

/* loaded from: classes3.dex */
public final class MessageNanoPrinter {
    public static String deCamelCaseify(String str) {
        StringBuffer stringBuffer = new StringBuffer();
        for (int i = 0; i < str.length(); i++) {
            char cCharAt = str.charAt(i);
            if (i == 0) {
                stringBuffer.append(Character.toLowerCase(cCharAt));
            } else if (Character.isUpperCase(cCharAt)) {
                stringBuffer.append('_');
                stringBuffer.append(Character.toLowerCase(cCharAt));
            } else {
                stringBuffer.append(cCharAt);
            }
        }
        return stringBuffer.toString();
    }

    public static String escapeString(String str) {
        int length = str.length();
        StringBuilder sb = new StringBuilder(length);
        for (int i = 0; i < length; i++) {
            char cCharAt = str.charAt(i);
            if (cCharAt >= ' ' && cCharAt <= '~' && cCharAt != '\"' && cCharAt != '\'') {
                sb.append(cCharAt);
            } else {
                sb.append(String.format("\\u%04x", Integer.valueOf(cCharAt)));
            }
        }
        return sb.toString();
    }

    public static String sanitizeString(String str) {
        if (!str.startsWith("http") && str.length() > 200) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str.substring(0, CameraPositionSearchWaitTime.DEFAULT));
            sb.append("[...]");
            str = StringBuilderCache.release(sb);
        }
        return escapeString(str);
    }

    public static <T extends MessageNano> String print(T t2) throws SecurityException, IllegalArgumentException {
        if (t2 == null) {
            return "";
        }
        StringBuffer stringBuffer = new StringBuffer();
        try {
            print(null, t2, new StringBuffer(), stringBuffer);
            return stringBuffer.toString();
        } catch (IllegalAccessException e) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Error printing proto: ");
            sb.append(e.getMessage());
            return StringBuilderCache.release(sb);
        } catch (InvocationTargetException e2) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("Error printing proto: ");
            sb2.append(e2.getMessage());
            return StringBuilderCache.release(sb2);
        }
    }

    public static void appendQuotedBytes(byte[] bArr, StringBuffer stringBuffer) {
        if (bArr == null) {
            stringBuffer.append("\"\"");
            return;
        }
        stringBuffer.append('\"');
        for (byte b : bArr) {
            int i = b & 255;
            if (i != 92 && i != 34) {
                if (i >= 32 && i < 127) {
                    stringBuffer.append((char) i);
                } else {
                    stringBuffer.append(String.format("\\%03o", Integer.valueOf(i)));
                }
            } else {
                stringBuffer.append('\\');
                stringBuffer.append((char) i);
            }
        }
        stringBuffer.append('\"');
    }

    public static void print(String str, Object obj, StringBuffer stringBuffer, StringBuffer stringBuffer2) throws IllegalAccessException, SecurityException, IllegalArgumentException {
        if (obj != null) {
            if (obj instanceof MessageNano) {
                int length = stringBuffer.length();
                if (str != null) {
                    stringBuffer2.append(stringBuffer);
                    stringBuffer2.append(deCamelCaseify(str));
                    stringBuffer2.append(" <\n");
                    stringBuffer.append("  ");
                }
                Class<?> cls = obj.getClass();
                for (Field field : cls.getFields()) {
                    int modifiers = field.getModifiers();
                    String name = field.getName();
                    if (!"cachedSize".equals(name) && (modifiers & 1) == 1 && (modifiers & 8) != 8 && !name.startsWith("_") && !name.endsWith("_")) {
                        Class<?> type = field.getType();
                        Object obj2 = field.get(obj);
                        if (type.isArray()) {
                            if (type.getComponentType() == Byte.TYPE) {
                                print(name, obj2, stringBuffer, stringBuffer2);
                            } else if (obj2 != null) {
                                int length2 = Array.getLength(obj2);
                                for (int i = 0; i < length2; i++) {
                                    print(name, Array.get(obj2, i), stringBuffer, stringBuffer2);
                                }
                            }
                        } else {
                            print(name, obj2, stringBuffer, stringBuffer2);
                        }
                    }
                }
                for (Method method : cls.getMethods()) {
                    String name2 = method.getName();
                    if (name2.startsWith("set")) {
                        String strSubstring = name2.substring(3);
                        try {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("has");
                            sb.append(strSubstring);
                            if (((Boolean) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(cls.getMethod(StringBuilderCache.release(sb), new Class[0]), obj, new Object[0])).booleanValue()) {
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append(FetchV3Method.METHOD_GET);
                                sb2.append(strSubstring);
                                print(strSubstring, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(cls.getMethod(StringBuilderCache.release(sb2), new Class[0]), obj, new Object[0]), stringBuffer, stringBuffer2);
                            }
                        } catch (NoSuchMethodException unused) {
                        }
                    }
                }
                if (str != null) {
                    stringBuffer.setLength(length);
                    stringBuffer2.append(stringBuffer);
                    stringBuffer2.append(">\n");
                    return;
                }
                return;
            }
            if (obj instanceof Map) {
                String strDeCamelCaseify = deCamelCaseify(str);
                for (Map.Entry entry : ((Map) obj).entrySet()) {
                    stringBuffer2.append(stringBuffer);
                    stringBuffer2.append(strDeCamelCaseify);
                    stringBuffer2.append(" <\n");
                    int length3 = stringBuffer.length();
                    stringBuffer.append("  ");
                    print("key", entry.getKey(), stringBuffer, stringBuffer2);
                    print("value", entry.getValue(), stringBuffer, stringBuffer2);
                    stringBuffer.setLength(length3);
                    stringBuffer2.append(stringBuffer);
                    stringBuffer2.append(">\n");
                }
                return;
            }
            String strDeCamelCaseify2 = deCamelCaseify(str);
            stringBuffer2.append(stringBuffer);
            stringBuffer2.append(strDeCamelCaseify2);
            stringBuffer2.append(": ");
            if (obj instanceof String) {
                String strSanitizeString = sanitizeString((String) obj);
                stringBuffer2.append("\"");
                stringBuffer2.append(strSanitizeString);
                stringBuffer2.append("\"");
            } else if (obj instanceof byte[]) {
                appendQuotedBytes((byte[]) obj, stringBuffer2);
            } else {
                stringBuffer2.append(obj);
            }
            stringBuffer2.append("\n");
        }
    }
}
