package com.ss.android.ugc.aweme.plugin.autodownload.v2.control;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS338S0000000_40;

/* loaded from: classes36.dex */
public final class PluginSolariaManager {
    public static final List<String> LIZ = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"message_urg_label", "friends_urg_label", "familiar_urg_label", "shoot_urg_label", "personal_homepage_urg_label", "comment_urg_label", "live_urg_label", "search_urg_label", "personal_detail_urg_label", "ecom_urg_label", "follow_urg_label", "fresh_urg_label", "xtab_urg_label", "ug_lucky_urg_label", "ug_square_urg_label"});
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS338S0000000_40.get$arr$(788));
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS338S0000000_40.get$arr$(790));
    public static final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy((PluginSolariaManager$reportUrgSolariaInfo$2) new Function0<Map<String, ? extends Integer>>() { // from class: com.ss.android.ugc.aweme.plugin.autodownload.v2.control.PluginSolariaManager$reportUrgSolariaInfo$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Map<String, ? extends Integer> invoke() {
            int iIntValue;
            Map map = (Map) PluginSolariaManager.LIZJ.getValue();
            ArrayList arrayList = new ArrayList(map.size());
            for (Map.Entry entry : map.entrySet()) {
                Object key = entry.getKey();
                if (((Number) entry.getValue()).intValue() != 0 && ((Number) entry.getValue()).intValue() != 3) {
                    iIntValue = -1;
                } else {
                    iIntValue = ((Number) entry.getValue()).intValue();
                }
                arrayList.add(TuplesKt.to(key, Integer.valueOf(iIntValue)));
            }
            return MapsKt__MapsKt.toMap(arrayList);
        }
    });
    public static final Lazy LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS338S0000000_40.get$arr$(791));
    public static final Lazy LJFF = LazyKt__LazyJVMKt.lazy(AFLambdaS338S0000000_40.get$arr$(789));
}
