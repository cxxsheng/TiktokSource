package com.ss.android.ugc.aweme.common.circle.label;

import X.C19929112rW;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.portrait.api.PortraitCenterService;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes2.dex */
public final class SolariaPortraitEmptyLabel implements ICirclePortraitLabel {
    public static final /* synthetic */ int LIZ = 0;

    public static SolariaPortraitEmptyLabel LIZJ() {
        return new SolariaPortraitEmptyLabel();
    }

    @Override // com.ss.android.ugc.aweme.common.circle.label.ICirclePortraitLabel
    public final boolean LIZIZ(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return StringsKt__StringsJVMKt.endsWith$default(key, "_is_empty", false, 2, null);
    }

    @Override // com.ss.android.ugc.aweme.common.circle.label.ICirclePortraitLabel
    public final boolean LIZ(Object value, String key, String date) {
        Object obj;
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(date, "date");
        Object obj2 = null;
        String strSubstringBeforeLast$default = StringsKt__StringsKt.substringBeforeLast$default(key, "_is_empty", (String) null, 2, (Object) null);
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
            strLIZJ = "";
        }
        boolean z = value instanceof Boolean;
        if (z) {
            obj = value;
        } else {
            obj = null;
        }
        if (Intrinsics.areEqual(obj, Boolean.TRUE)) {
            if (strLIZJ.length() == 0) {
                return true;
            }
            return false;
        }
        if (z) {
            obj2 = value;
        }
        if (Intrinsics.areEqual(obj2, Boolean.FALSE) && strLIZJ.length() > 0) {
            return true;
        }
        return false;
    }
}
