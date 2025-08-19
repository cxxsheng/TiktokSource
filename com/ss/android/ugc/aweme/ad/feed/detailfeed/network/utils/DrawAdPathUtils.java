package com.ss.android.ugc.aweme.ad.feed.detailfeed.network.utils;

import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.draw.ab.DrawRewardAdPathConfig;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;

/* loaded from: classes.dex */
public final class DrawAdPathUtils {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((DrawAdPathUtils$pathMap$2) new Function0<Map<String, ? extends String>>() { // from class: com.ss.android.ugc.aweme.ad.feed.detailfeed.network.utils.DrawAdPathUtils$pathMap$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Map<String, ? extends String> invoke() {
            Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("task_page", "task/done/excitation_ad"), TuplesKt.to("meal_page", "task/done/meal_excitation_ad"), TuplesKt.to("treasure_box", "task/done/excitation_ad_treasure_box"), TuplesKt.to("sign_in", "task/done/excitation_ad_signin"), TuplesKt.to("inspire_draw", "task/done/inspire_draw"));
            JsonObject jsonObject = DrawRewardAdPathConfig.LIZ;
            return MapsKt__MapsKt.plus(mapMutableMapOf, (Map) DrawRewardAdPathConfig.LIZIZ.getValue());
        }
    });
}
