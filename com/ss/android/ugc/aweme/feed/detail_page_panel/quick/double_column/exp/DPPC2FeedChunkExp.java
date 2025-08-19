package com.ss.android.ugc.aweme.feed.detail_page_panel.quick.double_column.exp;

import X.C962990b3e;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS321S0000000_23;

@ABKey("dpp_c2_feed_chunk_exp")
/* loaded from: classes17.dex */
public final class DPPC2FeedChunkExp {

    @Group(isDefault = true, value = "默认")
    public static final C962990b3e LIZ = new C962990b3e(0, null, 0);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS321S0000000_23.get$arr$(489));

    public static boolean LIZ() {
        Integer numLIZIZ = ((C962990b3e) LIZIZ.getValue()).LIZIZ();
        if (numLIZIZ != null && numLIZIZ.intValue() == 1) {
            return true;
        }
        return false;
    }

    public static boolean LIZIZ(String str) {
        List<String> listLIZ;
        if (str == null || !LIZ() || (listLIZ = ((C962990b3e) LIZIZ.getValue()).LIZ()) == null || !listLIZ.contains(str)) {
            return false;
        }
        return true;
    }
}
