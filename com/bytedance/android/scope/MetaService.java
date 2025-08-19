package com.bytedance.android.scope;

import X.InterfaceC1530005s7;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public interface MetaService {

    public static final class DefaultImpls {
        public static boolean isInheritable(MetaService metaService, InterfaceC1530005s7 parentScope, InterfaceC1530005s7 childScope) {
            Intrinsics.checkNotNullParameter(parentScope, "parentScope");
            Intrinsics.checkNotNullParameter(childScope, "childScope");
            return false;
        }
    }

    boolean isInheritable(InterfaceC1530005s7 interfaceC1530005s7, InterfaceC1530005s7 interfaceC1530005s72);
}
