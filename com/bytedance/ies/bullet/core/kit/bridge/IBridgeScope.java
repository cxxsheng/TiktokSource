package com.bytedance.ies.bullet.core.kit.bridge;

import com.bytedance.ies.bullet.service.base.IReleasable;
import com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public interface IBridgeScope extends IReleasable {
    void GU(Function2<? super List<? extends IBridgeScope>, ? super IGenericBridgeMethod, Unit> function2);

    void Tf(IBridgeScope iBridgeScope, boolean z);

    Map<String, IBridgeScope> Zu();

    String getName();

    void o5(List<String> list, Object obj, IGenericBridgeMethod.ICallback iCallback, Function1<? super Throwable, Unit> function1);

    Map<String, IGenericBridgeMethod> tU();

    public static final class BridgeNotFoundException extends Exception {
        /* JADX WARN: Illegal instructions before constructor call */
        public BridgeNotFoundException(String scope) {
            Intrinsics.checkNotNullParameter(scope, "scope");
            StringBuilder sb = StringBuilderCache.get();
            sb.append(scope);
            sb.append(" not found");
            super(StringBuilderCache.release(sb));
        }
    }
}
