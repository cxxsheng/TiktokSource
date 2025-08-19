package com.ss.android.ugc.aweme.sticker.image;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.effectmanager.common.model.UrlModel;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class ImageEffect extends Effect {
    public long applyEndTime;
    public long applyStartTime;
    public long clickStartTime;
    public long downLoadEndTime;
    public long downLoadStartTime;
    public ResourceInfo resourceInfo;

    @SerializedName("template_item")
    public final TemplateItem templateItem;
    public boolean zipCache;

    public final ImageEffect copy(TemplateItem templateItem, ResourceInfo resourceInfo, long j, long j2, long j3, long j4, long j5, boolean z) {
        return new ImageEffect(templateItem, resourceInfo, j, j2, j3, j4, j5, z);
    }

    @Override // com.ss.android.ugc.effectmanager.effect.model.Effect
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ImageEffect)) {
            return false;
        }
        ImageEffect imageEffect = (ImageEffect) obj;
        return Intrinsics.areEqual(this.templateItem, imageEffect.templateItem) && Intrinsics.areEqual(this.resourceInfo, imageEffect.resourceInfo) && this.clickStartTime == imageEffect.clickStartTime && this.downLoadStartTime == imageEffect.downLoadStartTime && this.downLoadEndTime == imageEffect.downLoadEndTime && this.applyStartTime == imageEffect.applyStartTime && this.applyEndTime == imageEffect.applyEndTime && this.zipCache == imageEffect.zipCache;
    }

    @Override // com.ss.android.ugc.effectmanager.effect.model.Effect
    public int hashCode() {
        TemplateItem templateItem = this.templateItem;
        int iHashCode = (templateItem == null ? 0 : templateItem.hashCode()) * 31;
        ResourceInfo resourceInfo = this.resourceInfo;
        int iHashCode2 = (iHashCode + (resourceInfo != null ? resourceInfo.hashCode() : 0)) * 31;
        long j = this.clickStartTime;
        int i = (iHashCode2 + ((int) (j ^ (j >>> 32)))) * 31;
        long j2 = this.downLoadStartTime;
        int i2 = (i + ((int) (j2 ^ (j2 >>> 32)))) * 31;
        long j3 = this.downLoadEndTime;
        int i3 = (i2 + ((int) (j3 ^ (j3 >>> 32)))) * 31;
        long j4 = this.applyStartTime;
        int i4 = (i3 + ((int) (j4 ^ (j4 >>> 32)))) * 31;
        long j5 = this.applyEndTime;
        return ((i4 + ((int) (j5 ^ (j5 >>> 32)))) * 31) + (this.zipCache ? 1231 : 1237);
    }

    @Override // com.ss.android.ugc.effectmanager.effect.model.Effect
    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ImageEffect(templateItem=");
        sb.append(this.templateItem);
        sb.append(", resourceInfo=");
        sb.append(this.resourceInfo);
        sb.append(", clickStartTime=");
        sb.append(this.clickStartTime);
        sb.append(", downLoadStartTime=");
        sb.append(this.downLoadStartTime);
        sb.append(", downLoadEndTime=");
        sb.append(this.downLoadEndTime);
        sb.append(", applyStartTime=");
        sb.append(this.applyStartTime);
        sb.append(", applyEndTime=");
        sb.append(this.applyEndTime);
        sb.append(", zipCache=");
        sb.append(this.zipCache);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final long getApplyEndTime() {
        return this.applyEndTime;
    }

    public final long getApplyStartTime() {
        return this.applyStartTime;
    }

    public final long getClickStartTime() {
        return this.clickStartTime;
    }

    public final long getDownLoadEndTime() {
        return this.downLoadEndTime;
    }

    public final long getDownLoadStartTime() {
        return this.downLoadStartTime;
    }

    public final ResourceInfo getResourceInfo() {
        return this.resourceInfo;
    }

    public final TemplateItem getTemplateItem() {
        return this.templateItem;
    }

    public final boolean getZipCache() {
        return this.zipCache;
    }

    public ImageEffect() {
        this(null, null, 0L, 0L, 0L, 0L, 0L, false);
    }

    public final void setApplyEndTime(long j) {
        this.applyEndTime = j;
    }

    public final void setApplyStartTime(long j) {
        this.applyStartTime = j;
    }

    public final void setClickStartTime(long j) {
        this.clickStartTime = j;
    }

    public final void setDownLoadEndTime(long j) {
        this.downLoadEndTime = j;
    }

    public final void setDownLoadStartTime(long j) {
        this.downLoadStartTime = j;
    }

    public final void setResourceInfo(ResourceInfo resourceInfo) {
        this.resourceInfo = resourceInfo;
    }

    public final void setZipCache(boolean z) {
        this.zipCache = z;
    }

    public ImageEffect(TemplateItem templateItem, ResourceInfo resourceInfo, long j, long j2, long j3, long j4, long j5, boolean z) {
        super("", new ArrayList(), null, "", "", "", new UrlModel(new ArrayList(), null, null, null), new UrlModel(new ArrayList(), null, null, null), new UrlModel(new ArrayList(), null, null, null), new UrlModel(new ArrayList(), null, null, null), 0, new ArrayList(), null, new ArrayList(), "", null, new ArrayList(), null, 0, 0, "", "", "", "", null, null, "", "", "", false, "", false, "", null, 0L, "", null, 0L, null, null, null, "", "", false, "", "", null, "0.0.10.15", null, null, null, null, null, null, null, null, -1, -1L, null, -1L, new UrlModel(new ArrayList(), null, null, null), null, 0L, null, null, 0L, 0, 0L, false, "", null);
        this.templateItem = templateItem;
        this.resourceInfo = resourceInfo;
        this.clickStartTime = j;
        this.downLoadStartTime = j2;
        this.downLoadEndTime = j3;
        this.applyStartTime = j4;
        this.applyEndTime = j5;
        this.zipCache = z;
    }
}
