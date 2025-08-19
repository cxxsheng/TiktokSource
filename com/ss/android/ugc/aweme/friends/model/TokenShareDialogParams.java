package com.ss.android.ugc.aweme.friends.model;

import com.bytedance.memoryx.StringBuilderCache;
import java.io.Serializable;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class TokenShareDialogParams implements Serializable {
    public static final Companion Companion = new Companion();
    public Map<String, String> activityInfoParam;
    public int channelType;
    public String enterFrom;
    public String enterMethod;
    public boolean forceNewStyle;
    public Boolean isFromRedPocket;
    public boolean isNeedMobShow;
    public boolean isTextToken;
    public boolean needGotoWeixin;
    public String schema;
    public int schemaType;
    public String socialShareId;
    public String targetChannelKey;
    public String tipText;
    public boolean wechatDowngrade;

    public static final class Companion {
    }

    public final TokenShareDialogParams copy(String enterFrom, String tipText, int i, boolean z, int i2, String str, String str2) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(tipText, "tipText");
        return new TokenShareDialogParams(enterFrom, tipText, i, z, i2, str, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TokenShareDialogParams)) {
            return false;
        }
        TokenShareDialogParams tokenShareDialogParams = (TokenShareDialogParams) obj;
        return Intrinsics.areEqual(this.enterFrom, tokenShareDialogParams.enterFrom) && Intrinsics.areEqual(this.tipText, tokenShareDialogParams.tipText) && this.channelType == tokenShareDialogParams.channelType && this.isTextToken == tokenShareDialogParams.isTextToken && this.schemaType == tokenShareDialogParams.schemaType && Intrinsics.areEqual(this.schema, tokenShareDialogParams.schema) && Intrinsics.areEqual(this.enterMethod, tokenShareDialogParams.enterMethod);
    }

    public int hashCode() {
        int iHashCode = ((((((((this.enterFrom.hashCode() * 31) + this.tipText.hashCode()) * 31) + this.channelType) * 31) + (this.isTextToken ? 1231 : 1237)) * 31) + this.schemaType) * 31;
        String str = this.schema;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.enterMethod;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TokenShareDialogParams(enterFrom=");
        sb.append(this.enterFrom);
        sb.append(", tipText=");
        sb.append(this.tipText);
        sb.append(", channelType=");
        sb.append(this.channelType);
        sb.append(", isTextToken=");
        sb.append(this.isTextToken);
        sb.append(", schemaType=");
        sb.append(this.schemaType);
        sb.append(", schema=");
        sb.append(this.schema);
        sb.append(", enterMethod=");
        sb.append(this.enterMethod);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Map<String, String> getActivityInfoParam() {
        return this.activityInfoParam;
    }

    public final int getChannelType() {
        return this.channelType;
    }

    public final String getEnterFrom() {
        return this.enterFrom;
    }

    public final String getEnterMethod() {
        return this.enterMethod;
    }

    public final boolean getForceNewStyle() {
        return this.forceNewStyle;
    }

    public final boolean getNeedGotoWeixin() {
        return this.needGotoWeixin;
    }

    public final String getSchema() {
        return this.schema;
    }

    public final int getSchemaType() {
        return this.schemaType;
    }

    public final String getSocialShareId() {
        return this.socialShareId;
    }

    public final String getTargetChannelKey() {
        return this.targetChannelKey;
    }

    public final String getTipText() {
        return this.tipText;
    }

    public final boolean getWechatDowngrade() {
        return this.wechatDowngrade;
    }

    public final Boolean isFromRedPocket() {
        return this.isFromRedPocket;
    }

    public final boolean isNeedMobShow() {
        return this.isNeedMobShow;
    }

    public final boolean isTextToken() {
        return this.isTextToken;
    }

    public final TokenShareDialogParams onlyQQCompact() {
        this.targetChannelKey = "qq";
        return this;
    }

    public final TokenShareDialogParams onlyWechatCompact() {
        this.targetChannelKey = "weixin";
        return this;
    }

    public TokenShareDialogParams() {
        this("", "", 0, false, -1, null, null);
    }

    public final boolean isMyProfileToken() {
        if (Intrinsics.areEqual(this.enterFrom, "coin_task")) {
            return false;
        }
        String str = this.schema;
        if (str != null && str.length() != 0) {
            return false;
        }
        return true;
    }

    public final void setChannelType(int i) {
        this.channelType = i;
    }

    public final void setEnterMethod(String str) {
        this.enterMethod = str;
    }

    public final void setForceNewStyle(boolean z) {
        this.forceNewStyle = z;
    }

    public final void setFromRedPocket(Boolean bool) {
        this.isFromRedPocket = bool;
    }

    public final void setNeedGotoWeixin(boolean z) {
        this.needGotoWeixin = z;
    }

    public final void setNeedMobShow(boolean z) {
        this.isNeedMobShow = z;
    }

    public final void setSchema(String str) {
        this.schema = str;
    }

    public final void setSchemaType(int i) {
        this.schemaType = i;
    }

    public final void setSocialShareId(String str) {
        this.socialShareId = str;
    }

    public final void setTextToken(boolean z) {
        this.isTextToken = z;
    }

    public final void setWechatDowngrade(boolean z) {
        this.wechatDowngrade = z;
    }

    public final void setActivityInfoParam(Map<String, String> map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        this.activityInfoParam = map;
    }

    public final void setEnterFrom(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.enterFrom = str;
    }

    public final void setTargetChannelKey(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.targetChannelKey = str;
    }

    public final void setTipText(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.tipText = str;
    }

    public TokenShareDialogParams(String enterFrom, String tipText, int i, boolean z, int i2, String str, String str2) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(tipText, "tipText");
        this.enterFrom = enterFrom;
        this.tipText = tipText;
        this.channelType = i;
        this.isTextToken = z;
        this.schemaType = i2;
        this.schema = str;
        this.enterMethod = str2;
        this.targetChannelKey = "";
        this.needGotoWeixin = true;
        this.activityInfoParam = MapsKt__MapsKt.emptyMap();
    }
}
