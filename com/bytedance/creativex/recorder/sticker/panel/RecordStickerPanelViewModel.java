package com.bytedance.creativex.recorder.sticker.panel;

import X.C08VT;
import X.C693740R2z;
import X.C694510R5y;
import X.C697290RGq;
import X.InterfaceC383470Ety;
import X.InterfaceC419010GOi;
import X.InterfaceC697220RGj;
import X.InterfaceC697230RGk;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.jedi.arch.JediViewModel;
import com.bytedance.jedi.arch.State;
import com.bytedance.objectcontainer.ObjectContainer;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS314S0000000_16;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.ALambdaS86S0110000_16;
import kotlin.jvm.internal.ALambdaS900S0100000_16;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class RecordStickerPanelViewModel extends JediViewModel<StickerPanelState> implements InterfaceC383470Ety, LifecycleOwner {
    public final ObjectContainer a;
    public final C697290RGq b;
    public final Lifecycle c;
    public final MutableLiveData<Boolean> d;
    public final Lazy e;
    public final Lazy f;

    @Override // androidx.lifecycle.LifecycleOwner
    public final Lifecycle getLifecycle() {
        return this.c;
    }

    @Override // com.bytedance.jedi.arch.JediViewModel
    public final State defaultState() {
        return new StickerPanelState(new C693740R2z());
    }

    @Override // com.bytedance.jedi.arch.JediViewModel
    public final void onStart() {
        super.onStart();
        Object objLJII = this.a.LJII(null, InterfaceC419010GOi.class);
        Intrinsics.checkNotNullExpressionValue(objLJII, "this.get(ALSInternalLazy…ApiComponent::class.java)");
        ((InterfaceC419010GOi) objLJII).IE0(InterfaceC697230RGk.class, new ALambdaS900S0100000_16(this, 27));
    }

    @Override // com.bytedance.jedi.arch.JediViewModel, androidx.lifecycle.ViewModel
    public final void onCleared() {
        C694510R5y c694510R5yKf;
        super.onCleared();
        Object objLJII = this.a.LJII(null, InterfaceC419010GOi.class);
        Intrinsics.checkNotNullExpressionValue(objLJII, "this.get(ALSInternalLazy…ApiComponent::class.java)");
        InterfaceC697230RGk interfaceC697230RGk = (InterfaceC697230RGk) ((InterfaceC419010GOi) objLJII).B41(InterfaceC697230RGk.class);
        if (interfaceC697230RGk != null && (c694510R5yKf = interfaceC697230RGk.Kf()) != null) {
            c694510R5yKf.LIZ((C08VT) this.f.getValue());
        }
    }

    public final void Yk1(boolean z, boolean z2) {
        Function1<? super Boolean, Boolean> function1 = this.b.LIZ;
        if (function1 != null && function1.invoke(Boolean.valueOf(z)).booleanValue()) {
            return;
        }
        if (z) {
            HashSet hashSet = (HashSet) this.e.getValue();
            if (!(hashSet instanceof Collection) || !hashSet.isEmpty()) {
                Iterator it = hashSet.iterator();
                while (it.hasNext()) {
                    if (((InterfaceC697220RGj) it.next()).LIZ()) {
                        return;
                    }
                }
            }
        }
        setStateImmediate(new ALambdaS86S0110000_16(z, this, 0));
    }

    public RecordStickerPanelViewModel(ObjectContainer diContainer, C697290RGq config, Lifecycle lifecycle) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(lifecycle, "lifecycle");
        this.a = diContainer;
        this.b = config;
        this.c = lifecycle;
        this.d = new MutableLiveData<>();
        this.e = LazyKt__LazyJVMKt.lazy(AFLambdaS314S0000000_16.get$arr$(37));
        this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 71));
    }
}
