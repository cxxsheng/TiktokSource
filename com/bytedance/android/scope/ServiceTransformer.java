package com.bytedance.android.scope;

import X.C07VH;
import X.InterfaceC1530005s7;
import com.bytedance.android.scope.MetaService;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public interface ServiceTransformer extends MetaService {
    <T extends C07VH> T LIZJ(T t2, Class<? extends T> cls);

    /* loaded from: classes39.dex */
    public static final class DefaultImpls {
        public static boolean isInheritable(ServiceTransformer serviceTransformer, InterfaceC1530005s7 parentScope, InterfaceC1530005s7 childScope) {
            Intrinsics.checkNotNullParameter(parentScope, "parentScope");
            Intrinsics.checkNotNullParameter(childScope, "childScope");
            return MetaService.DefaultImpls.isInheritable(serviceTransformer, parentScope, childScope);
        }
    }
}
