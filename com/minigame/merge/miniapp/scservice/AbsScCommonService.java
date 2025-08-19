package com.minigame.merge.miniapp.scservice;

import X.C0J7A;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.ContextService;

/* loaded from: classes4.dex */
public abstract class AbsScCommonService extends ContextService<BdpAppContext> {
    public abstract void addVerifiedResultListener(C0J7A c0j7a);

    public abstract void onVerifiedResult(boolean z);

    public AbsScCommonService(BdpAppContext bdpAppContext) {
        super(bdpAppContext);
    }
}
