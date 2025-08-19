package com.ss.android.excitingvideo.model;

import X.C101U;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.annotations.SerializedName;
import com.ss.android.excitingvideo.utils.GsonUtil;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes33.dex */
public final class StyleInfo {
    public static final C101U Companion = new C101U();

    @SerializedName("ad_type")
    public final int adType;

    @SerializedName("data_type")
    public final int dataType;

    @SerializedName(alternate = {"component_id"}, value = "style_id")
    public final int styleId;

    @SerializedName("template_data")
    public final String templateData;

    @SerializedName("template_file_type")
    public final int templateFileType;

    @SerializedName("template_uri")
    public final String templateUri;

    @SerializedName("template_url")
    public final String templateUrl;

    @JvmStatic
    public static final StyleInfo fromJson(String str) {
        Companion.getClass();
        return C101U.LIZ(str);
    }

    public final StyleInfo copy(int i, int i2, int i3, String str, int i4, String str2, String str3) {
        return new StyleInfo(i, i2, i3, str, i4, str2, str3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof StyleInfo)) {
            return false;
        }
        StyleInfo styleInfo = (StyleInfo) obj;
        return this.adType == styleInfo.adType && this.dataType == styleInfo.dataType && this.styleId == styleInfo.styleId && Intrinsics.areEqual(this.templateData, styleInfo.templateData) && this.templateFileType == styleInfo.templateFileType && Intrinsics.areEqual(this.templateUri, styleInfo.templateUri) && Intrinsics.areEqual(this.templateUrl, styleInfo.templateUrl);
    }

    public int hashCode() {
        int i = ((((this.adType * 31) + this.dataType) * 31) + this.styleId) * 31;
        String str = this.templateData;
        int iHashCode = (((i + (str == null ? 0 : str.hashCode())) * 31) + this.templateFileType) * 31;
        String str2 = this.templateUri;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.templateUrl;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("StyleInfo(adType=");
        sb.append(this.adType);
        sb.append(", dataType=");
        sb.append(this.dataType);
        sb.append(", styleId=");
        sb.append(this.styleId);
        sb.append(", templateData=");
        sb.append(this.templateData);
        sb.append(", templateFileType=");
        sb.append(this.templateFileType);
        sb.append(", templateUri=");
        sb.append(this.templateUri);
        sb.append(", templateUrl=");
        sb.append(this.templateUrl);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int getAdType() {
        return this.adType;
    }

    public final int getDataType() {
        return this.dataType;
    }

    public final int getStyleId() {
        return this.styleId;
    }

    public final String getTemplateData() {
        return this.templateData;
    }

    public final int getTemplateFileType() {
        return this.templateFileType;
    }

    public final String getTemplateUri() {
        return this.templateUri;
    }

    public final String getTemplateUrl() {
        return this.templateUrl;
    }

    public StyleInfo() {
        this(0, 0, 0, null, 0, null, null);
    }

    public final String toJson() {
        return GsonProtectorUtils.toJson(GsonUtil.INSTANCE.getGson(), this);
    }

    @JvmStatic
    public static final StyleInfo fromJson(JSONObject jSONObject) {
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        Companion.getClass();
        if (jSONObject != null) {
            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        } else {
            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = null;
        }
        return C101U.LIZ(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
    }

    public StyleInfo(int i, int i2, int i3, String str, int i4, String str2, String str3) {
        this.adType = i;
        this.dataType = i2;
        this.styleId = i3;
        this.templateData = str;
        this.templateFileType = i4;
        this.templateUri = str2;
        this.templateUrl = str3;
    }
}
