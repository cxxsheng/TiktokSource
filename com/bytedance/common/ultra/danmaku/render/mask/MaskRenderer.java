package com.bytedance.common.ultra.danmaku.render.mask;

import android.graphics.Canvas;
import android.graphics.Path;
import com.GlobalProxyLancet;
import com.bytedance.common.ultra.danmaku.features.IDanmakuMask;
import com.bytedance.common.ultra.danmaku.render.mask.MaskRenderer;
import com.bytedance.common.ultra.danmaku.view.DanmakuGlobalConfig;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class MaskRenderer implements IDanmakuMask, IMaskRenderer {
    public static final int $stable = 8;
    public volatile Path currentPath;
    public final Lazy debugColorExist$delegate;
    public final Lazy debugColorNone$delegate;
    public final Function0<Unit> requestNextRenderer;
    public int saveCount;

    @Override // com.bytedance.common.ultra.danmaku.render.mask.IMaskRenderer
    public void afterRender(Object canvas, boolean z) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
    }

    public static final int debugColorExist_delegate$lambda$2() {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#4455ff00");
    }

    public static final int debugColorNone_delegate$lambda$1() {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#44ff5500");
    }

    public MaskRenderer() {
        this(new Function0() { // from class: X.0XCp
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Unit.INSTANCE;
            }
        });
    }

    private final int getDebugColorExist() {
        return ((Number) this.debugColorExist$delegate.getValue()).intValue();
    }

    private final int getDebugColorNone() {
        return ((Number) this.debugColorNone$delegate.getValue()).intValue();
    }

    public MaskRenderer(Function0<Unit> requestNextRenderer) {
        Intrinsics.checkNotNullParameter(requestNextRenderer, "requestNextRenderer");
        this.requestNextRenderer = requestNextRenderer;
        this.debugColorNone$delegate = LazyKt__LazyJVMKt.lazy(new Function0() { // from class: X.0XCj
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Integer.valueOf(MaskRenderer.debugColorNone_delegate$lambda$1());
            }
        });
        this.debugColorExist$delegate = LazyKt__LazyJVMKt.lazy(new Function0() { // from class: X.0XCk
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Integer.valueOf(MaskRenderer.debugColorExist_delegate$lambda$2());
            }
        });
    }

    @Override // com.bytedance.common.ultra.danmaku.features.IDanmakuMask
    public void updateMaskPath(Path path, boolean z) {
        this.currentPath = path;
        if (z) {
            this.requestNextRenderer.invoke();
        }
    }

    @Override // com.bytedance.common.ultra.danmaku.render.mask.IMaskRenderer
    public void beforeRender(Object canvas, boolean z) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        if (!(canvas instanceof Canvas)) {
            return;
        }
        if (z) {
            this.saveCount = ((Canvas) canvas).save();
        }
        Path path = this.currentPath;
        if (path == null) {
            return;
        }
        ((Canvas) canvas).clipPath(path);
    }

    @Override // com.bytedance.common.ultra.danmaku.render.mask.IMaskRenderer
    public void beforeFrozenRender(Object canvas, boolean z) {
        int debugColorNone;
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        if (!(canvas instanceof Canvas)) {
            return;
        }
        if (DanmakuGlobalConfig.Companion.getInstance().getMaskDebugOpen()) {
            Canvas canvas2 = (Canvas) canvas;
            if (this.currentPath != null) {
                debugColorNone = getDebugColorExist();
            } else {
                debugColorNone = getDebugColorNone();
            }
            canvas2.drawColor(debugColorNone);
        }
        if (z) {
            ((Canvas) canvas).restoreToCount(this.saveCount);
        }
    }
}
