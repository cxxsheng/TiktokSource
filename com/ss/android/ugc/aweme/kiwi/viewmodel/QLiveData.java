package com.ss.android.ugc.aweme.kiwi.viewmodel;

import X.C1672760tWR;
import X.C1680020ti9;
import X.C19853012fF;
import Y.ARunnableS165S0200000_33;
import android.os.Handler;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.kiwi.extension.QConfig;
import com.ss.android.ugc.aweme.kiwi.util.QExecutor;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.util.concurrent.Executor;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS558S0200000_33;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes28.dex */
public class QLiveData<T> {
    public static final Companion Companion = new Companion();
    public static final Object NOT_SET = new Object();
    public static long delayValue;
    public static final Thread mainThread;
    public static boolean sBindScatterOpt;
    public static Executor sExecutor;
    public static boolean sPostScatter;
    public QArchLiveData<T> delayLiveData;
    public QArchLiveData<T> liveData = new QArchLiveData<>();
    public volatile Object mValue = NOT_SET;

    /* loaded from: classes20.dex */
    public static final class Companion {
        public final Thread getMainThread() {
            return QLiveData.mainThread;
        }

        public final Object getNOT_SET() {
            return QLiveData.NOT_SET;
        }
    }

    public T getValue() {
        T t2 = (T) this.mValue;
        if (t2 == NOT_SET) {
            return null;
        }
        return t2;
    }

    static {
        Thread looperThread = ThreadMethodProxy.getLooperThread(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        Intrinsics.checkNotNullExpressionValue(looperThread, "getThread(...)");
        mainThread = looperThread;
        delayValue = 100L;
        sPostScatter = true;
    }

    private final void assertMainThread() {
        String strChannel;
        if (C1672760tWR.LIZ == null) {
            QConfig qConfigLIZ = C1672760tWR.LIZ();
            if (qConfigLIZ == null || (strChannel = qConfigLIZ.channel()) == null) {
                strChannel = "";
            }
            C1672760tWR.LIZ = strChannel;
        }
        if (StringsKt__StringsJVMKt.equals$default(C1672760tWR.LIZ, "local_test", false, 2, null) && !Intrinsics.areEqual(ThreadMethodProxy.currentThread(), mainThread)) {
            throw new IllegalStateException("Cannot invoke  setValue  on a background thread");
        }
    }

    public void observeForever(Observer<T> observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        this.liveData.observeForever(observer);
    }

    public final void postValueInternal(final T t2) {
        QExecutor.INSTANCE.LIZIZ().post(new Runnable(this) { // from class: com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData.postValueInternal.1
            public CallbackRunnable _d_p;
            public final /* synthetic */ QLiveData<T> a;

            {
                this.a = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                Handler handlerMain = QExecutor.INSTANCE.main();
                final QLiveData<T> qLiveData = this.a;
                final T t3 = t2;
                handlerMain.post(new Runnable() { // from class: com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData.postValueInternal.1.1
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        QLiveData.Companion.getClass();
                        if (QLiveData.sBindScatterOpt) {
                            C19853012fF.LIZLLL(new ALambdaS558S0200000_33(qLiveData, (QLiveData<int>) t3, 48), QLiveData.sPostScatter);
                            return;
                        }
                        qLiveData.mValue = t3;
                        qLiveData.liveData.setValue(t3);
                        QArchLiveData<T> qArchLiveData = qLiveData.delayLiveData;
                        if (qArchLiveData == null) {
                            return;
                        }
                        qArchLiveData.setValue(t3);
                    }
                });
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void setOnValueSet(Function1<? super T, Void> onValueSet) {
        Intrinsics.checkNotNullParameter(onValueSet, "onValueSet");
        this.liveData.c = onValueSet;
    }

    public void postValue(final T t2) {
        Executor executor = sExecutor;
        if (executor != null) {
            executor.execute(new Runnable(this) { // from class: X.0tWT
                public CallbackRunnable _d_p;
                public final /* synthetic */ QLiveData<T> a;

                {
                    this.a = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.postValueInternal(t2);
                }
            });
        } else {
            postValueInternal(t2);
        }
    }

    public void removeObserver(Observer<T> observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        this.liveData.removeObserver(observer);
        QArchLiveData<T> qArchLiveData = this.delayLiveData;
        if (qArchLiveData != null) {
            qArchLiveData.removeObserver(observer);
        }
    }

    public void removeObservers(LifecycleOwner owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        this.liveData.removeObservers(owner);
        QArchLiveData<T> qArchLiveData = this.delayLiveData;
        if (qArchLiveData != null) {
            qArchLiveData.removeObservers(owner);
        }
    }

    public void setValue(final T t2) {
        assertMainThread();
        Executor executor = sExecutor;
        if (executor != null) {
            executor.execute(new Runnable(this) { // from class: X.0tWU
                public CallbackRunnable _d_p;
                public final /* synthetic */ QLiveData<T> a;

                {
                    this.a = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.setValueInternal(t2);
                }
            });
        } else {
            setValueInternal(t2);
        }
    }

    public final void setValueInternal(final T t2) {
        this.mValue = t2;
        QExecutor.INSTANCE.LIZIZ().post(new Runnable(this) { // from class: X.0tWS
            public CallbackRunnable _d_p;
            public final /* synthetic */ QLiveData<T> a;

            {
                this.a = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                this.a.liveData.postValue(t2);
                MutableLiveData mutableLiveData = this.a.delayLiveData;
                if (mutableLiveData != null) {
                    T t3 = t2;
                    QLiveData.Companion.getClass();
                    long j = QLiveData.delayValue;
                    if (QArchLiveData.e) {
                        QArchLiveData.d.postDelayed(new ARunnableS165S0200000_33(mutableLiveData, t3, 3), j);
                    } else {
                        QArchLiveData.d.postDelayed(new ARunnableS165S0200000_33(mutableLiveData, t3, 2), j);
                    }
                }
            }
        });
    }

    public void observe(LifecycleOwner owner, Observer<T> observer) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(observer, "observer");
        this.liveData.observe(owner, observer);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void delayObserve(LifecycleOwner owner, Observer<T> observer) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(observer, "observer");
        if (this.delayLiveData == null) {
            C1680020ti9 c1680020ti9 = (QArchLiveData<T>) new QArchLiveData();
            if (!Intrinsics.areEqual(this.mValue, NOT_SET)) {
                Object obj = this.mValue;
                if (obj == null) {
                    obj = null;
                }
                c1680020ti9.postValue(obj);
            }
            this.delayLiveData = c1680020ti9;
        }
        QArchLiveData<T> qArchLiveData = this.delayLiveData;
        if (qArchLiveData != null) {
            qArchLiveData.observe(owner, observer);
        }
    }

    public void observe(LifecycleOwner owner, Observer<T> observer, boolean z) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(observer, "observer");
        this.liveData.observe(owner, observer, z);
    }
}
