package com.bytedance.ies.sve_list;

import X.C19659011p3;
import X.C19672811rH;
import X.C19674411rX;
import X.InterfaceC19618211iT;
import X.InterfaceC19618611iX;
import X.InterfaceC19626311jm;
import X.InterfaceC19672311rC;
import X.InterfaceC19673111rK;
import X.InterfaceC19673611rP;
import X.InterfaceC19675511ri;
import X.InterfaceC673990QPa;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.ies.sve_core.PureWidget;
import com.ss.android.ugc.aweme.R;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AFLambdaS453S0000000_39;
import kotlin.jvm.internal.ALambdaS158S0400000_39;
import kotlin.jvm.internal.ALambdaS313S0300000_39;
import kotlin.jvm.internal.ALambdaS923S0100000_39;

/* loaded from: classes35.dex */
public class ListWidget<Item extends InterfaceC19673111rK> extends PureWidget<C19659011p3<Item>> {
    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d35be;
    }

    @Override // com.bytedance.ies.sve_core.PureWidget, X.InterfaceC19672311rC
    public final List<InterfaceC19672311rC<?>> og() {
        return null;
    }

    @Override // com.bytedance.ies.sve_core.PureWidget, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.ies.sve_core.PureWidget
    public final void onUnMount() {
        super.onUnMount();
        throw null;
    }

    @Override // X.InterfaceC19672311rC
    public final void J4(InterfaceC673990QPa interfaceC673990QPa) {
        k2(interfaceC673990QPa, ListWidget$onUpdate$1.INSTANCE, AFLambdaS453S0000000_39.get$arr$(49), new ALambdaS923S0100000_39(this, 436));
    }

    @Override // com.bytedance.ies.sve_core.PureWidget, X.InterfaceC19673611rP
    public final <S extends InterfaceC19626311jm> InterfaceC19673611rP<C19659011p3<Item>> connectStore(C19674411rX<S> c19674411rX, Function1<? super InterfaceC19675511ri, ? extends InterfaceC19618211iT> function1, Function2<? super S, ? super C19659011p3<Item>, ? extends C19659011p3<Item>> function2) {
        new ALambdaS313S0300000_39(this, c19674411rX, function1, 31);
        throw null;
    }

    @Override // com.bytedance.ies.sve_core.PureWidget
    public final <S extends InterfaceC19626311jm, C extends InterfaceC19618611iX> InterfaceC19673611rP<C19659011p3<Item>> Jg(C19674411rX<S> c19674411rX, C19672811rH<C> c19672811rH, Function1<? super InterfaceC19675511ri, ? extends InterfaceC19618211iT> function1, Function3<? super S, ? super C, ? super C19659011p3<Item>, ? extends C19659011p3<Item>> function3) {
        super.Jg(c19674411rX, c19672811rH, function1, function3);
        new ALambdaS158S0400000_39(this, c19674411rX, c19672811rH, function1, 6);
        throw null;
    }
}
