package com.bytedance.ies.bullet.preloadv2.cache;

import com.lynx.tasm.TemplateBundle;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS862S0100000_31;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public class ByteArrayPreloadItem extends PreloadItem {
    public final PreloadResourceType LJIJJLI;
    public byte[] LJIL;
    public TemplateBundle LJJ;
    public final Lazy LJJI;

    @Override // com.bytedance.ies.bullet.preloadv2.cache.PreloadItem
    public PreloadResourceType LIZJ() {
        return this.LJIJJLI;
    }

    @Override // com.bytedance.ies.bullet.preloadv2.cache.PreloadItem
    public final void LIZIZ() {
        this.LJIL = null;
        this.LJJ = null;
    }

    @Override // com.bytedance.ies.bullet.preloadv2.cache.PreloadItem
    public int LJ() {
        return ((Number) this.LJJI.getValue()).intValue();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ByteArrayPreloadItem(JSONObject jsonObject) {
        super(jsonObject);
        Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
        this.LJIJJLI = PreloadResourceType.Template;
        this.LJJI = LazyKt__LazyJVMKt.lazy(new ALambdaS862S0100000_31(this, 185));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ByteArrayPreloadItem(String resUrl, PreloadResourceType type) {
        super(resUrl, type);
        Intrinsics.checkNotNullParameter(resUrl, "resUrl");
        Intrinsics.checkNotNullParameter(type, "type");
        this.LJIJJLI = PreloadResourceType.Template;
        this.LJJI = LazyKt__LazyJVMKt.lazy(new ALambdaS862S0100000_31(this, 185));
    }
}
