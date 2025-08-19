package com.bytedance.common.ultra.danmaku.render;

import X.C0XBO;
import android.graphics.Canvas;
import android.graphics.Paint;
import com.bytedance.common.ultra.danmaku.DanmakuContext;
import com.bytedance.common.ultra.danmaku.model.IDanmakuItem;
import com.bytedance.common.ultra.danmaku.render.IRenderBridge;
import com.bytedance.common.ultra.danmaku.render.mask.IMaskRenderer;
import com.bytedance.common.ultra.danmaku.theme.IDanmakuTheme;
import com.bytedance.skity.text.TextLine;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public interface IRenderBridge {
    <C> void renderDebugInfo(C c, String str);

    <C> void renderItems(C c, DanmakuContext danmakuContext, IMaskRenderer iMaskRenderer, List<? extends IDanmakuItem> list, IDanmakuItem iDanmakuItem, Function1<? super IDanmakuItem, Boolean> function1);

    public static class DefaultImpl implements IRenderBridge {
        public static final int $stable = 8;
        public final Lazy debugInfoPaint$delegate;
        public final Lazy debugInfoSkityPaint$delegate;

        public static final Paint debugInfoPaint_delegate$lambda$1() {
            Paint paint = new Paint();
            paint.setTextSize(32.0f);
            paint.setColor(-65536);
            return paint;
        }

        public static final com.bytedance.skity.graphics.Paint debugInfoSkityPaint_delegate$lambda$3() {
            com.bytedance.skity.graphics.Paint paint = new com.bytedance.skity.graphics.Paint();
            paint.setTextSize(32.0f);
            paint.setColor(-65536);
            return paint;
        }

        private final Paint getDebugInfoPaint() {
            return (Paint) this.debugInfoPaint$delegate.getValue();
        }

        private final com.bytedance.skity.graphics.Paint getDebugInfoSkityPaint() {
            return (com.bytedance.skity.graphics.Paint) this.debugInfoSkityPaint$delegate.getValue();
        }

        public DefaultImpl() {
            LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.PUBLICATION;
            this.debugInfoPaint$delegate = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, new Function0() { // from class: X.0XAr
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return IRenderBridge.DefaultImpl.debugInfoPaint_delegate$lambda$1();
                }
            });
            this.debugInfoSkityPaint$delegate = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, new Function0() { // from class: X.0XAs
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return IRenderBridge.DefaultImpl.debugInfoSkityPaint_delegate$lambda$3();
                }
            });
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.bytedance.common.ultra.danmaku.render.IRenderBridge
        public <C> void renderDebugInfo(C c, String info) {
            Intrinsics.checkNotNullParameter(info, "info");
            if (c instanceof Canvas) {
                ((Canvas) c).drawText(info, 100.0f, 100.0f, getDebugInfoPaint());
                return;
            }
            if (!(c instanceof com.bytedance.skity.graphics.Canvas)) {
                return;
            }
            C0XBO c0xbo = TextLine.Companion;
            com.bytedance.skity.graphics.Paint debugInfoSkityPaint = getDebugInfoSkityPaint();
            c0xbo.getClass();
            TextLine textLineLIZ = C0XBO.LIZ(info, debugInfoSkityPaint, null);
            if (textLineLIZ == null) {
                return;
            }
            textLineLIZ.draw((com.bytedance.skity.graphics.Canvas) c, 100.0f, 100.0f, getDebugInfoSkityPaint(), false);
        }

        private final <C> void renderDanmakuItem(C c, IDanmakuItem iDanmakuItem, DanmakuContext danmakuContext, IDanmakuTheme.Mode mode, Function1<? super IDanmakuItem, Boolean> function1) {
            if (function1.invoke(iDanmakuItem).booleanValue() && iDanmakuItem != null) {
                iDanmakuItem.onDraw(c, danmakuContext, mode);
            }
        }

        public <C> void renderFrozenDanmakus(IDanmakuItem iDanmakuItem, C canvas, DanmakuContext context, IMaskRenderer maskRenderer, Function1<? super IDanmakuItem, Boolean> filter) {
            Intrinsics.checkNotNullParameter(canvas, "canvas");
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(maskRenderer, "maskRenderer");
            Intrinsics.checkNotNullParameter(filter, "filter");
            if (iDanmakuItem != null) {
                renderDanmakuItem(canvas, iDanmakuItem, context, IDanmakuTheme.Mode.Light, filter);
            }
        }

        @Override // com.bytedance.common.ultra.danmaku.render.IRenderBridge
        public <C> void renderItems(C canvas, DanmakuContext context, IMaskRenderer maskRenderer, List<? extends IDanmakuItem> renderDanmakus, IDanmakuItem iDanmakuItem, Function1<? super IDanmakuItem, Boolean> filter) {
            Intrinsics.checkNotNullParameter(canvas, "canvas");
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(maskRenderer, "maskRenderer");
            Intrinsics.checkNotNullParameter(renderDanmakus, "renderDanmakus");
            Intrinsics.checkNotNullParameter(filter, "filter");
            renderNormalDanmakus(iDanmakuItem, renderDanmakus, canvas, context, maskRenderer, filter);
            renderFrozenDanmakus(iDanmakuItem, canvas, context, maskRenderer, filter);
        }

        public <C> void renderNormalDanmakus(IDanmakuItem iDanmakuItem, List<? extends IDanmakuItem> renderDanmakus, C canvas, DanmakuContext context, IMaskRenderer maskRenderer, Function1<? super IDanmakuItem, Boolean> filter) {
            IDanmakuTheme.Mode mode;
            Intrinsics.checkNotNullParameter(renderDanmakus, "renderDanmakus");
            Intrinsics.checkNotNullParameter(canvas, "canvas");
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(maskRenderer, "maskRenderer");
            Intrinsics.checkNotNullParameter(filter, "filter");
            if (iDanmakuItem != null && context.getConfig().getAlpha() > 128) {
                mode = IDanmakuTheme.Mode.Dark;
            } else {
                mode = IDanmakuTheme.Mode.Normal;
            }
            Iterator<T> it = renderDanmakus.iterator();
            while (it.hasNext()) {
                renderDanmakuItem(canvas, (IDanmakuItem) it.next(), context, mode, filter);
            }
        }
    }
}
