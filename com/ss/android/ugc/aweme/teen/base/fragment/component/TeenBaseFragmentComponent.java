package com.ss.android.ugc.aweme.teen.base.fragment.component;

import X.AbstractC1970207gv;
import X.C0XUE;
import X.InterfaceC1305120jxT;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.ss.android.ugc.aweme.base.api.IBindEventBus;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.teen.base.utils.UiExtKt;
import com.ss.android.ugc.aweme.teen.common.base.TeenAmeBaseFragment;
import com.ss.android.ugc.aweme.teen.homepage.ui.component.TeenHomePageUmbrellaComponent;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.ALambdaS87S0210000_28;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public abstract class TeenBaseFragmentComponent extends AbstractC1970207gv implements IBindEventBus {
    public final Lazy a = UiExtKt.LJJI(new ALambdaS859S0100000_28(this, 697));

    public void LLIIIZ() {
    }

    public void LLIIJI(Bundle bundle) {
    }

    public void LLIIJLIL() {
    }

    public void LLIILII(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
    }

    public boolean isRegisterEventBus() {
        return this instanceof TeenHomePageUmbrellaComponent;
    }

    public final TeenAmeBaseFragment LLIIII() {
        return (TeenAmeBaseFragment) this.a.getValue();
    }

    public final FragmentActivity LLIIIL() {
        TeenAmeBaseFragment teenAmeBaseFragmentLLIIII = LLIIII();
        if (teenAmeBaseFragmentLLIIII != null) {
            return teenAmeBaseFragmentLLIIII.getActivity();
        }
        return null;
    }

    @Override // X.AbstractC1970207gv, X.InterfaceC1403770mWa
    public void onDestroyView() {
        super.onDestroyView();
        if (isRegisterEventBus()) {
            EventBusWrapper.unregister(this);
        }
    }

    public final TeenAmeBaseFragment getSafeViewFragment() {
        TeenAmeBaseFragment teenAmeBaseFragmentLLIIII;
        if (getFragment().getView() != null && (teenAmeBaseFragmentLLIIII = LLIIII()) != null && teenAmeBaseFragmentLLIIII.isViewValid()) {
            return LLIIII();
        }
        return null;
    }

    public final <T extends ViewModel> Lazy<T> LLFZ(Class<T> viewModelClass) {
        Intrinsics.checkNotNullParameter(viewModelClass, "viewModelClass");
        return C0XUE.LIZJ(viewModelClass, new ALambdaS859S0100000_28(this, 696));
    }

    public final void LLI(final Function1<? super Boolean, Unit> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        TeenAmeBaseFragment teenAmeBaseFragmentLLIIII = LLIIII();
        if (teenAmeBaseFragmentLLIIII != null) {
            teenAmeBaseFragmentLLIIII.uV(new InterfaceC1305120jxT() { // from class: X.0jwQ
                @Override // X.InterfaceC1305120jxT
                public final void S2(boolean z) {
                    block.invoke(Boolean.valueOf(z));
                }
            });
        }
    }

    public final <T extends ViewModel> Lazy<T> LLII(Class<T> viewModelClass) {
        Intrinsics.checkNotNullParameter(viewModelClass, "viewModelClass");
        return C0XUE.LIZJ(viewModelClass, new ALambdaS859S0100000_28(this, 698));
    }

    public static Lazy LLIFFJFJJ(TeenBaseFragmentComponent teenBaseFragmentComponent, Class modelClass) {
        teenBaseFragmentComponent.getClass();
        Intrinsics.checkNotNullParameter(modelClass, "modelClass");
        return LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new ALambdaS87S0210000_28(teenBaseFragmentComponent, (TeenBaseFragmentComponent) modelClass, (Class<Object>) true, true));
    }

    public final void LLIILZL(MutableLiveData mutableLiveData, final Function1 block) {
        LifecycleOwner viewLifecycleOwner;
        Intrinsics.checkNotNullParameter(block, "block");
        TeenAmeBaseFragment teenAmeBaseFragmentLLIIII = LLIIII();
        if (teenAmeBaseFragmentLLIIII != null && (viewLifecycleOwner = teenAmeBaseFragmentLLIIII.getViewLifecycleOwner()) != null && mutableLiveData != null) {
            mutableLiveData.observe(viewLifecycleOwner, new Observer() { // from class: X.0227
                @Override // androidx.lifecycle.Observer
                public final void onChanged(T t2) {
                    if (t2 != null) {
                        block.invoke(t2);
                    }
                }
            });
        }
    }

    @Override // X.AbstractC1970207gv, X.InterfaceC1403770mWa
    public void onViewCreated(View view, Bundle bundle) {
        Bundle bundle2;
        super.onViewCreated(view, bundle);
        if (isRegisterEventBus()) {
            EventBusWrapper.register(this);
        }
        TeenAmeBaseFragment teenAmeBaseFragmentLLIIII = LLIIII();
        if (teenAmeBaseFragmentLLIIII == null || (bundle2 = teenAmeBaseFragmentLLIIII.getArguments()) == null) {
            bundle2 = new Bundle();
        }
        LLIIJI(bundle2);
        if (view != null) {
            LLIILII(view);
        }
        LLIIJLIL();
        LLIIIZ();
    }
}
