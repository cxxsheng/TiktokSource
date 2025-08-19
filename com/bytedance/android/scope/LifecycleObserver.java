package com.bytedance.android.scope;

import X.C07VH;
import X.InterfaceC1530005s7;
import com.bytedance.android.scope.internal.ServiceDescriptor;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public interface LifecycleObserver extends MetaService {

    public static final class DefaultImpls {
        public static void onScopeEntered(LifecycleObserver lifecycleObserver, InterfaceC1530005s7 parentScope, InterfaceC1530005s7 childScope) {
            Intrinsics.checkNotNullParameter(parentScope, "parentScope");
            Intrinsics.checkNotNullParameter(childScope, "childScope");
        }

        public static void onServiceStopped(LifecycleObserver lifecycleObserver, InterfaceC1530005s7 scope, C07VH service, ServiceDescriptor serviceDesc) {
            Intrinsics.checkNotNullParameter(scope, "scope");
            Intrinsics.checkNotNullParameter(service, "service");
            Intrinsics.checkNotNullParameter(serviceDesc, "serviceDesc");
        }
    }

    void onScopeEntered(InterfaceC1530005s7 interfaceC1530005s7, InterfaceC1530005s7 interfaceC1530005s72);

    void onScopeLeft(InterfaceC1530005s7 interfaceC1530005s7, InterfaceC1530005s7 interfaceC1530005s72);

    void onServiceStarted(InterfaceC1530005s7 interfaceC1530005s7, C07VH c07vh, ServiceDescriptor serviceDescriptor);

    void onServiceStopped(InterfaceC1530005s7 interfaceC1530005s7, C07VH c07vh, ServiceDescriptor serviceDescriptor);
}
