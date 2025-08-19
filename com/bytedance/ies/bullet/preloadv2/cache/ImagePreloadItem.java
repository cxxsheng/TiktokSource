package com.bytedance.ies.bullet.preloadv2.cache;

import android.graphics.Bitmap;
import com.facebook.common.references.CloseableReference;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS862S0100000_31;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public final class ImagePreloadItem extends PreloadItem {
    public final PreloadResourceType LJIJJLI;
    public CloseableReference<Bitmap> LJIL;
    public final Lazy LJJ;

    @Override // com.bytedance.ies.bullet.preloadv2.cache.PreloadItem
    public final PreloadResourceType LIZJ() {
        return this.LJIJJLI;
    }

    @Override // com.bytedance.ies.bullet.preloadv2.cache.PreloadItem
    public final void LIZIZ() {
        CloseableReference<Bitmap> closeableReference = this.LJIL;
        if (closeableReference != null) {
            closeableReference.close();
        }
        this.LJIL = null;
    }

    @Override // com.bytedance.ies.bullet.preloadv2.cache.PreloadItem
    public final int LJ() {
        return ((Number) this.LJJ.getValue()).intValue();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ImagePreloadItem(JSONObject jsonObject) {
        super(jsonObject);
        Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
        this.LJIJJLI = PreloadResourceType.Image;
        this.LJJ = LazyKt__LazyJVMKt.lazy(new ALambdaS862S0100000_31(this, 186));
    }
}
