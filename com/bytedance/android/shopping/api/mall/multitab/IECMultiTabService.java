package com.bytedance.android.shopping.api.mall.multitab;

import X.InterfaceC283550AxC;
import androidx.lifecycle.LifecycleOwner;

/* loaded from: classes52.dex */
public interface IECMultiTabService {
    <T extends InterfaceC283550AxC> void bind(Class<T> cls, T t2, LifecycleOwner lifecycleOwner);

    <T extends InterfaceC283550AxC> T get(Class<T> cls, LifecycleOwner lifecycleOwner);
}
