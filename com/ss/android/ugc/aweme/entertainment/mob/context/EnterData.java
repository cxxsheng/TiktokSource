package com.ss.android.ugc.aweme.entertainment.mob.context;

import X.C1697100u9h;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.Map;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class EnterData implements Serializable {
    public static final C1697100u9h Companion = new C1697100u9h();

    @SerializedName("enter_id")
    public final String enterId;

    @SerializedName("enter_log_id")
    public final String enterLogId;

    @SerializedName("extra_map")
    public Map<String, ? extends Object> extraMap;

    @SerializedName("initial_map")
    public Map<String, ? extends Object> initalMap;

    @SerializedName("innerplay_enter_method")
    public String innerEnterMethod;

    @SerializedName("previous_page")
    public String previousPage;

    @SerializedName("sub_enter_from")
    public String subEnterFrom;

    @SerializedName("sub_enter_method")
    public final String subEnterMethod;

    @SerializedName("third_enter_from")
    public final String thirdEnterFrom;

    @SerializedName("third_enter_method")
    public final String thirdEnterMethod;

    @JvmStatic
    public static final EnterData toEnterData(String str) {
        Companion.getClass();
        return C1697100u9h.LIZ(str);
    }

    @JvmStatic
    public static final String toEnterDataString(EnterData enterData) {
        Companion.getClass();
        return C1697100u9h.LIZIZ(enterData);
    }

    public final EnterData copy(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, Map<String, ? extends Object> map, Map<String, ? extends Object> map2) {
        return new EnterData(str, str2, str3, str4, str5, str6, str7, str8, map, map2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof EnterData)) {
            return false;
        }
        EnterData enterData = (EnterData) obj;
        return Intrinsics.areEqual(this.previousPage, enterData.previousPage) && Intrinsics.areEqual(this.subEnterFrom, enterData.subEnterFrom) && Intrinsics.areEqual(this.thirdEnterFrom, enterData.thirdEnterFrom) && Intrinsics.areEqual(this.innerEnterMethod, enterData.innerEnterMethod) && Intrinsics.areEqual(this.subEnterMethod, enterData.subEnterMethod) && Intrinsics.areEqual(this.thirdEnterMethod, enterData.thirdEnterMethod) && Intrinsics.areEqual(this.enterId, enterData.enterId) && Intrinsics.areEqual(this.enterLogId, enterData.enterLogId) && Intrinsics.areEqual(this.initalMap, enterData.initalMap) && Intrinsics.areEqual(this.extraMap, enterData.extraMap);
    }

    public int hashCode() {
        String str = this.previousPage;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.subEnterFrom;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.thirdEnterFrom;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.innerEnterMethod;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.subEnterMethod;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.thirdEnterMethod;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.enterId;
        int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.enterLogId;
        int iHashCode8 = (iHashCode7 + (str8 == null ? 0 : str8.hashCode())) * 31;
        Map<String, ? extends Object> map = this.initalMap;
        int iHashCode9 = (iHashCode8 + (map == null ? 0 : map.hashCode())) * 31;
        Map<String, ? extends Object> map2 = this.extraMap;
        return iHashCode9 + (map2 != null ? map2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("EnterData(previousPage=");
        sb.append(this.previousPage);
        sb.append(", subEnterFrom=");
        sb.append(this.subEnterFrom);
        sb.append(", thirdEnterFrom=");
        sb.append(this.thirdEnterFrom);
        sb.append(", innerEnterMethod=");
        sb.append(this.innerEnterMethod);
        sb.append(", subEnterMethod=");
        sb.append(this.subEnterMethod);
        sb.append(", thirdEnterMethod=");
        sb.append(this.thirdEnterMethod);
        sb.append(", enterId=");
        sb.append(this.enterId);
        sb.append(", enterLogId=");
        sb.append(this.enterLogId);
        sb.append(", initalMap=");
        sb.append(this.initalMap);
        sb.append(", extraMap=");
        sb.append(this.extraMap);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getEnterId() {
        return this.enterId;
    }

    public final String getEnterLogId() {
        return this.enterLogId;
    }

    public final Map<String, Object> getExtraMap() {
        return this.extraMap;
    }

    public final Map<String, Object> getInitalMap() {
        return this.initalMap;
    }

    public final String getInnerEnterMethod() {
        return this.innerEnterMethod;
    }

    public final String getPreviousPage() {
        return this.previousPage;
    }

    public final String getSubEnterFrom() {
        return this.subEnterFrom;
    }

    public final String getSubEnterMethod() {
        return this.subEnterMethod;
    }

    public final String getThirdEnterFrom() {
        return this.thirdEnterFrom;
    }

    public final String getThirdEnterMethod() {
        return this.thirdEnterMethod;
    }

    public EnterData() {
        this(null, null, null, null, null, null, null, null, null, null);
    }

    public final void setExtraMap(Map<String, ? extends Object> map) {
        this.extraMap = map;
    }

    public final void setInitalMap(Map<String, ? extends Object> map) {
        this.initalMap = map;
    }

    public final void setInnerEnterMethod(String str) {
        this.innerEnterMethod = str;
    }

    public final void setPreviousPage(String str) {
        this.previousPage = str;
    }

    public final void setSubEnterFrom(String str) {
        this.subEnterFrom = str;
    }

    @JvmStatic
    public static final EnterData toEnterData(Map<String, String> map) {
        boolean z;
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        Companion.getClass();
        if (map != null && !map.isEmpty()) {
            z = false;
        } else {
            z = true;
        }
        String str8 = null;
        if (z) {
            return null;
        }
        if (map != null) {
            str = map.get("previous_page");
        } else {
            str = null;
        }
        if (!(str instanceof String)) {
            str = null;
        }
        String str9 = "";
        if (str == null) {
            str = "";
        }
        if (map != null) {
            str2 = map.get("sub_enter_from");
        } else {
            str2 = null;
        }
        if (!(str2 instanceof String) || str2 == null) {
            str2 = "";
        }
        if (map != null) {
            str3 = map.get("third_enter_from");
        } else {
            str3 = null;
        }
        if (!(str3 instanceof String) || str3 == null) {
            str3 = "";
        }
        if (map != null) {
            str4 = map.get("innerplay_enter_method");
        } else {
            str4 = null;
        }
        if (!(str4 instanceof String) || str4 == null) {
            str4 = "click";
        }
        if (map != null) {
            str5 = map.get("sub_enter_method");
        } else {
            str5 = null;
        }
        if (!(str5 instanceof String) || str5 == null) {
            str5 = "";
        }
        if (map != null) {
            str6 = map.get("third_enter_method");
        } else {
            str6 = null;
        }
        if (!(str6 instanceof String) || str6 == null) {
            str6 = "";
        }
        if (map != null) {
            str7 = map.get("enter_id");
        } else {
            str7 = null;
        }
        if (!(str7 instanceof String) || str7 == null) {
            str7 = "";
        }
        if (map != null) {
            str8 = map.get("enter_log_id");
        }
        if ((str8 instanceof String) && str8 != null) {
            str9 = str8;
        }
        return new EnterData(str, str2, str3, str4, str5, str6, str7, str9, map, null);
    }

    public EnterData(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, Map<String, ? extends Object> map, Map<String, ? extends Object> map2) {
        this.previousPage = str;
        this.subEnterFrom = str2;
        this.thirdEnterFrom = str3;
        this.innerEnterMethod = str4;
        this.subEnterMethod = str5;
        this.thirdEnterMethod = str6;
        this.enterId = str7;
        this.enterLogId = str8;
        this.initalMap = map;
        this.extraMap = map2;
    }
}
