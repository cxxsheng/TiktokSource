package com.ss.android.ugc.aweme.arch.widgets.base;

import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes45.dex */
public class NextLiveData<T> extends MutableLiveData<T> {
    public static final TransmitHandler c;
    public int a;
    public final Map<Observer<? super T>, NextLiveData<T>.b<? super T>> b;

    static {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "NextLiveData_<clinit>_sMainHandler");
        c = transmitHandler;
    }

    public NextLiveData() {
        this.a = -1;
        this.b = new HashMap();
    }

    @Override // androidx.lifecycle.LiveData
    public final void observeForever(Observer<? super T> observer) {
        observeForever(observer, false);
    }

    public NextLiveData(T t2) {
        super(t2);
        this.a = -1;
        this.b = new HashMap();
    }

    @Override // androidx.lifecycle.MutableLiveData, androidx.lifecycle.LiveData
    public void postValue(final T t2) {
        c.post(new Runnable() { // from class: X.07lQ
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.b.setValue(t2);
            }
        });
    }

    @Override // androidx.lifecycle.MutableLiveData, androidx.lifecycle.LiveData
    public void setValue(T t2) {
        this.a++;
        super.setValue(t2);
    }

    public class b<R> implements Observer<R> {
        public final int a;
        public final Observer<R> b;
        public final boolean c;

        @Override // androidx.lifecycle.Observer
        public final void onChanged(R r) {
            if (!this.c && this.a >= NextLiveData.this.a) {
                return;
            }
            this.b.onChanged(r);
        }

        public b(int i, Observer<R> observer, boolean z) {
            this.a = i;
            this.b = observer;
            this.c = z;
        }
    }

    @Override // androidx.lifecycle.LiveData
    public final void removeObserver(Observer<? super T> observer) {
        NextLiveData<T>.b<? super T> bVarRemove = this.b.remove(observer);
        if (bVarRemove != null) {
            super.removeObserver(bVarRemove);
            return;
        }
        if (observer instanceof b) {
            for (Map.Entry<Observer<? super T>, NextLiveData<T>.b<? super T>> entry : this.b.entrySet()) {
                if (observer.equals(entry.getValue())) {
                    Observer<? super T> key = entry.getKey();
                    super.removeObserver(observer);
                    if (key != null) {
                        this.b.remove(key);
                        return;
                    }
                    return;
                }
            }
        }
    }

    @Override // androidx.lifecycle.LiveData
    public void observe(LifecycleOwner lifecycleOwner, Observer<? super T> observer) {
        observe(lifecycleOwner, observer, false);
    }

    public final void observeForever(Observer<? super T> observer, boolean z) {
        if (((HashMap) this.b).containsKey(observer)) {
            return;
        }
        b bVar = new b(this.a, observer, z);
        ((HashMap) this.b).put(observer, bVar);
        super.observeForever(bVar);
    }

    public final void observe(LifecycleOwner lifecycleOwner, Observer<? super T> observer, boolean z) {
        if (((HashMap) this.b).containsKey(observer)) {
            return;
        }
        b bVar = new b(this.a, observer, z);
        ((HashMap) this.b).put(observer, bVar);
        super.observe(lifecycleOwner, bVar);
    }
}
