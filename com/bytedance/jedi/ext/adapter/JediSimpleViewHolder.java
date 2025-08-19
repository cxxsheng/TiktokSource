package com.bytedance.jedi.ext.adapter;

import X.C318060CSb;
import android.view.View;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModelProvider;
import com.bytedance.jedi.arch.ViewModelFactoryOwner;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public abstract class JediSimpleViewHolder<ITEM> extends JediViewHolder implements ViewModelFactoryOwner<ViewModelProvider.Factory> {
    public final ViewModelProvider.Factory viewModelFactory;

    public abstract void onBind(ITEM item);

    @Override // com.bytedance.jedi.ext.adapter.JediViewHolder, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.jedi.arch.ViewModelFactoryOwner
    public ViewModelProvider.Factory getViewModelFactory() {
        return this.viewModelFactory;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public JediSimpleViewHolder(View view) {
        super(view);
        Intrinsics.checkNotNullParameter(view, "view");
        this.viewModelFactory = C318060CSb.LIZ;
    }

    @Override // com.bytedance.jedi.ext.adapter.JediViewHolder
    public final void onItemUpdated$ext_adapter_release(List<Object> list) {
        onBind(getItem(), getLatestItemPositionInternal$ext_adapter_release(), list);
    }

    public void onBind(ITEM item, int i, List<Object> list) {
        onBind(item);
    }
}
