package com.ss.android.ugc.aweme.poi.ugc.model;

import X.C20318414Vn;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class UgcSelectiveBarParams implements Serializable {
    public static final C20318414Vn Companion = new C20318414Vn();

    @SerializedName("common_request_params")
    public Map<String, Object> commonRequestParams;

    @SerializedName("default_id")
    public String defaultId;

    @SerializedName("default_name")
    public String defaultName;

    @SerializedName("initial_request_params")
    public Map<String, Object> initialRequestParams;

    @SerializedName("navbar_title")
    public String navBarTitle;

    @SerializedName("type")
    public Integer type;

    public final UgcSelectiveBarParams copy(Integer num, String str, String str2, String str3, Map<String, Object> map, Map<String, Object> map2) {
        return new UgcSelectiveBarParams(num, str, str2, str3, map, map2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof UgcSelectiveBarParams)) {
            return false;
        }
        UgcSelectiveBarParams ugcSelectiveBarParams = (UgcSelectiveBarParams) obj;
        return Intrinsics.areEqual(this.type, ugcSelectiveBarParams.type) && Intrinsics.areEqual(this.defaultName, ugcSelectiveBarParams.defaultName) && Intrinsics.areEqual(this.defaultId, ugcSelectiveBarParams.defaultId) && Intrinsics.areEqual(this.navBarTitle, ugcSelectiveBarParams.navBarTitle) && Intrinsics.areEqual(this.commonRequestParams, ugcSelectiveBarParams.commonRequestParams) && Intrinsics.areEqual(this.initialRequestParams, ugcSelectiveBarParams.initialRequestParams);
    }

    public int hashCode() {
        Integer num = this.type;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.defaultName;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.defaultId;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.navBarTitle;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Map<String, Object> map = this.commonRequestParams;
        int iHashCode5 = (iHashCode4 + (map == null ? 0 : map.hashCode())) * 31;
        Map<String, Object> map2 = this.initialRequestParams;
        return iHashCode5 + (map2 != null ? map2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("UgcSelectiveBarParams(type=");
        sb.append(this.type);
        sb.append(", defaultName=");
        sb.append(this.defaultName);
        sb.append(", defaultId=");
        sb.append(this.defaultId);
        sb.append(", navBarTitle=");
        sb.append(this.navBarTitle);
        sb.append(", commonRequestParams=");
        sb.append(this.commonRequestParams);
        sb.append(", initialRequestParams=");
        sb.append(this.initialRequestParams);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Map<String, Object> getCommonRequestParams() {
        return this.commonRequestParams;
    }

    public final String getDefaultId() {
        return this.defaultId;
    }

    public final String getDefaultName() {
        return this.defaultName;
    }

    public final Map<String, Object> getInitialRequestParams() {
        return this.initialRequestParams;
    }

    public final String getNavBarTitle() {
        return this.navBarTitle;
    }

    public final Integer getType() {
        return this.type;
    }

    public UgcSelectiveBarParams() {
        this(null, null, null, null, null, null);
    }

    public final void setCommonRequestParams(Map<String, Object> map) {
        this.commonRequestParams = map;
    }

    public final void setDefaultId(String str) {
        this.defaultId = str;
    }

    public final void setDefaultName(String str) {
        this.defaultName = str;
    }

    public final void setInitialRequestParams(Map<String, Object> map) {
        this.initialRequestParams = map;
    }

    public final void setNavBarTitle(String str) {
        this.navBarTitle = str;
    }

    public final void setType(Integer num) {
        this.type = num;
    }

    public UgcSelectiveBarParams(Integer num, String str, String str2, String str3, Map<String, Object> map, Map<String, Object> map2) {
        this.type = num;
        this.defaultName = str;
        this.defaultId = str2;
        this.navBarTitle = str3;
        this.commonRequestParams = map;
        this.initialRequestParams = map2;
    }
}
