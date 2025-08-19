package com.ss.android.ugc.aweme.services.composer;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes54.dex */
public final class AiPublishCoverInfo {
    public String backgroundUrl;
    public Float coverGenCost;
    public String coverUrl;
    public String effectId;
    public String errorMsg;
    public String query;
    public String templateId;

    public final AiPublishCoverInfo copy(String str, Float f, String str2, String str3, String str4, String str5, String str6) {
        return new AiPublishCoverInfo(str, f, str2, str3, str4, str5, str6);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AiPublishCoverInfo)) {
            return false;
        }
        AiPublishCoverInfo aiPublishCoverInfo = (AiPublishCoverInfo) obj;
        return Intrinsics.areEqual(this.coverUrl, aiPublishCoverInfo.coverUrl) && Intrinsics.areEqual((Object) this.coverGenCost, (Object) aiPublishCoverInfo.coverGenCost) && Intrinsics.areEqual(this.templateId, aiPublishCoverInfo.templateId) && Intrinsics.areEqual(this.effectId, aiPublishCoverInfo.effectId) && Intrinsics.areEqual(this.backgroundUrl, aiPublishCoverInfo.backgroundUrl) && Intrinsics.areEqual(this.query, aiPublishCoverInfo.query) && Intrinsics.areEqual(this.errorMsg, aiPublishCoverInfo.errorMsg);
    }

    public int hashCode() {
        String str = this.coverUrl;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Float f = this.coverGenCost;
        int iHashCode2 = (iHashCode + (f == null ? 0 : f.hashCode())) * 31;
        String str2 = this.templateId;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.effectId;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.backgroundUrl;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.query;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.errorMsg;
        return iHashCode6 + (str6 != null ? str6.hashCode() : 0);
    }

    public final String getBackgroundUrl() {
        return this.backgroundUrl;
    }

    public final Float getCoverGenCost() {
        return this.coverGenCost;
    }

    public final String getCoverUrl() {
        return this.coverUrl;
    }

    public final String getEffectId() {
        return this.effectId;
    }

    public final String getErrorMsg() {
        return this.errorMsg;
    }

    public final String getQuery() {
        return this.query;
    }

    public final String getTemplateId() {
        return this.templateId;
    }

    public AiPublishCoverInfo() {
        this(null, Float.valueOf(0.0f), null, null, null, null, null);
    }

    public String toString() {
        String str = "coverUrl=" + this.coverUrl + ", coverGenCost=" + this.coverGenCost + ", templateId=" + this.templateId + ", effectId=" + this.effectId + ", backgroundUrl=" + this.backgroundUrl + ", query=" + this.query + ", errorMsg=" + this.errorMsg;
        Intrinsics.checkNotNullExpressionValue(str, "toString(...)");
        return str;
    }

    public final void setBackgroundUrl(String str) {
        this.backgroundUrl = str;
    }

    public final void setCoverGenCost(Float f) {
        this.coverGenCost = f;
    }

    public final void setCoverUrl(String str) {
        this.coverUrl = str;
    }

    public final void setEffectId(String str) {
        this.effectId = str;
    }

    public final void setErrorMsg(String str) {
        this.errorMsg = str;
    }

    public final void setQuery(String str) {
        this.query = str;
    }

    public final void setTemplateId(String str) {
        this.templateId = str;
    }

    public AiPublishCoverInfo(String str, Float f, String str2, String str3, String str4, String str5, String str6) {
        this.coverUrl = str;
        this.coverGenCost = f;
        this.templateId = str2;
        this.effectId = str3;
        this.backgroundUrl = str4;
        this.query = str5;
        this.errorMsg = str6;
    }
}
