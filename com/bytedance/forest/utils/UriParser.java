package com.bytedance.forest.utils;

import android.text.TextUtils;
import com.bytedance.forest.model.GeckoModel;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes26.dex */
public final class UriParser {
    public static final UriParser INSTANCE = new UriParser();

    public final GeckoModel parseChannelBundleByPrefix(String str, String str2) {
        boolean z;
        String strRelease = str2;
        String strSubstring = str;
        if (strSubstring.length() > 0) {
            z = true;
        } else {
            z = false;
        }
        if (z && strRelease.length() > 0) {
            Integer numValueOf = Integer.valueOf(StringsKt__StringsKt.indexOf$default((CharSequence) strSubstring, '?', 0, false, 6, (Object) null));
            if (numValueOf.intValue() == -1) {
                numValueOf = null;
            }
            if (numValueOf != null) {
                strSubstring = strSubstring.substring(0, numValueOf.intValue());
                Intrinsics.checkExpressionValueIsNotNull(strSubstring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
            }
            Integer numValueOf2 = Integer.valueOf(StringsKt__StringsKt.indexOf$default((CharSequence) strSubstring, '#', 0, false, 6, (Object) null));
            if (numValueOf2.intValue() == -1) {
                numValueOf2 = null;
            }
            if (numValueOf2 != null) {
                strSubstring = strSubstring.substring(0, numValueOf2.intValue());
                Intrinsics.checkExpressionValueIsNotNull(strSubstring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
            }
            if (!TextUtils.isEmpty(StringsKt__StringsKt.trim((CharSequence) strRelease).toString())) {
                if (!StringsKt__StringsKt.endsWith$default((CharSequence) strRelease, '/', false, 2, (Object) null)) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(strRelease);
                    sb.append('/');
                    strRelease = StringBuilderCache.release(sb);
                }
                Integer numValueOf3 = Integer.valueOf(StringsKt__StringsKt.indexOf$default((CharSequence) strSubstring, strRelease, 0, false, 6, (Object) null));
                if (numValueOf3.intValue() != -1) {
                    String strSubstring2 = strSubstring.substring(numValueOf3.intValue() + strRelease.length());
                    Intrinsics.checkExpressionValueIsNotNull(strSubstring2, "(this as java.lang.String).substring(startIndex)");
                    Integer numValueOf4 = Integer.valueOf(StringsKt__StringsKt.indexOf$default((CharSequence) strSubstring2, '/', 0, false, 6, (Object) null));
                    if (numValueOf4.intValue() != -1) {
                        int iIntValue = numValueOf4.intValue();
                        String strSubstring3 = strSubstring2.substring(0, iIntValue);
                        Intrinsics.checkExpressionValueIsNotNull(strSubstring3, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                        String strSubstring4 = strSubstring2.substring(iIntValue + 1);
                        Intrinsics.checkExpressionValueIsNotNull(strSubstring4, "(this as java.lang.String).substring(startIndex)");
                        if ((!StringsKt__StringsKt.isBlank(strSubstring3)) && (!StringsKt__StringsKt.isBlank(strSubstring4))) {
                            return new GeckoModel("", strSubstring3, strSubstring4);
                        }
                    }
                }
            }
        }
        return null;
    }
}
