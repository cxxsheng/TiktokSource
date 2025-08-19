package com.lynx.tasm.behavior.shadow.text;

import android.util.LruCache;
import com.lynx.tasm.behavior.LynxContext;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;

/* loaded from: classes46.dex */
public class TextRendererCache {
    public LruCache<TextRendererKey, TextRenderer> mCache;

    public static class Holder {
        public static TextRendererCache cache = new TextRendererCache();
    }

    public static TextRendererCache cache() {
        return Holder.cache;
    }

    public void clearCache() {
        this.mCache.evictAll();
    }

    public void onLowMemory() {
        this.mCache.evictAll();
    }

    public TextRendererCache() {
        this.mCache = new LruCache<>(LivePhotoEditExperiments.DEFAULT);
    }

    public TextRenderer getRenderer(LynxContext lynxContext, TextRendererKey textRendererKey) {
        if (!lynxContext.isTextLayoutCacheEnabled()) {
            return new TextRenderer(lynxContext, textRendererKey);
        }
        TextRenderer textRenderer = this.mCache.get(textRendererKey);
        if (textRenderer != null) {
            return textRenderer;
        }
        TextRenderer textRenderer2 = new TextRenderer(lynxContext, textRendererKey);
        if (textRenderer2.isEnableCache()) {
            this.mCache.put(textRendererKey, textRenderer2);
        }
        return textRenderer2;
    }
}
