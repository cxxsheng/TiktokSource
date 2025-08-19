package com.ss.android.ugc.aweme.feed.experiments;

import X.C779660UbR;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;
import kotlin.jvm.internal.Intrinsics;

@ABKey("live_preview_end_live_card_opt")
/* loaded from: classes13.dex */
public final class LivePreviewEndLiveCardExp {

    @Group(isDefault = true, value = "默认配置-关")
    public static final C779660UbR LIZ = new C779660UbR(false, CollectionsKt__CollectionsKt.emptyList(), false, 0, false, false);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(564));
    public static boolean LIZJ;
    public static boolean LIZLLL;
    public static boolean LJ;

    public static boolean LIZ(String enterFromMerge) {
        Intrinsics.checkNotNullParameter(enterFromMerge, "enterFromMerge");
        if (LIZLLL) {
            return false;
        }
        Lazy lazy = LIZIZ;
        if (((C779660UbR) lazy.getValue()).LIZLLL()) {
            List<String> listLIZ = ((C779660UbR) lazy.getValue()).LIZ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append(enterFromMerge);
            sb.append("-live_cell");
            if (listLIZ.contains(StringBuilderCache.release(sb))) {
                if (((C779660UbR) lazy.getValue()).LJFF() && LIZJ && !LJ) {
                    return false;
                }
                if (((C779660UbR) lazy.getValue()).LJI() && LIZJ) {
                    return false;
                }
                return true;
            }
        }
        return false;
    }
}
