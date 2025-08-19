package com.ss.android.ugc.aweme.o.common.viewmodel;

import X.C0XN0;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.viewmodel.CreationExtras;
import java.lang.reflect.InvocationTargetException;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS318S0000000_20;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;

/* loaded from: classes14.dex */
public final class InternalViewModelFactory implements ViewModelProvider.Factory {
    public static final InternalViewModelFactory a = new InternalViewModelFactory();
    public static final Lazy b = LazyKt__LazyJVMKt.lazy(AFLambdaS318S0000000_20.get$arr$(497));

    @Override // androidx.lifecycle.ViewModelProvider.Factory
    public final /* synthetic */ ViewModel create(Class cls, CreationExtras creationExtras) {
        return ViewModelProvider.Factory.CC.$default$create(this, cls, creationExtras);
    }

    @Override // androidx.lifecycle.ViewModelProvider.Factory
    public final /* synthetic */ ViewModel create(KClass kClass, CreationExtras creationExtras) {
        return ViewModelProvider.Factory.CC.$default$create(this, kClass, creationExtras);
    }

    @Override // androidx.lifecycle.ViewModelProvider.Factory
    public final <T extends ViewModel> T create(Class<T> modelClass) throws IllegalAccessException, InstantiationException, IllegalArgumentException, InvocationTargetException {
        Intrinsics.checkNotNullParameter(modelClass, "modelClass");
        if (C0XN0.class.isAssignableFrom(modelClass)) {
            T tNewInstance = modelClass.getConstructor(ViewModelProvider.Factory.class).newInstance(a);
            Intrinsics.checkNotNull(tNewInstance);
            return tNewInstance;
        }
        return (T) ((ViewModelProvider.NewInstanceFactory) b.getValue()).create(modelClass);
    }
}
