package com.bytedance.android.shopping.api.mall.multitab.ability;

import X.InterfaceC283550AxC;
import androidx.lifecycle.LifecycleOwner;

/* loaded from: classes52.dex */
public interface IECMultiTabAbilityManager {
    <T extends InterfaceC283550AxC> void bind(Class<T> cls, T t2, LifecycleOwner lifecycleOwner);

    <T extends InterfaceC283550AxC> void bind(Class<T> cls, T t2, String str, LifecycleOwner lifecycleOwner);

    <T extends InterfaceC283550AxC> T get(Class<T> cls, LifecycleOwner lifecycleOwner);

    <T extends InterfaceC283550AxC> T get(Class<T> cls, String str);

    <T extends InterfaceC283550AxC> void unbind(Class<T> cls, T t2);

    <T extends InterfaceC283550AxC> void unbind(Class<T> cls, String str);

    <T extends InterfaceC283550AxC> void unbindAll(Class<T> cls);
}
