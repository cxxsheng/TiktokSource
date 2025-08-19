package com.bytedance.bdp.appbase.launchoption.contextservice.entity;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class ColdLaunchOptionEntity {
    public String awemeId;
    public String groupId;
    public String path;
    public String query;
    public JSONObject refererInfo;
    public String scene;
    public String shareTicket;
    public String subScene;

    public final String component1() {
        return this.path;
    }

    public final String component2() {
        return this.query;
    }

    public final String component3() {
        return this.scene;
    }

    public final String component4() {
        return this.subScene;
    }

    public final String component5() {
        return this.shareTicket;
    }

    public final String component6() {
        return this.groupId;
    }

    public final String component7() {
        return this.awemeId;
    }

    public final JSONObject component8() {
        return this.refererInfo;
    }

    public final ColdLaunchOptionEntity copy(String str, String str2, String str3, String str4, String str5, String str6, String str7, JSONObject jSONObject) {
        return new ColdLaunchOptionEntity(str, str2, str3, str4, str5, str6, str7, jSONObject);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ColdLaunchOptionEntity)) {
            return false;
        }
        ColdLaunchOptionEntity coldLaunchOptionEntity = (ColdLaunchOptionEntity) obj;
        return Intrinsics.areEqual(this.path, coldLaunchOptionEntity.path) && Intrinsics.areEqual(this.query, coldLaunchOptionEntity.query) && Intrinsics.areEqual(this.scene, coldLaunchOptionEntity.scene) && Intrinsics.areEqual(this.subScene, coldLaunchOptionEntity.subScene) && Intrinsics.areEqual(this.shareTicket, coldLaunchOptionEntity.shareTicket) && Intrinsics.areEqual(this.groupId, coldLaunchOptionEntity.groupId) && Intrinsics.areEqual(this.awemeId, coldLaunchOptionEntity.awemeId) && Intrinsics.areEqual(this.refererInfo, coldLaunchOptionEntity.refererInfo);
    }

    public int hashCode() {
        String str = this.path;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.query;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.scene;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.subScene;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.shareTicket;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.groupId;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.awemeId;
        int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
        JSONObject jSONObject = this.refererInfo;
        return iHashCode7 + (jSONObject != null ? jSONObject.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ColdLaunchOptionEntity(path=");
        sb.append(this.path);
        sb.append(", query=");
        sb.append(this.query);
        sb.append(", scene=");
        sb.append(this.scene);
        sb.append(", subScene=");
        sb.append(this.subScene);
        sb.append(", shareTicket=");
        sb.append(this.shareTicket);
        sb.append(", groupId=");
        sb.append(this.groupId);
        sb.append(", awemeId=");
        sb.append(this.awemeId);
        sb.append(", refererInfo=");
        sb.append(this.refererInfo);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public ColdLaunchOptionEntity() {
        this(null, null, null, null, null, null, null, null);
    }

    public ColdLaunchOptionEntity(String str, String str2, String str3, String str4, String str5, String str6, String str7, JSONObject jSONObject) {
        this.path = str;
        this.query = str2;
        this.scene = str3;
        this.subScene = str4;
        this.shareTicket = str5;
        this.groupId = str6;
        this.awemeId = str7;
        this.refererInfo = jSONObject;
    }
}
