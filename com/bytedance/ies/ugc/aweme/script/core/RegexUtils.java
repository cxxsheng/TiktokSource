package com.bytedance.ies.ugc.aweme.script.core;

import X.C1277580jF3;
import com.GlobalProxyLancet;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.collections.IntIterator;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes21.dex */
public final class RegexUtils {
    public static final C1277580jF3 Companion = new C1277580jF3();

    @JvmStatic
    public static final String replace(String str, RegexInfo regexInfo, Object obj) {
        int i;
        boolean z;
        Companion.getClass();
        if (regexInfo != null && obj != null && str != null && regexInfo.getRegexExp() != null) {
            String flag = regexInfo.getFlag();
            int iLIZ = 0;
            if (flag != null && StringsKt__StringsKt.contains$default((CharSequence) flag, (CharSequence) "m", false, 2, (Object) null)) {
                i = 8;
            } else {
                i = 0;
            }
            String flag2 = regexInfo.getFlag();
            if (flag2 != null && StringsKt__StringsKt.contains$default((CharSequence) flag2, (CharSequence) "i", false, 2, (Object) null)) {
                i |= 2;
            }
            String flag3 = regexInfo.getFlag();
            if (flag3 != null && StringsKt__StringsKt.contains$default((CharSequence) flag3, (CharSequence) "g", false, 2, (Object) null)) {
                z = true;
            } else {
                z = false;
            }
            Pattern patternCom_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile(regexInfo.getRegexExp(), i);
            Intrinsics.checkNotNullExpressionValue(patternCom_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile, "Pattern.compile(regexInfo.regexExp, iPatternFlag)");
            Matcher matcher = patternCom_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile.matcher(str);
            Intrinsics.checkNotNullExpressionValue(matcher, "regex.matcher(string)");
            StringBuffer stringBuffer = new StringBuffer();
            while (matcher.find()) {
                if (obj instanceof String) {
                    iLIZ = C1277580jF3.LIZ(matcher, str, stringBuffer, iLIZ, (String) obj);
                } else if (obj instanceof FunctionToken) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(matcher.group());
                    Iterator<Integer> it = new IntRange(1, matcher.groupCount()).iterator();
                    while (it.hasNext()) {
                        arrayList.add(matcher.group(((IntIterator) it).nextInt()));
                    }
                    arrayList.add(Integer.valueOf(matcher.start()));
                    arrayList.add(str);
                    Object objInvoke = ((FunctionToken) obj).invoke(arrayList);
                    if (!(objInvoke instanceof String)) {
                        objInvoke = null;
                    }
                    String str2 = (String) objInvoke;
                    if (str2 == null) {
                        str2 = "";
                    }
                    iLIZ = C1277580jF3.LIZ(matcher, str, stringBuffer, iLIZ, str2);
                }
                if (!z) {
                    break;
                }
            }
            if (iLIZ < matcher.regionEnd()) {
                String strSubstring = str.substring(iLIZ, matcher.regionEnd());
                Intrinsics.checkNotNullExpressionValue(strSubstring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                stringBuffer.append(strSubstring);
            }
            return stringBuffer.toString();
        }
        return str;
    }
}
