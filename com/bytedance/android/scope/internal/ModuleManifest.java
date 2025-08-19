package com.bytedance.android.scope.internal;

import X.InterfaceC1530005s7;
import java.util.Collection;

/* loaded from: classes25.dex */
public interface ModuleManifest {
    Collection<Class<? extends InterfaceC1530005s7>> getScopes();

    Collection<ServiceDescriptor> getServicesInScope(Class<? extends InterfaceC1530005s7> cls);
}
