package com.bytedance.ug.sdk.luckydog.api.util.livedata;

import java.util.ArrayList;

/* loaded from: classes37.dex */
public class LiveDataLocal<T> {
    public T LIZ;
    public final ArrayList<ObserverLocal<T>> LIZIZ = new ArrayList<>();

    public void removeObserver(ObserverLocal<T> observerLocal) {
        synchronized (this.LIZIZ) {
            this.LIZIZ.remove(observerLocal);
        }
    }

    public void observer(ObserverLocal<T> observerLocal) {
        synchronized (this.LIZIZ) {
            if (!this.LIZIZ.contains(observerLocal)) {
                this.LIZIZ.add(observerLocal);
                T t2 = this.LIZ;
                if (t2 != null) {
                    observerLocal.onChange(t2);
                }
            }
        }
    }

    public void postValue(T t2) {
        synchronized (this.LIZIZ) {
            this.LIZ = t2;
            for (int i = 0; i < this.LIZIZ.size(); i++) {
                ObserverLocal<T> observerLocal = this.LIZIZ.get(i);
                if (observerLocal != null) {
                    observerLocal.onChange(this.LIZ);
                }
            }
        }
    }
}
