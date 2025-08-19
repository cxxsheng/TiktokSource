package com.bytedance.android.livesdk.rxbus;

import X.AbstractC1633080sUR;
import X.InterfaceC923230a1W;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.subjects.PublishSubject;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes16.dex */
public class RxBus implements InterfaceC923230a1W {
    public static volatile RxBus LIZIZ;
    public final AbstractC1633080sUR<Object> LIZ;

    public RxBus() {
        new ConcurrentHashMap();
        this.LIZ = PublishSubject.create().toSerialized();
    }

    public static RxBus LIZJ() {
        if (LIZIZ == null) {
            synchronized (RxBus.class) {
                if (LIZIZ == null) {
                    LIZIZ = new RxBus();
                }
            }
        }
        return LIZIZ;
    }

    @Override // X.InterfaceC923230a1W
    public final void LIZ(Object obj) {
        this.LIZ.onNext(obj);
    }

    public <T> Observable<T> registerCurrently(Class<T> cls) {
        return (Observable<T>) this.LIZ.ofType(cls);
    }

    @Override // X.InterfaceC923230a1W
    public final <T> Observable<T> LIZIZ(Class<T> cls) {
        return this.LIZ.ofType(cls).observeOn(AndroidSchedulers.mainThread());
    }
}
