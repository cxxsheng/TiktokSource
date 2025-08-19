package com.ss.android.ugc.aweme.experiment;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Map;
import java.util.Objects;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class MyProfileTabBlockConfig {

    @SerializedName("service_tab_block_map")
    public final Map<String, Boolean> serviceTabBlockMap;

    @SerializedName("tab_block_map")
    public final Map<Integer, Boolean> tabBlackList;

    private Object[] getObjects() {
        return new Object[]{this.tabBlackList, this.serviceTabBlockMap};
    }

    public final MyProfileTabBlockConfig copy(Map<Integer, Boolean> tabBlackList, Map<String, Boolean> serviceTabBlockMap) {
        Intrinsics.checkNotNullParameter(tabBlackList, "tabBlackList");
        Intrinsics.checkNotNullParameter(serviceTabBlockMap, "serviceTabBlockMap");
        return new MyProfileTabBlockConfig(tabBlackList, serviceTabBlockMap);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof MyProfileTabBlockConfig) {
            return CheckNpe.checkEqual(((MyProfileTabBlockConfig) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("MyProfileTabBlockConfig:%s,%s", getObjects());
    }

    public final Map<String, Boolean> getServiceTabBlockMap() {
        return this.serviceTabBlockMap;
    }

    public final Map<Integer, Boolean> getTabBlackList() {
        return this.tabBlackList;
    }

    public MyProfileTabBlockConfig() {
        this(MapsKt__MapsKt.emptyMap(), MapsKt__MapsKt.emptyMap());
    }

    public MyProfileTabBlockConfig(Map<Integer, Boolean> tabBlackList, Map<String, Boolean> serviceTabBlockMap) {
        Intrinsics.checkNotNullParameter(tabBlackList, "tabBlackList");
        Intrinsics.checkNotNullParameter(serviceTabBlockMap, "serviceTabBlockMap");
        this.tabBlackList = tabBlackList;
        this.serviceTabBlockMap = serviceTabBlockMap;
    }
}
