package com.bytedance.jedi.arch;

import X.C318040CRz;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelStore;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import java.io.Serializable;
import kotlin.Lazy;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public class lifecycleAwareLazy<T extends ViewModel> implements Lazy<T>, Serializable, ByteXGenericLifecycleObserver {
    public volatile Object _value;
    public Function0<? extends T> initializer;
    public final Function0<String> keyFactory;
    public final lifecycleAwareLazy<T> lock;
    public final LifecycleOwner owner;

    public static /* synthetic */ void getValue$annotations() {
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_CREATE) {
            onStart();
        }
    }

    @Override // kotlin.Lazy
    public boolean isInitialized() {
        if (this._value != C318040CRz.LIZ) {
            return true;
        }
        return false;
    }

    public String toString() {
        if (isInitialized()) {
            return getValue().toString();
        }
        return "Lazy value not initialized yet.";
    }

    @Override // kotlin.Lazy
    public T getValue() {
        T tInvoke;
        Object obj = this._value;
        C318040CRz c318040CRz = C318040CRz.LIZ;
        if (obj != c318040CRz) {
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type T of com.bytedance.jedi.arch.lifecycleAwareLazy");
            return (T) obj;
        }
        synchronized (this.lock) {
            Object obj2 = this._value;
            if (obj2 != c318040CRz) {
                Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type T of com.bytedance.jedi.arch.lifecycleAwareLazy._get_value_$lambda$0");
                tInvoke = (T) obj2;
            } else {
                Function0<? extends T> function0 = this.initializer;
                Intrinsics.checkNotNull(function0);
                tInvoke = function0.invoke();
                this._value = tInvoke;
                this.initializer = null;
            }
        }
        return tInvoke;
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_CREATE)
    public final void onStart() {
        if (!isInitialized()) {
            getValue();
        }
        if (this.keyFactory == null) {
            this.owner.getLifecycle().removeObserver(this);
        } else {
            ensureViewModel(this.owner, getValue(), this.keyFactory);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public lifecycleAwareLazy(LifecycleOwner owner, Function0<? extends T> initializer) {
        this(owner, null, initializer);
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(initializer, "initializer");
    }

    public lifecycleAwareLazy(LifecycleOwner owner, Function0<String> function0, Function0<? extends T> initializer) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(initializer, "initializer");
        this.owner = owner;
        this.keyFactory = function0;
        this.initializer = initializer;
        this._value = C318040CRz.LIZ;
        this.lock = this;
        owner.getLifecycle().addObserver(this);
    }

    public void ensureViewModel(LifecycleOwner owner, T value, Function0<String> keyFactory) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(keyFactory, "keyFactory");
        Fragment fragment = (Fragment) owner;
        Intrinsics.checkNotNullParameter(fragment, "<this>");
        ViewModelStore viewModelStore = fragment.getViewModelStore();
        Intrinsics.checkNotNullExpressionValue(viewModelStore, "of(this)");
        String strInvoke = keyFactory.invoke();
        if (viewModelStore.get(strInvoke) == null) {
            viewModelStore.put(strInvoke, value);
        }
    }
}
