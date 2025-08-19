package com.ss.android.ugc.aweme.im.sdk.chat.file.service;

/* loaded from: classes12.dex */
public final class DefaultFileStrategyService implements IFileStrategyService {
    public static volatile DefaultFileStrategyService LIZ;

    public static DefaultFileStrategyService LIZ() {
        if (LIZ == null) {
            synchronized (DefaultFileStrategyService.class) {
                if (LIZ == null) {
                    LIZ = new DefaultFileStrategyService();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.file.service.IFileStrategyService
    public final boolean supportFileFuction() {
        return true;
    }
}
