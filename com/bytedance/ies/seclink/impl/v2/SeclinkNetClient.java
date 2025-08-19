package com.bytedance.ies.seclink.impl.v2;

import com.bytedance.webx.seclink.SecLinkFacade;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS329S0000000_31;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes26.dex */
public final class SeclinkNetClient {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS329S0000000_31.get$arr$(170));

    public static String LIZ() {
        String strRemoveSuffix;
        String str = SecLinkFacade.LIZIZ.LJFF;
        if (str == null || !(!StringsKt__StringsKt.isBlank(str)) || (strRemoveSuffix = StringsKt__StringsKt.removeSuffix(str, (CharSequence) "/")) == null) {
            return "https://link.wtturl.cn";
        }
        return strRemoveSuffix;
    }
}
