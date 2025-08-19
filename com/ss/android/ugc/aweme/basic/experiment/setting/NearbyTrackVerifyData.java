package com.ss.android.ugc.aweme.basic.experiment.setting;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class NearbyTrackVerifyData {

    @SerializedName("check_contain_pairs")
    public final Map<String, List<String>> checkContainPairs;

    @SerializedName("check_null_keys")
    public final ArrayList<String> checkNullKeys;

    @SerializedName("check_rule_id")
    public final String checkRuleId;

    @SerializedName("cover_model_map")
    public final Map<String, CoverModel> coverModelMap;

    @SerializedName("index_kv_pairs")
    public final Map<String, String> indexKVPairs;

    @SerializedName("index_key_values_pairs")
    public final Map<String, List<String>> indexKeyValuePairs;

    @SerializedName("strong_cover_kv_pairs")
    public final Map<String, String> strongCoverKVParis;

    @SerializedName("weak_cover_kv_pairs")
    public final Map<String, String> weakCoverKVParis;

    public final NearbyTrackVerifyData copy(String str, Map<String, String> map, Map<String, ? extends List<String>> map2, Map<String, ? extends List<String>> map3, Map<String, String> map4, Map<String, String> map5, ArrayList<String> arrayList, Map<String, CoverModel> map6) {
        return new NearbyTrackVerifyData(str, map, map2, map3, map4, map5, arrayList, map6);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof NearbyTrackVerifyData)) {
            return false;
        }
        NearbyTrackVerifyData nearbyTrackVerifyData = (NearbyTrackVerifyData) obj;
        return Intrinsics.areEqual(this.checkRuleId, nearbyTrackVerifyData.checkRuleId) && Intrinsics.areEqual(this.indexKVPairs, nearbyTrackVerifyData.indexKVPairs) && Intrinsics.areEqual(this.indexKeyValuePairs, nearbyTrackVerifyData.indexKeyValuePairs) && Intrinsics.areEqual(this.checkContainPairs, nearbyTrackVerifyData.checkContainPairs) && Intrinsics.areEqual(this.strongCoverKVParis, nearbyTrackVerifyData.strongCoverKVParis) && Intrinsics.areEqual(this.weakCoverKVParis, nearbyTrackVerifyData.weakCoverKVParis) && Intrinsics.areEqual(this.checkNullKeys, nearbyTrackVerifyData.checkNullKeys) && Intrinsics.areEqual(this.coverModelMap, nearbyTrackVerifyData.coverModelMap);
    }

    public int hashCode() {
        String str = this.checkRuleId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Map<String, String> map = this.indexKVPairs;
        int iHashCode2 = (iHashCode + (map == null ? 0 : map.hashCode())) * 31;
        Map<String, List<String>> map2 = this.indexKeyValuePairs;
        int iHashCode3 = (iHashCode2 + (map2 == null ? 0 : map2.hashCode())) * 31;
        Map<String, List<String>> map3 = this.checkContainPairs;
        int iHashCode4 = (iHashCode3 + (map3 == null ? 0 : map3.hashCode())) * 31;
        Map<String, String> map4 = this.strongCoverKVParis;
        int iHashCode5 = (iHashCode4 + (map4 == null ? 0 : map4.hashCode())) * 31;
        Map<String, String> map5 = this.weakCoverKVParis;
        int iHashCode6 = (iHashCode5 + (map5 == null ? 0 : map5.hashCode())) * 31;
        ArrayList<String> arrayList = this.checkNullKeys;
        int iHashCode7 = (iHashCode6 + (arrayList == null ? 0 : arrayList.hashCode())) * 31;
        Map<String, CoverModel> map6 = this.coverModelMap;
        return iHashCode7 + (map6 != null ? map6.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("NearbyTrackVerifyData(checkRuleId=");
        sb.append(this.checkRuleId);
        sb.append(", indexKVPairs=");
        sb.append(this.indexKVPairs);
        sb.append(", indexKeyValuePairs=");
        sb.append(this.indexKeyValuePairs);
        sb.append(", checkContainPairs=");
        sb.append(this.checkContainPairs);
        sb.append(", strongCoverKVParis=");
        sb.append(this.strongCoverKVParis);
        sb.append(", weakCoverKVParis=");
        sb.append(this.weakCoverKVParis);
        sb.append(", checkNullKeys=");
        sb.append(this.checkNullKeys);
        sb.append(", coverModelMap=");
        sb.append(this.coverModelMap);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Map<String, List<String>> getCheckContainPairs() {
        return this.checkContainPairs;
    }

    public final ArrayList<String> getCheckNullKeys() {
        return this.checkNullKeys;
    }

    public final String getCheckRuleId() {
        return this.checkRuleId;
    }

    public final Map<String, CoverModel> getCoverModelMap() {
        return this.coverModelMap;
    }

    public final Map<String, String> getIndexKVPairs() {
        return this.indexKVPairs;
    }

    public final Map<String, List<String>> getIndexKeyValuePairs() {
        return this.indexKeyValuePairs;
    }

    public final Map<String, String> getStrongCoverKVParis() {
        return this.strongCoverKVParis;
    }

    public final Map<String, String> getWeakCoverKVParis() {
        return this.weakCoverKVParis;
    }

    public NearbyTrackVerifyData() {
        this(null, null, null, null, null, null, null, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public NearbyTrackVerifyData(String str, Map<String, String> map, Map<String, ? extends List<String>> map2, Map<String, ? extends List<String>> map3, Map<String, String> map4, Map<String, String> map5, ArrayList<String> arrayList, Map<String, CoverModel> map6) {
        this.checkRuleId = str;
        this.indexKVPairs = map;
        this.indexKeyValuePairs = map2;
        this.checkContainPairs = map3;
        this.strongCoverKVParis = map4;
        this.weakCoverKVParis = map5;
        this.checkNullKeys = arrayList;
        this.coverModelMap = map6;
    }
}
