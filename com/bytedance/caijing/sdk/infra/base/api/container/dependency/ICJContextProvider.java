package com.bytedance.caijing.sdk.infra.base.api.container.dependency;

import com.bytedance.caijing.sdk.infra.base.api.container.dependency.depend.IBaseCtxDepend;

/* loaded from: classes26.dex */
public interface ICJContextProvider extends IBaseCtxDepend {
    <T extends IBaseCtxDepend> T getCtx(Class<T> cls);

    <T extends IBaseCtxDepend> void putCtx(Class<T> cls, T t2);

    <T extends IBaseCtxDepend> void removeCtx(Class<T> cls);
}
