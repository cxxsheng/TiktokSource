package com.ss.android.ugc.aweme.search.helper;

import X.C1335550kkY;
import com.bytedance.ies.xbridge.api.INativeStorage;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS324S0000000_26;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes20.dex */
public final class SharedCollectStatusHelper {
    public static int LIZIZ;
    public static final SharedCollectStatusHelper LIZ = new SharedCollectStatusHelper();
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(762));

    @Subscribe
    public final void onReceiveMusicCollectEvent(C1335550kkY event) {
        Map map;
        Intrinsics.checkNotNullParameter(event, "event");
        Lazy lazy = LIZJ;
        Object storageItem = ((INativeStorage) lazy.getValue()).getStorageItem("music_collection_map");
        if ((storageItem instanceof Map) && (map = (Map) storageItem) != null && !map.isEmpty()) {
            Map mutableMap = MapsKt__MapsKt.toMutableMap(map);
            mutableMap.put(event.LIZIZ.getMusicId(), String.valueOf(event.LIZ));
            ((INativeStorage) lazy.getValue()).setStorageItem("music_collection_map", mutableMap);
            return;
        }
        ((INativeStorage) lazy.getValue()).setStorageItem("music_collection_map", MapsKt__MapsJVMKt.mapOf(new Pair(event.LIZIZ.getMusicId(), String.valueOf(event.LIZ))));
    }
}
