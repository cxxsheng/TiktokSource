package com.ss.android.ugc.aweme.framework.services.dyext;

import X.C1281390jLC;
import android.content.Context;
import android.os.Handler;
import com.ss.android.ugc.aweme.framework.services.dyext.api.IAsyncService;
import com.ss.android.ugc.aweme.framework.services.dyext.config.PluginLoadConfig;
import com.ss.android.ugc.aweme.framework.services.dyext.impl.AsyncServiceImpl;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.ReplaceWith;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

@Deprecated(message = "use com.ss.android.ugc.aweme.framework.services.dyext.AsyncServiceCaller")
/* loaded from: classes47.dex */
public class AsyncService<T> {
    public static final Companion Companion = new Companion();
    public final Class<T> clz;
    public final PluginLoadConfig pluginLoadConfig;

    @JvmStatic
    public static final <T> AsyncService<T> from(Class<T> cls) {
        return Companion.from(cls);
    }

    public T ensureReady() {
        return (T) AsyncServiceImpl.createIAsyncServicebyMonsterPlugin(false).ensureReady(this.clz);
    }

    public AsyncService<T> setSilentInstall(boolean z) {
        this.pluginLoadConfig.setSilentInstall(z);
        return this;
    }

    @Deprecated(level = DeprecationLevel.WARNING, message = "该方法已废弃", replaceWith = @ReplaceWith(expression = "withDialog(context)", imports = {}))
    public final AsyncService<T> withDialog(boolean z) {
        this.pluginLoadConfig.setWithDialog(z);
        return this;
    }

    /* loaded from: classes5.dex */
    public static final class Companion {
        @JvmStatic
        public final <T> AsyncService<T> from(Class<T> clz) {
            Intrinsics.checkNotNullParameter(clz, "clz");
            return new AsyncService<>(clz);
        }
    }

    public <R> AsyncResult<R> execute(Function1<? super T, ? extends R> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        return execute(null, block);
    }

    public AsyncService<T> loadingRoute(String loadingRoutePath) {
        Intrinsics.checkNotNullParameter(loadingRoutePath, "loadingRoutePath");
        this.pluginLoadConfig.setLoadingRoutePath(loadingRoutePath);
        return this;
    }

    public AsyncService<T> onLoadFinish(Function2<? super Boolean, ? super Throwable, Unit> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.pluginLoadConfig.setOnLoadFinishCallback(callback);
        return this;
    }

    public AsyncService<T> onLoading(Function1<? super Integer, Unit> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.pluginLoadConfig.setOnLoadingCallback(callback);
        return this;
    }

    @Deprecated(level = DeprecationLevel.WARNING, message = "该方法已废弃", replaceWith = @ReplaceWith(expression = "onLoadFinish(callback)", imports = {}))
    public final AsyncService<T> onLoadingFinish(Function2<? super Boolean, ? super Throwable, Unit> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        onLoadFinish(callback);
        return this;
    }

    public AsyncService<T> scene(String scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        this.pluginLoadConfig.setScene(scene);
        return this;
    }

    public AsyncService<T> setSnapshot(C1281390jLC snapshot) {
        Intrinsics.checkNotNullParameter(snapshot, "snapshot");
        this.pluginLoadConfig.setSnapshot(snapshot);
        return this;
    }

    public AsyncService(Class<T> clz) {
        Intrinsics.checkNotNullParameter(clz, "clz");
        this.clz = clz;
        this.pluginLoadConfig = new PluginLoadConfig();
    }

    @Deprecated(level = DeprecationLevel.WARNING, message = "该方法已废弃", replaceWith = @ReplaceWith(expression = "execute(block)", imports = {}))
    public final <R> AsyncResult<R> call(Function1<? super T, ? extends R> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        return execute(block);
    }

    public AsyncService<T> withDialog(Context activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.pluginLoadConfig.setWithDialog(true);
        this.pluginLoadConfig.setContext(activity);
        return this;
    }

    @Deprecated(level = DeprecationLevel.WARNING, message = "该方法已废弃", replaceWith = @ReplaceWith(expression = "execute(block)", imports = {}))
    public final <R> AsyncResult<R> call(boolean z, Function1<? super T, ? extends R> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        return execute(block);
    }

    public <R> AsyncResult<R> execute(Handler handler, Function1<? super T, ? extends R> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        IAsyncService iAsyncServiceCreateIAsyncServicebyMonsterPlugin = AsyncServiceImpl.createIAsyncServicebyMonsterPlugin(false);
        this.pluginLoadConfig.setStartTime(System.currentTimeMillis());
        return iAsyncServiceCreateIAsyncServicebyMonsterPlugin.asyncExecute(this.clz, handler, this.pluginLoadConfig, block);
    }
}
