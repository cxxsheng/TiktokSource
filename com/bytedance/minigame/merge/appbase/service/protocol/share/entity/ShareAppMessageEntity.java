package com.bytedance.minigame.merge.appbase.service.protocol.share.entity;

import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes30.dex */
public final class ShareAppMessageEntity {
    public final String channel;
    public final String desc;
    public final String entryPath;
    public final JSONObject extra;
    public final String imageUrl;
    public final String linkTitle;
    public final String path;
    public final String query;
    public final String templateId;
    public final String title;
    public final boolean withShareTicket;

    public final ShareAppMessageEntity copy(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, boolean z, JSONObject jSONObject) {
        return new ShareAppMessageEntity(str, str2, str3, str4, str5, str6, str7, str8, str9, z, jSONObject);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ShareAppMessageEntity)) {
            return false;
        }
        ShareAppMessageEntity shareAppMessageEntity = (ShareAppMessageEntity) obj;
        return Intrinsics.areEqual(this.channel, shareAppMessageEntity.channel) && Intrinsics.areEqual(this.title, shareAppMessageEntity.title) && Intrinsics.areEqual(this.desc, shareAppMessageEntity.desc) && Intrinsics.areEqual(this.imageUrl, shareAppMessageEntity.imageUrl) && Intrinsics.areEqual(this.templateId, shareAppMessageEntity.templateId) && Intrinsics.areEqual(this.query, shareAppMessageEntity.query) && Intrinsics.areEqual(this.path, shareAppMessageEntity.path) && Intrinsics.areEqual(this.entryPath, shareAppMessageEntity.entryPath) && Intrinsics.areEqual(this.linkTitle, shareAppMessageEntity.linkTitle) && this.withShareTicket == shareAppMessageEntity.withShareTicket && Intrinsics.areEqual(this.extra, shareAppMessageEntity.extra);
    }

    public int hashCode() {
        String str = this.channel;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.title;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.desc;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.imageUrl;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.templateId;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.query;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.path;
        int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.entryPath;
        int iHashCode8 = (iHashCode7 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.linkTitle;
        int iHashCode9 = (((iHashCode8 + (str9 == null ? 0 : str9.hashCode())) * 31) + (this.withShareTicket ? 1231 : 1237)) * 31;
        JSONObject jSONObject = this.extra;
        return iHashCode9 + (jSONObject != null ? jSONObject.hashCode() : 0);
    }

    public String toString() {
        return "ShareAppMessageEntity(channel=" + this.channel + ", title=" + this.title + ", desc=" + this.desc + ", imageUrl=" + this.imageUrl + ", templateId=" + this.templateId + ", query=" + this.query + ", path=" + this.path + ", entryPath=" + this.entryPath + ", linkTitle=" + this.linkTitle + ", withShareTicket=" + this.withShareTicket + ", extra=" + this.extra + ')';
    }

    public final String getChannel() {
        return this.channel;
    }

    public final String getDesc() {
        return this.desc;
    }

    public final String getEntryPath() {
        return this.entryPath;
    }

    public final JSONObject getExtra() {
        return this.extra;
    }

    public final String getImageUrl() {
        return this.imageUrl;
    }

    public final String getLinkTitle() {
        return this.linkTitle;
    }

    public final String getPath() {
        return this.path;
    }

    public final String getQuery() {
        return this.query;
    }

    public final String getTemplateId() {
        return this.templateId;
    }

    public final String getTitle() {
        return this.title;
    }

    public final boolean getWithShareTicket() {
        return this.withShareTicket;
    }

    public ShareAppMessageEntity(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, boolean z, JSONObject jSONObject) {
        this.channel = str;
        this.title = str2;
        this.desc = str3;
        this.imageUrl = str4;
        this.templateId = str5;
        this.query = str6;
        this.path = str7;
        this.entryPath = str8;
        this.linkTitle = str9;
        this.withShareTicket = z;
        this.extra = jSONObject;
    }
}
