package com.ss.android.ecom.pigeon.base.thread;

import kotlinx.coroutines.CoroutineDispatcher;

/* loaded from: classes19.dex */
public abstract class IPigeonDispatchers {
    public abstract CoroutineDispatcher getDefault();

    public abstract CoroutineDispatcher getIo();

    public abstract CoroutineDispatcher getMain();
}
