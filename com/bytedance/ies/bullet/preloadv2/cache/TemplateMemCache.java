package com.bytedance.ies.bullet.preloadv2.cache;

import X.C1530380pon;
import com.bytedance.ies.bullet.preloadv2.PreloadV2;

/* loaded from: classes26.dex */
public final class TemplateMemCache extends PreloadCache {
    public static final TemplateMemCache INSTANCE = new TemplateMemCache();

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TemplateMemCache() {
        super(PreloadV2.LIZJ);
        PreloadV2.LIZ.getClass();
    }

    @Override // com.bytedance.ies.bullet.preloadv2.cache.PreloadCache
    public final C1530380pon LIZIZ(int i) {
        if (i <= 0) {
            i = 10;
        }
        return new C1530380pon("模版缓存池", i);
    }
}
