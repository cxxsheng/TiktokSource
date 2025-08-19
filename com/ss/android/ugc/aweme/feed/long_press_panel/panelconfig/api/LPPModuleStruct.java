package com.ss.android.ugc.aweme.feed.long_press_panel.panelconfig.api;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class LPPModuleStruct {

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public String extra;

    @SerializedName("module_desc")
    public String moduleDesc;

    @SerializedName("module_id")
    public String moduleId;

    @SerializedName("module_items")
    public List<LPPModuleItemStruct> moduleItems;

    @SerializedName("module_title")
    public String moduleTitle;

    @SerializedName("module_type")
    public String moduleType;

    public final LPPModuleStruct copy(String str, String str2, String str3, String str4, List<LPPModuleItemStruct> list, String str5) {
        return new LPPModuleStruct(str, str2, str3, str4, list, str5);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LPPModuleStruct)) {
            return false;
        }
        LPPModuleStruct lPPModuleStruct = (LPPModuleStruct) obj;
        return Intrinsics.areEqual(this.moduleId, lPPModuleStruct.moduleId) && Intrinsics.areEqual(this.moduleType, lPPModuleStruct.moduleType) && Intrinsics.areEqual(this.moduleTitle, lPPModuleStruct.moduleTitle) && Intrinsics.areEqual(this.moduleDesc, lPPModuleStruct.moduleDesc) && Intrinsics.areEqual(this.moduleItems, lPPModuleStruct.moduleItems) && Intrinsics.areEqual(this.extra, lPPModuleStruct.extra);
    }

    public int hashCode() {
        String str = this.moduleId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.moduleType;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.moduleTitle;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.moduleDesc;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        List<LPPModuleItemStruct> list = this.moduleItems;
        int iHashCode5 = (iHashCode4 + (list == null ? 0 : list.hashCode())) * 31;
        String str5 = this.extra;
        return iHashCode5 + (str5 != null ? str5.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LPPModuleStruct(moduleId=");
        sb.append(this.moduleId);
        sb.append(", moduleType=");
        sb.append(this.moduleType);
        sb.append(", moduleTitle=");
        sb.append(this.moduleTitle);
        sb.append(", moduleDesc=");
        sb.append(this.moduleDesc);
        sb.append(", moduleItems=");
        sb.append(this.moduleItems);
        sb.append(", extra=");
        sb.append(this.extra);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getExtra() {
        return this.extra;
    }

    public final String getModuleDesc() {
        return this.moduleDesc;
    }

    public final String getModuleId() {
        return this.moduleId;
    }

    public final List<LPPModuleItemStruct> getModuleItems() {
        return this.moduleItems;
    }

    public final String getModuleTitle() {
        return this.moduleTitle;
    }

    public final String getModuleType() {
        return this.moduleType;
    }

    public LPPModuleStruct() {
        this(null, null, null, null, null, null);
    }

    public final void setExtra(String str) {
        this.extra = str;
    }

    public final void setModuleDesc(String str) {
        this.moduleDesc = str;
    }

    public final void setModuleId(String str) {
        this.moduleId = str;
    }

    public final void setModuleItems(List<LPPModuleItemStruct> list) {
        this.moduleItems = list;
    }

    public final void setModuleTitle(String str) {
        this.moduleTitle = str;
    }

    public final void setModuleType(String str) {
        this.moduleType = str;
    }

    public LPPModuleStruct(String str, String str2, String str3, String str4, List<LPPModuleItemStruct> list, String str5) {
        this.moduleId = str;
        this.moduleType = str2;
        this.moduleTitle = str3;
        this.moduleDesc = str4;
        this.moduleItems = list;
        this.extra = str5;
    }
}
