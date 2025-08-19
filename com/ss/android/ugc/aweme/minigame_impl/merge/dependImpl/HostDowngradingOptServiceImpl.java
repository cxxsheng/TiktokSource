package com.ss.android.ugc.aweme.minigame_impl.merge.dependImpl;

import X.C0IUK;
import com.byted.mgl.merge.service.api.platform.IHostDowngradingOptService;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS558S0200000_33;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class HostDowngradingOptServiceImpl implements IHostDowngradingOptService {
    @Override // com.byted.mgl.merge.service.api.platform.IHostDowngradingOptService
    public final void releaseVideo(Function1<? super Long, Unit> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        BdpPool.runOnMain(new ALambdaS558S0200000_33(this, (HostDowngradingOptServiceImpl) callback, (Function1<? super Long, Unit>) 56));
    }

    @Override // com.byted.mgl.merge.service.api.platform.IHostDowngradingOptService
    public final void watchGC(Function1<? super Long, Unit> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        C0IUK.LIZ(callback);
    }
}
