package com.bytedance.ies.bullet.preloadv2.cache;

import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public final class TemplatePreloadItem extends ByteArrayPreloadItem {
    public final PreloadResourceType LJJIFFI;
    public final int LJJII;

    @Override // com.bytedance.ies.bullet.preloadv2.cache.ByteArrayPreloadItem, com.bytedance.ies.bullet.preloadv2.cache.PreloadItem
    public final PreloadResourceType LIZJ() {
        return this.LJJIFFI;
    }

    @Override // com.bytedance.ies.bullet.preloadv2.cache.ByteArrayPreloadItem, com.bytedance.ies.bullet.preloadv2.cache.PreloadItem
    public final int LJ() {
        return this.LJJII;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TemplatePreloadItem(JSONObject jsonObject) {
        super(jsonObject);
        Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
        this.LJJIFFI = PreloadResourceType.Template;
        this.LJJII = 1;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public TemplatePreloadItem(String resUrl) {
        Intrinsics.checkNotNullParameter(resUrl, "resUrl");
        PreloadResourceType preloadResourceType = PreloadResourceType.Template;
        super(resUrl, preloadResourceType);
        this.LJJIFFI = preloadResourceType;
        this.LJJII = 1;
    }
}
