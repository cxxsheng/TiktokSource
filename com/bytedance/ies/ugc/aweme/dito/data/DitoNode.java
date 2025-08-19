package com.bytedance.ies.ugc.aweme.dito.data;

import X.C1279410jI0;
import X.C1912250zki;
import X.C1912510zl8;
import com.bytedance.ies.ugc.aweme.dito.utils.DitoExtUtilsKt;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class DitoNode implements Serializable {
    public static final String CLEAR = "clear";
    public static final C1912250zki Companion = new Object() { // from class: X.0zki
    };
    public static final String DITO_TRACK_TYPE = "ditoTrackType";
    public static final String DITO_TRACK_TYPE_GLOBAL = "global";
    public static final String KEY_BTM_PARAMS = "btmParams";
    public static final String LOAD_MORE = "loadMore";
    public static final String LOAD_STRATEGY_AFTER_FMP = "afterFmp";
    public static final String LOAD_STRATEGY_DEFAULT = "default";
    public static final String LOAD_STRATEGY_MANUAL = "manual";
    public static final String REFRESH = "refresh";
    public static final String REMOVE = "remove";
    public static final String UPDATE = "update";

    @SerializedName("btmParams")
    public final Map<String, Object> btmParams;

    @SerializedName("config")
    public final C1912510zl8 config;

    @SerializedName("customTag")
    public final String customTag;

    @SerializedName("data")
    public C1279410jI0 data;

    @SerializedName("data_ref")
    public Integer dataRef;

    @SerializedName("events")
    public List<DitoEvent> events;

    @SerializedName("isFloat")
    public boolean isFloat;

    @SerializedName(alternate = {"isSingle"}, value = "multiColumn")
    public boolean multiColumn;

    @SerializedName("pageColumns")
    public int pageColumns;
    public Object rawData;

    @SerializedName("receivePageScroll")
    public final boolean receivePageScroll;

    @SerializedName("style")
    public DitoStyle style;

    @SerializedName("subType")
    public String subType;

    @SerializedName("template")
    public Map<String, String> template;

    @SerializedName("trackParams")
    public final Map<String, Object> trackParams;

    @SerializedName("track_params_ref")
    public Integer trackParamsRef;

    @SerializedName("type")
    public String type;

    @SerializedName("updateType")
    public String updateType;
    public boolean viewStubInflated;

    @Deprecated(message = "Replaced by isComponentStick or isChildViewStick")
    public static /* synthetic */ void isStick$annotations() {
    }

    public final DitoNode copy(String str, String str2, boolean z, String str3, boolean z2, C1279410jI0 c1279410jI0, int i, DitoStyle ditoStyle, C1912510zl8 c1912510zl8, Map<String, String> map, List<DitoEvent> list, boolean z3, String str4, Map<String, ? extends Object> map2, Map<String, ? extends Object> map3, Integer num, Integer num2, Object obj) {
        return new DitoNode(str, str2, z, str3, z2, c1279410jI0, i, ditoStyle, c1912510zl8, map, list, z3, str4, map2, map3, num, num2, obj);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DitoNode)) {
            return false;
        }
        DitoNode ditoNode = (DitoNode) obj;
        return Intrinsics.areEqual(this.type, ditoNode.type) && Intrinsics.areEqual(this.subType, ditoNode.subType) && this.multiColumn == ditoNode.multiColumn && Intrinsics.areEqual(this.updateType, ditoNode.updateType) && this.isFloat == ditoNode.isFloat && Intrinsics.areEqual(this.data, ditoNode.data) && this.pageColumns == ditoNode.pageColumns && Intrinsics.areEqual(this.style, ditoNode.style) && Intrinsics.areEqual(this.config, ditoNode.config) && Intrinsics.areEqual(this.template, ditoNode.template) && Intrinsics.areEqual(this.events, ditoNode.events) && this.receivePageScroll == ditoNode.receivePageScroll && Intrinsics.areEqual(this.customTag, ditoNode.customTag) && Intrinsics.areEqual(this.trackParams, ditoNode.trackParams) && Intrinsics.areEqual(this.btmParams, ditoNode.btmParams) && Intrinsics.areEqual(this.dataRef, ditoNode.dataRef) && Intrinsics.areEqual(this.trackParamsRef, ditoNode.trackParamsRef) && Intrinsics.areEqual(this.rawData, ditoNode.rawData);
    }

    public int hashCode() {
        String str = this.type;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.subType;
        int iHashCode2 = (((iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31) + (this.multiColumn ? 1231 : 1237)) * 31;
        String str3 = this.updateType;
        int iHashCode3 = (((iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31) + (this.isFloat ? 1231 : 1237)) * 31;
        C1279410jI0 c1279410jI0 = this.data;
        int iHashCode4 = (((iHashCode3 + (c1279410jI0 == null ? 0 : c1279410jI0.hashCode())) * 31) + this.pageColumns) * 31;
        DitoStyle ditoStyle = this.style;
        int iHashCode5 = (iHashCode4 + (ditoStyle == null ? 0 : ditoStyle.hashCode())) * 31;
        C1912510zl8 c1912510zl8 = this.config;
        int iHashCode6 = (iHashCode5 + (c1912510zl8 == null ? 0 : c1912510zl8.hashCode())) * 31;
        Map<String, String> map = this.template;
        int iHashCode7 = (iHashCode6 + (map == null ? 0 : map.hashCode())) * 31;
        List<DitoEvent> list = this.events;
        int iHashCode8 = (((iHashCode7 + (list == null ? 0 : list.hashCode())) * 31) + (this.receivePageScroll ? 1231 : 1237)) * 31;
        String str4 = this.customTag;
        int iHashCode9 = (iHashCode8 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Map<String, Object> map2 = this.trackParams;
        int iHashCode10 = (iHashCode9 + (map2 == null ? 0 : map2.hashCode())) * 31;
        Map<String, Object> map3 = this.btmParams;
        int iHashCode11 = (iHashCode10 + (map3 == null ? 0 : map3.hashCode())) * 31;
        Integer num = this.dataRef;
        int iHashCode12 = (iHashCode11 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.trackParamsRef;
        int iHashCode13 = (iHashCode12 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Object obj = this.rawData;
        return iHashCode13 + (obj != null ? obj.hashCode() : 0);
    }

    public final void markViewStubInflated() {
        this.viewStubInflated = true;
    }

    public String toString() {
        return "DitoNode(type=" + this.type + ", subType=" + this.subType + ", multiColumn=" + this.multiColumn + ", updateType=" + this.updateType + ", isFloat=" + this.isFloat + ", data=" + this.data + ", pageColumns=" + this.pageColumns + ", style=" + this.style + ", config=" + this.config + ", template=" + this.template + ", events=" + this.events + ", receivePageScroll=" + this.receivePageScroll + ", customTag=" + this.customTag + ", trackParams=" + this.trackParams + ", btmParams=" + this.btmParams + ", dataRef=" + this.dataRef + ", trackParamsRef=" + this.trackParamsRef + ", rawData=" + this.rawData + ')';
    }

    public final Map<String, Object> getBtmParams() {
        return this.btmParams;
    }

    public final C1912510zl8 getConfig() {
        return this.config;
    }

    public final String getCustomTag() {
        return this.customTag;
    }

    public final C1279410jI0 getData() {
        return this.data;
    }

    public final Integer getDataRef() {
        return this.dataRef;
    }

    public final List<DitoEvent> getEvents() {
        return this.events;
    }

    public final boolean getMultiColumn() {
        return this.multiColumn;
    }

    public final int getPageColumns() {
        return this.pageColumns;
    }

    public final Object getRawData() {
        return this.rawData;
    }

    public final boolean getReceivePageScroll() {
        return this.receivePageScroll;
    }

    public final DitoStyle getStyle() {
        return this.style;
    }

    public final String getSubType() {
        return this.subType;
    }

    public final Map<String, String> getTemplate() {
        return this.template;
    }

    public final Map<String, Object> getTrackParams() {
        return this.trackParams;
    }

    public final Integer getTrackParamsRef() {
        return this.trackParamsRef;
    }

    public final String getType() {
        return this.type;
    }

    public final String getUpdateType() {
        return this.updateType;
    }

    public final boolean isFloat() {
        return this.isFloat;
    }

    public final int pageColumns() {
        int i = this.pageColumns;
        if (i == 0) {
            return 1;
        }
        return i;
    }

    public final boolean isChildViewStickNode() {
        if (!isStick() && !isChildViewStick()) {
            return false;
        }
        return true;
    }

    public final boolean isComponentNode() {
        return Intrinsics.areEqual(this.type, "component");
    }

    public final boolean isComponentStick() {
        DitoStyle ditoStyle = this.style;
        if (ditoStyle != null) {
            return ditoStyle.getComponentStick();
        }
        return false;
    }

    public final boolean isComponentStickNode() {
        if (!isStick() && !isComponentStick()) {
            return false;
        }
        return true;
    }

    public final boolean isGroupNode() {
        return Intrinsics.areEqual(this.type, "group");
    }

    public final Boolean isPresetSizeCacheEnable() {
        C1912510zl8 c1912510zl8 = this.config;
        if (c1912510zl8 != null) {
            return c1912510zl8.LIZ();
        }
        return null;
    }

    public final boolean isStick() {
        DitoStyle ditoStyle = this.style;
        if (ditoStyle != null) {
            return ditoStyle.isStick();
        }
        return false;
    }

    public DitoNode() {
        this(null, null, false, "refresh", false, null, 1, null, null, null, null, false, null, null, null, null, null, null);
    }

    public final boolean isInflateViewStubAfterFmp() {
        String strLIZIZ;
        C1912510zl8 c1912510zl8 = this.config;
        if (c1912510zl8 != null) {
            strLIZIZ = c1912510zl8.LIZIZ();
        } else {
            strLIZIZ = null;
        }
        return Intrinsics.areEqual(strLIZIZ, "afterFmp");
    }

    public final boolean isPreloadInBody() {
        C1912510zl8 c1912510zl8 = this.config;
        if (c1912510zl8 != null) {
            return Intrinsics.areEqual(c1912510zl8.LJFF(), Boolean.TRUE);
        }
        return false;
    }

    public final boolean isStickNode() {
        if (!isStick() && !isComponentStick() && !isChildViewStick()) {
            return false;
        }
        return true;
    }

    public final boolean isChildViewStick() {
        ChildViewStick childViewStick;
        DitoStyle ditoStyle = this.style;
        if (ditoStyle == null || (childViewStick = ditoStyle.getChildViewStick()) == null || !childViewStick.isStick() || !DitoExtUtilsKt.isNotNullOrEmpty(childViewStick.getStickNodeId()) || !DitoExtUtilsKt.isNotNullOrEmpty(childViewStick.getStickNodeContainerId())) {
            return false;
        }
        return true;
    }

    public final void setData(C1279410jI0 c1279410jI0) {
        this.data = c1279410jI0;
    }

    public final void setDataRef(Integer num) {
        this.dataRef = num;
    }

    public final void setEvents(List<DitoEvent> list) {
        this.events = list;
    }

    public final void setFloat(boolean z) {
        this.isFloat = z;
    }

    public final void setMultiColumn(boolean z) {
        this.multiColumn = z;
    }

    public final void setPageColumns(int i) {
        this.pageColumns = i;
    }

    public final void setRawData(Object obj) {
        this.rawData = obj;
    }

    public final void setStyle(DitoStyle ditoStyle) {
        this.style = ditoStyle;
    }

    public final void setSubType(String str) {
        this.subType = str;
    }

    public final void setTemplate(Map<String, String> map) {
        this.template = map;
    }

    public final void setTrackParamsRef(Integer num) {
        this.trackParamsRef = num;
    }

    public final void setType(String str) {
        this.type = str;
    }

    public final void setUpdateType(String str) {
        this.updateType = str;
    }

    public final List<DitoActionModel> getActions(String str) {
        List<DitoEvent> list;
        if (str == null || (list = this.events) == null) {
            return null;
        }
        for (DitoEvent ditoEvent : list) {
            if (Intrinsics.areEqual(ditoEvent.getName(), str)) {
                return ditoEvent.getActions();
            }
        }
        return null;
    }

    public final boolean isViewStubAndNotInflated(boolean z) {
        String strLIZIZ;
        C1912510zl8 c1912510zl8 = this.config;
        if (c1912510zl8 == null || !c1912510zl8.LJ()) {
            if (!z) {
                return false;
            }
            C1912510zl8 c1912510zl82 = this.config;
            String strLIZIZ2 = null;
            if (c1912510zl82 != null) {
                strLIZIZ = c1912510zl82.LIZIZ();
            } else {
                strLIZIZ = null;
            }
            if (!Intrinsics.areEqual(strLIZIZ, "afterFmp")) {
                C1912510zl8 c1912510zl83 = this.config;
                if (c1912510zl83 != null) {
                    strLIZIZ2 = c1912510zl83.LIZIZ();
                }
                if (!Intrinsics.areEqual(strLIZIZ2, "manual")) {
                    return false;
                }
            }
        }
        if (this.viewStubInflated) {
            return false;
        }
        return true;
    }

    public final DitoActionModel getAction(String str, String str2) {
        List<DitoActionModel> actions;
        Object obj = null;
        if (str == null || str2 == null || (actions = getActions(str)) == null) {
            return null;
        }
        Iterator<T> it = actions.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (Intrinsics.areEqual(((DitoActionModel) next).getType(), str2)) {
                obj = next;
                break;
            }
        }
        return (DitoActionModel) obj;
    }

    public DitoNode(String str, String str2, boolean z, String str3, boolean z2, C1279410jI0 c1279410jI0, int i, DitoStyle ditoStyle, C1912510zl8 c1912510zl8, Map<String, String> map, List<DitoEvent> list, boolean z3, String str4, Map<String, ? extends Object> map2, Map<String, ? extends Object> map3, Integer num, Integer num2, Object obj) {
        this.type = str;
        this.subType = str2;
        this.multiColumn = z;
        this.updateType = str3;
        this.isFloat = z2;
        this.data = c1279410jI0;
        this.pageColumns = i;
        this.style = ditoStyle;
        this.config = c1912510zl8;
        this.template = map;
        this.events = list;
        this.receivePageScroll = z3;
        this.customTag = str4;
        this.trackParams = map2;
        this.btmParams = map3;
        this.dataRef = num;
        this.trackParamsRef = num2;
        this.rawData = obj;
    }
}
