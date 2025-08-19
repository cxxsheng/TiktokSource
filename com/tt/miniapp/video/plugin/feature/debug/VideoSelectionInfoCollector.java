package com.tt.miniapp.video.plugin.feature.debug;

import com.tt.miniapp.video.strategy.module.impl.VideoSelectionStrategyModule;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeSet;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class VideoSelectionInfoCollector implements VideoSelectionStrategyModule.VideoSelectionInfoListener {
    public final HashMap<String, Object> selectionInfoMap = new HashMap<>();
    public final HashMap<Integer, TreeSet<DebugItem>> groupToDebugItemSet = new HashMap<>();

    public final HashMap<Integer, List<DebugItem>> getGroupToDebugItems() {
        HashMap<Integer, List<DebugItem>> map = new HashMap<>();
        for (Map.Entry<Integer, TreeSet<DebugItem>> entry : this.groupToDebugItemSet.entrySet()) {
            Integer key = entry.getKey();
            TreeSet<DebugItem> value = entry.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "entry.value");
            map.put(key, CollectionsKt___CollectionsKt.toList(value));
        }
        return map;
    }

    public final <T> T getSelectionInfo(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        T t2 = (T) this.selectionInfoMap.get(key);
        if (t2 == null) {
            return null;
        }
        return t2;
    }

    /* JADX WARN: Removed duplicated region for block: B:28:? A[RETURN, SYNTHETIC] */
    @Override // com.tt.miniapp.video.strategy.module.impl.VideoSelectionStrategyModule.VideoSelectionInfoListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onInfo(int r5, java.lang.String r6, java.lang.Object r7) {
        /*
            r4 = this;
            if (r6 != 0) goto L3
            return
        L3:
            java.util.HashMap<java.lang.String, java.lang.Object> r1 = r4.selectionInfoMap
            if (r7 != 0) goto L6e
            java.lang.String r0 = ""
        L9:
            r1.put(r6, r0)
            boolean r0 = com.bytedance.bdp.appbase.debug.DebugUtil.isLocalTest()
            if (r0 == 0) goto L5b
            r2 = 1
            if (r5 == r2) goto L2b
            java.lang.String r0 = "speed"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r6, r0)
            r1 = 2
            if (r0 != 0) goto L5c
            java.lang.String r0 = "recommend_bitrate"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r6, r0)
            if (r0 != 0) goto L5c
            r2 = 3
            if (r5 == r1) goto L2b
            if (r5 != r2) goto L5b
        L2b:
            if (r2 <= 0) goto L5b
        L2d:
            java.util.HashMap<java.lang.Integer, java.util.TreeSet<com.tt.miniapp.video.plugin.feature.debug.DebugItem>> r1 = r4.groupToDebugItemSet
            java.lang.Integer r0 = java.lang.Integer.valueOf(r2)
            java.lang.Object r3 = r1.get(r0)
            java.util.TreeSet r3 = (java.util.TreeSet) r3
            if (r3 != 0) goto L4e
            java.util.TreeSet r3 = new java.util.TreeSet
            com.tt.miniapp.video.plugin.feature.debug.VideoSelectionInfoCollector$onInfo$1 r0 = new com.tt.miniapp.video.plugin.feature.debug.VideoSelectionInfoCollector$onInfo$1
            r0.<init>()
            r3.<init>(r0)
            java.util.HashMap<java.lang.Integer, java.util.TreeSet<com.tt.miniapp.video.plugin.feature.debug.DebugItem>> r1 = r4.groupToDebugItemSet
            java.lang.Integer r0 = java.lang.Integer.valueOf(r2)
            r1.put(r0, r3)
        L4e:
            com.tt.miniapp.video.plugin.feature.debug.DebugItem r2 = new com.tt.miniapp.video.plugin.feature.debug.DebugItem
            java.lang.String r1 = java.lang.String.valueOf(r7)
            r0 = 0
            r2.<init>(r6, r1, r0)
            r3.add(r2)
        L5b:
            return
        L5c:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            r1.append(r6)
            java.lang.String r0 = "(kb/s)"
            r1.append(r0)
            java.lang.String r6 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r2 = 2
            goto L2d
        L6e:
            r0 = r7
            goto L9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tt.miniapp.video.plugin.feature.debug.VideoSelectionInfoCollector.onInfo(int, java.lang.String, java.lang.Object):void");
    }
}
