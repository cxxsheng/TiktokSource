package com.bytedance.bdp.app.miniapp.lynx.handler;

import X.AbstractC2226121Bxn;
import com.bytedance.bdp.app.miniapp.business.launch.contextservice.LoadStateManager;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS878S0100000_47;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public final class OpenBulletContainer extends AbstractC2226121Bxn {
    public final String LIZIZ;
    public final AtomicBoolean LIZJ;
    public final Lazy LIZLLL;

    public final void setBulletLoadStage(boolean z, String stage) {
        Intrinsics.checkNotNullParameter(stage, "stage");
        if (z) {
            ((LoadStateManager) this.LIZLLL.getValue()).setBulletLoadState(stage);
        }
        BdpLogger.i(this.LIZIZ, stage);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OpenBulletContainer(IApiRuntime apiRuntime, ApiInfoEntity apiInfoEntity) {
        super(apiRuntime, apiInfoEntity);
        Intrinsics.checkNotNullParameter(apiRuntime, "apiRuntime");
        Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
        this.LIZIZ = "OpenBulletContainer";
        this.LIZJ = new AtomicBoolean(true);
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new ALambdaS878S0100000_47(this, 32));
    }
}
