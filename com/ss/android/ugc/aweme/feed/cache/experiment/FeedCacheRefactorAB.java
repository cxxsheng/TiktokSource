package com.ss.android.ugc.aweme.feed.cache.experiment;

import X.C1240410iH6;
import X.C3132013f;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.keva.Keva;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.ss.android.ugc.aweme.utils.GsonProvider;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;

@ABKey("feed_cache_refactor_ab_new")
/* loaded from: classes21.dex */
public final class FeedCacheRefactorAB {
    public static boolean LIZIZ;
    public static int LJFF;
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(818));
    public static String LIZJ = "layer1,layer2,UnreadData,backup";
    public static String LIZLLL = "";
    public static int LJ = -1;

    public static boolean LIZIZ() {
        if (((Number) FeedMultistageCountAB.LIZ.getValue()).intValue() > 0) {
            return true;
        }
        return false;
    }

    public static void LIZJ() {
        List<FeedCacheConfigItem> configs;
        Double d;
        Keva repo = Keva.getRepo("feed_cache_refactor_ab");
        FeedMultistageConfig feedMultistageConfig = (FeedMultistageConfig) ABManager.getInstance().getValueSafely(true, "feed_cache_multistage_config", 31744, FeedMultistageConfig.class, C1240410iH6.LIZ);
        Map map = (Map) ABManager.getInstance().getValueSafely(true, "feed_cache_layer_max_size_config", 31744, Map.class, C3132013f.LIZ);
        if (map != null && (!map.isEmpty()) && feedMultistageConfig != null && (configs = feedMultistageConfig.getConfigs()) != null) {
            for (FeedCacheConfigItem feedCacheConfigItem : configs) {
                Object obj = map.get(feedCacheConfigItem.getDepName());
                if ((obj instanceof Double) && (d = (Double) obj) != null) {
                    int iDoubleValue = (int) d.doubleValue();
                    feedCacheConfigItem.getMaxSize();
                    feedCacheConfigItem.setMaxSize(iDoubleValue);
                    feedCacheConfigItem.getDepName();
                }
            }
        }
        repo.storeString("config", GsonProtectorUtils.toJson(GsonProvider.CC.get().getGson(), feedMultistageConfig));
        repo.storeInt("switch_new", ABManager.getInstance().getIntValue(true, "feed_cache_refactor_ab_new", 31744, 0));
        repo.storeString("layer_sort", ABManager.getInstance().getStringValue(true, "feed_cache_multistage_sort", 31744, "layer1,layer2,UnreadData,backup"));
        repo.storeBoolean("enable_sort_remove", ABManager.getInstance().getBooleanValue(true, "feed_cache_multistage_sort_enable_remove", 31744, false));
        repo.storeInt("content_pick_score", ABManager.getInstance().getIntValue(true, "feed_cache_content_pick_score", 31744, -1));
        repo.storeInt("follow_pick_config", ABManager.getInstance().getIntValue(true, "feed_cache_follow_pick_config", 31744, 0));
        repo.storeString("provider_order", ABManager.getInstance().getStringValue(true, "feed_cache_provider_sort_config", 31744, ""));
    }

    public static boolean LIZ(int i) {
        if ((((Number) LIZ.getValue()).intValue() & i) == i) {
            return true;
        }
        return false;
    }
}
