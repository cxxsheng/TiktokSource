package com.ss.android.ugc.aweme.ml.feature.pitaya.group;

import com.bytedance.pitaya.api.feature.store.PTYFeatureDescription;
import com.bytedance.pitaya.api.feature.store.PTYFeatureGroup;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes36.dex */
public final class AWEFeaturePTYGroup extends PTYFeatureGroup {
    public static final AWEFeaturePTYGroup INSTANCE = new AWEFeaturePTYGroup();

    @Override // com.bytedance.pitaya.api.feature.store.PTYFeatureGroup
    public String getGroupName() {
        return "ies_pty";
    }

    @Override // com.bytedance.pitaya.api.feature.store.PTYFeatureGroup
    public void traceEvent(String eventName, JSONObject params) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(params, "params");
    }

    @Override // com.bytedance.pitaya.api.feature.store.PTYFeatureGroup
    public List<String> getTrackEvents() {
        return CollectionsKt__CollectionsKt.emptyList();
    }

    @Override // com.bytedance.pitaya.api.feature.store.PTYFeatureGroup
    public List<PTYFeatureDescription> getDescription() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new PTYFeatureDescription("sliding_velocity", null, null, null, 3, 1, false, 0, 999, new ArrayList(), null, null));
        arrayList.add(new PTYFeatureDescription("sliding_velocity_x", null, null, null, 3, 1, false, 0, 999, new ArrayList(), null, null));
        arrayList.add(new PTYFeatureDescription("sliding_velocity_y", null, null, null, 3, 1, false, 0, 999, new ArrayList(), null, null));
        arrayList.add(new PTYFeatureDescription("continuous_clicks_start_x", null, null, null, 1, 1, false, 0, 999, new ArrayList(), null, null));
        arrayList.add(new PTYFeatureDescription("continuous_clicks_start_y", null, null, null, 1, 1, false, 0, 999, new ArrayList(), null, null));
        arrayList.add(new PTYFeatureDescription("continuous_clicks_end_x", null, null, null, 1, 1, false, 0, 999, new ArrayList(), null, null));
        arrayList.add(new PTYFeatureDescription("continuous_clicks_end_y", null, null, null, 1, 1, false, 0, 999, new ArrayList(), null, null));
        arrayList.add(new PTYFeatureDescription("task_page_status", null, null, null, 0, 1, false, 0, 999, new ArrayList(), null, null));
        arrayList.add(new PTYFeatureDescription("enter_from", null, null, null, 0, 1, false, 0, 999, new ArrayList(), null, null));
        return arrayList;
    }
}
