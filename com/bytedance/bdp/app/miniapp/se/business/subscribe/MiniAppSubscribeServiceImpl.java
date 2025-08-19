package com.bytedance.bdp.app.miniapp.se.business.subscribe;

import com.bytedance.bdp.app.miniapp.se.subscribe.service.SubscribeMessageService;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.tt.miniapp.subscribe.MiniAppSubscribeMessageService;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class MiniAppSubscribeServiceImpl extends MiniAppSubscribeMessageService {
    @Override // com.bytedance.bdp.appbase.context.service.ContextService
    public void onDestroy() {
    }

    @Override // com.tt.miniapp.subscribe.MiniAppSubscribeMessageService
    public void cleanSubscribeMessageCache() {
        ((SubscribeMessageService) getAppContext().getService(SubscribeMessageService.class)).cleanCache();
    }

    @Override // com.tt.miniapp.subscribe.MiniAppSubscribeMessageService
    public void initSubscribeMessageCache() throws InterruptedException {
        ((SubscribeMessageService) getAppContext().getService(SubscribeMessageService.class)).initCacheSync();
    }

    @Override // com.tt.miniapp.subscribe.MiniAppSubscribeMessageService
    public boolean hasInitSubscribeMessageCache() {
        return ((SubscribeMessageService) getAppContext().getService(SubscribeMessageService.class)).hasInitSubscribeCache();
    }

    @Override // com.tt.miniapp.subscribe.MiniAppSubscribeMessageService
    public boolean hasSubscribeMessageCache() {
        return ((SubscribeMessageService) getAppContext().getService(SubscribeMessageService.class)).hasSubscribeMessageCache();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MiniAppSubscribeServiceImpl(BdpAppContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
