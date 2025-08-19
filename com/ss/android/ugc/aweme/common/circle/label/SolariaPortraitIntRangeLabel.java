package com.ss.android.ugc.aweme.common.circle.label;

import X.C19929112rW;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.portrait.api.PortraitCenterService;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.text.StringsKt__StringNumberConversionsJVMKt;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes2.dex */
public final class SolariaPortraitIntRangeLabel implements ICirclePortraitLabel {
    public static SolariaPortraitIntRangeLabel LIZLLL() {
        return new SolariaPortraitIntRangeLabel();
    }

    @Override // com.ss.android.ugc.aweme.common.circle.label.ICirclePortraitLabel
    public final boolean LIZIZ(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        if (!StringsKt__StringsJVMKt.endsWith$default(key, "_max", false, 2, null) && !StringsKt__StringsJVMKt.endsWith$default(key, "_min", false, 2, null)) {
            return false;
        }
        return true;
    }

    public static Integer LIZJ(Object obj) {
        if (obj instanceof Integer) {
            return (Integer) obj;
        }
        if (obj instanceof String) {
            Double doubleOrNull = StringsKt__StringNumberConversionsJVMKt.toDoubleOrNull((String) obj);
            if (doubleOrNull != null) {
                return Integer.valueOf(MathKt__MathJVMKt.roundToInt(doubleOrNull.doubleValue()));
            }
            return null;
        }
        if (obj instanceof Double) {
            return Integer.valueOf((int) ((Number) obj).doubleValue());
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v8, types: [java.lang.Double] */
    @Override // com.ss.android.ugc.aweme.common.circle.label.ICirclePortraitLabel
    public final boolean LIZ(Object value, String key, String date) {
        String strSubstringBeforeLast$default;
        int iIntValue;
        int iIntValue2;
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(date, "date");
        if (StringsKt__StringsJVMKt.endsWith$default(key, "_max", false, 2, null)) {
            strSubstringBeforeLast$default = StringsKt__StringsKt.substringBeforeLast$default(key, "_max", (String) null, 2, (Object) null);
        } else if (StringsKt__StringsJVMKt.endsWith$default(key, "_min", false, 2, null)) {
            strSubstringBeforeLast$default = StringsKt__StringsKt.substringBeforeLast$default(key, "_min", (String) null, 2, (Object) null);
        } else {
            strSubstringBeforeLast$default = key;
        }
        if (date.length() > 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(strSubstringBeforeLast$default);
            sb.append('_');
            sb.append(date);
            strSubstringBeforeLast$default = StringBuilderCache.release(sb);
        }
        PortraitCenterService.LJIIJ.getClass();
        String strLIZJ = C19929112rW.LIZ().LIZJ(strSubstringBeforeLast$default);
        if (strLIZJ == null) {
            return false;
        }
        ?? doubleOrNull = StringsKt__StringNumberConversionsJVMKt.toDoubleOrNull(strLIZJ);
        if (doubleOrNull != 0) {
            strLIZJ = doubleOrNull;
        }
        String string = strLIZJ.toString();
        if (StringsKt__StringsJVMKt.endsWith$default(key, "_max", false, 2, null) && (value instanceof Number)) {
            Integer numLIZJ = LIZJ(string);
            if (numLIZJ != null) {
                iIntValue2 = numLIZJ.intValue();
            } else {
                iIntValue2 = 0;
            }
            if (iIntValue2 > ((Number) value).intValue()) {
                return false;
            }
        } else {
            if (!StringsKt__StringsJVMKt.endsWith$default(key, "_min", false, 2, null) || !(value instanceof Number)) {
                return false;
            }
            Integer numLIZJ2 = LIZJ(string);
            if (numLIZJ2 != null) {
                iIntValue = numLIZJ2.intValue();
            } else {
                iIntValue = 0;
            }
            if (iIntValue < ((Number) value).intValue()) {
                return false;
            }
        }
        return true;
    }
}
