package com.minigame.merge.miniapp.livecast.core.reader;

import X.C0JA8;
import android.graphics.Rect;
import android.view.Surface;
import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import kotlin.jvm.internal.ALambdaS38S0102000_11;
import kotlin.jvm.internal.ALambdaS948S0100000_11;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class GameEngineFrameReader implements C0JA8 {
    public final BdpAppContext LIZ;
    public Surface LIZIZ;

    @Override // X.C0JA8
    public final Chain<Throwable> stop() {
        return Chain.Companion.simple(null);
    }

    @Override // X.C0JA8
    public final void release() {
        Chain<Object> chainCreate = Chain.Companion.create();
        chainCreate.runOnMain();
        chainCreate.map(new ALambdaS948S0100000_11(this, 454)).start();
    }

    @Override // X.C0JA8
    public final void LIZ(Surface surface) {
        this.LIZIZ = surface;
    }

    public GameEngineFrameReader(BdpAppContext appContext) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        this.LIZ = appContext;
    }

    @Override // X.C0JA8
    public final Chain LIZIZ(int i, int i2, int i3, Rect rect) {
        Intrinsics.checkNotNullParameter(rect, "rect");
        Chain<Object> chainCreate = Chain.Companion.create();
        chainCreate.runOnMain();
        return chainCreate.map(new ALambdaS38S0102000_11(this, i, i2, 3));
    }
}
