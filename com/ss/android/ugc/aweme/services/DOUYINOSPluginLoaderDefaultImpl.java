package com.ss.android.ugc.aweme.services;

import android.content.Context;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.framework.services.dyext.AsyncService;
import com.ss.android.ugc.aweme.framework.services.dyext.LoadPluginFuture;
import com.ss.android.ugc.aweme.framework.services.dyext.ServiceManagerExt;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes5.dex */
public final class DOUYINOSPluginLoaderDefaultImpl implements DOUYINOSPluginLoader {
    public static volatile DOUYINOSPluginLoaderDefaultImpl singletonServiceImplInstanceOfSPI;

    public static DOUYINOSPluginLoaderDefaultImpl createNewServiceImplInstanceForSPI() {
        if (singletonServiceImplInstanceOfSPI == null) {
            synchronized (DOUYINOSPluginLoaderDefaultImpl.class) {
                if (singletonServiceImplInstanceOfSPI == null) {
                    singletonServiceImplInstanceOfSPI = new DOUYINOSPluginLoaderDefaultImpl();
                }
            }
        }
        return singletonServiceImplInstanceOfSPI;
    }

    @Override // com.ss.android.ugc.aweme.services.DOUYINOSPluginLoader
    public LoadPluginFuture loadPluginWithDouyinOS() {
        return ServiceManagerExt.loadPlugin("m.l.plugin.tools_plugin", null);
    }

    public static DOUYINOSPluginLoader createDOUYINOSPluginLoaderbyMonsterPlugin(boolean z) {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(DOUYINOSPluginLoader.class, z);
        if (serviceFromMap != null) {
            return (DOUYINOSPluginLoader) serviceFromMap;
        }
        return createNewServiceImplInstanceForSPI();
    }

    @Override // com.ss.android.ugc.aweme.services.DOUYINOSPluginLoader
    public AsyncService<IExternalService> asyncSpiWithDouyinOS(Context context) {
        return ServiceManagerExt.asyncService(Reflection.getOrCreateKotlinClass(IExternalService.class));
    }
}
