package com.ss.android.ugc.aweme.memories.cloudalbum.albumdetail.list.logic;

import X.C693740R2z;
import X.InterfaceC383470Ety;
import X.InterfaceC680210QfQ;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.jedi.arch.JediViewModel;
import com.bytedance.jedi.arch.State;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.memories.cloudalbum.albumdetail.list.api.EcAssetListApi$NAVIGATE;
import com.ss.android.ugc.aweme.memories.cloudalbum.albumdetail.list.api.EcAssetListApi$PageStatus;
import kotlin.jvm.internal.ALambdaS130S0101000_29;
import kotlin.jvm.internal.ALambdaS37S0010000_29;
import kotlin.jvm.internal.ALambdaS43S0001000_29;
import kotlin.jvm.internal.ALambdaS80S1000000_29;
import kotlin.jvm.internal.ALambdaS913S0100000_29;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class EcAssetListViewModel extends JediViewModel<MediaListState> implements InterfaceC383470Ety, InterfaceC680210QfQ, LifecycleOwner {
    public final ObjectContainer a;
    public final Lifecycle b;

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // androidx.lifecycle.LifecycleOwner
    public final Lifecycle getLifecycle() {
        return this.b;
    }

    public final void Zk1() {
        setState(new ALambdaS37S0010000_29(true, 3));
    }

    public final void al1() {
        setState(new ALambdaS37S0010000_29(true, 4));
    }

    @Override // com.bytedance.jedi.arch.JediViewModel
    public final State defaultState() {
        return new MediaListState(new C693740R2z(), null, null, null, null, null, null, null, null);
    }

    public final void bl1(EcAssetListApi$PageStatus state) {
        Intrinsics.checkNotNullParameter(state, "state");
        setState(new ALambdaS913S0100000_29(state, 391));
    }

    public final void cl1(boolean z) {
        setState(new ALambdaS37S0010000_29(z, 5));
    }

    public final void dl1(int i) {
        setState(new ALambdaS43S0001000_29(i, 9));
    }

    public final void el1(String title) {
        Intrinsics.checkNotNullParameter(title, "title");
        setState(new ALambdaS80S1000000_29(title, 5));
    }

    public final void Yk1(EcAssetListApi$NAVIGATE ecAssetListApi$NAVIGATE, int i) {
        Intrinsics.checkNotNullParameter(ecAssetListApi$NAVIGATE, "goto");
        setState(new ALambdaS130S0101000_29(ecAssetListApi$NAVIGATE, i, 2));
    }

    public EcAssetListViewModel(ObjectContainer diContainer, Lifecycle lifecycle) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(lifecycle, "lifecycle");
        this.a = diContainer;
        this.b = lifecycle;
    }
}
