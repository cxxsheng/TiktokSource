package com.ss.android.ugc.aweme.commerce.sdk.mall.abs;

import X.C039G;
import X.C0O4J;
import X.C0O4K;
import X.C582920Mmt;
import X.C983703mC;
import X.InterfaceC977603lD;
import X.InterfaceC983603mB;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModel;
import java.util.Collection;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public abstract class MallBaseComponent<VM extends ViewModel, M extends C582920Mmt> implements C0O4J<MallPageState>, InterfaceC977603lD {
    public MallBaseComponentGroup<? extends ViewModel, ? extends C582920Mmt> a;

    public void LJ(int i, Bundle bundle, C039G c039g) {
    }

    @Override // X.C0O4J
    public Collection<C0O4K<MallPageState>> getComponentMessages() {
        return null;
    }

    @Override // X.InterfaceC977603lD
    public final void init(Object fragmentOrActivity) {
        Intrinsics.checkNotNullParameter(fragmentOrActivity, "fragmentOrActivity");
    }

    @Override // X.C0O4J
    public String key() {
        return C983703mC.LIZ(this);
    }

    public final Fragment LIZJ() {
        MallBaseComponentGroup<? extends ViewModel, ? extends C582920Mmt> mallBaseComponentGroup = this.a;
        if (mallBaseComponentGroup == null) {
            Intrinsics.throwUninitializedPropertyAccessException("group");
            mallBaseComponentGroup = null;
        }
        return mallBaseComponentGroup.b;
    }

    public final M LIZLLL() {
        MallBaseComponentGroup<? extends ViewModel, ? extends C582920Mmt> mallBaseComponentGroup = this.a;
        if (mallBaseComponentGroup == null) {
            Intrinsics.throwUninitializedPropertyAccessException("group");
            mallBaseComponentGroup = null;
        }
        M m2 = (M) mallBaseComponentGroup.c;
        Intrinsics.checkNotNull(m2, "null cannot be cast to non-null type M of com.ss.android.ugc.aweme.commerce.sdk.mall.abs.MallBaseComponent");
        return m2;
    }

    public final VM getViewModel() {
        MallBaseComponentGroup<? extends ViewModel, ? extends C582920Mmt> mallBaseComponentGroup = this.a;
        if (mallBaseComponentGroup == null) {
            Intrinsics.throwUninitializedPropertyAccessException("group");
            mallBaseComponentGroup = null;
        }
        VM vm = (VM) mallBaseComponentGroup.d.getValue();
        Intrinsics.checkNotNull(vm, "null cannot be cast to non-null type VM of com.ss.android.ugc.aweme.commerce.sdk.mall.abs.MallBaseComponent");
        return vm;
    }

    @Override // X.C0O4J
    public final void setParent(InterfaceC983603mB<MallPageState> group) throws IllegalAccessException {
        Intrinsics.checkNotNullParameter(group, "group");
        if (group instanceof MallBaseComponentGroup) {
            MallBaseComponentGroup<? extends ViewModel, ? extends C582920Mmt> mallBaseComponentGroup = (MallBaseComponentGroup) group;
            Intrinsics.checkNotNullParameter(mallBaseComponentGroup, "<set-?>");
            this.a = mallBaseComponentGroup;
            return;
        }
        throw new IllegalAccessException("MallBaseComponent parent must be MallBaseComponentGroup!!");
    }

    @Override // X.C0O4J
    public final /* bridge */ /* synthetic */ void run(int i, MallPageState mallPageState, Bundle bundle, C039G c039g, boolean z) {
        LJ(i, bundle, c039g);
    }
}
