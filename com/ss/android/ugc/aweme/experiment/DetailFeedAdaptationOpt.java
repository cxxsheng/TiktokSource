package com.ss.android.ugc.aweme.experiment;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.AFLambdaS310S0000000_13;

@ABKey("detail_feed_adaptation_opt")
/* loaded from: classes6.dex */
public final class DetailFeedAdaptationOpt {

    @Group(isDefault = true, value = "线上对照")
    public static final List<String> LIZ = CollectionsKt__CollectionsJVMKt.listOf("chat");
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS310S0000000_13.get$arr$(94));

    public static boolean LIZ(String str) {
        List list = (List) LIZIZ.getValue();
        if (list != null) {
            if (!list.contains("all")) {
                if (str != null && list.contains(str)) {
                    return true;
                }
                return false;
            }
            return true;
        }
        return false;
    }
}
