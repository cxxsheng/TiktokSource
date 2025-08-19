package com.bytedance.ies.qcomponent.lifecycle;

import X.C389440F8p;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.JvmClassMappingKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS298S0300000_24;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;

/* loaded from: classes18.dex */
public final class OwnerViewModelLazy<VM extends ViewModel> implements Lazy<VM> {
    public final KClass<VM> a;
    public VM b;
    public ViewModelStore c;
    public ViewModelProvider.Factory d;
    public final Lazy e;

    @Override // kotlin.Lazy
    public final boolean isInitialized() {
        if (this.b != null) {
            return true;
        }
        return false;
    }

    @Override // kotlin.Lazy
    public final Object getValue() {
        VM vm = this.b;
        if (vm == null) {
            this.e.getValue();
            ViewModelStore viewModelStore = this.c;
            ViewModelProvider.Factory factory = null;
            if (viewModelStore == null) {
                Intrinsics.throwUninitializedPropertyAccessException("store");
                viewModelStore = null;
            }
            ViewModelProvider.Factory factory2 = this.d;
            if (factory2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("factory");
            } else {
                factory = factory2;
            }
            VM vm2 = (VM) new ViewModelProvider(viewModelStore, factory, C389440F8p.LIZIZ).get(JvmClassMappingKt.getJavaClass((KClass) this.a));
            this.b = vm2;
            return vm2;
        }
        return vm;
    }

    public OwnerViewModelLazy(KClass<VM> viewModelClass, Function0<? extends ChainLifecycleOwner> ownerProducer, Function0<? extends ViewModelProvider.Factory> function0) {
        Intrinsics.checkNotNullParameter(viewModelClass, "viewModelClass");
        Intrinsics.checkNotNullParameter(ownerProducer, "ownerProducer");
        this.a = viewModelClass;
        this.e = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new ALambdaS298S0300000_24((Function0) ownerProducer, (Function0<? extends ChainLifecycleOwner>) this, (Function0) function0, (Function0<? extends ViewModelProvider.Factory>) 0));
    }
}
