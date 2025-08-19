package com.minigame.merge.miniapp.base.log;

import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.minigame.merge.appbase.service.protocol.log.AppLogService;
import com.tt.miniapphost.AppBrandLogger;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class AppLogServiceImpl extends AppLogService {
    @Override // com.bytedance.bdp.appbase.context.service.ContextService
    public void onDestroy() {
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AppLogServiceImpl(BdpAppContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.bytedance.minigame.merge.appbase.service.protocol.log.AppLogService
    public void logD(String str, String str2) {
        AppBrandLogger.d(str, str2);
    }

    @Override // com.bytedance.minigame.merge.appbase.service.protocol.log.AppLogService
    public void logE(String str, String str2) {
        AppBrandLogger.e(str, str2);
    }

    @Override // com.bytedance.minigame.merge.appbase.service.protocol.log.AppLogService
    public void logI(String str, String str2) {
        AppBrandLogger.i(str, str2);
    }

    @Override // com.bytedance.minigame.merge.appbase.service.protocol.log.AppLogService
    public void logW(String str, String str2) {
        AppBrandLogger.w(str, str2);
    }
}
