package com.ss.android.ugc.bytex.pthread.base.convergence.handler;

/* loaded from: classes21.dex */
public interface IHandlerFactory {
    IHandler create(IHandlerExecutor iHandlerExecutor);

    IHandler create(IHandlerExecutor iHandlerExecutor, IMessageHandler iMessageHandler);
}
