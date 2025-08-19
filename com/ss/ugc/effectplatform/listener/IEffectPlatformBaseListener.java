package com.ss.ugc.effectplatform.listener;

import com.ss.ugc.effectplatform.model.ExceptionResult;

/* loaded from: classes2.dex */
public interface IEffectPlatformBaseListener<T> {
    void onFail(T t2, ExceptionResult exceptionResult);

    void onSuccess(T t2);
}
