package com.ss.android.ugc.aweme.sticker.image;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class ResourceInfo implements Serializable {
    public boolean resCache;

    @SerializedName("resource_map")
    public Map<String, String> resouceMap;

    @SerializedName("resource_path")
    public String resourcePath;

    @SerializedName("template_model_str")
    public String templateModel;
    public boolean zipCache;

    public final ResourceInfo copy(String str, String str2, Map<String, String> map, boolean z, boolean z2) {
        return new ResourceInfo(str, str2, map, z, z2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ResourceInfo)) {
            return false;
        }
        ResourceInfo resourceInfo = (ResourceInfo) obj;
        return Intrinsics.areEqual(this.templateModel, resourceInfo.templateModel) && Intrinsics.areEqual(this.resourcePath, resourceInfo.resourcePath) && Intrinsics.areEqual(this.resouceMap, resourceInfo.resouceMap) && this.zipCache == resourceInfo.zipCache && this.resCache == resourceInfo.resCache;
    }

    public int hashCode() {
        String str = this.templateModel;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.resourcePath;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Map<String, String> map = this.resouceMap;
        return ((((iHashCode2 + (map != null ? map.hashCode() : 0)) * 31) + (this.zipCache ? 1231 : 1237)) * 31) + (this.resCache ? 1231 : 1237);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ResourceInfo(templateModel=");
        sb.append(this.templateModel);
        sb.append(", resourcePath=");
        sb.append(this.resourcePath);
        sb.append(", resouceMap=");
        sb.append(this.resouceMap);
        sb.append(", zipCache=");
        sb.append(this.zipCache);
        sb.append(", resCache=");
        sb.append(this.resCache);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final boolean getResCache() {
        return this.resCache;
    }

    public final Map<String, String> getResouceMap() {
        return this.resouceMap;
    }

    public final String getResourcePath() {
        return this.resourcePath;
    }

    public final String getTemplateModel() {
        return this.templateModel;
    }

    public final boolean getZipCache() {
        return this.zipCache;
    }

    public ResourceInfo() {
        this(null, null, null, false, false);
    }

    public final void setResCache(boolean z) {
        this.resCache = z;
    }

    public final void setResouceMap(Map<String, String> map) {
        this.resouceMap = map;
    }

    public final void setResourcePath(String str) {
        this.resourcePath = str;
    }

    public final void setTemplateModel(String str) {
        this.templateModel = str;
    }

    public final void setZipCache(boolean z) {
        this.zipCache = z;
    }

    public ResourceInfo(String str, String str2, Map<String, String> map, boolean z, boolean z2) {
        this.templateModel = str;
        this.resourcePath = str2;
        this.resouceMap = map;
        this.zipCache = z;
        this.resCache = z2;
    }
}
