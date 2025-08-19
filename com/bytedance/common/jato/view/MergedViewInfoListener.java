package com.bytedance.common.jato.view;

import android.view.View;
import com.bytedance.common.jato.view.ViewInfo;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: classes49.dex */
public class MergedViewInfoListener<T extends ViewInfo> implements ViewInfoListener<T> {
    public final CopyOnWriteArrayList<ViewInfoListener<T>> listeners = new CopyOnWriteArrayList<>();

    public void add(ViewInfoListener<T> viewInfoListener) {
        this.listeners.add(viewInfoListener);
    }

    public void remove(ViewInfoListener<T> viewInfoListener) {
        this.listeners.remove(viewInfoListener);
    }

    @Override // com.bytedance.common.jato.view.ViewInfoListener
    public void onViewDestroy(T t2) {
        if (this.listeners.isEmpty()) {
            return;
        }
        Iterator<ViewInfoListener<T>> it = this.listeners.iterator();
        while (it.hasNext()) {
            it.next().onViewDestroy(t2);
        }
    }

    @Override // com.bytedance.common.jato.view.ViewInfoListener
    public void onViewAttached(View view, T t2) {
        if (this.listeners.isEmpty()) {
            return;
        }
        Iterator<ViewInfoListener<T>> it = this.listeners.iterator();
        while (it.hasNext()) {
            it.next().onViewAttached(view, t2);
        }
    }

    @Override // com.bytedance.common.jato.view.ViewInfoListener
    public void onViewCreated(View view, T t2) {
        if (this.listeners.isEmpty()) {
            return;
        }
        Iterator<ViewInfoListener<T>> it = this.listeners.iterator();
        while (it.hasNext()) {
            it.next().onViewCreated(view, t2);
        }
    }

    @Override // com.bytedance.common.jato.view.ViewInfoListener
    public void onViewDetached(View view, T t2) {
        if (this.listeners.isEmpty()) {
            return;
        }
        Iterator<ViewInfoListener<T>> it = this.listeners.iterator();
        while (it.hasNext()) {
            it.next().onViewDetached(view, t2);
        }
    }
}
