package com.bytedance.caijing.sdk.infra.base.api.container.dependency;

import com.bytedance.caijing.sdk.infra.base.api.container.dependency.depend.IBaseCtxDepend;

/* loaded from: classes26.dex */
public final class DefaultInstanceProvider<T extends IBaseCtxDepend> implements IInstanceProvider<T> {
    public final T instance;

    public final T getInstance() {
        return this.instance;
    }

    @Override // com.bytedance.caijing.sdk.infra.base.api.container.dependency.IInstanceProvider
    public T provideInstance() {
        return this.instance;
    }

    public DefaultInstanceProvider(T t2) {
        this.instance = t2;
    }
}
