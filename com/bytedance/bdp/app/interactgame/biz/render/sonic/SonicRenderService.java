package com.bytedance.bdp.app.interactgame.biz.render.sonic;

import android.graphics.Bitmap;
import com.bytedance.bdp.app.interactgame.core.InteractGameContext;
import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.appbase.context.service.ContextService;
import com.bytedance.sonic.canvas.SonicView;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public abstract class SonicRenderService extends ContextService<InteractGameContext> {
    public abstract void bootstrap(long j);

    public abstract void closePerformanceMonitor();

    public abstract SonicView createSonicView(boolean z);

    public abstract Chain<Throwable> destroySonicApp();

    public abstract void dispatchSonicPause();

    public abstract void dispatchSonicResume();

    public abstract String getPerformanceMonitorData();

    public abstract Chain<String> getSonicPerfData(long j);

    public abstract Chain<Bitmap> getSonicViewSnapShot(String str, int i, int i2);

    public abstract void openPerformanceMonitor();

    public abstract Chain<Throwable> registerSonicView(SonicView sonicView);

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SonicRenderService(InteractGameContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
