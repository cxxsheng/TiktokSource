package com.ss.android.ugc.aweme.tetris;

import X.C039G;
import X.C0O4J;
import X.C0O4K;
import X.C983703mC;
import X.InterfaceC977603lD;
import X.InterfaceC983603mB;
import X.InterfaceC983803mD;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModel;
import java.util.Collection;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS832S0100000_1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public abstract class BaseComponent<VM extends ViewModel> implements C0O4J<State>, InterfaceC977603lD {
    public BaseComponentGroup<? extends ViewModel> group;
    public final Lazy key$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS832S0100000_1(this, 420));

    @Override // X.C0O4J
    public Collection<C0O4K<State>> getComponentMessages() {
        return null;
    }

    public void init(Object fragmentOrActivity) {
        Intrinsics.checkNotNullParameter(fragmentOrActivity, "fragmentOrActivity");
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // X.C0O4J
    public void run(int i, State state, Bundle bundle, C039G c039g, boolean z) {
    }

    public final Fragment getFragment() {
        return getGroup().c;
    }

    public final boolean getInitFromFragment() {
        return getGroup().d;
    }

    @Override // X.C0O4J
    public String key() {
        return C983703mC.LIZ(this);
    }

    public final FragmentActivity getActivity() {
        FragmentActivity fragmentActivity = getGroup().b;
        if (fragmentActivity == null) {
            Intrinsics.throwUninitializedPropertyAccessException("activity");
            return null;
        }
        return fragmentActivity;
    }

    public final BaseComponentGroup<? extends ViewModel> getGroup() {
        BaseComponentGroup<? extends ViewModel> baseComponentGroup = this.group;
        if (baseComponentGroup != null) {
            return baseComponentGroup;
        }
        Intrinsics.throwUninitializedPropertyAccessException("group");
        return null;
    }

    public final String getKey() {
        return (String) this.key$delegate.getValue();
    }

    public final VM getViewModel() {
        VM vm = (VM) getGroup().e.getValue();
        Intrinsics.checkNotNull(vm, "null cannot be cast to non-null type VM of com.ss.android.ugc.aweme.tetris.BaseComponent");
        return vm;
    }

    public final void setGroup(BaseComponentGroup<? extends ViewModel> baseComponentGroup) {
        Intrinsics.checkNotNullParameter(baseComponentGroup, "<set-?>");
        this.group = baseComponentGroup;
    }

    public final <V extends InterfaceC983803mD> V findIViewByClass(Class<V> clazz) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        getGroup().getClass();
        return null;
    }

    @Override // X.C0O4J
    public final void setParent(InterfaceC983603mB<State> group) throws IllegalAccessException {
        Intrinsics.checkNotNullParameter(group, "group");
        if (group instanceof BaseComponentGroup) {
            setGroup((BaseComponentGroup) group);
            return;
        }
        throw new IllegalAccessException("BaseComponent parent must be BaseComponentGroup!!");
    }
}
