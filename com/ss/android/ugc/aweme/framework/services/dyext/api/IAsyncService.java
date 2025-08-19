package com.ss.android.ugc.aweme.framework.services.dyext.api;

import android.os.Handler;
import com.ss.android.ugc.aweme.framework.services.dyext.AsyncResult;
import com.ss.android.ugc.aweme.framework.services.dyext.config.PluginLoadConfig;
import kotlin.Deprecated;
import kotlin.jvm.functions.Function1;

@Deprecated(message = "use Hive")
/* loaded from: classes47.dex */
public interface IAsyncService {
    @Deprecated(message = "use Hive")
    <T, R> AsyncResult<R> asyncExecute(Class<T> cls, Handler handler, PluginLoadConfig pluginLoadConfig, Function1<? super T, ? extends R> function1);

    @Deprecated(message = "use Hive")
    <T> T ensureReady(Class<T> cls);
}
