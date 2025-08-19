package com.ss.android.ugc.bytex.pthread.base.convergence.handler.impl;

import android.os.Looper;
import com.ss.android.ugc.bytex.pthread.base.convergence.handler.IHandler;
import com.ss.android.ugc.bytex.pthread.base.convergence.handler.IHandlerExecutor;
import com.ss.android.ugc.bytex.pthread.base.convergence.handler.IHandlerFactory;
import com.ss.android.ugc.bytex.pthread.base.convergence.handler.IMessageHandler;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class HandlerFactory implements IHandlerFactory {
    @Override // com.ss.android.ugc.bytex.pthread.base.convergence.handler.IHandlerFactory
    public IHandler create(IHandlerExecutor iHandlerExecutor) {
        return create(iHandlerExecutor, null);
    }

    @Override // com.ss.android.ugc.bytex.pthread.base.convergence.handler.IHandlerFactory
    public IHandler create(IHandlerExecutor iHandlerExecutor, IMessageHandler iMessageHandler) {
        if (!(iHandlerExecutor instanceof SysHandlerExecutorAdapter)) {
            return new ForwardHandler(UnifiedHandlerThread.INSTANCE.getLooper(), iHandlerExecutor, iMessageHandler).getHandler();
        }
        Looper looper = ((SysHandlerExecutorAdapter) iHandlerExecutor).getHandlerThread().getLooper();
        Intrinsics.checkExpressionValueIsNotNull(looper, "executor.handlerThread.looper");
        return new HandlerImpl(new HandlerWrapper(looper, iMessageHandler), null, iHandlerExecutor);
    }
}
