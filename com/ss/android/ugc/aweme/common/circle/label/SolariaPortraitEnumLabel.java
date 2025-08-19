package com.ss.android.ugc.aweme.common.circle.label;

import X.C19929112rW;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.portrait.api.PortraitCenterService;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsJVMKt;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes2.dex */
public final class SolariaPortraitEnumLabel implements ICirclePortraitLabel {
    public static SolariaPortraitEnumLabel LIZJ() {
        return new SolariaPortraitEnumLabel();
    }

    @Override // com.ss.android.ugc.aweme.common.circle.label.ICirclePortraitLabel
    public final boolean LIZIZ(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        if (!StringsKt__StringsJVMKt.endsWith$default(key, "_not_in", false, 2, null) && !StringsKt__StringsJVMKt.endsWith$default(key, "_in", false, 2, null)) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v8, types: [java.lang.Double] */
    @Override // com.ss.android.ugc.aweme.common.circle.label.ICirclePortraitLabel
    public final boolean LIZ(Object value, String key, String date) {
        String strSubstringBeforeLast$default;
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(date, "date");
        if (StringsKt__StringsJVMKt.endsWith$default(key, "_not_in", false, 2, null)) {
            strSubstringBeforeLast$default = StringsKt__StringsKt.substringBeforeLast$default(key, "_not_in", (String) null, 2, (Object) null);
        } else if (StringsKt__StringsJVMKt.endsWith$default(key, "_in", false, 2, null)) {
            strSubstringBeforeLast$default = StringsKt__StringsKt.substringBeforeLast$default(key, "_in", (String) null, 2, (Object) null);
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
        if (StringsKt__StringsJVMKt.endsWith$default(key, "_not_in", false, 2, null) && (value instanceof List) && (strLIZJ instanceof Double)) {
            if (((List) value).contains(strLIZJ)) {
                return false;
            }
            return true;
        }
        if (!StringsKt__StringsJVMKt.endsWith$default(key, "_in", false, 2, null) || !(value instanceof List) || !(strLIZJ instanceof Double)) {
            return false;
        }
        return ((List) value).contains(strLIZJ);
    }
}
