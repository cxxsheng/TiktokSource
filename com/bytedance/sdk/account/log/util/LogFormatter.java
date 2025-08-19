package com.bytedance.sdk.account.log.util;

import android.os.BaseBundle;
import android.os.Bundle;
import android.util.Log;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS903S0100000_19;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes13.dex */
public final class LogFormatter {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZ(Object obj) throws JSONException {
        String strLIZIZ;
        String str;
        String strLIZIZ2;
        String str2;
        if (obj instanceof Object[]) {
            String string = Arrays.toString((Object[]) obj);
            Intrinsics.checkExpressionValueIsNotNull(string, "java.util.Arrays.toString(this)");
            return string;
        }
        if (obj instanceof int[]) {
            String string2 = Arrays.toString((int[]) obj);
            Intrinsics.checkExpressionValueIsNotNull(string2, "java.util.Arrays.toString(this)");
            return string2;
        }
        if (obj instanceof boolean[]) {
            String string3 = Arrays.toString((boolean[]) obj);
            Intrinsics.checkExpressionValueIsNotNull(string3, "java.util.Arrays.toString(this)");
            return string3;
        }
        if (obj instanceof char[]) {
            String string4 = Arrays.toString((char[]) obj);
            Intrinsics.checkExpressionValueIsNotNull(string4, "java.util.Arrays.toString(this)");
            return string4;
        }
        if (obj instanceof byte[]) {
            String string5 = Arrays.toString((byte[]) obj);
            Intrinsics.checkExpressionValueIsNotNull(string5, "java.util.Arrays.toString(this)");
            return string5;
        }
        if (obj instanceof short[]) {
            String string6 = Arrays.toString((short[]) obj);
            Intrinsics.checkExpressionValueIsNotNull(string6, "java.util.Arrays.toString(this)");
            return string6;
        }
        if (obj instanceof long[]) {
            String string7 = Arrays.toString((long[]) obj);
            Intrinsics.checkExpressionValueIsNotNull(string7, "java.util.Arrays.toString(this)");
            return string7;
        }
        if (obj instanceof float[]) {
            String string8 = Arrays.toString((float[]) obj);
            Intrinsics.checkExpressionValueIsNotNull(string8, "java.util.Arrays.toString(this)");
            return string8;
        }
        if (obj instanceof double[]) {
            String string9 = Arrays.toString((double[]) obj);
            Intrinsics.checkExpressionValueIsNotNull(string9, "java.util.Arrays.toString(this)");
            return string9;
        }
        if (obj instanceof JSONObject) {
            String string10 = ((JSONObject) obj).toString(2);
            Intrinsics.checkExpressionValueIsNotNull(string10, "value.toString(2)");
            return string10;
        }
        if (obj instanceof JSONArray) {
            String string11 = ((JSONArray) obj).toString(2);
            Intrinsics.checkExpressionValueIsNotNull(string11, "value.toString(2)");
            return string11;
        }
        int i = 0;
        if (obj instanceof Map) {
            StringBuilder sb = new StringBuilder("{\n");
            for (Map.Entry entry : ((Map) obj).entrySet()) {
                Object key = entry.getKey();
                Object value = entry.getValue();
                sb.append("  ");
                sb.append(key);
                sb.append(" = ");
                if (value == obj) {
                    strLIZIZ2 = "<Self Reference!>";
                } else {
                    strLIZIZ2 = LIZIZ(2, LIZ(value));
                }
                sb.append(strLIZIZ2);
                if (i == r2.entrySet().size() - 1) {
                    str2 = "";
                } else {
                    str2 = ",\n";
                }
                sb.append(str2);
                i++;
            }
            sb.append("\n}");
            String string12 = sb.toString();
            Intrinsics.checkExpressionValueIsNotNull(string12, "sb.toString()");
            return string12;
        }
        if (obj instanceof Collection) {
            if (((Collection) obj).size() > 5) {
                return CollectionsKt___CollectionsKt.joinToString$default((Iterable) obj, ", \n", "[\n", "\n]", 0, null, new ALambdaS903S0100000_19(obj, 74), 24, null);
            }
            return CollectionsKt___CollectionsKt.joinToString$default((Iterable) obj, ", ", "[", "]", 0, null, new ALambdaS903S0100000_19(obj, 75), 24, null);
        }
        if (obj instanceof Throwable) {
            String stackTraceString = Log.getStackTraceString((Throwable) obj);
            Intrinsics.checkExpressionValueIsNotNull(stackTraceString, "Log.getStackTraceString(value)");
            return stackTraceString;
        }
        if (obj instanceof Bundle) {
            StringBuilder sb2 = new StringBuilder("Bundle {\n");
            BaseBundle baseBundle = (BaseBundle) obj;
            Set<String> setKeySet = baseBundle.keySet();
            Intrinsics.checkExpressionValueIsNotNull(setKeySet, "value.keySet()");
            for (String str3 : setKeySet) {
                Object obj2 = baseBundle.get(str3);
                sb2.append("  ");
                sb2.append(str3);
                sb2.append(" = ");
                if (obj2 == obj) {
                    strLIZIZ = "<Self Reference!>";
                } else {
                    strLIZIZ = LIZIZ(2, LIZ(obj2));
                }
                sb2.append(strLIZIZ);
                if (i == baseBundle.size() - 1) {
                    str = "";
                } else {
                    str = ",\n";
                }
                sb2.append(str);
                i++;
            }
            sb2.append("\n}");
            String string13 = sb2.toString();
            Intrinsics.checkExpressionValueIsNotNull(string13, "sb.toString()");
            return string13;
        }
        return String.valueOf(obj);
    }

    public static String LIZIZ(int i, String str) {
        if (!StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) "\n", false, 2, (Object) null)) {
            return str;
        }
        List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) str, new String[]{"\n"}, false, 0, 6, (Object) null);
        StringBuilder sb = new StringBuilder();
        int size = listSplit$default.size();
        for (int i2 = 0; i2 < size; i2++) {
            if (i2 != 0) {
                sb.append(StringsKt__StringsJVMKt.repeat(" ", i));
            }
            sb.append((String) listSplit$default.get(i2));
            if (i2 < listSplit$default.size() - 1) {
                sb.append("\n");
            }
        }
        String string = sb.toString();
        Intrinsics.checkExpressionValueIsNotNull(string, "sb.toString()");
        return string;
    }
}
