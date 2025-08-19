package com.bytedance.common.ultra.danmaku.core;

import com.bytedance.common.ultra.danmaku.view.DanmakuGlobalConfig;
import kotlin.coroutines.AbstractCoroutineContextElement;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.CoroutineExceptionHandler;

/* loaded from: classes54.dex */
public final class DanmakuPlayer$special$$inlined$CoroutineExceptionHandler$1 extends AbstractCoroutineContextElement implements CoroutineExceptionHandler {
    public DanmakuPlayer$special$$inlined$CoroutineExceptionHandler$1(CoroutineExceptionHandler.Key key) {
        super(key);
    }

    @Override // kotlinx.coroutines.CoroutineExceptionHandler
    public void handleException(CoroutineContext coroutineContext, Throwable th) {
        DanmakuGlobalConfig.Companion.getInstance().getExceptionHandler().invoke("Coroutine exception caught: ", th);
    }
}
