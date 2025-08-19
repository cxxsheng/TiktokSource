package com.ss.android.ugc.aweme.sticker.text2.edit;

import X.AbstractC727430SYo;
import X.AbstractC740640Suh;
import X.C0SXE;
import X.C240200pZ;
import X.C692300Qyv;
import X.C693740R2z;
import X.C694510R5y;
import X.C734610Sky;
import X.C737920SqJ;
import X.InterfaceC727360SYh;
import X.InterfaceC738030SqU;
import X.InterfaceC738050SqW;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.jedi.arch.JediViewModel;
import com.bytedance.jedi.arch.State;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS373S0000000_17;
import kotlin.jvm.internal.ALambdaS27S0010000_17;
import kotlin.jvm.internal.ALambdaS901S0100000_17;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class DTextStickerEditViewModelV2 extends JediViewModel<DTextStickerEditStateV2> implements InterfaceC727360SYh {
    public final InterfaceC738030SqU a;
    public final MutableLiveData<InterfaceC738050SqW> b;
    public final C694510R5y<Unit> c;
    public final MutableLiveData<Boolean> d;
    public boolean e;
    public final C692300Qyv<Boolean> f;
    public final C694510R5y<AbstractC727430SYo> g;

    @Override // X.InterfaceC727360SYh
    public final void e11(boolean z) {
    }

    @Override // X.InterfaceC727360SYh
    public final int kz0() {
        return 0;
    }

    @Override // X.InterfaceC727360SYh
    public final C694510R5y Ic0() {
        return this.g;
    }

    @Override // X.InterfaceC727360SYh
    public final boolean Uc() {
        return this.e;
    }

    @Override // X.InterfaceC727360SYh
    public final C692300Qyv df1() {
        return this.f;
    }

    @Override // X.InterfaceC727360SYh
    public final MutableLiveData zv() {
        return this.d;
    }

    public DTextStickerEditViewModelV2() {
        this(null);
    }

    @Override // X.InterfaceC727360SYh
    public final void o51() {
        this.c.LJI(Unit.INSTANCE);
    }

    @Override // com.bytedance.jedi.arch.JediViewModel
    public final State defaultState() {
        return new DTextStickerEditStateV2(new C693740R2z(), null, null, null, null, null);
    }

    @Override // X.InterfaceC727360SYh
    public final void lK(boolean z) {
        setState(new ALambdaS27S0010000_17(z, 6));
    }

    @Override // X.InterfaceC727360SYh
    public final void Hv(InterfaceC738050SqW interfaceC738050SqW) {
        this.b.setValue(interfaceC738050SqW);
        setState(AFLambdaS373S0000000_17.get$arr$(83));
    }

    public DTextStickerEditViewModelV2(InterfaceC738030SqU interfaceC738030SqU) {
        this.a = interfaceC738030SqU;
        this.b = new MutableLiveData<>();
        this.c = new C694510R5y<>();
        this.d = new MutableLiveData<>();
        new C694510R5y();
        this.f = new C692300Qyv<>(Boolean.FALSE);
        this.g = new C694510R5y<>();
    }

    @Override // X.InterfaceC727360SYh
    public final void P91(C737920SqJ params) {
        Intrinsics.checkNotNullParameter(params, "params");
        setState(AFLambdaS373S0000000_17.get$arr$(80));
        this.b.setValue(null);
        this.e = true;
        this.f.LJFF(Boolean.TRUE);
        setState(new ALambdaS901S0100000_17(params, 228));
    }

    @Override // X.InterfaceC727360SYh
    public final void Vz0(AbstractC740640Suh from) {
        Intrinsics.checkNotNullParameter(from, "from");
        setStateImmediate(AFLambdaS373S0000000_17.get$arr$(81));
        setState(AFLambdaS373S0000000_17.get$arr$(82));
        this.e = false;
        C692300Qyv<Boolean> c692300Qyv = this.f;
        Boolean bool = Boolean.FALSE;
        c692300Qyv.LJFF(bool);
        InterfaceC738050SqW value = this.b.getValue();
        if (value != null) {
            value.LIZIZ();
        }
        this.d.setValue(bool);
    }

    @Override // X.InterfaceC727360SYh
    public final void cw0(InterfaceC738050SqW interfaceC738050SqW, C737920SqJ params, String str) {
        InterfaceC738030SqU interfaceC738030SqU;
        Function0<Boolean> function0LIZLLL;
        Intrinsics.checkNotNullParameter(params, "params");
        if (interfaceC738050SqW == null && (interfaceC738030SqU = this.a) != null && (function0LIZLLL = interfaceC738030SqU.LIZLLL()) != null && !function0LIZLLL.invoke().booleanValue()) {
            C0SXE.LIZ(null, "enterEditPanel");
            return;
        }
        if (this.e && !Intrinsics.areEqual(params.LIZIZ, C734610Sky.LIZIZ) && C240200pZ.LIZ) {
            return;
        }
        setState(AFLambdaS373S0000000_17.get$arr$(79));
        this.b.setValue(interfaceC738050SqW);
        this.e = true;
        C692300Qyv<Boolean> c692300Qyv = this.f;
        Boolean bool = Boolean.TRUE;
        c692300Qyv.LJFF(bool);
        setState(new ALambdaS901S0100000_17(params, 227));
        if (interfaceC738050SqW != null) {
            interfaceC738050SqW.LJFF();
        }
        this.d.setValue(bool);
    }
}
