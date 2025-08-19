package com.google.protobuf;

import com.bytedance.android.live.browser.jsbridge.newmethods.FetchV3Method;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.protobuf.GeneratedMessageLite;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeSet;

/* loaded from: classes48.dex */
public final class MessageLiteToString {
    public static final String camelCaseToSnakeCase(String str) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < str.length(); i++) {
            char cCharAt = str.charAt(i);
            if (Character.isUpperCase(cCharAt)) {
                sb.append("_");
            }
            sb.append(Character.toLowerCase(cCharAt));
        }
        return sb.toString();
    }

    public static boolean isDefaultValue(Object obj) {
        if (obj instanceof Boolean) {
            return !((Boolean) obj).booleanValue();
        }
        if (obj instanceof Integer) {
            if (((Integer) obj).intValue() == 0) {
                return true;
            }
            return false;
        }
        if (obj instanceof Float) {
            if (((Float) obj).floatValue() == 0.0f) {
                return true;
            }
            return false;
        }
        if (obj instanceof Double) {
            if (((Double) obj).doubleValue() == 0.0d) {
                return true;
            }
            return false;
        }
        if (obj instanceof String) {
            return obj.equals("");
        }
        if (obj instanceof ByteString) {
            return obj.equals(ByteString.EMPTY);
        }
        if (obj instanceof MessageLite) {
            if (obj == ((MessageLiteOrBuilder) obj).getDefaultInstanceForType()) {
                return true;
            }
            return false;
        }
        if ((obj instanceof java.lang.Enum) && ((java.lang.Enum) obj).ordinal() == 0) {
            return true;
        }
        return false;
    }

    public static String toString(MessageLite messageLite, String str) throws Throwable {
        StringBuilder sb = new StringBuilder();
        sb.append("# ");
        sb.append(str);
        reflectivePrintWithIndent(messageLite, sb, 0);
        return sb.toString();
    }

    public static void reflectivePrintWithIndent(MessageLite messageLite, StringBuilder sb, int i) throws Throwable {
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        TreeSet treeSet = new TreeSet();
        for (java.lang.reflect.Method method : messageLite.getClass().getDeclaredMethods()) {
            map2.put(method.getName(), method);
            if (method.getParameterTypes().length == 0) {
                map.put(method.getName(), method);
                if (method.getName().startsWith(FetchV3Method.METHOD_GET)) {
                    treeSet.add(method.getName());
                }
            }
        }
        Iterator it = treeSet.iterator();
        while (it.hasNext()) {
            String strReplaceFirst = ((String) it.next()).replaceFirst(FetchV3Method.METHOD_GET, "");
            if (strReplaceFirst.endsWith("List") && !strReplaceFirst.endsWith("OrBuilderList")) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(strReplaceFirst.substring(0, 1).toLowerCase());
                sb2.append(strReplaceFirst.substring(1, strReplaceFirst.length() - 4));
                String strRelease = StringBuilderCache.release(sb2);
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append(FetchV3Method.METHOD_GET);
                sb3.append(strReplaceFirst);
                java.lang.reflect.Method method2 = (java.lang.reflect.Method) map.get(StringBuilderCache.release(sb3));
                if (method2 != null && method2.getReturnType().equals(List.class)) {
                    printField(sb, i, camelCaseToSnakeCase(strRelease), GeneratedMessageLite.invokeOrDie(method2, messageLite, new Object[0]));
                }
            }
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("set");
            sb4.append(strReplaceFirst);
            if (map2.get(StringBuilderCache.release(sb4)) != null) {
                if (strReplaceFirst.endsWith("Bytes")) {
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append(FetchV3Method.METHOD_GET);
                    sb5.append(strReplaceFirst.substring(0, strReplaceFirst.length() - 5));
                    if (map.containsKey(StringBuilderCache.release(sb5))) {
                    }
                }
                StringBuilder sb6 = StringBuilderCache.get();
                sb6.append(strReplaceFirst.substring(0, 1).toLowerCase());
                sb6.append(strReplaceFirst.substring(1));
                String strRelease2 = StringBuilderCache.release(sb6);
                StringBuilder sb7 = StringBuilderCache.get();
                sb7.append(FetchV3Method.METHOD_GET);
                sb7.append(strReplaceFirst);
                java.lang.reflect.Method method3 = (java.lang.reflect.Method) map.get(StringBuilderCache.release(sb7));
                StringBuilder sb8 = StringBuilderCache.get();
                sb8.append("has");
                sb8.append(strReplaceFirst);
                java.lang.reflect.Method method4 = (java.lang.reflect.Method) map.get(StringBuilderCache.release(sb8));
                if (method3 != null) {
                    Object objInvokeOrDie = GeneratedMessageLite.invokeOrDie(method3, messageLite, new Object[0]);
                    if (method4 == null) {
                        if (!isDefaultValue(objInvokeOrDie)) {
                            printField(sb, i, camelCaseToSnakeCase(strRelease2), objInvokeOrDie);
                        }
                    } else if (((Boolean) GeneratedMessageLite.invokeOrDie(method4, messageLite, new Object[0])).booleanValue()) {
                        printField(sb, i, camelCaseToSnakeCase(strRelease2), objInvokeOrDie);
                    }
                }
            }
        }
        if (messageLite instanceof GeneratedMessageLite.ExtendableMessage) {
            Iterator<Map.Entry<FieldDescriptorType, Object>> it2 = ((GeneratedMessageLite.ExtendableMessage) messageLite).extensions.iterator();
            while (it2.hasNext()) {
                Map.Entry entry = (Map.Entry) it2.next();
                printField(sb, i, "[" + ((GeneratedMessageLite.ExtensionDescriptor) entry.getKey()).getNumber() + "]", entry.getValue());
            }
        }
        UnknownFieldSetLite unknownFieldSetLite = ((GeneratedMessageLite) messageLite).unknownFields;
        if (unknownFieldSetLite != null) {
            unknownFieldSetLite.printWithIndent(sb, i);
        }
    }

    public static final void printField(StringBuilder sb, int i, String str, Object obj) {
        if (obj instanceof List) {
            Iterator it = ((List) obj).iterator();
            while (it.hasNext()) {
                printField(sb, i, str, it.next());
            }
            return;
        }
        sb.append('\n');
        for (int i2 = 0; i2 < i; i2++) {
            sb.append(' ');
        }
        sb.append(str);
        if (obj instanceof String) {
            sb.append(": \"");
            sb.append(TextFormatEscaper.escapeText((String) obj));
            sb.append('\"');
            return;
        }
        if (obj instanceof ByteString) {
            sb.append(": \"");
            sb.append(TextFormatEscaper.escapeBytes((ByteString) obj));
            sb.append('\"');
        } else {
            if (obj instanceof GeneratedMessageLite) {
                sb.append(" {");
                reflectivePrintWithIndent((AbstractMessageLite) obj, sb, i + 2);
                sb.append("\n");
                for (int i3 = 0; i3 < i; i3++) {
                    sb.append(' ');
                }
                sb.append("}");
                return;
            }
            sb.append(": ");
            sb.append(obj.toString());
        }
    }
}
