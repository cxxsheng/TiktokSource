package com.bytedance.jedi.ext.adapter;

import X.C0DWI;
import X.C0DWR;
import X.C0DWT;
import X.C2272481DqN;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.jedi.arch.JediViewModel;
import com.bytedance.jedi.arch.MiddlewareBinding;
import com.bytedance.jedi.arch.MiddlewareBindingFactory;
import com.bytedance.jedi.arch.State;
import com.bytedance.jedi.arch.ViewModelFactoryOwner;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.widget.Widget;
import com.bytedance.widget.WidgetManager;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmClassMappingKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS281S0300000_7;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.reflect.KClass;

/* loaded from: classes53.dex */
public final class ExtensionsKt {

    /* renamed from: com.bytedance.jedi.ext.adapter.ExtensionsKt$viewModel$2, reason: invalid class name */
    /* loaded from: classes12.dex */
    public static final class AnonymousClass2 extends Lambda implements Function1 {
        public static final AnonymousClass2 INSTANCE = new AnonymousClass2();

        public AnonymousClass2() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            State state = (State) obj;
            Intrinsics.checkNotNullParameter(state, "$this$null");
            return state;
        }
    }

    public static final FragmentActivity activityFinder(Object host) {
        Intrinsics.checkNotNullParameter(host, "host");
        if (host instanceof Fragment) {
            FragmentActivity fragmentActivityRequireActivity = ((Fragment) host).requireActivity();
            Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "host.requireActivity()");
            return fragmentActivityRequireActivity;
        }
        if (host instanceof FragmentActivity) {
            return (FragmentActivity) host;
        }
        if (host instanceof Widget) {
            return activityFinder(((Widget) host).getHost());
        }
        if (host instanceof JediViewHolder) {
            return activityFinder(((JediViewHolder) host).getHost());
        }
        throw new IllegalStateException();
    }

    public static final Object findHost(Object host) {
        Intrinsics.checkNotNullParameter(host, "host");
        if (!(host instanceof Fragment) && !(host instanceof FragmentActivity)) {
            if (host instanceof Widget) {
                return ((Widget) host).getHost();
            }
            if (host instanceof JediViewHolder) {
                return findHost(((JediViewHolder) host).getHost());
            }
            throw new IllegalStateException();
        }
        return host;
    }

    public static final C2272481DqN findWidgetHost(Object obj) {
        if (obj instanceof Fragment) {
            String str = C2272481DqN.j;
            Fragment fragment = (Fragment) obj;
            Intrinsics.checkNotNullParameter(fragment, "fragment");
            return C0DWT.LIZ(null, fragment);
        }
        if (obj instanceof FragmentActivity) {
            String str2 = C2272481DqN.j;
            FragmentActivity activity = (FragmentActivity) obj;
            Intrinsics.checkNotNullParameter(activity, "activity");
            return C0DWT.LIZ(activity, null);
        }
        if (obj instanceof Widget) {
            String str3 = C2272481DqN.j;
            Widget widget = (Widget) obj;
            Intrinsics.checkNotNullParameter(widget, "widget");
            return widget.requireWidgetHost$widget_release();
        }
        if (obj instanceof JediViewHolder) {
            return findWidgetHost(((JediViewHolder) obj).getParent$ext_adapter_release());
        }
        throw new IllegalStateException();
    }

    @Deprecated(level = DeprecationLevel.ERROR, message = "Not support yet")
    public static final WidgetManager of(WidgetManager.Companion companion, JediViewHolder viewHolder) {
        Intrinsics.checkNotNullParameter(companion, "<this>");
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("JediViewHolder:");
        sb.append(viewHolder);
        sb.append(" is not support for WidgetManager for now");
        throw new IllegalStateException(StringBuilderCache.release(sb));
    }

    public static final /* synthetic */ Lazy activityViewModel(JediViewHolder jediViewHolder, KClass viewModelClass, Function0 keyFactory) {
        Intrinsics.checkNotNullParameter(jediViewHolder, "<this>");
        Intrinsics.checkNotNullParameter(viewModelClass, "viewModelClass");
        Intrinsics.checkNotNullParameter(keyFactory, "keyFactory");
        Intrinsics.needClassReification();
        return LazyKt__LazyJVMKt.lazy(new ALambdaS281S0300000_7(jediViewHolder, (JediViewHolder) keyFactory, (Function0<String>) viewModelClass, (KClass<JediViewModel<Object>>) 81));
    }

    public static final /* synthetic */ Lazy hostViewModel(JediViewHolder jediViewHolder, KClass viewModelClass, Function0 keyFactory) {
        Intrinsics.checkNotNullParameter(jediViewHolder, "<this>");
        Intrinsics.checkNotNullParameter(viewModelClass, "viewModelClass");
        Intrinsics.checkNotNullParameter(keyFactory, "keyFactory");
        Intrinsics.needClassReification();
        return LazyKt__LazyJVMKt.lazy(new ALambdaS281S0300000_7(jediViewHolder, (JediViewHolder) keyFactory, (Function0<String>) viewModelClass, (KClass<JediViewModel<Object>>) 82));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Deprecated(level = DeprecationLevel.WARNING, message = "use delegate version instead")
    public static final /* synthetic */ JediViewModel viewModel(JediViewHolder jediViewHolder, KClass viewModelClass, Function0 keyFactory, Function1 argumentsAcceptor) {
        Intrinsics.checkNotNullParameter(jediViewHolder, "<this>");
        Intrinsics.checkNotNullParameter(viewModelClass, "viewModelClass");
        Intrinsics.checkNotNullParameter(keyFactory, "keyFactory");
        Intrinsics.checkNotNullParameter(argumentsAcceptor, "argumentsAcceptor");
        C0DWI proxy = jediViewHolder.getProxy();
        if (proxy != null) {
            JediViewModel jediViewModel = (JediViewModel) C0DWR.LIZ(((ViewModelFactoryOwner) jediViewHolder).getViewModelFactory(), proxy.getStore()).LIZ((String) keyFactory.invoke(), JvmClassMappingKt.getJavaClass(viewModelClass));
            MiddlewareBindingFactory bindingFactory = jediViewModel.getBindingFactory();
            Intrinsics.reifiedOperationMarker(4, "VM");
            MiddlewareBinding middlewareBindingCreate = bindingFactory.create(JediViewModel.class);
            if (middlewareBindingCreate != null) {
                middlewareBindingCreate.binding(jediViewModel);
            }
            jediViewModel.initialize(argumentsAcceptor);
            return jediViewModel;
        }
        throw new IllegalStateException("proxy not bound to viewHolder yet");
    }
}
