package com.bytedance.ies.bullet.service.base.api;

import X.C1506550pCM;
import android.content.Context;
import java.util.Map;

/* loaded from: classes26.dex */
public interface IServiceContext {
    C1506550pCM LIZ();

    void LIZIZ();

    Map<Class<?>, Object> getAllDependency();

    Context getContext();

    <T> T getDependency(Class<T> cls);

    boolean isDebug();

    <T> void putDependency(Class<T> cls, T t2);
}
