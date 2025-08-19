package com.ss.android.ugc.aweme.marketing.impl.localfrequency;

import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.marketing.impl.extension.Extensions;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS322S0000000_24;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes18.dex */
public final class FrequencySP {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS322S0000000_24.get$arr$(549));

    public static JSONObject LIZ(String tag) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Lazy lazy = Extensions.LIZ;
        Keva keva = (Keva) LIZ.getValue();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("widget_show_time_with_rules_");
        sb.append(tag);
        JSONObject jSONObjectLIZJ = Extensions.LIZJ(keva.getString(StringBuilderCache.release(sb), ""));
        if (jSONObjectLIZJ == null) {
            return new JSONObject();
        }
        return jSONObjectLIZJ;
    }
}
