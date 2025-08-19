package com.tt.miniapp.game;

import com.bytedance.bdp.appbase.approute.contextservice.entity.NavigateToMiniAppEntity;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.ContextService;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public abstract class MoreGameNavigationService extends ContextService<BdpAppContext> {
    public abstract CallMGNavToResult callMGNavTo(BdpAppContext bdpAppContext, NavigateToMiniAppEntity navigateToMiniAppEntity);

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MoreGameNavigationService(BdpAppContext appContext) {
        super(appContext);
        Intrinsics.checkNotNullParameter(appContext, "appContext");
    }
}
