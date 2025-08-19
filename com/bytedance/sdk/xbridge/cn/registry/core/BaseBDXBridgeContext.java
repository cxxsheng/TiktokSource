package com.bytedance.sdk.xbridge.cn.registry.core;

import X.C1520600pZ1;
import X.C1520870pZS;
import X.InterfaceC1520650pZ6;
import android.app.Activity;
import android.content.Context;
import android.view.View;
import com.bytedance.sdk.xbridge.cn.utils.XBridgeMethodHelper;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public abstract class BaseBDXBridgeContext implements IBDXContainerContext {
    public final String containerID;
    public final View engineView;
    public WeakReference<View> engineViewRef;
    public final String namespace;
    public final Map<Class<?>, InterfaceC1520650pZ6<?>> providers;

    @Override // com.bytedance.sdk.xbridge.cn.registry.core.IBDXContainerContext
    public String getContainerID() {
        return this.containerID;
    }

    @Override // com.bytedance.sdk.xbridge.cn.registry.core.IBDXContainerContext
    public String getNamespace() {
        return this.namespace;
    }

    @Override // com.bytedance.sdk.xbridge.cn.registry.core.IBDXContainerContext
    public View getEngineView() {
        return this.engineViewRef.get();
    }

    @Override // com.bytedance.sdk.xbridge.cn.registry.core.IBDXContainerContext
    public Activity getOwnerActivity() {
        Context context;
        View engineView = getEngineView();
        if (engineView != null) {
            context = engineView.getContext();
        } else {
            context = null;
        }
        return XBridgeMethodHelper.INSTANCE.getActivity(context);
    }

    public final void release() {
        Iterator<InterfaceC1520650pZ6<?>> it = this.providers.values().iterator();
        while (it.hasNext()) {
            it.next().release();
        }
        this.providers.clear();
    }

    public final <T> void unRegisterService(Class<T> clazz) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        this.providers.remove(clazz);
    }

    @Override // com.bytedance.sdk.xbridge.cn.registry.core.IBDXContainerContext
    public <T> T getService(Class<T> clazz) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        InterfaceC1520650pZ6<?> interfaceC1520650pZ6 = this.providers.get(clazz);
        if (interfaceC1520650pZ6 != null) {
            return (T) interfaceC1520650pZ6.provideInstance();
        }
        return null;
    }

    public final <T> void registerService(Class<T> clazz, T t2) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        this.providers.put(clazz, new C1520600pZ1(t2));
    }

    @Override // com.bytedance.sdk.xbridge.cn.registry.core.IBDXContainerContext
    public void sendEvent(String eventName, Map<String, ? extends Object> map) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        getJsEventDelegate().sendJSEvent(eventName, map);
    }

    public BaseBDXBridgeContext(String containerID, View engineView, String namespace) {
        Intrinsics.checkNotNullParameter(containerID, "containerID");
        Intrinsics.checkNotNullParameter(engineView, "engineView");
        Intrinsics.checkNotNullParameter(namespace, "namespace");
        this.containerID = containerID;
        this.engineView = engineView;
        this.namespace = namespace;
        this.providers = new ConcurrentHashMap();
        this.engineViewRef = new WeakReference<>(this.engineView);
    }

    public final <T> void registerService(Class<T> clazz, final T t2, RefType refType) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        Intrinsics.checkNotNullParameter(refType, "refType");
        int i = C1520870pZS.LIZ[refType.ordinal()];
        if (i != 1) {
            if (i == 2) {
                this.providers.put(clazz, new InterfaceC1520650pZ6<T>(t2) { // from class: X.0pZ4
                    public T LIZ;

                    @Override // X.InterfaceC1520650pZ6
                    public final void release() {
                        this.LIZ = null;
                    }

                    @Override // X.InterfaceC1520650pZ6
                    public final T provideInstance() {
                        return this.LIZ;
                    }

                    {
                        this.LIZ = t2;
                    }
                });
                return;
            }
            return;
        }
        this.providers.put(clazz, new C1520600pZ1(t2));
    }
}
