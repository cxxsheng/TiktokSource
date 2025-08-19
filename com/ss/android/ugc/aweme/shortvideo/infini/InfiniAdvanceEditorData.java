package com.ss.android.ugc.aweme.shortvideo.infini;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class InfiniAdvanceEditorData implements Serializable {

    @SerializedName("track_panel_slot_position_data")
    public final Map<EditMode, List<Set<String>>> trackPanelSlotPositionData;

    @SerializedName("track_panel_slot_position_data_v2")
    public final Map<EditMode, List<Set<SimpleNLETrackSlotData>>> trackPanelSlotPositionDataV2;

    public final InfiniAdvanceEditorData copy(Map<EditMode, ? extends List<? extends Set<String>>> map, Map<EditMode, ? extends List<? extends Set<SimpleNLETrackSlotData>>> map2) {
        return new InfiniAdvanceEditorData(map, map2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof InfiniAdvanceEditorData)) {
            return false;
        }
        InfiniAdvanceEditorData infiniAdvanceEditorData = (InfiniAdvanceEditorData) obj;
        return Intrinsics.areEqual(this.trackPanelSlotPositionData, infiniAdvanceEditorData.trackPanelSlotPositionData) && Intrinsics.areEqual(this.trackPanelSlotPositionDataV2, infiniAdvanceEditorData.trackPanelSlotPositionDataV2);
    }

    public int hashCode() {
        Map<EditMode, List<Set<String>>> map = this.trackPanelSlotPositionData;
        int iHashCode = (map == null ? 0 : map.hashCode()) * 31;
        Map<EditMode, List<Set<SimpleNLETrackSlotData>>> map2 = this.trackPanelSlotPositionDataV2;
        return iHashCode + (map2 != null ? map2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("InfiniAdvanceEditorData(trackPanelSlotPositionData=");
        sb.append(this.trackPanelSlotPositionData);
        sb.append(", trackPanelSlotPositionDataV2=");
        sb.append(this.trackPanelSlotPositionDataV2);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Map<EditMode, List<Set<String>>> getTrackPanelSlotPositionData() {
        return this.trackPanelSlotPositionData;
    }

    public final Map<EditMode, List<Set<SimpleNLETrackSlotData>>> getTrackPanelSlotPositionDataV2() {
        return this.trackPanelSlotPositionDataV2;
    }

    public InfiniAdvanceEditorData() {
        this(null, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public InfiniAdvanceEditorData(Map<EditMode, ? extends List<? extends Set<String>>> map, Map<EditMode, ? extends List<? extends Set<SimpleNLETrackSlotData>>> map2) {
        this.trackPanelSlotPositionData = map;
        this.trackPanelSlotPositionDataV2 = map2;
    }
}
