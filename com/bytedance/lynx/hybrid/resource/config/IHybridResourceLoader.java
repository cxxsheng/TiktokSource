package com.bytedance.lynx.hybrid.resource.config;

import com.bytedance.lynx.hybrid.resource.model.ResourceInfo;
import com.bytedance.lynx.hybrid.service.IResourceService;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public abstract class IHybridResourceLoader {
    public final String TAG;
    public IResourceService service;

    public abstract void cancelLoad();

    public abstract void loadAsync(ResourceInfo resourceInfo, TaskConfig taskConfig, Function1<? super ResourceInfo, Unit> function1, Function1<? super Throwable, Unit> function12);

    public abstract ResourceInfo loadSync(ResourceInfo resourceInfo, TaskConfig taskConfig);

    public String getTAG() {
        return this.TAG;
    }

    public final IResourceService getService() {
        IResourceService iResourceService = this.service;
        if (iResourceService == null) {
            Intrinsics.throwUninitializedPropertyAccessException("service");
        }
        return iResourceService;
    }

    public IHybridResourceLoader() {
        String simpleName = getClass().getSimpleName();
        Intrinsics.checkExpressionValueIsNotNull(simpleName, "javaClass.simpleName");
        this.TAG = simpleName;
    }

    public final void setService(IResourceService iResourceService) {
        this.service = iResourceService;
    }
}
