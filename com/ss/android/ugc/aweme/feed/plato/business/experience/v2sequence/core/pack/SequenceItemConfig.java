package com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.core.pack;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.core.operators.OperatorConfig;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class SequenceItemConfig {
    public final List<SequenceConfig> dynamicSubStruct;
    public final List<String> extendSingleFeedScenes;
    public final List<String> featureList;
    public final SequenceFilter filter;
    public final Map<String, List<OperatorConfig>> mergeFeature;
    public final List<List<String>> scenes;
    public final int structType;
    public final List<String> subStruct;

    public final SequenceItemConfig copy(int i, List<? extends List<String>> scenes, List<String> list, Map<String, ? extends List<OperatorConfig>> map, SequenceFilter sequenceFilter, List<SequenceConfig> list2, List<String> list3, List<String> list4) {
        Intrinsics.checkNotNullParameter(scenes, "scenes");
        return new SequenceItemConfig(i, scenes, list, map, sequenceFilter, list2, list3, list4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SequenceItemConfig)) {
            return false;
        }
        SequenceItemConfig sequenceItemConfig = (SequenceItemConfig) obj;
        return this.structType == sequenceItemConfig.structType && Intrinsics.areEqual(this.scenes, sequenceItemConfig.scenes) && Intrinsics.areEqual(this.featureList, sequenceItemConfig.featureList) && Intrinsics.areEqual(this.mergeFeature, sequenceItemConfig.mergeFeature) && Intrinsics.areEqual(this.filter, sequenceItemConfig.filter) && Intrinsics.areEqual(this.dynamicSubStruct, sequenceItemConfig.dynamicSubStruct) && Intrinsics.areEqual(this.subStruct, sequenceItemConfig.subStruct) && Intrinsics.areEqual(this.extendSingleFeedScenes, sequenceItemConfig.extendSingleFeedScenes);
    }

    public int hashCode() {
        int iHashCode = ((this.structType * 31) + this.scenes.hashCode()) * 31;
        List<String> list = this.featureList;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        Map<String, List<OperatorConfig>> map = this.mergeFeature;
        int iHashCode3 = (iHashCode2 + (map == null ? 0 : map.hashCode())) * 31;
        SequenceFilter sequenceFilter = this.filter;
        int iHashCode4 = (iHashCode3 + (sequenceFilter == null ? 0 : sequenceFilter.hashCode())) * 31;
        List<SequenceConfig> list2 = this.dynamicSubStruct;
        int iHashCode5 = (iHashCode4 + (list2 == null ? 0 : list2.hashCode())) * 31;
        List<String> list3 = this.subStruct;
        int iHashCode6 = (iHashCode5 + (list3 == null ? 0 : list3.hashCode())) * 31;
        List<String> list4 = this.extendSingleFeedScenes;
        return iHashCode6 + (list4 != null ? list4.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SequenceItemConfig(structType=");
        sb.append(this.structType);
        sb.append(", scenes=");
        sb.append(this.scenes);
        sb.append(", featureList=");
        sb.append(this.featureList);
        sb.append(", mergeFeature=");
        sb.append(this.mergeFeature);
        sb.append(", filter=");
        sb.append(this.filter);
        sb.append(", dynamicSubStruct=");
        sb.append(this.dynamicSubStruct);
        sb.append(", subStruct=");
        sb.append(this.subStruct);
        sb.append(", extendSingleFeedScenes=");
        sb.append(this.extendSingleFeedScenes);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<SequenceConfig> getDynamicSubStruct() {
        return this.dynamicSubStruct;
    }

    public final List<String> getExtendSingleFeedScenes() {
        return this.extendSingleFeedScenes;
    }

    public final List<String> getFeatureList() {
        return this.featureList;
    }

    public final SequenceFilter getFilter() {
        return this.filter;
    }

    public final Map<String, List<OperatorConfig>> getMergeFeature() {
        return this.mergeFeature;
    }

    public final List<List<String>> getScenes() {
        return this.scenes;
    }

    public final int getStructType() {
        return this.structType;
    }

    public final List<String> getSubStruct() {
        return this.subStruct;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public SequenceItemConfig(int i, List<? extends List<String>> scenes, List<String> list, Map<String, ? extends List<OperatorConfig>> map, SequenceFilter sequenceFilter, List<SequenceConfig> list2, List<String> list3, List<String> list4) {
        Intrinsics.checkNotNullParameter(scenes, "scenes");
        this.structType = i;
        this.scenes = scenes;
        this.featureList = list;
        this.mergeFeature = map;
        this.filter = sequenceFilter;
        this.dynamicSubStruct = list2;
        this.subStruct = list3;
        this.extendSingleFeedScenes = list4;
    }
}
