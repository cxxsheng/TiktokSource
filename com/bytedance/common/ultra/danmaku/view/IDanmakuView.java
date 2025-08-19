package com.bytedance.common.ultra.danmaku.view;

import android.graphics.Canvas;
import android.view.View;
import com.bytedance.common.ultra.danmaku.DanmakuContext;
import com.bytedance.common.ultra.danmaku.render.IRender;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import kotlinx.coroutines.flow.StateFlow;

/* loaded from: classes14.dex */
public interface IDanmakuView {

    public static final class DefaultImpls {
        public static KClass<?> canvasType(IDanmakuView iDanmakuView) {
            return Reflection.getOrCreateKotlinClass(Canvas.class);
        }

        public static void clearContents(IDanmakuView iDanmakuView) {
        }

        public static void prepareRenderCanvas(IDanmakuView iDanmakuView) {
        }

        public static boolean renderOnUIThread(IDanmakuView iDanmakuView) {
            return true;
        }

        public static void setDanmakuContext(IDanmakuView iDanmakuView, DanmakuContext context) {
            Intrinsics.checkNotNullParameter(context, "context");
        }
    }

    KClass<?> canvasType();

    void clearContents();

    View getView();

    StateFlow<Boolean> getViewVisibleState();

    void prepareRenderCanvas();

    boolean renderOnUIThread();

    void requestNextFrame(int i);

    void setDanmakuContext(DanmakuContext danmakuContext);

    void setRender(IRender iRender);
}
