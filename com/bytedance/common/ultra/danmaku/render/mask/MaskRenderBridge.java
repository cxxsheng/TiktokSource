package com.bytedance.common.ultra.danmaku.render.mask;

import com.bytedance.common.ultra.danmaku.DanmakuContext;
import com.bytedance.common.ultra.danmaku.model.IDanmakuItem;
import com.bytedance.common.ultra.danmaku.render.IRenderBridge;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class MaskRenderBridge extends IRenderBridge.DefaultImpl {
    public static final int $stable = 0;

    @Override // com.bytedance.common.ultra.danmaku.render.IRenderBridge.DefaultImpl
    public <C> void renderFrozenDanmakus(IDanmakuItem iDanmakuItem, C canvas, DanmakuContext context, IMaskRenderer maskRenderer, Function1<? super IDanmakuItem, Boolean> filter) {
        boolean z;
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(maskRenderer, "maskRenderer");
        Intrinsics.checkNotNullParameter(filter, "filter");
        boolean z2 = true;
        if (iDanmakuItem != null) {
            z = true;
        } else {
            z = false;
        }
        maskRenderer.beforeFrozenRender(canvas, z);
        super.renderFrozenDanmakus(iDanmakuItem, canvas, context, maskRenderer, filter);
        if (iDanmakuItem == null) {
            z2 = false;
        }
        maskRenderer.afterRender(canvas, z2);
    }

    @Override // com.bytedance.common.ultra.danmaku.render.IRenderBridge.DefaultImpl
    public <C> void renderNormalDanmakus(IDanmakuItem iDanmakuItem, List<? extends IDanmakuItem> renderDanmakus, C canvas, DanmakuContext context, IMaskRenderer maskRenderer, Function1<? super IDanmakuItem, Boolean> filter) {
        boolean z;
        Intrinsics.checkNotNullParameter(renderDanmakus, "renderDanmakus");
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(maskRenderer, "maskRenderer");
        Intrinsics.checkNotNullParameter(filter, "filter");
        if (iDanmakuItem != null) {
            z = true;
        } else {
            z = false;
        }
        maskRenderer.beforeRender(canvas, z);
        super.renderNormalDanmakus(iDanmakuItem, renderDanmakus, canvas, context, maskRenderer, filter);
    }
}
