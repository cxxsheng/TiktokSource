package com.bytedance.minigame.merge.appbase.approute.contextservice.entity;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class NavigateToMiniAppEntity {
    public final String appId;
    public final String callFrom;
    public final JSONObject extraData;
    public final String location;
    public final String query;
    public final String startPage;
    public final String versionType;

    public final NavigateToMiniAppEntity copy(String appId, String str, String str2, JSONObject jSONObject, String str3, String str4, String str5) {
        Intrinsics.checkNotNullParameter(appId, "appId");
        return new NavigateToMiniAppEntity(appId, str, str2, jSONObject, str3, str4, str5);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof NavigateToMiniAppEntity)) {
            return false;
        }
        NavigateToMiniAppEntity navigateToMiniAppEntity = (NavigateToMiniAppEntity) obj;
        return Intrinsics.areEqual(this.appId, navigateToMiniAppEntity.appId) && Intrinsics.areEqual(this.startPage, navigateToMiniAppEntity.startPage) && Intrinsics.areEqual(this.query, navigateToMiniAppEntity.query) && Intrinsics.areEqual(this.extraData, navigateToMiniAppEntity.extraData) && Intrinsics.areEqual(this.versionType, navigateToMiniAppEntity.versionType) && Intrinsics.areEqual(this.callFrom, navigateToMiniAppEntity.callFrom) && Intrinsics.areEqual(this.location, navigateToMiniAppEntity.location);
    }

    public int hashCode() {
        int iHashCode = this.appId.hashCode() * 31;
        String str = this.startPage;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.query;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        JSONObject jSONObject = this.extraData;
        int iHashCode4 = (iHashCode3 + (jSONObject == null ? 0 : jSONObject.hashCode())) * 31;
        String str3 = this.versionType;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.callFrom;
        int iHashCode6 = (iHashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.location;
        return iHashCode6 + (str5 != null ? str5.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("NavigateToMiniAppEntity(appId=");
        sb.append(this.appId);
        sb.append(", startPage=");
        sb.append(this.startPage);
        sb.append(", query=");
        sb.append(this.query);
        sb.append(", extraData=");
        sb.append(this.extraData);
        sb.append(", versionType=");
        sb.append(this.versionType);
        sb.append(", callFrom=");
        sb.append(this.callFrom);
        sb.append(", location=");
        sb.append(this.location);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getAppId() {
        return this.appId;
    }

    public final String getCallFrom() {
        return this.callFrom;
    }

    public final JSONObject getExtraData() {
        return this.extraData;
    }

    public final String getLocation() {
        return this.location;
    }

    public final String getQuery() {
        return this.query;
    }

    public final String getStartPage() {
        return this.startPage;
    }

    public final String getVersionType() {
        return this.versionType;
    }

    public NavigateToMiniAppEntity(String appId, String str, String str2, JSONObject jSONObject, String str3, String str4, String str5) {
        Intrinsics.checkNotNullParameter(appId, "appId");
        this.appId = appId;
        this.startPage = str;
        this.query = str2;
        this.extraData = jSONObject;
        this.versionType = str3;
        this.callFrom = str4;
        this.location = str5;
    }
}
