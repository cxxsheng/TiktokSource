package com.ss.android.ugc.aweme.services;

import android.content.Context;
import com.ss.android.ugc.aweme.framework.services.dyext.AsyncService;
import com.ss.android.ugc.aweme.framework.services.dyext.LoadPluginFuture;
import com.ss.android.ugc.aweme.framework.services.dyext.ServiceManagerExt;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes5.dex */
public final class DOUYINOSPluginLoaderDOUYINOSImpl implements DOUYINOSPluginLoader {
    @Override // com.ss.android.ugc.aweme.services.DOUYINOSPluginLoader
    public LoadPluginFuture loadPluginWithDouyinOS() {
        return ServiceManagerExt.loadPluginDouyinOS("m.l.plugin.tools_plugin", null, Boolean.TRUE);
    }

    @Override // com.ss.android.ugc.aweme.services.DOUYINOSPluginLoader
    public AsyncService<IExternalService> asyncSpiWithDouyinOS(Context context) {
        if (context == null) {
            return ServiceManagerExt.asyncService(Reflection.getOrCreateKotlinClass(IExternalService.class));
        }
        AsyncService<IExternalService> asyncService = ServiceManagerExt.asyncService(Reflection.getOrCreateKotlinClass(IExternalService.class));
        asyncService.withDialog(context);
        return asyncService;
    }
}
