package com.ss.android.ugc.aweme.commerce.mall;

import X.InterfaceC283560AxD;
import androidx.lifecycle.LifecycleOwner;

/* loaded from: classes52.dex */
public interface IECMallImmerseAbilityManager {
    <T extends InterfaceC283560AxD> void bind(Class<T> cls, T t2, LifecycleOwner lifecycleOwner);

    <T extends InterfaceC283560AxD> void bind(Class<T> cls, T t2, String str, LifecycleOwner lifecycleOwner);

    <T extends InterfaceC283560AxD> T get(Class<T> cls, LifecycleOwner lifecycleOwner);

    <T extends InterfaceC283560AxD> T get(Class<T> cls, String str);

    <T extends InterfaceC283560AxD> void unbind(Class<T> cls, T t2);

    <T extends InterfaceC283560AxD> void unbind(Class<T> cls, String str);

    <T extends InterfaceC283560AxD> void unbindAll(Class<T> cls);
}
