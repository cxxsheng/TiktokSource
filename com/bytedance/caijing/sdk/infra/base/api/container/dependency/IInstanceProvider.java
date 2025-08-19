package com.bytedance.caijing.sdk.infra.base.api.container.dependency;

import com.bytedance.caijing.sdk.infra.base.api.container.dependency.depend.IBaseCtxDepend;

/* loaded from: classes26.dex */
public interface IInstanceProvider<T extends IBaseCtxDepend> {
    T provideInstance();
}
