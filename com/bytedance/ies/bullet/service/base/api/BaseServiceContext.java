package com.bytedance.ies.bullet.service.base.api;

import X.C1506550pCM;
import android.content.Context;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class BaseServiceContext implements IServiceContext {
    public Context LIZ;
    public final boolean LIZIZ;
    public final C1506550pCM LIZJ = new C1506550pCM();

    @Override // com.bytedance.ies.bullet.service.base.api.IServiceContext
    public final void LIZIZ() {
        this.LIZ = null;
    }

    @Override // com.bytedance.ies.bullet.service.base.api.IServiceContext
    public final C1506550pCM LIZ() {
        return this.LIZJ;
    }

    @Override // com.bytedance.ies.bullet.service.base.api.IServiceContext
    public final Context getContext() {
        return this.LIZ;
    }

    @Override // com.bytedance.ies.bullet.service.base.api.IServiceContext
    public final boolean isDebug() {
        return this.LIZIZ;
    }

    @Override // com.bytedance.ies.bullet.service.base.api.IServiceContext
    public final Map<Class<?>, Object> getAllDependency() {
        return this.LIZJ.LIZIZ();
    }

    @Override // com.bytedance.ies.bullet.service.base.api.IServiceContext
    public final <T> T getDependency(Class<T> clazz) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        return (T) this.LIZJ.LIZ(clazz);
    }

    public BaseServiceContext(Context context, boolean z) {
        this.LIZ = context;
        this.LIZIZ = z;
    }

    @Override // com.bytedance.ies.bullet.service.base.api.IServiceContext
    public final <T> void putDependency(Class<T> clazz, T t2) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        this.LIZJ.LIZJ(clazz, t2);
    }
}
