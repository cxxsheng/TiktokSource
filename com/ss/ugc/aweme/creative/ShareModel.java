package com.ss.ugc.aweme.creative;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes11.dex */
public class ShareModel implements Serializable {

    @SerializedName("is_exclusive_open")
    public boolean isExclusiveOpen;

    @SerializedName("is_original_open")
    public boolean isOriginalOpen;

    @SerializedName("is_sync_open")
    public boolean isSyncOpen;

    @SerializedName("open_platform_content")
    public String openPlatformContent;

    @SerializedName("open_platform_extra")
    public String openPlatformExtra;

    @SerializedName("open_platform_key")
    public String openPlatformKey;

    @SerializedName("open_platform_share_id")
    public String openPlatformShareId;

    @SerializedName("source_info")
    public String sourceInfo;

    @SerializedName("sync_plat_forms")
    public String syncPlatForms;

    public final String getOpenPlatformContent() {
        return this.openPlatformContent;
    }

    public final String getOpenPlatformExtra() {
        return this.openPlatformExtra;
    }

    public final String getOpenPlatformKey() {
        return this.openPlatformKey;
    }

    public final String getOpenPlatformShareId() {
        return this.openPlatformShareId;
    }

    public final String getSourceInfo() {
        return this.sourceInfo;
    }

    public final String getSyncPlatForms() {
        return this.syncPlatForms;
    }

    public final boolean isExclusiveOpen() {
        return this.isExclusiveOpen;
    }

    public final boolean isOriginalOpen() {
        return this.isOriginalOpen;
    }

    public final boolean isSyncOpen() {
        return this.isSyncOpen;
    }

    public ShareModel() {
        this(null, null, null, null, null, null, false, false, false);
    }

    public final void setExclusiveOpen(boolean z) {
        this.isExclusiveOpen = z;
    }

    public final void setOpenPlatformContent(String str) {
        this.openPlatformContent = str;
    }

    public final void setOpenPlatformExtra(String str) {
        this.openPlatformExtra = str;
    }

    public final void setOpenPlatformKey(String str) {
        this.openPlatformKey = str;
    }

    public final void setOpenPlatformShareId(String str) {
        this.openPlatformShareId = str;
    }

    public final void setOriginalOpen(boolean z) {
        this.isOriginalOpen = z;
    }

    public final void setSourceInfo(String str) {
        this.sourceInfo = str;
    }

    public final void setSyncOpen(boolean z) {
        this.isSyncOpen = z;
    }

    public final void setSyncPlatForms(String str) {
        this.syncPlatForms = str;
    }

    public ShareModel(String str, String str2, String str3, String str4, String str5, String str6, boolean z, boolean z2, boolean z3) {
        this.openPlatformKey = str;
        this.syncPlatForms = str2;
        this.openPlatformShareId = str3;
        this.sourceInfo = str4;
        this.openPlatformExtra = str5;
        this.openPlatformContent = str6;
        this.isSyncOpen = z;
        this.isOriginalOpen = z2;
        this.isExclusiveOpen = z3;
    }
}
