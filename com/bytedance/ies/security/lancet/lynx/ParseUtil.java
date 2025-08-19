package com.bytedance.ies.security.lancet.lynx;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes21.dex */
public final class ParseUtil {
    public static final ParseUtil INSTANCE = new ParseUtil();
    public static final Map<Character, DescType> descMapping = MapsKt__MapsKt.mapOf(TuplesKt.to('Z', DescType.bool), TuplesKt.to('C', DescType.f13char), TuplesKt.to('B', DescType.f12byte), TuplesKt.to('S', DescType.f18short), TuplesKt.to('I', DescType.f16int), TuplesKt.to('F', DescType.f15float), TuplesKt.to('J', DescType.f17long), TuplesKt.to('D', DescType.f14double), TuplesKt.to('V', DescType.VOID), TuplesKt.to('L', DescType.OBJECT), TuplesKt.to('[', DescType.ARRAY));

    public final Map<Character, DescType> getDescMapping() {
        return descMapping;
    }

    public final MethodDescInfo parseMethodDesc(String str) throws Exception {
        MethodDescInfo methodDescInfo = new MethodDescInfo(new ArrayList(), new DescInfo(DescType.VOID, ""));
        if (str == null) {
            return methodDescInfo;
        }
        int iIndexOf$default = StringsKt__StringsKt.indexOf$default((CharSequence) str, '(', 0, false, 6, (Object) null);
        int iIndexOf$default2 = StringsKt__StringsKt.indexOf$default((CharSequence) str, ')', 0, false, 6, (Object) null);
        String strSubstring = str.substring(iIndexOf$default2);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        String strSubstring2 = str.substring(iIndexOf$default + 1, iIndexOf$default2);
        Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
        List<DescInfo> desc = Utils.parseDesc(strSubstring2);
        List<DescInfo> desc2 = Utils.parseDesc(strSubstring);
        Intrinsics.checkNotNull(desc);
        methodDescInfo.setParams(desc);
        if (desc2.size() == 0) {
            methodDescInfo.setReturnType(new DescInfo(DescType.VOID, ""));
            return methodDescInfo;
        }
        DescInfo descInfo = desc2.get(0);
        Intrinsics.checkNotNullExpressionValue(descInfo, "get(...)");
        methodDescInfo.setReturnType(descInfo);
        return methodDescInfo;
    }
}
