package com.ss.android.ugc.aweme.data;

import X.C761930Tnw;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS316S0000000_18;
import kotlin.jvm.internal.ALambdaS485S0200000_12;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes11.dex */
public final class CreationModel {
    public static final /* synthetic */ int LIZIZ = 0;
    public final ConcurrentHashMap<Class<?>, Holder<?>> LIZ;

    public CreationModel() {
        this(null);
    }

    public CreationModel(Object obj) {
        this.LIZ = new ConcurrentHashMap<>();
    }

    public final <T> T LIZ(Class<T> clazz) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        return C761930Tnw.LIZ(this.LIZ, clazz).LIZ.get();
    }

    public static final class Holder<T> {
        public final AtomicReference<T> LIZ;
        public final Lazy<MutableLiveData<T>> LIZIZ;
        public final CopyOnWriteArrayList<Function1<T, Unit>> LIZJ;

        public Holder() {
            this(null);
        }

        public Holder(Object obj) {
            this.LIZ = new AtomicReference<>(null);
            this.LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS316S0000000_18.get$arr$(32));
            this.LIZJ = new CopyOnWriteArrayList<>();
        }

        public final void LIZ(T t2) {
            this.LIZ.set(t2);
            if (this.LIZIZ.isInitialized()) {
                if (Intrinsics.areEqual(ThreadMethodProxy.getLooperThread(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()), ThreadMethodProxy.currentThread())) {
                    this.LIZIZ.getValue().setValue(t2);
                } else {
                    this.LIZIZ.getValue().postValue(t2);
                }
            }
            Iterator<Function1<T, Unit>> it = this.LIZJ.iterator();
            while (it.hasNext()) {
                it.next().invoke(t2);
            }
        }
    }

    public final <T> void LIZIZ(Class<T> clazz, T t2) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        C761930Tnw.LIZ(this.LIZ, clazz).LIZ(t2);
    }

    public static Object LIZJ(CreationModel creationModel, Class clazz) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        Holder holderLIZ = C761930Tnw.LIZ(creationModel.LIZ, clazz);
        Object obj = holderLIZ.LIZ.get();
        if (obj == null) {
            Ref.ObjectRef objectRef = new Ref.ObjectRef();
            CountDownLatch countDownLatch = new CountDownLatch(1);
            ALambdaS485S0200000_12 aLambdaS485S0200000_12 = new ALambdaS485S0200000_12(objectRef, (Ref.ObjectRef<Object>) countDownLatch, (CountDownLatch) 75);
            if (holderLIZ.LIZJ.addIfAbsent(aLambdaS485S0200000_12)) {
                aLambdaS485S0200000_12.invoke(holderLIZ.LIZ.get());
            }
            try {
                try {
                    countDownLatch.await(4000L, TimeUnit.MILLISECONDS);
                } catch (InterruptedException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.dat.cre59", "sygnot1nu", "java/lang/InterruptedException", ProfileManager.VERSION);
                }
                holderLIZ.LIZJ.remove(aLambdaS485S0200000_12);
                obj = objectRef.element;
                if (obj == null) {
                    String str = "Value of " + holderLIZ + " is never set to non-null";
                    str.toString();
                    throw new IllegalStateException(str);
                }
            } catch (Throwable th) {
                holderLIZ.LIZJ.remove(aLambdaS485S0200000_12);
                throw th;
            }
        }
        return obj;
    }
}
