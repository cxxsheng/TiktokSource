package com.ss.android.excitingvideo.model;

import X.C12WS;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.annotations.SerializedName;
import com.ss.android.excitingvideo.utils.GsonUtil;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes35.dex */
public final class WeChatMiniAppInfo {
    public static final C12WS Companion = new Object() { // from class: X.12WS
    };

    @SerializedName("adv_id")
    public final String advId;

    @SerializedName("site_id")
    public final String siteId;

    @SerializedName("wc_app_type")
    public final Integer weChatAppType;

    @SerializedName("wc_miniapp_link")
    public final String weChatMiniAppLink;

    @SerializedName("wc_miniapp_sdk")
    public final String weChatMiniAppSdk;

    @SerializedName("wc_open_method")
    public final Integer weChatOpenMethod;

    public final WeChatMiniAppInfo copy(String str, String str2, String str3, String str4, Integer num, Integer num2) {
        return new WeChatMiniAppInfo(str, str2, str3, str4, num, num2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof WeChatMiniAppInfo)) {
            return false;
        }
        WeChatMiniAppInfo weChatMiniAppInfo = (WeChatMiniAppInfo) obj;
        return Intrinsics.areEqual(this.advId, weChatMiniAppInfo.advId) && Intrinsics.areEqual(this.siteId, weChatMiniAppInfo.siteId) && Intrinsics.areEqual(this.weChatMiniAppSdk, weChatMiniAppInfo.weChatMiniAppSdk) && Intrinsics.areEqual(this.weChatMiniAppLink, weChatMiniAppInfo.weChatMiniAppLink) && Intrinsics.areEqual(this.weChatOpenMethod, weChatMiniAppInfo.weChatOpenMethod) && Intrinsics.areEqual(this.weChatAppType, weChatMiniAppInfo.weChatAppType);
    }

    public int hashCode() {
        String str = this.advId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.siteId;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.weChatMiniAppSdk;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.weChatMiniAppLink;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Integer num = this.weChatOpenMethod;
        int iHashCode5 = (iHashCode4 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.weChatAppType;
        return iHashCode5 + (num2 != null ? num2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("WeChatMiniAppInfo(advId=");
        sb.append(this.advId);
        sb.append(", siteId=");
        sb.append(this.siteId);
        sb.append(", weChatMiniAppSdk=");
        sb.append(this.weChatMiniAppSdk);
        sb.append(", weChatMiniAppLink=");
        sb.append(this.weChatMiniAppLink);
        sb.append(", weChatOpenMethod=");
        sb.append(this.weChatOpenMethod);
        sb.append(", weChatAppType=");
        sb.append(this.weChatAppType);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getAdvId() {
        return this.advId;
    }

    public final String getSiteId() {
        return this.siteId;
    }

    public final Integer getWeChatAppType() {
        return this.weChatAppType;
    }

    public final String getWeChatMiniAppLink() {
        return this.weChatMiniAppLink;
    }

    public final String getWeChatMiniAppSdk() {
        return this.weChatMiniAppSdk;
    }

    public final Integer getWeChatOpenMethod() {
        return this.weChatOpenMethod;
    }

    public final String toJson() {
        return GsonProtectorUtils.toJson(GsonUtil.INSTANCE.getGson(), this);
    }

    @JvmStatic
    public static final WeChatMiniAppInfo fromJson(String str) {
        Companion.getClass();
        return (WeChatMiniAppInfo) GsonProtectorUtils.fromJson(GsonUtil.INSTANCE.getGson(), str, WeChatMiniAppInfo.class);
    }

    public WeChatMiniAppInfo(String str, String str2, String str3, String str4, Integer num, Integer num2) {
        this.advId = str;
        this.siteId = str2;
        this.weChatMiniAppSdk = str3;
        this.weChatMiniAppLink = str4;
        this.weChatOpenMethod = num;
        this.weChatAppType = num2;
    }
}
