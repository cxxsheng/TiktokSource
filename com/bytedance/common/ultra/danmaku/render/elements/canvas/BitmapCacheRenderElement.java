package com.bytedance.common.ultra.danmaku.render.elements.canvas;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import com.bytedance.common.ultra.danmaku.cache.BitmapProvider;
import com.bytedance.common.ultra.danmaku.render.elements.CacheableElement;
import com.bytedance.common.ultra.danmaku.render.elements.cache.ICacheKey;
import com.bytedance.common.ultra.danmaku.util.DanmakuLogInstanceHolder;
import com.bytedance.common.ultra.danmaku.util.EnsureKt;
import com.bytedance.common.ultra.danmaku.util.IDanmakuALog;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class BitmapCacheRenderElement implements ICanvasRenderElement, CacheableElement {
    public static final int $stable = 8;
    public volatile Bitmap mBitmap;
    public volatile ICacheKey mCacheKey;
    public final Rect margins;
    public final ICacheableRenderPart<Canvas> part;
    public final BitmapProvider provider;

    @Override // com.bytedance.common.ultra.danmaku.render.elements.IRenderElement
    public Rect getMargins() {
        return this.margins;
    }

    @Override // com.bytedance.common.ultra.danmaku.render.elements.IRenderElement
    public int getBoundsHeight() {
        return this.part.getBoundsHeight();
    }

    @Override // com.bytedance.common.ultra.danmaku.render.elements.IRenderElement
    public int getBoundsWidth() {
        return this.part.getBoundsWidth();
    }

    private final void recycleBitmap() {
        Bitmap bitmap;
        ICacheKey iCacheKey = this.mCacheKey;
        if (iCacheKey == null || (bitmap = this.mBitmap) == null) {
            return;
        }
        this.mCacheKey = null;
        this.mBitmap = null;
        this.provider.recycle(iCacheKey, bitmap);
    }

    @Override // com.bytedance.common.ultra.danmaku.render.elements.CacheableElement
    public void releaseCache() {
        IDanmakuALog errorALog;
        DanmakuLogInstanceHolder danmakuLogInstanceHolder = DanmakuLogInstanceHolder.INSTANCE;
        if (danmakuLogInstanceHolder.getLevel() <= 6 && (errorALog = danmakuLogInstanceHolder.getErrorALog()) != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("releaseCache bitmap=");
            sb.append(this.mBitmap);
            sb.append(", key=");
            sb.append(this.mCacheKey);
            IDanmakuALog.DefaultImpls.log$default(errorALog, "BitmapCacheRenderElement", StringBuilderCache.release(sb), null, 4, null);
        }
        recycleBitmap();
    }

    @Override // com.bytedance.common.ultra.danmaku.render.elements.CacheableElement
    public void buildCache() {
        Pair pair;
        recycleBitmap();
        ICacheKey cacheKey = this.part.getCacheKey();
        this.mCacheKey = cacheKey;
        int boundsWidth = this.part.getBoundsWidth();
        int boundsHeight = this.part.getBoundsHeight();
        if (boundsWidth <= 0 || boundsHeight <= 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("invalid bitmap. width=");
            sb.append(boundsWidth);
            sb.append(", height=");
            sb.append(boundsHeight);
            sb.append(", debugInfo=");
            sb.append(this.part.getDebugInfo());
            EnsureKt.ensureNotReachHere(new IllegalArgumentException(StringBuilderCache.release(sb)));
            boundsWidth = Math.max(boundsWidth, 1);
            boundsHeight = Math.max(boundsHeight, 1);
        }
        Bitmap bitmapObtainSame = this.provider.obtainSame(cacheKey);
        if (bitmapObtainSame != null && !bitmapObtainSame.isRecycled()) {
            this.mBitmap = bitmapObtainSame;
            return;
        }
        Bitmap bitmapObtainReuse = this.provider.obtainReuse(boundsWidth, boundsHeight, Bitmap.Config.ARGB_8888);
        if (bitmapObtainReuse != null && !bitmapObtainReuse.isRecycled()) {
            Canvas canvas = new Canvas(bitmapObtainReuse);
            canvas.drawColor(0, PorterDuff.Mode.CLEAR);
            pair = TuplesKt.to(canvas, bitmapObtainReuse);
        } else {
            Bitmap bitmapObtainNew = this.provider.obtainNew(boundsWidth, boundsHeight, Bitmap.Config.ARGB_8888);
            pair = TuplesKt.to(new Canvas(bitmapObtainNew), bitmapObtainNew);
        }
        Object first = pair.getFirst();
        Bitmap bitmap = (Bitmap) pair.getSecond();
        this.part.onDraw(first, 0.0f, 0.0f);
        this.mBitmap = bitmap;
        this.provider.saveSame(cacheKey, bitmap);
    }

    public BitmapCacheRenderElement(BitmapProvider provider, ICacheableRenderPart<Canvas> part) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        Intrinsics.checkNotNullParameter(part, "part");
        this.provider = provider;
        this.part = part;
        this.margins = new Rect();
    }

    @Override // com.bytedance.common.ultra.danmaku.render.elements.canvas.ICanvasRenderElement
    public void onDraw(Canvas canvas, float f, float f2, Paint alphaPaint) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        Intrinsics.checkNotNullParameter(alphaPaint, "alphaPaint");
        Bitmap bitmap = this.mBitmap;
        if (bitmap != null) {
            canvas.drawBitmap(bitmap, f, f2, alphaPaint);
        }
    }
}
