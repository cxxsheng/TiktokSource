package com.bytedance.bdp.serviceapi.hostimpl.helo;

import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes4.dex */
public class BdpHeloFeedBackAppInfo {
    public String mpId;
    public String mpName;
    public int mpType;
    public String mpVersion;
    public SchemaInfo.VersionType mpVersionType;

    public String getMpId() {
        return this.mpId;
    }

    public String getMpName() {
        return this.mpName;
    }

    public int getMpType() {
        return this.mpType;
    }

    public String getMpVersion() {
        return this.mpVersion;
    }

    public SchemaInfo.VersionType getMpVersionType() {
        return this.mpVersionType;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FeedBackAppInfo{mpId='");
        sb.append(this.mpId);
        sb.append('\'');
        sb.append(", mpType=");
        sb.append(this.mpType);
        sb.append(", mpName='");
        sb.append(this.mpName);
        sb.append('\'');
        sb.append(", mpVersionType='");
        sb.append(this.mpVersionType);
        sb.append('\'');
        sb.append(", mpVersion='");
        sb.append(this.mpVersion);
        sb.append('\'');
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public void setMpId(String str) {
        this.mpId = str;
    }

    public void setMpName(String str) {
        this.mpName = str;
    }

    public void setMpType(int i) {
        this.mpType = i;
    }

    public void setMpVersion(String str) {
        this.mpVersion = str;
    }

    public void setMpVersionType(SchemaInfo.VersionType versionType) {
        this.mpVersionType = versionType;
    }

    public BdpHeloFeedBackAppInfo(String str, int i, String str2, String str3, SchemaInfo.VersionType versionType) {
        this.mpId = str;
        this.mpType = i;
        this.mpName = str2;
        this.mpVersion = str3;
        this.mpVersionType = versionType == null ? SchemaInfo.VersionType.current : versionType;
    }
}
