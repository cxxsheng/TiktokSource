package com.ss.android.ugc.aweme.kiwi.viewmodel;

import X.C1672760tWR;
import Y.ARunnableS165S0200000_33;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.kiwi.exp.QArchLiveDataOptExp;
import com.ss.android.ugc.aweme.kiwi.extension.QConfig;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.functions.Function1;

/* loaded from: classes28.dex */
public class QArchLiveData<T> extends MutableLiveData<T> {
    public static final TransmitHandler d;
    public static boolean e;
    public static boolean f;
    public int a;
    public final Map<Observer, QArchLiveData<T>.a<T>> b;
    public Function1<T, Void> c;

    public QArchLiveData() {
        this.a = -1;
        this.b = new HashMap();
    }

    static {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "QArchLiveData_<clinit>_sMainHandler");
        d = transmitHandler;
        e = false;
        f = true;
    }

    @Override // androidx.lifecycle.LiveData
    public void observeForever(Observer<? super T> observer) {
        observeForever(observer, false);
    }

    public class a<R> implements Observer<R>, LifecycleEventObserver {
        public final int a;
        public final Observer<? super R> b;
        public final boolean c;
        public final LifecycleOwner d;

        @Override // androidx.lifecycle.Observer
        public final void onChanged(R r) {
            if (!this.c && this.a >= QArchLiveData.this.a) {
                return;
            }
            this.b.onChanged(r);
        }

        @Override // androidx.lifecycle.LifecycleEventObserver
        public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
            LifecycleOwner lifecycleOwner2 = this.d;
            if (lifecycleOwner2 != null && lifecycleOwner2.getLifecycle().getCurrentState() == Lifecycle.State.DESTROYED) {
                QArchLiveData.this.LIZ(this.b);
            }
        }

        public a(int i, Observer<? super R> observer, boolean z, LifecycleOwner lifecycleOwner) {
            this.a = i;
            this.b = observer;
            this.c = z;
            QConfig qConfigLIZ = C1672760tWR.LIZ();
            if (qConfigLIZ != null && qConfigLIZ.LJIIIZ()) {
                this.d = lifecycleOwner;
                if (lifecycleOwner != null) {
                    lifecycleOwner.getLifecycle().addObserver(this);
                }
            }
        }
    }

    public QArchLiveData(T t2) {
        super(t2);
        this.a = -1;
        this.b = new HashMap();
    }

    public final QArchLiveData<T>.a<T> LIZ(Observer observer) {
        LifecycleOwner lifecycleOwner;
        QArchLiveData<T>.a<T> aVar = (a) ((HashMap) this.b).remove(observer);
        if (aVar != null && (lifecycleOwner = aVar.d) != null) {
            lifecycleOwner.getLifecycle().removeObserver(aVar);
        }
        return aVar;
    }

    @Override // androidx.lifecycle.MutableLiveData, androidx.lifecycle.LiveData
    public final void postValue(T t2) {
        if (e) {
            d.postDelayed(new ARunnableS165S0200000_33(this, t2, 3), 0L);
        } else {
            d.post(new ARunnableS165S0200000_33(this, t2, 1));
        }
    }

    @Override // androidx.lifecycle.MutableLiveData, androidx.lifecycle.LiveData
    public void setValue(T t2) {
        this.a++;
        super.setValue(t2);
        Function1<T, Void> function1 = this.c;
        if (function1 != null) {
            function1.invoke(t2);
        }
    }

    @Override // androidx.lifecycle.LiveData
    public void removeObserver(Observer<? super T> observer) {
        Observer<? super R> observer2;
        QArchLiveData<T>.a<T> aVarLIZ;
        QArchLiveData<T>.a<T> aVarLIZ2 = LIZ(observer);
        if (aVarLIZ2 != null) {
            super.removeObserver(aVarLIZ2);
            return;
        }
        if (((Number) QArchLiveDataOptExp.LIZ.getValue()).intValue() != 0 && (observer instanceof a) && (observer2 = ((a) observer).b) != 0 && (aVarLIZ = LIZ(observer2)) != null) {
            super.removeObserver(aVarLIZ);
            return;
        }
        if (observer instanceof a) {
            for (Map.Entry entry : ((HashMap) this.b).entrySet()) {
                if (observer.equals(entry.getValue())) {
                    Observer observer3 = (Observer) entry.getKey();
                    super.removeObserver(observer);
                    if (observer3 != null) {
                        LIZ(observer3);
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
        a aVar = new a(this.a, observer, z, null);
        ((HashMap) this.b).put(observer, aVar);
        super.observeForever(aVar);
    }

    public void observe(LifecycleOwner lifecycleOwner, Observer<? super T> observer, boolean z) {
        if (((HashMap) this.b).containsKey(observer)) {
            return;
        }
        QConfig qConfigLIZ = C1672760tWR.LIZ();
        if (qConfigLIZ != null && qConfigLIZ.LJIIIZ() && lifecycleOwner.getLifecycle().getCurrentState() == Lifecycle.State.DESTROYED) {
            return;
        }
        a aVar = new a(this.a, observer, z, lifecycleOwner);
        ((HashMap) this.b).put(observer, aVar);
        super.observe(lifecycleOwner, aVar);
    }
}
