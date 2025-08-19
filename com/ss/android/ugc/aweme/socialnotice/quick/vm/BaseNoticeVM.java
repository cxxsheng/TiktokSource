package com.ss.android.ugc.aweme.socialnotice.quick.vm;

import X.C0LRA;
import X.C2241141Cgv;
import X.C280560AsN;
import X.C512370JwO;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.kiwi.presenter.QContext;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QViewModel;
import java.lang.ref.WeakReference;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS315S0000000_17;
import kotlin.jvm.internal.AFLambdaS341S0000000_43;
import kotlin.jvm.internal.ALambdaS927S0100000_43;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;

/* loaded from: classes44.dex */
public abstract class BaseNoticeVM<STATE extends C0LRA> extends QViewModel {
    public final Lazy a = LazyKt__LazyJVMKt.lazy(AFLambdaS341S0000000_43.get$arr$(102));
    public final Lazy b = LazyKt__LazyJVMKt.lazy(AFLambdaS315S0000000_17.get$arr$(150));
    public C2241141Cgv c;
    public WeakReference<QContext> d;

    public abstract STATE dl1();

    public void el1(QContext qContext, C2241141Cgv nContext) {
        Intrinsics.checkNotNullParameter(qContext, "qContext");
        Intrinsics.checkNotNullParameter(nContext, "nContext");
    }

    public final ConcurrentHashMap<String, MutableLiveData<?>> Zk1() {
        return (ConcurrentHashMap) this.b.getValue();
    }

    public final QContext al1() {
        WeakReference<QContext> weakReference = this.d;
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.viewmodel.QViewModel, androidx.lifecycle.ViewModel
    public void onCleared() {
        super.onCleared();
        this.c = null;
        WeakReference<QContext> weakReference = this.d;
        if (weakReference != null) {
            weakReference.clear();
        }
        this.d = null;
    }

    public final STATE bl1() {
        STATE state = (STATE) ((LiveData) this.a.getValue()).getValue();
        if (state == null) {
            return (STATE) dl1();
        }
        return state;
    }

    public final void setState(Function1<? super STATE, ? extends STATE> reducer) {
        Intrinsics.checkNotNullParameter(reducer, "reducer");
        C280560AsN.LIZIZ((MutableLiveData) this.a.getValue(), reducer.invoke(bl1()));
    }

    public final MutableLiveData Yk1(KClass clazz) {
        MutableLiveData<?> mutableLiveDataPutIfAbsent;
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        String qualifiedName = clazz.getQualifiedName();
        if (qualifiedName != null) {
            ConcurrentHashMap<String, MutableLiveData<?>> concurrentHashMapZk1 = Zk1();
            MutableLiveData<?> mutableLiveData = concurrentHashMapZk1.get(qualifiedName);
            if (mutableLiveData == null && (mutableLiveDataPutIfAbsent = concurrentHashMapZk1.putIfAbsent(qualifiedName, (mutableLiveData = new MutableLiveData<>()))) != null) {
                mutableLiveData = mutableLiveDataPutIfAbsent;
            }
            return mutableLiveData;
        }
        return null;
    }

    public final void cl1(LifecycleOwner lifecycleOwner, Observer<STATE> observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        if (lifecycleOwner == null) {
            return;
        }
        ((LiveData) this.a.getValue()).observe(lifecycleOwner, new C512370JwO(new ALambdaS927S0100000_43(observer, 406)));
    }
}
