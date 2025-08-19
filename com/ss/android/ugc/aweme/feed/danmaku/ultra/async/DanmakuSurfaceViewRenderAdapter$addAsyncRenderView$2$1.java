package com.ss.android.ugc.aweme.feed.danmaku.ultra.async;

import X.C0XB8;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Region;
import android.graphics.RegionIterator;
import com.ss.android.ugc.aweme.feed.danmaku.ab.DanmakuSurfaceViewLineOptAB;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public /* synthetic */ class DanmakuSurfaceViewRenderAdapter$addAsyncRenderView$2$1 extends FunctionReferenceImpl implements Function1<Canvas, Unit> {
    public DanmakuSurfaceViewRenderAdapter$addAsyncRenderView$2$1(Object obj) {
        super(1, obj, DanmakuSurfaceViewRenderAdapter.class, "drawBackgroundToNormalView", "drawBackgroundToNormalView(Landroid/graphics/Canvas;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Canvas canvas) {
        invoke2(canvas);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(Canvas p0) {
        float height;
        float width;
        float width2;
        Intrinsics.checkNotNullParameter(p0, "p0");
        DanmakuSurfaceViewRenderAdapter danmakuSurfaceViewRenderAdapter = (DanmakuSurfaceViewRenderAdapter) this.receiver;
        if (danmakuSurfaceViewRenderAdapter.r) {
            if (danmakuSurfaceViewRenderAdapter.p != null) {
                Region region = danmakuSurfaceViewRenderAdapter.p;
                if (region != null && danmakuSurfaceViewRenderAdapter.C) {
                    RegionIterator regionIterator = new RegionIterator(region);
                    while (true) {
                        Rect rect = new Rect();
                        if (regionIterator.next(rect)) {
                            p0.drawRect(rect, danmakuSurfaceViewRenderAdapter.LJI());
                        } else {
                            return;
                        }
                    }
                }
            } else {
                if (danmakuSurfaceViewRenderAdapter.C) {
                    p0.drawRect(danmakuSurfaceViewRenderAdapter.n, danmakuSurfaceViewRenderAdapter.LJI());
                }
                if (((Boolean) DanmakuSurfaceViewLineOptAB.LIZ.getValue()).booleanValue()) {
                    ((Paint) danmakuSurfaceViewRenderAdapter.y.getValue()).setColor(danmakuSurfaceViewRenderAdapter.LJI().getColor());
                    float height2 = 1.0f;
                    if (danmakuSurfaceViewRenderAdapter.s) {
                        C0XB8 c0xb8 = danmakuSurfaceViewRenderAdapter.d;
                        if (c0xb8 != null) {
                            width2 = c0xb8.getWidth();
                        } else {
                            width2 = 1.0f;
                        }
                        p0.drawLine(0.0f, 0.0f, width2, 0.0f, (Paint) danmakuSurfaceViewRenderAdapter.y.getValue());
                    }
                    if (danmakuSurfaceViewRenderAdapter.f9836t) {
                        C0XB8 c0xb82 = danmakuSurfaceViewRenderAdapter.d;
                        if (c0xb82 != null) {
                            height = c0xb82.getHeight();
                        } else {
                            height = 1.0f;
                        }
                        C0XB8 c0xb83 = danmakuSurfaceViewRenderAdapter.d;
                        if (c0xb83 != null) {
                            width = c0xb83.getWidth();
                        } else {
                            width = 1.0f;
                        }
                        C0XB8 c0xb84 = danmakuSurfaceViewRenderAdapter.d;
                        if (c0xb84 != null) {
                            height2 = c0xb84.getHeight();
                        }
                        p0.drawLine(0.0f, height, width, height2, (Paint) danmakuSurfaceViewRenderAdapter.y.getValue());
                    }
                }
            }
        }
    }
}
