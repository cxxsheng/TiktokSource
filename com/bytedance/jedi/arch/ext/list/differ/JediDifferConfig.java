package com.bytedance.jedi.arch.ext.list.differ;

import androidx.recyclerview.widget.DiffUtil;
import com.bytedance.jedi.arch.JediArchPlugins;
import java.util.concurrent.Executor;

/* loaded from: classes53.dex */
public final class JediDifferConfig<T> {
    public final Executor backgroundThreadExecutor = JediArchPlugins.INSTANCE.getStoreExecutorFactory().invoke();
    public final DiffUtil.ItemCallback<T> diffCallback;
    public final Executor mainThreadExecutor;

    public final Executor getBackgroundThreadExecutor$ext_list_release() {
        return this.backgroundThreadExecutor;
    }

    public final DiffUtil.ItemCallback<T> getDiffCallback$ext_list_release() {
        return this.diffCallback;
    }

    public final Executor getMainThreadExecutor$ext_list_release() {
        return this.mainThreadExecutor;
    }

    public JediDifferConfig(DiffUtil.ItemCallback<T> itemCallback, Executor executor) {
        this.diffCallback = itemCallback;
        this.mainThreadExecutor = executor;
    }
}
