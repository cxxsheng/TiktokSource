package com.bytedance.ies.sve_core;

import X.C19672811rH;
import X.C19674411rX;
import X.InterfaceC19618411iV;
import X.InterfaceC19618611iX;
import X.InterfaceC19626311jm;
import X.InterfaceC19675411rh;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS512S0200000_39;

/* loaded from: classes35.dex */
public abstract class BaseEffect implements InterfaceC19675411rh {
    public final Store a;

    public BaseEffect(Store store) {
        this.a = store;
    }

    public <C extends InterfaceC19618611iX> C useConstant(C19672811rH<C> c19672811rH) {
        return (C) this.a.bl1(c19672811rH, null);
    }

    public <S extends InterfaceC19626311jm> Pair<InterfaceC19618411iV<S>, Function1<InterfaceC19626311jm, Unit>> useState(C19674411rX<S> c19674411rX) {
        return new Pair<>(this.a.useState(c19674411rX, null, null), new ALambdaS512S0200000_39(this, c19674411rX, 162));
    }
}
