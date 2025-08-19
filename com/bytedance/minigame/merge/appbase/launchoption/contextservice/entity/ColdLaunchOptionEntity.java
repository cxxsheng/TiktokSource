package com.bytedance.minigame.merge.appbase.launchoption.contextservice.entity;

import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class ColdLaunchOptionEntity {
    public String awemeId;
    public String extra;
    public String groupId;
    public boolean isSticky;
    public String path;
    public String query;
    public JSONObject refererInfo;
    public String scene;
    public String shareTicket;
    public String subScene;
    public boolean suggestCreateRoomAutomatically;

    public final String component1() {
        return this.path;
    }

    public final String component10() {
        return this.awemeId;
    }

    public final boolean component11() {
        return this.suggestCreateRoomAutomatically;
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

    public final JSONObject component7() {
        return this.refererInfo;
    }

    public final String component8() {
        return this.extra;
    }

    public final boolean component9() {
        return this.isSticky;
    }

    public final ColdLaunchOptionEntity copy(String str, String str2, String str3, String str4, String str5, String str6, JSONObject jSONObject, String str7, boolean z, String str8, boolean z2) {
        return new ColdLaunchOptionEntity(str, str2, str3, str4, str5, str6, jSONObject, str7, z, str8, z2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ColdLaunchOptionEntity)) {
            return false;
        }
        ColdLaunchOptionEntity coldLaunchOptionEntity = (ColdLaunchOptionEntity) obj;
        return Intrinsics.areEqual(this.path, coldLaunchOptionEntity.path) && Intrinsics.areEqual(this.query, coldLaunchOptionEntity.query) && Intrinsics.areEqual(this.scene, coldLaunchOptionEntity.scene) && Intrinsics.areEqual(this.subScene, coldLaunchOptionEntity.subScene) && Intrinsics.areEqual(this.shareTicket, coldLaunchOptionEntity.shareTicket) && Intrinsics.areEqual(this.groupId, coldLaunchOptionEntity.groupId) && Intrinsics.areEqual(this.refererInfo, coldLaunchOptionEntity.refererInfo) && Intrinsics.areEqual(this.extra, coldLaunchOptionEntity.extra) && this.isSticky == coldLaunchOptionEntity.isSticky && Intrinsics.areEqual(this.awemeId, coldLaunchOptionEntity.awemeId) && this.suggestCreateRoomAutomatically == coldLaunchOptionEntity.suggestCreateRoomAutomatically;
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
        JSONObject jSONObject = this.refererInfo;
        int iHashCode7 = (iHashCode6 + (jSONObject == null ? 0 : jSONObject.hashCode())) * 31;
        String str7 = this.extra;
        int iHashCode8 = (((iHashCode7 + (str7 == null ? 0 : str7.hashCode())) * 31) + (this.isSticky ? 1231 : 1237)) * 31;
        String str8 = this.awemeId;
        return ((iHashCode8 + (str8 != null ? str8.hashCode() : 0)) * 31) + (this.suggestCreateRoomAutomatically ? 1231 : 1237);
    }

    public String toString() {
        return "ColdLaunchOptionEntity(path=" + this.path + ", query=" + this.query + ", scene=" + this.scene + ", subScene=" + this.subScene + ", shareTicket=" + this.shareTicket + ", groupId=" + this.groupId + ", refererInfo=" + this.refererInfo + ", extra=" + this.extra + ", isSticky=" + this.isSticky + ", awemeId=" + this.awemeId + ", suggestCreateRoomAutomatically=" + this.suggestCreateRoomAutomatically + ')';
    }

    public ColdLaunchOptionEntity() {
        this(null, null, null, null, null, null, null, null, true, null, false);
    }

    public ColdLaunchOptionEntity(String str, String str2, String str3, String str4, String str5, String str6, JSONObject jSONObject, String str7, boolean z, String str8, boolean z2) {
        this.path = str;
        this.query = str2;
        this.scene = str3;
        this.subScene = str4;
        this.shareTicket = str5;
        this.groupId = str6;
        this.refererInfo = jSONObject;
        this.extra = str7;
        this.isSticky = z;
        this.awemeId = str8;
        this.suggestCreateRoomAutomatically = z2;
    }
}
