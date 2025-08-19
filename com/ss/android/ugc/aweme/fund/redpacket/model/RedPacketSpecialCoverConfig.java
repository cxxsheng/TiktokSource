package com.ss.android.ugc.aweme.fund.redpacket.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class RedPacketSpecialCoverConfig implements Serializable {

    @SerializedName("animation_delay")
    public final long animationDelay;

    @SerializedName("btn")
    public final ButtonInfo buttonInfo;

    @SerializedName(MiPushMessage.KEY_CONTENT)
    public final ContentInfo contentInfo;

    @SerializedName("height")
    public final int height;

    @SerializedName("resource_id")
    public final String resourceId;

    @SerializedName("resource_type")
    public final String resourceType;

    @SerializedName("resource_url")
    public final String resourceUrl;

    @SerializedName("user_info")
    public final CommonInfo userInfo;

    @SerializedName("width")
    public final int width;

    public final RedPacketSpecialCoverConfig copy(String str, String str2, String str3, int i, int i2, long j, CommonInfo commonInfo, ContentInfo contentInfo, ButtonInfo buttonInfo) {
        return new RedPacketSpecialCoverConfig(str, str2, str3, i, i2, j, commonInfo, contentInfo, buttonInfo);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RedPacketSpecialCoverConfig)) {
            return false;
        }
        RedPacketSpecialCoverConfig redPacketSpecialCoverConfig = (RedPacketSpecialCoverConfig) obj;
        return Intrinsics.areEqual(this.resourceId, redPacketSpecialCoverConfig.resourceId) && Intrinsics.areEqual(this.resourceUrl, redPacketSpecialCoverConfig.resourceUrl) && Intrinsics.areEqual(this.resourceType, redPacketSpecialCoverConfig.resourceType) && this.width == redPacketSpecialCoverConfig.width && this.height == redPacketSpecialCoverConfig.height && this.animationDelay == redPacketSpecialCoverConfig.animationDelay && Intrinsics.areEqual(this.userInfo, redPacketSpecialCoverConfig.userInfo) && Intrinsics.areEqual(this.contentInfo, redPacketSpecialCoverConfig.contentInfo) && Intrinsics.areEqual(this.buttonInfo, redPacketSpecialCoverConfig.buttonInfo);
    }

    public int hashCode() {
        String str = this.resourceId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.resourceUrl;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.resourceType;
        int iHashCode3 = (((((iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31) + this.width) * 31) + this.height) * 31;
        long j = this.animationDelay;
        int i = (iHashCode3 + ((int) (j ^ (j >>> 32)))) * 31;
        CommonInfo commonInfo = this.userInfo;
        int iHashCode4 = (i + (commonInfo == null ? 0 : commonInfo.hashCode())) * 31;
        ContentInfo contentInfo = this.contentInfo;
        int iHashCode5 = (iHashCode4 + (contentInfo == null ? 0 : contentInfo.hashCode())) * 31;
        ButtonInfo buttonInfo = this.buttonInfo;
        return iHashCode5 + (buttonInfo != null ? buttonInfo.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RedPacketSpecialCoverConfig(resourceId=");
        sb.append(this.resourceId);
        sb.append(", resourceUrl=");
        sb.append(this.resourceUrl);
        sb.append(", resourceType=");
        sb.append(this.resourceType);
        sb.append(", width=");
        sb.append(this.width);
        sb.append(", height=");
        sb.append(this.height);
        sb.append(", animationDelay=");
        sb.append(this.animationDelay);
        sb.append(", userInfo=");
        sb.append(this.userInfo);
        sb.append(", contentInfo=");
        sb.append(this.contentInfo);
        sb.append(", buttonInfo=");
        sb.append(this.buttonInfo);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final long getAnimationDelay() {
        return this.animationDelay;
    }

    public final ButtonInfo getButtonInfo() {
        return this.buttonInfo;
    }

    public final ContentInfo getContentInfo() {
        return this.contentInfo;
    }

    public final int getHeight() {
        return this.height;
    }

    public final String getResourceId() {
        return this.resourceId;
    }

    public final String getResourceType() {
        return this.resourceType;
    }

    public final String getResourceUrl() {
        return this.resourceUrl;
    }

    public final CommonInfo getUserInfo() {
        return this.userInfo;
    }

    public final int getWidth() {
        return this.width;
    }

    public RedPacketSpecialCoverConfig() {
        this(null, null, null, -1, -1, 100L, null, null, null);
    }

    public RedPacketSpecialCoverConfig(String str, String str2, String str3, int i, int i2, long j, CommonInfo commonInfo, ContentInfo contentInfo, ButtonInfo buttonInfo) {
        this.resourceId = str;
        this.resourceUrl = str2;
        this.resourceType = str3;
        this.width = i;
        this.height = i2;
        this.animationDelay = j;
        this.userInfo = commonInfo;
        this.contentInfo = contentInfo;
        this.buttonInfo = buttonInfo;
    }
}
