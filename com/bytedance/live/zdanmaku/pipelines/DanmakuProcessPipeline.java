package com.bytedance.live.zdanmaku.pipelines;

import X.AbstractC1601670rfm;
import X.AbstractC1602080rgR;
import X.C1600820reP;
import X.C1602230rgg;
import com.bytedance.live.artist.render.RenderRequest;
import com.bytedance.live.zdanmaku.DanmakuController;
import com.bytedance.live.zdanmaku.data.Danmaku;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.internal.ALambdaS916S0100000_32;

/* loaded from: classes27.dex */
public final class DanmakuProcessPipeline extends AbstractC1602080rgR {
    public final DanmakuController<?> LIZIZ;
    public final Map<Class<?>, AbstractC1601670rfm<?>> LIZJ;
    public final C1600820reP LIZLLL;

    @Override // X.AbstractC1602080rgR
    public final void LIZ() {
        this.LIZIZ.LJIIIIZZ = new ALambdaS916S0100000_32(this, 992);
    }

    @Override // X.AbstractC1602080rgR
    public final void LIZIZ(RenderRequest renderRequest, float f) {
        this.LIZIZ.LIZIZ();
        final DanmakuController<?> danmakuController = this.LIZIZ;
        if (danmakuController.LIZ()) {
            danmakuController.LIZIZ.post(new Runnable() { // from class: X.0rgM
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    InterfaceC1602090rgS interfaceC1602090rgS = danmakuController.LIZ;
                    if (interfaceC1602090rgS != null) {
                        interfaceC1602090rgS.stop();
                    }
                }
            });
        } else {
            danmakuController.LJ(danmakuController.LIZLLL, f, danmakuController.LJFF);
        }
        Iterator it = this.LIZIZ.LIZLLL.iterator();
        while (true) {
            C1602230rgg c1602230rgg = (C1602230rgg) it;
            if (c1602230rgg.hasNext()) {
                renderRequest.LIZ.add(((Danmaku) c1602230rgg.next()).LIZIZ());
            } else {
                return;
            }
        }
    }

    public DanmakuProcessPipeline(DanmakuController<?> danmakuController, Map<Class<?>, AbstractC1601670rfm<?>> map, C1600820reP c1600820reP) {
        this.LIZIZ = danmakuController;
        this.LIZJ = map;
        this.LIZLLL = c1600820reP;
    }
}
