package com.bytedance.common.utility.collection;

import android.database.DataSetObserver;
import java.util.Iterator;

/* loaded from: classes14.dex */
public class WeakDataSetObservable<T extends DataSetObserver> {
    public final WeakContainer<T> mObservers = new WeakContainer<>();

    public void unregisterAll() {
        synchronized (this.mObservers) {
            this.mObservers.clear();
        }
    }

    public void notifyChanged() {
        synchronized (this.mObservers) {
            Iterator<T> it = this.mObservers.iterator();
            while (it.hasNext()) {
                it.next().onChanged();
            }
        }
    }

    public void notifyInvalidated() {
        synchronized (this.mObservers) {
            Iterator<T> it = this.mObservers.iterator();
            while (it.hasNext()) {
                it.next().onInvalidated();
            }
        }
    }

    public void registerObserver(T t2) {
        if (t2 != null) {
            synchronized (this.mObservers) {
                this.mObservers.add(t2);
            }
            return;
        }
        throw new IllegalArgumentException("The observer is null.");
    }

    public void unregisterObserver(T t2) {
        if (t2 != null) {
            synchronized (this.mObservers) {
                this.mObservers.remove(t2);
            }
            return;
        }
        throw new IllegalArgumentException("The observer is null.");
    }
}
