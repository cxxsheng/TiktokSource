package com.ss.android.ugc.aweme.live.livehostimpl.innerpush;

import com.bytedance.android.live.base.model.push.LivePushInfo;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS557S0200000_32;

/* loaded from: classes27.dex */
public final class LiveCommonInnerPushView$env$1 implements LivePushInfo.Env {
    public final LivePushInfo LIZ;
    public final Lazy LIZIZ;

    @Override // com.bytedance.android.live.base.model.push.LivePushInfo.Env
    public final LivePushInfo LIZ() {
        return this.LIZ;
    }

    @Override // com.bytedance.android.live.base.model.push.LivePushInfo.Env
    public final LivePushInfo.Controller getController() {
        return (LivePushInfo.Controller) this.LIZIZ.getValue();
    }

    public LiveCommonInnerPushView$env$1(LiveCommonInnerPushView liveCommonInnerPushView) {
        this.LIZ = liveCommonInnerPushView.getPushInfo();
        this.LIZIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS557S0200000_32(this, liveCommonInnerPushView, 77));
    }
}
