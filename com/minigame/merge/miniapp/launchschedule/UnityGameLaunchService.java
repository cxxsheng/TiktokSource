package com.minigame.merge.miniapp.launchschedule;

import com.bytedance.bdp.app.miniapp.pkg.app.MiniAppFileDao;
import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.ContextService;
import com.tt.miniapp.container.LaunchData;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public abstract class UnityGameLaunchService extends ContextService<BdpAppContext> {
    public abstract Chain<MiniAppFileDao> startLaunch(BdpAppContext bdpAppContext, LaunchData launchData);

    public abstract void startLoadUnityGamePkg(MiniAppFileDao miniAppFileDao);

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UnityGameLaunchService(BdpAppContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
