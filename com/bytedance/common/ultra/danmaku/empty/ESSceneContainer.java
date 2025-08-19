package com.bytedance.common.ultra.danmaku.empty;

import android.os.SystemClock;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class ESSceneContainer {
    public static final int $stable = 8;
    public final Map<EScene, Long> sceneSet;
    public final long thresholdMillis;

    public ESSceneContainer() {
        this(1200L);
    }

    public final void clear() {
        this.sceneSet.clear();
    }

    public final boolean isEmptyScene() {
        long jUptimeMillis = SystemClock.uptimeMillis();
        Map<EScene, Long> map = this.sceneSet;
        if (map.isEmpty()) {
            return false;
        }
        Iterator<Map.Entry<EScene, Long>> it = map.entrySet().iterator();
        while (it.hasNext()) {
            if (jUptimeMillis - it.next().getValue().longValue() >= this.thresholdMillis) {
                return true;
            }
        }
        return false;
    }

    public ESSceneContainer(long j) {
        this.thresholdMillis = j;
        this.sceneSet = new LinkedHashMap();
    }

    public final void removeScene(EScene scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        this.sceneSet.remove(scene);
    }

    public final void addScene(EScene scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        this.sceneSet.put(scene, Long.valueOf(SystemClock.uptimeMillis()));
    }

    public final void invokeOnAbuse(Function1<? super EScene, Unit> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        long jUptimeMillis = SystemClock.uptimeMillis();
        for (Map.Entry<EScene, Long> entry : this.sceneSet.entrySet()) {
            EScene key = entry.getKey();
            if (jUptimeMillis - entry.getValue().longValue() >= this.thresholdMillis) {
                block.invoke(key);
            }
        }
    }
}
