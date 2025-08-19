package com.bytedance.timonbase.v2.kit.providers;

import X.C1242550iKY;
import com.bytedance.timonbase.v2.kit.HookType;
import com.ss.android.ugc.bytex.async.stack.StackPrinter;

/* loaded from: classes21.dex */
public final class StackProvider<T> implements IDataProvider<T> {
    public static volatile StackProvider LIZ;

    public static StackProvider LIZLLL() {
        if (LIZ == null) {
            synchronized (StackProvider.class) {
                if (LIZ == null) {
                    LIZ = new StackProvider();
                }
            }
        }
        return LIZ;
    }

    @Override // com.bytedance.timonbase.v2.kit.providers.IDataProvider
    public final String getKey() {
        return "full_stack";
    }

    @Override // com.bytedance.timonbase.v2.kit.providers.IDataProvider
    public final HookType LIZ() {
        return HookType.ALL;
    }

    @Override // com.bytedance.timonbase.v2.kit.providers.IDataProvider
    public final DataProviderType type() {
        return DataProviderType.LAZY_AUTO_REPORT;
    }

    @Override // com.bytedance.timonbase.v2.kit.providers.IDataProvider
    public final Object LIZIZ(C1242550iKY<T> c1242550iKY) {
        return StackPrinter.getFullStack("");
    }

    @Override // com.bytedance.timonbase.v2.kit.providers.IDataProvider
    public final String LIZJ(Object obj) {
        if (obj != null) {
            return obj.toString();
        }
        return null;
    }
}
