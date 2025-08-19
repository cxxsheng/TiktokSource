package com.ss.android.ugc.gamora.editor.v2.sticker.interact2.business.sticker.flash_mob;

import X.C693740R2z;
import X.C694510R5y;
import X.C738790Sri;
import X.C739020Ss5;
import X.InterfaceC739180SsL;
import X.InterfaceC742620Sxt;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.jedi.arch.JediUnitEvent;
import com.bytedance.jedi.arch.JediViewModel;
import com.bytedance.jedi.arch.State;
import io.reactivex.disposables.CompositeDisposable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS315S0000000_17;
import kotlin.jvm.internal.AFLambdaS373S0000000_17;
import kotlin.jvm.internal.ALambdaS27S0010000_17;
import kotlin.jvm.internal.ALambdaS901S0100000_17;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class FlashMobStickerEditViewModel extends JediViewModel<FlashMobStickerEditState> implements InterfaceC739180SsL {
    public InterfaceC742620Sxt e;
    public final MutableLiveData<C739020Ss5> a = new MutableLiveData<>();
    public final MutableLiveData<String> b = new MutableLiveData<>();
    public final C694510R5y<JediUnitEvent> c = new C694510R5y<>();
    public final CompositeDisposable d = new CompositeDisposable();
    public final Lazy f = LazyKt__LazyJVMKt.lazy(AFLambdaS315S0000000_17.get$arr$(396));
    public final C694510R5y<Boolean> g = new C694510R5y<>();

    @Override // X.InterfaceC739180SsL
    public final LiveData<C739020Ss5> Kp0() {
        return this.a;
    }

    @Override // X.InterfaceC739180SsL
    public final MutableLiveData a71() {
        return this.b;
    }

    @Override // com.bytedance.jedi.arch.JediViewModel
    public final State defaultState() {
        return new FlashMobStickerEditState(new C693740R2z(), null, null, null, null);
    }

    @Override // com.bytedance.jedi.arch.JediViewModel, androidx.lifecycle.ViewModel
    public final void onCleared() {
        super.onCleared();
        disposeOnClear(this.d);
    }

    @Override // X.InterfaceC739180SsL
    public final void pn() {
        setState(AFLambdaS373S0000000_17.get$arr$(328));
    }

    @Override // X.InterfaceC739180SsL
    public final void x80() {
        setState(AFLambdaS373S0000000_17.get$arr$(326));
    }

    @Override // X.InterfaceC739180SsL
    public final void b8() {
        InterfaceC742620Sxt interfaceC742620Sxt = this.e;
        if (interfaceC742620Sxt != null) {
            interfaceC742620Sxt.b8();
        }
        this.c.LJI(new JediUnitEvent());
    }

    @Override // X.InterfaceC739180SsL
    public final void xQ0(C739020Ss5 c739020Ss5) {
        this.a.setValue(c739020Ss5);
    }

    @Override // X.InterfaceC739180SsL
    public final void N7(boolean z) {
        setState(new ALambdaS27S0010000_17(z, 31));
    }

    @Override // X.InterfaceC739180SsL
    public final void yr0(C739020Ss5 c739020Ss5, C738790Sri mobParams) {
        Intrinsics.checkNotNullParameter(mobParams, "mobParams");
        if (c739020Ss5 != null) {
            xQ0(c739020Ss5);
        }
        setState(new ALambdaS901S0100000_17(mobParams, 917));
    }
}
