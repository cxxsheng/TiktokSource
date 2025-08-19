package com.ss.android.ugc.aweme.basic.experiment;

import X.C994390bsI;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class HalfOptSettingConfig {
    public static final C994390bsI Companion = new Object() { // from class: X.0bsI
    };
    public static final List<String> TOP_TOOLS_IDS = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"collection_entry", "order_entry", "0", "life_order"});
    public static final ArrayList<DiamondGroup> defaultDiamondGroup;
    public static final ArrayList<GroupConfig> defaultGroupConfig;

    @SerializedName("cache_expiration_time")
    public final Long expirationTime;

    @SerializedName("diamond_group")
    public final List<DiamondGroup> groupList;

    @SerializedName("group_props_config")
    public final List<GroupConfig> groupPropsConfig;

    @SerializedName("warm_enter_query")
    public final Integer warmEnterQuery;

    public final HalfOptSettingConfig copy(Long l, List<DiamondGroup> list, List<GroupConfig> list2, Integer num) {
        return new HalfOptSettingConfig(l, list, list2, num);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof HalfOptSettingConfig)) {
            return false;
        }
        HalfOptSettingConfig halfOptSettingConfig = (HalfOptSettingConfig) obj;
        return Intrinsics.areEqual(this.expirationTime, halfOptSettingConfig.expirationTime) && Intrinsics.areEqual(this.groupList, halfOptSettingConfig.groupList) && Intrinsics.areEqual(this.groupPropsConfig, halfOptSettingConfig.groupPropsConfig) && Intrinsics.areEqual(this.warmEnterQuery, halfOptSettingConfig.warmEnterQuery);
    }

    public int hashCode() {
        Long l = this.expirationTime;
        int iHashCode = (l == null ? 0 : l.hashCode()) * 31;
        List<DiamondGroup> list = this.groupList;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        List<GroupConfig> list2 = this.groupPropsConfig;
        int iHashCode3 = (iHashCode2 + (list2 == null ? 0 : list2.hashCode())) * 31;
        Integer num = this.warmEnterQuery;
        return iHashCode3 + (num != null ? num.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("HalfOptSettingConfig(expirationTime=");
        sb.append(this.expirationTime);
        sb.append(", groupList=");
        sb.append(this.groupList);
        sb.append(", groupPropsConfig=");
        sb.append(this.groupPropsConfig);
        sb.append(", warmEnterQuery=");
        sb.append(this.warmEnterQuery);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Long getExpirationTime() {
        return this.expirationTime;
    }

    public final List<DiamondGroup> getGroupList() {
        return this.groupList;
    }

    public final List<GroupConfig> getGroupPropsConfig() {
        return this.groupPropsConfig;
    }

    public final Integer getWarmEnterQuery() {
        return this.warmEnterQuery;
    }

    public HalfOptSettingConfig() {
        this(168L, defaultDiamondGroup, defaultGroupConfig, 0);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0bsI] */
    static {
        ArrayList<DiamondGroup> arrayList = new ArrayList<>();
        arrayList.add(new DiamondGroup("top_util_card", CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"collection_entry", "order_entry"})));
        arrayList.add(new DiamondGroup("top_life_service_entrance", CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"80", ProfileManager.VERSION, "2", "3", "4", "5", "6", "7", "8", GeckoXAdapter.DEFAULT_BUCKET_ID, GeckoXAdapter.DEFAULT_BUCKET_ID, "6000", "freelunch"})));
        defaultDiamondGroup = arrayList;
        ArrayList<GroupConfig> arrayList2 = new ArrayList<>();
        arrayList2.add(new GroupConfig("top_util_card", 15, 44));
        arrayList2.add(new GroupConfig("top_life_service_entrance", 12, 138));
        defaultGroupConfig = arrayList2;
    }

    public final GroupConfig getGroupConfig(String str) {
        List<GroupConfig> list = this.groupPropsConfig;
        Object obj = null;
        if (list == null) {
            return null;
        }
        Iterator<T> it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (Intrinsics.areEqual(((GroupConfig) next).getGroupID(), str)) {
                obj = next;
                break;
            }
        }
        return (GroupConfig) obj;
    }

    public final String getGroup(String str, NearbyPageType pageType) {
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        if (str == null) {
            return null;
        }
        if (GrouponTopToolEntranceExp.LIZIZ(pageType) && TOP_TOOLS_IDS.contains(str)) {
            return "life_header_tool_entrance";
        }
        List<DiamondGroup> list = this.groupList;
        if (list != null) {
            for (DiamondGroup diamondGroup : list) {
                List<String> viewId = diamondGroup.getViewId();
                if (viewId != null) {
                    Iterator<T> it = viewId.iterator();
                    while (it.hasNext()) {
                        if (Intrinsics.areEqual(str, it.next())) {
                            return diamondGroup.getGroupId();
                        }
                    }
                }
            }
        }
        return null;
    }

    public HalfOptSettingConfig(Long l, List<DiamondGroup> list, List<GroupConfig> list2, Integer num) {
        this.expirationTime = l;
        this.groupList = list;
        this.groupPropsConfig = list2;
        this.warmEnterQuery = num;
    }
}
