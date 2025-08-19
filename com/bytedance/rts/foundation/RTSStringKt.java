package com.bytedance.rts.foundation;

import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import kotlin.text.StringsKt___StringsKt;

/* loaded from: classes16.dex */
public final class RTSStringKt {
    public static final String String(Object x) {
        Intrinsics.checkNotNullParameter(x, "x");
        return x.toString();
    }

    public static final String charAt(int i, String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        return String.valueOf(str.charAt(i));
    }

    public static final boolean startsWith(Integer num, String str, String searchString) {
        int iIntValue;
        Intrinsics.checkNotNullParameter(str, "<this>");
        Intrinsics.checkNotNullParameter(searchString, "searchString");
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 0;
        }
        return StringsKt__StringsJVMKt.startsWith(str, searchString, iIntValue, false);
    }

    public static final boolean endsWith(Integer num, String str, String searchString) {
        int length;
        Intrinsics.checkNotNullParameter(str, "<this>");
        Intrinsics.checkNotNullParameter(searchString, "searchString");
        if (num != null) {
            length = RangesKt___RangesKt.coerceAtMost(num.intValue(), str.length());
        } else {
            length = str.length();
        }
        if (length < searchString.length()) {
            return false;
        }
        return StringsKt__StringsJVMKt.regionMatches$default(str, length - searchString.length(), searchString, 0, searchString.length(), false, 16, (Object) null);
    }

    public static final boolean includes(int i, String str, String str2) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        Intrinsics.checkNotNullParameter(str2, "str");
        if (i >= str.length()) {
            return false;
        }
        if (i < 0) {
            return includes(0, str, str2);
        }
        if (StringsKt__StringsKt.indexOf$default((CharSequence) str, str2, i, false, 4, (Object) null) == -1) {
            return false;
        }
        return true;
    }

    public static final String slice(int i, int i2, String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        if (i < str.length() && i2 <= str.length()) {
            if (i < 0) {
                i += str.length();
            }
            if (i2 < 0) {
                i2 += str.length();
            }
            if (i >= i2) {
                return str;
            }
            return StringsKt___StringsKt.slice(str, RangesKt___RangesKt.until(i, i2));
        }
        return str;
    }

    public static final ArrayList split(int i, String str, String delimiters) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        Intrinsics.checkNotNullParameter(delimiters, "delimiters");
        List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) str, new String[]{delimiters}, false, 0, 4, (Object) null);
        if (i != 0) {
            listSplit$default = CollectionsKt___CollectionsKt.take(listSplit$default, i);
        }
        if (listSplit$default.size() <= 1) {
            return new ArrayList(listSplit$default);
        }
        Intrinsics.checkNotNull(listSplit$default, "null cannot be cast to non-null type java.util.ArrayList<kotlin.String>{ com.bytedance.rts.foundation.RTSArrayKt.RTSArray<kotlin.String> }");
        return (ArrayList) listSplit$default;
    }

    public static final String padStart(int i, String str, String str2) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        if (str2 == null) {
            str2 = " ";
        }
        if (str.length() >= i) {
            return str;
        }
        int length = i - str.length();
        StringBuilder sb = new StringBuilder();
        int length2 = length / str2.length();
        int length3 = length % str2.length();
        for (int i2 = 0; i2 < length2; i2++) {
            sb.append(str2);
        }
        if (length3 > 0) {
            String strSubstring = str2.substring(0, length3);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
            sb.append(strSubstring);
        }
        sb.append(str);
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "builder.toString()");
        return string;
    }
}
