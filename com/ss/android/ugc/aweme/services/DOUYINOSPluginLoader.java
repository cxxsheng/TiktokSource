package com.ss.android.ugc.aweme.services;

import android.content.Context;
import com.ss.android.ugc.aweme.framework.services.dyext.AsyncService;
import com.ss.android.ugc.aweme.framework.services.dyext.LoadPluginFuture;

/* loaded from: classes5.dex */
public interface DOUYINOSPluginLoader {

    public static final class DefaultImpls {
    }

    AsyncService<IExternalService> asyncSpiWithDouyinOS(Context context);

    LoadPluginFuture loadPluginWithDouyinOS();
}
