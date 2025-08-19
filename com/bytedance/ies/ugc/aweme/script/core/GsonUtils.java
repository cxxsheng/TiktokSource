package com.bytedance.ies.ugc.aweme.script.core;

import X.C599202Ff;
import com.GlobalProxyLancet;
import java.util.Map;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class GsonUtils {
    public static final C599202Ff Companion = new C599202Ff();

    @JvmStatic
    public static final String mapToJSONString(Map<String, ? extends Object> map) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(map, "map");
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(C599202Ff.LIZ(map));
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "mapToJSON(map).toString()");
        return strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
    }
}
