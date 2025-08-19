package com.bytedance.android.livesdk.log.model;

import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class WishComboDataLog {
    public final HashMap<String, Long> groupCountMap = new HashMap<>();
    public final HashMap<String, Map<String, String>> groupExtraMap = new HashMap<>();

    public final HashMap<String, Long> getGroupCountMap() {
        return this.groupCountMap;
    }

    public final HashMap<String, Map<String, String>> getGroupExtraMap() {
        return this.groupExtraMap;
    }

    public final void clearMap() {
        this.groupCountMap.clear();
        this.groupExtraMap.clear();
    }

    public final void removeGroup(String groupId) {
        Intrinsics.checkNotNullParameter(groupId, "groupId");
        this.groupCountMap.remove(groupId);
        this.groupExtraMap.remove(groupId);
    }
}
