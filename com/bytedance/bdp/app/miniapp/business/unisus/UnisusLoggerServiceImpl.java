package com.bytedance.bdp.app.miniapp.business.unisus;

import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.unisus.uniservice.logger.UnisusLoggerService;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class UnisusLoggerServiceImpl extends UnisusLoggerService {
    @Override // com.bytedance.unisus.uniservice.logger.UnisusLoggerService
    public void logDebug(String tag, Object... messages) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(messages, "messages");
        if (DebugUtil.DEBUG) {
            BdpLogger.d(tag, Arrays.copyOf(messages, messages.length));
        }
    }

    @Override // com.bytedance.unisus.uniservice.logger.UnisusLoggerService
    public void logError(String tag, Object... messages) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(messages, "messages");
        BdpLogger.e(tag, Arrays.copyOf(messages, messages.length));
    }

    @Override // com.bytedance.unisus.uniservice.logger.UnisusLoggerService
    public void logFatal(String tag, Object... messages) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(messages, "messages");
        BdpLogger.logOrThrow(tag, Arrays.copyOf(messages, messages.length));
    }

    @Override // com.bytedance.unisus.uniservice.logger.UnisusLoggerService
    public void logInfo(String tag, Object... messages) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(messages, "messages");
        BdpLogger.i(tag, Arrays.copyOf(messages, messages.length));
    }

    @Override // com.bytedance.unisus.uniservice.logger.UnisusLoggerService
    public void logWarn(String tag, Object... messages) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(messages, "messages");
        BdpLogger.w(tag, Arrays.copyOf(messages, messages.length));
    }
}
