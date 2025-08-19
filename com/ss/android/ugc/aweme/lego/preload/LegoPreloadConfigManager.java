package com.ss.android.ugc.aweme.lego.preload;

import com.bytedance.ies.abmock.ConfigCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.JsonElement;
import com.google.gson.JsonPrimitive;
import java.util.LinkedHashSet;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class LegoPreloadConfigManager {
    public static final LegoPreloadConfigManager INSTANCE = new LegoPreloadConfigManager();
    public static final Lazy timingPreloadMap$delegate = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) AFLambdaS325S0000000_27.get$arr$(1225));

    private final Map<String, LinkedHashSet<String>> getTimingPreloadMap() {
        return (Map) timingPreloadMap$delegate.getValue();
    }

    @JvmStatic
    public static final void updatePreloadConfig() {
        updatePreloadConfigWithKey("hybrid");
        updatePreloadConfigWithKey("familiar_fragment_panel");
        updatePreloadConfigWithKey("im_init");
        updatePreloadConfigWithKey("shop_anchor_inner_flow");
        updatePreloadConfigWithKey("ahead_locate");
        updatePreloadConfigWithKey("follow_feed_view_inflate");
        updatePreloadConfigWithKey("locallife_init");
        updatePreloadConfigWithKey("nearby_class");
        updatePreloadConfigWithKey("poi_lynx");
        updatePreloadConfigWithKey("miniapp");
        updatePreloadConfigWithKey("simple_locate");
        updatePreloadConfigWithKey("MiniAppCloudPreload");
        updatePreloadConfigWithKey("MiniAppScenePreloadProcess");
        updatePreloadConfigWithKey("follow_feed");
        updatePreloadConfigWithKey("familiar_view_inflate");
        updatePreloadConfigWithKey("minigame_scene_preload_process");
        updatePreloadConfigWithKey("new_pendant_init_task");
        updatePreloadConfigWithKey("shop_init");
    }

    public final String getPreloadABKey(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LegoPreload_");
        sb.append(str);
        return StringBuilderCache.release(sb);
    }

    public final LinkedHashSet<String> getPreloadBusinesses(String timingType) {
        Intrinsics.checkNotNullParameter(timingType, "timingType");
        LinkedHashSet<String> linkedHashSet = getTimingPreloadMap().get(timingType);
        if (linkedHashSet == null) {
            return new LinkedHashSet<>();
        }
        return linkedHashSet;
    }

    public final boolean hasPreLoadBusinesses(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        String string = LegoPreloadConfigManagerKt.getKeva().getString(getPreloadABKey(key), "");
        if (string == null || string.length() <= 0) {
            return false;
        }
        return true;
    }

    @JvmStatic
    public static final void updatePreloadConfigWithKey(String str) {
        ConfigCenter configCenter = ConfigCenter.getInstance();
        LegoPreloadConfigManager legoPreloadConfigManager = INSTANCE;
        Object valueByKey = configCenter.getValueByKey(legoPreloadConfigManager.getPreloadABKey(str), false);
        if (valueByKey instanceof JsonPrimitive) {
            LegoPreloadConfigManagerKt.getKeva().storeString(legoPreloadConfigManager.getPreloadABKey(str), ((JsonElement) valueByKey).getAsString());
        } else {
            LegoPreloadConfigManagerKt.getKeva().storeString(legoPreloadConfigManager.getPreloadABKey(str), "");
        }
    }
}
