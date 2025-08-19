package com.minigame.merge.interactgame.cloud;

import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.service.protocol.app.MiniProgramAppService;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS878S0100000_47;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public final class AwemeCloudHelper {
    public final MiniProgramAppService.DycloudConfig LIZ;
    public final boolean LIZIZ;
    public final Lazy LIZJ;
    public final Lazy LIZLLL;
    public final Lazy LJ;

    public AwemeCloudHelper(BdpAppContext context) {
        boolean z;
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ = ((MiniProgramAppService) context.getService(MiniProgramAppService.class)).getIdeConfig().getDycloudConfig();
        if (!context.getAppInfo().isLocalDev() && !context.getAppInfo().isPreview()) {
            z = false;
        } else {
            z = true;
        }
        this.LIZIZ = z;
        this.LIZJ = LazyKt__LazyJVMKt.lazy(new ALambdaS878S0100000_47(this, 122));
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(new ALambdaS878S0100000_47(this, 123));
        this.LJ = LazyKt__LazyJVMKt.lazy(new ALambdaS878S0100000_47(this, 124));
    }
}
