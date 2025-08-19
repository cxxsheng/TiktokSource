package com.bytedance.jedi.arch;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.viewmodel.CreationExtras;
import com.bytedance.jedi.arch.ViewModelNotCreatedException;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS128S0400000_7;
import kotlin.jvm.internal.ALambdaS281S0300000_7;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.reflect.KClass;

/* loaded from: classes53.dex */
public final class ExtensionsKt {
    public static final ViewModelProvider.Factory assertionFactory = new ViewModelProvider.Factory() { // from class: X.0D69
        @Override // androidx.lifecycle.ViewModelProvider.Factory
        public final /* synthetic */ ViewModel create(Class cls, CreationExtras creationExtras) {
            return ViewModelProvider.Factory.CC.$default$create(this, cls, creationExtras);
        }

        @Override // androidx.lifecycle.ViewModelProvider.Factory
        public final /* synthetic */ ViewModel create(KClass kClass, CreationExtras creationExtras) {
            return ViewModelProvider.Factory.CC.$default$create(this, kClass, creationExtras);
        }

        @Override // androidx.lifecycle.ViewModelProvider.Factory
        public final <T extends ViewModel> T create(Class<T> modelClass) {
            Intrinsics.checkNotNullParameter(modelClass, "modelClass");
            StringBuilder sb = StringBuilderCache.get();
            sb.append(modelClass.getSimpleName());
            sb.append(" should be created in the host before being used.");
            throw new ViewModelNotCreatedException(StringBuilderCache.release(sb));
        }
    };

    public static final ViewModelProvider.Factory getAssertionFactory() {
        return assertionFactory;
    }

    /* renamed from: com.bytedance.jedi.arch.ExtensionsKt$viewModel$2, reason: invalid class name */
    /* loaded from: classes12.dex */
    public static final class AnonymousClass2 extends Lambda implements Function2 {
        public static final AnonymousClass2 INSTANCE = new AnonymousClass2();

        public AnonymousClass2() {
            super(2);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            State state = (State) obj;
            Intrinsics.checkNotNullParameter(state, "$this$null");
            return state;
        }
    }

    /* renamed from: com.bytedance.jedi.arch.ExtensionsKt$viewModel$5, reason: invalid class name */
    /* loaded from: classes12.dex */
    public static final class AnonymousClass5 extends Lambda implements Function2 {
        public static final AnonymousClass5 INSTANCE = new AnonymousClass5();

        public AnonymousClass5() {
            super(2);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            State state = (State) obj;
            Intrinsics.checkNotNullParameter(state, "$this$null");
            return state;
        }
    }

    public static final /* synthetic */ <T extends Fragment & JediView, VM extends JediViewModel<S>, S extends State> Lazy<VM> activityViewModel(T t2, KClass<VM> viewModelClass, Function0<String> keyFactory) {
        Intrinsics.checkNotNullParameter(t2, "<this>");
        Intrinsics.checkNotNullParameter(viewModelClass, "viewModelClass");
        Intrinsics.checkNotNullParameter(keyFactory, "keyFactory");
        Intrinsics.needClassReification();
        return LazyKt__LazyJVMKt.lazy(new ALambdaS281S0300000_7((Fragment) t2, keyFactory, (Function0<String>) viewModelClass, 78));
    }

    public static final /* synthetic */ <T extends Fragment & JediView, VM extends JediViewModel<S>, S extends State> Lazy<VM> hostViewModel(T t2, KClass<VM> viewModelClass, Function0<String> keyFactory) {
        Intrinsics.checkNotNullParameter(t2, "<this>");
        Intrinsics.checkNotNullParameter(viewModelClass, "viewModelClass");
        Intrinsics.checkNotNullParameter(keyFactory, "keyFactory");
        Intrinsics.needClassReification();
        return LazyKt__LazyJVMKt.lazy(new ALambdaS281S0300000_7((Fragment) t2, keyFactory, (Function0<String>) viewModelClass, 79));
    }

    public static final /* synthetic */ <T extends Fragment & JediView, VM extends JediViewModel<S>, S extends State> Lazy<VM> parentFragmentViewModel(T t2, KClass<VM> viewModelClass, Function0<String> keyFactory) {
        Intrinsics.checkNotNullParameter(t2, "<this>");
        Intrinsics.checkNotNullParameter(viewModelClass, "viewModelClass");
        Intrinsics.checkNotNullParameter(keyFactory, "keyFactory");
        Intrinsics.needClassReification();
        return LazyKt__LazyJVMKt.lazy(new ALambdaS281S0300000_7((Fragment) t2, keyFactory, (Function0<String>) viewModelClass, 80));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final /* synthetic */ <T extends AppCompatActivity & JediView & ViewModelFactoryOwner<?>, VM extends JediViewModel<S>, S extends State> lifecycleAwareLazy<VM> viewModel(T t2, KClass<VM> viewModelClass, Function0<String> keyFactory, Function2<? super S, ? super Bundle, ? extends S> argumentsAcceptor) {
        Intrinsics.checkNotNullParameter(t2, "<this>");
        Intrinsics.checkNotNullParameter(viewModelClass, "viewModelClass");
        Intrinsics.checkNotNullParameter(keyFactory, "keyFactory");
        Intrinsics.checkNotNullParameter(argumentsAcceptor, "argumentsAcceptor");
        Intrinsics.needClassReification();
        return new lifecycleAwareLazy<>(t2, new ALambdaS128S0400000_7((AppCompatActivity) t2, keyFactory, (Function0<String>) viewModelClass, (Function2) argumentsAcceptor, 33));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final /* synthetic */ <T extends Fragment & JediView & ViewModelFactoryOwner<?>, VM extends JediViewModel<S>, S extends State> lifecycleAwareLazy<VM> viewModel(T t2, KClass<VM> viewModelClass, Function0<String> keyFactory, Function2<? super S, ? super Bundle, ? extends S> argumentsAcceptor) {
        Intrinsics.checkNotNullParameter(t2, "<this>");
        Intrinsics.checkNotNullParameter(viewModelClass, "viewModelClass");
        Intrinsics.checkNotNullParameter(keyFactory, "keyFactory");
        Intrinsics.checkNotNullParameter(argumentsAcceptor, "argumentsAcceptor");
        Intrinsics.needClassReification();
        return new lifecycleAwareLazy<>(t2, keyFactory, new ALambdaS128S0400000_7(t2, keyFactory, viewModelClass, argumentsAcceptor, 34));
    }
}
